package cn.jiguang.p;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.ar.j;
import cn.jiguang.ar.o;
import cn.jiguang.ar.w;
import cn.jiguang.q.m;
import cn.jpush.android.service.WakedResultReceiver;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    public static boolean a = false;
    private static WakedResultReceiver b;

    public static JSONArray a(Context context) {
        JSONObject jSONObjectA;
        synchronized ("waked_cache_v2.json") {
            jSONObjectA = j.a("waked_cache_v2.json");
        }
        if (jSONObjectA == null) {
            jSONObjectA = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            return a(context, jSONArrayOptJSONArray);
        }
        cn.jiguang.r.f.c("JWakedHelper", "no save data");
        return null;
    }

    public static void b(Context context) {
        j.d("waked_cache_v2.json");
    }

    private static WakedResultReceiver c(Context context) {
        WakedResultReceiver wakedResultReceiver = b;
        if (wakedResultReceiver != null) {
            return wakedResultReceiver;
        }
        try {
            PackageInfo packageInfoA = o.a(context, 0);
            if (packageInfoA == null) {
                return null;
            }
            for (ActivityInfo activityInfo : packageInfoA.receivers) {
                try {
                    if (WakedResultReceiver.class.isAssignableFrom(Class.forName(activityInfo.name, false, WakedResultReceiver.class.getClassLoader()))) {
                        return (WakedResultReceiver) Class.forName(activityInfo.name).newInstance();
                    }
                    continue;
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakedHelper", "find waked receiver throwable:" + th.getMessage());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v4, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, org.json.JSONArray] */
    public static JSONArray a(Context context, JSONArray jSONArray) {
        String str;
        ?? r0;
        HashMap map;
        int i2;
        Map map2;
        HashMap map3;
        Integer numValueOf;
        Map map4;
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    HashMap map5 = new HashMap();
                    int i3 = 0;
                    while (true) {
                        str = "dead";
                        if (i3 >= jSONArray.length()) {
                            break;
                        }
                        JSONObject jSONObject = jSONArray.getJSONObject(i3);
                        String strOptString = jSONObject.optString("type");
                        long jOptLong = jSONObject.optLong("itime");
                        Iterator it = map5.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                map = map5;
                                i2 = i3;
                                map2 = null;
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            long jLongValue = ((Long) entry.getKey()).longValue();
                            i2 = i3;
                            map = map5;
                            if (w.a(jOptLong * 1000, jLongValue * 1000)) {
                                map2 = (Map) entry.getValue();
                                jOptLong = jLongValue;
                                break;
                            }
                            i3 = i2;
                            map5 = map;
                        }
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        if ("android_awake_target2".equals(strOptString) || "aat3".equals(strOptString)) {
                            String strOptString2 = jSONObject.optString("package");
                            str = jSONObject.optBoolean("app_alive") ? "active" : "dead";
                            int iOptInt = jSONObject.optInt("wake_type");
                            if (map2.containsKey(strOptString2)) {
                                Map map6 = (Map) map2.get(strOptString2);
                                if (map6.containsKey(Integer.valueOf(iOptInt))) {
                                    Map map7 = (Map) map6.get(Integer.valueOf(iOptInt));
                                    map7.put(str, map7.containsKey(str) ? Integer.valueOf(((Integer) map7.get(str)).intValue() + 1) : 1);
                                    numValueOf = Integer.valueOf(iOptInt);
                                    map4 = map7;
                                } else {
                                    HashMap map8 = new HashMap();
                                    map8.put(str, 1);
                                    numValueOf = Integer.valueOf(iOptInt);
                                    map4 = map8;
                                }
                                map6.put(numValueOf, map4);
                                map2.put(strOptString2, map6);
                            } else {
                                HashMap map9 = new HashMap();
                                map9.put(str, 1);
                                HashMap map10 = new HashMap();
                                map10.put(Integer.valueOf(iOptInt), map9);
                                map2.put(strOptString2, map10);
                            }
                            map3 = map;
                            map3.put(Long.valueOf(jOptLong), map2);
                            String strOptString3 = jSONObject.optString("jg_extras");
                            cn.jiguang.r.f.c("JWakedHelper", "jg_extras is :" + strOptString3);
                            if (!TextUtils.isEmpty(strOptString3)) {
                                String strOptString4 = new JSONObject(strOptString3).optString("di");
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    a(context, strOptString4);
                                }
                            }
                        } else {
                            cn.jiguang.r.f.i("JWakedHelper", "unkown type :" + strOptString);
                            map3 = map;
                        }
                        i3 = i2 + 1;
                        map5 = map3;
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = map5.entrySet().iterator();
                    ?? r3 = jSONArray2;
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        ?? jSONObject2 = new JSONObject();
                        ?? jSONArray3 = new JSONArray();
                        Iterator it3 = ((Map) entry2.getValue()).entrySet().iterator();
                        ?? r4 = r3;
                        while (it3.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it3.next();
                            JSONObject jSONObject3 = new JSONObject();
                            Iterator it4 = it2;
                            Iterator it5 = it3;
                            jSONObject3.put(TtmlNode.TAG_P, entry3.getKey());
                            cn.jiguang.r.f.c("JWakedHelper", "pkg:" + ((String) entry3.getKey()));
                            Iterator it6 = ((Map) entry3.getValue()).entrySet().iterator();
                            JSONArray jSONArray4 = new JSONArray();
                            ?? r5 = r4;
                            while (it6.hasNext()) {
                                Map.Entry entry4 = (Map.Entry) it6.next();
                                Iterator it7 = it6;
                                int iIntValue = ((Integer) entry4.getKey()).intValue();
                                StringBuilder sb = new StringBuilder();
                                ?? r17 = r5;
                                sb.append("type:");
                                sb.append(iIntValue);
                                cn.jiguang.r.f.c("JWakedHelper", sb.toString());
                                Map map11 = (Map) entry4.getValue();
                                cn.jiguang.r.f.c("JWakedHelper", "value:" + map11);
                                int iIntValue2 = map11.containsKey("active") ? ((Integer) map11.get("active")).intValue() : 0;
                                int iIntValue3 = map11.containsKey(str) ? ((Integer) map11.get(str)).intValue() : 0;
                                jSONArray4.put(iIntValue + "_" + (iIntValue2 + iIntValue3) + "_" + iIntValue2 + "_" + iIntValue3);
                                r5 = r17;
                                it6 = it7;
                                str = str;
                            }
                            jSONObject3.put("d", jSONArray4);
                            jSONArray3.put(jSONObject3);
                            it2 = it4;
                            it3 = it5;
                            r4 = r5;
                            str = str;
                        }
                        ?? r18 = r4;
                        Iterator it8 = it2;
                        String str2 = str;
                        if (jSONArray3.length() > 0) {
                            jSONObject2.put("f", jSONArray3);
                            jSONObject2.put("itime", ((Long) entry2.getKey()).longValue());
                            jSONObject2.put("type", "aat3");
                            r0 = r18;
                            r0.put(jSONObject2);
                        } else {
                            r0 = r18;
                        }
                        it2 = it8;
                        r3 = r0;
                        str = str2;
                    }
                    ?? r1 = r3;
                    return r1.length() > 0 ? r1 : jSONArray;
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.j("JWakedHelper", "merge waked json failed:" + th.getMessage());
                return null;
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(Context context, Bundle bundle, int i2) {
        String string;
        String str;
        if (bundle == null) {
            str = "bundle is null,give up save";
        } else {
            if (b.b(context).x) {
                try {
                    string = bundle.getString("from_package");
                } catch (Throwable unused) {
                    string = null;
                }
                if (string == null) {
                    string = "";
                }
                JSONObject jSONObjectA = a(string, i2, a);
                a = true;
                if (jSONObjectA == null) {
                    return false;
                }
                try {
                    String string2 = bundle.getString("jg_extras");
                    if (!TextUtils.isEmpty(string2)) {
                        jSONObjectA.put("jg_extras", string2);
                    }
                } catch (Throwable th) {
                    cn.jiguang.r.f.i("JWakedHelper", "save waked extras error:" + th.getMessage());
                }
                return a(context, jSONObjectA);
            }
            str = "server set do not report waked data,give up save";
        }
        cn.jiguang.r.f.i("JWakedHelper", str);
        return false;
    }

    private static JSONObject a(String str, int i2, boolean z) {
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("wake_type", i2);
            jSONObject.put("package", str);
            jSONObject.put("app_alive", z);
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakedHelper", "packageWakedJson error:" + th.getMessage());
            return null;
        }
    }

    private static void a(Context context, int i2) {
        if (context == null) {
            cn.jiguang.r.f.i("JWakedHelper", "context is null,can not notify waked");
            return;
        }
        WakedResultReceiver wakedResultReceiverC = c(context);
        b = wakedResultReceiverC;
        if (wakedResultReceiverC == null) {
            cn.jiguang.r.f.i("JWakedHelper", "waked receiver is null");
            return;
        }
        HashMap map = new HashMap(2);
        map.put("1", context);
        map.put(WakedResultReceiver.WAKE_TYPE_KEY, Integer.valueOf(i2));
        b.onWakeMap(map);
    }

    public static void a(final Context context, final Bundle bundle, final int i2) {
        try {
            cn.jiguang.r.f.c("JWakedHelper", "executeWakedAction.");
            a(context, i2);
            cn.jiguang.v.b.a(new cn.jiguang.aq.b() { // from class: cn.jiguang.p.f.1
                @Override // cn.jiguang.aq.b
                public void a() {
                    if (f.c(context, bundle, i2)) {
                        e.a().a(context);
                    }
                }
            });
            m.a(context);
            cn.jiguang.g.a.a(context, 2);
        } catch (Throwable th) {
            cn.jiguang.r.f.c("JWakedHelper", "executeWakedAction failed:" + th.getLocalizedMessage());
        }
    }

    public static void a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("di", str);
            synchronized ("di.json") {
                try {
                    JSONObject jSONObjectA = j.a("di.json");
                    if (jSONObjectA == null) {
                        jSONObjectA = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(jSONObject);
                    jSONObjectA.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONArrayOptJSONArray);
                    j.a("di.json", jSONObjectA);
                    cn.jiguang.r.f.c("JWakedHelper", "save di is: " + str + ", success!");
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("JWakedHelper", "saveDId failed:" + th2.getMessage());
        }
    }

    private static boolean a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            jSONObject.put("itime", cn.jiguang.d.b.b(context));
            jSONObject.put("type", "aat3");
            synchronized ("waked_cache_v2.json") {
                try {
                    JSONObject jSONObjectA = j.a("waked_cache_v2.json");
                    if (jSONObjectA == null) {
                        jSONObjectA = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(jSONObject);
                    jSONObjectA.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONArrayOptJSONArray);
                    j.a("waked_cache_v2.json", jSONObjectA);
                    cn.jiguang.r.f.c("JWakedHelper", "save waked data : " + jSONObjectA.toString());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("JWakedHelper", "saveWakedData failed:" + th2.getMessage());
            return false;
        }
    }
}
