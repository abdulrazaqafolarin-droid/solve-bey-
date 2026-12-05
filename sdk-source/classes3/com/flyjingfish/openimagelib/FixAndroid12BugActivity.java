package com.flyjingfish.openimagelib;

import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class FixAndroid12BugActivity extends AppCompatActivity {
    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        finishAfterTransition();
    }
}
