package com.bytedance.adsdk.oq.bob;

import com.bytedance.adsdk.oq.bob.oq.mxq;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private final double bob;
    private final String csi;
    private final double fou;
    private final List<mxq> kq;
    private final char oq;
    private final String rhi;

    public fou(List<mxq> list, char c, double d, double d2, String str, String str2) {
        this.kq = list;
        this.oq = c;
        this.bob = d;
        this.fou = d2;
        this.csi = str;
        this.rhi = str2;
    }

    public static int kq(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public int hashCode() {
        return kq(this.oq, this.rhi, this.csi);
    }

    public double oq() {
        return this.fou;
    }

    public List<mxq> kq() {
        return this.kq;
    }
}
