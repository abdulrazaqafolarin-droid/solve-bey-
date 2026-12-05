package com.stephentuso.welcome;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.LayoutRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class ParallaxPage extends WelcomePage<ParallaxPage> {
    public int d;
    public String e;
    public String f;
    public float g = 0.2f;
    public float h = 1.0f;
    public boolean i = false;
    public String j = null;
    public String k = null;
    public int l = -1;
    public int m = -1;

    public ParallaxPage(@LayoutRes int i, String str, String str2) {
        this.d = i;
        this.e = str;
        this.f = str2;
    }

    public ParallaxPage descriptionColor(@ColorInt int i) {
        this.m = i;
        return this;
    }

    public ParallaxPage descriptionColorResource(Context context, @ColorRes int i) {
        this.m = ContextCompat.getColor(context, i);
        return this;
    }

    public ParallaxPage descriptionTypefacePath(String str) {
        this.k = str;
        return this;
    }

    public ParallaxPage firstParallaxFactor(float f) {
        this.g = f;
        return this;
    }

    @Override // com.stephentuso.welcome.WelcomePage
    public Fragment fragment() {
        return WelcomeParallaxFragment.newInstance(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public ParallaxPage headerColor(@ColorInt int i) {
        this.l = i;
        return this;
    }

    public ParallaxPage headerColorResource(Context context, @ColorRes int i) {
        this.l = ContextCompat.getColor(context, i);
        return this;
    }

    public ParallaxPage headerTypeface(String str) {
        this.j = str;
        return this;
    }

    public ParallaxPage lastParallaxFactor(float f) {
        this.h = f;
        return this;
    }

    public ParallaxPage recursive(boolean z) {
        this.i = z;
        return this;
    }

    @Override // com.stephentuso.welcome.WelcomePage, com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        super.setup(welcomeConfiguration);
        if (this.j == null) {
            headerTypeface(welcomeConfiguration.getDefaultHeaderTypefacePath());
        }
        if (this.k == null) {
            descriptionTypefacePath(welcomeConfiguration.getDefaultDescriptionTypefacePath());
        }
    }
}
