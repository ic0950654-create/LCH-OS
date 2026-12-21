package com.lch.os.settings;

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
import android.widget.EditText;
import android.widget.Button;
import android.text.InputType;

public class MainActivity extends Activity {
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
                    showEmailAuth();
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

    private void showEmailAuth() {
        preparePage("관리자 이메일 인증", "등록된 관리자 이메일로 인증하는 화면입니다.");
        addInfoCard("안내", "인증번호는 6자리이며, 실제 이메일 발송과 확인은 서버 연결 후 사용할 수 있습니다.");

        final EditText email = new EditText(this);
        email.setSingleLine(true);
        email.setHint("관리자 이메일 주소");
        email.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        email.setPadding(16, 12, 16, 12);
        email.setBackground(rounded(0xF8FFFFFF, 18));
        LinearLayout.LayoutParams fieldParams = new LinearLayout.LayoutParams(-1, -2);
        fieldParams.topMargin = 18;
        page.addView(email, fieldParams);

        final EditText code = new EditText(this);
        code.setSingleLine(true);
        code.setHint("6자리 인증번호");
        code.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        code.setMaxLength(6);
        code.setPadding(16, 12, 16, 12);
        code.setBackground(rounded(0xF8FFFFFF, 18));
        LinearLayout.LayoutParams codeParams = new LinearLayout.LayoutParams(-1, -2);
        codeParams.topMargin = 10;
        page.addView(code, codeParams);

        Button send = new Button(this);
        send.setText("인증번호 보내기");
        page.addView(send, new LinearLayout.LayoutParams(-1, -2));
        send.setOnClickListener(v -> {
            String address = email.getText().toString().trim();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(address).matches()) {
                email.setError("이메일 주소를 확인해 주세요.");
                return;
            }
            Toast.makeText(this, "화면은 준비됐어요. 실제 이메일 발송 서버는 아직 연결되지 않았어요.", Toast.LENGTH_LONG).show();
        });

        Button verify = new Button(this);
        verify.setText("인증하고 관리자 패널 열기");
        page.addView(verify, new LinearLayout.LayoutParams(-1, -2));
        verify.setOnClickListener(v -> {
            if (code.getText().toString().trim().length() != 6) {
                code.setError("6자리 인증번호를 입력해 주세요.");
                return;
            }
            Toast.makeText(this, "인증 서버 연결 전이라 관리자 패널을 열 수 없어요.", Toast.LENGTH_LONG).show();
        });

        Button preview = new Button(this);
        preview.setText("관리자 패널 화면 미리보기");
        page.addView(preview, new LinearLayout.LayoutParams(-1, -2));
        preview.setOnClickListener(v -> showAdminPreview());

        TextView back = text("‹  설정으로 돌아가기", 16, true);
        back.setPadding(14, 18, 14, 18);
        back.setOnClickListener(v -> showSettings());
        page.addView(back);
    }

    private void showAdminPreview() {
        preparePage("LCH 관리자 패널", "문제 신고 관리 · 화면 미리보기");
        addInfoCard("미리보기 안내", "아래 신고는 화면 확인용 예시입니다. 실제 사용자 신고나 서버 자료가 아닙니다. 이메일 인증과 서버 연결은 아직 완료되지 않았습니다.");

        LinearLayout filters = new LinearLayout(this);
        filters.setOrientation(LinearLayout.HORIZONTAL);
        filters.setPadding(0, 8, 0, 8);
        String[] categories = {"전체", "시스템", "앱", "보안", "호환성"};
        String[][] samples = {
            {"보안", "잠금 화면에서 알림 표시 설정이 저장되지 않아요.", "신규"},
            {"앱", "갤러리에서 사진 정렬이 바뀌지 않아요.", "확인 중"},
            {"호환성", "일부 화면의 글자가 작게 보여요.", "신규"},
            {"시스템", "홈 화면을 열 때 잠깐 느려져요.", "해결 예정"},
            {"앱", "메모 앱에서 긴 글을 저장할 때 오류가 나요.", "확인 중"}
        };
        LinearLayout reportList = vertical();
        page.addView(text("신고 필터", 18, true));
        page.addView(filters);
        page.addView(reportList);

        for (String category : categories) {
            Button filter = new Button(this);
            filter.setText(category);
            filters.addView(filter, new LinearLayout.LayoutParams(0, -2, 1));
            filter.setOnClickListener(v -> {
                reportList.removeAllViews();
                int shown = 0;
                for (String[] sample : samples) {
                    if (!category.equals("전체") && !category.equals(sample[0])) continue;
                    LinearLayout card = vertical();
                    card.setPadding(16, 14, 16, 14);
                    card.setBackground(rounded(0xF8FFFFFF, 20));
                    card.addView(text(sample[0] + " · " + sample[2], 16, true));
                    TextView detail = text(sample[1], 14, false);
                    detail.setPadding(0, 8, 0, 0);
                    card.addView(detail);
                    LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
                    p.topMargin = 10;
                    reportList.addView(card, p);
                    shown++;
                }
                if (shown == 0) reportList.addView(text("해당 신고가 없습니다.", 14, false));
            });
        }
        filters.getChildAt(0).performClick();
        addInfoCard("관리 기능", "현재 카테고리 필터는 예시 신고에만 작동합니다. 실제 신고 조회, 상태 변경, 답변 및 수정 업데이트 연결은 관리자 인증 서버 배포 후 연결할 예정입니다.");
        TextView back = text("‹  인증 화면으로 돌아가기", 16, true);
        back.setPadding(14, 18, 14, 18);
        back.setOnClickListener(v -> showEmailAuth());
        page.addView(back);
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
