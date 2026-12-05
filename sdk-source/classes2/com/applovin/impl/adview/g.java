package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g extends FrameLayout {
    private e a;
    private int b;

    public g(e.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        e eVarA = e.a(aVar, activity);
        this.a = eVarA;
        addView(eVarA);
    }

    public void a(e.a aVar) {
        if (aVar == null || aVar == this.a.getStyle()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        removeView(this.a);
        e eVarA = e.a(aVar, getContext());
        this.a = eVarA;
        addView(eVarA);
        this.a.setLayoutParams(layoutParams);
        this.a.a(this.b);
    }

    public void a(int i2, int i3, int i4, int i5) {
        this.b = i2;
        int i6 = i3 + i2 + i4;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i6;
            layoutParams.width = i6;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(i6, i6));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2, i5);
        layoutParams2.setMargins(i4, i4, i4, 0);
        this.a.setLayoutParams(layoutParams2);
        this.a.a(i2);
    }
}
