package com.lch.os.settings;

import android.app.Activity;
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

        ScrollView scroll = new ScrollView(this);
        LinearLayout page = vertical();
        page.setPadding(20, 18, 20, 28);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{blue, pink}));
        scroll.addView(page);
        setContentView(scroll);

        TextView title = text("설정", 30, true);
        page.addView(title);
        TextView subtitle = text("LCH OS를 내 방식대로 꾸며 보세요", 14, false);
        subtitle.setPadding(2, 4, 2, 16);
        page.addView(subtitle);

        TextView search = text("⌕   설정 검색", 15, false);
        search.setPadding(16, 14, 16, 14);
        search.setBackground(rounded(0xF8FFFFFF, 22));
        page.addView(search);

        addSection(page, "연결", new String[]{"◉   Wi-Fi", "ᛒ   Bluetooth", "✈   비행기 모드"});
        addSection(page, "기기", new String[]{"☼   디스플레이", "♫   소리와 진동", "▣   저장공간", "▰   배터리"});
        addSection(page, "개인 설정", new String[]{"◐   테마와 배경화면", "⌑   글꼴과 화면 크기", "◷   날짜와 시간"});
        addSection(page, "보안 및 시스템", new String[]{"♢   개인정보 보호", "♧   앱과 권한", "⟳   시스템 업데이트", "ⓘ   태블릿 정보"});

        TextView foot = text("LCH OS 설정 미리보기 · 0.1.0", 12, false);
        foot.setGravity(Gravity.CENTER);
        foot.setPadding(0, 18, 0, 0);
        page.addView(foot);
    }

    private void addSection(LinearLayout page, String heading, String[] rows) {
        TextView h = text(heading, 17, true);
        h.setPadding(4, 22, 4, 8);
        page.addView(h);
        LinearLayout card = vertical();
        card.setBackground(rounded(0xF8FFFFFF, 22));
        for (int i = 0; i < rows.length; i++) {
            final String name = rows[i];
            TextView item = text(name + "                                  ›", 15, false);
            item.setPadding(16, 15, 14, 15);
            item.setOnClickListener(v -> Toast.makeText(this,
                    name.trim() + " 기능은 통합 준비 중입니다.", Toast.LENGTH_SHORT).show());
            card.addView(item);
            if (i < rows.length - 1) {
                View line = new View(this);
                line.setBackgroundColor(0xFFEAF0F4);
                card.addView(line, new LinearLayout.LayoutParams(-1, 1));
            }
        }
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        page.addView(card, p);
    }
}
