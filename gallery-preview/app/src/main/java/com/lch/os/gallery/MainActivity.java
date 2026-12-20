package com.lch.os.gallery;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int ink=Color.rgb(53,66,84);
    private ImageView preview;
    private TextView info;
    private GradientDrawable rounded(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    private TextView label(String s,int z,boolean b){TextView t=new TextView(this);t.setText(s);t.setTextColor(ink);t.setTextSize(z);if(b)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    @Override public void onCreate(Bundle b){
        super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        ScrollView scroll=new ScrollView(this);LinearLayout page=column();page.setPadding(20,18,20,24);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
        scroll.addView(page);setContentView(scroll);
        page.addView(label("갤러리",30,true));TextView sub=label("소중한 순간을 한곳에 모아요",14,false);sub.setPadding(2,4,2,16);page.addView(sub);
        TextView tabs=label("사진      앨범      즐겨찾기",15,true);tabs.setPadding(14,14,14,14);tabs.setBackground(rounded(0xF8FFFFFF,20));page.addView(tabs);
        TextView section=label("최근 사진",18,true);section.setPadding(3,20,3,8);page.addView(section);
        preview=new ImageView(this);preview.setBackground(rounded(0xF8FFFFFF,22));preview.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams imageP=new LinearLayout.LayoutParams(-1,360);page.addView(preview,imageP);
        TextView empty=label("아직 선택한 사진이 없어요.",13,false);empty.setGravity(Gravity.CENTER);empty.setPadding(0,12,0,12);page.addView(empty);
        TextView pick=label("＋   사진 가져오기",16,true);pick.setGravity(Gravity.CENTER);pick.setPadding(14,16,14,16);pick.setBackground(rounded(0xFFDCEFFA,20));
        pick.setOnClickListener(v->chooseImage());LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=12;page.addView(pick,p);
        info=label("사진을 선택하면 여기에 표시됩니다.",12,false);info.setPadding(4,12,4,0);page.addView(info);
        TextView foot=label("LCH 갤러리 미리보기 · 0.1.0",12,false);foot.setGravity(Gravity.CENTER);foot.setPadding(0,22,0,0);page.addView(foot);
    }
    private void chooseImage(){
        Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("image/*");i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try{startActivityForResult(i,20);}catch(Exception e){Toast.makeText(this,"사진 선택기를 열 수 없습니다.",Toast.LENGTH_SHORT).show();}
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==20&&resultCode==RESULT_OK&&data!=null&&data.getData()!=null){
            Uri uri=data.getData();try{preview.setImageURI(uri);info.setText("선택한 사진: "+uri.toString());}
            catch(Exception e){Toast.makeText(this,"사진을 표시하지 못했습니다.",Toast.LENGTH_SHORT).show();}
        }
    }
}
