package com.bytedance.sdk.openadsdk.ou;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.AppEventsConstants;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static int kq(int i) {
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5 && i != 15) {
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    public static List<String> kq(List<String> list, boolean z2) {
        String strKq = vvw.kq(sns.kq());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strKq)) {
                next = next.replace("{UID}", strKq).replace("__UID__", strKq);
            }
            if (z2) {
                next = kq(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e) {
            fax.bob("TrackAdUrlUtils", e.getMessage());
            return str;
        }
    }

    public static List<String> kq(List<String> list, boolean z2, uml umlVar) {
        String strKq = vvw.kq(sns.kq());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strKq)) {
                next = next.replace("{UID}", strKq).replace("__UID__", strKq);
            }
            if (next.contains("__CID__") && umlVar != null && !TextUtils.isEmpty(umlVar.dra())) {
                next = next.replace("__CID__", umlVar.dra());
            }
            if (next.contains("__CTYPE__") && umlVar != null) {
                next = next.replace("__CTYPE__", String.valueOf(kq(umlVar.pcj())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().oq());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", AppEventsConstants.EVENT_PARAM_VALUE_NO);
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(wol.fou()));
            }
            if (z2) {
                next = kq(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
