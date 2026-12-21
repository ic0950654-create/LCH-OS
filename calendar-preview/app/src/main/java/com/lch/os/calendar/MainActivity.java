package com.lch.os.calendar;
import android.app.*;import android.os.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;import java.text.*;import java.util.*;
public class MainActivity extends Activity{
 Calendar shown=Calendar.getInstance(),selected=Calendar.getInstance();TextView month,selectedLabel;EditText note;LinearLayout grid,root;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
 ScrollView sc=new ScrollView(this);root=new LinearLayout(this);root.setOrientation(1);root.setPadding(20,24,20,24);root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));sc.addView(root);setContentView(sc);
 TextView h=label("LCH 달력",30,true);root.addView(h);root.addView(label("날짜별 일정 메모를 저장해요",14,false));
 LinearLayout nav=new LinearLayout(this);Button prev=new Button(this);prev.setText("〈");Button next=new Button(this);next.setText("〉");month=label("",19,true);nav.addView(prev);nav.addView(month,new LinearLayout.LayoutParams(0,-2,1));nav.addView(next);root.addView(nav);
 prev.setOnClickListener(v->{shown.add(Calendar.MONTH,-1);draw();});next.setOnClickListener(v->{shown.add(Calendar.MONTH,1);draw();});
 grid=new LinearLayout(this);grid.setOrientation(1);root.addView(grid);
 selectedLabel=label("",17,true);selectedLabel.setPadding(0,18,0,8);root.addView(selectedLabel);
 note=new EditText(this);note.setHint("선택한 날짜의 일정 메모");note.setGravity(Gravity.TOP);note.setMinLines(3);root.addView(note);
 Button save=new Button(this);save.setText("일정 저장");root.addView(save);save.setOnClickListener(v->saveNote());
 Button clear=new Button(this);clear.setText("이 날짜 일정 삭제");root.addView(clear);clear.setOnClickListener(v->{getPreferences(0).edit().remove(key(selected)).apply();note.setText("");draw();Toast.makeText(this,"일정을 삭제했어요.",Toast.LENGTH_SHORT).show();});
 draw();
 }
 TextView label(String s,int z,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(0xFF354254);if(bold)t.setTypeface(null,1);return t;}
 String key(Calendar c){return "event_"+new SimpleDateFormat("yyyyMMdd",Locale.KOREA).format(c.getTime());}
 void saveNote(){String s=note.getText().toString().trim();if(s.isEmpty()){Toast.makeText(this,"일정 내용을 입력해 주세요.",Toast.LENGTH_SHORT).show();return;}getPreferences(0).edit().putString(key(selected),s).apply();draw();Toast.makeText(this,"일정을 저장했어요.",Toast.LENGTH_SHORT).show();}
 void selectDay(int day){selected.setTimeInMillis(shown.getTimeInMillis());selected.set(Calendar.DAY_OF_MONTH,day);selectedLabel.setText(new SimpleDateFormat("yyyy년 M월 d일 EEEE",Locale.KOREA).format(selected.getTime()));note.setText(getPreferences(0).getString(key(selected),""));drawGrid();}
 void draw(){month.setText(new SimpleDateFormat("yyyy년 M월",Locale.KOREA).format(shown.getTime()));int day=Math.min(selected.get(Calendar.DAY_OF_MONTH),shown.getActualMaximum(Calendar.DAY_OF_MONTH));selectDay(day);}
 void drawGrid(){grid.removeAllViews();String[] weekdays={"일","월","화","수","목","금","토"};LinearLayout header=new LinearLayout(this);for(String day:weekdays){TextView t=label(day,13,true);t.setGravity(Gravity.CENTER);header.addView(t,new LinearLayout.LayoutParams(0,-2,1));}grid.addView(header);
 Calendar first=(Calendar)shown.clone();first.set(Calendar.DAY_OF_MONTH,1);int offset=first.get(Calendar.DAY_OF_WEEK)-Calendar.SUNDAY;int days=shown.getActualMaximum(Calendar.DAY_OF_MONTH);int cell=0;for(int row=0;row<6;row++){LinearLayout line=new LinearLayout(this);for(int col=0;col<7;col++){int day=cell-offset+1;TextView t=label(day>0&&day<=days?String.valueOf(day):"",14,false);t.setGravity(Gravity.CENTER);t.setPadding(2,10,2,10);if(day>0&&day<=days){Calendar d=(Calendar)shown.clone();d.set(Calendar.DAY_OF_MONTH,day);boolean has=!getPreferences(0).getString(key(d),"").isEmpty();t.setText(day+(has?" •":""));if(day==selected.get(Calendar.DAY_OF_MONTH)&&shown.get(Calendar.MONTH)==selected.get(Calendar.MONTH)&&shown.get(Calendar.YEAR)==selected.get(Calendar.YEAR))t.setBackground(round(0xFFD0E8F7,12));else t.setBackground(round(0xF8FFFFFF,12));final int chosen=day;t.setOnClickListener(v->selectDay(chosen));}line.addView(t,new LinearLayout.LayoutParams(0,-2,1));cell++;}grid.addView(line);}}
 GradientDrawable round(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
}