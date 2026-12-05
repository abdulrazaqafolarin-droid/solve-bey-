package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MeanCalculator {
    public float a;
    public int b;

    public void add(float f) {
        float f2 = this.a + f;
        this.a = f2;
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == Integer.MAX_VALUE) {
            this.a = f2 / 2.0f;
            this.b = i2 / 2;
        }
    }

    public float getMean() {
        int i2 = this.b;
        if (i2 == 0) {
            return 0.0f;
        }
        return this.a / i2;
    }
}
