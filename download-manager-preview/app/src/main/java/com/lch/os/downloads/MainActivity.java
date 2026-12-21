package com.lch.os.downloads;
import android.app.*;import android.os.*;import android.content.*;import android.net.Uri;import android.database.Cursor;import android.graphics.drawable.*;import android.view.*;import android.widget.*;import java.util.*;
public class MainActivity extends Activity{
 EditText url;TextView status;LinearLayout list;DownloadManager manager;Handler handler=new Handler();Runnable poll;ArrayList<Long> ids=new ArrayList<>();
 public void onCreate(Bundle b){super.onCreate(b);manager=(DownloadManager)getSystemService(DOWNLOAD_SERVICE);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 ScrollView sc=new ScrollView(this);LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(20,24,20,24);root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));sc.addView(root);setContentView(sc);
 TextView title=new TextView(this);title.setText("LCH 다운로드");title.setTextSize(29);title.setTypeface(null,1);title.setTextColor(0xFF354254);root.addView(title);
 TextView sub=new TextView(this);sub.setText("인터넷 파일을 기기에 다운로드하고 진행 상태를 확인해요.");sub.setTextColor(0xFF536579);root.addView(sub);
 url=new EditText(this);url.setSingleLine(true);url.setHint("https://example.com/file.pdf");url.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_VARIATION_URI);root.addView(url);
 Button start=new Button(this);start.setText("다운로드 시작");root.addView(start);start.setOnClickListener(v->enqueue());
 status=new TextView(this);status.setTextColor(0xFF354254);status.setPadding(0,16,0,8);root.addView(status);
 list=new LinearLayout(this);list.setOrientation(1);root.addView(list);
 Button refresh=new Button(this);refresh.setText("상태 새로고침");root.addView(refresh);refresh.setOnClickListener(v->refreshList());
 TextView note=new TextView(this);note.setText("Android 시스템 다운로드 서비스를 사용합니다. 신뢰할 수 있는 HTTPS 주소만 이용하세요.");note.setTextColor(0xFF8A5266);note.setTextSize(12);note.setPadding(0,20,0,0);root.addView(note);
 String saved=getPreferences(0).getString("ids","");for(String x:saved.split(",")){try{if(!x.isEmpty())ids.add(Long.parseLong(x));}catch(Exception ignored){}}refreshList();
 poll=()->{refreshList();handler.postDelayed(poll,2000);};
 }
 protected void onResume(){super.onResume();if(poll!=null){handler.removeCallbacks(poll);handler.post(poll);}}
 protected void onPause(){super.onPause();if(poll!=null)handler.removeCallbacks(poll);}
 void enqueue(){String raw=url.getText().toString().trim();if(raw.isEmpty()){status.setText("다운로드 주소를 입력하세요.");return;}try{Uri uri=Uri.parse(raw);String scheme=uri.getScheme();if(scheme==null){raw="https://"+raw;uri=Uri.parse(raw);scheme=uri.getScheme();}if(!"https".equalsIgnoreCase(scheme)&&!"http".equalsIgnoreCase(scheme))throw new IllegalArgumentException("HTTP 또는 HTTPS 주소만 지원합니다.");String name=uri.getLastPathSegment();if(name==null||name.trim().isEmpty())name="lch-download";name=name.replaceAll("[^a-zA-Z0-9._-]","_");DownloadManager.Request req=new DownloadManager.Request(uri);req.setTitle(name);req.setDescription("LCH 다운로드");req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);req.setAllowedOverMetered(true);req.setDestinationInExternalFilesDir(this,Environment.DIRECTORY_DOWNLOADS,name);long id=manager.enqueue(req);ids.add(id);saveIds();url.setText("");status.setText("다운로드를 시작했어요.");refreshList();}catch(Exception e){status.setText("다운로드를 시작하지 못했어요: "+e.getMessage());}}
 void saveIds(){StringBuilder b=new StringBuilder();for(long id:ids){if(b.length()>0)b.append(",");b.append(id);}getPreferences(0).edit().putString("ids",b.toString()).apply();}
 void refreshList(){if(list==null)return;list.removeAllViews();if(ids.isEmpty()){TextView empty=new TextView(this);empty.setText("아직 다운로드가 없습니다.");empty.setTextColor(0xFF536579);list.addView(empty);return;}ArrayList<Long> keep=new ArrayList<>();for(long id:ids){try(Cursor c=manager.query(new DownloadManager.Query().setFilterById(id))){if(c==null||!c.moveToFirst())continue;int statusIndex=c.getColumnIndex(DownloadManager.COLUMN_STATUS);int st=c.getInt(statusIndex);long got=c.getLong(c.getColumnIndex(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR));long total=c.getLong(c.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES));String name=c.getString(c.getColumnIndex(DownloadManager.COLUMN_TITLE));String state=st==DownloadManager.STATUS_SUCCESSFUL?"완료":st==DownloadManager.STATUS_FAILED?"실패":st==DownloadManager.STATUS_PAUSED?"일시정지":"다운로드 중";
 LinearLayout card=new LinearLayout(this);card.setOrientation(1);card.setPadding(14,12,14,10);GradientDrawable bg=new GradientDrawable();bg.setColor(0xF8FFFFFF);bg.setCornerRadius(18);card.setBackground(bg);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.bottomMargin=9;list.addView(card,cp);
 TextView label=new TextView(this);label.setText(name+"\n"+state+(total>0?" · "+(got*100/total)+"% ("+got/1024+"/"+total/1024+" KB)":""));label.setTextColor(0xFF354254);label.setTextSize(14);card.addView(label);
 LinearLayout actions=new LinearLayout(this);card.addView(actions);
 if(st==DownloadManager.STATUS_SUCCESSFUL){Button open=new Button(this);open.setText("파일 열기");actions.addView(open);open.setOnClickListener(v->{Uri file=manager.getUriForDownloadedFile(id);if(file!=null){Intent view=new Intent(Intent.ACTION_VIEW);view.setDataAndType(file,"*/*");view.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);try{startActivity(view);}catch(Exception e){Toast.makeText(this,"파일을 열 앱이 없습니다.",Toast.LENGTH_SHORT).show();}}});}
 else if(st!=DownloadManager.STATUS_FAILED){Button cancel=new Button(this);cancel.setText("취소");actions.addView(cancel);cancel.setOnClickListener(v->{manager.remove(id);refreshList();});}
 keep.add(id);
 }catch(Exception ignored){}}
 ids=keep;saveIds();}
}