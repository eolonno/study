package com.example.fragments;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements fragment1.OnFragmentInteractionListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
//получаем ссылку на фрагмент по айди элемента,если этот фрагмент в лэйауте и не равен 0,то
    //устанавливаем текст фрагмента link
    @Override
    public void onFragmentInteraction(String link) {
        fragment2 fragment = (fragment2) getFragmentManager()
                .findFragmentById(R.id.detailFragment);
        if (fragment != null && fragment.isInLayout()) {
            fragment.setText(link);
        }
    }
}
