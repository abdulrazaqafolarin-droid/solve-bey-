package com.bytedance.sdk.component.adexpress.fou;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    public static Drawable kq(Context context, com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar) {
        if (context == null || rjoVar == null) {
            return null;
        }
        return kq(context, (int) rjo.kq(context, rjoVar.sns()), rjoVar.mxq(), rjoVar.rs());
    }

    public static Drawable kq(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i, i2);
        }
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }
}
