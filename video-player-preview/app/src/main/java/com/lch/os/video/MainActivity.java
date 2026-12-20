package com.lch.os.video;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;
import android.widget.MediaController;
import android.widget.Toast;

public class MainActivity extends Activity {
    private VideoView videoView;
    private TextView status;
    private static final int PICK_VIDEO = 41;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(218, 226, 250));
        getWindow().setNavigationBarColor(Color.rgb(218, 226, 250));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(22, 28, 22, 20);
        root.setBackgroundColor(Color.rgb(239, 244, 255));

        TextView title = new TextView(this);
        title.setText("LCH 동영상");
        title.setTextSize(28);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setTextColor(Color.rgb(63, 82, 125));
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("나만의 영상을 편하게 감상해요");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.rgb(112, 124, 153));
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.setMargins(0, 6, 0, 18);
        root.addView(subtitle, subParams);

        videoView = new VideoView(this);
        videoView.setBackgroundColor(Color.rgb(38, 43, 58));
        LinearLayout.LayoutParams videoParams = new LinearLayout.LayoutParams(-1, 0, 1);
        videoParams.setMargins(0, 4, 0, 18);
        root.addView(videoView, videoParams);

        status = new TextView(this);
        status.setText("재생할 동영상을 선택해 주세요.");
        status.setTextSize(14);
        status.setTextColor(Color.rgb(80, 91, 120));
        status.setGravity(Gravity.CENTER);
        root.addView(status, new LinearLayout.LayoutParams(-1, -2));

        Button choose = new Button(this);
        choose.setText("동영상 선택");
        choose.setAllCaps(false);
        choose.setOnClickListener(v -> chooseVideo());
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, -2);
        buttonParams.setMargins(0, 14, 0, 0);
        root.addView(choose, buttonParams);

        setContentView(root);
    }

    private void chooseVideo() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("video/*");
        try {
            startActivityForResult(intent, PICK_VIDEO);
        } catch (Exception e) {
            Toast.makeText(this, "파일 선택기를 열 수 없어요.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_VIDEO && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri == null) return;
            try {
                videoView.setVideoURI(uri);
                MediaController controls = new MediaController(this);
                controls.setAnchorView(videoView);
                videoView.setMediaController(controls);
                status.setText("동영상 준비 중…");
                videoView.setOnPreparedListener(mp -> {
                    status.setText("재생 중");
                    videoView.start();
                });
                videoView.setOnCompletionListener(mp -> status.setText("재생이 끝났어요."));
                videoView.setOnErrorListener((mp, what, extra) -> {
                    status.setText("이 동영상 형식은 재생할 수 없을 수 있어요.");
                    return true;
                });
            } catch (Exception e) {
                status.setText("동영상을 열지 못했어요.");
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (videoView != null && videoView.isPlaying()) videoView.pause();
    }
}

// LCH video preview build trigger.
