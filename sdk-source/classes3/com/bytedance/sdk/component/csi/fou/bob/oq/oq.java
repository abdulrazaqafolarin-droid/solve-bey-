package com.bytedance.sdk.component.csi.fou.bob.oq;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static final ImageView.ScaleType kq = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config oq = Bitmap.Config.ARGB_4444;
    private final Bitmap.Config bob;
    private int csi;
    private int fou;
    private final int rhi;
    private final int rjo;
    private final ImageView.ScaleType syt;
    private final int dgq = 1280;
    private final int nn = 83886080;

    public oq(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.bob = config;
        this.fou = i;
        this.csi = i2;
        this.syt = scaleType;
        this.rhi = i3;
        this.rjo = i4;
        kq(i, i2);
    }

    private static int kq(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        double d2 = i2;
        return ((double) i) * d > d2 ? (int) (d2 / d) : i;
    }

    public static int kq(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        return Integer.highestOneBit((int) dMin);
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
            int iKq = kq(this.fou, this.csi, i, i2);
            int iKq2 = kq(this.csi, this.fou, i2, i);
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
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 83886080) {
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
        if (i > 1280 && i2 > 1280) {
            if (i > i2) {
                this.fou = 1280;
                this.csi = (i2 * 1280) / i;
                return;
            } else {
                this.fou = (i * 1280) / i2;
                this.csi = 1280;
                return;
            }
        }
        if (i > 1280) {
            this.fou = 1280;
            this.csi = (i2 * 1280) / i;
        } else if (i2 > 1280) {
            this.fou = (i * 1280) / i2;
            this.csi = 1280;
        }
    }
}
