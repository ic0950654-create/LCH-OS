package com.lch.os.desktop;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.text.SimpleDateFormat; import java.util.Date; import java.util.Locale;
public class MainActivity extends Activity {
 LinearLayout root,area; TextView clock;
 public void onCreate(Bundle b){super.onCreate(b); root=new LinearLayout(this); root.setOrientation(1); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffb9ddf5,0xffe8d8f0,0xffffe1e8})); setContentView(root);
 LinearLayout bar=new LinearLayout(this); bar.setPadding(12,8,12,8); bar.setGravity(Gravity.CENTER_VERTICAL); bar.setBackgroundColor(0xddffffff); root.addView(bar,new LinearLayout.LayoutParams(-1,56));
 TextView brand=new TextView(this); brand.setText("LCH Desktop"); brand.setTextSize(18); brand.setTypeface(null,1); brand.setTextColor(0xff46516a); bar.addView(brand,new LinearLayout.LayoutParams(0,-2,1));
 clock=new TextView(this); clock.setTextColor(0xff46516a); bar.addView(clock); area=new LinearLayout(this); area.setOrientation(1); area.setPadding(14,16,14,14); root.addView(area,new LinearLayout.LayoutParams(-1,0,1));
 TextView welcome=new TextView(this); welcome.setText("안녕하세요!\nLCH 데스크톱 미리보기"); welcome.setTextSize(24); welcome.setTypeface(null,1); welcome.setTextColor(0xff46516a); area.addView(welcome);
 addWindow("파일","파일 관리자 창 예시"); addWindow("메모","메모 창 예시"); addWindow("설정","설정 창 예시");
 LinearLayout dock=new LinearLayout(this); dock.setGravity(Gravity.CENTER); dock.setPadding(8,8,8,8); dock.setBackgroundColor(0xddffffff); root.addView(dock); for(String s:new String[]{"홈","파일","브라우저","설정"}){Button navButton=new Button(this);navButton.setText(s);dock.addView(navButton);}
 tick(); new Handler().postDelayed(new Runnable(){public void run(){tick();new Handler().postDelayed(this,1000);}},1000);
 }
 void addWindow(String a,String b){LinearLayout w=new LinearLayout(this);w.setOrientation(1);w.setPadding(12,10,12,10);GradientDrawable bg=new GradientDrawable();bg.setColor(0xeeffffff);bg.setCornerRadius(16);w.setBackground(bg);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=10;area.addView(w,p);TextView t=new TextView(this);t.setText("▰ "+a);t.setTextSize(17);t.setTypeface(null,1);t.setTextColor(0xff46516a);w.addView(t);TextView d=new TextView(this);d.setText(b);d.setTextColor(0xff667085);w.addView(d);}
 void tick(){clock.setText(new SimpleDateFormat("HH:mm",Locale.KOREA).format(new Date()));}
}