package com.mbridge.msdk.videocommon.net;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.same.net.wrapper.f;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.v;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.adunit.AdUnitActivity;

/* JADX INFO: compiled from: RewardSettingRequest.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class b extends com.mbridge.msdk.foundation.same.net.wrapper.c {
    public b(Context context) {
        super(context);
    }

    public void addExtraParams(String str, e eVar) {
        try {
            super.addExtraParams(str, eVar);
            eVar.a("platform", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            eVar.a("os_version", Build.VERSION.RELEASE);
            eVar.a("package_name", m0.t(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
            eVar.a("app_version_name", m0.C(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
            eVar.a("app_version_code", m0.B(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext) + "");
            eVar.a(AdUnitActivity.EXTRA_ORIENTATION, m0.G(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext) + "");
            eVar.a("model", m0.o());
            eVar.a("brand", m0.t());
            int iS = m0.s(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext);
            eVar.a("network_type", iS + "");
            eVar.a("network_str", m0.a(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext, iS) + "");
            eVar.a("language", m0.p(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
            eVar.a("timezone", m0.y());
            eVar.a("useragent", m0.i());
            eVar.a("sdk_version", "MAL_17.0.91");
            eVar.a("screen_size", m0.n(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext) + "x" + m0.m(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
            if (com.mbridge.msdk.util.b.a()) {
                eVar.a("gaid", "");
                eVar.a("gp_version", v.d(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
                eVar.a("is_clever", com.mbridge.msdk.foundation.same.a.C);
            } else {
                eVar.a("gaid", g.d());
            }
            eVar.a("gaid2", g.c());
            f.h(eVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
