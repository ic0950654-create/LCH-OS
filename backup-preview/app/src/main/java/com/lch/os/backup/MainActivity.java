package com.lch.os.backup;
import android.app.*; import android.os.*; import android.content.*; import android.net.Uri; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.io.*;
public class MainActivity extends Activity {
 static final int SAVE=11,LOAD=12; TextView status;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); setContentView(root);
 TextView title=new TextView(this); title.setText("LCH 백업 · 복원"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 TextView desc=new TextView(this); desc.setText("이 미리보기는 이 앱의 간단한 설정 데이터만 백업/복원합니다. 사진, 문서, 다른 앱 데이터나 시스템 전체 백업은 지원하지 않습니다."); desc.setTextSize(15); desc.setTextColor(0xff46516a); root.addView(desc);
 Button save=new Button(this); save.setText("앱 설정 백업하기"); root.addView(save); Button load=new Button(this); load.setText("백업 파일 복원하기"); root.addView(load); status=new TextView(this); status.setText("백업할 데이터가 준비되면 버튼을 눌러주세요."); status.setTextColor(0xff46516a); root.addView(status);
 save.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("text/plain"); i.putExtra(Intent.EXTRA_TITLE,"lch-app-settings.txt"); startActivityForResult(i,SAVE);});
 load.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("text/plain"); startActivityForResult(i,LOAD);});
 }
 protected void onActivityResult(int req,int res,Intent data){super.onActivityResult(req,res,data); if(res!=RESULT_OK||data==null)return; try{if(req==SAVE){OutputStream o=getContentResolver().openOutputStream(data.getData()); o.write("LCH Backup Preview\n이 파일은 설정 백업 예시입니다.\n".getBytes("UTF-8")); o.close(); status.setText("백업 파일을 저장했어요.");} else if(req==LOAD){InputStream in=getContentResolver().openInputStream(data.getData()); BufferedReader r=new BufferedReader(new InputStreamReader(in,"UTF-8")); String first=r.readLine(); r.close(); status.setText("파일을 읽었어요: "+(first==null?"빈 파일":first)+"\n미리보기에서는 실제 시스템 복원은 하지 않습니다.");}}catch(Exception e){status.setText("파일 처리 중 오류: "+e.getMessage());}}
}
