package com.lch.os.systemtools;
import android.app.*; import android.os.*; import android.content.*; import android.provider.Settings; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout root;
 public void onCreate(Bundle b){super.onCreate(b); root=new LinearLayout(this); root.setOrientation(1); root.setPadding(20,22,20,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
 TextView title=new TextView(this); title.setText("LCH 설정 확장"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView sub=new TextView(this); sub.setText("기기의 실제 Android 설정 화면으로 이동합니다."); sub.setTextColor(0xff667085); sub.setPadding(0,4,0,12); root.addView(sub);
 item("연결","Wi-Fi · Bluetooth · 모바일 네트워크",Settings.ACTION_WIRELESS_SETTINGS);
 item("디스플레이","밝기 · 화면 꺼짐 시간 · 글자 크기",Settings.ACTION_DISPLAY_SETTINGS);
 item("소리와 진동","벨소리 · 알림 · 미디어 음량",Settings.ACTION_SOUND_SETTINGS);
 item("접근성","화면 읽기 · 확대 · 글자 표시",Settings.ACTION_ACCESSIBILITY_SETTINGS);
 item("개인정보 보호","권한 · 개인정보 관련 설정",Settings.ACTION_PRIVACY_SETTINGS);
 item("앱 관리","설치된 앱 · 앱 정보 · 권한",Settings.ACTION_APPLICATION_SETTINGS);
 item("저장공간","저장공간 사용량과 관리",Settings.ACTION_INTERNAL_STORAGE_SETTINGS);
 item("날짜와 시간","시간대 · 날짜 · 시간 설정",Settings.ACTION_DATE_SETTINGS);
 item("언어와 입력","언어 · 키보드 및 입력 방식",Settings.ACTION_INPUT_METHOD_SETTINGS);
 item("기기 정보","Android 버전과 기기 정보",Settings.ACTION_DEVICE_INFO_SETTINGS);
 TextView foot=new TextView(this); foot.setText("기기 제조사와 Android 버전에 따라 일부 설정 메뉴가 다르게 보이거나 열리지 않을 수 있습니다."); foot.setTextColor(0xff667085); foot.setPadding(4,18,4,8); root.addView(foot);
 }
 void item(String h,String d,String action){LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setPadding(15,12,15,12); GradientDrawable bg=new GradientDrawable(); bg.setColor(0xeeffffff); bg.setCornerRadius(20); box.setBackground(bg); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=10; root.addView(box,lp); TextView t=new TextView(this); t.setText(h); t.setTextSize(18); t.setTypeface(null,1); t.setTextColor(0xff46516a); box.addView(t); TextView s=new TextView(this); s.setText(d); s.setTextColor(0xff667085); box.addView(s); Button b=new Button(this); b.setText("열기"); box.addView(b); b.setOnClickListener(v->{try{startActivity(new Intent(action));}catch(Exception e){Toast.makeText(this,"이 메뉴는 이 기기에서 지원되지 않을 수 있어요.",Toast.LENGTH_SHORT).show();}});}
}
