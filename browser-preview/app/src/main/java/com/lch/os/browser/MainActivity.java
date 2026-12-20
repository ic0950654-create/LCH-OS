package com.lch.os.browser;
import android.app.*;import android.os.*;import android.graphics.drawable.*;import android.view.*;import android.webkit.*;import android.widget.*;
public class MainActivity extends Activity{
 WebView web;EditText address;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(0xFFDCEFFA);TextView title=new TextView(this);title.setText("LCH 브라우저");title.setTextSize(25);title.setTextColor(0xFF354254);title.setPadding(14,12,14,8);root.addView(title);
 LinearLayout bar=new LinearLayout(this);bar.setPadding(8,4,8,8);address=new EditText(this);address.setSingleLine(true);address.setText("https://www.google.com");address.setTextSize(14);bar.addView(address,new LinearLayout.LayoutParams(0,-2,1));Button go=new Button(this);go.setText("이동");bar.addView(go);root.addView(bar);
 web=new WebView(this);web.getSettings().setJavaScriptEnabled(false);web.setWebViewClient(new WebViewClient(){public void onPageFinished(WebView v,String u){address.setText(u);}});root.addView(web,new LinearLayout.LayoutParams(-1,0,1));go.setOnClickListener(v->load());address.setOnEditorActionListener((v,a,e)->{load();return true;});setContentView(root);web.loadUrl("https://www.google.com");}
 void load(){String u=address.getText().toString().trim();if(!u.startsWith("https://")&&!u.startsWith("http://"))u="https://"+u;web.loadUrl(u);}
 public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
