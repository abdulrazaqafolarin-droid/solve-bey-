package com.stephentuso.welcome;

import androidx.annotation.LayoutRes;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class FullscreenParallaxPage extends WelcomePage<FullscreenParallaxPage> {
    public int d;
    public float e = 0.2f;
    public float f = 1.0f;
    public boolean g = false;

    public FullscreenParallaxPage(@LayoutRes int i) {
        this.d = i;
    }

    public FullscreenParallaxPage firstParallaxFactor(float f) {
        this.e = f;
        return this;
    }

    @Override // com.stephentuso.welcome.WelcomePage
    public Fragment fragment() {
        return WelcomeFullScreenParallaxFragment.newInstance(this.d, this.e, this.f, this.g);
    }

    public FullscreenParallaxPage lastParallaxFactor(float f) {
        this.f = f;
        return this;
    }

    public FullscreenParallaxPage recursive(boolean z) {
        this.g = z;
        return this;
    }
}
