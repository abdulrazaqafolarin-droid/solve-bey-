package com.stephentuso.welcome;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class BasicPage extends WelcomePage<BasicPage> {
    public int d;
    public String e;
    public String f;
    public boolean g = true;
    public String h = null;
    public String i = null;
    public int j = -1;
    public int k = -1;

    public BasicPage(@DrawableRes int i, String str, String str2) {
        this.d = i;
        this.e = str;
        this.f = str2;
    }

    public BasicPage descriptionColor(@ColorInt int i) {
        this.k = i;
        return this;
    }

    public BasicPage descriptionColorResource(Context context, @ColorRes int i) {
        this.k = ContextCompat.getColor(context, i);
        return this;
    }

    public BasicPage descriptionTypeface(String str) {
        this.i = str;
        return this;
    }

    @Override // com.stephentuso.welcome.WelcomePage
    public Fragment fragment() {
        return WelcomeBasicFragment.newInstance(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    public BasicPage headerColor(@ColorInt int i) {
        this.j = i;
        return this;
    }

    public BasicPage headerColorResource(Context context, @ColorRes int i) {
        this.j = ContextCompat.getColor(context, i);
        return this;
    }

    public BasicPage headerTypeface(String str) {
        this.h = str;
        return this;
    }

    public BasicPage parallax(boolean z) {
        this.g = z;
        return this;
    }

    @Override // com.stephentuso.welcome.WelcomePage, com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        super.setup(welcomeConfiguration);
        if (this.h == null) {
            headerTypeface(welcomeConfiguration.getDefaultHeaderTypefacePath());
        }
        if (this.i == null) {
            descriptionTypeface(welcomeConfiguration.getDefaultDescriptionTypefacePath());
        }
    }
}
