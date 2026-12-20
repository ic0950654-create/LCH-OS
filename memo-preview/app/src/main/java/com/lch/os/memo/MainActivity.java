package com.lch.os.memo;
import android.app.*;import android.os.*;import android.graphics.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;
public class MainActivity extends Activity{
 EditText editor; TextView status;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility( View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(20,24,20,20);p.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
 TextView h=new TextView(this);h.setText("LCH 메모");h.setTextSize(30);h.setTextColor(0xFF354254);h.setTypeface(null,1);p.addView(h);
 TextView s=new TextView(this);s.setText("생각과 아이디어를 기록해 보세요");s.setTextSize(14);s.setTextColor(0xFF536579);p.addView(s);
 editor=new EditText(this);editor.setGravity(Gravity.TOP);editor.setTextSize(17);editor.setHint("여기에 메모를 입력하세요…");editor.setPadding(16,16,16,16);editor.setMinLines(12);editor.setBackground(round(0xF8FFFFFF,22));LinearLayout.LayoutParams ep=new LinearLayout.LayoutParams(-1,0,1);ep.topMargin=20;ep.bottomMargin=16;p.addView(editor,ep);
 Button save=new Button(this);save.setText("메모 저장");p.addView(save);status=new TextView(this);status.setTextColor(0xFF354254);p.addView(status);
 editor.setText(getPreferences(0).getString("memo",""));save.setOnClickListener(v->{getPreferences(0).edit().putString("memo",editor.getText().toString()).apply();status.setText("✓ 이 기기에 저장했어요");Toast.makeText(this,"메모를 저장했어요.",0).show();});
 TextView f=new TextView(this);f.setText("LCH 메모 미리보기 · 0.1.0");f.setTextColor(0xFF536579);f.setGravity(Gravity.CENTER);f.setPadding(0,20,0,0);p.addView(f);setContentView(p);}
 GradientDrawable round(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
}
