package com.flyjingfish.openimagelib;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class AttrsUtils {
    public static boolean a(Context context, int i, int i2, boolean z2) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, z2);
            typedArrayObtainStyledAttributes.recycle();
            return z3;
        } catch (Exception unused) {
            return z2;
        }
    }

    public static int b(Context context, int i, int i2, int i3) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            int color = typedArrayObtainStyledAttributes.getColor(0, i3);
            typedArrayObtainStyledAttributes.recycle();
            return color;
        } catch (Exception unused) {
            return i3;
        }
    }

    public static float c(Context context, int i, int i2) {
        return d(context, i, i2, 0.0f);
    }

    public static float d(Context context, int i, int i2, float f) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            float dimension = typedArrayObtainStyledAttributes.getDimension(0, f);
            typedArrayObtainStyledAttributes.recycle();
            return dimension;
        } catch (Exception unused) {
            return f;
        }
    }

    public static Drawable e(Context context, int i, int i2) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            return drawable;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int f(Context context, int i, int i2) {
        return g(context, i, i2, 0);
    }

    public static int g(Context context, int i, int i2, int i3) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            int i4 = typedArrayObtainStyledAttributes.getInt(0, i3);
            typedArrayObtainStyledAttributes.recycle();
            return i4;
        } catch (Exception unused) {
            return i3;
        }
    }

    public static int h(Context context, int i, int i2) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            return resourceId;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static CharSequence i(Context context, int i, int i2) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            CharSequence text = typedArrayObtainStyledAttributes.getText(0);
            typedArrayObtainStyledAttributes.recycle();
            return text;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void j(Context context, int i, int i2, View view) {
        Drawable drawableE = e(context, i, i2);
        if (drawableE != null) {
            view.setBackground(drawableE);
        }
    }
}
