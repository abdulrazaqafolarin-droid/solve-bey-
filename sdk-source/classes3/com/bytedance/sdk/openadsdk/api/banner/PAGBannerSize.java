package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.bob;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class PAGBannerSize {
    private int bob = 1;
    private int fou;
    private int kq;
    private int oq;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(300, 250);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);

    public PAGBannerSize(int i, int i2) {
        this.kq = i;
        this.oq = i2;
    }

    public static PAGBannerSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context context, int i) {
        int iKq = bob.kq(context, i, 0);
        if (iKq == bob.kq) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, iKq);
        pAGBannerSize.bob = 2;
        return pAGBannerSize;
    }

    public static PAGBannerSize getCurrentOrientationInlineAdaptiveBannerAdSize(Context context, int i) {
        int iKq = bob.kq(context, 0);
        if (iKq == bob.kq) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, 0);
        pAGBannerSize.fou = iKq;
        pAGBannerSize.bob = 3;
        return pAGBannerSize;
    }

    public static PAGBannerSize getInlineAdaptiveBannerAdSize(int i, int i2) {
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, 0);
        pAGBannerSize.fou = i2;
        pAGBannerSize.bob = 3;
        return pAGBannerSize;
    }

    public int getHeight() {
        return this.oq;
    }

    public int getMaxHeight() {
        return this.fou;
    }

    public int getType() {
        return this.bob;
    }

    public int getWidth() {
        return this.kq;
    }
}
