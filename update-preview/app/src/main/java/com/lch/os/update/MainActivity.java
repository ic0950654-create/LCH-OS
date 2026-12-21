package com.lch.os.update;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.drawable.GradientDrawable;
import android.widget.*;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout list;
    private TextView status, reportStatus;
    private String selected = "전체";
    private JSONArray updates = new JSONArray();
    private final String[] categories = {"전체","시스템","앱","디자인","보안","성능","네트워크","호환성"};
    private final String[] reportCategories = {"시스템","앱","디자인","보안","성능","네트워크","호환성"};
    private final String manifestUrl = "https://raw.githubusercontent.com/ic0950654-create/LCH-OS/main/update-server/manifest.json";
    private SharedPreferences prefs;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs=getSharedPreferences("lch_issue_reports",MODE_PRIVATE);
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL); root.setPadding(20,24,20,24);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe5f4ff,0xffffeaf1}));
        scroll.addView(root); setContentView(scroll);
        root.addView(text("LCH 업데이트 센터",27,true));
        TextView version=text("LCH OS 0.1 테스트 버전\n카테고리별 선택 업데이트",16,false);
        version.setPadding(0,12,0,16); root.addView(version);
        status=text("업데이트 서버 확인 전",15,true); root.addView(status);
        Button report=new Button(this);report.setText("문제 신고하기");root.addView(report);
        report.setOnClickListener(v->showReportDialog());
        reportStatus=text("",13,false);reportStatus.setPadding(0,4,0,10);root.addView(reportStatus);
        updateReportCount();
        TextView label=text("업데이트 카테고리",19,true); label.setPadding(0,18,0,8); root.addView(label);
        for(String category:categories){
            Button button=new Button(this); button.setText(category.equals("전체")?"전체 업데이트":category);
            root.addView(button); button.setOnClickListener(v->{selected=category;render();});
        }
        Button check=new Button(this); check.setText("서버에서 업데이트 목록 확인");
        root.addView(check); check.setOnClickListener(v->fetchManifest());
        TextView heading=text("업데이트 항목",20,true); heading.setPadding(0,18,0,8); root.addView(heading);
        list=new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); root.addView(list);
        TextView note=text("현재는 HTTPS로 업데이트 목록을 읽고, 문제 신고는 이 기기에만 임시 저장합니다. 신고 전송·패키지 다운로드·설치 기능은 아직 연결되지 않았습니다. 시스템/부팅 이미지 업데이트는 비활성화되어 있습니다.",13,false);
        note.setPadding(0,22,0,0); root.addView(note);
        render();fetchManifest();
    }

    private TextView text(String value,int size,boolean bold){
        TextView t=new TextView(this);t.setText(value);t.setTextSize(size);t.setTextColor(0xff46516a);
        if(bold)t.setTypeface(null,1);return t;
    }

    private void showReportDialog(){
        LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(18,8,18,0);
        Spinner spinner=new Spinner(this);
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,reportCategories);
        spinner.setAdapter(adapter);box.addView(spinner);
        EditText description=new EditText(this);description.setHint("어떤 문제가 생겼는지 적어 주세요.");description.setMinLines(3);description.setGravity(48);box.addView(description);
        new AlertDialog.Builder(this).setTitle("문제 신고").setView(box)
            .setNegativeButton("취소",null)
            .setPositiveButton("이 기기에 저장",(dialog,which)->{
                String message=description.getText().toString().trim();
                if(message.length()<3){Toast.makeText(this,"문제를 조금 더 자세히 적어 주세요.",Toast.LENGTH_LONG).show();return;}
                try{
                    JSONArray reports=new JSONArray(prefs.getString("reports","[]"));
                    JSONObject item=new JSONObject();item.put("category",spinner.getSelectedItem().toString());
                    item.put("description",message);
                    item.put("date",new SimpleDateFormat("yyyy-MM-dd HH:mm",Locale.KOREA).format(new Date()));
                    reports.put(item);prefs.edit().putString("reports",reports.toString()).apply();
                    updateReportCount();Toast.makeText(this,"문제가 이 기기에 저장됐어요. 서버로 전송되지는 않았어요.",Toast.LENGTH_LONG).show();
                }catch(Exception e){Toast.makeText(this,"저장하지 못했습니다.",Toast.LENGTH_SHORT).show();}
            }).show();
    }

    private void updateReportCount(){
        try{int n=new JSONArray(prefs.getString("reports","[]")).length();reportStatus.setText("이 기기에 저장된 문제 신고: "+n+"건");}
        catch(Exception e){reportStatus.setText("문제 신고 저장 상태 확인 불가");}
    }

    private void fetchManifest(){
        status.setText("업데이트 목록을 확인하고 있어요…");
        new Thread(()->{
            HttpURLConnection connection=null;
            try{
                connection=(HttpURLConnection)new URL(manifestUrl).openConnection();
                connection.setRequestMethod("GET");connection.setConnectTimeout(10000);connection.setReadTimeout(10000);
                connection.setRequestProperty("Accept","application/json");
                int code=connection.getResponseCode();if(code!=200)throw new Exception("HTTP "+code);
                java.io.InputStream in=connection.getInputStream();java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream();
                byte[] buffer=new byte[4096];int n;while((n=in.read(buffer))!=-1)out.write(buffer,0,n);in.close();
                JSONObject data=new JSONObject(new String(out.toByteArray(),"UTF-8"));JSONArray received=data.optJSONArray("updates");
                if(received==null)throw new Exception("잘못된 목록");
                runOnUiThread(()->{updates=received;render();status.setText("서버 연결 성공 · 목록 "+updates.length()+"개 · 설치 기능은 준비 중");});
            }catch(Exception e){runOnUiThread(()->status.setText("서버 확인 실패 · 인터넷 연결을 확인하고 다시 시도하세요."));}
            finally{if(connection!=null)connection.disconnect();}
        }).start();
    }

    private void render(){
        if(list==null)return;list.removeAllViews();int count=0;
        for(int i=0;i<updates.length();i++){
            JSONObject item=updates.optJSONObject(i);if(item==null)continue;
            String category=item.optString("category","기타");
            if(!selected.equals("전체")&&!selected.equals(category))continue;
            LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setPadding(14,12,14,12);
            GradientDrawable bg=new GradientDrawable();bg.setColor(0xeeffffff);bg.setCornerRadius(22);card.setBackground(bg);
            TextView name=text(category+" · "+item.optString("title","제목 없음"),17,true);
            TextView detail=text(item.optString("description","설명 없음")+"\n버전: "+item.optString("version","-")+" · 날짜: "+item.optString("date","-")+"\n중요도: "+item.optString("severity","-")+" · 설치: "+(item.optBoolean("installable",false)?"가능":"비활성화"),13,false);
            detail.setPadding(0,6,0,0);card.addView(name);card.addView(detail);
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,0,0,10);list.addView(card,lp);count++;
        }
        if(count==0)list.addView(text("해당 카테고리의 업데이트가 없습니다.",14,false));
    }
}