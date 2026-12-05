package cn.jiguang.p;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.ar.j;
import cn.jiguang.ar.w;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static final Object a = new Object();
    private static HashMap<String, cn.jiguang.n.c> b;

    public static Bundle a(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, map.get(str));
        }
        return bundle;
    }

    public static String b(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        for (String str : map.keySet()) {
            builder.appendQueryParameter(str, map.get(str));
        }
        return builder.toString();
    }

    private static List<String> c(cn.jiguang.n.a aVar, List<String> list) {
        return a(aVar.p, list);
    }

    public static cn.jiguang.n.c a(Context context, String str) {
        try {
            return new cn.jiguang.n.c(str, "", context.getPackageManager().getApplicationInfo(str, 0).targetSdkVersion);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakeHelper", "getWakeTarget throwable:" + th.getMessage());
            return null;
        }
    }

    private static List<String> b(cn.jiguang.n.a aVar, List<String> list) {
        if (TextUtils.isEmpty(aVar.n) || aVar.n.equals("disable")) {
            return list;
        }
        List<String> list2 = aVar.o;
        String str = aVar.n;
        str.hashCode();
        if (str.equals("exclude")) {
            return a(list2, list);
        }
        return !str.equals("include") ? list : b(list2, list);
    }

    public static void c(Context context) {
        j.d("wake_cache_v2.json");
    }

    public static HashMap<String, cn.jiguang.n.c> a(Context context) {
        cn.jiguang.n.c cVarA;
        try {
            HashMap<String, cn.jiguang.n.c> map = new HashMap<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.DaemonService");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() != 0) {
                for (int i2 = 0; i2 < listQueryIntentServices.size(); i2++) {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(i2).serviceInfo;
                    String str = serviceInfo.name;
                    String str2 = serviceInfo.packageName;
                    if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && serviceInfo.exported && serviceInfo.enabled && !context.getPackageName().equals(str2) && (cVarA = a.a(context, packageManager, str2, str)) != null) {
                        cn.jiguang.r.f.c("JWakeHelper", "wakeTarget:" + cVarA.toString());
                        map.put(cVarA.a, cVarA);
                    }
                }
                return map;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakeHelper", "getWakeTargetMap throwable:" + th.getMessage());
            return null;
        }
    }

    private static List<String> b(List<String> list, List<String> list2) {
        return a(list, list2, true);
    }

    public static HashMap<String, cn.jiguang.n.c> a(Context context, HashMap<String, cn.jiguang.n.c> map) {
        try {
            HashMap<String, cn.jiguang.n.c> map2 = b;
            if (map2 != null && !map2.isEmpty()) {
                return b;
            }
            HashMap<String, cn.jiguang.n.c> map3 = new HashMap<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.PushService");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() != 0) {
                for (int i2 = 0; i2 < listQueryIntentServices.size(); i2++) {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(i2).serviceInfo;
                    String str = serviceInfo.name;
                    String str2 = serviceInfo.packageName;
                    if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && ((map == null || !map.containsKey(str2)) && !context.getPackageName().equals(str2))) {
                        int iCheckPermission = packageManager.checkPermission(str2 + ".permission.JPUSH_MESSAGE", str2);
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str2, 128);
                        if (applicationInfo != null && applicationInfo.metaData != null) {
                            String strA = cn.jiguang.q.a.a(context);
                            if (iCheckPermission == 0 && !TextUtils.isEmpty(strA) && strA.length() == 24 && !context.getPackageName().equals(applicationInfo.packageName)) {
                                cn.jiguang.n.c cVar = new cn.jiguang.n.c(str2, "", applicationInfo.targetSdkVersion);
                                cVar.d = str2 + ".DownloadProvider";
                                map3.put(cVar.a, cVar);
                            }
                        }
                    }
                }
                b = map3;
                cn.jiguang.r.f.c("JWakeHelper", "getWakeAppListWithoutDService:" + map3.toString());
                return map3;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakeHelper", "getWakeAppListWithoutDService throwable:" + th.getMessage());
            return null;
        }
    }

    public static JSONArray b(Context context) {
        JSONObject jSONObjectA;
        synchronized (a) {
            jSONObjectA = j.a("wake_cache_v2.json");
        }
        if (jSONObjectA == null) {
            jSONObjectA = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            return a(context, jSONArrayOptJSONArray);
        }
        cn.jiguang.r.f.c("JWakeHelper", "no save data");
        return null;
    }

    public static List<String> a(cn.jiguang.n.a aVar, List<String> list) {
        return aVar == null ? list : c(aVar, b(aVar, list));
    }

    private static List<String> a(List<String> list, List<String> list2) {
        return a(list, list2, false);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private static java.util.List<java.lang.String> a(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    private static JSONArray a(Context context, JSONArray jSONArray) {
        String str;
        HashMap map;
        int i2;
        Map map2;
        HashMap map3;
        String str2 = "JWakeHelper";
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    HashMap map4 = new HashMap();
                    int i3 = 0;
                    while (i3 < jSONArray.length()) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i3);
                        String strOptString = jSONObject.optString("type");
                        if ("aa3".equals(strOptString)) {
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("target");
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                break;
                            }
                            long jOptLong = jSONObject.optLong("itime");
                            Iterator it = map4.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    map = map4;
                                    i2 = i3;
                                    map2 = null;
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                long jLongValue = ((Long) entry.getKey()).longValue();
                                i2 = i3;
                                map = map4;
                                if (w.a(jOptLong * 1000, jLongValue * 1000)) {
                                    map2 = (Map) entry.getValue();
                                    jOptLong = jLongValue;
                                    break;
                                }
                                i3 = i2;
                                map4 = map;
                            }
                            if (map2 == null) {
                                map2 = new HashMap();
                            }
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                                JSONArray jSONArray2 = jSONObjectOptJSONObject.getJSONArray("data");
                                if (jSONArray2 != null && jSONArray2.length() > 0) {
                                    String strOptString2 = jSONObjectOptJSONObject.optString("package");
                                    int i5 = 0;
                                    while (i5 < jSONArray2.length()) {
                                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i5);
                                        if (jSONObject2 != null) {
                                            int i6 = jSONObject2.getInt("wake_type");
                                            int i7 = jSONObject2.getInt("wake_status");
                                            if (map2.containsKey(strOptString2)) {
                                                Map map5 = (Map) map2.get(strOptString2);
                                                if (map5.containsKey(Integer.valueOf(i6))) {
                                                    Map map6 = (Map) map5.get(Integer.valueOf(i6));
                                                    if (map6.containsKey(Integer.valueOf(i7))) {
                                                        map6.put(Integer.valueOf(i7), Integer.valueOf(((Integer) map6.get(Integer.valueOf(i7))).intValue() + 1));
                                                    } else {
                                                        map6.put(Integer.valueOf(i7), 1);
                                                    }
                                                    map5.put(Integer.valueOf(i6), map6);
                                                } else {
                                                    jSONArray2 = jSONArray2;
                                                    HashMap map7 = new HashMap();
                                                    map7.put(Integer.valueOf(i7), 1);
                                                    map5.put(Integer.valueOf(i6), map7);
                                                }
                                                map2.put(strOptString2, map5);
                                            } else {
                                                jSONArray2 = jSONArray2;
                                                HashMap map8 = new HashMap();
                                                map8.put(Integer.valueOf(i7), 1);
                                                HashMap map9 = new HashMap();
                                                map9.put(Integer.valueOf(i6), map8);
                                                map2.put(strOptString2, map9);
                                            }
                                        } else {
                                            jSONArray2 = jSONArray2;
                                        }
                                        i5++;
                                        jSONArray2 = jSONArray2;
                                    }
                                }
                            }
                            map3 = map;
                            map3.put(Long.valueOf(jOptLong), map2);
                        } else {
                            cn.jiguang.r.f.i("JWakeHelper", "unkown type :" + strOptString);
                            map3 = map4;
                            i2 = i3;
                        }
                        i3 = i2 + 1;
                        map4 = map3;
                    }
                    HashMap map10 = map4;
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it2 = map10.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        JSONArray jSONArray4 = new JSONArray();
                        Iterator it3 = ((Map) entry2.getValue()).entrySet().iterator();
                        while (it3.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it3.next();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put(TtmlNode.TAG_P, entry3.getKey());
                            JSONArray jSONArray5 = new JSONArray();
                            Iterator it4 = ((Map) entry3.getValue()).entrySet().iterator();
                            while (it4.hasNext()) {
                                Map.Entry entry4 = (Map.Entry) it4.next();
                                Integer num = (Integer) entry4.getKey();
                                Map map11 = (Map) entry4.getValue();
                                Iterator it5 = it2;
                                int iIntValue = map11.containsKey(1) ? ((Integer) map11.get(1)).intValue() : 0;
                                Iterator it6 = it3;
                                int iIntValue2 = map11.containsKey(101) ? ((Integer) map11.get(101)).intValue() : 0;
                                Iterator it7 = it4;
                                int iIntValue3 = map11.containsKey(102) ? ((Integer) map11.get(102)).intValue() : 0;
                                str = str2;
                                try {
                                    int iIntValue4 = map11.containsKey(103) ? ((Integer) map11.get(103)).intValue() : 0;
                                    jSONArray5.put(num + "_" + (iIntValue + iIntValue2 + iIntValue3 + iIntValue4) + "_" + iIntValue + "_" + iIntValue2 + "_" + iIntValue3 + "_" + iIntValue4);
                                    it2 = it5;
                                    it3 = it6;
                                    it4 = it7;
                                    str2 = str;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            }
                            jSONObject3.put("d", jSONArray5);
                            jSONArray4.put(jSONObject3);
                            it2 = it2;
                            it3 = it3;
                            str2 = str2;
                        }
                        String str3 = str2;
                        Iterator it8 = it2;
                        if (jSONArray4.length() > 0) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("t", jSONArray4);
                            jSONObject4.put("itime", ((Long) entry2.getKey()).longValue());
                            jSONObject4.put("type", "aa3");
                            jSONArray3.put(jSONObject4);
                        }
                        it2 = it8;
                        str2 = str3;
                    }
                    str = str2;
                    return jSONArray3.length() > 0 ? jSONArray3 : jSONArray;
                }
            } catch (Throwable th2) {
                th = th2;
                str = str2;
            }
            cn.jiguang.r.f.j(str, "merge wake json failed:" + th.getMessage());
            return null;
        }
        return jSONArray;
    }

    private static JSONObject a(List<cn.jiguang.n.b> list) {
        if (list == null || list.size() == 0) {
            cn.jiguang.r.f.c("JWakeHelper", "wakeUpResult is empty, no need report");
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (cn.jiguang.n.b bVar : list) {
            try {
                HashMap<Integer, Integer> map = bVar.b;
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("package", bVar.a);
                    JSONArray jSONArray2 = new JSONArray();
                    HashMap<Integer, Integer> map2 = bVar.b;
                    for (Integer num : map2.keySet()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("wake_type", num);
                        jSONObject2.put("wake_status", map2.get(num));
                        jSONArray2.put(jSONObject2);
                    }
                    jSONObject.put("data", jSONArray2);
                    jSONArray.put(jSONObject);
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.l("JWakeHelper", "formatReportData:" + th);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("target", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject3;
    }

    public static void a(Context context, cn.jiguang.n.a aVar, List<cn.jiguang.n.b> list) {
        if (!aVar.w) {
            cn.jiguang.r.f.i("JWakeHelper", "server set do not report wake data,give up save");
            return;
        }
        JSONObject jSONObjectA = a(list);
        cn.jiguang.r.f.c("JWakeHelper", "wake json:" + jSONObjectA);
        a(context, jSONObjectA);
    }

    private static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("itime", cn.jiguang.d.b.b(context));
            jSONObject.put("type", "aa3");
            synchronized (a) {
                try {
                    JSONObject jSONObjectA = j.a("wake_cache_v2.json");
                    if (jSONObjectA == null) {
                        jSONObjectA = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(jSONObject);
                    jSONObjectA.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONArrayOptJSONArray);
                    j.a("wake_cache_v2.json", jSONObjectA);
                    cn.jiguang.r.f.c("JWakeHelper", "save wake data : " + jSONObjectA.toString());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("JWakeHelper", "saveWakeData failed:" + th2.getMessage());
        }
    }
}
