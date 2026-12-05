package cn.jiguang.m;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import cn.jiguang.r.f;
import cn.jpush.android.api.InAppSlotParams;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static JSONObject a(String str, boolean z) {
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", "1_0");
            jSONObject.put("s_type", str);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static HashMap<String, Boolean> b(Context context) {
        HashMap<String, Boolean> map = new HashMap<>();
        String packageName = context.getPackageName();
        Intent intent = new Intent();
        intent.setClassName(packageName, "cn.jpush.android.service.DActivity");
        Intent intent2 = new Intent();
        intent2.setClassName(packageName, "cn.jpush.android.service.BActivity");
        boolean z = false;
        boolean zA = cn.jiguang.p.a.a(context, packageName, intent, false) | cn.jiguang.p.a.a(context, packageName, intent2, false);
        map.put("activity", Boolean.valueOf(zA));
        PackageManager packageManager = context.getPackageManager();
        Intent intent3 = new Intent();
        intent3.setPackage(packageName);
        intent3.setAction("cn.jpush.android.intent.DaemonService");
        ResolveInfo resolveInfoResolveService = packageManager.resolveService(intent3, 512);
        boolean z2 = resolveInfoResolveService != null && resolveInfoResolveService.serviceInfo.exported;
        map.put("service", Boolean.valueOf(z2));
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(packageName + ".DownloadProvider", 512);
        if (providerInfoResolveContentProvider != null && providerInfoResolveContentProvider.exported) {
            z = true;
        }
        map.put("provider", Boolean.valueOf(z));
        f.c("JWakeLocalState", "check w component status, activity[" + zA + "]-service[" + z2 + "]-provider[" + z + "]");
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0018  */
    public static void a(Context context) {
        boolean z;
        boolean z2;
        String strD = cn.jiguang.h.b.d(context);
        boolean zC = cn.jiguang.h.b.c(context);
        int i2 = 1;
        boolean z3 = false;
        if (!TextUtils.isEmpty(strD)) {
            if (TextUtils.equals("ON", strD)) {
                z2 = true;
                z = false;
            } else {
                z = !TextUtils.equals("OFF", strD);
                z2 = z;
            }
            if (z) {
                f.c("JWakeLocalState", "local wake state do not changed");
                z3 = z;
            } else if (z2 != zC) {
                z3 = true;
            }
        } else if (!zC) {
            z3 = true;
        }
        f.c("JWakeLocalState", "lastCacheWakeState:" + strD + ",userWakeupEnable:" + zC + ",isNeedReport:" + z3);
        if (!z3) {
            f.c("JWakeLocalState", "do not need report local wake state");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!zC) {
                i2 = 2;
            }
            jSONObject.put("status", i2);
            cn.jiguang.v.b.a(context, jSONObject, "aals");
            cn.jiguang.h.b.k(context, zC ? "ON" : "OFF");
        } catch (Throwable th) {
            f.i("JWakeLocalState", "report local wake state failed, error:" + th.getMessage());
        }
    }

    public static void a(Context context, long j2) {
        try {
            if (System.currentTimeMillis() - cn.jiguang.h.b.g(context, "reportWake") < j2) {
                f.c("JWakeLocalState", "not report component status business time, interval: " + j2);
                return;
            }
            HashMap<String, Boolean> mapB = b(context);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObjectA = a("activity", mapB.get("activity").booleanValue());
            if (jSONObjectA != null) {
                jSONArray = jSONArray.put(jSONObjectA);
            }
            JSONObject jSONObjectA2 = a("service", mapB.get("service").booleanValue());
            if (jSONObjectA2 != null) {
                jSONArray = jSONArray.put(jSONObjectA2);
            }
            JSONObject jSONObjectA3 = a("provider", mapB.get("provider").booleanValue());
            if (jSONObjectA3 != null) {
                jSONArray = jSONArray.put(jSONObjectA3);
            }
            if (jSONArray.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                long jCurrentTimeMillis = System.currentTimeMillis();
                jSONArray3.put(jCurrentTimeMillis / 1000);
                jSONArray3.put((jCurrentTimeMillis / 1000) + 1);
                jSONObject.put("duration", jSONArray3);
                jSONObject.put("statistics", jSONArray);
                jSONObject.put("c_type", "aacs");
                jSONArray2.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("slice_index", 1);
                jSONObject2.put("slice_count", 1);
                jSONObject2.put("data", jSONArray2);
                jSONObject2.put(InAppSlotParams.SLOT_KEY.SEQ, UUID.randomUUID().toString());
                cn.jiguang.v.b.a(context, jSONObject2, "collect_statistic");
                cn.jiguang.h.b.f(context, "reportWake");
            }
        } catch (Throwable th) {
            f.i("JWakeLocalState", "reportWakeComponentsState failed, " + th.getMessage());
        }
    }
}
