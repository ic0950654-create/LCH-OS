package com.lch.os.launcher;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.content.SharedPreferences;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(48, 57, 69);
    private LinearLayout root;
    private TextView dateView, clockView, batteryView;
    private boolean batteryRegistered = false;
    private final Handler clockHandler = new Handler();
    private final Runnable clockTick = new Runnable() { @Override public void run() { updateHomeClock(); clockHandler.postDelayed(this, 1000); } };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(205, 231, 250));
        getWindow().setNavigationBarColor(Color.rgb(255, 247, 251));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        applyWidgetIntent(getIntent());
        showHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }

    private void launchApp(String label,String packageName){
        try{
            Intent intent=getPackageManager().getLaunchIntentForPackage(packageName);
            if(intent==null){Toast.makeText(this,label+" 미리보기 앱을 먼저 설치해 주세요.",Toast.LENGTH_LONG).show();return;}
            startActivity(intent);
        }catch(Exception e){Toast.makeText(this,label+" 앱을 열 수 없어요.",Toast.LENGTH_SHORT).show();}
    }


    private final android.content.BroadcastReceiver batteryReceiver = new android.content.BroadcastReceiver() {
        @Override public void onReceive(android.content.Context context, Intent intent) {
            int level = intent.getIntExtra("level", -1);
            int scale = intent.getIntExtra("scale", 100);
            if (batteryView != null && level >= 0 && scale > 0) batteryView.setText("배터리  ▰  " + (level * 100 / scale) + "%");
        }
    };
    private void updateBattery() {
        Intent battery = registerReceiver(null, new IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED));
        if (battery != null) batteryReceiver.onReceive(this, battery);
    }
    private void updateHomeClock() {
        if (dateView != null) dateView.setText(new SimpleDateFormat("yyyy년 M월 d일  EEEE", Locale.KOREAN).format(new Date()));
        if (clockView != null) clockView.setText(new SimpleDateFormat("a h:mm:ss", Locale.KOREAN).format(new Date()));
    }
    @Override protected void onResume() { super.onResume(); clockHandler.removeCallbacks(clockTick); clockHandler.post(clockTick); updateBattery(); }
    @Override protected void onPause() { super.onPause(); clockHandler.removeCallbacks(clockTick); }
    @Override protected void onDestroy() { super.onDestroy(); if (batteryRegistered) { try { unregisterReceiver(batteryReceiver); } catch (Exception ignored) {} batteryRegistered = false; } clockHandler.removeCallbacks(clockTick); }


    private void applyWidgetIntent(Intent intent) {
        if (intent == null || !"com.lch.os.widgets.APPLY_LAYOUT".equals(intent.getAction())) return;
        SharedPreferences p = getSharedPreferences("home_widgets", MODE_PRIVATE);
        p.edit().putInt("size", intent.getIntExtra("widget_size", 1))
            .putBoolean("clock", intent.getBooleanExtra("show_clock", true))
            .putBoolean("weather", intent.getBooleanExtra("show_weather", true))
            .putBoolean("agenda", intent.getBooleanExtra("show_agenda", true))
            .putBoolean("memo", intent.getBooleanExtra("show_memo", false))
            .putBoolean("music", intent.getBooleanExtra("show_music", false)).apply();
    }
    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        applyWidgetIntent(intent);
        showHome();
    }


    private void addHomeWidget(String title, String detail, int size) {
        TextView card = text(title + "\n" + detail, size, ink, true);
        card.setPadding(16, 13, 16, 13);
        card.setBackground(shape(Color.argb(205,255,255,255), 20));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 8;
        root.addView(card, p);
    }

    private void showHome() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 28, 24, 20);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(195, 232, 250), Color.rgb(250, 222, 237), Color.rgb(255, 248, 251)}));
        android.widget.ScrollView scroll = new android.widget.ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView brand = text("LCH OS", 18, ink, true);
        root.addView(brand);

        TextView statusShortcut = text("☰   알림 센터 · 빠른 설정", 14, ink, true);
        statusShortcut.setPadding(16, 12, 16, 12);
        statusShortcut.setBackground(shape(Color.argb(205,255,255,255), 22));
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, -2);
        statusParams.topMargin = 14;
        root.addView(statusShortcut, statusParams);
        statusShortcut.setOnClickListener(v -> launchApp("시스템 UI", "com.lch.os.systemui"));

        dateView = text("", 15, ink, false);
        LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(-1, -2);
        dp.topMargin = 48;
        root.addView(dateView, dp);
        clockView = text("", 42, ink, true);
        root.addView(clockView);
        updateHomeClock();
        clockHandler.postDelayed(clockTick, 1000);
        batteryView = text("배터리 확인 중…", 13, ink, false);
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, -2);
        bp.topMargin = 6;
        root.addView(batteryView, bp);
        updateBattery();
        if (!batteryRegistered) { registerReceiver(batteryReceiver, new IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED)); batteryRegistered = true; }
        boolean showClock = getSharedPreferences("home_widgets", MODE_PRIVATE).getBoolean("clock", true);
        dateView.setVisibility(showClock ? View.VISIBLE : View.GONE);
        clockView.setVisibility(showClock ? View.VISIBLE : View.GONE);

        TextView greeting = text("오늘도 반가워요!", 17, ink, false);
        LinearLayout.LayoutParams gp = new LinearLayout.LayoutParams(-1, -2);
        gp.topMargin = 8;
        root.addView(greeting, gp);

        SharedPreferences widgetPrefs = getSharedPreferences("home_widgets", MODE_PRIVATE);
        int widgetSize = widgetPrefs.getInt("size", 1);
        int widgetTextSize = widgetSize == 0 ? 12 : (widgetSize == 2 ? 17 : 14);
        if (widgetPrefs.getBoolean("weather", true)) addHomeWidget("☀  날씨", "날씨 정보 연결 전 · 예시 화면", widgetTextSize);
        if (widgetPrefs.getBoolean("agenda", true)) addHomeWidget("▦  일정", "오늘 등록된 일정이 없습니다.", widgetTextSize);
        if (widgetPrefs.getBoolean("memo", false)) addHomeWidget("✎  메모", "메모 위젯 미리보기", widgetTextSize);
        if (widgetPrefs.getBoolean("music", false)) addHomeWidget("♫  음악", "재생 중인 음악 없음", widgetTextSize);

        TextView widgetPanel = text("▦  홈 위젯 미리보기   ·   위젯 배치 편집 ›", 15, ink, true);
        widgetPanel.setPadding(18, 16, 18, 16);
        widgetPanel.setBackground(shape(Color.argb(215,255,255,255), 24));
        LinearLayout.LayoutParams widgetParams = new LinearLayout.LayoutParams(-1, -2);
        widgetParams.topMargin = 18;
        root.addView(widgetPanel, widgetParams);
        widgetPanel.setOnClickListener(v -> launchApp("위젯 센터", "com.lch.os.widgets"));

        TextView search = text("⌕   앱과 설정 검색", 16, ink, false);
        search.setPadding(20, 15, 20, 15);
        search.setBackground(shape(Color.argb(210,255,255,255), 32));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 32;
        root.addView(search, sp);
        search.setOnClickListener(v -> launchApp("검색", "com.lch.os.search"));

        TextView label = text("자주 사용하는 앱", 16, ink, true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = 34;
        root.addView(label, lp);

        String[][] apps = {{"▣","파일","com.lch.os.files"},{"▧","갤러리","com.lch.os.gallery"},{"♫","음악","com.lch.os.music"},{"⚙","설정","com.lch.os.settings"}};
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, -2);
        rp.topMargin = 14;
        root.addView(row, rp);
        for (String[] app : apps) {
            LinearLayout tile = new LinearLayout(this);
            tile.setOrientation(LinearLayout.VERTICAL);
            tile.setGravity(Gravity.CENTER);
            tile.setPadding(8, 14, 8, 12);
            tile.setBackground(shape(Color.argb(185,255,255,255), 22));
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0, -2, 1);
            tp.setMargins(4, 0, 4, 0);
            row.addView(tile, tp);
            TextView icon = text(app[0], 27, ink, true);
            tile.addView(icon);
            TextView name = text(app[1], 13, ink, false);
            LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-2, -2);
            np.topMargin = 7;
            tile.addView(name, np);
            tile.setOnClickListener(v -> launchApp(app[1], app[2]));
        }

        TextView allTitle=text("전체 LCH 앱",17,ink,true);
        LinearLayout.LayoutParams allTitleParams=new LinearLayout.LayoutParams(-1,-2);allTitleParams.topMargin=24;root.addView(allTitle,allTitleParams);
        String[][] allApps={
            {"파일","com.lch.os.files"},{"갤러리","com.lch.os.gallery"},{"음악","com.lch.os.music"},{"동영상","com.lch.os.video"},
            {"설정","com.lch.os.settings"},{"메모","com.lch.os.memo"},{"계산기","com.lch.os.calculator"},{"달력","com.lch.os.calendar"},
            {"시계","com.lch.os.clock"},{"브라우저","com.lch.os.browser"},{"검색","com.lch.os.search"},{"연락처","com.lch.os.contacts"},
            {"보안","com.lch.os.security"},{"개인정보 보호","com.lch.os.privacy"},{"기기 관리","com.lch.os.devicecare"},{"업데이트","com.lch.os.update"},
            {"LCH Mail","com.lch.os.mail"},{"앱 센터","com.lch.os.appcenter"},{"백업","com.lch.os.backup"},{"녹음기","com.lch.os.recorder"},
            {"다운로드","com.lch.os.downloads"},{"문서 뷰어","com.lch.os.documents"},{"테마","com.lch.os.theme"},{"위젯","com.lch.os.widgets"},
            {"데스크톱","com.lch.os.desktop"},{"잠금화면","com.lch.os.lockscreen"},{"시스템 UI","com.lch.os.systemui"},{"시스템 도구","com.lch.os.systemtools"},
            {"네트워크","com.lch.os.network"},{"진단","com.lch.os.diagnostics"},{"AI","com.lch.os.ai"},{"APK 설치","com.lch.os.installer"}
        };
        for(String[] app:allApps){
            TextView item=text("▢   "+app[0]+"                                      ›",15,ink,false);
            item.setPadding(16,13,16,13);item.setBackground(shape(Color.argb(190,255,255,255),18));
            LinearLayout.LayoutParams itemParams=new LinearLayout.LayoutParams(-1,-2);itemParams.topMargin=7;root.addView(item,itemParams);
            item.setOnClickListener(v->launchApp(app[0],app[1]));
        }

        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(1, 0, 1));
        TextView dock = text("  ◉       ▦       ◉       ⚙       ", 22, ink, true);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(12, 15, 12, 15);
        dock.setBackground(shape(Color.argb(205,255,255,255), 28));
        root.addView(dock);
        dock.setContentDescription("앱 센터 열기");
        dock.setOnClickListener(v -> launchApp("앱 센터", "com.lch.os.appcenter"));
        TextView note = text("LCH 홈 미리보기 · 0.1.0", 11, Color.DKGRAY, false);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = 8;
        root.addView(note, np);
    }
}
