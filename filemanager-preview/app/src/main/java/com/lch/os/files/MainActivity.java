package com.lch.os.files;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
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
    private TextView selected;
    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private LinearLayout column() { LinearLayout l = new LinearLayout(this); l.setOrientation(1); return l; }
    private TextView label(String s, int size, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextColor(ink); t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(0xFFDCEFFA); getWindow().setNavigationBarColor(0xFFFAE6EF);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = column(); page.setPadding(20,18,20,24);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xFFDCEFFA,0xFFFAE6EF}));
        scroll.addView(page); setContentView(scroll);
        page.addView(label("내 파일",30,true));
        TextView sub=label("파일을 쉽고 편하게 정리해요",14,false); sub.setPadding(2,4,2,16); page.addView(sub);
        TextView search=label("⌕   파일 이름 검색",15,false); search.setPadding(15,14,15,14);
        search.setBackground(rounded(0xF8FFFFFF,22)); page.addView(search);
        TextView heading=label("저장 위치",18,true); heading.setPadding(3,20,3,8); page.addView(heading);
        addFolder(page,"📁   내부 저장공간","기기 안의 파일");
        addFolder(page,"▧   이미지","사진과 그림");
        addFolder(page,"♫   오디오","음악과 녹음");
        addFolder(page,"▤   문서","PDF와 문서 파일");
        addFolder(page,"⬇   다운로드","내려받은 파일");
        TextView choose=label("＋   파일 선택하기",16,true); choose.setGravity(Gravity.CENTER);
        choose.setPadding(14,16,14,16); choose.setBackground(rounded(0xFFDCEFFA,20));
        choose.setOnClickListener(v -> openPicker()); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.topMargin=18; page.addView(choose,p);
        selected=label("선택한 파일이 여기에 표시됩니다.",12,false); selected.setPadding(4,14,4,0); page.addView(selected);
        TextView foot=label("LCH 파일 미리보기 · 0.1.0",12,false); foot.setGravity(Gravity.CENTER); foot.setPadding(0,22,0,0); page.addView(foot);
    }
    private void addFolder(LinearLayout page,String name,String detail) {
        LinearLayout card=column(); card.setPadding(15,13,15,13); card.setBackground(rounded(0xF8FFFFFF,18));
        card.addView(label(name,16,true)); TextView d=label(detail,12,false); d.setPadding(2,4,2,0); card.addView(d);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.topMargin=7; page.addView(card,p);
    }
    private void openPicker() {
        Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("*/*"); i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try { startActivityForResult(i,10); } catch(Exception e) { Toast.makeText(this,"파일 선택기를 열 수 없습니다.",Toast.LENGTH_SHORT).show(); }
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data) {
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==10 && resultCode==RESULT_OK && data!=null && data.getData()!=null) {
            Uri uri=data.getData(); selected.setText("선택한 파일:\n"+uri.toString());
        }
    }
}
