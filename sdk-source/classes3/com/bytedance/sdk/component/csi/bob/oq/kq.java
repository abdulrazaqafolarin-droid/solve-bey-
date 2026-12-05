package com.bytedance.sdk.component.csi.bob.oq;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static final ImageView.ScaleType kq = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config oq = Bitmap.Config.ARGB_4444;
    private final Bitmap.Config bob;
    private int csi;
    private int fou;
    private final int rhi;
    private final int rjo;
    private final ImageView.ScaleType syt;
    private final int dgq = 3840;
    private final int nn = 104857600;

    public kq(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.bob = config;
        this.fou = i;
        this.csi = i2;
        this.syt = scaleType;
        this.rhi = i3;
        this.rjo = i4;
        kq(i, i2);
    }

    public static int kq(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    private static int kq(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d2 = i2;
            return ((double) i) * d < d2 ? (int) (d2 / d) : i;
        }
        double d3 = i2;
        return ((double) i) * d > d3 ? (int) (d3 / d) : i;
    }

    public Bitmap kq(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.fou == 0 && this.csi == 0) {
            options.inPreferredConfig = this.bob;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iKq = kq(this.fou, this.csi, i, i2, this.syt);
            int iKq2 = kq(this.csi, this.fou, i2, i, this.syt);
            options.inJustDecodeBounds = false;
            options.inSampleSize = kq(i, i2, iKq, iKq2, this.rhi, this.rjo);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iKq || bitmapDecodeByteArray.getHeight() > iKq2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iKq, iKq2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 104857600) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    private void kq(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.fou = 3840;
                this.csi = (i2 * 3840) / i;
                return;
            } else {
                this.fou = (i * 3840) / i2;
                this.csi = 3840;
                return;
            }
        }
        if (i > 3840) {
            this.fou = 3840;
            this.csi = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.fou = (i * 3840) / i2;
            this.csi = 3840;
        }
    }
}
