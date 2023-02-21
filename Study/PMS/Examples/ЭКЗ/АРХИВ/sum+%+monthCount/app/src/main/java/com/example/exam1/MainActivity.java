package com.example.exam1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final EditText etextFirst=findViewById(R.id.etextFirst);
        final EditText etextSecond=findViewById(R.id.etextSecond);
        final EditText etextThird=findViewById(R.id.etextThird);
        final Button button=findViewById(R.id.button);
        //вынесли потому что this в онклик это будет лисенер нажатия на кнопку
        final Intent intent=new Intent(this, ResultActivity.class);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double sum=0.0,percent=0.0;
                int count=0;
                try {
                    sum=Double.parseDouble(etextFirst.getText().toString());
                    percent=Double.parseDouble(etextSecond.getText().toString());
                    count=Integer.parseInt(etextThird.getText().toString());
                    if (sum<0.0||percent<0.0||count<0.0) throw new Exception();

                    intent.putExtra("sum",sum);
                    intent.putExtra("percent",percent);
                    intent.putExtra("count",count);
                    startActivity(intent);
                }
                catch (Exception e) {


                }
            }
        });
    }
}
