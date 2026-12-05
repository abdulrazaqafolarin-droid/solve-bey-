package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.tracker.network.t;

/* JADX INFO: compiled from: Common.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class d {
    public static String a(String str, t<?> tVar) {
        if (TextUtils.isEmpty(str) || tVar == null) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        byte[] bArrB = tVar.b();
        if (bArrB == null || bArrB.length == 0) {
            return str;
        }
        if (str.endsWith("?")) {
            return str + new String(bArrB);
        }
        return str + "?" + new String(bArrB);
    }
}
