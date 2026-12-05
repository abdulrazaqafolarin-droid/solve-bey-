package com.bytedance.sdk.component.csi.oq;

import com.bytedance.sdk.component.csi.csi;
import com.bytedance.sdk.component.csi.suf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements csi {
    private boolean bob;
    private suf fou;
    private String kq;
    private boolean oq;

    public oq(String str, boolean z2, boolean z3, suf sufVar) {
        this.kq = str;
        this.oq = z2;
        this.bob = z3;
        this.fou = sufVar;
    }

    @Override // com.bytedance.sdk.component.csi.csi
    public boolean bob() {
        return this.bob;
    }

    @Override // com.bytedance.sdk.component.csi.csi
    public String kq() {
        return this.kq;
    }

    @Override // com.bytedance.sdk.component.csi.csi
    public boolean oq() {
        return this.oq;
    }
}
