package com.stephentuso.welcome;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class WelcomeViewHider implements OnWelcomeScreenPageChangeListener {
    public View a;
    public Integer b = null;
    public boolean c = false;
    public OnViewHiddenListener d = null;
    public boolean e = false;

    public interface OnViewHiddenListener {
        void onViewHidden();
    }

    public WelcomeViewHider(View view) {
        this.a = view;
    }

    public void a(OnViewHiddenListener onViewHiddenListener) {
        this.d = onViewHiddenListener;
    }

    public void onPageScrolled(int i, float f, int i2) {
        OnViewHiddenListener onViewHiddenListener;
        if (this.e) {
            if (i == this.b.intValue() && f == 0.0f && (onViewHiddenListener = this.d) != null) {
                onViewHiddenListener.onViewHidden();
            }
            boolean z = true;
            boolean z2 = i == (this.c ? this.b.intValue() : this.b.intValue() - 1);
            boolean z3 = this.c;
            if (!z3) {
                f = 1.0f - f;
            }
            if (!z3 ? i >= this.b.intValue() - 1 : i <= this.b.intValue()) {
                z = false;
            }
            if (z2) {
                this.a.setAlpha(f);
            } else {
                if (!z || this.a.getAlpha() == 1.0f) {
                    return;
                }
                this.a.setAlpha(1.0f);
            }
        }
    }

    @Override // com.stephentuso.welcome.OnWelcomeScreenPageChangeListener
    public void setup(WelcomeConfiguration welcomeConfiguration) {
        this.e = welcomeConfiguration.getSwipeToDismiss();
        this.b = Integer.valueOf(welcomeConfiguration.lastPageIndex());
        this.c = welcomeConfiguration.isRtl();
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }
}
