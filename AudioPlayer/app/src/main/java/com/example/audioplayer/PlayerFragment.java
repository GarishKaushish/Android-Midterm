package com.example.audioplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

public class PlayerFragment extends Fragment {

    MediaPlayer  mediaPlayer;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        View v = inflater.inflate(R.layout.fragment_player, container, false);


        mediaPlayer  =  MediaPlayer.create(getContext(), R.raw.ding);
        mediaPlayer.start();

        return v;
    }

    @Override
    public void onDestroy()
    {
        super.onDestroy();
        if(mediaPlayer!=null)

        {
            mediaPlayer.release();
            mediaPlayer=null;
        }
    }
}
