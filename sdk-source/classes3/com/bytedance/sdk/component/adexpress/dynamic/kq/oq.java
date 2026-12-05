package com.bytedance.sdk.component.adexpress.dynamic.kq;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bob;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dgq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ebt;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fax;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fgm;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ha;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ibd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jhe;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ktb;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mxq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nb;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nze;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ou;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rjo;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rs;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.sns;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.suf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ubx;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uml;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vvw;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wcx;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zfx;
import com.bytedance.sdk.component.adexpress.dynamic.fou.syt;
import com.bytedance.sdk.component.adexpress.fou;
import com.bytedance.sdk.component.adexpress.oq.wki;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static csi kq(Context context, DynamicRootView dynamicRootView, syt sytVar) {
        wki renderRequest;
        if (context == null || dynamicRootView == null || sytVar == null || sytVar.nn() == null) {
            return null;
        }
        switch (sytVar.nn().kq()) {
            case -1:
                return new fgm(context, dynamicRootView, sytVar);
            case 0:
                return new ou(context, dynamicRootView, sytVar);
            case 1:
                return new ubx(context, dynamicRootView, sytVar);
            case 2:
                return new rjo(context, dynamicRootView, sytVar);
            case 3:
                return new dgq(context, dynamicRootView, sytVar);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wki(context, dynamicRootView, sytVar);
            case 5:
                return new suf(context, dynamicRootView, sytVar);
            case 6:
            case 9:
            case 17:
                return new rhi(context, dynamicRootView, sytVar);
            case 7:
                return new ktb(context, dynamicRootView, sytVar);
            case 8:
                return new wcx(context, dynamicRootView, sytVar);
            case 10:
                return new mxq(context, dynamicRootView, sytVar);
            case 11:
                return new nb(context, dynamicRootView, sytVar);
            case 12:
                return new nn(context, dynamicRootView, sytVar);
            case 13:
                return new ebt(context, dynamicRootView, sytVar);
            case 14:
                return new ibd(context, dynamicRootView, sytVar);
            case 15:
                return fou.oq() ? new rs(context, dynamicRootView, sytVar) : new ha(context, dynamicRootView, sytVar);
            case 16:
                return new ubx(context, dynamicRootView, sytVar);
            case 18:
                return new uml(context, dynamicRootView, sytVar);
            case 19:
                return new jhe(context, dynamicRootView, sytVar);
            case 20:
                return new fax(context, dynamicRootView, sytVar);
            case 21:
                return new mq(context, dynamicRootView, sytVar);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.syt(context, dynamicRootView, sytVar);
            case 23:
                return new sns(context, dynamicRootView, sytVar);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fou(context, dynamicRootView, sytVar);
            case 25:
                return new vvw(context, dynamicRootView, sytVar);
            case 26:
                return "vertical".equals(sytVar.nn().csi().jhy()) ? new zfx(context, dynamicRootView, sytVar) : new bob(context, dynamicRootView, sytVar);
            case 27:
                return new ha(context, dynamicRootView, sytVar);
            case 28:
                if (!fou.oq() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new nze(context, dynamicRootView, sytVar, renderRequest.nb());
            default:
                return null;
        }
    }
}
