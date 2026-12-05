package com.stephentuso.welcome;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.fragment.app.Fragment;
import com.stephentuso.welcome.WelcomePage;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public abstract class WelcomePage<T extends WelcomePage> implements OnWelcomeScreenPageChangeListener {
    public Fragment c;
    public Integer a = null;
    public BackgroundColor b = null;
    protected int index = -2;
    protected boolean isRtl = false;
    protected int totalPages = 0;

    public interface OnChangeListener {
        void onWelcomeScreenPageScrollStateChanged(int i, int i2);

        void onWelcomeScreenPageScrolled(int i, float f, int i2);

        void onWelcomeScreenPageSelected(int i, int i2);
    }

    public boolean a() {
        return (this.a == null && this.b == null) ? false : true;
    }

    public BackgroundColor b(Context context) {
        if (this.b == null) {
            this.b = new BackgroundColor(ColorHelper.a(context, this.a.intValue()));
        }
        return this.b;
    }

    public T background(@ColorRes int i) {
        this.a = Integer.valueOf(i);
        this.b = null;
        return this;
    }

    public void c(int i) {
        this.index = i;
    }

    public Fragment createFragment() {
        Fragment fragment = fragment();
        this.c = fragment;
        return fragment;
    }

    public abstract Fragment fragment();

    public Fragment getFragment() {
        return this.c;
    }

    public void onPageScrollStateChanged(int i) {
        if (getFragment() == null || !(getFragment() instanceof OnChangeListener)) {
            return;
        }
        getFragment().onWelcomeScreenPageScrollStateChanged(this.index, i);
    }

    public void onPageScrolled(int i, float f, int i2) {
        boolean z = true;
        if (this.isRtl) {
            i = (this.totalPages - 1) - i;
        }
        if (getFragment() == null || !(getFragment() instanceof OnChangeListener) || i - this.index > 1) {
            return;
        }
        OnChangeListener fragment = getFragment();
        int width = fragment.getView() != null ? fragment.getView().getWidth() : 0;
        if (!this.isRtl ? i >= this.index : i <= this.index) {
            z = false;
        }
        if (z) {
            f = -(1.0f - f);
        }
        if (z) {
            i2 = -(width - i2);
        }
        fragment.onWelcomeScreenPageScrolled(this.index, f, i2);
    }

    public void onPageSelected(int i) {
        if (getFragment() == null || !(getFragment() instanceof OnChangeListener)) {
            return;
        }
        getFragment().onWelcomeScreenPageSelected(this.index, i);
    }

    @Override // com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        this.isRtl = welcomeConfiguration.isRtl();
        this.totalPages = welcomeConfiguration.pageCount();
    }

    public T background(BackgroundColor backgroundColor) {
        this.b = backgroundColor;
        this.a = null;
        return this;
    }
}
