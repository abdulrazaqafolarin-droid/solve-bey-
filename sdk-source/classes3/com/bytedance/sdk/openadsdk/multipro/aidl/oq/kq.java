package com.bytedance.sdk.openadsdk.multipro.aidl.oq;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.nz;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.kq.fou.oq kq;

    public kq(com.bytedance.sdk.openadsdk.kq.fou.oq oqVar) {
        this.kq = oqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.kq.2
            @Override // java.lang.Runnable
            public void run() {
                if (kq.this.kq != null) {
                    kq.this.kq.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.kq.1
            @Override // java.lang.Runnable
            public void run() {
                if (kq.this.kq != null) {
                    kq.this.kq.kq();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.kq.3
            @Override // java.lang.Runnable
            public void run() {
                if (kq.this.kq != null) {
                    kq.this.kq.oq();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.kq.4
            @Override // java.lang.Runnable
            public void run() {
                if (kq.this.kq != null) {
                    kq.this.kq.bob();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        kq();
    }

    private void kq() {
        this.kq = null;
    }
}
