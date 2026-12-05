package com.flyjingfish.openimagelib;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import com.flyjingfish.openimagelib.enums.MoreViewShowType;
import com.flyjingfish.openimagelib.listener.OnLoadViewFinishListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class MoreViewOption {

    @LayoutRes
    public int a;
    public FrameLayout.LayoutParams b;
    public MoreViewShowType c;
    public OnLoadViewFinishListener d;
    public View e;
    public int f = 1;
    public boolean g;

    public MoreViewOption(int i, FrameLayout.LayoutParams layoutParams, MoreViewShowType moreViewShowType, boolean z2, OnLoadViewFinishListener onLoadViewFinishListener) {
        this.a = i;
        this.b = layoutParams;
        this.c = moreViewShowType;
        this.g = z2;
        this.d = onLoadViewFinishListener;
    }

    public FrameLayout.LayoutParams a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public MoreViewShowType c() {
        return this.c;
    }

    public OnLoadViewFinishListener d() {
        return this.d;
    }

    public View e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public boolean g() {
        return this.g;
    }

    public void h(View view) {
        this.e = view;
    }

    public MoreViewOption(View view, FrameLayout.LayoutParams layoutParams, MoreViewShowType moreViewShowType, boolean z2) {
        this.e = view;
        this.b = layoutParams;
        this.c = moreViewShowType;
        this.g = z2;
    }
}
