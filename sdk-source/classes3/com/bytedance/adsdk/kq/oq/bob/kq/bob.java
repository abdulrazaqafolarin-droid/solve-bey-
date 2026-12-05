package com.bytedance.adsdk.kq.oq.bob.kq;

import com.bytedance.adsdk.kq.oq.oq.kq.jhe;
import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends rhi {
    @Override // com.bytedance.adsdk.kq.oq.bob.kq.rhi
    public int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque, com.bytedance.adsdk.kq.oq.bob.kq kqVar) {
        char cKq = kq(i, str);
        return (com.bytedance.adsdk.kq.oq.csi.kq.oq(cKq) || cKq == '$') ? kq(str, i, deque) : kqVar.kq(str, i, deque);
    }

    private int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cKq = kq(i2, str);
            if (!com.bytedance.adsdk.kq.oq.csi.kq.oq(cKq) && !com.bytedance.adsdk.kq.oq.csi.kq.bob(cKq) && '.' != cKq && '[' != cKq && ']' != cKq && '_' != cKq && '$' != cKq) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (com.bytedance.adsdk.kq.oq.fou.kq.kq(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.kq.oq.oq.kq.rjo(strSubstring));
        } else {
            deque.push(new jhe(strSubstring));
        }
        return i2;
    }
}
