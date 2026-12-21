package com.lch.os.theme;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout root; TextView sample; int[][] palettes={{0xffe5f4ff,0xffffeaf1},{0xffe5f7ed,0xffd9f0ff},{0xfffff0d9,0xffffe0e8},{0xff252b3a,0xff45415d}};
 public void onCreate(Bundle b){super.onCreate(b); root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); setContentView(root); apply(0);
 TextView title=new TextView(this); title.setText("LCH 테마 센터"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView intro=new TextView(this); intro.setText("원하는 분위기를 선택해 미리보세요."); intro.setTextSize(15); intro.setTextColor(0xff46516a); intro.setPadding(0,6,0,18); root.addView(intro);
 TextView current=new TextView(this); current.setTextSize(14); current.setTextColor(0xff46516a); current.setPadding(0,0,0,12); root.addView(current);
 sample=new TextView(this); sample.setText("LCH OS\n오늘도 좋은 하루!\n둥근 카드와 파스텔 색상의 미리보기"); sample.setTextSize(20); sample.setTextColor(0xff46516a); sample.setGravity(17); sample.setPadding(12,30,12,30); root.addView(sample,new LinearLayout.LayoutParams(-1,-2));
 String[] names={"하늘빛 파스텔","민트 가든","피치 핑크","나이트 퍼플"};
 for(int i=0;i<names.length;i++){final int k=i; Button btn=new Button(this); btn.setText(names[i]); root.addView(btn); btn.setOnClickListener(v->{apply(k); getPreferences(0).edit().putInt("theme",k).apply(); current.setText("현재 선택: "+names[k]);});}
 int saved=getPreferences(0).getInt("theme",0); apply(saved); current.setText("현재 선택: "+names[saved]);
 Button reset=new Button(this);reset.setText("기본 테마로 초기화");root.addView(reset);reset.setOnClickListener(v->{getPreferences(0).edit().putInt("theme",0).apply();apply(0);current.setText("현재 선택: "+names[0]);});
 }
 void apply(int n){if(root==null)return; int[] p=palettes[n]; root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,p)); if(sample!=null){sample.setBackground(round(n==3?0xff383d50:0xeeffffff)); sample.setTextColor(n==3?0xffffffff:0xff46516a);}}
 GradientDrawable round(int c){GradientDrawable d=new GradientDrawable(); d.setColor(c); d.setCornerRadius(28); return d;}
}
