package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PAGImageItem {
    private final String bob;
    private float fou;
    private final int kq;
    private final int oq;

    public PAGImageItem(int i, int i2, String str, float f) {
        this.kq = i;
        this.oq = i2;
        this.bob = str;
        this.fou = f;
    }

    public float getDuration() {
        return this.fou;
    }

    public int getHeight() {
        return this.kq;
    }

    public String getImageUrl() {
        return this.bob;
    }

    public int getWidth() {
        return this.oq;
    }

    public PAGImageItem(int i, int i2, String str) {
        this(i, i2, str, 0.0f);
    }
}
