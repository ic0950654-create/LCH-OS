package com.lch.os.security;
import android.app.*; import android.os.*; import android.content.*; import android.provider.Settings; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout root;
 public void onCreate(Bundle b){super.onCreate(b); root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
 TextView title=new TextView(this); title.setText("LCH 보안센터"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView sub=new TextView(this); sub.setText("기기의 보안 설정을 확인하고 관리하세요."); sub.setTextSize(15); sub.setTextColor(0xff46516a); root.addView(sub);
 card("화면 잠금","PIN, 비밀번호 또는 패턴으로 화면을 보호하세요.",()->open(Settings.ACTION_SECURITY_SETTINGS));
 card("앱 권한","앱이 사용하는 권한을 Android 설정에서 확인하세요.",()->open(Settings.ACTION_APPLICATION_SETTINGS));
 card("시스템 설정","기기의 보안 및 개인정보 관련 설정을 확인하세요.",()->open(Settings.ACTION_SETTINGS));
 TextView warning=new TextView(this); warning.setText("안내: 이 미리보기는 바이러스 검사, 실시간 감시, 원격 잠금 또는 보안 상태 자동 진단을 수행하지 않습니다. 실제 보호 기능은 Android 시스템과 별도 보안 서비스가 필요합니다."); warning.setTextColor(0xff718096); warning.setPadding(4,20,4,12); root.addView(warning);
 }
 void card(String h,String d,Runnable action){LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setPadding(16,14,16,14); GradientDrawable bg=new GradientDrawable(); bg.setColor(0xeeffffff); bg.setCornerRadius(22); box.setBackground(bg); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=14; root.addView(box,lp); TextView t=new TextView(this); t.setText(h); t.setTextSize(19); t.setTypeface(null,1); t.setTextColor(0xff46516a); box.addView(t); TextView desc=new TextView(this); desc.setText(d); desc.setTextColor(0xff46516a); box.addView(desc); Button b=new Button(this); b.setText("설정 열기"); box.addView(b); b.setOnClickListener(v->action.run());}
 void open(String a){try{startActivity(new Intent(a));}catch(Exception e){Toast.makeText(this,"이 설정 화면을 열 수 없습니다.",Toast.LENGTH_SHORT).show();}}
}
