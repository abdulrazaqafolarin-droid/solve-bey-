package com.bytedance.adsdk.kq.oq.bob.kq;

import com.bytedance.adsdk.kq.oq.oq.kq.mxq;
import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends rhi {
    @Override // com.bytedance.adsdk.kq.oq.bob.kq.rhi
    public int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque, com.bytedance.adsdk.kq.oq.bob.kq kqVar) {
        if (!com.bytedance.adsdk.kq.oq.csi.kq.fou(kq(i, str))) {
            return kqVar.kq(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{kq(i, str), kq(i2, str)});
        if (com.bytedance.adsdk.kq.oq.fou.bob.kq(str2) != null) {
            deque.push(new mxq(com.bytedance.adsdk.kq.oq.fou.bob.kq(str2)));
            return i + 2;
        }
        String strValueOf = String.valueOf(kq(i, str));
        if (com.bytedance.adsdk.kq.oq.fou.bob.kq(strValueOf) != null) {
            deque.push(new mxq(com.bytedance.adsdk.kq.oq.fou.bob.kq(strValueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + strValueOf + "examine:" + str.substring(0, i));
    }
}
