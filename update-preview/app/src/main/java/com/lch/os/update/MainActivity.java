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
        Button serverConfig=new Button(this);serverConfig.setText("문제 신고 서버 주소 설정");root.addView(serverConfig);
        serverConfig.setOnClickListener(v->configureReportServer());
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
        TextView note=text("HTTPS로 업데이트 목록을 읽고, 문제 신고는 기기에 저장한 뒤 설정된 Worker 주소로 전송을 시도합니다. 패키지 다운로드·설치·롤백은 아직 지원하지 않습니다. 기기 모델이 일치하지 않는 항목은 숨깁니다. 시스템/부팅 이미지 업데이트는 비활성화되어 있습니다.",13,false);
        note.setPadding(0,22,0,0); root.addView(note);
        render();fetchManifest();
    }

    private TextView text(String value,int size,boolean bold){
        TextView t=new TextView(this);t.setText(value);t.setTextSize(size);t.setTextColor(0xff46516a);
        if(bold)t.setTypeface(null,1);return t;
    }

    private String reportServerUrl(){return prefs.getString("server_url","").trim().replaceAll("/+$","");}
    private String reportInstallId(){
        String id=prefs.getString("install_id",null);
        if(id==null){id=java.util.UUID.randomUUID().toString().replace("-","");prefs.edit().putString("install_id",id).apply();}
        return id;
    }
    private void configureReportServer(){
        EditText field=new EditText(this);field.setSingleLine(true);field.setHint("https://내-worker.workers.dev");
        field.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_VARIATION_URI);field.setText(reportServerUrl());
        new AlertDialog.Builder(this).setTitle("문제 신고 서버 주소").setMessage("배포된 HTTPS Worker 주소를 입력하세요. 아직 서버를 배포하지 않았다면 비워 두세요.")
            .setView(field).setNegativeButton("취소",null).setPositiveButton("저장",(d,w)->{
                String value=field.getText().toString().trim().replaceAll("/+$","");
                if(!value.isEmpty()&&!value.startsWith("https://")){Toast.makeText(this,"HTTPS 주소만 사용할 수 있어요.",Toast.LENGTH_LONG).show();return;}
                prefs.edit().putString("server_url",value).apply();Toast.makeText(this,"서버 주소를 저장했어요.",Toast.LENGTH_SHORT).show();
            }).show();
    }
    private void sendIssueToServer(String category,String description){
        String base=reportServerUrl();
        if(base.isEmpty()){Toast.makeText(this,"서버 주소가 설정되지 않아 기기에만 저장했어요.",Toast.LENGTH_LONG).show();return;}
        new Thread(()->{
            HttpURLConnection connection=null;
            try{
                JSONObject body=new JSONObject();body.put("install_id",reportInstallId());body.put("category",category);body.put("description",description);
                connection=(HttpURLConnection)new URL(base+"/v1/issues").openConnection();
                connection.setRequestMethod("POST");connection.setConnectTimeout(10000);connection.setReadTimeout(10000);connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type","application/json; charset=utf-8");connection.setRequestProperty("Accept","application/json");
                java.io.OutputStream stream=connection.getOutputStream();stream.write(body.toString().getBytes("UTF-8"));stream.close();
                int code=connection.getResponseCode();
                java.io.InputStream input=(code>=200&&code<300)?connection.getInputStream():connection.getErrorStream();
                java.io.ByteArrayOutputStream output=new java.io.ByteArrayOutputStream();byte[] buffer=new byte[2048];int n;
                while(input!=null&&(n=input.read(buffer))!=-1)output.write(buffer,0,n);if(input!=null)input.close();
                JSONObject response=new JSONObject(new String(output.toByteArray(),"UTF-8"));
                if(code<200||code>=300||!response.optBoolean("ok",false))throw new Exception(response.optString("error","HTTP "+code));
                runOnUiThread(()->Toast.makeText(this,"신고가 서버에 접수됐어요. 신고 ID: "+response.optString("id"),Toast.LENGTH_LONG).show());
            }catch(Exception e){runOnUiThread(()->Toast.makeText(this,"기기에는 저장됐지만 서버 전송은 실패했어요.",Toast.LENGTH_LONG).show());}
            finally{if(connection!=null)connection.disconnect();}
        }).start();
    }

    private void showReportDialog(){
        LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(18,8,18,0);
        Spinner spinner=new Spinner(this);
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,reportCategories);
        spinner.setAdapter(adapter);box.addView(spinner);
        EditText description=new EditText(this);description.setHint("어떤 문제가 생겼는지 적어 주세요.");description.setMinLines(3);description.setGravity(48);box.addView(description);
        new AlertDialog.Builder(this).setTitle("문제 신고").setView(box)
            .setNegativeButton("취소",null)
            .setPositiveButton("저장 및 전송",(dialog,which)->{
                String message=description.getText().toString().trim();
                if(message.length()<3){Toast.makeText(this,"문제를 조금 더 자세히 적어 주세요.",Toast.LENGTH_LONG).show();return;}
                try{
                    JSONArray reports=new JSONArray(prefs.getString("reports","[]"));
                    JSONObject item=new JSONObject();item.put("category",spinner.getSelectedItem().toString());
                    item.put("description",message);
                    item.put("date",new SimpleDateFormat("yyyy-MM-dd HH:mm",Locale.KOREA).format(new Date()));
                    reports.put(item);prefs.edit().putString("reports",reports.toString()).apply();
                    updateReportCount();sendIssueToServer(spinner.getSelectedItem().toString(),message);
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
                JSONObject data=new JSONObject(new String(out.toByteArray(),"UTF-8"));
                if(data.optInt("schemaVersion",-1)!=1)throw new Exception("지원하지 않는 목록 형식");
                if(!"preview".equals(data.optString("channel")))throw new Exception("허용되지 않은 업데이트 채널");
                JSONArray received=data.optJSONArray("updates");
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
            JSONArray models=item.optJSONArray("deviceModels");
            if(models!=null&&models.length()>0){boolean supported=false;String currentModel=android.os.Build.MODEL;for(int m=0;m<models.length();m++)if(currentModel.equalsIgnoreCase(models.optString(m)))supported=true;if(!supported)continue;}
            LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setPadding(14,12,14,12);
            GradientDrawable bg=new GradientDrawable();bg.setColor(0xeeffffff);bg.setCornerRadius(22);card.setBackground(bg);
            TextView name=text(category+" · "+item.optString("title","제목 없음"),17,true);
            TextView detail=text(item.optString("description","설명 없음")+"\n버전: "+item.optString("version","-")+" · 날짜: "+item.optString("date","-")+"\n중요도: "+item.optString("severity","-")+" · 설치: "+(item.optBoolean("installable",false)?"메타데이터 검증 필요":"비활성화"),13,false);
            detail.setPadding(0,6,0,0);card.addView(name);card.addView(detail);
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,0,0,10);list.addView(card,lp);count++;
        }
        if(count==0)list.addView(text("해당 카테고리의 업데이트가 없습니다.",14,false));
    }
}