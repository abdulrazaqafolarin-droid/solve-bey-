package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze extends rhi {
    String kq;
    com.bytedance.sdk.component.adexpress.dynamic.fou.syt oq;

    public nze(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, String str) {
        super(context, dynamicRootView, sytVar);
        this.kq = str;
        this.oq = sytVar;
        com.bytedance.sdk.component.adexpress.rhi.nn lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.rhi.nn getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar = this.wki;
        if (sytVar == null || sytVar.nn() == null || this.ubx == null || TextUtils.isEmpty(this.kq)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = this.wki.nn().csi();
        String strQdf = rhiVarCsi != null ? rhiVarCsi.qdf() : "";
        if (TextUtils.isEmpty(strQdf)) {
            return null;
        }
        String str = this.kq + "static/lotties/" + strQdf + ".json";
        com.bytedance.sdk.component.adexpress.rhi.nn nnVar = new com.bytedance.sdk.component.adexpress.rhi.nn(this.ubx);
        nnVar.setImageLottieTosPath(str);
        nnVar.syt();
        return nnVar;
    }
}
