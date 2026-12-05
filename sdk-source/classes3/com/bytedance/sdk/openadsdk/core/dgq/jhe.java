package com.bytedance.sdk.openadsdk.core.dgq;

import android.os.SystemClock;
import com.facebook.GraphResponse;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class jhe implements com.bytedance.sdk.openadsdk.core.ubx.rjo.bob {
    private String rhi;
    private long kq = 0;
    private long oq = 0;
    private int bob = 0;
    private String fou = null;
    private String csi = null;
    private final AtomicBoolean rjo = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
    public void kq(String str) {
        this.rhi = str;
        this.kq = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
    public void oq(String str) {
        this.csi = str;
        this.oq = SystemClock.elapsedRealtime();
        this.rjo.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
    public void kq(int i, String str, String str2) {
        this.bob = i;
        this.fou = str;
        this.csi = str2;
        this.oq = SystemClock.elapsedRealtime();
        this.rjo.set(false);
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str) {
        if (this.rjo.get()) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, false, str, GraphResponse.SUCCESS_KEY, this.oq - this.kq, this.csi, this.rhi, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, false, str, "fail", this.oq - this.kq, this.csi, this.rhi, this.bob, this.fou);
        }
    }
}
