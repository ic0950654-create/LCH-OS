package com.lch.os.lockscreen;
import android.app.*; import android.os.*; import android.content.Intent; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.text.SimpleDateFormat; import java.util.Date; import java.util.Locale;
public class MainActivity extends Activity {
 TextView time,date;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setGravity(Gravity.CENTER); root.setOrientation(1); root.setPadding(24,30,24,30); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffbde5ff,0xffffd9e8,0xffe9ddff})); setContentView(root);
 time=new TextView(this); time.setTextSize(64); time.setTypeface(null,1); time.setTextColor(Color.WHITE); time.setShadowLayer(5,1,2,0x66405070); time.setGravity(17); root.addView(time);
 date=new TextView(this); date.setTextSize(18); date.setTextColor(Color.WHITE); date.setGravity(17); root.addView(date);
 TextView notif=new TextView(this); notif.setText("알림 미리보기  ·  2개\n\nLCH OS  새로운 시스템 UI를 확인해 보세요.\n시스템  오늘도 좋은 하루 보내세요!"); notif.setTextSize(16); notif.setTextColor(0xff46516a); notif.setGravity(17); notif.setPadding(18,18,18,18); GradientDrawable card=new GradientDrawable(); card.setColor(0xddffffff); card.setCornerRadius(24); notif.setBackground(card); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,45,0,40); root.addView(notif,lp);
 notif.setOnClickListener(v -> openSystemUi());
 TextView open=new TextView(this); open.setText("알림 센터 열기  ›"); open.setTextSize(14); open.setTextColor(0xff46516a); open.setGravity(Gravity.CENTER); open.setPadding(16,12,16,12); GradientDrawable openBg=new GradientDrawable(); openBg.setColor(0xddffffff); openBg.setCornerRadius(22); open.setBackground(openBg); LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,-2); op.setMargins(0,0,0,22); root.addView(open,op); open.setOnClickListener(v -> openSystemUi());
 TextView hint=new TextView(this); hint.setText("화면을 위로 밀어 잠금 해제 (미리보기)"); hint.setTextColor(Color.WHITE); hint.setTextSize(15); root.addView(hint);
 final float[] startY = new float[]{0};
 root.setOnTouchListener((v,e)->{
   if(e.getAction()==MotionEvent.ACTION_DOWN){startY[0]=e.getY(); return true;}
   if(e.getAction()==MotionEvent.ACTION_UP){
     float delta=startY[0]-e.getY();
     if(delta>80){openHome();}
     else if(Math.abs(delta)<25){Toast.makeText(this,"위로 밀면 LCH 홈 미리보기가 열립니다.",Toast.LENGTH_SHORT).show();}
     return true;
   }
   return true;
 });
 update(); new Handler().postDelayed(new Runnable(){public void run(){update();new Handler().postDelayed(this,1000);}},1000);
 }
 void openSystemUi(){try{Intent i=getPackageManager().getLaunchIntentForPackage("com.lch.os.systemui");if(i==null){Toast.makeText(this,"LCH 시스템 UI 미리보기를 먼저 설치해 주세요.",Toast.LENGTH_SHORT).show();return;}startActivity(i);}catch(Exception e){Toast.makeText(this,"알림 센터를 열 수 없어요.",Toast.LENGTH_SHORT).show();}}
 void openHome(){try{Intent i=getPackageManager().getLaunchIntentForPackage("com.lch.os.launcher");if(i==null){Toast.makeText(this,"LCH 홈 미리보기를 먼저 설치해 주세요.",Toast.LENGTH_SHORT).show();return;}startActivity(i);}catch(Exception e){Toast.makeText(this,"LCH 홈을 열 수 없어요.",Toast.LENGTH_SHORT).show();}}
 void update(){time.setText(new SimpleDateFormat("HH:mm",Locale.KOREA).format(new Date()));date.setText(new SimpleDateFormat("yyyy년 M월 d일 E요일",Locale.KOREA).format(new Date()));}
}
