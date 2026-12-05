package com.applovin.mediation.nativeAds;

import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MaxNativeAdViewBinder {

    @IdRes
    protected final int advertiserTextViewId;

    @IdRes
    protected final int bodyTextViewId;

    @IdRes
    protected final int callToActionButtonId;

    @IdRes
    protected final int iconContentViewId;

    @IdRes
    protected final int iconImageViewId;

    @LayoutRes
    protected final int layoutResourceId;
    protected final View mainView;

    @IdRes
    protected final int mediaContentFrameLayoutId;

    @IdRes
    protected final int mediaContentViewGroupId;

    @IdRes
    protected final int optionsContentFrameLayoutId;

    @IdRes
    protected final int optionsContentViewGroupId;

    @IdRes
    protected final int starRatingContentViewGroupId;
    protected final String templateType;

    @IdRes
    protected final int titleTextViewId;

    public static class Builder {
        private final View a;
        private final int b;
        private int c;
        private int d;
        private int e;
        private int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1168h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1169i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1170j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f1171k;
        private int l;
        private int m;
        private String n;

        public Builder(View view) {
            this(-1, view);
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.a, this.b, this.c, this.d, this.e, this.f, this.f1167g, this.f1170j, this.f1168h, this.f1169i, this.f1171k, this.l, this.m, this.n);
        }

        public Builder setAdvertiserTextViewId(@IdRes int i2) {
            this.d = i2;
            return this;
        }

        public Builder setBodyTextViewId(@IdRes int i2) {
            this.e = i2;
            return this;
        }

        public Builder setCallToActionButtonId(@IdRes int i2) {
            this.m = i2;
            return this;
        }

        @Deprecated
        public Builder setIconContentViewId(@IdRes int i2) {
            this.f1167g = i2;
            return this;
        }

        public Builder setIconImageViewId(@IdRes int i2) {
            this.f = i2;
            return this;
        }

        @Deprecated
        public Builder setMediaContentFrameLayoutId(@IdRes int i2) {
            this.l = i2;
            return this;
        }

        public Builder setMediaContentViewGroupId(@IdRes int i2) {
            this.f1171k = i2;
            return this;
        }

        @Deprecated
        public Builder setOptionsContentFrameLayoutId(@IdRes int i2) {
            this.f1169i = i2;
            return this;
        }

        public Builder setOptionsContentViewGroupId(@IdRes int i2) {
            this.f1168h = i2;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(@IdRes int i2) {
            this.f1170j = i2;
            return this;
        }

        public Builder setTemplateType(String str) {
            this.n = str;
            return this;
        }

        public Builder setTitleTextViewId(@IdRes int i2) {
            this.c = i2;
            return this;
        }

        public Builder(@LayoutRes int i2) {
            this(i2, null);
        }

        private Builder(int i2, View view) {
            this.c = -1;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.f1167g = -1;
            this.f1168h = -1;
            this.f1169i = -1;
            this.f1170j = -1;
            this.f1171k = -1;
            this.l = -1;
            this.m = -1;
            this.b = i2;
            this.a = view;
        }
    }

    private MaxNativeAdViewBinder(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, String str) {
        this.mainView = view;
        this.layoutResourceId = i2;
        this.titleTextViewId = i3;
        this.advertiserTextViewId = i4;
        this.bodyTextViewId = i5;
        this.iconImageViewId = i6;
        this.iconContentViewId = i7;
        this.starRatingContentViewGroupId = i8;
        this.optionsContentViewGroupId = i9;
        this.optionsContentFrameLayoutId = i10;
        this.mediaContentViewGroupId = i11;
        this.mediaContentFrameLayoutId = i12;
        this.callToActionButtonId = i13;
        this.templateType = str;
    }
}
