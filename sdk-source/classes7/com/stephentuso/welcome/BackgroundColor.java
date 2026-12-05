package com.stephentuso.welcome;

import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class BackgroundColor {
    public int a;

    public BackgroundColor(@ColorInt int i) {
        this.a = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof BackgroundColor) && ((BackgroundColor) obj).value() == value();
    }

    public int value() {
        return this.a;
    }

    public BackgroundColor(@Nullable @ColorInt Integer num, @ColorInt int i) {
        this.a = 0;
        this.a = num != null ? num.intValue() : i;
    }
}
