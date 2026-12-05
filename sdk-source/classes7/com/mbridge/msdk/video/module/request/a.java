package com.mbridge.msdk.video.module.request;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.foundation.same.net.wrapper.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.adunit.AdUnitActivity;

/* JADX INFO: compiled from: BaseVideoViewRequest.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class a extends c {
    public a(Context context) {
        super(context);
    }

    public void addExtraParams(String str, e eVar) {
        super.addExtraParams(str, eVar);
        eVar.a("platform", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        eVar.a("os_version", Build.VERSION.RELEASE);
        eVar.a("package_name", m0.t(((c) this).mContext));
        eVar.a("app_version_name", m0.C(((c) this).mContext));
        eVar.a("app_version_code", m0.B(((c) this).mContext) + "");
        eVar.a(AdUnitActivity.EXTRA_ORIENTATION, m0.G(((c) this).mContext) + "");
        eVar.a("model", m0.o());
        eVar.a("brand", m0.t());
        eVar.a("mnc", m0.r(((c) this).mContext));
        eVar.a("mcc", m0.q(((c) this).mContext));
        eVar.a("gaid", "");
        eVar.a("gaid2", g.c());
        int iS = m0.s(((c) this).mContext);
        eVar.a("network_type", iS + "");
        eVar.a("network_str", m0.a(((c) this).mContext, iS) + "");
        eVar.a("language", m0.p(((c) this).mContext));
        eVar.a("timezone", m0.y());
        eVar.a("useragent", m0.i());
        eVar.a("sdk_version", "MAL_17.0.91");
        eVar.a("screen_size", m0.n(((c) this).mContext) + "x" + m0.m(((c) this).mContext));
    }
}
