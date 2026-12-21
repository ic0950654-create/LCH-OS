package com.lch.os.systemui;
import android.app.*;import android.content.*;import android.os.*;import android.graphics.Color;import android.graphics.Typeface;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.widget.*;import java.text.SimpleDateFormat;import java.util.*;
public class MainActivity extends Activity{
 final int ink=0xff354254;LinearLayout shade,notifications;TextView count,timeText,dateText;boolean expanded=true;
 BroadcastReceiver updates=new BroadcastReceiver(){public void onReceive(Context c,Intent i){refreshNotifications();}};
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xffdceffa);getWindow().setNavigationBarColor(0xfffae6ef);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);build();}
 GradientDrawable bg(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
 TextView label(String s,int z,boolean bold){TextView v=new TextView(this);v.setText(s);v.setTextColor(ink);v.setTextSize(z);if(bold)v.setTypeface(Typeface.DEFAULT,1);return v;}
 LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
 LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
 void build(){ScrollView scroll=new ScrollView(this);LinearLayout root=col();root.setPadding(18,16,18,24);root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffdcf1fa,0xfffae2ed}));scroll.addView(root);setContentView(scroll);
 TextView title=label("LCH 시스템 UI",26,true);root.addView(title);TextView desc=label("빠른 설정과 알림",14,false);desc.setPadding(0,4,0,16);root.addView(desc);
 LinearLayout card=col();card.setPadding(16,16,16,16);card.setBackground(bg(0xf7ffffff,26));root.addView(card);
 LinearLayout top=row();timeText=label("",28,true);top.addView(timeText,new LinearLayout.LayoutParams(0,-2,1));Button access=new Button(this);access.setText("알림 권한");top.addView(access);access.setOnClickListener(v->open("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));card.addView(top);
 dateText=label("",14,false);dateText.setPadding(0,4,0,14);card.addView(dateText);
 LinearLayout tiles=row();addTile(tiles,"Wi-Fi","android.settings.WIFI_SETTINGS");addTile(tiles,"블루투스","android.settings.BLUETOOTH_SETTINGS");addTile(tiles,"디스플레이","android.settings.DISPLAY_SETTINGS");card.addView(tiles);
 LinearLayout tiles2=row();addTile(tiles2,"소리","android.settings.SOUND_SETTINGS");addTile(tiles2,"비행기 모드","android.settings.AIRPLANE_MODE_SETTINGS");addTile(tiles2,"배터리","android.settings.BATTERY_SAVER_SETTINGS");card.addView(tiles2);
 Button notifSettings=new Button(this);notifSettings.setText("알림 접근 권한 설정 열기");card.addView(notifSettings);notifSettings.setOnClickListener(v->open("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
 LinearLayout header=row();count=label("알림",20,true);header.addView(count,new LinearLayout.LayoutParams(0,-2,1));Button refresh=new Button(this);refresh.setText("새로고침");header.addView(refresh);refresh.setOnClickListener(v->refreshNotifications());card.addView(header);
 notifications=col();card.addView(notifications);Button clear=new Button(this);clear.setText("미리보기 목록 지우기");card.addView(clear);clear.setOnClickListener(v->{getSharedPreferences("systemui",0).edit().remove("notifs").apply();refreshNotifications();});
 TextView foot=label("알림은 사용자가 접근 권한을 허용한 뒤에만 표시됩니다. 실제 시스템 상태 표시줄을 교체하는 앱은 아닙니다.",12,false);foot.setPadding(4,14,4,0);root.addView(foot);
 updateClock();new Handler().postDelayed(new Runnable(){public void run(){updateClock();new Handler().postDelayed(this,1000);}},1000);
 }
 void addTile(LinearLayout parent,String name,String action){Button b=new Button(this);b.setText(name);parent.addView(b,new LinearLayout.LayoutParams(0,-2,1));b.setOnClickListener(v->open(action));}
 void open(String action){try{startActivity(new Intent(action));}catch(Exception e){Toast.makeText(this,"이 설정 화면을 열 수 없습니다.",Toast.LENGTH_SHORT).show();}}
 void updateClock(){Date d=new Date();timeText.setText(new SimpleDateFormat("a h:mm",Locale.KOREAN).format(d));dateText.setText(new SimpleDateFormat("yyyy년 M월 d일 EEEE",Locale.KOREAN).format(d));}
 void refreshNotifications(){notifications.removeAllViews();String data=getSharedPreferences("systemui",0).getString("notifs","");int n=0;if(!data.isEmpty()){String[] entries=data.split("\\n");for(int i=entries.length-1;i>=0;i--){String[] p=entries[i].split("\\t",3);if(p.length<3)continue;LinearLayout c=col();c.setPadding(12,10,12,10);c.setBackground(bg(0xfffff8fb,16));c.addView(label(p[0],13,true));c.addView(label(p[1],13,false));c.addView(label(p[2],10,false));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=6;notifications.addView(c,lp);n++;}}count.setText("알림 · "+n+"개");if(n==0)notifications.addView(label("표시할 알림이 없습니다. 알림 접근 권한을 허용했는지 확인해 주세요.",13,false));}
 protected void onResume(){super.onResume();refreshNotifications();try{registerReceiver(updates,new IntentFilter("com.lch.os.systemui.NOTIFICATIONS_CHANGED"));}catch(Exception ignored){}}
 protected void onPause(){try{unregisterReceiver(updates);}catch(Exception ignored){}super.onPause();}
}