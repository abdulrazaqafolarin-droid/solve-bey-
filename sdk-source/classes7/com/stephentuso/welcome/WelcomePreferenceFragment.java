package com.stephentuso.welcome;

import android.os.Bundle;
import androidx.preference.PreferenceFragmentCompat;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomePreferenceFragment extends PreferenceFragmentCompat {
    public static final String KEY_XML_ID = "preference_xml_id";

    public static WelcomePreferenceFragment newInstance(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(KEY_XML_ID, i);
        WelcomePreferenceFragment welcomePreferenceFragment = new WelcomePreferenceFragment();
        welcomePreferenceFragment.setArguments(bundle);
        return welcomePreferenceFragment;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() == null) {
            return;
        }
        addPreferencesFromResource(getArguments().getInt(KEY_XML_ID));
    }

    public void onCreatePreferences(Bundle bundle, String str) {
    }
}
