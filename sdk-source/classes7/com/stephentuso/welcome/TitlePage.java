package com.stephentuso.welcome;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TitlePage extends WelcomePage<TitlePage> {
    public int d;
    public String e;
    public boolean f = true;
    public String g = null;
    public int h = -1;

    public TitlePage(@DrawableRes int i, String str) {
        this.d = i;
        this.e = str;
    }

    @Override // com.stephentuso.welcome.WelcomePage
    public Fragment fragment() {
        return WelcomeTitleFragment.newInstance(this.d, this.e, this.f, this.g, this.h);
    }

    public TitlePage parallax(boolean z) {
        this.f = z;
        return this;
    }

    @Override // com.stephentuso.welcome.WelcomePage, com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        super.setup(welcomeConfiguration);
        if (this.g == null) {
            titleTypeface(welcomeConfiguration.getDefaultTitleTypefacePath());
        }
    }

    public TitlePage titleColor(@ColorInt int i) {
        this.h = i;
        return this;
    }

    public TitlePage titleColorResource(Context context, @ColorRes int i) {
        this.h = ContextCompat.getColor(context, i);
        return this;
    }

    public TitlePage titleTypeface(String str) {
        this.g = str;
        return this;
    }
}
