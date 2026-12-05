package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ResourceRecycler {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new ResourceRecyclerCallback());

    public static final class ResourceRecyclerCallback implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).recycle();
            return true;
        }
    }

    public synchronized void a(Resource<?> resource, boolean z2) {
        try {
            if (this.a || z2) {
                this.b.obtainMessage(1, resource).sendToTarget();
            } else {
                this.a = true;
                resource.recycle();
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
