package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.a5;
import com.pgl.ssdk.aa;
import com.pgl.ssdk.ab;
import com.pgl.ssdk.ac;
import com.pgl.ssdk.ad;
import com.pgl.ssdk.ae;
import com.pgl.ssdk.af;
import com.pgl.ssdk.ag;
import com.pgl.ssdk.ah;
import com.pgl.ssdk.ai;
import com.pgl.ssdk.aj;
import com.pgl.ssdk.ak;
import com.pgl.ssdk.al;
import com.pgl.ssdk.am;
import com.pgl.ssdk.an;
import com.pgl.ssdk.ao;
import com.pgl.ssdk.ar;
import com.pgl.ssdk.aw;
import com.pgl.ssdk.ax;
import com.pgl.ssdk.ay;
import com.pgl.ssdk.az;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import com.pgl.ssdk.f;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class b {
    private static volatile b a = null;
    private static boolean b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static aw.a e;
    public Context g;
    private String h;
    private int i;
    private String j;
    private String n;
    public boolean f = false;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private boolean o = false;
    public int p = 1;
    public int q = 0;
    public boolean r = true;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    public class RunnableC0031b implements Runnable {
        final /* synthetic */ String a;

        public RunnableC0031b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.a) && this.a.equals(PglSSManager.REPORT_SCENE_ADSHOW)) {
                ab.b(b.this.g);
            }
            al.a(b.this.g).a();
            aa.b(b.this.g);
        }
    }

    private b(Context context, String str) {
        this.g = context;
        this.h = str;
    }

    public static b a(Context context, String str, int i, int i2, String str2) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        if (context == null) {
                            context = ab.a().getApplicationContext();
                        }
                        if (context == null) {
                            d = 4;
                            return null;
                        }
                        a(i);
                        aw.a aVarB = aw.b(context, "nms");
                        if (aVarB != null) {
                            d = aVarB.a;
                            e = aVarB;
                            return null;
                        }
                        b bVar = new b(context, str);
                        a = bVar;
                        bVar.i = i2;
                        a.j = str2;
                        a.b(context);
                        a.e(a(context));
                        z.a(context);
                        d = 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static String b() {
        if (e() != null) {
            return e().k;
        }
        return null;
    }

    public static String c() {
        b bVarE = e();
        if (bVarE == null || !bVarE.m || TextUtils.isEmpty(bVarE.l)) {
            return null;
        }
        return bVarE.l;
    }

    public static int d() {
        return d;
    }

    public static b e() {
        return a;
    }

    public static aw.a f() {
        return e;
    }

    public String g() {
        return a5.a();
    }

    public void h() {
        this.o = true;
        a5.a(this.g, this.h);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (az.a(ax.a(this.g, "pgl_init_report", 0L), jCurrentTimeMillis)) {
            int i = a.q;
            if ((i > 0 && i < 100 && Math.random() * 100.0d < i) || i == 100) {
                a("Start", (Map<String, Object>) null);
            }
        } else {
            a("Start", (Map<String, Object>) null);
            ax.b(this.g, "pgl_init_report", jCurrentTimeMillis);
        }
        a("Start");
        if (this.r) {
            ar.a(new a(), 20000L);
        }
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            com.pgl.ssdk.ces.a.meta(102, null, this.h);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.i));
            StringBuilder sb = new StringBuilder();
            sb.append(ab.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb.toString());
            com.pgl.ssdk.ces.a.meta(152, null, ab.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, ab.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, ab.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, ab.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, ab.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, ab.d());
            com.pgl.ssdk.ces.a.meta(110, null, ab.c());
            com.pgl.ssdk.ces.a.meta(115, null, this.j);
            b = true;
        } catch (Throwable unused) {
        }
    }

    private void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.l = str;
            a5.b();
        }
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            a5.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void b(String str) {
        byte b3;
        int iIntValue;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                switch (next.hashCode()) {
                    case -417749689:
                        if (!next.equals("touch_trace_enabled")) {
                            b3 = -1;
                        } else {
                            b3 = 4;
                        }
                        break;
                    case -257777372:
                        if (!next.equals("init_prob")) {
                            b3 = -1;
                        } else {
                            b3 = 5;
                        }
                        break;
                    case -93508180:
                        if (!next.equals("autoctl_detect_enable")) {
                            b3 = -1;
                        } else {
                            b3 = 0;
                        }
                        break;
                    case 449342513:
                        if (!next.equals("craw_ratio")) {
                            b3 = -1;
                        } else {
                            b3 = 3;
                        }
                        break;
                    case 944591168:
                        if (!next.equals("report_ratio")) {
                            b3 = -1;
                        } else {
                            b3 = 1;
                        }
                        break;
                    case 1286849298:
                        if (!next.equals("app_switch")) {
                            b3 = -1;
                        } else {
                            b3 = 2;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                if (b3 != 4) {
                                    if (b3 == 5 && (obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue()) >= 0 && iIntValue <= 100) {
                                        this.q = iIntValue;
                                    }
                                } else if (obj instanceof Boolean) {
                                    y.g = ((Boolean) obj).booleanValue();
                                }
                            } else if ((obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                                f.b = ((Integer) obj).intValue();
                            }
                        } else if (obj instanceof Boolean) {
                            this.r = ((Boolean) obj).booleanValue();
                        }
                    } else if ((obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                        this.p = ((Integer) obj).intValue();
                    }
                } else if (obj instanceof Boolean) {
                    ak.b = ((Boolean) obj).booleanValue();
                }
            }
        } catch (JSONException unused) {
        }
    }

    private static String a(Context context) {
        String strA = ax.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        ax.b(context, "iid", string);
        return string;
    }

    public static void a(int i) {
        an.a(i);
    }

    public static String a() {
        if (e() != null) {
            return e().h;
        }
        return null;
    }

    public void a(String str, String str2, String str3, String str4) {
        c(str2);
        d(str4);
        try {
            h();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, this.g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            ar.a(new ao(this.g, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, new Object[]{str, map}), "Start".equals(str) ? 10000L : 0L);
        } catch (Throwable unused) {
        }
    }

    public Object a(int i, Object obj) {
        Object objB;
        if (i == 123) {
            objB = af.a(this.g);
        } else if (i == 121) {
            objB = ad.a();
        } else if (i == 122) {
            objB = ad.b();
        } else if (i == 126) {
            objB = ad.b(this.g);
        } else if (i == 128) {
            objB = ad.c(this.g);
        } else if (i == 120) {
            objB = ac.c();
        } else if (i == 124) {
            objB = ag.c(this.g);
        } else if (i == 130) {
            objB = ag.a(this.g);
        } else if (i == 145) {
            objB = ah.c(this.g);
        } else if (i == 125) {
            objB = ag.b(this.g);
        } else if (i == 129) {
            objB = ae.f(this.g);
        } else if (i == 141) {
            objB = ae.e(this.g);
        } else if (i == 134) {
            objB = ak.a(this.g).b();
        } else if (i == 140) {
            objB = al.a(this.g).e();
        } else if (i == 144) {
            objB = al.a(this.g).d();
        } else if (i == 133) {
            objB = a(obj);
        } else {
            if (i == 135) {
                return v.e();
            }
            if (i == 201) {
                objB = ad.a(this.g);
            } else if (i == 202) {
                objB = ad.c();
            } else {
                if (i == 236) {
                    return ay.a((String) obj);
                }
                if (i == 142) {
                    objB = ab.g(this.g);
                } else if (i == 143) {
                    objB = ah.a(this.g);
                } else {
                    if (i == 146) {
                        try {
                            return v.b();
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                    if (i == 147) {
                        objB = Boolean.valueOf(ab.j(this.g));
                    } else if (i == 148) {
                        objB = u.b(this.g);
                    } else if (i == 149) {
                        objB = w.a(this.g);
                    } else if (i == 150) {
                        objB = Integer.valueOf(x.a());
                    } else if (i == 151) {
                        objB = w.c();
                    } else if (i == 161) {
                        objB = Boolean.valueOf(v.f());
                    } else if (i == 163) {
                        objB = aj.a();
                    } else if (i == 169) {
                        objB = Boolean.valueOf(aa.a(this.g));
                    } else if (i == 170) {
                        objB = Integer.valueOf(y.b((String) obj));
                    } else if (i == 203) {
                        objB = ab.b();
                    } else if (i == 205) {
                        objB = Integer.valueOf(ab.k(this.g));
                    } else if (i == 204) {
                        objB = Integer.valueOf(ae.a(this.g));
                    } else {
                        if (i != 206) {
                            return null;
                        }
                        objB = ah.b(this.g);
                    }
                }
            }
        }
        return objB;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.g);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public synchronized void a(Map<String, Object> map) {
        byte b3;
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    try {
                        for (String str : map.keySet()) {
                            Object obj = map.get(str);
                            if (obj != null) {
                                switch (str.hashCode()) {
                                    case -2021683300:
                                        if (str.equals(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST)) {
                                            b3 = 2;
                                        } else {
                                            b3 = -1;
                                        }
                                        break;
                                    case -1195280656:
                                        if (str.equals(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR)) {
                                            b3 = 5;
                                        } else {
                                            b3 = -1;
                                        }
                                        break;
                                    case 156851746:
                                        if (str.equals(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS)) {
                                            b3 = 3;
                                        } else {
                                            b3 = -1;
                                        }
                                        break;
                                    case 398905722:
                                        if (str.equals(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ)) {
                                            b3 = 0;
                                        } else {
                                            b3 = -1;
                                        }
                                        break;
                                    case 485444716:
                                        if (str.equals(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC)) {
                                            b3 = 4;
                                        } else {
                                            b3 = -1;
                                        }
                                        break;
                                    case 500804551:
                                        if (str.equals(PglSSConfig.CUSTOMINFO_KEY_IPV6)) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        break;
                                    default:
                                        b3 = -1;
                                        break;
                                }
                                if (b3 != 0) {
                                    if (b3 != 1) {
                                        if (b3 != 2) {
                                            if (b3 != 3) {
                                                if (b3 != 4) {
                                                    if (b3 == 5 && (obj instanceof String)) {
                                                        b((String) obj);
                                                    }
                                                } else if (obj instanceof String) {
                                                    an.b((String) obj);
                                                }
                                            } else if (obj instanceof Set) {
                                                Set set = (Set) obj;
                                                com.pgl.ssdk.ces.a.meta(165, null, Boolean.valueOf(set.contains("boot")));
                                                com.pgl.ssdk.ces.a.meta(166, null, Boolean.valueOf(set.contains("mnc")));
                                                com.pgl.ssdk.ces.a.meta(167, null, Boolean.valueOf(set.contains("mcc")));
                                                com.pgl.ssdk.ces.a.meta(168, null, Boolean.valueOf(set.contains("gaid")));
                                                this.m = set.contains("gaid");
                                            }
                                        } else if (obj instanceof String) {
                                            an.a((String) obj);
                                        }
                                    } else if (obj instanceof String) {
                                        String str2 = (String) obj;
                                        if (!TextUtils.isEmpty(str2)) {
                                            am.a(str2);
                                        }
                                    }
                                } else if (obj instanceof String) {
                                    String strA = ai.a((String) obj);
                                    if (!TextUtils.isEmpty(strA)) {
                                        com.pgl.ssdk.ces.a.meta(159, null, strA);
                                    }
                                }
                            }
                        }
                        if (c == null) {
                            c = new HashMap();
                        }
                        c.putAll(map);
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return "{}";
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public void a(String str) {
        ar.b(new RunnableC0031b(str));
    }
}
