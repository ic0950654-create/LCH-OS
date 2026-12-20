package com.lch.os.calendar;
import android.app.*;import android.os.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;import java.text.*;import java.util.*;
public class MainActivity extends Activity{
 Calendar shown=Calendar.getInstance();TextView month,events;EditText note;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(20,24,20,20);p.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
 TextView h=t("LCH 달력",30,true);p.addView(h);p.addView(t("날짜와 일정 메모를 관리해요",14,false));
 LinearLayout nav=new LinearLayout(this);Button prev=new Button(this);prev.setText("〈");Button next=new Button(this);next.setText("〉");month=t("",20,true);nav.addView(prev);nav.addView(month,new LinearLayout.LayoutParams(0,-2,1));nav.addView(next);p.addView(nav);
 prev.setOnClickListener(v->{shown.add(Calendar.MONTH,-1);draw();});next.setOnClickListener(v->{shown.add(Calendar.MONTH,1);draw();});
 TextView today=t(new SimpleDateFormat("yyyy년 M월 d일 EEEE",Locale.KOREA).format(new Date()),17,true);today.setPadding(0,18,0,8);p.addView(today);
 note=new EditText(this);note.setHint("오늘의 일정 메모");p.addView(note);Button save=new Button(this);save.setText("일정 저장");p.addView(save);events=t("",15,false);p.addView(events);
 save.setOnClickListener(v->{String s=note.getText().toString().trim();if(!s.isEmpty()){getPreferences(0).edit().putString(key(),s).apply();events.setText("저장된 일정: "+s);Toast.makeText(this,"저장했어요",0).show();}});draw();setContentView(p);}
 String key(){return "event_"+new SimpleDateFormat("yyyyMMdd").format(new Date());}
 TextView t(String s,int z,boolean b){TextView v=new TextView(this);v.setText(s);v.setTextSize(z);v.setTextColor(0xFF354254);if(b)v.setTypeface(null,1);return v;}
 void draw(){month.setText(new SimpleDateFormat("yyyy년 M월",Locale.KOREA).format(shown.getTime()));events.setText("저장된 일정: "+getPreferences(0).getString(key(),"없음"));}
}
