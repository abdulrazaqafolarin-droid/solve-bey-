package cn.jiguang.commons.a;

import android.text.TextUtils;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gr {
    private static final byte[] d = {111, 115, 101, 121, 78, 106, 124, 119, 125, 92, 69, 125, 88, 119, 114, 91, 65, 126, 109, 101};
    public static int a = 1;
    public static int b = 2;
    public static int c = 2;
    private static volatile List<n> e = null;
    private static volatile List<n> f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static List<n> f159g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static List<n> f160h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final FilenameFilter f161i = new gs();

    private static n a(JSONObject jSONObject) {
        try {
            n nVar = new n();
            nVar.a = jSONObject.optString("name", "");
            nVar.b = jSONObject.optString("pkg", "");
            nVar.c = jSONObject.optString("vn", "");
            nVar.d = jSONObject.optInt("vc", 0);
            nVar.e = jSONObject.optInt("it", 0);
            nVar.f = jSONObject.optInt("ts", 0);
            nVar.f180j = jSONObject.optLong("fit", 0L);
            nVar.f181k = jSONObject.optLong("lut", 0L);
            nVar.f177g = jSONObject.optString("sm", "");
            nVar.f178h = jSONObject.optString("ss", "");
            nVar.f179i = jSONObject.optString("sa", "");
            return nVar;
        } catch (Throwable th) {
            di.b("AppUtils", "parse app info from json failed: " + th.getMessage(), th);
            return null;
        }
    }

    public static void b(String str) {
        try {
            e = null;
            f = null;
            ic.a.a(str);
            di.a("AppUtils", "cache cleared:key=" + str);
        } catch (Throwable th) {
            di.b("AppUtils", "clear cache err:key=" + str + "," + th.getMessage(), th);
        }
    }

    private static List<n> c(String str) {
        try {
            String strB = he.b(str);
            if (TextUtils.isEmpty(strB)) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(strB);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                n nVar = new n();
                nVar.b = jSONObject.optString("pkg", "");
                nVar.a = jSONObject.optString("name", "");
                nVar.c = jSONObject.optString("vn", "");
                nVar.d = jSONObject.optInt("vc", 0);
                nVar.e = jSONObject.optInt("it", 0);
                nVar.f = jSONObject.optInt("ts", 0);
                nVar.f180j = jSONObject.optLong("fit", 0L);
                nVar.f181k = jSONObject.optLong("lut", 0L);
                nVar.f177g = jSONObject.optString("sm", "");
                nVar.f178h = jSONObject.optString("ss", "");
                nVar.f179i = jSONObject.optString("sa", "");
                arrayList.add(nVar);
            }
            return arrayList;
        } catch (Throwable unused) {
            return Collections.emptyList();
        }
    }

    public static List<n> a() {
        try {
            List<n> list = f159g;
            if (list != null && list.size() > 0) {
                return f159g;
            }
            List<n> listA = a(he.b(e.f122i));
            f159g = listA;
            return listA;
        } catch (Throwable unused) {
            return Collections.emptyList();
        }
    }

    public static List<n> a(int i2) {
        if (1100 == i2) {
            if (e == null || e.size() <= 0) {
                e = c(e.f120g);
            }
            return e;
        }
        if (1110 != i2) {
            return null;
        }
        if (f == null || f.size() <= 0) {
            f = c(e.f123j);
        }
        return f;
    }

    public static List<n> a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return Collections.emptyList();
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    n nVarA = a(jSONArray.getJSONObject(i2));
                    if (nVarA != null) {
                        arrayList.add(nVarA);
                    }
                } catch (Throwable th) {
                    di.b("AppUtils", "parse app info failed at index " + i2 + ": " + th.getMessage(), th);
                }
            }
            di.a("AppUtils", "parsed app list: " + arrayList.size() + " items");
            return arrayList;
        } catch (Throwable th2) {
            di.b("AppUtils", "json parse failed: " + th2.getMessage(), th2);
            return a();
        }
    }
}
