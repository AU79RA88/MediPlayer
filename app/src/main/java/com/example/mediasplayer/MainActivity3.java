package com.example.mediasplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private int[] playlist = {
            R.raw.gold,
            R.raw.toxicity,
            R.raw.smellsliketeenspirit
    };

    private int[] images = {
            R.drawable.spandaugold,
            R.drawable.downtoxicity,
            R.drawable.nirvana
    };

    private String[] titles = {
            "Gold - Spandau Ballet",
            "System of a Down - Toxicity",
            "Nirvana - Smells Like Teen Spirit"
    };

    private int currentTrack = 0;
    private boolean isPlaying = false;

    private ImageButton btnPlayPause;
    private ImageView songImage;
    private TextView songTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnPlayPause = findViewById(R.id.btnPlayPause);
        ImageButton btnNext = findViewById(R.id.btnNext);
        ImageButton btnPrevious = findViewById(R.id.btnPrevious);
        Button btnBack = findViewById(R.id.btnBack);
        songImage = findViewById(R.id.songImage);
        songTitle = findViewById(R.id.songTitle);

        btnPlayPause.setOnClickListener(v -> togglePlayPause());
        btnNext.setOnClickListener(v -> nextTrack());
        btnPrevious.setOnClickListener(v -> previousTrack());
        btnBack.setOnClickListener(v -> {
            stopAudio();
            finish();
        });

        playTrack(currentTrack);
        updatePlayPauseIcon();
    }

    private void playTrack(int index) {
        stopAudio();
        mediaPlayer = MediaPlayer.create(this, playlist[index]);
        mediaPlayer.setOnCompletionListener(mp -> {
            currentTrack = (currentTrack + 1) % playlist.length;
            playTrack(currentTrack);
        });
        mediaPlayer.start();
        isPlaying = true;
        updatePlayPauseIcon();
        updateVisuals(index);
    }

    private void updateVisuals(int index) {

        songImage.setImageResource(images[index]);
        songTitle.setText(titles[index]);

        songTitle.startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_in_right));
    }

    private void togglePlayPause() {
        if (mediaPlayer != null) {
            if (isPlaying) {
                mediaPlayer.pause();
                isPlaying = false;
            } else {
                mediaPlayer.start();
                isPlaying = true;
            }
            updatePlayPauseIcon();
        }
    }

    private void updatePlayPauseIcon() {
        if (isPlaying) {
            btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
        } else {
            btnPlayPause.setImageResource(R.drawable.playplayersongicon);
        }
    }

    private void nextTrack() {
        currentTrack = (currentTrack + 1) % playlist.length;
        playTrack(currentTrack);
    }

    private void previousTrack() {
        currentTrack = (currentTrack - 1 + playlist.length) % playlist.length;
        playTrack(currentTrack);
    }

    private void stopAudio() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
            isPlaying = false;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAudio();
    }
}
