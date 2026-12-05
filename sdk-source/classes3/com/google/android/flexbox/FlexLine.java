package com.google.android.flexbox;

import android.view.View;
import com.bumptech.glide.request.target.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class FlexLine {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f522m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f524o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f525p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f526q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f527r;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Target.SIZE_ORIGINAL;
    public int d = Target.SIZE_ORIGINAL;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<Integer> f523n = new ArrayList();

    public void a(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.a = Math.min(this.a, (view.getLeft() - flexItem.getMarginLeft()) - i);
        this.b = Math.min(this.b, (view.getTop() - flexItem.getMarginTop()) - i2);
        this.c = Math.max(this.c, view.getRight() + flexItem.getMarginRight() + i3);
        this.d = Math.max(this.d, view.getBottom() + flexItem.getMarginBottom() + i4);
    }

    public int getCrossSize() {
        return this.g;
    }

    public int getFirstIndex() {
        return this.f524o;
    }

    public int getItemCount() {
        return this.h;
    }

    public int getItemCountNotGone() {
        return this.h - this.i;
    }

    public int getMainSize() {
        return this.e;
    }

    public float getTotalFlexGrow() {
        return this.j;
    }

    public float getTotalFlexShrink() {
        return this.k;
    }
}
