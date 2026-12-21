package com.lch.os.mail;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(53, 66, 84);
    private final int blue = Color.rgb(220, 241, 250);
    private final int pink = Color.rgb(250, 226, 237);
    private LinearLayout page;
    private String folder = "받은편지함";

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

    private TextView label(String value, int size, boolean bold) {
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
        showInbox();
    }

    private void base(String title, String subtitle) {
        ScrollView scroll = new ScrollView(this);
        page = vertical();
        page.setPadding(18, 18, 18, 28);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{blue, pink}));
        scroll.addView(page);
        setContentView(scroll);
        page.addView(label(title, 30, true));
        TextView sub = label(subtitle, 13, false);
        sub.setPadding(2, 5, 2, 16);
        page.addView(sub);
    }

    private void showInbox() {
        base("LCH Mail", "나의 LCH 이메일 공간");
        TextView address = label("로그인 전 · 아이디@lchos.com (주소 형식 미리보기)", 13, true);
        address.setPadding(14, 13, 14, 13);
        address.setBackground(rounded(0xF8FFFFFF, 18));
        page.addView(address);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        addTab(tabs, "받은편지함");
        addTab(tabs, "보낸편지함");
        addTab(tabs, "임시보관함");
        page.addView(tabs);

        Button compose = new Button(this);
        compose.setText("✎  새 메일 작성");
        page.addView(compose, new LinearLayout.LayoutParams(-1, -2));
        compose.setOnClickListener(v -> showCompose());

        if ("받은편지함".equals(folder)) {
            addMail("LCH 안내", "LCH 메일에 오신 것을 환영합니다.", "오늘");
            addMail("관리자 인증", "관리자 인증 메일이 이곳에 표시됩니다.", "미리보기");
        } else if ("보낸편지함".equals(folder)) {
            addMail("보낸 메일이 없습니다", "메일 서버 연결 후 보낸 메일이 표시됩니다.", "");
        } else {
            String draftSubject=getPreferences(0).getString("draft_subject","");
            String draftBody=getPreferences(0).getString("draft_body","");
            if(draftSubject.isEmpty()&&draftBody.isEmpty()) addMail("임시 메일이 없습니다", "작성 중 저장한 메일이 표시됩니다.", "");
            else addMail("임시저장: "+(draftSubject.isEmpty()?"제목 없음":draftSubject), draftBody, "이 기기에 저장됨");
        }

        TextView note = label("현재는 화면 미리보기입니다. 실제 로그인·메일 송수신은 메일 서버 연결 후 사용할 수 있습니다.", 12, false);
        note.setPadding(4, 20, 4, 0);
        page.addView(note);
    }

    private void addTab(LinearLayout row, String name) {
        Button b = new Button(this);
        b.setText(name);
        b.setTextSize(10);
        row.addView(b, new LinearLayout.LayoutParams(0, -2, 1));
        b.setOnClickListener(v -> { folder = name; showInbox(); });
    }

    private void addMail(String title, String body, String time) {
        LinearLayout card = vertical();
        card.setPadding(15, 13, 15, 13);
        card.setBackground(rounded(0xF8FFFFFF, 18));
        TextView h = label(title, 16, true);
        card.addView(h);
        TextView b = label(body, 13, false);
        b.setPadding(0, 5, 0, 0);
        card.addView(b);
        TextView t = label(time, 11, false);
        t.setGravity(Gravity.RIGHT);
        card.addView(t);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 10;
        page.addView(card, p);
    }

    private void showCompose() {
        base("새 메일", "메일 작성 미리보기");
        EditText to = field("받는 사람 · name@lchos.com");
        to.setText(getPreferences(0).getString("draft_to",""));
        page.addView(to);
        EditText subject = field("제목");
        subject.setText(getPreferences(0).getString("draft_subject",""));
        page.addView(subject);
        EditText body = field("내용을 입력하세요");
        body.setText(getPreferences(0).getString("draft_body",""));
        body.setMinLines(7);
        body.setGravity(Gravity.TOP);
        page.addView(body);
        Button attach = new Button(this);
        attach.setText("첨부파일 (서버 연결 후 지원)");
        page.addView(attach);
        Button draft = new Button(this);
        draft.setText("임시저장");
        page.addView(draft);
        draft.setOnClickListener(v -> {
            getPreferences(0).edit().putString("draft_to",to.getText().toString()).putString("draft_subject",subject.getText().toString()).putString("draft_body",body.getText().toString()).apply();
            Toast.makeText(this,"임시 메일을 이 기기에 저장했어요.",Toast.LENGTH_SHORT).show();
        });
        Button send = new Button(this);
        send.setText("보내기");
        page.addView(send);
        send.setOnClickListener(v -> Toast.makeText(this, "메일 서버 설정은 나중에 진행하기로 했어요. 지금은 임시저장만 가능해요.", Toast.LENGTH_LONG).show());
        Button back = new Button(this);
        back.setText("돌아가기");
        page.addView(back);
        back.setOnClickListener(v -> showInbox());
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(ink);
        e.setPadding(14, 10, 14, 10);
        e.setBackground(rounded(0xF8FFFFFF, 16));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 9;
        e.setLayoutParams(p);
        return e;
    }
}
