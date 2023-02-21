package com.anikeyenka.minskfinder.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.FrameLayout;

import com.google.android.material.navigation.NavigationView;
import com.anikeyenka.minskfinder.R;
import com.anikeyenka.minskfinder.fragments.DetailsFragment;
import com.anikeyenka.minskfinder.fragments.ThingsListFragment;
import com.anikeyenka.minskfinder.interfaces.Postman;

public class MainActivity extends AppCompatActivity implements Postman {

    GridLayoutManager gridLayoutManager;
    ThingsListFragment thingsListFragment;
    RecyclerView mRecyclerView;
    Context context = this;
    private FrameLayout listContainer;
    private FrameLayout detailsContainer;

    Toolbar toolbar;
    NavigationView navigationView;
    DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.i("testLog", "Testing onCreate");

        thingsListFragment = new ThingsListFragment();
        DetailsFragment detailsFragment = new DetailsFragment();

        if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_PORTRAIT) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.flFragment, thingsListFragment)
                    .commit();
        }

        if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.things_container, thingsListFragment)
                    .commit();
        }


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_PORTRAIT) {
            Intent mIntent = new Intent(getApplicationContext(), MainActivity.class);
            finishAffinity();
            startActivity(mIntent);
        }

    }

    @Override
    protected void onStart() {
        super.onStart();
        mRecyclerView = findViewById(R.id.recyclerView);
        mRecyclerView.setLayoutManager(gridLayoutManager);

        //Drawer
        // <---- ----->
        toolbar = findViewById(R.id.main_toolbar);
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);

        setSupportActionBar(toolbar);

        ActionBarDrawerToggle actionBarDrawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.app_name,
                R.string.app_name
        );

        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.show_list_view:
                        mRecyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
                        break;
                    case R.id.show_table_view:
                        gridLayoutManager = new GridLayoutManager(getApplicationContext(), 2);
                        mRecyclerView.setLayoutManager(gridLayoutManager);
                        break;
                    case R.id.upload_thing:
                        startActivity(new Intent(getApplicationContext(), UploadActivity.class));
                        break;
                }
                return true;
            }
        });
        // <---- ----->
    }

    @Override
    public void fragmentMail(GridLayoutManager fragmentGridLayoutManager) {
        gridLayoutManager = fragmentGridLayoutManager;
    }


}
