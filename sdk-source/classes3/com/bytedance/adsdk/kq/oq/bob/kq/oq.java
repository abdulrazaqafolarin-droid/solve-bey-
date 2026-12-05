package com.bytedance.adsdk.kq.oq.bob.kq;

import com.bytedance.adsdk.kq.oq.oq.kq.fax;
import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends rhi {
    @Override // com.bytedance.adsdk.kq.oq.bob.kq.rhi
    public int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque, com.bytedance.adsdk.kq.oq.bob.kq kqVar) {
        if ('\'' != kq(i, str)) {
            return kqVar.kq(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && kq(i3, str) != '\'') {
            i3++;
        }
        if (kq(i3, str) != '\'') {
            throw new com.bytedance.adsdk.kq.kq.kq("String expression not surrounded by '", str.substring(i));
        }
        deque.push(new fax(str.substring(i2, i3)));
        return i3 + 1;
    }
}
