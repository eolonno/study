package nrv.bstu.lab43;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashSet;

import static nrv.bstu.lab43.MainActivity.cursor;



public class FirstActivity extends AppCompatActivity  {

    DBHelper dbHelper;


    static ArrayAdapter arrayAdapter;

    //SQLiteDatabase database1 = dbHelper.getReadableDatabase();

    //  static ArrayAdapter arrayAdapter;
    static ArrayList<String> phone = new ArrayList<>();
    private View v;


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.add_note_menu, menu);

        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.add_phone){

            Intent intent = new Intent(getApplicationContext(), MainActivity.class);

            startActivity(intent);

        }


        return super.onOptionsItemSelected(item);
    }

    public int ForIntent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);


        // final SQLiteDatabase database = dbHelper.getWritableDatabase();


        ListView listView = (ListView) findViewById(R.id.listView);


        final ArrayAdapter<String> adapter;
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, phone);

        listView.setAdapter(adapter);
        registerForContextMenu(listView);

        //Button Add = (Button)findViewById(R.id.Hui);

        Button FirstAdd = (Button) findViewById(R.id.FirstAdd);

        //Button Update = (Button) findViewById(R.id.UpdateLV);

        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("nrv.bstu.lab43", Context.MODE_PRIVATE);


        HashSet<String> set = (HashSet<String>) sharedPreferences.getStringSet(DBHelper.KEY_NAME, null);

        if (set == null) {

            if (phone != null) {
                phone.clear();
                phone.add("id= " + DBHelper.KEY_NAME);

            }
        } else {
            phone = new ArrayList(set);

        }

        arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, phone);

        listView.setAdapter(arrayAdapter);

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {

                ForIntent = i;
                return false;
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                intent.putExtra("ID", i);
                startActivity(intent);
                //ForIntent = i;

                //Intent intent = new Intent();
            }
        });






        FirstAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);

                startActivity(intent);
            }
        });


    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.popup, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        switch (item.getItemId()) {
            case R.id.DeleteMenu:
                ListView listView = (ListView) findViewById(R.id.listView);
                final ArrayAdapter<String> adapter;
                adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, phone);

                listView.setAdapter(adapter);
                arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, phone);


                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
               // intent1.putExtra("ID", ForIntent );
                startActivity(intent);


                return true;
            case R.id.EditMenu:
                new AlertDialog.Builder(FirstActivity.this)
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setTitle("Are you sure?")
                        .setMessage("Do you want to edit this note")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Intent intent1 = new Intent(getApplicationContext(), MainActivity.class);
                                intent1.putExtra("ID", ForIntent );
                                startActivity(intent1);
                            }
                        }
                        )
                        .setNegativeButton("No", null)
                        .show();
                return true;

                //Intent intent1 = new Intent(getApplicationContext(), MainActivity.class);
                //intent1.putExtra("ID", ForIntent );
                //startActivity(intent1);

               // return true;

            default: return super.onContextItemSelected(item);
        }

        //return super.onContextItemSelected(item);
    }
}


