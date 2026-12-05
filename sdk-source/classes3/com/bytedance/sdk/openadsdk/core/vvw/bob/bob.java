package com.bytedance.sdk.openadsdk.core.vvw.bob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.AppEventsConstants;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private static boolean fou = false;
    private static SimpleDateFormat kq;

    @NonNull
    private final Map<oq, String> bob;

    @NonNull
    private final List<String> oq;

    public bob(@NonNull List<String> list, uml umlVar) {
        int iAin;
        this.oq = list;
        HashMap map = new HashMap();
        this.bob = map;
        map.put(oq.CACHEBUSTING, bob());
        map.put(oq.TIMESTAMP, oq());
        map.put(oq.APPBUNDLE, sns.kq().getPackageName());
        oq oqVar = oq.PLAYERSTATE;
        map.put(oqVar, "");
        if (umlVar != null && ((iAin = umlVar.ain()) == 3 || iAin == 7 || iAin == 8)) {
            map.put(oqVar, "fullscreen");
        }
        map.put(oq.SERVERSIDE, AppEventsConstants.EVENT_PARAM_VALUE_NO);
    }

    @NonNull
    private String bob() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    private String oq() {
        if (kq == null) {
            kq = new SimpleDateFormat(StdDateFormat.DATE_FORMAT_STR_ISO8601, Locale.getDefault());
        }
        String str = kq.format(new Date());
        if (!fou) {
            return str;
        }
        int iOu = wol.ou();
        if (iOu < 0) {
            if (iOu <= -10) {
                return str + iOu;
            }
            return str + "-0" + (-iOu);
        }
        if (iOu < 10) {
            return str + "+0" + iOu;
        }
        return str + "+" + iOu;
    }

    @NonNull
    public List<String> kq() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.oq) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (oq oqVar : oq.values()) {
                    String str = this.bob.get(oqVar);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = oqVar == oq.__MRC_IMPRESSION_ID__ ? strReplaceAll.replaceAll(oqVar.name(), str) : strReplaceAll.replaceAll("\\[" + oqVar.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }

    @NonNull
    public bob oq(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, Key.STRING_CHARSET_NAME);
            } catch (Throwable unused) {
            }
            this.bob.put(oq.ASSETURI, str);
        }
        return this;
    }

    @NonNull
    public bob kq(@Nullable com.bytedance.sdk.openadsdk.core.vvw.kq.kq kqVar) {
        if (kqVar != null) {
            this.bob.put(oq.ERRORCODE, kqVar.kq());
        }
        return this;
    }

    @NonNull
    public bob kq(@Nullable long j) {
        if (j >= 0) {
            String strOq = oq(j);
            if (!TextUtils.isEmpty(strOq)) {
                this.bob.put(oq.CONTENTPLAYHEAD, strOq);
            }
        }
        return this;
    }

    @NonNull
    private String oq(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % 1000));
    }

    public bob kq(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.bob.put(oq.__MRC_IMPRESSION_ID__, str);
        }
        return this;
    }
}
