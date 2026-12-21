package com.lch.os.systemui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(53, 66, 84);
    private final int blue = Color.rgb(220, 241, 250);
    private final int pink = Color.rgb(250, 226, 237);
    private LinearLayout root;
    private LinearLayout shade;
    private LinearLayout notifications;
    private boolean expanded = true;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(224, 242, 250));
        getWindow().setNavigationBarColor(Color.rgb(250, 232, 240));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        buildScreen();
    }

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView label(String text, int size, boolean bold) {
        TextView v = new TextView(this);
        v.setText(text);
        v.setTextColor(ink);
        v.setTextSize(size);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }

    private void pad(View v, int l, int t, int r, int b) {
        v.setPadding(l, t, r, b);
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        root = column();
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{blue, pink}));
        pad(root, 18, 16, 18, 24);
        scroll.addView(root);
        setContentView(scroll);

        LinearLayout status = row();
        status.setBackground(bg(0xDDF8FCFF, 24));
        pad(status, 16, 12, 16, 12);
        TextView time = label("오전 9:41", 15, true);
        status.addView(time, new LinearLayout.LayoutParams(0, -2, 1));
        status.addView(label("●  Wi-Fi   ▰  82%", 13, true));
        root.addView(status);

        TextView title = label("LCH 시스템 UI", 26, true);
        pad(title, 4, 22, 4, 4);
        root.addView(title);
        TextView desc = label("알림과 빠른 설정 미리보기", 14, false);
        pad(desc, 4, 0, 4, 18);
        root.addView(desc);

        shade = column();
        shade.setBackground(bg(0xF7FFFFFF, 28));
        pad(shade, 16, 18, 16, 18);
        root.addView(shade, new LinearLayout.LayoutParams(-1, -2));
        fillShade();

        TextView note = label("※ 디자인 확인용 시제품입니다. 실제 알림이나 Wi-Fi 설정을 제어하지 않습니다.", 12, false);
        pad(note, 8, 16, 8, 0);
        root.addView(note);
    }

    private void fillShade() {
        shade.removeAllViews();
        LinearLayout header = row();
        header.addView(label("빠른 설정", 20, true), new LinearLayout.LayoutParams(0, -2, 1));
        TextView toggle = label(expanded ? "접기  ▲" : "펼치기  ▼", 13, true);
        toggle.setOnClickListener(v -> { expanded = !expanded; fillShade(); });
        header.addView(toggle);
        shade.addView(header);

        TextView date = label("12월 21일 월요일  ·  오전 9:41", 13, false);
        pad(date, 2, 8, 2, 14);
        shade.addView(date);

        LinearLayout tiles = row();
        addTile(tiles, "◉", "Wi-Fi", true);
        addTile(tiles, "ᛒ", "블루투스", true);
        addTile(tiles, "↻", "자동 회전", false);
        shade.addView(tiles);
        if (expanded) {
            LinearLayout second = row();
            addTile(second, "☼", "밝기", true);
            addTile(second, "♫", "소리", true);
            addTile(second, "✈", "비행기 모드", false);
            shade.addView(second);
            TextView brightness = label("밝기     ━━━━━━━━━━━━━●━━   설정 열기", 13, false);
            pad(brightness, 8, 12, 8, 14);
            brightness.setOnClickListener(v -> openSystemSetting("밝기")); 
            shade.addView(brightness);
        }

        TextView alarm = label("알림  ·  2개", 18, true);
        pad(alarm, 2, 20, 2, 10);
        shade.addView(alarm);
        notifications = column();
        shade.addView(notifications);
        addNotification("LCH OS", "새로운 시스템 UI 디자인을 확인해 보세요.", "방금");
        addNotification("시스템", "오늘도 좋은 하루 보내세요!", "오전 8:30");

        TextView clear = label("알림 모두 지우기", 13, true);
        clear.setGravity(Gravity.CENTER);
        pad(clear, 12, 14, 12, 10);
        clear.setBackground(bg(0xFFEAF5FA, 18));
        clear.setOnClickListener(v -> {
            notifications.removeAllViews();
            alarm.setText("알림  ·  0개");
            clear.setText("알림이 없습니다");
            clear.setEnabled(false);
        });
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
        cp.topMargin = 12;
        shade.addView(clear, cp);
    }

    private void addTile(LinearLayout parent, String icon, String name, boolean active) {
        LinearLayout tile = column();
        tile.setGravity(Gravity.CENTER);
        tile.setBackground(bg(active ? 0xFFDCEFFA : 0xFFF4EDF2, 18));
        TextView i = label(icon, 22, true);
        i.setGravity(Gravity.CENTER);
        TextView n = label(name, 11, true);
        n.setGravity(Gravity.CENTER);
        tile.addView(i);
        tile.addView(n);
        tile.setOnClickListener(v -> openSystemSetting(name));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, 76, 1);
        p.setMargins(3, 4, 3, 4);
        parent.addView(tile, p);
    }

    private void addNotification(String app, String message, String time) {
        LinearLayout card = column();
        card.setBackground(bg(0xFFFFF8FB, 18));
        pad(card, 13, 10, 13, 10);
        LinearLayout top = row();
        top.addView(label(app, 13, true), new LinearLayout.LayoutParams(0, -2, 1));
        top.addView(label(time, 11, false));
        card.addView(top);
        TextView body = label(message, 13, false);
        pad(body, 0, 5, 0, 0);
        card.addView(body);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 6;
        notifications.addView(card, p);
    }

    private void openSystemSetting(String name) {
        String action;
        switch (name) {
            case "Wi-Fi": action = "android.settings.WIFI_SETTINGS"; break;
            case "블루투스": action = "android.settings.BLUETOOTH_SETTINGS"; break;
            case "자동 회전":
            case "밝기": action = "android.settings.DISPLAY_SETTINGS"; break;
            case "소리": action = "android.settings.SOUND_SETTINGS"; break;
            case "비행기 모드": action = "android.settings.AIRPLANE_MODE_SETTINGS"; break;
            default: action = "android.settings.SETTINGS";
        }
        try {
            startActivity(new Intent(action));
        } catch (Exception e) {
            Toast.makeText(this, name + " 설정 화면을 열 수 없어요.", Toast.LENGTH_SHORT).show();
        }
    }
}
