package com.lch.os.network;
import android.app.*; import android.os.*; import android.content.*; import android.net.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 TextView state,kind;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); setContentView(root);
 TextView title=new TextView(this); title.setText("LCH 네트워크"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 state=new TextView(this); state.setTextSize(21); state.setTextColor(0xff46516a); state.setPadding(0,24,0,10); root.addView(state);
 kind=new TextView(this); kind.setTextSize(16); kind.setTextColor(0xff46516a); root.addView(kind);
 Button refresh=new Button(this); refresh.setText("연결 상태 새로고침"); root.addView(refresh); refresh.setOnClickListener(v->refresh());
 addSetting(root,"Wi-Fi 설정",android.provider.Settings.ACTION_WIFI_SETTINGS);
 addSetting(root,"무선 및 네트워크 설정",android.provider.Settings.ACTION_WIRELESS_SETTINGS);
 addSetting(root,"VPN 설정",android.provider.Settings.ACTION_VPN_SETTINGS);
 refresh();
 TextView note=new TextView(this); note.setText("이 화면은 Wi-Fi나 모바일 데이터를 켜고 끄지 않습니다. 인터넷 연결 여부를 기기 설정에서 확인할 수 있도록 보여주는 미리보기입니다."); note.setTextColor(0xff718096); note.setPadding(0,22,0,0); root.addView(note);
 }
 void addSetting(LinearLayout root,String title,String action){Button b=new Button(this);b.setText(title);root.addView(b);b.setOnClickListener(v->{try{startActivity(new Intent(action));}catch(Exception e){Toast.makeText(this,"설정을 열 수 없습니다.",Toast.LENGTH_SHORT).show();}});}
 void refresh(){try{ConnectivityManager cm=(ConnectivityManager)getSystemService(CONNECTIVITY_SERVICE); NetworkInfo ni=cm.getActiveNetworkInfo(); if(ni!=null&&ni.isConnected()){state.setText("● 네트워크 연결됨"); String t=ni.getType()==ConnectivityManager.TYPE_WIFI?"Wi-Fi":ni.getType()==ConnectivityManager.TYPE_MOBILE?"모바일 데이터":"기타 연결"; kind.setText("연결 종류: "+t+"\n상태: "+ni.getState());}else{state.setText("○ 연결되지 않음");kind.setText("현재 활성 네트워크가 없습니다.");}}catch(Exception e){state.setText("상태 확인 불가");kind.setText(e.toString());}}
}
