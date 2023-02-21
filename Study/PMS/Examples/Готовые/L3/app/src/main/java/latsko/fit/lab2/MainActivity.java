package latsko.fit.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    public Map<String, String> data = new HashMap<>();
    CalendarView calendar;
    EditText noteField;
    String selectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        calendar = findViewById(R.id.calendarView);
        noteField = findViewById(R.id.EditText1);
        calendar.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                month++;
                selectedDate = year + "." + month + "." + dayOfMonth;
                noteField.setText(data.get(selectedDate));
                Toast.makeText(getApplicationContext(), "Selected date is " + selectedDate, Toast.LENGTH_SHORT).show();
            }
        });
        readFromJson();
    }

    public void onClickAdd(View view) throws IOException {
        String note = noteField.getText().toString();

        if (!note.isEmpty()) {
            data.put(selectedDate, note);
            writeToJson();
            Toast.makeText(getApplicationContext(), "Success add", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getApplicationContext(), "Field is empty", Toast.LENGTH_SHORT).show();
        }
    }

    public void onClickDelete(View view) throws IOException {
        String note = noteField.getText().toString();
        if (!note.isEmpty()) {
            data.remove(selectedDate);
            noteField.setText("");
            writeToJson();
            Toast.makeText(getApplicationContext(), "Success delete", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getApplicationContext(), "Data is empty", Toast.LENGTH_SHORT).show();
        }
    }


    public void writeToJson() throws IOException {
        File file = getBaseContext().getFileStreamPath("notesData.txt");
        if (file.exists()) {
            file.delete();
        }

        FileOutputStream outputStream;
        outputStream = openFileOutput("notesData.txt", MODE_PRIVATE);
        outputStream.write(new Gson().toJson(data).getBytes());
        outputStream.close();
    }

    public void readFromJson() {
        try {
            FileInputStream inputStream = openFileInput("notesData.txt");
            InputStreamReader inputReader = new InputStreamReader(inputStream);
            BufferedReader buffReader = new BufferedReader(inputReader);
            StringBuffer strBuffer = new StringBuffer();
            String lines;
            while ((lines = buffReader.readLine()) != null) {
                strBuffer.append(lines + "\n");
            }

            Type dataType = new TypeToken<Map<String, String>>() {
            }.getType();
            data = new Gson().fromJson(strBuffer.toString(), dataType);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
