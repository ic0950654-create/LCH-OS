package com.lch.os.settings;

import android.app.Activity;
import android.app.KeyguardManager;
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
    private static final int REQUEST_ADMIN_AUTH = 7301;
    private final int ink = Color.rgb(53, 66, 84);
    private final int blue = Color.rgb(220, 241, 250);
    private final int pink = Color.rgb(250, 226, 237);
    private LinearLayout page;
    private boolean adminUnlocked = false;

    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private TextView text(String value, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(ink);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(blue);
        getWindow().setNavigationBarColor(pink);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        showSettings();
    }

    private void preparePage(String titleText, String subtitleText) {
        ScrollView scroll = new ScrollView(this);
        page = vertical();
        page.setPadding(20, 18, 20, 28);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{blue, pink}));
        scroll.addView(page);
        setContentView(scroll);
        page.addView(text(titleText, 30, true));
        TextView subtitle = text(subtitleText, 14, false);
        subtitle.setPadding(2, 4, 2, 16);
        page.addView(subtitle);
    }

    private void showSettings() {
        preparePage("설정", "LCH OS를 내 방식대로 꾸며 보세요");
        TextView search = text("⌕   설정 검색", 15, false);
        search.setPadding(16, 14, 16, 14);
        search.setBackground(rounded(0xF8FFFFFF, 22));
        page.addView(search);

        addSection(page, "연결", new String[]{"◉   Wi-Fi", "ᛒ   Bluetooth", "✈   비행기 모드"});
        addSection(page, "기기", new String[]{"☼   디스플레이", "♫   소리와 진동", "▣   저장공간", "▰   배터리"});
        addSection(page, "개인 설정", new String[]{"◐   테마와 배경화면", "⌑   글꼴과 화면 크기", "◷   날짜와 시간"});
        addSection(page, "보안 및 시스템", new String[]{"♢   개인정보 보호", "♧   앱과 권한", "⟳   시스템 업데이트", "ⓘ   태블릿 정보", "🔐   관리자 패널"});
        TextView foot = text("LCH OS 설정 미리보기 · 0.3.0", 12, false);
        foot.setGravity(Gravity.CENTER);
        foot.setPadding(0, 18, 0, 0);
        page.addView(foot);
    }

    private void addSection(LinearLayout target, String heading, String[] rows) {
        TextView h = text(heading, 17, true);
        h.setPadding(4, 22, 4, 8);
        target.addView(h);
        LinearLayout card = vertical();
        card.setBackground(rounded(0xF8FFFFFF, 22));
        for (int i = 0; i < rows.length; i++) {
            final String name = rows[i];
            TextView item = text(name + "                                  ›", 15, false);
            item.setPadding(16, 15, 14, 15);
            item.setOnClickListener(v -> {
                if (name.contains("관리자 패널")) {
                    requestAdminAccess();
                } else {
                    Toast.makeText(this, name.trim() + " 기능은 통합 준비 중입니다.", Toast.LENGTH_SHORT).show();
                }
            });
            card.addView(item);
            if (i < rows.length - 1) {
                View line = new View(this);
                line.setBackgroundColor(0xFFEAF0F4);
                card.addView(line, new LinearLayout.LayoutParams(-1, 1));
            }
        }
        target.addView(card, new LinearLayout.LayoutParams(-1, -2));
    }

    private void requestAdminAccess() {
        KeyguardManager keyguard = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);
        if (keyguard == null || !keyguard.isKeyguardSecure()) {
            Toast.makeText(this, "먼저 태블릿 화면 잠금(PIN·비밀번호·패턴)을 설정해야 해요.", Toast.LENGTH_LONG).show();
            try {
                startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
            } catch (Exception e) {
                Toast.makeText(this, "설정에서 화면 잠금을 켜 주세요.", Toast.LENGTH_LONG).show();
            }
            return;
        }
        Intent confirm = keyguard.createConfirmDeviceCredentialIntent(
                "LCH 관리자 패널", "태블릿 소유자임을 확인해 주세요.");
        if (confirm != null) {
            startActivityForResult(confirm, REQUEST_ADMIN_AUTH);
        } else {
            Toast.makeText(this, "기기 잠금 인증을 시작할 수 없습니다.", Toast.LENGTH_LONG).show();
        }
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ADMIN_AUTH) {
            if (resultCode == RESULT_OK) {
                adminUnlocked = true;
                showAdminPanel();
            } else {
                adminUnlocked = false;
                Toast.makeText(this, "인증되지 않아 관리자 패널을 열지 않았어요.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void showAdminPanel() {
        if (!adminUnlocked) {
            showSettings();
            return;
        }
        preparePage("LCH 관리자 패널", "기기 잠금 인증 완료 · 소유자 전용 미리보기");
        addInfoCard("관리자 상태", "인증됨\n관리자 화면은 태블릿의 PIN·비밀번호·패턴 인증 후에만 열립니다.");
        addInfoCard("시스템 정보", "기기: Galaxy Tab 4 Advanced (SM-T536)\n기반 시스템: Android 6.0.1\nLCH OS: 개발 미리보기");
        addInfoCard("관리 도구", "앱·설정 점검, 진단 정보, 업데이트 상태 및 개발 로그 메뉴가 준비될 예정입니다. 현재는 화면 미리보기이며 시스템 권한 변경이나 ROM 설치 기능은 실행하지 않습니다.");
        TextView back = text("‹  설정으로 돌아가기", 16, true);
        back.setPadding(14, 18, 14, 18);
        back.setBackground(rounded(0xF8FFFFFF, 20));
        back.setOnClickListener(v -> {
            adminUnlocked = false;
            showSettings();
        });
        page.addView(back);
    }

    private void addInfoCard(String heading, String body) {
        LinearLayout card = vertical();
        card.setPadding(16, 14, 16, 14);
        card.setBackground(rounded(0xF8FFFFFF, 20));
        TextView h = text(heading, 17, true);
        card.addView(h);
        TextView b = text(body, 14, false);
        b.setPadding(0, 8, 0, 0);
        card.addView(b);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 12;
        page.addView(card, p);
    }
}
