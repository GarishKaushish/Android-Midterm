package com.example.audioplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAudio1 , btnAudio2  , btnAudio3 ;
    ImageView imageView  ;
    SeekBar seekBar;
    MediaPlayer  mediaPlayer;

    int  audios[]={ R.raw.cat ,R.raw.dog ,R.raw.chick};
    int images[]={R.drawable.cat,R.drawable.dog, R.drawable.chick};
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState) ;
        setContentView(R.layout.activity_main);

        btnAudio1 = findViewById(R.id.btnAudio1) ;

        btnAudio2 = findViewById(R.id.btnAudio2);

        btnAudio3 = findViewById(R.id.btnAudio3);
        imageView = findViewById(R.id.imageView) ;
        seekBar = findViewById(R.id.seekBar) ;

        btnAudio1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                playAudio(0);
            }
        });

        btnAudio2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playAudio(1);
            }
        });

        btnAudio3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playAudio(2 ) ;
            }
        });
    }

    void playAudio(int index)

    {
        if(mediaPlayer!=null)
        {
            mediaPlayer.release();

        }

        mediaPlayer = MediaPlayer.create(this ,audios[index]) ;

        mediaPlayer.start() ;
        imageView.setImageResource(images[index]);
        seekBar.setMax(mediaPlayer.getDuration());

        new Thread(new Runnable()
        {
            @Override
            public void run()
            {
                while(mediaPlayer!=null && mediaPlayer.isPlaying())
                {
                    runOnUiThread(new Runnable()

                    {
                        @Override
                        public void run()

                        {
                            seekBar.setProgress(mediaPlayer.getCurrentPosition()) ;
                        }
                    });
                    try
                    {
                        Thread.sleep(400);
                    }
                    catch (InterruptedException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }
}
