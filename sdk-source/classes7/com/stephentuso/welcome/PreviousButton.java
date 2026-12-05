package com.stephentuso.welcome;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class PreviousButton extends WelcomeViewWrapper {
    public boolean f;

    public PreviousButton(View view) {
        super(view);
        this.f = false;
    }

    @Override // com.stephentuso.welcome.WelcomeViewWrapper
    public void g(int i, int i2, int i3) {
        j(this.f && i != i2);
    }

    @Override // com.stephentuso.welcome.WelcomeViewWrapper, com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        super.setup(welcomeConfiguration);
        this.f = welcomeConfiguration.getShowPrevButton();
    }
}
