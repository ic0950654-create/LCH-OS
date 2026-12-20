package com.lch.os.calculator;
import android.app.*;import android.os.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;
public class MainActivity extends Activity{
 EditText a,b;TextView result;
 public void onCreate(Bundle x){super.onCreate(x);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(22,28,22,22);p.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
 TextView h=new TextView(this);h.setText("LCH 계산기");h.setTextSize(30);h.setTextColor(0xFF354254);h.setTypeface(null,1);p.addView(h);
 TextView sub=new TextView(this);sub.setText("간단한 계산을 빠르게");sub.setTextColor(0xFF536579);p.addView(sub);
 a=input("첫 번째 숫자");b=input("두 번째 숫자");LinearLayout.LayoutParams m=new LinearLayout.LayoutParams(-1,-2);m.topMargin=22;p.addView(a,m);m=new LinearLayout.LayoutParams(-1,-2);m.topMargin=12;p.addView(b,m);
 result=new TextView(this);result.setText("결과가 여기에 표시돼요");result.setTextSize(23);result.setTextColor(0xFF354254);result.setGravity(Gravity.CENTER);result.setPadding(12,28,12,28);result.setBackground(round(0xF8FFFFFF,20));m=new LinearLayout.LayoutParams(-1,-2);m.topMargin=24;p.addView(result,m);
 String[] ops={"+","−","×","÷"};for(String op:ops){Button bt=new Button(this);bt.setText(op);p.addView(bt);bt.setOnClickListener(v->calc(op));}
 Button clear=new Button(this);clear.setText("지우기");p.addView(clear);clear.setOnClickListener(v->{a.setText("");b.setText("");result.setText("결과가 여기에 표시돼요");});
 TextView foot=new TextView(this);foot.setText("LCH 계산기 미리보기 · 0.1.0");foot.setTextColor(0xFF536579);foot.setGravity(Gravity.CENTER);foot.setPadding(0,18,0,0);p.addView(foot);setContentView(p);}
 EditText input(String hint){EditText e=new EditText(this);e.setSingleLine(true);e.setTextSize(20);e.setInputType(8194|2);e.setHint(hint);e.setPadding(14,12,14,12);e.setBackground(round(0xF8FFFFFF,18));return e;}
 GradientDrawable round(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
 void calc(String op){try{double x=Double.parseDouble(a.getText().toString()),y=Double.parseDouble(b.getText().toString()),z=0;if(op.equals("+"))z=x+y;else if(op.equals("−"))z=x-y;else if(op.equals("×"))z=x*y;else{if(y==0){result.setText("0으로 나눌 수 없어요");return;}z=x/y;}result.setText("결과   "+z);}catch(Exception e){result.setText("숫자 두 개를 입력해 주세요");}}
}
