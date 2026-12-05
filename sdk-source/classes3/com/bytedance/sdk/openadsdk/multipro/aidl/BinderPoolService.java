package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dgq;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.csi;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.fou;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.rhi;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.rjo;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class BinderPoolService extends Service {
    private static boolean bob;
    public static volatile boolean kq;
    private final Binder oq = new kq();

    public static class kq extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i) throws RemoteException {
            if (i == 0) {
                return rjo.kq();
            }
            if (i == 1) {
                return csi.kq();
            }
            if (i == 4) {
                return com.bytedance.sdk.openadsdk.multipro.aidl.kq.bob.kq();
            }
            if (i == 5) {
                return rhi.oq();
            }
            if (i == 6) {
                return fou.kq();
            }
            if (i != 7) {
                return null;
            }
            return com.bytedance.sdk.openadsdk.multipro.aidl.kq.oq.kq();
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.oq;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        sns.oq(getApplicationContext());
        kq = true;
        if (!bob) {
            dgq.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    ubx.bob().bob(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        bob = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
