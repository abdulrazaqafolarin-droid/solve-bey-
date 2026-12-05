package com.bytedance.sdk.openadsdk.multipro.aidl.oq;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.nz;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.kq.bob.oq kq;

    public bob(com.bytedance.sdk.openadsdk.kq.bob.oq oqVar) {
        this.kq = oqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.bob.3
            @Override // java.lang.Runnable
            public void run() {
                if (bob.this.kq != null) {
                    bob.this.kq.oq();
                }
                bob.this.kq();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.bob.1
            @Override // java.lang.Runnable
            public void run() {
                if (bob.this.kq != null) {
                    bob.this.kq.kq();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.kq == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.oq.bob.2
            @Override // java.lang.Runnable
            public void run() {
                if (bob.this.kq != null) {
                    bob.this.kq.onAdClicked();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq() {
        this.kq = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }
}
