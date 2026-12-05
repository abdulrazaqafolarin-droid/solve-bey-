package com.flyjingfish.openimagelib.beans;

import android.content.res.ColorStateList;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import com.flyjingfish.openimagelib.R;
import com.flyjingfish.openimagelib.enums.MoreViewShowType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DownloadParams {
    public ColorStateList b;
    public FrameLayout.LayoutParams d;

    @DrawableRes
    public int a = R.drawable.ic_open_image_download;
    public boolean c = true;
    public MoreViewShowType e = MoreViewShowType.BOTH;

    public FrameLayout.LayoutParams getDownloadLayoutParams() {
        return this.d;
    }

    public int getDownloadSrc() {
        return this.a;
    }

    public MoreViewShowType getMoreViewShowType() {
        return this.e;
    }

    public ColorStateList getPercentColors() {
        return this.b;
    }

    public boolean isTouchingHide() {
        return this.c;
    }

    public DownloadParams setDownloadLayoutParams(FrameLayout.LayoutParams layoutParams) {
        this.d = layoutParams;
        return this;
    }

    public DownloadParams setDownloadSrc(@DrawableRes int i) {
        this.a = i;
        return this;
    }

    public DownloadParams setMoreViewShowType(MoreViewShowType moreViewShowType) {
        this.e = moreViewShowType;
        return this;
    }

    public DownloadParams setPercentColor(@ColorInt int i) {
        this.b = ColorStateList.valueOf(i);
        return this;
    }

    public DownloadParams setPercentColors(ColorStateList colorStateList) {
        this.b = colorStateList;
        return this;
    }

    public DownloadParams setTouchingHide(boolean z2) {
        this.c = z2;
        return this;
    }
}
