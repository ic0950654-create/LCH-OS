package com.lch.os.settings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;
import android.widget.Button;
import android.text.InputType;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(53, 66, 84);
    private final int blue = Color.rgb(220, 241, 250);
    private final int pink = Color.rgb(250, 226, 237);
    private LinearLayout page;
    private boolean adminUnlocked = false;

    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private TextView text(String value, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(ink);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(blue);
        getWindow().setNavigationBarColor(pink);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        showSettings();
    }

    private void preparePage(String titleText, String subtitleText) {
        ScrollView scroll = new ScrollView(this);
        page = vertical();
        page.setPadding(20, 18, 20, 28);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{blue, pink}));
        scroll.addView(page);
        setContentView(scroll);
        page.addView(text(titleText, 30, true));
        TextView subtitle = text(subtitleText, 14, false);
        subtitle.setPadding(2, 4, 2, 16);
        page.addView(subtitle);
    }

    private void showSettings() {
        preparePage("설정", "LCH OS를 내 방식대로 꾸며 보세요");
        TextView search = text("설정 검색", 15, false);
        search.setPadding(16, 14, 16, 14);
        search.setBackground(rounded(0xF8FFFFFF, 22));
        page.addView(search);
        search.setOnClickListener(v -> showSettingsSearch());

        addSection(page, "연결", new String[]{"Wi-Fi", "Bluetooth", "비행기 모드", "VPN 및 네트워크"});
        addSection(page, "기기", new String[]{"디스플레이", "소리와 진동", "저장공간", "배터리 및 전원"});
        addSection(page, "개인 설정", new String[]{"테마와 배경화면", "글꼴과 화면 크기", "날짜와 시간", "언어 및 입력", "접근성"});
        addSection(page, "알림 및 앱", new String[]{"알림 및 빠른 설정", "앱과 권한", "기본 앱"});
        addSection(page, "보안 및 개인정보", new String[]{"개인정보 보호", "위치", "보안 설정", "계정 및 동기화"});
        addSection(page, "시스템", new String[]{"운영체제 선택", "시스템 업데이트", "백업 및 복원", "태블릿 정보"});
        TextView foot = text("LCH OS 설정 미리보기 · 0.4.0", 12, false);
        foot.setGravity(Gravity.CENTER);
        foot.setPadding(0, 18, 0, 0);
        page.addView(foot);
    }


    private void showSettingsSearch() {
        final EditText query = new EditText(this);
        query.setSingleLine(true);
        query.setHint("예: Wi-Fi, 테마, 배터리");
        new android.app.AlertDialog.Builder(this)
            .setTitle("설정 검색")
            .setMessage("찾을 설정 이름을 입력하세요.")
            .setView(query)
            .setNegativeButton("취소", null)
            .setPositiveButton("검색", (dialog, which) -> {
                String q = query.getText().toString().trim().toLowerCase(java.util.Locale.KOREA);
                String[] options = {"Wi-Fi","Bluetooth","비행기 모드","VPN 및 네트워크","디스플레이","소리와 진동","저장공간","배터리 및 전원","테마와 배경화면","글꼴과 화면 크기","날짜와 시간","언어 및 입력","접근성","알림 및 빠른 설정","개인정보 보호","앱과 권한","기본 앱","위치","보안 설정","계정 및 동기화","운영체제 선택","시스템 업데이트","백업 및 복원","태블릿 정보"};
                java.util.ArrayList<String> matches = new java.util.ArrayList<>();
                for (String option : options) if (q.isEmpty() || option.toLowerCase(java.util.Locale.KOREA).contains(q)) matches.add(option);
                if (matches.isEmpty()) {
                    Toast.makeText(this, "일치하는 설정이 없어요.", Toast.LENGTH_SHORT).show();
                    return;
                }
                String[] result = matches.toArray(new String[0]);
                new android.app.AlertDialog.Builder(this).setTitle("검색 결과")
                    .setItems(result, (d, index) -> openSetting(result[index])).setNegativeButton("닫기", null).show();
            }).show();
    }

    private void addSection(LinearLayout target, String heading, String[] rows) {
        TextView h = text(heading, 17, true);
        h.setPadding(4, 22, 4, 8);
        target.addView(h);
        LinearLayout card = vertical();
        card.setBackground(rounded(0xF8FFFFFF, 22));
        for (int i = 0; i < rows.length; i++) {
            final String name = rows[i];
            TextView item = text(name + "                                  ›", 15, false);
            item.setPadding(16, 15, 14, 15);
            item.setOnClickListener(v -> {
                if (name.contains("관리자 패널")) {
                    showEmailAuth();
                } else {
                    openSetting(name);
                }
            });
            card.addView(item);
            if (i < rows.length - 1) {
                View line = new View(this);
                line.setBackgroundColor(0xFFEAF0F4);
                card.addView(line, new LinearLayout.LayoutParams(-1, 1));
            }
        }
        target.addView(card, new LinearLayout.LayoutParams(-1, -2));
    }

    private void openSetting(String name) {
        try {
            if (name.contains("운영체제 선택")) { showUnavailable("운영체제 선택", "SM-T536 부트로더의 멀티부팅 지원이 확인되면 사용할 수 있어요."); return; }
            if (name.contains("백업 및 복원")) { launchPackage("com.lch.os.backup"); return; }
            if (name.contains("기본 앱")) { showUnavailable("기본 앱", "실제 기본 앱 지정은 LCH OS 시스템 통합 후 지원돼요."); return; }
            if (name.contains("VPN 및 네트워크")) { launchPackage("com.lch.os.network"); return; }
            if (name.contains("알림 및 빠른 설정")) { launchPackage("com.lch.os.systemui"); return; }
            if (name.contains("테마와 배경화면")) { launchPackage("com.lch.os.theme"); return; }
            if (name.contains("시스템 업데이트")) { launchPackage("com.lch.os.update"); return; }
            if (name.contains("개인정보 보호")) { launchPackage("com.lch.os.privacy"); return; }
            if (name.contains("태블릿 정보")) {
                new android.app.AlertDialog.Builder(this).setTitle("태블릿 정보")
                    .setMessage("기기: Samsung Galaxy Tab 4 Advanced\\n모델: SM-T536\\n기반 Android: 6.0.1\\nLCH OS: 0.1 미리보기")
                    .setPositiveButton("확인", null).show();
                return;
            }
            android.content.Intent intent = null;
            if (name.contains("Wi-Fi")) intent = new android.content.Intent(android.provider.Settings.ACTION_WIFI_SETTINGS);
            else if (name.contains("Bluetooth")) intent = new android.content.Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS);
            else if (name.contains("비행기 모드")) intent = new android.content.Intent(android.provider.Settings.ACTION_AIRPLANE_MODE_SETTINGS);
            else if (name.contains("디스플레이")) intent = new android.content.Intent(android.provider.Settings.ACTION_DISPLAY_SETTINGS);
            else if (name.contains("소리와 진동")) intent = new android.content.Intent(android.provider.Settings.ACTION_SOUND_SETTINGS);
            else if (name.contains("저장공간")) intent = new android.content.Intent(android.provider.Settings.ACTION_INTERNAL_STORAGE_SETTINGS);
            else if (name.contains("배터리")) intent = new android.content.Intent(android.provider.Settings.ACTION_BATTERY_SAVER_SETTINGS);
            else if (name.contains("날짜와 시간")) intent = new android.content.Intent(android.provider.Settings.ACTION_DATE_SETTINGS);
            else if (name.contains("언어 및 입력")) intent = new android.content.Intent(android.provider.Settings.ACTION_LOCALE_SETTINGS);
            else if (name.contains("접근성")) intent = new android.content.Intent(android.provider.Settings.ACTION_ACCESSIBILITY_SETTINGS);
            else if (name.contains("위치")) intent = new android.content.Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
            else if (name.contains("보안 설정")) intent = new android.content.Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS);
            else if (name.contains("계정 및 동기화")) intent = new android.content.Intent(android.provider.Settings.ACTION_SYNC_SETTINGS);
            else if (name.contains("앱과 권한")) intent = new android.content.Intent(android.provider.Settings.ACTION_APPLICATION_SETTINGS);
            if (intent != null) { startActivity(intent); return; }
            Toast.makeText(this, name.trim() + " 설정은 기기에서 확인해 주세요.", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "이 기기에서는 해당 설정을 열 수 없어요.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showUnavailable(String title, String message) {
        new android.app.AlertDialog.Builder(this).setTitle(title).setMessage(message)
            .setPositiveButton("확인", null).show();
    }

    private void launchPackage(String packageName) {
        try {
            android.content.Intent intent = getPackageManager().getLaunchIntentForPackage(packageName);
            if (intent == null) { Toast.makeText(this, "해당 LCH 앱 미리보기를 먼저 설치해 주세요.", Toast.LENGTH_LONG).show(); return; }
            startActivity(intent);
        } catch (Exception e) { Toast.makeText(this, "앱을 열 수 없어요.", Toast.LENGTH_SHORT).show(); }
    }

    private String serverUrl() { return getSharedPreferences("lch_admin", MODE_PRIVATE).getString("server_url", "").trim().replaceAll("/+$", ""); }
    private String installId() {
        android.content.SharedPreferences p=getSharedPreferences("lch_admin",MODE_PRIVATE);
        String id=p.getString("install_id",null);
        if(id==null){id=java.util.UUID.randomUUID().toString().replace("-","");p.edit().putString("install_id",id).apply();}
        return id;
    }
    private interface ApiSuccess { void done(org.json.JSONObject response); }
    private interface ApiFailure { void failed(String message); }
    private void callAdminApi(String url, org.json.JSONObject body, ApiSuccess success, ApiFailure failure) {
        new Thread(()->{
            java.net.HttpURLConnection conn=null;
            try {
                conn=(java.net.HttpURLConnection)new java.net.URL(url).openConnection();
                conn.setConnectTimeout(10000);conn.setReadTimeout(10000);conn.setRequestProperty("Accept","application/json");
                String token=getSharedPreferences("lch_admin",MODE_PRIVATE).getString("session_token","");
                if(!token.isEmpty())conn.setRequestProperty("Authorization","Bearer "+token);
                if(body!=null){conn.setRequestMethod("POST");conn.setDoOutput(true);conn.setRequestProperty("Content-Type","application/json; charset=utf-8");java.io.OutputStream os=conn.getOutputStream();os.write(body.toString().getBytes("UTF-8"));os.close();}
                else conn.setRequestMethod("GET");
                int code=conn.getResponseCode();
                java.io.InputStream in=(code>=200&&code<300)?conn.getInputStream():conn.getErrorStream();
                java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream();byte[] buf=new byte[2048];int n;
                while(in!=null&&(n=in.read(buf))!=-1)out.write(buf,0,n);if(in!=null)in.close();
                org.json.JSONObject result=new org.json.JSONObject(new String(out.toByteArray(),"UTF-8"));
                if(code<200||code>=300||!result.optBoolean("ok",false))throw new Exception(result.optString("error","HTTP "+code));
                runOnUiThread(()->success.done(result));
            }catch(Exception e){String msg=e.getMessage()==null?"네트워크 오류":e.getMessage();runOnUiThread(()->failure.failed(msg));}
            finally{if(conn!=null)conn.disconnect();}
        }).start();
    }
    private void showEmailAuth() {
        preparePage("관리자 이메일 인증","등록된 관리자 이메일로 6자리 인증번호를 보냅니다.");
        addInfoCard("안내","관리자 이메일은 서버에 등록되어 있어요. 앱에는 이메일이나 비밀번호를 저장하지 않습니다.");
        EditText endpoint=new EditText(this);endpoint.setSingleLine(true);endpoint.setHint("https://내-worker.workers.dev");
        endpoint.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_URI);endpoint.setText(serverUrl());
        endpoint.setPadding(16,12,16,12);endpoint.setBackground(rounded(0xF8FFFFFF,18));page.addView(endpoint);
        Button save=new Button(this);save.setText("서버 주소 저장");page.addView(save);
        save.setOnClickListener(v->{String base=endpoint.getText().toString().trim().replaceAll("/+$","");if(!base.startsWith("https://")){endpoint.setError("HTTPS 주소를 입력해 주세요.");return;}getSharedPreferences("lch_admin",MODE_PRIVATE).edit().putString("server_url",base).apply();Toast.makeText(this,"서버 주소를 저장했어요.",Toast.LENGTH_SHORT).show();});
        EditText code=new EditText(this);code.setSingleLine(true);code.setHint("6자리 인증번호");code.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_VARIATION_PASSWORD);code.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(6)});code.setPadding(16,12,16,12);code.setBackground(rounded(0xF8FFFFFF,18));LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.topMargin=10;page.addView(code,cp);
        Button send=new Button(this);send.setText("등록된 이메일로 인증번호 보내기");page.addView(send);
        send.setOnClickListener(v->{String base=endpoint.getText().toString().trim().replaceAll("/+$","");if(!base.startsWith("https://")){endpoint.setError("HTTPS 주소를 입력해 주세요.");return;}getSharedPreferences("lch_admin",MODE_PRIVATE).edit().putString("server_url",base).apply();try{org.json.JSONObject body=new org.json.JSONObject();body.put("install_id",installId());callAdminApi(base+"/v1/admin/request-code",body,r->Toast.makeText(this,"인증번호를 등록된 관리자 이메일로 보냈어요. 5분 안에 입력해 주세요.",Toast.LENGTH_LONG).show(),e->Toast.makeText(this,"전송 실패: "+e,Toast.LENGTH_LONG).show());}catch(Exception e){Toast.makeText(this,"요청을 만들지 못했어요.",Toast.LENGTH_SHORT).show();}});
        Button verify=new Button(this);verify.setText("인증하고 관리자 패널 열기");page.addView(verify);
        verify.setOnClickListener(v->{String value=code.getText().toString().trim();String base=serverUrl();if(base.isEmpty()){Toast.makeText(this,"먼저 서버 주소를 저장해 주세요.",Toast.LENGTH_SHORT).show();return;}if(!value.matches("\\d{6}")){code.setError("6자리 인증번호를 입력해 주세요.");return;}try{org.json.JSONObject body=new org.json.JSONObject();body.put("install_id",installId());body.put("code",value);callAdminApi(base+"/v1/admin/verify-code",body,r->{String token=r.optString("session_token","");if(token.length()!=64){Toast.makeText(this,"서버 응답 오류",Toast.LENGTH_SHORT).show();return;}getSharedPreferences("lch_admin",MODE_PRIVATE).edit().putString("session_token",token).apply();adminUnlocked=true;showAdminPanel();},e->Toast.makeText(this,"인증 실패: "+e,Toast.LENGTH_LONG).show());}catch(Exception e){Toast.makeText(this,"인증 요청 오류",Toast.LENGTH_SHORT).show();}});
        TextView back=text("‹ 설정으로 돌아가기",16,true);back.setPadding(14,18,14,18);back.setOnClickListener(v->showSettings());page.addView(back);
    }
    private void showAdminPanel() {
        if(!adminUnlocked){showSettings();return;}
        preparePage("LCH 관리자 패널","인증된 관리자 · 실제 서버 신고 목록");
        TextView state=text("신고 목록을 불러오는 중…",14,true);page.addView(state);
        Button refresh=new Button(this);refresh.setText("신고 목록 새로고침");page.addView(refresh);
        LinearLayout reports=vertical();page.addView(reports);
        Runnable load=()->{String base=serverUrl();if(base.isEmpty()){state.setText("서버 주소가 설정되지 않았어요.");return;}
            callAdminApi(base+"/v1/admin/issues",null,r->{reports.removeAllViews();org.json.JSONArray items=r.optJSONArray("reports");int count=items==null?0:items.length();state.setText("서버 신고 "+count+"건");
                for(int i=0;i<count;i++){org.json.JSONObject item=items.optJSONObject(i);if(item==null)continue;LinearLayout card=vertical();card.setPadding(16,14,16,14);card.setBackground(rounded(0xF8FFFFFF,20));card.addView(text(item.optString("category","기타")+" · "+item.optString("status","new"),16,true));TextView detail=text(item.optString("description","")+"\\n"+item.optString("created_at",""),14,false);detail.setPadding(0,8,0,0);card.addView(detail);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=10;reports.addView(card,p);}
            },e->state.setText("신고 목록을 가져오지 못했어요: "+e));};
        refresh.setOnClickListener(v->load.run());load.run();
        TextView logout=text("관리자 로그아웃",16,true);logout.setPadding(14,18,14,18);logout.setOnClickListener(v->{getSharedPreferences("lch_admin",MODE_PRIVATE).edit().remove("session_token").apply();adminUnlocked=false;showSettings();});page.addView(logout);
    }

    private void addInfoCard(String heading, String body) {
        LinearLayout card = vertical();
        card.setPadding(16, 14, 16, 14);
        card.setBackground(rounded(0xF8FFFFFF, 20));
        TextView h = text(heading, 17, true);
        card.addView(h);
        TextView b = text(body, 14, false);
        b.setPadding(0, 8, 0, 0);
        card.addView(b);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 12;
        page.addView(card, p);
    }
}
