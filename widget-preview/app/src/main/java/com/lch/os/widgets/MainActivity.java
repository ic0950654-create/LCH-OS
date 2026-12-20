package com.lch.os.widgets;
import android.app.*; import android.os.*; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.text.SimpleDateFormat; import java.util.Date; import java.util.Locale;
public class MainActivity extends Activity {
 LinearLayout root; TextView clock,date;
 public void onCreate(Bundle b){super.onCreate(b); root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
 TextView title=new TextView(this); title.setText("LCH 위젯 센터"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView intro=new TextView(this); intro.setText("홈 화면에 놓을 위젯 디자인 미리보기"); intro.setTextColor(0xff46516a); intro.setPadding(0,5,0,15); root.addView(intro);
 LinearLayout time=card(); clock=new TextView(this); clock.setTextSize(36); clock.setTypeface(null,1); clock.setTextColor(0xff46516a); clock.setText(new SimpleDateFormat("HH:mm",Locale.KOREA).format(new Date())); time.addView(clock); date=new TextView(this); date.setTextSize(15); date.setTextColor(0xff667085); date.setText(new SimpleDateFormat("yyyy년 M월 d일 E요일",Locale.KOREA).format(new Date())); time.addView(date);
 addCard("날씨 위젯","날씨 정보 연결 전 · 예시 화면");
 addCard("일정 위젯","오늘의 일정이 여기에 표시됩니다.");
 addCard("메모 위젯","빠르게 적어 둔 메모를 표시합니다.");
 addCard("음악 위젯","재생 중인 음악과 재생 버튼을 표시합니다.");
 new Handler().postDelayed(new Runnable(){public void run(){if(clock!=null){clock.setText(new SimpleDateFormat("HH:mm",Locale.KOREA).format(new Date()));new Handler().postDelayed(this,1000);}}},1000);
 }
 LinearLayout card(){LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setPadding(18,16,18,16); GradientDrawable bg=new GradientDrawable(); bg.setColor(0xeeffffff); bg.setCornerRadius(24); box.setBackground(bg); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=12; root.addView(box,lp); return box;}
 void addCard(String h,String d){LinearLayout c=card(); TextView a=new TextView(this); a.setText(h); a.setTextSize(19); a.setTypeface(null,1); a.setTextColor(0xff46516a); c.addView(a); TextView b=new TextView(this); b.setText(d); b.setTextSize(15); b.setTextColor(0xff667085); c.addView(b);}
}
