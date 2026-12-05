package com.bytedance.adsdk.kq.oq.bob.kq;

import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends rhi {
    @Override // com.bytedance.adsdk.kq.oq.bob.kq.rhi
    public int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque, com.bytedance.adsdk.kq.oq.bob.kq kqVar) {
        char cKq;
        int i2 = i;
        while (true) {
            cKq = kq(i2, str);
            if (!com.bytedance.adsdk.kq.oq.csi.kq.oq(cKq) && !com.bytedance.adsdk.kq.oq.csi.kq.bob(cKq)) {
                break;
            }
            i2++;
        }
        if (cKq != '(') {
            return kqVar.kq(str, i, deque);
        }
        deque.push(new com.bytedance.adsdk.kq.oq.oq.kq.nn(str.substring(i, i2)));
        return i2 + 1;
    }
}
