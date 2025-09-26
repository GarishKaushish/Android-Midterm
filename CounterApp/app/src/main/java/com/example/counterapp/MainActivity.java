package com.example.counterapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int count = 0; // initiall count is  0
    TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //it will connect to xml
        textView = findViewById(R.id.textView)  ;
        Button buttonCount = findViewById(R.id.button_count);

        Button buttonRandom = findViewById(R.id.button_random);
        Button buttonToast = findViewById(R.id.button_toast);
        // for cont button when pressed increase by 1
        buttonCount.setOnClickListener(v -> {
            count++;

            textView.setText(String.valueOf(count));
        });



        // when randoim buitton is clicked and send to second activcity
        buttonRandom.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);

            intent.putExtra("count", count) ;
            startActivity(intent) ;
        });

        // it will show message when toast button is clicked
        buttonToast.setOnClickListener(v -> {

            Toast.makeText(MainActivity.this, " Current count is" + count, Toast.LENGTH_SHORT).show()  ;
        });
    }
}
