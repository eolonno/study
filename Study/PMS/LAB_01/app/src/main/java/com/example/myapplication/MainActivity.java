package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        for (int count = 0; count < 10; count++) {
            Log.d("MainActivity", " counter = " + count);
        }
        
        displayText();
    }
    // TODO: leave the university
    private void displayText() {
        TextFunction tf = new TextFunction();
        TextView nt = findViewById(R.id.textView);
        nt.setText(tf.getValue());
    }

}