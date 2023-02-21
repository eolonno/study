package com.example.timecalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements View.OnFocusChangeListener {

    private EditText text1,text2,text3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        text1 = (EditText) findViewById(R.id.editTextTextPersonName5);
        text2 = (EditText) findViewById(R.id.editTextTextPersonName6);
        text3 = (EditText) findViewById(R.id.editTextTextPersonName7);
        text1.setOnFocusChangeListener((View.OnFocusChangeListener) this);
        text2.setOnFocusChangeListener((View.OnFocusChangeListener) this);
        text3.setOnFocusChangeListener((View.OnFocusChangeListener) this);
    }

        TextWatcher watcher1 = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {

        }
        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String myString = s.toString();
            if (!myString.isEmpty()) {
                double s1 = Double.parseDouble(s.toString());
                double s2 = s1 * 1000;
                double s3 = s1 * 1000000;
                String str2 = Double.toString(s2);
                String str3 = Double.toString(s3);
                text2.setText(str2);
                text3.setText(str3);
            }
            else {
                text2.setText("");
                text3.setText("");
            }
        }
        @Override
        public void afterTextChanged(Editable s) {
        }
    };
        TextWatcher watcher2 = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }
        @Override
        public void onTextChanged(CharSequence f, int start, int before, int count) {
            String myString = f.toString();
            if (!myString.isEmpty()) {
                double s1 = Double.parseDouble(f.toString());
                double s2 = s1 / 1000;
                double s3 = s1 * 1000;
                String str2 = Double.toString(s2);
                String str3 = Double.toString(s3);
                text1.setText(str2);
                text3.setText(str3);
            }
            else {
                text1.setText("");
                text3.setText("");
            }
        }
        @Override
        public void afterTextChanged(Editable s) {

        }
    };
    TextWatcher watcher3 = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }
        @Override
        public void onTextChanged(CharSequence k, int start, int before, int count) {
            String myString = k.toString();
            if (!myString.isEmpty()) {
                double s1 = Double.parseDouble(k.toString());
                double s2 = s1 / 1000;
                double s3 = s1 / 1000000;
                String str2 = Double.toString(s2);
                String str3 = Double.toString(s3);
                text2.setText(str2);
                text1.setText(str3);
            }
            else {
                text2.setText("");
                text1.setText("");
            }
        }
        @Override
        public void afterTextChanged(Editable s) {
        }
    };
    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if ((v == findViewById(R.id.editTextTextPersonName5)) && (hasFocus==true))
        {
            text1.addTextChangedListener(watcher1);
        }else{
            text1.removeTextChangedListener(watcher1);
        }
        if ((v == findViewById(R.id.editTextTextPersonName6)) && (hasFocus==true))
        {
            text2.addTextChangedListener(watcher2);
        }else {
            text2.removeTextChangedListener(watcher2);
        }
        if((v== findViewById(R.id.editTextTextPersonName7)) && (hasFocus == true))
        {
            text3.addTextChangedListener(watcher3);
        }else {
            text3.removeTextChangedListener(watcher3);
        }
    }
}