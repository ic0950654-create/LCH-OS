package com.lch.os.clock;
import android.app.*;import android.os.*;import android.graphics.Typeface;import android.graphics.drawable.*;import android.view.*;import android.widget.*;
public class MainActivity extends Activity{
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setGravity(Gravity.CENTER);p.setPadding(22,24,22,24);p.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
 TextView h=new TextView(this);h.setText("LCH 시계");h.setTextSize(30);h.setTextColor(0xFF354254);h.setTypeface(null,1);p.addView(h);
 TextClock time=new TextClock(this);time.setFormat24Hour("HH:mm:ss");time.setFormat12Hour("h:mm:ss a");time.setTextSize(54);time.setTextColor(0xFF536F91);time.setTypeface(Typeface.DEFAULT,Typeface.BOLD);time.setGravity(Gravity.CENTER);time.setPadding(12,60,12,24);p.addView(time);
 TextClock date=new TextClock(this);date.setFormat24Hour("yyyy년 M월 d일 EEEE");date.setFormat12Hour("yyyy년 M월 d일 EEEE");date.setTextSize(18);date.setTextColor(0xFF354254);date.setGravity(Gravity.CENTER);p.addView(date);
 TextView card=new TextView(this);card.setText("오늘도 좋은 하루 보내세요!");card.setTextSize(17);card.setTextColor(0xFF354254);card.setGravity(Gravity.CENTER);card.setPadding(20,24,20,24);GradientDrawable bg=new GradientDrawable();bg.setColor(0xF8FFFFFF);bg.setCornerRadius(24);card.setBackground(bg);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.topMargin=45;p.addView(card,cp);
 TextView note=new TextView(this);note.setText("기기의 현재 시간과 날짜를 표시합니다.");note.setTextSize(13);note.setTextColor(0xFF536579);note.setGravity(Gravity.CENTER);note.setPadding(0,24,0,0);p.addView(note);
 TextView foot=new TextView(this);foot.setText("LCH 시계 미리보기 · 0.1.0");foot.setTextColor(0xFF536579);foot.setPadding(0,50,0,0);p.addView(foot);setContentView(p);}
}
