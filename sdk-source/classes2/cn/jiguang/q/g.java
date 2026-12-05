package cn.jiguang.q;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g {
    private Context a;
    private String b;
    private ConcurrentHashMap<String, Object> c;
    private boolean d;

    public static final class a {
        private static final g a = new g();
    }

    private g() {
        this.b = "JProcessInternalManager";
        this.c = new ConcurrentHashMap<>();
        this.a = a((Context) null);
    }

    private Context a(Context context) {
        Context contextA = context != null ? cn.jiguang.ar.d.a(context) : null;
        if (contextA == null) {
            contextA = this.a;
        }
        if (contextA == null) {
            contextA = cn.jiguang.ar.d.a();
        }
        if (contextA != null) {
            this.a = contextA;
        }
        return contextA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Bundle b(Context context, String str, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        str.hashCode();
        switch (str) {
            case "isTcpLoggedIn":
                boolean zE = cn.jiguang.z.h.b().e();
                cn.jiguang.r.f.c(this.b, "from jcore isLoggedIn=" + zE);
                bundle.putBoolean("state", zE);
                return bundle;
            case "identitySync":
                cn.jiguang.e.e.g(context);
                return bundle;
            case "get_loc_info":
                Object objA = cn.jiguang.i.a.a(context, "get_loc_info", null);
                cn.jiguang.r.f.c(this.b, "from  jcore LOC_INFO bundle=" + objA);
                if (objA instanceof Bundle) {
                    bundle.putAll((Bundle) objA);
                }
                return bundle;
            case "deviceinfo":
                Object objA2 = cn.jiguang.i.a.a(context, "deviceinfo", null);
                cn.jiguang.r.f.c(this.b, "from jcore DEVICE_INFO bundle=" + objA2);
                if (objA2 instanceof JSONObject) {
                    bundle.putString("de_inf", objA2.toString());
                }
                return bundle;
            default:
                return bundle;
        }
    }

    private Bundle c(Context context, String str, Bundle bundle) {
        cn.jiguang.e.g<String> gVarAX;
        str.hashCode();
        switch (str) {
            case "pushRegisterStateChanged":
                if (bundle == null || !bundle.containsKey("unregistered")) {
                    return null;
                }
                cn.jiguang.e.j.a(bundle.getBoolean("unregistered"));
                return null;
            case "isTcpLoggedIn":
                if (bundle == null) {
                    return null;
                }
                boolean z = bundle.getBoolean("state", false);
                if (z && !this.d) {
                    this.d = true;
                    cn.jiguang.ao.b.a().b();
                }
                this.c.put(str, Boolean.valueOf(z));
                cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.L().a(Boolean.valueOf(z))});
                cn.jiguang.r.f.c(this.b, "Updated connection state cache from callback: " + z);
                return null;
            case "identitySync":
                cn.jiguang.e.e.a(context, bundle);
                return null;
            case "get_loc_info":
                gVarAX = cn.jiguang.e.g.aX();
                break;
            case "deviceinfo":
                gVarAX = cn.jiguang.e.g.aW();
                break;
            default:
                return null;
        }
        a(str, bundle, gVarAX);
        return null;
    }

    private Object d(String str) {
        return a(str, cn.jiguang.e.g.aX());
    }

    private Object c(String str) {
        return a(str, cn.jiguang.e.g.aW());
    }

    public Bundle a(Context context, String str, Bundle bundle) {
        cn.jiguang.r.f.c(this.b, "action=" + str);
        Context contextA = a(context);
        if (contextA == null) {
            cn.jiguang.r.f.c(this.b, "handleInternalApi skip, context is null");
            return null;
        }
        String strA = cn.jiguang.ar.a.a(contextA);
        String strA2 = d.a(contextA);
        if (contextA.getPackageName().equals(strA)) {
            return c(contextA, str, bundle);
        }
        if (TextUtils.isEmpty(strA) || !strA.equals(strA2)) {
            return null;
        }
        return b(contextA, str, bundle);
    }

    public void b() {
        b("identitySync", new Bundle());
    }

    private Bundle a(Context context, String str, String str2) {
        try {
            Bundle bundleA = e.a().a(context, "INTERNAL_API", str, null, str2);
            return bundleA != null ? bundleA : new Bundle();
        } catch (Throwable th) {
            cn.jiguang.r.f.d(this.b, "Failed to get data from process: " + str2, th);
            return new Bundle();
        }
    }

    private void b(String str, Bundle bundle) {
        Context contextA = a((Context) null);
        if (contextA == null) {
            cn.jiguang.r.f.c(this.b, "sendDataToServiceProcess skip, context is null");
        } else {
            a(contextA, str, bundle, d.a(contextA));
        }
    }

    private Bundle a(String str) {
        Context contextA = a((Context) null);
        if (contextA != null) {
            return a(contextA, str, d.a(contextA));
        }
        cn.jiguang.r.f.c(this.b, "getDataFromServiceProcess skip, context is null");
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, cn.jiguang.e.g gVar) {
        try {
            a(str, a(str), gVar);
        } catch (Throwable th) {
            cn.jiguang.r.f.d(this.b, "Error updating generic data cache", th);
        }
    }

    public static g a() {
        return a.a;
    }

    private boolean b(String str) {
        try {
            Context contextA = a((Context) null);
            if (contextA == null) {
                cn.jiguang.r.f.c(this.b, "getConnectionState skip, context is null");
                return false;
            }
            Object obj = this.c.get(str);
            if (obj instanceof Boolean) {
                cn.jiguang.r.f.c(this.b, "return state memory: " + obj);
                return ((Boolean) obj).booleanValue();
            }
            Boolean bool = (Boolean) cn.jiguang.e.l.a(contextA, cn.jiguang.e.g.L());
            cn.jiguang.r.f.c(this.b, "return state sp: " + bool);
            return bool.booleanValue();
        } catch (Throwable th) {
            cn.jiguang.r.f.d(this.b, "Error in getConnectionState", th);
            return false;
        }
    }

    public Object a(int i2) {
        if (i2 == 67) {
            return Boolean.valueOf(b("isTcpLoggedIn"));
        }
        if (i2 != 68) {
            if (i2 == 91) {
                return d("get_loc_info");
            }
            if (i2 != 94) {
                return null;
            }
        }
        return c("deviceinfo");
    }

    private Object a(final String str, final cn.jiguang.e.g gVar) {
        try {
            Context contextA = a((Context) null);
            if (contextA == null) {
                cn.jiguang.r.f.c(this.b, "getGenericData skip, context is null");
                return null;
            }
            cn.jiguang.r.f.l(this.b, "get action=" + str);
            Object obj = this.c.get(str);
            if (obj instanceof JSONObject) {
                cn.jiguang.r.f.l(this.b, "get from memory cachedData=" + obj);
                return obj;
            }
            cn.jiguang.aq.d.a("AIDL_TASK", new Runnable() { // from class: cn.jiguang.q.g.2
                @Override // java.lang.Runnable
                public void run() {
                    g.this.b(str, gVar);
                }
            });
            String str2 = (String) cn.jiguang.e.l.a(contextA, gVar);
            cn.jiguang.r.f.l(this.b, "get from sp cachedData=" + str2);
            if (!TextUtils.isEmpty(str2)) {
                return new JSONObject(str2);
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.r.f.d(this.b, "Error in getGenericData", th);
        }
    }

    private void a(final Context context, final String str, final Bundle bundle, final String str2) {
        try {
            cn.jiguang.aq.d.a("AIDL_TASK", new Runnable() { // from class: cn.jiguang.q.g.1
                @Override // java.lang.Runnable
                public void run() {
                    e.a().a(context, "INTERNAL_API", str, bundle, str2);
                }
            });
        } catch (Throwable th) {
            cn.jiguang.r.f.d(this.b, "Failed to send data to process: " + str2, th);
        }
    }

    public void a(String str, Bundle bundle) {
        Context contextA = a((Context) null);
        if (contextA == null) {
            cn.jiguang.r.f.c(this.b, "sendDataToMainProcess skip, context is null");
        } else {
            a(contextA, str, bundle, contextA.getPackageName());
        }
    }

    private void a(String str, Bundle bundle, cn.jiguang.e.g gVar) {
        if (bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str2 : bundle.keySet()) {
                    jSONObject.put(str2, bundle.get(str2));
                }
                this.c.put(str, jSONObject);
                Context contextA = a((Context) null);
                if (contextA != null) {
                    cn.jiguang.e.l.a(contextA, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{gVar.a(jSONObject.toString())});
                }
                cn.jiguang.r.f.c(this.b, "Updated generic data cache: " + jSONObject.toString());
            } catch (Throwable th) {
                cn.jiguang.r.f.d(this.b, "Error updating generic data cache", th);
            }
        }
    }
}
