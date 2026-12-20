package com.lch.os.music;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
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
import java.io.IOException;

public class MainActivity extends Activity {
    private MediaPlayer player;
    private Uri track;
    private TextView trackName, playButton;
    private final int ink=Color.rgb(53,66,84);
    private GradientDrawable rounded(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    private TextView label(String s,int z,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextColor(ink);t.setTextSize(z);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    @Override public void onCreate(Bundle b){
        super.onCreate(b);getWindow().setStatusBarColor(0xFFDCEFFA);getWindow().setNavigationBarColor(0xFFFAE6EF);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        ScrollView scroll=new ScrollView(this);LinearLayout page=column();page.setPadding(20,18,20,24);
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFFDCEFFA,0xFFFAE6EF}));
        scroll.addView(page);setContentView(scroll);
        page.addView(label("LCH 음악",30,true));
        TextView sub=label("좋아하는 음악을 편하게 들어요",14,false);sub.setPadding(2,4,2,24);page.addView(sub);
        TextView art=label("♫",76,true);art.setGravity(Gravity.CENTER);art.setTextColor(0xFF718BA8);art.setBackground(rounded(0xF8FFFFFF,28));
        LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,230);page.addView(art,ap);
        trackName=label("재생할 음악을 선택하세요",18,true);trackName.setGravity(Gravity.CENTER);trackName.setPadding(4,22,4,18);page.addView(trackName);
        TextView choose=label("＋   음악 선택하기",16,true);choose.setGravity(Gravity.CENTER);choose.setPadding(14,16,14,16);choose.setBackground(rounded(0xF8FFFFFF,20));
        choose.setOnClickListener(v->chooseTrack());LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);page.addView(choose,cp);
        playButton=label("▶   재생",18,true);playButton.setGravity(Gravity.CENTER);playButton.setPadding(14,18,14,18);playButton.setBackground(rounded(0xFFDCEFFA,22));
        playButton.setOnClickListener(v->togglePlayback());LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,-2);pp.topMargin=14;page.addView(playButton,pp);
        TextView note=label("선택한 오디오 파일을 기기에서 재생합니다.",12,false);note.setGravity(Gravity.CENTER);note.setPadding(0,18,0,0);page.addView(note);
        TextView foot=label("LCH 음악 미리보기 · 0.1.0",12,false);foot.setGravity(Gravity.CENTER);foot.setPadding(0,24,0,0);page.addView(foot);
    }
    private void chooseTrack(){
        Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("audio/*");i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try{startActivityForResult(i,30);}catch(Exception e){Toast.makeText(this,"음악 선택기를 열 수 없습니다.",Toast.LENGTH_SHORT).show();}
    }
    private void togglePlayback(){
        if(track==null){Toast.makeText(this,"먼저 음악을 선택해 주세요.",Toast.LENGTH_SHORT).show();return;}
        if(player!=null&&player.isPlaying()){player.pause();playButton.setText("▶   재생");return;}
        if(player!=null){player.start();playButton.setText("Ⅱ   일시정지");return;}
        try{
            player=new MediaPlayer();player.setDataSource(this,track);
            player.setOnPreparedListener(mp->{mp.start();playButton.setText("Ⅱ   일시정지");});
            player.setOnCompletionListener(mp->playButton.setText("▶   다시 재생"));
            player.setOnErrorListener((mp,what,extra)->{playButton.setText("▶   재생");Toast.makeText(this,"이 오디오 파일은 재생할 수 없습니다.",Toast.LENGTH_SHORT).show();releasePlayer();return true;});
            player.prepareAsync();
            playButton.setText("음악 준비 중…");
        }catch(IOException|IllegalStateException e){Toast.makeText(this,"음악을 열지 못했습니다.",Toast.LENGTH_SHORT).show();releasePlayer();}
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==30&&resultCode==RESULT_OK&&data!=null&&data.getData()!=null){
            releasePlayer();track=data.getData();trackName.setText("선택한 음악\n"+track.getLastPathSegment());playButton.setText("▶   재생");
        }
    }
    private void releasePlayer(){if(player!=null){try{player.release();}catch(Exception ignored){}player=null;}}
    @Override protected void onDestroy(){releasePlayer();super.onDestroy();}
}
