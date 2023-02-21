package gargarin.fit.bstu.exam;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CalculatorFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CalculatorFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public CalculatorFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CalculatorFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CalculatorFragment newInstance(String param1, String param2) {
        CalculatorFragment fragment = new CalculatorFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_blank, container, false);
        final EditText days = (EditText) view.findViewById(R.id.daysField);
        final EditText hours = (EditText) view.findViewById(R.id.hoursField);
        final EditText minutes = (EditText) view.findViewById(R.id.minutesField);

        days.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                if(days.isFocused()) {
                    String dayS = days.getText().toString();
                    if(dayS.length() == 0){
                        days.setText("0");
                        hours.setText("0");
                        minutes.setText("0");
                    }
                    else{
                    Double day = Double.parseDouble(dayS),
                            hour = day*24d,
                            minute = day*24d*60d;
                    hours.setText(hour.toString());
                    minutes.setText(minute.toString());
                    }
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {

            }
            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });

        hours.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if(hours.isFocused()) {
                    String hourS = hours.getText().toString();
                    if(hourS.length() == 0){
                        days.setText("0");
                        hours.setText("0");
                        minutes.setText("0");
                    }
                    else {
                        Double hour = Double.parseDouble(hourS),
                                day = hour / 24d,
                                minute = hour * 60d;
                        days.setText(day.toString());
                        minutes.setText(minute.toString());
                    }
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });

        minutes.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if(minutes.isFocused()) {
                    String minuteS = minutes.getText().toString();
                    if(minuteS.length() == 0){
                        days.setText("0");
                        hours.setText("0");
                        minutes.setText("0");
                    }
                    else {
                        Double minute = Double.parseDouble(minuteS),
                                day = minute / (60d * 24d),
                                hour = minute / 60d;
                        days.setText(day.toString());
                        hours.setText(hour.toString());
                    }
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });
        return view;
    }
}