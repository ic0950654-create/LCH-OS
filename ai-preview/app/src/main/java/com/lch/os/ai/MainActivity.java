package com.lch.os.ai;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.view.inputmethod.InputMethodManager;import android.widget.*;import java.text.SimpleDateFormat;import java.util.*;
public class MainActivity extends Activity{
 LinearLayout chat;EditText input;ScrollView scroll;
 public void onCreate(Bundle b){super.onCreate(b);LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(20,22,20,18);root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1}));setContentView(root);
 TextView title=new TextView(this);title.setText("LCH 도우미");title.setTextSize(28);title.setTypeface(null,1);title.setTextColor(0xff46516a);root.addView(title);
 TextView hint=new TextView(this);hint.setText("오프라인 빠른 명령 · 실제 AI 대화 서비스는 아직 연결되지 않았어요.");hint.setTextColor(0xff65718a);root.addView(hint);
 scroll=new ScrollView(this);chat=new LinearLayout(this);chat.setOrientation(1);scroll.addView(chat);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
 say("안녕! 나는 LCH 오프라인 도우미야. '메모 열어', '계산기', 'Wi-Fi 설정', '배터리', '현재 시간' 같은 명령을 실행할 수 있어.");
 LinearLayout row=new LinearLayout(this);input=new EditText(this);input.setSingleLine(true);input.setHint("명령 또는 질문 입력");row.addView(input,new LinearLayout.LayoutParams(0,-2,1));Button send=new Button(this);send.setText("실행");row.addView(send);root.addView(row);send.setOnClickListener(v->runCommand());input.setOnEditorActionListener((v,a,e)->{runCommand();return true;});
 }
 void runCommand(){String q=input.getText().toString().trim();if(q.isEmpty())return;say("나: "+q);String x=q.toLowerCase(Locale.KOREA);String answer;
 if(x.contains("도움")||x.contains("명령"))answer="가능한 명령: 메모 열어, 계산기, 시계, 달력, 파일, 갤러리, 음악, 브라우저, 설정, Wi-Fi 설정, 블루투스 설정, 배터리, 현재 시간, 현재 날짜.";
 else if(x.contains("메모")){answer=launch("com.lch.os.memo","메모 앱을 열게요.");}
 else if(x.contains("계산기")){answer=launch("com.lch.os.calculator","계산기를 열게요.");}
 else if(x.contains("시계")){answer=launch("com.lch.os.clock","시계를 열게요.");}
 else if(x.contains("달력")||x.contains("캘린더")){answer=launch("com.lch.os.calendar","달력을 열게요.");}
 else if(x.contains("파일")){answer=launch("com.lch.os.files","파일 앱을 열게요.");}
 else if(x.contains("갤러리")||x.contains("사진")){answer=launch("com.lch.os.gallery","갤러리를 열게요.");}
 else if(x.contains("음악")){answer=launch("com.lch.os.music","음악 앱을 열게요.");}
 else if(x.contains("브라우저")||x.contains("인터넷")){answer=launch("com.lch.os.browser","브라우저를 열게요.");}
 else if(x.contains("wi-fi")||x.contains("와이파이")){answer=open(android.provider.Settings.ACTION_WIFI_SETTINGS,"Wi-Fi 설정을 열게요.");}
 else if(x.contains("블루투스")){answer=open(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS,"블루투스 설정을 열게요.");}
 else if(x.contains("배터리")){answer=open(android.provider.Settings.ACTION_BATTERY_SAVER_SETTINGS,"배터리 설정을 열게요.");}
 else if(x.equals("설정")||x.contains("설정 열")){answer=open(android.provider.Settings.ACTION_SETTINGS,"Android 설정을 열게요.");}
 else if(x.contains("시간")){answer="현재 시간: "+new SimpleDateFormat("a h:mm:ss",Locale.KOREAN).format(new Date());}
 else if(x.contains("날짜")){answer="오늘 날짜: "+new SimpleDateFormat("yyyy년 M월 d일 EEEE",Locale.KOREAN).format(new Date());}
 else answer="아직 오프라인에서 처리할 수 없는 질문이에요. '도움'이라고 입력하면 실행 가능한 명령을 볼 수 있어요.";
 say("LCH: "+answer);input.setText("");((InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(input.getWindowToken(),0);
 }
 String launch(String pkg,String ok){try{Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i==null)return "해당 LCH 앱이 설치되어 있지 않아요.";startActivity(i);return ok;}catch(Exception e){return "앱을 열 수 없어요.";}}
 String open(String action,String ok){try{startActivity(new Intent(action));return ok;}catch(Exception e){return "설정 화면을 열 수 없어요.";}}
 void say(String s){TextView t=new TextView(this);t.setText(s);t.setTextSize(16);t.setTextColor(0xff46516a);t.setPadding(14,12,14,12);GradientDrawable bg=new GradientDrawable();bg.setColor(0xeeffffff);bg.setCornerRadius(18);t.setBackground(bg);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=10;chat.addView(t,lp);scroll.post(()->scroll.fullScroll(View.FOCUS_DOWN));}
}