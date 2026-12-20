package com.lch.os.update;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 TextView status;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); setContentView(root);
 TextView title=new TextView(this); title.setText("LCH 업데이트 센터"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView version=new TextView(this); version.setText("설치된 LCH OS 버전\nLCH OS Preview 0.1"); version.setTextSize(18); version.setTextColor(0xff46516a); version.setPadding(0,22,0,18); root.addView(version);
 status=new TextView(this); status.setText("업데이트 상태: 확인 전"); status.setTextSize(16); status.setTextColor(0xff46516a); root.addView(status);
 Button check=new Button(this); check.setText("업데이트 확인"); root.addView(check); check.setOnClickListener(v->status.setText("현재 미리보기에서는 업데이트 서버가 연결되지 않았습니다. 정식 업데이트는 서명된 패키지와 기기 호환성 검증 후 제공됩니다."));
 TextView note=new TextView(this); note.setText("주의: 이 앱은 업데이트를 다운로드하거나 설치하지 않습니다. 확인되지 않은 ROM이나 부팅 이미지를 설치하지 마세요."); note.setTextColor(0xff718096); note.setPadding(0,20,0,0); root.addView(note);
 }
}
