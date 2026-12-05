package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class RightHorizontal extends Horizontal {
    public RightHorizontal(View view) {
        super(-1, view);
    }

    @Override // com.yanzhenjie.recyclerview.Horizontal
    public void a(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(-Math.abs(i), 0, Math.abs(i), 0, i2);
    }

    @Override // com.yanzhenjie.recyclerview.Horizontal
    public void b(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(Math.abs(i), 0, f().getWidth() - Math.abs(i), 0, i2);
    }

    @Override // com.yanzhenjie.recyclerview.Horizontal
    public Horizontal.Checker d(int i, int i2) {
        Horizontal.Checker checker = this.c;
        checker.x = i;
        checker.y = i2;
        checker.shouldResetSwipe = false;
        if (i == 0) {
            checker.shouldResetSwipe = true;
        }
        if (i < 0) {
            checker.x = 0;
        }
        if (checker.x > f().getWidth()) {
            this.c.x = f().getWidth();
        }
        return this.c;
    }

    @Override // com.yanzhenjie.recyclerview.Horizontal
    public boolean h(int i, float f) {
        return f < ((float) (i - f().getWidth()));
    }

    public boolean j(int i) {
        int iE = (-f().getWidth()) * e();
        return i >= iE && iE != 0;
    }

    public boolean k(int i) {
        return i > (-f().getWidth()) * e();
    }
}
