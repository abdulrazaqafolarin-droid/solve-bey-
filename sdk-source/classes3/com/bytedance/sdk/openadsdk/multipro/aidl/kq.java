package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.csi;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.fou;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.rhi;
import com.bytedance.sdk.openadsdk.multipro.aidl.kq.rjo;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static final kq oq = new kq();
    private oq bob;
    private IBinderPool kq;
    private long fou = 0;
    private final ServiceConnection csi = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.kq.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            nz.kq(new syt("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.kq.2.1
                @Override // java.lang.Runnable
                public void run() {
                    kq.this.kq = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        kq.this.kq.asBinder().linkToDeath(kq.this.rhi, 0);
                    } catch (RemoteException e) {
                        fax.kq("TTAD.BinderPool", "onServiceConnected throws :", e);
                    }
                    System.currentTimeMillis();
                    long unused = kq.this.fou;
                    if (kq.this.bob != null) {
                        kq.this.bob.kq();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private final IBinder.DeathRecipient rhi = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.kq.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            nz.kq(new syt("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.kq.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (kq.this.kq.asBinder().isBinderAlive()) {
                            kq.this.kq.asBinder().unlinkToDeath(kq.this.rhi, 0);
                        }
                    } catch (Exception e) {
                        fax.bob("TTAD.BinderPool", e.getMessage());
                    }
                    kq.this.kq = null;
                    kq.this.fou();
                }
            }, 5);
        }
    };

    private kq() {
        fou();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            bob();
        }
    }

    public void bob() {
        try {
            Context contextKq = sns.kq();
            contextKq.bindService(new Intent(contextKq, (Class<?>) BinderPoolService.class), this.csi, 1);
            this.fou = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void oq() {
        try {
            Context contextKq = sns.kq();
            contextKq.startService(new Intent(contextKq, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public static kq kq() {
        return oq;
    }

    public void kq(oq oqVar) {
        this.bob = oqVar;
        if (this.kq != null) {
            nz.kq(new syt("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.kq.1
                @Override // java.lang.Runnable
                public void run() {
                    if (kq.this.bob != null) {
                        kq.this.bob.kq();
                    }
                }
            }, 5);
        }
    }

    public IBinder kq(int i) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                try {
                    IBinderPool iBinderPool = this.kq;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i);
                    }
                    return null;
                } catch (RemoteException e) {
                    fax.bob("TTAD.BinderPool", e.getMessage());
                    wol.syt("queryBinder error");
                    return null;
                }
            }
            if (i == 0) {
                return rjo.kq();
            }
            if (i == 1) {
                return csi.kq();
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
        } catch (Throwable unused) {
            return null;
        }
    }
}
