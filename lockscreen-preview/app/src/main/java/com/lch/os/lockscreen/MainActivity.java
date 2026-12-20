package com.lch.os.lockscreen;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.text.SimpleDateFormat; import java.util.Date; import java.util.Locale;
public class MainActivity extends Activity {
 TextView time,date;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setGravity(Gravity.CENTER); root.setOrientation(1); root.setPadding(24,30,24,30); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffbde5ff,0xffffd9e8,0xffe9ddff})); setContentView(root);
 time=new TextView(this); time.setTextSize(64); time.setTypeface(null,1); time.setTextColor(Color.WHITE); time.setShadowLayer(5,1,2,0x66405070); time.setGravity(17); root.addView(time);
 date=new TextView(this); date.setTextSize(18); date.setTextColor(Color.WHITE); date.setGravity(17); root.addView(date);
 TextView notif=new TextView(this); notif.setText("알림 미리보기\n새로운 알림이 여기에 표시됩니다."); notif.setTextSize(16); notif.setTextColor(0xff46516a); notif.setGravity(17); notif.setPadding(18,18,18,18); GradientDrawable card=new GradientDrawable(); card.setColor(0xddffffff); card.setCornerRadius(24); notif.setBackground(card); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,45,0,40); root.addView(notif,lp);
 TextView hint=new TextView(this); hint.setText("화면을 위로 밀어 잠금 해제 (미리보기)"); hint.setTextColor(Color.WHITE); hint.setTextSize(15); root.addView(hint);
 root.setOnTouchListener((v,e)->{if(e.getAction()==MotionEvent.ACTION_UP){Toast.makeText(this,"이 화면은 디자인 미리보기입니다. 실제 잠금 해제 기능은 Android 시스템이 담당합니다.",Toast.LENGTH_LONG).show();}return true;});
 update(); new Handler().postDelayed(new Runnable(){public void run(){update();new Handler().postDelayed(this,1000);}},1000);
 }
 void update(){time.setText(new SimpleDateFormat("HH:mm",Locale.KOREA).format(new Date()));date.setText(new SimpleDateFormat("yyyy년 M월 d일 E요일",Locale.KOREA).format(new Date()));}
}
