package be.ehb.goodsfinder;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import be.ehb.goodsfinder.fragments.goods.AddGoodsFragment;
import be.ehb.goodsfinder.fragments.goods.GoodsFragment;
import be.ehb.goodsfinder.fragments.settings.SettingsFragment;

public class MainActivity extends AppCompatActivity {

    AppBarConfiguration appBarConfiguration;
    NavController navController;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.nav_bottom);
        bottomNavigationView.setOnNavigationItemSelectedListener(navigationItemSelectedListener);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        appBarConfiguration = new AppBarConfiguration.Builder(R.id.recipesFragment, R.id.addRecipeFragment, R.id.settingsFragment).build();
        navController = Navigation.findNavController(this, R.id.nav_host);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(bottomNavigationView, navController);
    }

    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }

    private final BottomNavigationView.OnNavigationItemSelectedListener navigationItemSelectedListener = item -> {
        Fragment clickedFragment = null;
        switch (item.getItemId()) {
            case R.id.recipesFragment:
                clickedFragment = new GoodsFragment();
                break;
            case R.id.mapFragment:
                clickedFragment = new AddGoodsFragment();
                break;
            case R.id.settingsFragment:
                clickedFragment = new SettingsFragment();
                break;
        }

        assert clickedFragment != null;
        getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment_container, clickedFragment).commit();
        return true;
    };

}




