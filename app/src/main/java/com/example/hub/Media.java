package com.example.hub;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Media extends AppCompatActivity {

    Button b1, b2, b3;
    SeekBar seekBar;
    ImageView imageView;
    TextView textView6, textView7;

    MediaPlayer mp;
    Handler handler = new Handler();

    int currentSong = 0;


    int[] songs = {
            R.raw.song,
            R.raw.song2,
            R.raw.song3
    };


    int[] images = {
            R.drawable.image,
            R.drawable.image2,
            R.drawable.image3
    };


    String[] songNames = {
            "Kokh Ke Rath Mein",
            "Yeh Awarapan",
            "Barbaad Reprise"
    };


    String[] artists = {
            "Ananya Bhat",
            "Arijit Singh",
            "Shilpa Rao"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        b1 = findViewById(R.id.buttonPrevious);
        b2 = findViewById(R.id.buttonPlay);
        b3 = findViewById(R.id.buttonNext);

        seekBar = findViewById(R.id.seekBar);

        imageView = findViewById(R.id.imageView);
        textView6 = findViewById(R.id.textView6);
        textView7 = findViewById(R.id.textView7);

        loadSong(currentSong);


        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mp.isPlaying()) {
                    mp.pause();
                    b2.setText("▶");
                } else {
                    mp.start();
                    b2.setText("⏸");
                }
            }
        });

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                currentSong--;

                if (currentSong < 0) {
                    currentSong = songs.length - 1;
                }

                loadSong(currentSong);
                mp.start();
                b2.setText("⏸");
            }
        });

        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                currentSong++;

                if (currentSong >= songs.length) {
                    currentSong = 0;
                }

                loadSong(currentSong);
                mp.start();
                b2.setText("⏸");
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                if (fromUser && mp != null) {
                    mp.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        handler.post(updateSeekBar);
    }

    private void loadSong(int index) {

        if (mp != null) {
            mp.stop();
            mp.release();
        }

        mp = MediaPlayer.create(this, songs[index]);

        imageView.setImageResource(images[index]);
        textView6.setText(songNames[index]);
        textView7.setText(artists[index]);

        seekBar.setMax(mp.getDuration());

        mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {

                currentSong++;

                if (currentSong >= songs.length) {
                    currentSong = 0;
                }

                loadSong(currentSong);
                mp.start();
                b2.setText("⏸");
            }
        });
    }

    Runnable updateSeekBar = new Runnable() {
        @Override
        public void run() {

            if (mp != null) {
                seekBar.setProgress(mp.getCurrentPosition());
            }

            handler.postDelayed(this, 500);
        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (mp != null) {
            mp.release();
            mp = null;
        }

        handler.removeCallbacks(updateSeekBar);
    }
}