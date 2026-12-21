package com.lch.os.lockscreen;
import android.app.*; import android.os.*; import android.content.Intent; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.text.SimpleDateFormat; import java.util.Date; import java.util.Locale;
public class MainActivity extends Activity {
 TextView time,date,battery; Handler handler=new Handler(); boolean batteryRegistered=false; android.content.BroadcastReceiver batteryReceiver=new android.content.BroadcastReceiver(){public void onReceive(android.content.Context c,Intent i){int level=i.getIntExtra("level",-1),scale=i.getIntExtra("scale",100);if(battery!=null&&level>=0&&scale>0)battery.setText("▰  배터리\\n"+(level*100/scale)+"%");}}; Runnable ticker=new Runnable(){public void run(){update();handler.postDelayed(this,1000);}};
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setGravity(Gravity.CENTER); root.setOrientation(1); root.setPadding(24,30,24,30); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffbde5ff,0xffffd9e8,0xffe9ddff})); setContentView(root);
 time=new TextView(this); time.setTextSize(64); time.setTypeface(null,1); time.setTextColor(Color.WHITE); time.setShadowLayer(5,1,2,0x66405070); time.setGravity(17); root.addView(time);
 date=new TextView(this); date.setTextSize(18); date.setTextColor(Color.WHITE); date.setGravity(17); root.addView(date);
 LinearLayout widgets=new LinearLayout(this); widgets.setOrientation(0); LinearLayout.LayoutParams wp=new LinearLayout.LayoutParams(-1,-2); wp.setMargins(0,22,0,8); root.addView(widgets,wp);
 TextView weather=widgetCard("☀  날씨","정보 연결 전\n맑음 · 예시");
 battery=widgetCard("▰  배터리","확인 중...");
 TextView agenda=widgetCard("▦  일정","오늘의 일정\n등록된 일정 없음");
 widgets.addView(weather,new LinearLayout.LayoutParams(0,-2,1)); widgets.addView(battery,new LinearLayout.LayoutParams(0,-2,1));
 agenda.setOnClickListener(v -> openWidgetCenter()); weather.setOnClickListener(v -> openWidgetCenter()); battery.setOnClickListener(v -> openWidgetCenter());
 LinearLayout.LayoutParams agp=new LinearLayout.LayoutParams(-1,-2); agp.setMargins(0,8,0,0); root.addView(agenda,agp);
 TextView notif=new TextView(this); notif.setText("알림 미리보기  ·  2개\n\nLCH OS  새로운 시스템 UI를 확인해 보세요.\n시스템  오늘도 좋은 하루 보내세요!"); notif.setTextSize(16); notif.setTextColor(0xff46516a); notif.setGravity(17); notif.setPadding(18,18,18,18); GradientDrawable card=new GradientDrawable(); card.setColor(0xddffffff); card.setCornerRadius(24); notif.setBackground(card); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,45,0,40); root.addView(notif,lp);
 notif.setOnClickListener(v -> openSystemUi());
 TextView open=new TextView(this); open.setText("알림 센터 열기  ›"); open.setTextSize(14); open.setTextColor(0xff46516a); open.setGravity(Gravity.CENTER); open.setPadding(16,12,16,12); GradientDrawable openBg=new GradientDrawable(); openBg.setColor(0xddffffff); openBg.setCornerRadius(22); open.setBackground(openBg); LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,-2); op.setMargins(0,0,0,22); root.addView(open,op); open.setOnClickListener(v -> openSystemUi());
 TextView hint=new TextView(this); hint.setText("화면을 위로 밀거나 아래 버튼을 눌러 홈 미리보기 열기"); hint.setTextColor(Color.WHITE); hint.setTextSize(15); root.addView(hint);
 TextView home=new TextView(this); home.setText("LCH 홈 열기  ↑"); home.setTextSize(15); home.setTextColor(0xff46516a); home.setGravity(Gravity.CENTER); home.setPadding(18,13,18,13); GradientDrawable hb=new GradientDrawable(); hb.setColor(0xddffffff); hb.setCornerRadius(22); home.setBackground(hb); LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2); hp.setMargins(0,14,0,0); root.addView(home,hp); home.setOnClickListener(v -> openHome());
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
 updateBattery(); registerReceiver(null,new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED));
 update(); new Handler().postDelayed(new Runnable(){public void run(){update();new Handler().postDelayed(this,1000);}},1000);
 }
 void openSystemUi(){try{Intent i=getPackageManager().getLaunchIntentForPackage("com.lch.os.systemui");if(i==null){Toast.makeText(this,"LCH 시스템 UI 미리보기를 먼저 설치해 주세요.",Toast.LENGTH_SHORT).show();return;}startActivity(i);}catch(Exception e){Toast.makeText(this,"알림 센터를 열 수 없어요.",Toast.LENGTH_SHORT).show();}}
 void openHome(){try{Intent i=getPackageManager().getLaunchIntentForPackage("com.lch.os.launcher");if(i==null){Toast.makeText(this,"LCH 홈 미리보기를 먼저 설치해 주세요.",Toast.LENGTH_SHORT).show();return;}startActivity(i);}catch(Exception e){Toast.makeText(this,"LCH 홈을 열 수 없어요.",Toast.LENGTH_SHORT).show();}}
 TextView widgetCard(String title,String body){TextView t=new TextView(this);t.setText(title+"\n"+body);t.setTextSize(13);t.setTextColor(0xff46516a);t.setGravity(Gravity.CENTER);t.setPadding(10,16,10,16);GradientDrawable g=new GradientDrawable();g.setColor(0xddffffff);g.setCornerRadius(20);t.setBackground(g);return t;}
 void openWidgetCenter(){try{Intent i=getPackageManager().getLaunchIntentForPackage("com.lch.os.widgets");if(i==null){Toast.makeText(this,"LCH 위젯 센터 미리보기를 먼저 설치해 주세요.",Toast.LENGTH_SHORT).show();return;}startActivity(i);}catch(Exception e){Toast.makeText(this,"위젯 센터를 열 수 없어요.",Toast.LENGTH_SHORT).show();}}
 void updateBattery(){try{Intent i=registerReceiver(null,new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED));if(i!=null)batteryReceiver.onReceive(this,i);if(!batteryRegistered){registerReceiver(batteryReceiver,new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED));batteryRegistered=true;}}catch(Exception ignored){}}
 void update(){time.setText(new SimpleDateFormat("HH:mm",Locale.KOREA).format(new Date()));date.setText(new SimpleDateFormat("yyyy년 M월 d일 E요일",Locale.KOREA).format(new Date()));}
 @Override protected void onResume(){super.onResume();handler.removeCallbacks(ticker);handler.post(ticker);updateBattery();}
 @Override protected void onPause(){handler.removeCallbacks(ticker);if(batteryRegistered){try{unregisterReceiver(batteryReceiver);}catch(Exception ignored){}batteryRegistered=false;}super.onPause();}
}
