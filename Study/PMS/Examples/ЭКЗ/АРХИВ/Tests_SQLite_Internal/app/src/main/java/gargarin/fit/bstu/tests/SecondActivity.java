package gargarin.fit.bstu.tests;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import android.database.sqlite.*;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
    }

    public void onClickToStorage(View view){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    public void onClickSend(View view) {
        EditText cardNum =  (EditText) findViewById(R.id.cardNumberField);
        EditText exp =  (EditText) findViewById(R.id.expDateField);
        EditText cvv =  (EditText) findViewById(R.id.cvvField);
        EditText postal =  (EditText) findViewById(R.id.postalCodeField);
        EditText country =  (EditText) findViewById(R.id.countyField);
        EditText mob =  (EditText) findViewById(R.id.mobField);

        SQLiteDatabase db = getBaseContext().openOrCreateDatabase("test.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS text (cardNum varchar(50), expiration varchar(50), cvv varchar(50), postal varchar(50), country varchar(50), mobile varchar(50))");
        db.execSQL("INSERT INTO text VALUES ('" + cardNum.getEditableText().toString() + "', '"
                        + exp.getEditableText().toString() + "','"
                        + cvv.getEditableText().toString() + "','"
                        + postal.getEditableText().toString() + "','"
                        + country.getEditableText().toString() + "','"
                        + mob.getEditableText().toString() + "')");
        Toast toast = Toast.makeText(this, "Success", Toast.LENGTH_LONG);
        toast.show();
        db.close();
    }
}