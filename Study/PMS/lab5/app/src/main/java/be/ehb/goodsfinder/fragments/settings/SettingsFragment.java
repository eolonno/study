package be.ehb.goodsfinder.fragments.settings;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.SwitchPreferenceCompat;

import be.ehb.goodsfinder.R;

public class SettingsFragment extends PreferenceFragmentCompat {



    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.settings, rootKey);
        enableDarkMode();
    }

    public void enableDarkMode(){
        SwitchPreferenceCompat switchPreferenceCompat = findPreference("CheckDark");
        assert switchPreferenceCompat != null;
        switchPreferenceCompat.setOnPreferenceChangeListener((preference, object) -> {
            boolean darkEnabled = (boolean) object;
            if(darkEnabled){
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
            else{
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
            return true;
        });
    }


    @Override
    public void onResume() {
        super.onResume();
    }
}