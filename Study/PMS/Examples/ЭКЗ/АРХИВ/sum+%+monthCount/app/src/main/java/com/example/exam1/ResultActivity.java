package com.example.exam1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        double sum,percent,result;
        String resultS="";
        int count;
        final TextView textView=findViewById(R.id.txtviewResult);
        final Button button=findViewById(R.id.buttonBack);
        final Intent intent=new Intent(this,MainActivity.class);
        Bundle arguments = getIntent().getExtras();
        sum=arguments.getDouble("sum");
        percent=arguments.getDouble("percent");
        count=arguments.getInt("count");
        result=sum*(percent*Math.pow(1+percent,count))/(Math.pow(1+percent,count)-1);
        for (int i=0;i<count;i++) {
            resultS+=result+"\n";
        }
        textView.setText(resultS);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            }
        });

    }
}
