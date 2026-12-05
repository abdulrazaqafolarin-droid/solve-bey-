package cn.jiguang.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class cv extends Handler {
    public cv(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 11) {
            di.a("VivoIdManager", "message type valid");
            return;
        }
        try {
            String unused = cu.f103h = cu.d.a(message.getData().getInt("type"), message.getData().getString("appid"));
            synchronized (cu.e) {
                cu.e.notify();
            }
        } catch (Throwable th) {
            try {
                String unused2 = cu.f103h = "";
                di.d("VivoIdManager", "vv getIds, exception" + th.getMessage());
            } finally {
                synchronized (cu.e) {
                    cu.e.notify();
                }
            }
        }
    }
}
