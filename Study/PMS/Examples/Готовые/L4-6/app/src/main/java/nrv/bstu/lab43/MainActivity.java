package nrv.bstu.lab43;

import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
//import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.google.firebase.database.*;
import android.os.Bundle;

import java.util.HashSet;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    Button btnAdd, btnRead, btnClear, btnUpd, btnDel;
    EditText etName, etEmail, etId, etLocation, etPhone, etLink;

    int PhoneID;
    int PhoneDelete;
    public static Cursor cursor;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdd = (Button) findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(this);

        btnRead = (Button) findViewById(R.id.btnRead);
        btnRead.setOnClickListener(this);

        btnUpd = (Button) findViewById(R.id.btnUpd);
        btnUpd.setOnClickListener(this);

        btnDel = (Button) findViewById(R.id.btnDel);
        btnDel.setOnClickListener(this);

        btnClear = (Button) findViewById(R.id.btnClear);
        btnClear.setOnClickListener(this);

        etName = (EditText) findViewById(R.id.etName);
        etEmail = (EditText) findViewById(R.id.etEmail);
        etId = (EditText) findViewById(R.id.etId);
        etLocation = (EditText) findViewById(R.id.etLocation);
        etPhone = (EditText) findViewById(R.id.etPhone);
        etLink = (EditText) findViewById(R.id.etLink);

        dbHelper = new DBHelper(this);





        //////////////////////
        Intent intent = getIntent();
        PhoneID = intent.getIntExtra("ID", -1);
        PhoneDelete = intent.getIntExtra("ToDelete", -1);

        if(PhoneID != -1){
            etId.setText(FirstActivity.phone.get(PhoneID));
          // etName.setText("Select name from contactDb where _id = " + PhoneID);
           // etName.setText();
        }else {

            FirstActivity.phone.add("");
        }


        SQLiteDatabase database = dbHelper.getWritableDatabase();
        String id = etId.getText().toString();//!!

        String query1 = "SELECT " + DBHelper.KEY_NAME + " FROM " + DBHelper.TABLE_CONTACTS + " WHERE " + DBHelper.KEY_ID + " = " + id ;
        Cursor cursor2 = database.rawQuery(query1, null);
        while (cursor2.moveToNext()) {
            int nameIndex = cursor2.getColumnIndex(DBHelper.KEY_NAME);
            etName.setText(cursor2.getString(nameIndex));

        }
        cursor2.close();

        FirebaseDatabase databaseF = FirebaseDatabase.getInstance();
        final String name = etName.getText().toString();
        DatabaseReference myRef = databaseF.getReference(name);
        /*String link = myRef.child("link").getKey().intern();
        etLink.setText(link);*/

        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                String link = dataSnapshot.child("link").getValue(String.class);
                etLink.setText(link);
                String email = dataSnapshot.child("email").getValue(String.class);
                etEmail.setText(email);
                String location = dataSnapshot.child("location").getValue(String.class);
                etLocation.setText(location);
                String phone = dataSnapshot.child("phone").getValue(String.class);
                etPhone.setText(phone);

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                //Log.w(TAG, "Failed to read value.", error.toException());
            }
        });


        //String query3 = "SELECT " + DBHelper.KEY_LINK + " FROM " + DBHelper.TABLE_CONTACTS + " WHERE " + DBHelper.KEY_ID + " = " + id ;
        //Cursor cursor3 = database.rawQuery(query3, null);
       // while (cursor3.moveToNext()) {
        //    int linkIndex = cursor3.getColumnIndex(DBHelper.KEY_LINK);
         //   etLink.setText(cursor3.getString(linkIndex));
       // }
        //cursor3.close();


        /*String query4 = "SELECT " + DBHelper.KEY_PHONE + " FROM " + DBHelper.TABLE_CONTACTS + " WHERE " + DBHelper.KEY_ID + " = " + id ;
        Cursor cursor4 = database.rawQuery(query4, null);
       while (cursor4.moveToNext()) {
           int phoneIndex = cursor4.getColumnIndex(DBHelper.KEY_PHONE);
           etPhone.setText(cursor4.getString(phoneIndex));
        }
        cursor4.close();

        String query5 = "SELECT " + DBHelper.KEY_LOCATION + " FROM " + DBHelper.TABLE_CONTACTS + " WHERE " + DBHelper.KEY_ID + " = " + id ;
        Cursor cursor5 = database.rawQuery(query5, null);
        while (cursor5.moveToNext()) {
            int locationIndex = cursor5.getColumnIndex(DBHelper.KEY_LOCATION);
            etLocation.setText(cursor5.getString(locationIndex));
        }
        cursor5.close();

        String query6 = "SELECT " + DBHelper.KEY_MAIL + " FROM " + DBHelper.TABLE_CONTACTS + " WHERE " + DBHelper.KEY_ID + " = " + id ;
        Cursor cursor6 = database.rawQuery(query6, null);
        while (cursor6.moveToNext()) {
            int mailIndex = cursor6.getColumnIndex(DBHelper.KEY_MAIL);
            etEmail.setText(cursor6.getString(mailIndex));
        }
        cursor6.close();*/

        if(PhoneDelete> 0 ){
            database.delete(DBHelper.TABLE_CONTACTS, DBHelper.KEY_ID + "=" + PhoneDelete, null);
            FirstActivity.arrayAdapter.notifyDataSetChanged();
        }

        //////////////////////


        //////////////////////
        //////////////////////
    }

    @Override
    public void onClick(View v) {

        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String id = etId.getText().toString();
        String location = etLocation.getText().toString();
        String phone = etPhone.getText().toString();
        String link = etLink.getText().toString();

        SQLiteDatabase database = dbHelper.getWritableDatabase();

        ContentValues contentValues = new ContentValues();


        ///////////////////////


        ///////////////////////


        switch (v.getId()) {

            case R.id.btnAdd:
                contentValues.put(DBHelper.KEY_NAME, name);
                contentValues.put(DBHelper.KEY_MAIL, email);
                contentValues.put(DBHelper.KEY_LINK, link);
                contentValues.put(DBHelper.KEY_LOCATION, location);
                contentValues.put(DBHelper.KEY_PHONE, phone);


                FirebaseDatabase databaseF = FirebaseDatabase.getInstance();
                DatabaseReference myRef = databaseF.getReference(name);
                myRef.child("name").setValue(name);
                myRef.child("email").setValue(email);
                myRef.child("link").setValue(link);
                myRef.child("location").setValue(location);
                myRef.child("phone").setValue(phone);


                database.insert(DBHelper.TABLE_CONTACTS, null, contentValues);
                ///////////////




                ///////////////
                break;

           case R.id.btnRead:
          //      String query1 = "SELECT " + DBHelper.KEY_NAME + " FROM " + DBHelper.TABLE_CONTACTS + " WHERE " + DBHelper.KEY_ID + " = " + id ;
          //      Cursor cursor2 = database.rawQuery(query1, null);
          //      while (cursor2.moveToNext()) {
          //          int nameIndex = cursor2.getColumnIndex(DBHelper.KEY_NAME);
          //          etName.setText(cursor2.getString(nameIndex));
          //      }
          //      cursor2.close();

                 cursor = database.query(DBHelper.TABLE_CONTACTS, null, null, null, null, null, null);
                FirstActivity.phone.clear();
                if (cursor.moveToFirst()) {
                    int idIndex = cursor.getColumnIndex(DBHelper.KEY_ID);
                    int nameIndex = cursor.getColumnIndex(DBHelper.KEY_NAME);
                    int emailIndex = cursor.getColumnIndex(DBHelper.KEY_MAIL);
                    int linkIndex = cursor.getColumnIndex(DBHelper.KEY_LINK);
                    int locationIndex = cursor.getColumnIndex(DBHelper.KEY_LOCATION);
                    int phoneIndex = cursor.getColumnIndex(DBHelper.KEY_PHONE);

                    do {
                        FirstActivity.phone.add("" + cursor.getInt(idIndex));//////////////////вставить сюда новый курсор
                        FirstActivity.arrayAdapter.notifyDataSetChanged();
                        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("nrv.bstu.lab43", Context.MODE_PRIVATE);

                        HashSet<String> set = new HashSet(FirstActivity.phone);
                        sharedPreferences.edit().putStringSet(DBHelper.KEY_ID,set).apply();

                        Log.d("mLog", "ID = " + cursor.getInt(idIndex) +
                                ", name = " + cursor.getString(nameIndex) +
                                ", link = " + cursor.getString(linkIndex) +
                                ", location = " + cursor.getString(locationIndex) +
                                ", phone = " + cursor.getString(phoneIndex) +
                                ", email = " + cursor.getString(emailIndex));

                    } while (cursor.moveToNext());

                } else
                    Log.d("mLog","0 rows");





              // SQLiteDatabase sqLiteDatabase = null;
              // String IDD = etId.getText().toString();

              // String query = "Select name from contacts where _id =" + IDD;
              // try{
              //     Cursor cursor = sqLiteDatabase.rawQuery(query, null);
              //     cursor.moveToFirst();
              //     etName.setText(cursor.getString(0));
              //     Log.v("Query", "Значение query = " + query);
              // }
              // catch (Exception e){
              //     e.printStackTrace();
              //     etName.setText("");
              // }



                cursor.close();
                break;

            case R.id.btnClear:
                database.delete(DBHelper.TABLE_CONTACTS, null, null);
                break;

            case R.id.btnUpd:
                if (id.equalsIgnoreCase("")){
                    break;
                }
                contentValues.put(DBHelper.KEY_MAIL, email);
                contentValues.put(DBHelper.KEY_NAME, name);
                contentValues.put(DBHelper.KEY_LINK, link);
                contentValues.put(DBHelper.KEY_PHONE, phone);
                contentValues.put(DBHelper.KEY_LOCATION,location);
                int updCount = database.update(DBHelper.TABLE_CONTACTS, contentValues, DBHelper.KEY_ID + "= ?", new String[] {id});


                FirebaseDatabase databaseFup = FirebaseDatabase.getInstance();
                DatabaseReference myRefup = databaseFup.getReference(name);
                myRefup.child("name").setValue(name);
                myRefup.child("email").setValue(email);
                myRefup.child("link").setValue(link);
                myRefup.child("location").setValue(location);
                myRefup.child("phone").setValue(phone);


                Log.d("mLog", "updates rows count = " + updCount);
                break;

            case R.id.btnDel:
                if (id.equalsIgnoreCase("")){
                    break;
                }
                int delCount = database.delete(DBHelper.TABLE_CONTACTS, DBHelper.KEY_ID + "=" + id, null);

                FirebaseDatabase databaseFdel = FirebaseDatabase.getInstance();
                DatabaseReference myRefdel = databaseFdel.getReference(name);
                myRefdel.child("name").removeValue();
                myRefdel.child("email").removeValue();
                myRefdel.child("link").removeValue();
                myRefdel.child("location").removeValue();
                myRefdel.child("phone").removeValue();

                Log.d("mLog", "deleted rows count = " + delCount);

        }
        dbHelper.close();




        Button Call = (Button)findViewById(R.id.CallBt);

        Call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel: "+ etPhone.getText().toString()));
                startActivity(intent);
            }
        });


        Button Send = (Button)findViewById(R.id.SendBtn);

        Send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String recipientList = etEmail.getText().toString();
                String[] recipients = recipientList.split(",");
                String subject = "Lab4";
                String message = "lab4";

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_EMAIL, recipients);
                intent.putExtra(Intent.EXTRA_SUBJECT, subject);
                intent.putExtra(Intent.EXTRA_TEXT, message);

                intent.setType("message/rfc822");
                startActivity(Intent.createChooser(intent, "Choose email client"));
            }
        });

        Button Map = (Button)findViewById(R.id.mapbt);

        Map.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //googlemap = ((MapFragment)getFragmentManager().findFragmentById(R.id.GeoLocationText)).getMap();

                //Intent intent = new Intent(Intent.ACTION_VIEW);
                //intent.setData(Uri.parse("geo: "+ LocationD));
                //startActivity(intent);

                Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + etLocation.getText().toString());
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");
                startActivity(mapIntent);
            }
        });

        Button Social = (Button)findViewById(R.id.Snetbtn);

        Social.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://vk.com/" + etLink.getText().toString()));
                startActivity(intent);
            }
        });
    }
}
