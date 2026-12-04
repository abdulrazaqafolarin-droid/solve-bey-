package com.mathsolvenow.libbase.util;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ProxyDrawable extends StateListDrawable {
    private Drawable originDrawable;

    @Override // android.graphics.drawable.StateListDrawable
    public void addState(int[] iArr, Drawable drawable) {
        if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
            this.originDrawable = drawable;
        }
        super.addState(iArr, drawable);
    }

    public Drawable getOriginDrawable() {
        return this.originDrawable;
    }
}
