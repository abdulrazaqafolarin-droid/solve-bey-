package com.bytedance.sdk.component.syt.kq;

import com.bytedance.sdk.component.syt.kq.bob;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou<T extends bob> {
    private int kq;
    private BlockingQueue<T> oq = new LinkedBlockingQueue();

    private fou(int i) {
        this.kq = i;
    }

    public static fou kq(int i) {
        return new fou(i);
    }

    public T kq() {
        return this.oq.poll();
    }

    public boolean kq(T t2) {
        if (t2 == null) {
            return false;
        }
        t2.kq();
        if (this.oq.size() >= this.kq) {
            return false;
        }
        return this.oq.offer(t2);
    }
}
