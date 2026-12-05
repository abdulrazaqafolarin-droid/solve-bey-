package com.pgl.ssdk;

import com.pgl.ssdk.a2;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class a3<T extends a2> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    private a3(int i) {
        this.a = i;
    }

    public static a3 a(int i) {
        return new a3(i);
    }

    public T a() {
        return this.b.poll();
    }
}
