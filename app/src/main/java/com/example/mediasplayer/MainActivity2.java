package com.example.mediasplayer;

import android.net.Uri;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.VideoView;
import android.widget.ImageButton;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    private VideoView videoView;
    private int[] videoPlaylist = {R.raw.videoplayback};
    private int currentVideo = 0;
    private boolean isPlaying = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        videoView = findViewById(R.id.videoView);
        TextView videoTitle = findViewById(R.id.videoTitle);
        ImageButton btnPlayPause = findViewById(R.id.btnPlayPause);
        ImageButton btnNext = findViewById(R.id.btnNext);
        Button btnBack = findViewById(R.id.btnBack);


        videoTitle.setText("31 Minutos - Hermanos Computadores de Paine - Mister Guantecillo");


        Animation bounceAnim = AnimationUtils.loadAnimation(this, R.anim.bounce);
        videoTitle.startAnimation(bounceAnim);

        playVideo(currentVideo);

        btnPlayPause.setOnClickListener(v -> {
            if (videoView.isPlaying()) {
                videoView.pause();
                isPlaying = false;
                btnPlayPause.setImageResource(R.drawable.playplayersongicon);
            } else {
                videoView.start();
                isPlaying = true;
                btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
            }
        });

        btnNext.setOnClickListener(v -> {
            currentVideo = (currentVideo + 1) % videoPlaylist.length;
            playVideo(currentVideo);
            btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
        });

        btnBack.setOnClickListener(v -> {
            videoView.stopPlayback();
            finish();
        });
    }

    private void playVideo(int index) {
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + videoPlaylist[index]);
        videoView.setVideoURI(videoUri);
        videoView.setOnCompletionListener(mp -> {
            currentVideo = (currentVideo + 1) % videoPlaylist.length;
            playVideo(currentVideo);
        });
        videoView.start();
        isPlaying = true;
    }
}
