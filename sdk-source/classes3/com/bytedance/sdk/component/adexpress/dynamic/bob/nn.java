package com.bytedance.sdk.component.adexpress.dynamic.bob;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn {
    public static rjo kq(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi csiVar, com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar, com.bytedance.sdk.component.adexpress.dynamic.fou.nn nnVar, com.bytedance.sdk.component.adexpress.oq.wki wkiVar) {
        rjo gmVar;
        String str = null;
        if (context == null || csiVar == null || rjoVar == null) {
            return null;
        }
        String strTvh = rjoVar.tvh();
        String strNb = wkiVar.nb();
        strTvh.hashCode();
        switch (strTvh) {
            case "0":
                return new csi(context, csiVar, rjoVar);
            case "1":
                return new bob(context, csiVar, rjoVar);
            case "2":
                return new oq(context, csiVar, rjoVar);
            case "5":
                return rjoVar.syw() == 1 ? new sns(context, csiVar, rjoVar, rjoVar.xk()) : new mxq(context, csiVar, rjoVar);
            case "6":
            case "11":
                return new suf(context, csiVar, rjoVar);
            case "7":
            case "14":
                return new vvw(context, csiVar, rjoVar);
            case "8":
                return new wki(context, csiVar, rjoVar);
            case "9":
            case "16":
                return new nze(context, csiVar, rjoVar, strTvh, nnVar.kq(), nnVar.oq(), nnVar.fou(), nnVar.rjo());
            case "10":
                return new fou(context, csiVar, rjoVar);
            case "12":
                return new mxq(context, csiVar, rjoVar);
            case "13":
                return new sns(context, csiVar, rjoVar);
            case "17":
            case "18":
                gmVar = new gm(context, csiVar, rjoVar, strTvh, nnVar);
                break;
            case "20":
                if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
                    if (!TextUtils.isEmpty(strNb)) {
                        str = strNb + "brush_mask.json";
                    }
                    gmVar = new ubx(context, csiVar, rjoVar, str, "20");
                    break;
                } else {
                    gmVar = new ubx(context, csiVar, rjoVar, strNb + "static/lotties/glass-swipe/glass-swipe.json", "20");
                    break;
                }
                break;
            case "22":
                if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
                    return new wcx(context, csiVar, rjoVar);
                }
                gmVar = new ubx(context, csiVar, rjoVar, strNb + "static/lotties/202327swiper-up-star/index.json", "22");
                break;
                break;
            case "23":
                if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
                    return null;
                }
                gmVar = new ubx(context, csiVar, rjoVar, strNb + "static/lotties/202327swiper-up-star/click.json", "23");
                break;
                break;
            case "24":
                if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
                    if (!TextUtils.isEmpty(strNb)) {
                        str = strNb + "swiper_up_star.json";
                    }
                    gmVar = new ubx(context, csiVar, rjoVar, str, "24");
                    break;
                } else {
                    return new kq(context, csiVar, rjoVar);
                }
                break;
            case "25":
                if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
                    return null;
                }
                gmVar = new ubx(context, csiVar, rjoVar, strNb + "static/lotties/gesture-slide.json", "25");
                break;
                break;
            case "29":
                return new rhi(context, csiVar, rjoVar, nnVar.kq(), nnVar.oq(), nnVar.fou(), nnVar.rjo());
            default:
                return null;
        }
        return gmVar;
    }
}
