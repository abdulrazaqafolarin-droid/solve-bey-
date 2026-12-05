package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import com.bytedance.adsdk.ugeno.core.wcx;
import com.bytedance.sdk.component.adexpress.oq.wki;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends wki {
    private float bob;
    private boolean csi;
    private float fou;
    private JSONObject kq;
    private wcx oq;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ubx.rhi.kq$kq, reason: collision with other inner class name */
    public static class C0077kq extends wki.kq {
        private float bob;
        private boolean csi;
        private float fou;
        private JSONObject kq;
        private wcx oq;

        public C0077kq rhi(boolean z2) {
            this.csi = z2;
            return this;
        }

        public C0077kq oq(float f) {
            this.fou = f;
            return this;
        }

        public C0077kq kq(JSONObject jSONObject) {
            this.kq = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.oq.wki.kq
        /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
        public kq kq() {
            return new kq(this);
        }

        public C0077kq kq(wcx wcxVar) {
            this.oq = wcxVar;
            return this;
        }

        public C0077kq kq(float f) {
            this.bob = f;
            return this;
        }
    }

    public kq(C0077kq c0077kq) {
        super(c0077kq);
        this.kq = c0077kq.kq;
        this.oq = c0077kq.oq;
        this.bob = c0077kq.bob;
        this.fou = c0077kq.fou;
        this.csi = c0077kq.csi;
    }

    public float fgm() {
        return this.fou;
    }

    public float ha() {
        return this.bob;
    }

    public wcx ktb() {
        return this.oq;
    }

    public boolean wf() {
        return this.csi;
    }

    public JSONObject zfx() {
        return this.kq;
    }
}
