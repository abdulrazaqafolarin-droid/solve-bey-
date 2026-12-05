package cn.jiguang.q;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultLoadControl;
import cn.jiguang.ar.t;
import cn.jiguang.dy.JDynamicLoadBase;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class l {

    public static class a {
        private static final Map<String, d> a;

        /* JADX INFO: renamed from: cn.jiguang.q.l$a$a, reason: collision with other inner class name */
        public static class C0024a implements d {
            private C0024a() {
            }

            @Override // cn.jiguang.q.l.a.d
            public Integer a() {
                return cn.jiguang.m.a.b();
            }

            @Override // cn.jiguang.q.l.a.d
            public void a(Context context, JSONObject jSONObject) {
                cn.jiguang.m.a.b(context);
            }
        }

        public static class b implements d {
            private b() {
            }

            @Override // cn.jiguang.q.l.a.d
            public Integer a() {
                return h.c();
            }

            @Override // cn.jiguang.q.l.a.d
            public void a(Context context, JSONObject jSONObject) {
                h.b(context);
            }
        }

        public static class c implements d {
            private c() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Integer] */
            @Override // cn.jiguang.q.l.a.d
            public Integer a() {
                String protocolVersion = "ConfigHandlerManager";
                try {
                    if (!cn.jiguang.a.a.b()) {
                        cn.jiguang.r.f.c("ConfigHandlerManager", "getProtocolVersion - DY not supported");
                        return null;
                    }
                    try {
                        protocolVersion = JDynamicLoadBase.getInstance().getProtocolVersion();
                        return protocolVersion;
                    } catch (Throwable th) {
                        cn.jiguang.r.f.l("ConfigHandlerManager", "getProtocolVersion failed - DY supported but error: " + th.getMessage());
                        return null;
                    }
                } catch (Throwable th2) {
                    cn.jiguang.r.f.l(protocolVersion, "getProtocolVersion failed - check DY support error: " + th2.getMessage());
                    return null;
                }
            }

            @Override // cn.jiguang.q.l.a.d
            public void a(final Context context, JSONObject jSONObject) {
                try {
                    if (context == null || jSONObject == null) {
                        cn.jiguang.r.f.i("ConfigHandlerManager", "updateImmediately failed: context or config is null");
                        return;
                    }
                    if (!jSONObject.has("dy_id")) {
                        cn.jiguang.r.f.i("ConfigHandlerManager", "updateImmediately failed: dy_id not found in config");
                        return;
                    }
                    final int iOptInt = jSONObject.optInt("dy_id");
                    cn.jiguang.r.f.c("ConfigHandlerManager", "Processing dy config with dy_id: " + iOptInt);
                    if (cn.jiguang.a.a.b()) {
                        cn.jiguang.v.b.d(new cn.jiguang.aq.b() { // from class: cn.jiguang.q.l.a.c.1
                            @Override // cn.jiguang.aq.b
                            public void a() {
                                try {
                                    JDynamicLoadBase.getInstance().updateImmediately(context, iOptInt, "");
                                    cn.jiguang.r.f.c("ConfigHandlerManager", "Successfully updated dy config for dy_id: " + iOptInt);
                                } catch (Throwable th) {
                                    cn.jiguang.r.f.l("ConfigHandlerManager", "Failed to update dy config for dy_id: " + iOptInt + ", error: " + th.getMessage());
                                }
                            }
                        });
                    } else {
                        cn.jiguang.r.f.i("ConfigHandlerManager", "Skip dy config update: dynamic loading not supported");
                    }
                } catch (Throwable th) {
                    cn.jiguang.r.f.l("ConfigHandlerManager", "updateImmediately failed: " + th.getMessage());
                }
            }
        }

        public interface d {
            Integer a();

            void a(Context context, JSONObject jSONObject);
        }

        public static class e implements d {
            private e() {
            }

            @Override // cn.jiguang.q.l.a.d
            public Integer a() {
                return i.c();
            }

            @Override // cn.jiguang.q.l.a.d
            public void a(Context context, JSONObject jSONObject) {
                i.b(context);
            }
        }

        public static class f implements d {
            private f() {
            }

            @Override // cn.jiguang.q.l.a.d
            public Integer a() {
                return cn.jiguang.af.i.b();
            }

            @Override // cn.jiguang.q.l.a.d
            public void a(Context context, JSONObject jSONObject) {
                cn.jiguang.af.i.e(context);
            }
        }

        public static class g implements d {
            private g() {
            }

            @Override // cn.jiguang.q.l.a.d
            public Integer a() {
                return cn.jiguang.t.a.b().a();
            }

            @Override // cn.jiguang.q.l.a.d
            public void a(Context context, JSONObject jSONObject) {
                cn.jiguang.t.a.b().a(context);
            }
        }

        static {
            HashMap map = new HashMap();
            a = map;
            map.put("awake", new C0024a());
            map.put("banned", new b());
            map.put("dy", new c());
            map.put("sis", new g());
            map.put("sentry", new f());
            map.put("limit", new e());
        }

        public static d a(String str) {
            return a.get(str);
        }
    }

    public static class b {
        private static Map<Integer, Integer> a;

        public static class a {
            private static JDynamicLoadBase.DelayedCallback a = new JDynamicLoadBase.DelayedCallback() { // from class: cn.jiguang.q.l.b.a.1
            };
        }

        static {
            HashMap map = new HashMap();
            a = map;
            map.put(0, 600000);
            a.put(1, 480000);
            a.put(2, 360000);
            a.put(3, 240000);
            a.put(4, 180000);
            a.put(5, 60000);
            a.put(6, 30000);
            a.put(7, 10000);
            a.put(8, Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS));
        }

        public static JDynamicLoadBase.DelayedCallback a() {
            return a.a;
        }

        public static boolean a(Context context, boolean z, long j2, long j3, long j4, String str, Runnable runnable) {
            if (!z || j3 <= 0 || j2 - j3 < j4 * 2) {
                cn.jiguang.h.b.a(context, str, 0);
                return false;
            }
            if (cn.jiguang.ar.l.a().b(str)) {
                cn.jiguang.r.f.c("ResetConfigurationHelper", "delayed tag:" + str + ", is has delayed");
                return true;
            }
            int iC = cn.jiguang.h.b.c(context, str);
            Integer numValueOf = a.get(Integer.valueOf(iC));
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
            }
            long jA = t.a(numValueOf.intValue());
            cn.jiguang.ar.l.a().a(str, runnable, jA);
            cn.jiguang.r.f.c("ResetConfigurationHelper", "delayed tag:" + str + ", time:" + jA + ", n:" + iC);
            cn.jiguang.h.b.a(context, str, iC + 1);
            return true;
        }
    }

    public static class c {
        Integer a;
        Integer b;

        public c(Integer num, Integer num2) {
            this.a = num;
            this.b = num2;
        }

        public boolean a(int i2) {
            Integer num = this.a;
            if (num == null && this.b == null) {
                return true;
            }
            if (num != null && i2 < num.intValue()) {
                return false;
            }
            Integer num2 = this.b;
            return num2 == null || i2 <= num2.intValue();
        }

        public String toString() {
            return "VersionRange{min=" + this.a + ", max=" + this.b + '}';
        }
    }

    private static c a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strTrim = str.trim();
            if (strTrim.startsWith("[") && strTrim.endsWith("]")) {
                String[] strArrSplit = strTrim.split(",");
                if (strArrSplit.length != 2) {
                    cn.jiguang.r.f.c("ResetConfigurationHelper", "Failed to parse version range: invalid number of parts, expected 2 parts separated by comma, content: " + strTrim);
                    return null;
                }
                String strTrim2 = strArrSplit[0].trim();
                if (strTrim2.startsWith("[")) {
                    strTrim2 = strTrim2.substring(1).trim();
                }
                Integer numValueOf = !strTrim2.isEmpty() ? Integer.valueOf(Integer.parseInt(strTrim2)) : null;
                String strTrim3 = strArrSplit[1].trim();
                if (strTrim3.endsWith("]")) {
                    strTrim3 = strTrim3.substring(0, strTrim3.length() - 1).trim();
                }
                return new c(numValueOf, !strTrim3.isEmpty() ? Integer.valueOf(Integer.parseInt(strTrim3)) : null);
            }
            cn.jiguang.r.f.c("ResetConfigurationHelper", "Parse version range failed: invalid format, should be like [1,5] or [1,] or [,5] or []");
            return null;
        } catch (Exception e) {
            cn.jiguang.r.f.l("ResetConfigurationHelper", "Parse version range failed: " + e.getMessage() + ", input: " + str);
            return null;
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        String str;
        if (context == null || jSONObject == null) {
            cn.jiguang.r.f.i("ResetConfigurationHelper", "resetConfiguration failed: context or jsonContent is null");
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configs");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        String strOptString = jSONObject2.optString("type");
                        if (TextUtils.isEmpty(strOptString)) {
                            str = "Skip config: type is empty";
                        } else {
                            cn.jiguang.r.f.c("ResetConfigurationHelper", "config :" + jSONObject2);
                            c cVarA = a(jSONObject2.optString("ver_range"));
                            c cVarA2 = a(jSONObject2.optString("sdk_range"));
                            boolean zOptBoolean = jSONObject2.optBoolean("partial_update", false);
                            cn.jiguang.r.f.c("ResetConfigurationHelper", "verRange :" + cVarA);
                            cn.jiguang.r.f.c("ResetConfigurationHelper", "sdkRange :" + cVarA2);
                            cn.jiguang.r.f.c("ResetConfigurationHelper", "partialUpdate :" + zOptBoolean);
                            if (cVarA2 == null || cVarA2.a(cn.jiguang.a.a.d)) {
                                a.d dVarA = a.a(strOptString);
                                if (dVarA != null) {
                                    a(context, jSONObject2, cVarA, zOptBoolean, dVarA, strOptString);
                                } else {
                                    str = "Unknown config type: " + strOptString;
                                }
                            } else {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Skip config type: ");
                                sb.append(strOptString);
                                sb.append(", current SDK version ");
                                sb.append(cn.jiguang.a.a.d);
                                sb.append(" not in range [");
                                Object obj = cVarA2.a;
                                if (obj == null) {
                                    obj = "";
                                }
                                sb.append(obj);
                                sb.append(",");
                                Integer num = cVarA2.b;
                                sb.append(num != null ? num : "");
                                sb.append("]");
                                cn.jiguang.r.f.c("ResetConfigurationHelper", sb.toString());
                            }
                        }
                        cn.jiguang.r.f.i("ResetConfigurationHelper", str);
                    } catch (Throwable th) {
                        cn.jiguang.r.f.l("ResetConfigurationHelper", "Process config at index " + i2 + " failed: " + th.getMessage());
                    }
                }
                return;
            }
            cn.jiguang.r.f.i("ResetConfigurationHelper", "resetConfiguration failed: configs is empty");
        } catch (Throwable th2) {
            cn.jiguang.r.f.l("ResetConfigurationHelper", "resetConfiguration failed: " + th2.getMessage());
        }
    }

    private static void a(Context context, JSONObject jSONObject, c cVar, boolean z, a.d dVar, String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("Handle ");
        sb.append(str);
        sb.append(" config: verRange=[");
        if (cVar != null) {
            str2 = cVar.a + "," + cVar.b;
        } else {
            str2 = "null";
        }
        sb.append(str2);
        sb.append("], partialUpdate=");
        sb.append(z);
        cn.jiguang.r.f.c("ResetConfigurationHelper", sb.toString());
        Integer numA = dVar.a();
        if (numA == null || cVar == null || cVar.a(numA.intValue())) {
            dVar.a(context, jSONObject);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Skip ");
        sb2.append(str);
        sb2.append(" update: current protocol version ");
        sb2.append(numA);
        sb2.append(" not in range [");
        Object obj = cVar.a;
        if (obj == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(",");
        Integer num = cVar.b;
        sb2.append(num != null ? num : "");
        sb2.append("]");
        cn.jiguang.r.f.c("ResetConfigurationHelper", sb2.toString());
    }
}
