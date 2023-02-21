package com.fit.bstu.myapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText login, pass, email, date, phone;
    Button savebtn;
    UserDatabaseHelper dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new UserDatabaseHelper(this);

        login = (EditText)findViewById(R.id.login);
        pass = (EditText)findViewById(R.id.password);
        email = (EditText)findViewById(R.id.editTextTextEmailAddress);
        date = (EditText)findViewById(R.id.editTextDate);

        phone = (EditText)findViewById(R.id.phone);
        savebtn = (Button)findViewById(R.id.button);
        savebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AddData();
            }
        });
    }

    public void AddData()
    {
        try {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(dbHelper.KEY_LOGIN, login.getText().toString());
            contentValues.put(dbHelper.KEY_PASS, pass.getText().toString());
            contentValues.put(dbHelper.KEY_EMAIL, email.getText().toString());
            contentValues.put(dbHelper.KEY_DATE, date.getText().toString());
            contentValues.put(dbHelper.KEY_PHONE, phone.getText().toString());
            db.insert(dbHelper.TABLE_USERS, null, contentValues);
            Toast.makeText(getApplicationContext(), "Успешно сохранено", Toast.LENGTH_LONG).show();
        }
        catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Ошибка сохранения", Toast.LENGTH_LONG).show();
        }
    }
}