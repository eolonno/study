package gargarin.fit.bstu.tests;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickToSQLite(View view){
        Intent intent = new Intent(this, SecondActivity.class);
        startActivity(intent);
    }

    public void onClickSend(View view) {
        try {
            FileOutputStream fileobj = openFileOutput("test.txt", MODE_PRIVATE);
            EditText phone = (EditText) findViewById(R.id.phone);
            EditText password = (EditText) findViewById(R.id.Password);
            byte[] byteArr = (phone.getEditableText().toString() + " " + password.getEditableText().toString()).getBytes();
            fileobj.write(byteArr);
            fileobj.close();
            Toast toast = Toast.makeText(this, "Success", Toast.LENGTH_LONG);
            toast.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}