package com.bytedance.sdk.openadsdk.mxq.kq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private String bob;
    private boolean csi;
    private int fou;
    private String kq;
    private uml oq;
    private String rhi;
    private int rjo;
    private int syt = 0;
    private int dgq = 0;

    public String bob() {
        uml umlVar;
        if (TextUtils.isEmpty(this.bob) && (umlVar = this.oq) != null) {
            this.bob = wol.kq(umlVar);
        }
        return this.bob;
    }

    public boolean csi() {
        return this.csi;
    }

    public int dgq() {
        return this.dgq;
    }

    public int fou() {
        return this.fou;
    }

    public String kq() {
        return this.kq;
    }

    public uml oq() {
        return this.oq;
    }

    public String rhi() {
        return this.rhi;
    }

    public int rjo() {
        return this.rjo;
    }

    public int syt() {
        return this.syt;
    }

    public void kq(String str) {
        this.kq = str;
    }

    public void oq(String str) {
        this.bob = str;
    }

    public void kq(uml umlVar) {
        this.oq = umlVar;
    }

    public void oq(int i) {
        this.rjo = i;
    }

    public void kq(int i) {
        this.fou = i;
    }

    public void bob(String str) {
        this.rhi = str;
    }

    public void kq(boolean z2) {
        this.csi = z2;
    }
}
