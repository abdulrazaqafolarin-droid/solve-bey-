package com.bytedance.adsdk.kq.oq.bob.kq;

import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class rhi {
    public char kq(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    public abstract int kq(String str, int i, Deque<com.bytedance.adsdk.kq.oq.oq.kq> deque, com.bytedance.adsdk.kq.oq.bob.kq kqVar);

    public int oq(int i, String str) {
        while (com.bytedance.adsdk.kq.oq.csi.kq.kq(kq(i, str))) {
            i++;
        }
        return i;
    }
}
