package com.airbnb.lottie.model;

import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Font {
    public final String a;
    public final String b;
    public final String c;
    public final float d;

    @Nullable
    public Typeface e;

    public Font(String str, String str2, String str3, float f) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = f;
    }

    public String getFamily() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public String getStyle() {
        return this.c;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.e;
    }

    public void setTypeface(@Nullable Typeface typeface) {
        this.e = typeface;
    }
}
