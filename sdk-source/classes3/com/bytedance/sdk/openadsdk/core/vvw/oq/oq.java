package com.bytedance.sdk.openadsdk.core.vvw.oq;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends bob implements Comparable<oq> {
    private final float kq;

    public static class kq {
        private bob.EnumC0080bob bob = bob.EnumC0080bob.TRACKING_URL;
        private boolean fou = false;
        private final String kq;
        private final float oq;

        public kq(String str, float f) {
            this.kq = str;
            this.oq = f;
        }

        public oq kq() {
            return new oq(this.oq, this.kq, this.bob, Boolean.valueOf(this.fou));
        }
    }

    public boolean kq(float f) {
        return this.kq <= f && !csi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.vvw.oq.bob
    public void l_() {
        super.l_();
    }

    public JSONObject oq() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", bob());
        jSONObject.put("trackingFraction", this.kq);
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private oq(float f, String str, bob.EnumC0080bob enumC0080bob, Boolean bool) {
        super(str, enumC0080bob, bool);
        this.kq = f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public int compareTo(oq oqVar) {
        if (oqVar == null) {
            return 1;
        }
        float f = this.kq;
        float f2 = oqVar.kq;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }
}
