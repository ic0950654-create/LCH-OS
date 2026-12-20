package com.lch.os.documents;
import android.app.*;import android.os.*;import android.content.*;import android.net.Uri;import android.graphics.drawable.*;import android.view.*;import android.widget.*;import java.io.*;
public class MainActivity extends Activity{
 static final int PICK=41; TextView title,body; 
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(20,24,20,20);p.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
 title=t("LCH 문서 뷰어",29,true);p.addView(title);p.addView(t("문서를 선택해서 내용을 확인해요",14,false));
 Button open=new Button(this);open.setText("문서 열기");p.addView(open);open.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");i.putExtra(Intent.EXTRA_MIME_TYPES,new String[]{"text/plain","application/pdf"});startActivityForResult(i,PICK);});
 TextView hint=t("지원 안내\n• TXT: 앱 안에서 바로 읽기\n• PDF: PDF를 열 수 있는 앱으로 전달\n\n선택한 문서는 기기 안에서 열립니다.",15,false);hint.setPadding(0,18,0,12);p.addView(hint);
 ScrollView sc=new ScrollView(this);body=t("아직 문서를 열지 않았어요.",16,false);body.setPadding(16,16,16,16);body.setBackground(round(0xF8FFFFFF,20));sc.addView(body);p.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
 TextView foot=t("LCH 문서 뷰어 미리보기 · 0.1.0",12,false);foot.setGravity(Gravity.CENTER);foot.setPadding(0,14,0,0);p.addView(foot);setContentView(p);
 }
 protected void onActivityResult(int requestCode,int resultCode,Intent data){super.onActivityResult(requestCode,resultCode,data);if(requestCode!=PICK||resultCode!=RESULT_OK||data==null)return;Uri u=data.getData();if(u==null)return;String mime=getContentResolver().getType(u);if("application/pdf".equals(mime)||u.toString().toLowerCase().endsWith(".pdf")){try{Intent view=new Intent(Intent.ACTION_VIEW);view.setDataAndType(u,"application/pdf");view.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(view);}catch(Exception e){body.setText("PDF를 열 수 있는 앱이 설치되어 있지 않아요.");}return;}try{InputStream in=getContentResolver().openInputStream(u);ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] buf=new byte[4096];int n,total=0;while((n=in.read(buf))>0&&total<500000){out.write(buf,0,n);total+=n;}in.close();body.setText(new String(out.toByteArray(),"UTF-8"));title.setText("LCH 문서 뷰어 · "+name(u));}catch(Exception e){body.setText("이 문서를 읽지 못했어요. TXT 파일인지 확인해 주세요.");}}
 String name(Uri u){String s=u.getLastPathSegment();return s==null?"문서":s;}
 TextView t(String s,int z,boolean bold){TextView v=new TextView(this);v.setText(s);v.setTextSize(z);v.setTextColor(0xFF354254);if(bold)v.setTypeface(null,1);return v;}
 GradientDrawable round(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
}
