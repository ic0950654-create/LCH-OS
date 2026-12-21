package com.lch.os.update;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private LinearLayout list;
    private TextView status;
    private String selected = "전체";
    private final String[] categories = {"전체","시스템","앱","디자인","보안","성능","네트워크","호환성"};
    private final String[] titles = {
        "시스템 안정성 점검","LCH 기본 앱 개선","파스텔 테마 개선",
        "보안 업데이트 확인","메모리 사용 최적화","Wi-Fi 연결 안정성","기기 호환성 점검"
    };
    private final String[] groups = {"시스템","앱","디자인","보안","성능","네트워크","호환성"};
    private final String[] details = {
        "시스템 오류 수정 사항을 확인합니다.","기본 앱의 오류와 사용성을 개선합니다.",
        "아이콘과 화면 색상 표시를 다듬습니다.","보안 취약점 수정 여부를 확인합니다.",
        "메모리와 배터리 사용을 개선합니다.","무선 연결 관련 수정 사항을 확인합니다.",
        "SM-T536 및 Android 6.0.1 호환성을 확인합니다."
    };

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20,24,20,24);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xffe5f4ff,0xffffeaf1}));
        scroll.addView(root); setContentView(scroll);

        TextView title = text("LCH 업데이트 센터",27,true);
        root.addView(title);
        TextView version = text("LCH OS 0.1 테스트 버전\n카테고리별 문제 해결 업데이트",16,false);
        version.setPadding(0,12,0,18); root.addView(version);

        status = text("업데이트 상태: 확인 전",15,true);
        status.setPadding(0,8,0,14); root.addView(status);

        TextView label = text("업데이트 카테고리",19,true); label.setPadding(0,8,0,8); root.addView(label);
        for (String category : categories) {
            Button button = new Button(this);
            button.setText(category.equals("전체") ? "전체 업데이트" : category);
            root.addView(button);
            button.setOnClickListener(v -> { selected=category; render(); });
        }

        Button check = new Button(this);
        check.setText("선택한 카테고리 업데이트 확인");
        root.addView(check);
        check.setOnClickListener(v -> status.setText("테스트 모드: " + selected +
                " 카테고리의 업데이트 항목을 표시했어요. 실제 서버 확인 및 설치는 아직 연결되지 않았습니다."));
        TextView listTitle = text("업데이트 항목",20,true);
        listTitle.setPadding(0,18,0,8); root.addView(listTitle);
        list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); root.addView(list);
        TextView note = text("안전 안내: 이 버전은 업데이트 목록 화면을 시험하는 미리보기입니다. 실제 업데이트 파일 다운로드·설치 기능은 없습니다. 정식 업데이트는 기기 모델, 서명, 백업 및 복구 가능성을 확인한 뒤 제공해야 합니다.",13,false);
        note.setPadding(0,22,0,0); root.addView(note);
        render();
    }

    private TextView text(String value, int size, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size);
        t.setTextColor(0xff46516a); if(bold) t.setTypeface(null,1); return t;
    }

    private void render() {
        list.removeAllViews();
        int count=0;
        for(int i=0;i<groups.length;i++) {
            if(!selected.equals("전체") && !selected.equals(groups[i])) continue;
            LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(14,12,14,12);
            GradientDrawable bg = new GradientDrawable(); bg.setColor(0xeeffffff); bg.setCornerRadius(22);
            card.setBackground(bg);
            TextView name=text(groups[i]+" · "+titles[i],17,true);
            TextView detail=text(details[i]+"\n상태: 테스트 항목 · 설치 파일 없음",13,false);
            detail.setPadding(0,6,0,0); card.addView(name); card.addView(detail);
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,10);
            list.addView(card,lp); count++;
        }
        if(count==0) list.addView(text("표시할 업데이트가 없습니다.",14,false));
        status.setText("선택 카테고리: "+selected+" · "+count+"개 항목");
    }
}
