package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTImage {
    private final String bob;
    private double fou;
    private final int kq;
    private final int oq;

    public TTImage(int i, int i2, String str, double d) {
        this.kq = i;
        this.oq = i2;
        this.bob = str;
        this.fou = d;
    }

    public double getDuration() {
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

    public boolean isValid() {
        String str;
        return this.kq > 0 && this.oq > 0 && (str = this.bob) != null && str.length() > 0;
    }

    public TTImage(int i, int i2, String str) {
        this(i, i2, str, 0.0d);
    }
}
