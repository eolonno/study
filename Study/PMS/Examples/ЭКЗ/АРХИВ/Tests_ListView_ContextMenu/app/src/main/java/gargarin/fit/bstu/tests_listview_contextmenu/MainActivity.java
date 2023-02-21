package gargarin.fit.bstu.tests_listview_contextmenu;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    final int MENU_DELETE = 1;
    final int MENU_EDIT = 2;

    String[] countries = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    // получаем элемент ListView
    ListView countriesList = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // получаем элемент ListView
        countriesList = (ListView) findViewById(R.id.countriesList);
        // создаем адаптер
        ArrayAdapter<String> adapter = new ArrayAdapter(this,
                android.R.layout.simple_list_item_1, countries);
        // устанавливаем для списка адаптер
        countriesList.setAdapter(adapter);


        registerForContextMenu(countriesList);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        menu.add(0, MENU_DELETE, 0, "Delete");
        menu.add(0, MENU_EDIT, 0, "Edit");
    }


    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Toast toast = null;
        switch (item.getItemId()){
            case MENU_DELETE:
                AdapterView.AdapterContextMenuInfo menuInfo = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
                String[] newCountries = new String[countries.length-1];
                int j = 0;
                 for(int i = 0; i < countries.length; i++)
                     if(i != menuInfo.position)
                     {
                         newCountries[j] = countries[i];
                         j++;
                     }
                 countries = newCountries;
                 ArrayAdapter<String> newCountriesAdapter = new ArrayAdapter(this,
                         android.R.layout.simple_list_item_1, newCountries);
                 countriesList.setAdapter(newCountriesAdapter);
                 toast = Toast.makeText(this, "Delete", Toast.LENGTH_LONG);
                 toast.show();
                break;
            case MENU_EDIT:
                EditText editText = (EditText) findViewById(R.id.editFieldId);
                AdapterView.AdapterContextMenuInfo menu = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
                countries[menu.position] = editText.getText().toString();
                ArrayAdapter<String> сountriesAdapter = new ArrayAdapter(this,
                        android.R.layout.simple_list_item_1, countries);
                countriesList.setAdapter(сountriesAdapter);
                toast = Toast.makeText(this, "Edit", Toast.LENGTH_LONG);
                toast.show();
                break;
        }
        return super.onContextItemSelected(item);
    }
}