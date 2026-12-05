package com.bytedance.adsdk.oq.bob.kq;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends suf<com.bytedance.adsdk.oq.bob.oq.fou, com.bytedance.adsdk.oq.bob.oq.fou> {
    public bob(List<com.bytedance.adsdk.oq.rjo.kq<com.bytedance.adsdk.oq.bob.oq.fou>> list) {
        super(kq(list));
    }

    private static List<com.bytedance.adsdk.oq.rjo.kq<com.bytedance.adsdk.oq.bob.oq.fou>> kq(List<com.bytedance.adsdk.oq.rjo.kq<com.bytedance.adsdk.oq.bob.oq.fou>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, kq(list.get(i)));
        }
        return list;
    }

    @Override // com.bytedance.adsdk.oq.bob.kq.suf, com.bytedance.adsdk.oq.bob.kq.wki
    public /* bridge */ /* synthetic */ List bob() {
        return super.bob();
    }

    @Override // com.bytedance.adsdk.oq.bob.kq.suf, com.bytedance.adsdk.oq.bob.kq.wki
    public /* bridge */ /* synthetic */ boolean oq() {
        return super.oq();
    }

    @Override // com.bytedance.adsdk.oq.bob.kq.suf
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private static com.bytedance.adsdk.oq.rjo.kq<com.bytedance.adsdk.oq.bob.oq.fou> kq(com.bytedance.adsdk.oq.rjo.kq<com.bytedance.adsdk.oq.bob.oq.fou> kqVar) {
        com.bytedance.adsdk.oq.bob.oq.fou fouVar = kqVar.kq;
        com.bytedance.adsdk.oq.bob.oq.fou fouVar2 = kqVar.oq;
        if (fouVar == null || fouVar2 == null || fouVar.kq().length == fouVar2.kq().length) {
            return kqVar;
        }
        float[] fArrKq = kq(fouVar.kq(), fouVar2.kq());
        return kqVar.kq(fouVar.kq(fArrKq), fouVar2.kq(fArrKq));
    }

    public static float[] kq(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.bytedance.adsdk.oq.bob.kq.wki
    public com.bytedance.adsdk.oq.kq.oq.kq<com.bytedance.adsdk.oq.bob.oq.fou, com.bytedance.adsdk.oq.bob.oq.fou> kq() {
        return new com.bytedance.adsdk.oq.kq.oq.csi(this.kq);
    }
}
