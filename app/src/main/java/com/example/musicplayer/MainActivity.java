package com.example.musicplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Button btn;
        Button btn1;
        btn=findViewById(R.id.button);
        btn1=findViewById(R.id.button2);

        MediaPlayer mediaplayer=MediaPlayer.create(this,R.raw.mysong);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               if(mediaplayer.isPlaying())
               {
                   mediaplayer.pause();
                   btn.setText("play");

               }else{
                   mediaplayer.start();
                   btn.setText("pause");
               }
            }
        });
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mediaplayer.stop();
            }
        });

    }
}