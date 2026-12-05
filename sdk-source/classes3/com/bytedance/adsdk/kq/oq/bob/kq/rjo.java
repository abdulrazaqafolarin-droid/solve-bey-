package com.bytedance.adsdk.kq.oq.bob.kq;

import com.bytedance.adsdk.kq.oq.oq.kq.nze;
import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends rhi {
    private boolean kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque) {
        if ('-' != kq(i, str)) {
            return com.bytedance.adsdk.kq.oq.csi.kq.bob(kq(i, str));
        }
        if (deque.peek() != null && !com.bytedance.adsdk.kq.oq.fou.bob.kq(deque.peek().kq())) {
            return false;
        }
        if (com.bytedance.adsdk.kq.oq.csi.kq.bob(kq(i + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
    }

    @Override // com.bytedance.adsdk.kq.oq.bob.kq.rhi
    public int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque, com.bytedance.adsdk.kq.oq.bob.kq kqVar) {
        char cKq;
        if (!kq(str, i, deque)) {
            return kqVar.kq(str, i, deque);
        }
        int i2 = kq(i, str) == '-' ? i + 1 : i;
        boolean z2 = false;
        while (true) {
            cKq = kq(i2, str);
            if (!com.bytedance.adsdk.kq.oq.csi.kq.bob(cKq) && (z2 || cKq != '.')) {
                break;
            }
            i2++;
            if (cKq == '.') {
                z2 = true;
            }
        }
        if (cKq != '.') {
            deque.push(new nze(str.substring(i, i2)));
            return i2;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
    }
}
