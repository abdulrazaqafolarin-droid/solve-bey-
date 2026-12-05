package com.bytedance.adsdk.ugeno.fou.fou;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends bob {
    public rjo(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.fou.fou.bob
    public boolean kq(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iKq = com.bytedance.adsdk.ugeno.rjo.bob.kq(String.valueOf(objArr[0]), 0);
            Map<String, String> map = this.csi;
            if (map == null || map.isEmpty() || iKq == com.bytedance.adsdk.ugeno.rjo.bob.kq(this.csi.get("type"), 0)) {
                this.kq.kq(this.oq, this.rhi, this.bob.oq());
            }
        }
        return false;
    }
}
