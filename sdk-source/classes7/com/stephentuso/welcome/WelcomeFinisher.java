package com.stephentuso.welcome;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeFinisher {
    public Fragment a;

    public WelcomeFinisher(Fragment fragment) {
        this.a = fragment;
    }

    public void finish() {
        if (this.a.getActivity() instanceof WelcomeActivity) {
            this.a.getActivity().completeWelcomeScreen();
        }
    }
}
