package com.bytedance.adsdk.oq.bob;

import android.graphics.PointF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public float bob;
    public int csi;
    public int dgq;
    public kq fou;
    public String kq;
    public float nn;
    public String oq;
    public float rhi;
    public float rjo;
    public int syt;
    public boolean ubx;
    public PointF vvw;
    public PointF wki;

    public enum kq {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public oq(String str, String str2, float f, kq kqVar, int i, float f2, float f3, int i2, int i3, float f4, boolean z2, PointF pointF, PointF pointF2) {
        kq(str, str2, f, kqVar, i, f2, f3, i2, i3, f4, z2, pointF, pointF2);
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.kq.hashCode() * 31) + this.oq.hashCode()) * 31) + this.bob)) * 31) + this.fou.ordinal()) * 31) + this.csi;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.rhi);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.syt;
    }

    public void kq(String str, String str2, float f, kq kqVar, int i, float f2, float f3, int i2, int i3, float f4, boolean z2, PointF pointF, PointF pointF2) {
        this.kq = str;
        this.oq = str2;
        this.bob = f;
        this.fou = kqVar;
        this.csi = i;
        this.rhi = f2;
        this.rjo = f3;
        this.syt = i2;
        this.dgq = i3;
        this.nn = f4;
        this.ubx = z2;
        this.vvw = pointF;
        this.wki = pointF2;
    }

    public oq() {
    }
}
