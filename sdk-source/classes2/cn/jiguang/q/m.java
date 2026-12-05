package cn.jiguang.q;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import cn.jiguang.api.JCoreManager;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class m {
    private static volatile Boolean a;

    public static class a {
        private int a;
        private int b;

        private a(int i2) {
            this.a = i2;
        }

        public static a a(int i2, long j2, long j3) {
            a aVar = new a(i2);
            aVar.a(j2, j3);
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("mode", this.a);
                jSONObject.put("state", this.b);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }

        private void a(long j2, long j3) {
            this.b = Math.abs(j2 - j3) > 300 ? 1 : 0;
        }
    }

    public static void a(Context context) {
        a(context, 1, JCoreManager.getStartId(context), SystemClock.elapsedRealtime());
    }

    public static void b(Context context) {
        if (!a()) {
            cn.jiguang.r.f.c("WakeLaunchHelper", "no cached data to report");
            return;
        }
        if (cn.jiguang.d.a.f(context) <= 0) {
            cn.jiguang.r.f.c("WakeLaunchHelper", "UID not available, skip report cached data");
            return;
        }
        JSONArray jSONArrayC = c(context);
        if (jSONArrayC == null || jSONArrayC.length() == 0) {
            cn.jiguang.r.f.c("WakeLaunchHelper", "no cached data to report");
            return;
        }
        try {
            cn.jiguang.v.b.a(context, jSONArrayC);
            cn.jiguang.r.f.c("WakeLaunchHelper", "report cached wake launch data, count: " + jSONArrayC.length());
            d(context);
        } catch (Throwable th) {
            cn.jiguang.r.f.b("WakeLaunchHelper", "reportCachedData failed:" + th.getMessage(), th);
        }
    }

    private static JSONArray c(Context context) {
        if (!a()) {
            cn.jiguang.r.f.c("WakeLaunchHelper", "no cached wake launch data");
            return null;
        }
        synchronized ("wake_launch_cache.json") {
            try {
                JSONObject jSONObjectA = cn.jiguang.ar.j.a("wake_launch_cache.json");
                if (jSONObjectA == null) {
                    a = Boolean.FALSE;
                    cn.jiguang.r.f.c("WakeLaunchHelper", "no cached wake launch data");
                    return null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    cn.jiguang.r.f.c("WakeLaunchHelper", "get cached wake launch data, count: " + jSONArrayOptJSONArray.length());
                    return jSONArrayOptJSONArray;
                }
                a = Boolean.FALSE;
                cn.jiguang.r.f.c("WakeLaunchHelper", "no cached wake launch data");
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void d(Context context) {
        synchronized ("wake_launch_cache.json") {
            cn.jiguang.ar.j.d("wake_launch_cache.json");
            a = Boolean.FALSE;
            cn.jiguang.r.f.c("WakeLaunchHelper", "clean cached wake launch data");
        }
    }

    public static void a(Context context, int i2, long j2, long j3) {
        a aVarA = a.a(i2, j2, j3);
        if (cn.jiguang.d.a.f(context) <= 0) {
            a(context, aVarA.a());
            return;
        }
        a(context, "");
        cn.jiguang.v.b.b(context, aVarA.a(), "wake_launch");
        b(context);
    }

    private static void a(Context context, String str) {
        if (cn.jiguang.d.a.f(context) <= 0) {
            cn.jiguang.r.f.c("WakeLaunchHelper", "triggerSceneCheck aborted: invalid UID");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("scence", 5);
        cn.jiguang.c.b.a(context, str, "notification_state", bundle);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005d */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(android.content.Context r3, org.json.JSONObject r4) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "wake_launch"
            org.json.JSONObject r3 = cn.jiguang.d.a.a(r3, r4, r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r4 = "wake_launch_cache.json"
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "wake_launch_cache.json"
            org.json.JSONObject r0 = cn.jiguang.ar.j.a(r0)     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1f
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1d
            r0.<init>()     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r3 = move-exception
            goto L5b
        L1f:
            java.lang.String r1 = "content"
            org.json.JSONArray r1 = r0.optJSONArray(r1)     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L2c
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L1d
            r1.<init>()     // Catch: java.lang.Throwable -> L1d
        L2c:
            r1.put(r3)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = "content"
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = "wake_launch_cache.json"
            cn.jiguang.ar.j.a(r3, r0)     // Catch: java.lang.Throwable -> L1d
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1d
            cn.jiguang.q.m.a = r3     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = "WakeLaunchHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1d
            r1.<init>()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = "save wake launch data : "
            r1.append(r2)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L1d
            r1.append(r0)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L1d
            cn.jiguang.r.f.c(r3, r0)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            goto L79
        L5b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L5d
        L5d:
            r3 = move-exception
            java.lang.String r4 = "WakeLaunchHelper"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "saveCachedData failed:"
            r0.append(r1)
            java.lang.String r1 = r3.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            cn.jiguang.r.f.b(r4, r0, r3)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.q.m.a(android.content.Context, org.json.JSONObject):void");
    }

    private static boolean a() {
        Boolean boolValueOf;
        if (a != null) {
            return a.booleanValue();
        }
        synchronized ("wake_launch_cache.json") {
            try {
                if (a != null) {
                    return a.booleanValue();
                }
                JSONObject jSONObjectA = cn.jiguang.ar.j.a("wake_launch_cache.json");
                if (jSONObjectA != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT);
                    boolValueOf = Boolean.valueOf(jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                a = boolValueOf;
                return a.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
