package cn.jiguang.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class cl extends Handler {
    public cl(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 11) {
            di.a("MeizuIdManager", "message type valid");
            return;
        }
        try {
            String unused = ck.f98h = ck.d.a(message.getData().getString("type"));
            synchronized (ck.e) {
                ck.e.notify();
            }
        } catch (Throwable th) {
            try {
                String unused2 = ck.f98h = "";
                di.a("MeizuIdManager", "getID exception, " + th.getMessage());
            } finally {
                synchronized (ck.e) {
                    ck.e.notify();
                }
            }
        }
    }
}
