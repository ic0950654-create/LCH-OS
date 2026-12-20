package com.lch.os.downloads;
import android.app.*;import android.os.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout list; TextView status;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 ScrollView scroll=new ScrollView(this); LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(22,26,22,22);root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));scroll.addView(root);
 TextView title=new TextView(this);title.setText("LCH 다운로드");title.setTextSize(29);title.setTypeface(null,1);title.setTextColor(0xFF354254);root.addView(title);
 TextView subtitle=new TextView(this);subtitle.setText("파일 다운로드를 한곳에서 관리해요");subtitle.setTextSize(14);subtitle.setTextColor(0xFF536579);root.addView(subtitle);
 status=new TextView(this);status.setText("다운로드 3개 · 미리보기 데이터");status.setTextColor(0xFF536579);status.setPadding(0,20,0,12);root.addView(status);
 list=new LinearLayout(this);list.setOrientation(1);root.addView(list);
 addItem("여행 사진 모음.zip","24.8 MB","완료",100);
 addItem("사용 설명서.pdf","3.2 MB","다운로드 중",62);
 addItem("배경화면.png","1.6 MB","일시정지",28);
 Button add=new Button(this);add.setText("샘플 다운로드 추가");root.addView(add);add.setOnClickListener(v->{addItem("새 파일 예시.txt","850 KB","대기 중",0);status.setText("다운로드 4개 · 미리보기 데이터");});
 TextView note=new TextView(this);note.setText("※ 화면과 버튼 동작을 확인하는 미리보기입니다. 실제 인터넷 파일을 내려받지는 않아요.");note.setTextColor(0xFF8A5266);note.setTextSize(12);note.setPadding(4,22,4,8);root.addView(note);setContentView(scroll);
 }
 void addItem(String name,String size,String state,int progress){LinearLayout card=new LinearLayout(this);card.setOrientation(1);card.setPadding(16,14,16,12);card.setBackground(round(0xF8FFFFFF,20));LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.bottomMargin=12;list.addView(card,cp);
 TextView n=new TextView(this);n.setText(name);n.setTextSize(17);n.setTypeface(null,1);n.setTextColor(0xFF354254);card.addView(n);
 TextView meta=new TextView(this);meta.setText(size+"  ·  "+state);meta.setTextColor(0xFF64748B);meta.setPadding(0,5,0,8);card.addView(meta);
 ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(100);bar.setProgress(progress);card.addView(bar);
 Button action=new Button(this);action.setText(state.equals("완료")?"파일 열기":state.equals("일시정지")?"계속":"일시정지");card.addView(action);action.setOnClickListener(v->{if(state.equals("완료"))Toast.makeText(this,"실제 파일 열기는 미리보기에서 지원하지 않아요",Toast.LENGTH_SHORT).show();else{meta.setText(size+"  ·  "+(state.equals("일시정지")?"대기 중":"일시정지"));action.setText(state.equals("일시정지")?"일시정지":"계속");Toast.makeText(this,"미리보기 상태만 변경했어요",Toast.LENGTH_SHORT).show();}});
 }
 GradientDrawable round(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
}
