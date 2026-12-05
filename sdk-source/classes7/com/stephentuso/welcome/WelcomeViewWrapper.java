package com.stephentuso.welcome;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
abstract class WelcomeViewWrapper implements OnWelcomeScreenPageChangeListener {
    public View a;
    public int b = 0;
    public int c = 0;
    public boolean d = true;
    public boolean e = false;

    public WelcomeViewWrapper(View view) {
        this.a = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f) {
        this.a.setAlpha(f);
    }

    public View c() {
        return this.a;
    }

    public void d(boolean z) {
        if (z) {
            f();
        } else {
            e();
        }
    }

    public void e() {
        this.a.setVisibility(4);
    }

    public void f() {
        ViewCompat.animate(this.a).alpha(0.0f).setListener(new ViewPropertyAnimatorListener() { // from class: com.stephentuso.welcome.WelcomeViewWrapper.1
            public void onAnimationCancel(View view) {
                WelcomeViewWrapper.this.h(0.0f);
                WelcomeViewWrapper.this.a.setVisibility(4);
            }

            public void onAnimationEnd(View view) {
                WelcomeViewWrapper.this.h(0.0f);
                WelcomeViewWrapper.this.a.setVisibility(4);
            }

            public void onAnimationStart(View view) {
            }
        }).start();
    }

    public abstract void g(int i, int i2, int i3);

    public void i(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public void j(boolean z) {
        k(z, this.d);
    }

    public void k(boolean z, boolean z2) {
        this.a.setEnabled(z);
        if (z) {
            l(z2);
        } else {
            d(z2);
        }
    }

    public final void l(boolean z) {
        if (z) {
            n();
        } else {
            m();
        }
    }

    public void m() {
        h(1.0f);
        this.a.setVisibility(0);
    }

    public void n() {
        ViewCompat.animate(this.a).alpha(1.0f).setListener(new ViewPropertyAnimatorListener() { // from class: com.stephentuso.welcome.WelcomeViewWrapper.2
            public void onAnimationCancel(View view) {
                WelcomeViewWrapper.this.h(1.0f);
            }

            public void onAnimationEnd(View view) {
                WelcomeViewWrapper.this.h(1.0f);
            }

            public void onAnimationStart(View view) {
                WelcomeViewWrapper.this.a.setVisibility(0);
            }
        }).start();
    }

    public void onPageSelected(int i) {
        g(i, this.b, this.c);
    }

    @Override // com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        this.b = welcomeConfiguration.firstPageIndex();
        this.c = welcomeConfiguration.lastViewablePageIndex();
        this.d = welcomeConfiguration.getAnimateButtons();
        this.e = welcomeConfiguration.isRtl();
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }
}
