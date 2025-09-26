package com.example.counterapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;


public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView textRandom = findViewById(R.id.textRandom);
        Button buttonPrevious = findViewById(R.id.button_previous) ;

        // it will get count from the main avctivity
        int count = getIntent().getIntExtra("count", 0) ;

        if (count > 0)
        {
            Random random = new Random();
            int randomNumber = random.nextInt(count + 1); // it will give random number between 0 and the couunt
            textRandom.setText("Random Number: " + randomNumber);
        }
        else
            textRandom.setText("No count yet!");

        // button to take the user back to main activity
        buttonPrevious.setOnClickListener(v ->
        {

            Intent intent = new Intent(SecondActivity.this, MainActivity.class) ;
            startActivity(intent);
            finish();
        }) ;
    }
}
