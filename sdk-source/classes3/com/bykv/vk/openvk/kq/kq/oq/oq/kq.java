package com.bykv.vk.openvk.kq.kq.oq.oq;

import android.os.Looper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class kq {
    public static boolean kq() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
