package cn.jiguang.commons.a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class cz implements ServiceConnection {
    final /* synthetic */ cy a;

    public cz(cy cyVar) {
        this.a = cyVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.a.c.put(iBinder);
        } catch (Throwable th) {
            di.d("MsaOpenIDHelper", "linkedBlockingQueue error: " + th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
