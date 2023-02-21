package com.example.fragments;

import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;


public class fragment1 extends Fragment {

    private OnFragmentInteractionListener mListener;
    private EditText mWeight;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fragment2, container, false);
        Button button = (Button) view.findViewById(R.id.calculate_button);
        mWeight = view.findViewById(R.id.editText);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateDetail();
            }
        });
        return view;
    }

    interface OnFragmentInteractionListener {
        void onFragmentInteraction(String link);
    }
//Вызывается, когда фрагмент связывается с активностью
    //проверяем, что контекст является типа mListener
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mListener = (OnFragmentInteractionListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString());
        }
    }
    public void updateDetail() {
        String weight = mWeight.getText().toString();
        mListener.onFragmentInteraction(weight);
    }
}