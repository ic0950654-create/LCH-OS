package com.lch.os.appcenter;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 int ink=Color.rgb(65,75,95);
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
 TextView title=new TextView(this); title.setText("LCH 앱센터"); title.setTextSize(28); title.setTypeface(null,Typeface.BOLD); title.setTextColor(ink); root.addView(title);
 TextView sub=new TextView(this); sub.setText("LCH OS 앱 모음 · 미리보기"); sub.setTextSize(14); sub.setTextColor(ink); root.addView(sub);
 add(root,"추천 앱","LCH 파일 · 갤러리 · 음악 · 동영상","기본 앱 미리보기"); add(root,"생산성","메모 · 계산기 · 시계 · 달력","일상에 필요한 도구"); add(root,"인터넷","LCH 브라우저 · 녹음기","도구 미리보기"); add(root,"업데이트 안내","정식 앱 설치 및 업데이트는 서명과 호환성 확인 후 제공됩니다.","현재는 카탈로그 화면이며 앱 다운로드/설치 기능은 아직 없습니다.");
 }
 void add(LinearLayout p,String h,String d,String note){LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setPadding(18,15,18,15); GradientDrawable bg=new GradientDrawable(); bg.setColor(0xeeffffff); bg.setCornerRadius(24); box.setBackground(bg); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=16; p.addView(box,lp); TextView a=new TextView(this); a.setText(h); a.setTextSize(19); a.setTypeface(null,1); a.setTextColor(ink); box.addView(a); TextView c=new TextView(this); c.setText(d); c.setTextSize(15); c.setTextColor(ink); box.addView(c); TextView n=new TextView(this); n.setText(note); n.setTextSize(12); n.setTextColor(0xff718096); box.addView(n);}
}
