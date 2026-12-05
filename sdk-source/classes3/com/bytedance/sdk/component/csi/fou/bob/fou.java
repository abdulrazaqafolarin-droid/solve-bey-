package com.bytedance.sdk.component.csi.fou.bob;

import com.bytedance.sdk.component.csi.ubx;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou<T> implements ubx {
    private T bob;
    private int csi;
    private boolean dgq;
    private T fou;
    private String kq;
    private com.bytedance.sdk.component.csi.rjo nn;
    private String oq;
    private int rhi;
    private Map<String, String> rjo;
    private boolean syt;
    private int ubx;

    @Override // com.bytedance.sdk.component.csi.ubx
    public T bob() {
        return this.fou;
    }

    @Override // com.bytedance.sdk.component.csi.ubx
    public boolean csi() {
        return this.syt;
    }

    @Override // com.bytedance.sdk.component.csi.ubx
    public Map<String, String> fou() {
        return this.rjo;
    }

    public fou kq(bob bobVar, T t2) {
        this.bob = t2;
        this.kq = bobVar.nn();
        this.oq = bobVar.kq();
        this.csi = bobVar.oq();
        this.rhi = bobVar.bob();
        this.dgq = bobVar.wki();
        this.nn = bobVar.nze();
        this.ubx = bobVar.mxq();
        return this;
    }

    @Override // com.bytedance.sdk.component.csi.ubx
    public T oq() {
        return this.bob;
    }

    @Override // com.bytedance.sdk.component.csi.ubx
    public boolean rhi() {
        return this.dgq;
    }

    @Override // com.bytedance.sdk.component.csi.ubx
    public int rjo() {
        return this.ubx;
    }

    public fou kq(bob bobVar, T t2, Map<String, String> map, boolean z2) {
        this.rjo = map;
        this.syt = z2;
        return kq(bobVar, t2);
    }

    @Override // com.bytedance.sdk.component.csi.ubx
    public String kq() {
        return this.oq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.csi.ubx
    public void kq(Object obj) {
        this.fou = this.bob;
        this.bob = obj;
    }
}
