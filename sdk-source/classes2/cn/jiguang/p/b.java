package cn.jiguang.p;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.internal.AssetHelper;
import cn.jiguang.ar.j;
import cn.jiguang.ar.k;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import com.azure.core.http.ContentType;
import com.azure.core.util.AuthorizationChallengeHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    public static String a = "";
    private static final String b;
    private static final String c;
    private static LinkedList<String> d;

    static {
        String strB = k.b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 106, 124, 100, 67, 69, 107, 38, 124, 97, 69, 83, 113, 38, 117, 127, 31, 86, 43, 39, 119, 97, 64, 65, 110, 105, 125, 116, 31, 83, 109, 105, 98, 100, 67});
        b = strB;
        String strB2 = k.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 123, 98, 99, 98, 85, 82, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 2, 15, 120, 120, 102, 112, 71, 65, 114, 109, 57, 98, 68, 65, 109, 125, 101});
        c = strB2;
        LinkedList<String> linkedList = new LinkedList<>();
        d = linkedList;
        linkedList.clear();
        d.add(strB);
        d.add(strB2);
    }

    private static long a(long j2) {
        Date date = new Date();
        Date date2 = new Date(j2);
        date.setHours(date2.getHours());
        date.setMinutes(date2.getMinutes());
        date.setSeconds(date2.getSeconds());
        return (date.getTime() / 1000) * 1000;
    }

    public static cn.jiguang.n.a b(Context context) {
        cn.jiguang.n.a aVarA = null;
        try {
            String strE = j.e("bwc.catch");
            if (strE != null) {
                aVarA = a(context, new JSONObject(w.a(strE)));
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakeConfigHelper", "read config json from cache failed !! error:" + th);
        }
        return aVarA == null ? new cn.jiguang.n.a() : aVarA;
    }

    public static cn.jiguang.n.a a(Context context, JSONObject jSONObject) {
        String str;
        String str2 = "enable";
        String str3 = "disable";
        cn.jiguang.n.a aVar = new cn.jiguang.n.a();
        if (jSONObject == null) {
            return aVar;
        }
        try {
            int iOptInt = jSONObject.optInt("app_wakeup_stat", -1);
            if (iOptInt < 0) {
                return aVar;
            }
            int iOptInt2 = jSONObject.optInt("app_wakeup_threshold", -1) * 1000;
            if (iOptInt2 > 0) {
                aVar.f224g = iOptInt2;
            }
            int iOptInt3 = jSONObject.optInt("app_get_threshold", -1) * 1000;
            if (iOptInt3 > 0) {
                aVar.l = iOptInt3;
            }
            int iOptInt4 = jSONObject.optInt("app_report_threshold", -1) * 1000;
            if (iOptInt4 > 0) {
                long j2 = iOptInt4;
                aVar.m = j2;
                cn.jiguang.h.b.b(context, "JWakeReport", j2);
            }
            int iOptInt5 = jSONObject.optInt("app_account_wakeup_threshold", -1) * 1000;
            if (iOptInt5 > 0) {
                aVar.q = iOptInt5;
            }
            int iOptInt6 = jSONObject.optInt("app_activity_wakeup_threshold", -1) * 1000;
            if (iOptInt6 > 0) {
                aVar.s = iOptInt6;
            }
            int iOptInt7 = jSONObject.optInt("app_dactivity_wakeup_threshold", -1) * 1000;
            if (iOptInt7 > 0) {
                aVar.r = iOptInt7;
            }
            int iOptInt8 = jSONObject.optInt("app_service_wakeup_threshold", -1) * 1000;
            if (iOptInt8 > 0) {
                aVar.t = iOptInt8;
            }
            int iOptInt9 = jSONObject.optInt("app_provider_wakeup_threshold", -1) * 1000;
            if (iOptInt9 > 0) {
                aVar.u = iOptInt9;
            }
            int iOptInt10 = jSONObject.optInt("app_instrument_wakeup_threshold", -1) * 1000;
            if (iOptInt10 > 0) {
                aVar.v = iOptInt10;
            }
            if (iOptInt == 0 || iOptInt == 1) {
                aVar.c = true;
            } else if (iOptInt == 2) {
                aVar.c = false;
            } else {
                cn.jiguang.r.f.i("JWakeConfigHelper", "parseWakeConfigJson error: " + jSONObject.optString("errmsg"));
            }
            int iOptInt11 = jSONObject.optInt("app_wakeup_disable", -1);
            if (iOptInt11 == 0) {
                aVar.d = true;
            } else if (iOptInt11 == 1) {
                aVar.d = false;
            } else if (iOptInt11 == 2) {
                aVar.d = true;
            }
            aVar.e = jSONObject.optInt("app_ignore_local", 0) == 1;
            aVar.f227j = jSONObject.optInt("app_wakeup_api_type", 0);
            aVar.f = jSONObject.optInt("app_wakeup_count", 5);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("app_wakeup_time");
            if (jSONArrayOptJSONArray != null) {
                if (jSONArrayOptJSONArray.length() > 0) {
                    aVar.f226i = false;
                    aVar.f225h = false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = 0;
                String str4 = "";
                long j3 = 0;
                while (i2 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                    long j4 = jCurrentTimeMillis;
                    long jA = a(jSONObjectOptJSONObject.optLong(TtmlNode.START));
                    String str5 = str2;
                    long jA2 = a(jSONObjectOptJSONObject.optLong(TtmlNode.END));
                    if (jA != 0 && jA2 != 0 && jA >= j3 && j4 >= jA && j4 < jA2) {
                        aVar.f226i = false;
                        int iOptInt12 = jSONObjectOptJSONObject.optInt("max_count");
                        String str6 = jA + "" + jA2;
                        int iJ = cn.jiguang.h.b.j(context, str6);
                        if (iOptInt12 == 0 || iJ < iOptInt12) {
                            aVar.f225h = true;
                        } else {
                            aVar.f225h = false;
                        }
                        str4 = str6;
                        int iOptInt13 = jSONObjectOptJSONObject.optInt("interval", -1) * 1000;
                        if (iOptInt13 > 0) {
                            aVar.f224g = iOptInt13;
                        }
                        cn.jiguang.r.f.c("JWakeConfigHelper", "wakeTimeEnable:" + aVar.f225h + ",at starttime:" + jSONObjectOptJSONObject.optLong(TtmlNode.START) + "and endtime:" + jSONObjectOptJSONObject.optLong(TtmlNode.END) + ",wakeInterval=" + iOptInt13);
                        StringBuilder sb = new StringBuilder();
                        sb.append("wakeTimeEnable:");
                        sb.append(aVar.f225h);
                        sb.append(",current wakeCount:");
                        sb.append(iJ);
                        sb.append("and Max wake count:");
                        sb.append(iOptInt12);
                        cn.jiguang.r.f.c("JWakeConfigHelper", sb.toString());
                        j3 = jA;
                    }
                    i2++;
                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                    str2 = str5;
                    jCurrentTimeMillis = j4;
                }
                str = str2;
                if (!u.a(str4)) {
                    cn.jiguang.h.b.i(context, str4);
                }
            } else {
                str = "enable";
            }
            aVar.y = jSONObject.optInt("app_unsupported_wakeup_type", 0);
            cn.jiguang.r.f.c("JWakeConfigHelper", "wakeTimeEnable:" + aVar.f225h + ", app unsupported_wakeup_type: " + aVar.y);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("app_wakeup_list");
            if (jSONArrayOptJSONArray2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                TreeMap treeMap = new TreeMap(new Comparator<Integer>() { // from class: cn.jiguang.p.b.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(Integer num, Integer num2) {
                        return num.intValue() - num2.intValue();
                    }
                });
                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                    cn.jiguang.n.d dVar = new cn.jiguang.n.d();
                    dVar.b = jSONObjectOptJSONObject2.optString("pkg_name");
                    dVar.a = jSONObjectOptJSONObject2.optInt("be_waked_type");
                    dVar.c = jSONObjectOptJSONObject2.optInt("priority", 10);
                    dVar.f236i = jSONObjectOptJSONObject2.optInt("delay_time");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("extra_cfg");
                    if (jSONObjectOptJSONObject3 != null) {
                        dVar.e = jSONObjectOptJSONObject3.optString("authen_type");
                        String strOptString = jSONObjectOptJSONObject3.optString("activity_uri");
                        dVar.d = jSONObjectOptJSONObject3.optBoolean("force_wake", false);
                        if (!u.a(strOptString)) {
                            dVar.f = strOptString;
                        }
                        String strOptString2 = jSONObjectOptJSONObject3.optString("service_name");
                        if (!u.a(strOptString2)) {
                            dVar.f237j = strOptString2;
                        }
                        String strOptString3 = jSONObjectOptJSONObject3.optString("provider_auth");
                        if (!u.a(strOptString3)) {
                            dVar.f238k = strOptString3;
                        }
                        String strOptString4 = jSONObjectOptJSONObject3.optString("instrument_name");
                        if (!u.a(strOptString4)) {
                            dVar.l = strOptString4;
                        }
                        String strOptString5 = jSONObjectOptJSONObject3.optString("check_alive_provider");
                        if (!u.a(strOptString5)) {
                            dVar.f234g = strOptString5;
                        }
                        String strOptString6 = jSONObjectOptJSONObject3.optString("u_extra");
                        if (!u.a(strOptString6)) {
                            dVar.f235h = strOptString6;
                        }
                    }
                    ArrayList arrayList = (ArrayList) treeMap.get(Integer.valueOf(dVar.c));
                    if (arrayList == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(dVar);
                        treeMap.put(Integer.valueOf(dVar.c), arrayList2);
                    } else {
                        arrayList.add(dVar);
                    }
                }
                Iterator it = treeMap.keySet().iterator();
                while (it.hasNext()) {
                    ArrayList<cn.jiguang.n.d> arrayList3 = (ArrayList) treeMap.get((Integer) it.next());
                    Collections.shuffle(arrayList3);
                    for (cn.jiguang.n.d dVar2 : arrayList3) {
                        linkedHashMap.put(dVar2.b, dVar2);
                    }
                }
                aVar.f228k = linkedHashMap;
            }
            String str7 = str;
            aVar.a = !"disable".equals(jSONObject.optString("app_wakeup_config", str7));
            aVar.b = !"disable".equals(jSONObject.optString("app_wakeuped_config", str7));
            String strOptString7 = jSONObject.optString("app_package_config", "disable");
            if (!strOptString7.isEmpty()) {
                str3 = strOptString7;
            }
            aVar.n = str3;
            aVar.o = a(jSONObject, "app_package_list");
            aVar.p = a(jSONObject, "app_blacklist");
            aVar.w = jSONObject.optInt("app_wakeup_report_enable", 0) == 1;
            aVar.x = jSONObject.optInt("app_bewakeup_report_enable", 0) == 1;
            aVar.z = a(jSONObject, "app_blacklist_third_package");
        } catch (JSONException e) {
            cn.jiguang.r.f.i("JWakeConfigHelper", "parseWakeConfig exception:" + e.toString());
        }
        return aVar;
    }

    private static String a(byte[] bArr) {
        return u.d(bArr);
    }

    private static List<String> a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            arrayList.add(jSONArrayOptJSONArray.get(i2).toString());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    public static JSONObject a(Context context) {
        long j2;
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            if (!cn.jiguang.d.b.a(context)) {
                cn.jiguang.r.f.i("JWakeConfigHelper", "request wakeConfig failed because is not validRegistered");
                return null;
            }
            String strA = cn.jiguang.q.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.r.f.i("JWakeConfigHelper", "request wakeConfig failed because can't get appKey");
                return null;
            }
            long jF = cn.jiguang.d.a.f(context);
            if (jF == 0) {
                cn.jiguang.r.f.i("JWakeConfigHelper", "request wakeConfig failed because can't get uid");
                return null;
            }
            String strJ = cn.jiguang.d.a.j(context);
            if (TextUtils.isEmpty(strJ)) {
                cn.jiguang.r.f.i("JWakeConfigHelper", "request wakeConfig failed because need register first");
                return null;
            }
            u.a(context, d);
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                String next = it.next();
                cn.jiguang.n.a aVarB = b(context);
                String str = String.format(Locale.ENGLISH, Build.VERSION.RELEASE, new Object[0]);
                String strA2 = cn.jiguang.c.b.a(context);
                String str2 = cn.jiguang.a.a.c;
                String strB = cn.jiguang.z.c.a().b(0);
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> it2 = it;
                jSONObject3.put("appkey", strA);
                jSONObject3.put("uid", jF);
                String strB2 = cn.jiguang.i.c.a().b(context);
                if (!TextUtils.isEmpty(strB2)) {
                    jSONObject3.put("manufacturer", strB2);
                }
                String strA3 = cn.jiguang.i.c.a().a(context);
                if (!TextUtils.isEmpty(strA3)) {
                    jSONObject3.put("model", strA3);
                }
                String strC = cn.jiguang.i.c.a().c(context);
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject3.put("rom", strC);
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject3.put("android_ver", str);
                }
                if (!TextUtils.isEmpty(strA2)) {
                    jSONObject3.put("app_ver", strA2);
                }
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject3.put("jcore_ver", str2);
                }
                if (!TextUtils.isEmpty(strB)) {
                    jSONObject3.put("jpush_ver", strB);
                }
                jSONObject3.put("version", 1);
                Bundle bundleZ = cn.jiguang.f.b.z();
                if (bundleZ != null) {
                    try {
                        if (bundleZ.getDouble("lat", 200.0d) != 200.0d) {
                            jSONObject = new JSONObject();
                            j2 = jF;
                            try {
                                jSONObject.put("lat", bundleZ.getDouble("lat", 200.0d));
                                jSONObject.put("lng", bundleZ.getDouble("lot", 200.0d));
                            } catch (Throwable unused) {
                            }
                        } else {
                            j2 = jF;
                            jSONObject = null;
                        }
                    } catch (Throwable unused2) {
                    }
                } else {
                    j2 = jF;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject3.put("loc_info", jSONObject);
                }
                List<String> listF = cn.jiguang.f.b.f(10);
                if (listF != null) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> it3 = listF.iterator();
                    while (it3.hasNext()) {
                        jSONArray.put(it3.next());
                    }
                    jSONObject3.put("wifi_info", jSONArray);
                }
                jSONObject3.put("apitype", aVarB.f227j);
                if (aVarB.f227j == 0) {
                    JSONArray jSONArray2 = new JSONArray();
                    HashMap<String, cn.jiguang.n.c> mapA = cn.jiguang.f.b.d(2100) ? c.a(context, (HashMap<String, cn.jiguang.n.c>) null) : null;
                    if (mapA != null) {
                        Set<String> setKeySet = mapA.keySet();
                        if (mapA.size() > 10) {
                            ArrayList arrayList = new ArrayList(setKeySet);
                            Collections.shuffle(arrayList);
                            setKeySet = new HashSet<>(arrayList);
                        }
                        Iterator<String> it4 = setKeySet.iterator();
                        for (int i2 = 0; it4.hasNext() && i2 < 10; i2++) {
                            jSONArray2.put(it4.next());
                        }
                    }
                    jSONObject3.put("pkglist", jSONArray2);
                }
                cn.jiguang.r.f.c("JWakeConfigHelper", "url:" + next + ", param json:" + jSONObject3.toString());
                String strA4 = a(jSONObject3.toString().getBytes("UTF-8"));
                String strB3 = cn.jiguang.d.a.b(jSONObject3.toString());
                cn.jiguang.r.f.c("JWakeConfigHelper", " request data after encrypt:" + strB3);
                if (TextUtils.isEmpty(strB3)) {
                    return null;
                }
                String strF = u.f(strJ);
                StringBuilder sb = new StringBuilder();
                long j3 = j2;
                sb.append(j3);
                sb.append(strF);
                sb.append(strA4);
                String strF2 = u.f(sb.toString());
                if (TextUtils.isEmpty(strF2)) {
                    return null;
                }
                String strEncodeToString = Base64.encodeToString((j3 + ":" + strF2).getBytes(), 10);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    return null;
                }
                HttpRequest httpRequest = new HttpRequest(next);
                httpRequest.setRequestProperty("Content-Type", AssetHelper.DEFAULT_MIME_TYPE);
                httpRequest.setRequestProperty("Accept", ContentType.APPLICATION_JSON);
                httpRequest.setRequestProperty("X-Http-Platform", "android");
                String str3 = strA;
                httpRequest.setRequestProperty("X-Http-Appkey", str3);
                httpRequest.setRequestProperty("X-Http-Type", "B");
                httpRequest.setRequestProperty(AuthorizationChallengeHandler.AUTHORIZATION, "Basic " + strEncodeToString);
                httpRequest.setRequestProperty("Charset", "UTF-8");
                httpRequest.setBody(strB3);
                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpResponseHttpPost.getResponseCode();
                String responseBody = httpResponseHttpPost.getResponseBody();
                cn.jiguang.r.f.c("JWakeConfigHelper", "responseBody:" + responseBody);
                if (200 == responseCode && !TextUtils.isEmpty(responseBody)) {
                    String strC2 = cn.jiguang.d.a.c(responseBody);
                    if (!TextUtils.isEmpty(strC2)) {
                        cn.jiguang.r.f.c("JWakeConfigHelper", "responseBody after decrypt:" + strC2);
                        cn.jiguang.h.b.b(context, "JWakeConfigHelper");
                        return new JSONObject(strC2);
                    }
                }
                strA = str3;
                jF = j3;
                it = it2;
                jSONObject2 = null;
            }
            return jSONObject2;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakeConfigHelper", "request wakeConfig exception:" + th.getMessage());
            return null;
        }
    }

    public static void a(Context context, String str) {
        if (str != null) {
            cn.jiguang.r.f.c("JWakeConfigHelper", "write wakeConfigJson:" + str);
            j.a("bwc.catch", str);
        }
    }

    public static void a(LinkedList<String> linkedList) {
        if (!cn.jiguang.h.c.a.a || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        cn.jiguang.r.f.c("JWakeConfigHelper", "setTestUrls use wake url :" + linkedList);
        d.clear();
        d.addAll(linkedList);
    }
}
