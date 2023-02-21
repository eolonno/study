package student.fit.bstu.app;

import android.animation.ObjectAnimator;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;

import student.fit.bstu.app.model.CardCollection;
import student.fit.bstu.app.model.CardDao;
import student.fit.bstu.app.model.CardViewModel;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    RecyclerView recyclerView;
    static CardViewModel model;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setTheme(R.style.AppTheme);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppDatabase db = App.getInstance().getDatabase();
        CardDao cardDao = db.cardDao();

        if(model == null) {
            model = ViewModelProviders.of(this).get(CardViewModel.class);
        }
        RecyclerView recyclerView = findViewById(R.id.list);

        LiveData<CardCollection> data = model.getData();

        Context context = this;

        data.observe(this, cardCollection -> {
            CardAdapter adapter = new CardAdapter(context, cardCollection.cards, this);
            recyclerView.setAdapter(adapter);
        });

        findViewById(R.id.addNewButton).setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.addNewButton) {
            Intent intent = new Intent(this, CameraActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }
}