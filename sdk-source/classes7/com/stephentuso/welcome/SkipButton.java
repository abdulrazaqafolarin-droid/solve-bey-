package com.stephentuso.welcome;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class SkipButton extends WelcomeViewWrapper {
    public boolean f;
    public boolean g;

    public SkipButton(View view) {
        super(view);
        this.f = true;
        this.g = false;
    }

    @Override // com.stephentuso.welcome.WelcomeViewWrapper
    public void g(int i, int i2, int i3) {
        boolean z = false;
        if (this.g) {
            if (this.f && i == i2) {
                z = true;
            }
            j(z);
            return;
        }
        if (this.f && WelcomeUtils.g(i, i3, this.e)) {
            z = true;
        }
        j(z);
    }

    @Override // com.stephentuso.welcome.WelcomeViewWrapper, com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        super.setup(welcomeConfiguration);
        this.g = welcomeConfiguration.getShowPrevButton();
        boolean canSkip = welcomeConfiguration.getCanSkip();
        this.f = canSkip;
        k(canSkip, false);
        if (c() instanceof TextView) {
            WelcomeUtils.h((TextView) c(), welcomeConfiguration.getSkipButtonTypefacePath(), welcomeConfiguration.getContext());
        }
    }
}
