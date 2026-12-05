package com.bytedance.sdk.component.oq.kq.oq;

import com.facebook.internal.Utility;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class csi {
    int bob;
    boolean csi;
    boolean fou;
    final byte[] kq;
    int oq;
    csi rhi;
    csi rjo;

    public csi() {
        this.kq = new byte[Utility.DEFAULT_STREAM_BUFFER_SIZE];
        this.csi = true;
        this.fou = false;
    }

    public final csi kq() {
        this.fou = true;
        return new csi(this.kq, this.oq, this.bob, true, false);
    }

    public final csi oq() {
        csi csiVar = this.rhi;
        csi csiVar2 = csiVar != this ? csiVar : null;
        csi csiVar3 = this.rjo;
        if (csiVar3 != null) {
            csiVar3.rhi = csiVar;
        }
        csi csiVar4 = this.rhi;
        if (csiVar4 != null) {
            csiVar4.rjo = csiVar3;
        }
        this.rhi = null;
        this.rjo = null;
        return csiVar2;
    }

    public final csi kq(csi csiVar) {
        csiVar.rjo = this;
        csiVar.rhi = this.rhi;
        this.rhi.rjo = csiVar;
        this.rhi = csiVar;
        return csiVar;
    }

    public csi(byte[] bArr, int i, int i2, boolean z2, boolean z3) {
        this.kq = bArr;
        this.oq = i;
        this.bob = i2;
        this.fou = z2;
        this.csi = z3;
    }
}
