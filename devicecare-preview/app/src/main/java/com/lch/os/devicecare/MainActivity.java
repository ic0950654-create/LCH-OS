package com.lch.os.devicecare;
import android.app.*; import android.os.*; import android.content.*; import android.graphics.Color; import android.graphics.Typeface; import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.io.File;
public class MainActivity extends Activity {
 TextView battery,storage,details;
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,24,22,20); root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1})); setContentView(root);
 TextView title=new TextView(this); title.setText("LCH 기기 관리"); title.setTextSize(27); title.setTypeface(null,1); title.setTextColor(0xff46516a); root.addView(title);
 battery=section(root,"배터리"); storage=section(root,"저장공간"); details=new TextView(this); details.setTextColor(0xff718096); details.setPadding(0,20,0,0); root.addView(details);
 Button refresh=new Button(this); refresh.setText("정보 새로고침"); root.addView(refresh); refresh.setOnClickListener(v->update()); update();
 }
 TextView section(LinearLayout p,String name){TextView t=new TextView(this); t.setText(name); t.setTextSize(20); t.setTypeface(null,1); t.setTextColor(0xff46516a); t.setPadding(0,24,0,8); p.addView(t); return t;}
 void update(){Intent i=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED)); if(i!=null){int level=i.getIntExtra(BatteryManager.EXTRA_LEVEL,-1),scale=i.getIntExtra(BatteryManager.EXTRA_SCALE,100),status=i.getIntExtra(BatteryManager.EXTRA_STATUS,-1); int pct=scale>0?level*100/scale:level; battery.setText("배터리 상태\n"+pct+"% · "+(status==BatteryManager.BATTERY_STATUS_CHARGING?"충전 중":status==BatteryManager.BATTERY_STATUS_FULL?"완충":"방전 중/대기"));}else battery.setText("배터리 정보를 읽을 수 없습니다.");
 File f=Environment.getDataDirectory(); StatFs s=new StatFs(f.getPath()); long total=s.getTotalBytes(),free=s.getAvailableBytes(); storage.setText("내부 저장공간\n전체 "+fmt(total)+" · 사용 가능 "+fmt(free)+"\n사용 중 "+fmt(total-free)); details.setText("이 앱은 상태 정보만 표시합니다. 배터리 수명 진단, 앱 강제 종료, 저장공간 자동 정리 기능은 제공하지 않습니다.");}
 String fmt(long n){return String.format(java.util.Locale.getDefault(),"%.2f GB",n/1073741824.0);}
}
