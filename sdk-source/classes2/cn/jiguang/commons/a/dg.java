package cn.jiguang.commons.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dg implements df {
    private static AtomicBoolean a = new AtomicBoolean(false);
    private static JSONObject c;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private List<String> d;

    public dg() {
        int size = aj.b(1).size();
        int size2 = aj.b(2).size();
        int size3 = aj.b(3).size();
        int size4 = aj.b(4).size();
        int iA = aj.a();
        Log.d("JMback", "3rHevd6e3qbest6H36Hept6y3rnfod643rLevd6C3qnest+i3rzeu96a3rrehd+h3p7eud6K3r7est+i36nevt6y3pfeht623rPel96o3rjetd6D36Heud6f3pPeit683p7ehN6Z3qjend6X3pbeu96K3rneit6Z3oLehd6W3pXemt653oneqd6d3pTemd+i3pzehN6V3qfenN6E3pXfod6Z3pTekd6o3p/eut6F36Ten9663oHfpQ==");
        di.a("ICommonImpl", "icommonimpl total data items=" + iA + " (static=" + size + ", bulk=" + size2 + ", dynamic=" + size3 + ", realtime=" + size4 + ")");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003d  */
    private static PackageInfo a(Object[] objArr, boolean z) {
        int iIntValue;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    boolean zBooleanValue = false;
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (TextUtils.isEmpty(str)) {
                            return null;
                        }
                        boolean zA = hu.a(str);
                        if (zA || (!z && a.get())) {
                            if (objArr.length > 1) {
                                Object obj2 = objArr[1];
                                if (obj2 instanceof Integer) {
                                    iIntValue = ((Integer) obj2).intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            if (objArr.length > 2) {
                                Object obj3 = objArr[2];
                                if (obj3 instanceof Boolean) {
                                    zBooleanValue = ((Boolean) obj3).booleanValue();
                                }
                            }
                            if (zA || au.a().a(1105, zBooleanValue)) {
                                return hu.a(str, zBooleanValue, iIntValue);
                            }
                            return null;
                        }
                        return null;
                    }
                }
            } catch (Throwable th) {
                di.b("ICommonImpl", "get pkg info error:" + th.getMessage(), th);
            }
        }
        return null;
    }

    private Object c() {
        di.a("ICommonImpl", "handling cmd_init - requesting config");
        try {
            if (a.get()) {
                di.a("ICommonImpl", "already initialized, skipping cmd_init");
                return 0;
            }
            a.set(true);
            ap.e().a((ai) new dh(this));
            di.a("ICommonImpl", "initialization complete");
            return 0;
        } catch (Throwable th) {
            di.e("ICommonImpl", "error during initialization:" + th.getMessage());
            return null;
        }
    }

    private static Object d() {
        di.a("ICommonImpl", "handling cmd_on_register");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ib.a().a("rtime", jCurrentTimeMillis);
            di.a("ICommonImpl", "registration time recorded:" + jCurrentTimeMillis);
            return 0;
        } catch (Throwable th) {
            di.b("ICommonImpl", "error during registration:" + th.getMessage(), th);
            return null;
        }
    }

    private Object e() {
        di.a("ICommonImpl", "handling cmd_on_login - starting heartbeat");
        try {
            b(AppLovinEventTypes.USER_LOGGED_IN);
            ea.a();
            return 0;
        } catch (Throwable th) {
            di.b("ICommonImpl", "error during login:" + th.getMessage(), th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    private static Bundle f(Object[] objArr) {
        boolean zBooleanValue;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
            } catch (Throwable th) {
                di.b("ICommonImpl", "get loc error:" + th.getMessage(), th);
                return null;
            }
        } else {
            zBooleanValue = false;
        }
        r rVarF = zBooleanValue ? (r) ay.a().a(r.class, 1502, zBooleanValue) : hk.a().f();
        StringBuilder sb = new StringBuilder("get loc:isA=");
        sb.append(zBooleanValue);
        sb.append(",result=");
        sb.append(rVarF != null);
        di.a("ICommonImpl", sb.toString());
        if (rVarF == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("time", rVarF.a);
        bundle.putDouble("lat", rVarF.d);
        bundle.putDouble("lot", rVarF.e);
        return bundle;
    }

    private Object g(Bundle bundle) {
        di.a("ICommonImpl", "handling cmd_sync_config");
        if (bundle != null) {
            try {
                if (bundle.containsKey("connected")) {
                    try {
                        boolean z = bundle.getBoolean("connected");
                        bg bgVarA = bg.a();
                        if (!z) {
                            c("disconnection");
                        } else if (bgVarA.e() || !be.a().e()) {
                            di.a("ICommonImpl", "data collection scheduler not started - already running or user not logged in");
                        } else {
                            b("connection");
                        }
                    } catch (Throwable th) {
                        di.b("ICommonImpl", "failed to handle connection state:" + th.getMessage(), th);
                    }
                }
            } catch (Throwable th2) {
                di.b("ICommonImpl", "error during config sync:" + th2.getMessage(), th2);
                return null;
            }
        }
        ar.a().a(bundle);
        return 0;
    }

    private static Object a() {
        try {
            be.a();
            be.a((Bundle) null, "s_c");
            di.a("ICommonImpl", "s ctrl success");
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "s ctrl failed: " + th.getMessage(), th);
            return null;
        }
    }

    private static Object b(Bundle bundle) {
        try {
            String string = bundle.getString("ds");
            if (TextUtils.isEmpty(string)) {
                di.d("ICommonImpl", "s report params empty");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", string);
            be.a().a(jSONObject, "xlog");
            di.a("ICommonImpl", "s report success");
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "s report failed: " + th.getMessage(), th);
            return null;
        }
    }

    private Object c(Bundle bundle) {
        try {
            String string = bundle.getString("m");
            String string2 = bundle.getString("u");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return dz.a(string, string2, a(bundle.getString(CmcdData.Factory.STREAMING_FORMAT_HLS)), bundle.getByteArray("b"));
            }
            di.d("ICommonImpl", "s https params invalid");
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "s https failed: " + th.getMessage(), th);
            return null;
        }
    }

    private static Object d(Bundle bundle) {
        try {
            String string = bundle.getString("ds");
            if (TextUtils.isEmpty(string)) {
                di.d("ICommonImpl", "s cd params empty");
                return null;
            }
            JSONObject jSONObject = new JSONObject(string);
            be.a();
            be.a((Bundle) null, "s_c");
            eq.a().a(86, jSONObject);
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "s cd failed: " + th.getMessage(), th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    private static List<String> e(Object[] objArr) {
        boolean zBooleanValue;
        int iIntValue;
        String str;
        int i2 = 0;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
            } catch (Throwable th) {
                di.b("ICommonImpl", "get wf error:" + th.getMessage(), th);
                return null;
            }
        } else {
            zBooleanValue = false;
        }
        if (objArr == null || objArr.length <= 1) {
            iIntValue = 10;
        } else {
            Object obj2 = objArr[1];
            if (obj2 instanceof Integer) {
                iIntValue = ((Integer) obj2).intValue();
            } else {
                iIntValue = 10;
            }
        }
        ArrayList arrayList = new ArrayList();
        List<s> listA = gf.a(zBooleanValue);
        if (listA.isEmpty()) {
            return arrayList;
        }
        for (s sVar : listA) {
            if (sVar != null && (str = sVar.b) != null) {
                if (i2 >= iIntValue) {
                    break;
                }
                if (!arrayList.contains(str)) {
                    i2++;
                    arrayList.add(sVar.b);
                }
            }
        }
        return arrayList;
    }

    private static Object f(Bundle bundle) {
        try {
            JSONObject jSONObjectA = ae.a(bundle);
            if (jSONObjectA == null) {
                return null;
            }
            eq.a().a(jSONObjectA.optInt("cmd"), jSONObjectA);
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "handle cmd error:" + th.getMessage(), th);
            return null;
        }
    }

    private static Object g(Object... objArr) {
        try {
            Object obj = objArr[0];
            if (obj instanceof Map) {
                Map<Integer, Boolean> map = (Map) obj;
                if (map.isEmpty()) {
                    return null;
                }
                di.a("ICommonImpl", "rd: map " + map);
                return ay.a().a(map);
            }
            if (obj instanceof Set) {
                Set<Integer> set = (Set) obj;
                if (set.isEmpty()) {
                    return null;
                }
                di.a("ICommonImpl", "rd: set " + set);
                return ay.a().a(set);
            }
            if (obj instanceof Integer) {
                Integer num = (Integer) obj;
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Boolean) {
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        di.a("ICommonImpl", "rd: " + num + ", cmd:" + zBooleanValue);
                        return ay.a().a(num.intValue(), zBooleanValue);
                    }
                }
                di.a("ICommonImpl", "rd: " + num);
                return ay.a().a(num.intValue());
            }
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "error during data retrieval:" + th.getMessage(), th);
        }
    }

    private static Object b(Object[] objArr) {
        boolean zBooleanValue = false;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    }
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        o oVar = (o) ay.a().a(o.class, 1200, zBooleanValue);
        if (oVar != null) {
            return oVar.b();
        }
        return null;
    }

    private static JSONObject c(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof Integer) {
                try {
                    q qVarA = ap.e().a(((Integer) obj).intValue());
                    if (qVarA != null) {
                        return qVarA.j();
                    }
                } catch (Throwable th) {
                    di.b("ICommonImpl", "getConfig error:" + th.getMessage(), th);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    private static JSONObject d(Object[] objArr) {
        boolean zBooleanValue;
        String strA;
        JSONObject jSONObject = c;
        if (jSONObject != null && jSONObject.length() > 0) {
            return c;
        }
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Boolean) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
                if (au.a().a(1000, zBooleanValue) || (strA = fm.b().a(zBooleanValue, false)) == null) {
                    return null;
                }
                c = new JSONObject(strA);
            } catch (Throwable th) {
                di.b("ICommonImpl", "getDeviceInfo error:" + th.getMessage(), th);
            }
        } else {
            zBooleanValue = false;
            if (au.a().a(1000, zBooleanValue)) {
                return null;
            }
            c = new JSONObject(strA);
        }
        return c;
    }

    private static boolean e(Bundle bundle) {
        if (bundle != null && bundle.containsKey("uid")) {
            try {
                long j2 = bundle.getLong("uid");
                if (j2 > 0 && be.a().f() == j2) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // cn.jiguang.commons.a.df
    public final Object a(Context context, int i2, String str, Bundle bundle, Object... objArr) {
        int i3;
        try {
            final Context contextA = gy.a(context);
            if (contextA == null) {
                di.d("ICommonImpl", "app context is null, must send context in onEvent!!!!!");
                di.d("ICommonImpl", ":" + i2 + ", action:" + str);
                return null;
            }
            be beVarA = be.a();
            beVarA.a(bundle);
            if (beVarA.d()) {
                if (this.b.compareAndSet(false, true)) {
                    hg.a();
                    hg.b();
                    bg.a().d();
                    ei.a().b();
                    eq.a();
                    es esVarB = es.b();
                    di.a("JAppMovement", "app monitoring disabled");
                    esVarB.c();
                    fu.b().c();
                    gu.a().b();
                    gh.a().b();
                    hk.a().d();
                }
                di.d("ICommonImpl", "push had stop");
                if (i2 == 17) {
                    return a(objArr, true);
                }
                if (i2 != 18) {
                    return null;
                }
                return Boolean.FALSE;
            }
            this.b.set(false);
            di.a("ICommonImpl", "processing command:" + i2 + ", action:" + str);
            if (i2 == 12) {
                ec ecVarB = ec.b();
                if (bundle == null || !bundle.containsKey("uid")) {
                    i3 = 3118;
                } else {
                    try {
                        ecVarB.k(Integer.valueOf(bundle.getLong("uid") > 0 ? 3120 : 3119));
                    } catch (Throwable unused) {
                        i3 = 3121;
                        ecVarB.k(i3);
                    }
                }
                ecVarB.k(i3);
            }
            if (e(bundle)) {
                ea.c();
            }
            switch (i2) {
                case 10:
                    return c();
                case 11:
                    return g(bundle);
                case 12:
                    return d();
                case 13:
                    return e();
                case 14:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 24:
                case 26:
                case 27:
                    if (!a.get()) {
                        di.d("ICommonImpl", "sdk not initialized, cmd=" + i2);
                        return null;
                    }
                    if (i2 == 14) {
                        return g(objArr);
                    }
                    if (i2 == 24) {
                        return c(objArr);
                    }
                    if (i2 == 26) {
                        return a(bundle);
                    }
                    if (i2 == 27) {
                        return b(objArr);
                    }
                    switch (i2) {
                        case 18:
                            return a(objArr);
                        case 19:
                            return f(objArr);
                        case 20:
                            return b();
                        case 21:
                            return d(objArr);
                        case 22:
                            return e(objArr);
                        default:
                            return null;
                    }
                case 15:
                    if (bundle != null) {
                        bundle.size();
                    }
                    return null;
                case 16:
                    return f(bundle);
                case 17:
                    return a(objArr, false);
                case 23:
                    ei.a().a(new Runnable() { // from class: cn.jiguang.commons.a.a0
                        @Override // java.lang.Runnable
                        public final void run() {
                            dg.a(contextA);
                        }
                    }, ep.NETWORK);
                    return null;
                case 25:
                    TextUtils.isEmpty(str);
                    return null;
                default:
                    di.d("ICommonImpl", "unknown command:" + i2);
                    return null;
            }
        } catch (Throwable th) {
            di.b("ICommonImpl", "onEvent error:" + th.getMessage(), th);
            return null;
        }
    }

    private Object a(Bundle bundle) {
        if (bundle == null) {
            di.d("ICommonImpl", "so bundle is null");
            return null;
        }
        try {
            int i2 = bundle.getInt("sm", -1);
            if (i2 == 1) {
                return b(bundle);
            }
            if (i2 == 2) {
                return c(bundle);
            }
            if (i2 == 3) {
                return d(bundle);
            }
            if (i2 == 4) {
                return a();
            }
            di.d("ICommonImpl", "unknown so method: " + i2);
            return null;
        } catch (Throwable th) {
            di.b("ICommonImpl", "s handle error: " + th.getMessage(), th);
            return null;
        }
    }

    private List<String> b() {
        String str;
        try {
            List<String> list = this.d;
            if (list != null && !list.isEmpty()) {
                return this.d;
            }
            this.d = new ArrayList();
            List<n> listC = ay.a().c(1100, false);
            if (listC != null && !listC.isEmpty()) {
                for (n nVar : listC) {
                    if (nVar != null && (str = nVar.b) != null) {
                        this.d.add(str);
                    }
                }
                return this.d;
            }
            return this.d;
        } catch (Throwable th) {
            di.b("ICommonImpl", "get ap error:" + th.getMessage(), th);
            return null;
        }
    }

    private static void c(String str) {
        try {
            bg.a().c();
            di.a("ICommonImpl", "data collection scheduler stopped due to " + str);
        } catch (Throwable th) {
            di.b("ICommonImpl", "failed to stop data collection scheduler:" + th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0050  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    private static Object a(Object[] objArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        int length = objArr.length;
                        if (length > 1) {
                            Object obj2 = objArr[1];
                            if ((obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (length > 2) {
                            Object obj3 = objArr[2];
                            if ((obj3 instanceof Boolean) && ((Boolean) obj3).booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (length > 3) {
                            Object obj4 = objArr[3];
                            if ((obj4 instanceof Boolean) && ((Boolean) obj4).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        if (length > 4) {
                            Object obj5 = objArr[4];
                            if ((obj5 instanceof Boolean) && ((Boolean) obj5).booleanValue()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                        if (length > 5) {
                            Object obj6 = objArr[5];
                            if ((obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        } else {
                            z5 = false;
                        }
                        return au.a().a(iIntValue, z, z2, z3, z4, z5);
                    }
                }
            } catch (Throwable unused) {
                return Boolean.FALSE;
            }
        }
        di.d("ICommonImpl", "invalid args for check config with rp enable");
        return Boolean.FALSE;
    }

    private static void b(String str) {
        try {
            bg bgVarA = bg.a();
            if (!bgVarA.e()) {
                bgVarA.b();
                di.a("ICommonImpl", "data collection scheduler started due to " + str);
                return;
            }
            di.a("ICommonImpl", "data collection scheduler already running after " + str);
        } catch (Throwable th) {
            di.b("ICommonImpl", "failed to start data collection scheduler:" + th.getMessage(), th);
        }
    }

    private static Map<String, String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return id.a(new JSONObject(str));
        } catch (Throwable th) {
            di.d("ICommonImpl", "parse headers failed: " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context) {
        if (gq.a(context)) {
            di.a("ICommonImpl", "handle main process so init");
            ea.b();
        }
    }
}
