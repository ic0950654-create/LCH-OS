package com.lch.os.launcher;

import android.app.Activity;
import android.os.Bundle;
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

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(205, 231, 250));
        getWindow().setNavigationBarColor(Color.rgb(255, 247, 251));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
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

    private void showHome() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 28, 24, 20);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(195, 232, 250), Color.rgb(250, 222, 237), Color.rgb(255, 248, 251)}));
        setContentView(root);

        TextView brand = text("LCH OS", 18, ink, true);
        root.addView(brand);

        TextView date = text(new SimpleDateFormat("yyyy년 M월 d일  EEEE", Locale.KOREAN).format(new Date()), 15, ink, false);
        LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(-1, -2);
        dp.topMargin = 48;
        root.addView(date, dp);

        TextView clock = text(new SimpleDateFormat("a h:mm", Locale.KOREAN).format(new Date()), 42, ink, true);
        root.addView(clock);

        TextView greeting = text("오늘도 반가워요!", 17, ink, false);
        LinearLayout.LayoutParams gp = new LinearLayout.LayoutParams(-1, -2);
        gp.topMargin = 8;
        root.addView(greeting, gp);

        TextView search = text("⌕   앱과 설정 검색", 16, ink, false);
        search.setPadding(20, 15, 20, 15);
        search.setBackground(shape(Color.argb(210,255,255,255), 32));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 32;
        root.addView(search, sp);
        search.setOnClickListener(v -> Toast.makeText(this, "검색 기능은 다음 버전에서 준비할게요.", Toast.LENGTH_SHORT).show());

        TextView label = text("자주 사용하는 앱", 16, ink, true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = 34;
        root.addView(label, lp);

        String[][] apps = {{"▣","파일"},{"▧","사진"},{"♫","음악"},{"⚙","설정"}};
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
            tile.setOnClickListener(v -> Toast.makeText(this, app[1] + " 앱은 아직 준비 중이에요.", Toast.LENGTH_SHORT).show());
        }

        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(1, 0, 1));
        TextView dock = text("  ◉       ▦       ◉       ⚙       ", 22, ink, true);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(12, 15, 12, 15);
        dock.setBackground(shape(Color.argb(205,255,255,255), 28));
        root.addView(dock);
        TextView note = text("LCH 홈 미리보기 · 0.1.0", 11, Color.DKGRAY, false);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = 8;
        root.addView(note, np);
    }
}
