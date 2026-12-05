package com.google.android.ads.nativetemplates;

import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public class NativeTemplateStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Typeface f1219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Integer f1221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorDrawable f1222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Typeface f1223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1224f;

    @Nullable
    public Integer g;
    public ColorDrawable h;
    public Typeface i;
    public float j;

    @Nullable
    public Integer k;
    public ColorDrawable l;
    public Typeface m;
    public float n;

    @Nullable
    public Integer o;
    public ColorDrawable p;
    public ColorDrawable q;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public NativeTemplateStyle f1225a = new NativeTemplateStyle();

        public NativeTemplateStyle build() {
            return this.f1225a;
        }

        @CanIgnoreReturnValue
        public Builder withCallToActionBackgroundColor(ColorDrawable colorDrawable) {
            this.f1225a.f1222d = colorDrawable;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withCallToActionTextSize(float f2) {
            this.f1225a.f1220b = f2;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withCallToActionTextTypeface(Typeface typeface) {
            this.f1225a.f1219a = typeface;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withCallToActionTypefaceColor(int i) {
            this.f1225a.f1221c = Integer.valueOf(i);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withMainBackgroundColor(ColorDrawable colorDrawable) {
            this.f1225a.q = colorDrawable;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withPrimaryTextBackgroundColor(ColorDrawable colorDrawable) {
            this.f1225a.h = colorDrawable;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withPrimaryTextSize(float f2) {
            this.f1225a.f1224f = f2;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withPrimaryTextTypeface(Typeface typeface) {
            this.f1225a.f1223e = typeface;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withPrimaryTextTypefaceColor(int i) {
            this.f1225a.g = Integer.valueOf(i);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withSecondaryTextBackgroundColor(ColorDrawable colorDrawable) {
            this.f1225a.l = colorDrawable;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withSecondaryTextSize(float f2) {
            this.f1225a.j = f2;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withSecondaryTextTypeface(Typeface typeface) {
            this.f1225a.i = typeface;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withSecondaryTextTypefaceColor(int i) {
            this.f1225a.k = Integer.valueOf(i);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withTertiaryTextBackgroundColor(ColorDrawable colorDrawable) {
            this.f1225a.p = colorDrawable;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withTertiaryTextSize(float f2) {
            this.f1225a.n = f2;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withTertiaryTextTypeface(Typeface typeface) {
            this.f1225a.m = typeface;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder withTertiaryTextTypefaceColor(int i) {
            this.f1225a.o = Integer.valueOf(i);
            return this;
        }
    }

    public ColorDrawable getCallToActionBackgroundColor() {
        return this.f1222d;
    }

    public float getCallToActionTextSize() {
        return this.f1220b;
    }

    public Typeface getCallToActionTextTypeface() {
        return this.f1219a;
    }

    @Nullable
    public Integer getCallToActionTypefaceColor() {
        return this.f1221c;
    }

    public ColorDrawable getMainBackgroundColor() {
        return this.q;
    }

    public ColorDrawable getPrimaryTextBackgroundColor() {
        return this.h;
    }

    public float getPrimaryTextSize() {
        return this.f1224f;
    }

    public Typeface getPrimaryTextTypeface() {
        return this.f1223e;
    }

    @Nullable
    public Integer getPrimaryTextTypefaceColor() {
        return this.g;
    }

    public ColorDrawable getSecondaryTextBackgroundColor() {
        return this.l;
    }

    public float getSecondaryTextSize() {
        return this.j;
    }

    public Typeface getSecondaryTextTypeface() {
        return this.i;
    }

    @Nullable
    public Integer getSecondaryTextTypefaceColor() {
        return this.k;
    }

    public ColorDrawable getTertiaryTextBackgroundColor() {
        return this.p;
    }

    public float getTertiaryTextSize() {
        return this.n;
    }

    public Typeface getTertiaryTextTypeface() {
        return this.m;
    }

    @Nullable
    public Integer getTertiaryTextTypefaceColor() {
        return this.o;
    }
}
