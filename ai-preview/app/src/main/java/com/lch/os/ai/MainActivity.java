package com.lch.os.ai;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.view.inputmethod.InputMethodManager; import android.content.Context; import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout chat; EditText input;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(20,22,20,18); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); setContentView(root);
 TextView title=new TextView(this); title.setText("LCH AI"); title.setTextSize(28); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView hint=new TextView(this); hint.setText("무엇이든 물어보세요 · 현재는 오프라인 안내 미리보기"); hint.setTextColor(0xff65718a); root.addView(hint);
 ScrollView scroll=new ScrollView(this); chat=new LinearLayout(this); chat.setOrientation(1); scroll.addView(chat); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1)); say("안녕! 나는 LCH AI 미리보기야. 지금은 기기 안에서 정해진 안내 답변만 보여줄 수 있어. 실제 AI 대화에는 안전한 AI 서비스 연결이 필요해.");
 LinearLayout row=new LinearLayout(this); input=new EditText(this); input.setSingleLine(true); input.setHint("메시지 입력"); row.addView(input,new LinearLayout.LayoutParams(0,-2,1)); Button send=new Button(this); send.setText("보내기"); row.addView(send); root.addView(row); send.setOnClickListener(v->{String q=input.getText().toString().trim(); if(q.isEmpty())return; say("나: "+q); String ans=q.contains("도움")?"설정이나 앱 사용법을 물어보면 안내해 줄게.":q.contains("안녕")?"안녕! LCH OS에 온 걸 환영해!":"이 기능은 실제 AI 서비스 연결 후 사용할 수 있어. 지금은 미리보기 모드야."; say("LCH AI: "+ans); input.setText(""); ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(input.getWindowToken(),0); });
 }
 void say(String s){TextView t=new TextView(this); t.setText(s); t.setTextSize(16); t.setTextColor(0xff46516a); t.setPadding(14,12,14,12); GradientDrawable bg=new GradientDrawable(); bg.setColor(0xeeffffff); bg.setCornerRadius(18); t.setBackground(bg); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=10; chat.addView(t,lp);}
}
