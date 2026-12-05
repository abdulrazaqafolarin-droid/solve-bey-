package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {

    @GuardedBy("sLock")
    private static volatile Handler oq;
    private static final Object kq = new Object();

    @GuardedBy("sLock")
    private static final LinkedList<Runnable> bob = new LinkedList<>();
    private static Object fou = new Object();

    public static class kq extends Handler {
        public kq(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    oq.bob();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bob() {
        LinkedList linkedList;
        synchronized (fou) {
            try {
                synchronized (kq) {
                    LinkedList<Runnable> linkedList2 = bob;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    oq().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Handler oq() {
        Handler handler;
        if (oq != null) {
            return oq;
        }
        synchronized (kq) {
            try {
                if (oq == null) {
                    com.bytedance.sdk.component.kq.InterfaceC0038kq interfaceC0038kq = com.bytedance.sdk.component.kq.kq;
                    HandlerThread handlerThreadKq = interfaceC0038kq != null ? interfaceC0038kq.kq("queued-work-looper", -2) : null;
                    if (handlerThreadKq == null) {
                        handlerThreadKq = new HandlerThread("queued-work-looper", -2);
                        handlerThreadKq.start();
                    }
                    oq = new kq(handlerThreadKq.getLooper());
                }
                handler = oq;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static void kq(Runnable runnable, boolean z2) {
        try {
            Handler handlerOq = oq();
            synchronized (kq) {
                try {
                    bob.add(runnable);
                    if (z2) {
                        handlerOq.sendEmptyMessageDelayed(1, 100L);
                    } else {
                        handlerOq.sendEmptyMessage(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }
}
