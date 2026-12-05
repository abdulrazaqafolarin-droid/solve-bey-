package com.stephentuso.welcome;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class NextButton extends WelcomeViewWrapper {
    public boolean f;

    public NextButton(View view) {
        super(view);
        this.f = true;
    }

    @Override // com.stephentuso.welcome.WelcomeViewWrapper
    public void g(int i, int i2, int i3) {
        j(this.f && WelcomeUtils.g(i, i3, this.e));
    }

    @Override // com.stephentuso.welcome.WelcomeViewWrapper, com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        super.setup(welcomeConfiguration);
        this.f = welcomeConfiguration.getShowNextButton();
    }
}
