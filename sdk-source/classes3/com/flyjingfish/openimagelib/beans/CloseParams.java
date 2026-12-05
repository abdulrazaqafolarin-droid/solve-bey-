package com.flyjingfish.openimagelib.beans;

import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import com.flyjingfish.openimagelib.R;
import com.flyjingfish.openimagelib.enums.MoreViewShowType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class CloseParams {
    public FrameLayout.LayoutParams c;

    @DrawableRes
    public int a = R.drawable.ic_open_image_close;
    public boolean b = true;
    public MoreViewShowType d = MoreViewShowType.IMAGE;

    public FrameLayout.LayoutParams getCloseLayoutParams() {
        return this.c;
    }

    public int getCloseSrc() {
        return this.a;
    }

    public MoreViewShowType getMoreViewShowType() {
        return this.d;
    }

    public boolean isTouchingHide() {
        return this.b;
    }

    public CloseParams setCloseLayoutParams(FrameLayout.LayoutParams layoutParams) {
        this.c = layoutParams;
        return this;
    }

    public CloseParams setCloseSrc(@DrawableRes int i) {
        this.a = i;
        return this;
    }

    public CloseParams setMoreViewShowType(MoreViewShowType moreViewShowType) {
        this.d = moreViewShowType;
        return this;
    }

    public CloseParams setTouchingHide(boolean z2) {
        this.b = z2;
        return this;
    }
}
