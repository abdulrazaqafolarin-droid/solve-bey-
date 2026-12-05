package cn.jiguang.commons.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import cn.jiguang.internal.JConstants;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@SuppressLint({"MissingPermission"})
public final class hk {
    private static final String[] l = {"passive", "network", "gps"};
    private final LocationManager a;
    private volatile HandlerThread b;
    private final AtomicReference<r> c;
    private volatile boolean d;
    private final Object e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<hq> f168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LocationListener f169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CountDownLatch f170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ConcurrentHashMap<String, ho> f171k;

    private hk() {
        this.c = new AtomicReference<>();
        this.d = false;
        this.e = new Object();
        this.f168h = new ArrayList();
        this.f171k = new ConcurrentHashMap<>();
        Context contextA = gy.a();
        this.a = contextA != null ? (LocationManager) contextA.getSystemService(PollingConstants.LOCATION_LOWER_CASE) : null;
    }

    private Location a(LocationManager locationManager, String str, boolean z) {
        StringBuilder sb;
        Location lastKnownLocation = null;
        if (locationManager == null || str == null) {
            di.d("LocationUtils", "loc:get:null_param");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ho hoVar = this.f171k.get(str);
        if (hoVar != null && Math.abs(jCurrentTimeMillis - hoVar.b) < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            di.a("LocationUtils", "loc:hit:" + str);
            return hoVar.a;
        }
        if (!c()) {
            return null;
        }
        try {
            lastKnownLocation = (z || k()) ? locationManager.getLastKnownLocation(str) : null;
            StringBuilder sb2 = new StringBuilder("loc:call:");
            sb2.append(str);
            sb2.append(":ret=");
            sb2.append(lastKnownLocation != null);
            di.a("LocationUtils", sb2.toString());
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("loc:err:perm:");
            sb.append(str);
            sb.append(":");
            sb.append(e.getMessage());
            di.d("LocationUtils", sb.toString());
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder("loc:err:");
            sb.append(str);
            sb.append(":");
            sb.append(e.getMessage());
            di.d("LocationUtils", sb.toString());
        }
        this.f171k.put(str, new ho(lastKnownLocation, jCurrentTimeMillis));
        return lastKnownLocation;
    }

    private static void c(r rVar) {
        String str;
        if (rVar == null) {
            str = "loc:sp:save:null";
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lat", rVar.d);
                jSONObject.put("lng", rVar.e);
                jSONObject.put("acc", rVar.f192h);
                jSONObject.put("alt", rVar.f);
                jSONObject.put("bearing", rVar.f191g);
                jSONObject.put("speed", rVar.f193i);
                jSONObject.put("time", rVar.a);
                jSONObject.put("fetch", rVar.b);
                String str2 = rVar.f194j;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("provider", str2);
                jSONObject.put("mock", rVar.f195k);
                String string = jSONObject.toString();
                di.a("LocationUtils", "loc:sp:saving:data=" + string);
                ic.a.a("loc_gps_cache", string);
                di.a("LocationUtils", "loc:sp:saved");
                return;
            } catch (Throwable th) {
                str = "loc:sp:save:err:" + th.getMessage();
            }
        }
        di.d("LocationUtils", str);
    }

    private void g() {
        if (this.b == null || !this.b.isAlive()) {
            synchronized (this) {
                try {
                    if (this.b == null || !this.b.isAlive()) {
                        this.b = new HandlerThread("jg_c_location");
                        this.b.start();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private r h() {
        r rVarI = i();
        if (rVarI != null) {
            return rVarI;
        }
        r rVarF = f();
        if (rVarF == null) {
            di.a("LocationUtils", "loc:sp_miss");
            return null;
        }
        di.a("LocationUtils", "loc:sp_hit:lat=" + rVarF.d + ",lng=" + rVarF.e);
        this.c.set(rVarF);
        return rVarF;
    }

    private r i() {
        r rVar = this.c.get();
        if (rVar == null || Math.abs(System.currentTimeMillis() - rVar.a) >= 40000) {
            return null;
        }
        return rVar;
    }

    private boolean j() {
        ec ecVarB;
        int i2;
        if (this.a == null) {
            di.d("LocationUtils", "loc:err:mgr_null");
            ecVarB = ec.b();
            i2 = 3019;
        } else if (!hv.a()) {
            di.d("LocationUtils", "loc:err:no_perm");
            ecVarB = ec.b();
            i2 = 3018;
        } else {
            if (e()) {
                return true;
            }
            di.d("LocationUtils", "loc:err:service_disabled");
            ecVarB = ec.b();
            i2 = 3024;
        }
        ecVarB.b(Integer.valueOf(i2));
        return false;
    }

    private static boolean k() {
        try {
            return ((Boolean) au.a().a(1502, true, true, true, false, false)).booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    private boolean l() {
        boolean z;
        synchronized (this.e) {
            z = this.f167g;
        }
        return z;
    }

    private static void m() {
        try {
            ic.a.a("loc_gps_cache");
        } catch (Throwable th) {
            di.d("LocationUtils", "loc:sp:clear:err:" + th.getMessage());
        }
    }

    public final r b() {
        if (be.a().d() || !j()) {
            return null;
        }
        di.a("LocationUtils", "loc:start");
        r rVarH = h();
        if (rVarH == null) {
            di.a("LocationUtils", "loc:cache_miss");
            di.a("LocationUtils", "loc:no_data:trigger_bg");
            ec.b().b((Object) 3001);
            a((hp) null, false, false);
            return null;
        }
        di.a("LocationUtils", "loc:cache_hit:lat=" + rVarH.d + ",lng=" + rVarH.e);
        ec.b().b(Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS));
        a((hp) null, false, false);
        return rVarH;
    }

    public final void d() {
        synchronized (this.e) {
            this.f168h.clear();
            this.f167g = false;
            this.f = false;
            a(this.f169i);
            a(this.f170j);
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    this.b.quit();
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        try {
            LocationManager locationManager = this.a;
            if (locationManager != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    return locationManager.isLocationEnabled();
                }
                return locationManager.isProviderEnabled("gps") || this.a.isProviderEnabled("network") || this.a.isProviderEnabled("passive");
            }
        } catch (Throwable th) {
            di.d("LocationUtils", "gps:err:check:" + th.getMessage());
        }
        return false;
    }

    public final r f() {
        try {
            String strC = ic.a.c("loc_gps_cache", null);
            if (TextUtils.isEmpty(strC)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strC);
            r rVar = new r();
            rVar.d = jSONObject.optDouble("lat", 0.0d);
            rVar.e = jSONObject.optDouble("lng", 0.0d);
            rVar.f192h = jSONObject.optDouble("acc", 0.0d);
            rVar.f = jSONObject.optDouble("alt", 0.0d);
            rVar.f191g = jSONObject.optDouble("bearing", 0.0d);
            rVar.f193i = jSONObject.optDouble("speed", 0.0d);
            rVar.a = jSONObject.optLong("time", 0L);
            rVar.b = jSONObject.optLong("fetch", 0L);
            rVar.f194j = jSONObject.optString("provider", "");
            rVar.f195k = jSONObject.optBoolean("mock", false);
            if (rVar.d == 0.0d && rVar.e == 0.0d) {
                m();
                return null;
            }
            long j2 = rVar.b;
            if (j2 <= 0) {
                j2 = rVar.a;
            }
            if (j2 <= 0) {
                m();
                return null;
            }
            long jAbs = Math.abs(System.currentTimeMillis() - j2);
            if (jAbs <= JConstants.DAY) {
                return rVar;
            }
            di.a("LocationUtils", "loc:sp:expired:age_s=" + (jAbs / 1000));
            m();
            return null;
        } catch (Throwable th) {
            di.d("LocationUtils", "loc:sp:err:" + th.getMessage());
            return null;
        }
    }

    public /* synthetic */ hk(byte b) {
        this();
    }

    public static hk a() {
        return hr.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(r rVar) {
        if (rVar == null) {
            di.d("LocationUtils", "loc:err:cache_null");
            return;
        }
        di.a("LocationUtils", "loc:cache:updating");
        this.c.set(rVar);
        this.d = true;
        x.a().a(1502, rVar);
        c(rVar);
        di.a("LocationUtils", "loc:cache:updated");
    }

    public static boolean c() {
        boolean zA = true;
        if (!be.a().b() && Build.VERSION.SDK_INT >= 29) {
            try {
                Context contextA = gy.a();
                if (contextA != null && contextA.getApplicationInfo().targetSdkVersion < 29) {
                    return true;
                }
            } catch (Throwable unused) {
            }
            zA = Build.VERSION.SDK_INT >= 29 ? hv.a("android.permission.ACCESS_BACKGROUND_LOCATION") : true;
            if (!zA) {
                di.a("LocationUtils", "loc:api_blocked:no_bg_pern");
            }
        }
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r a(Location location) {
        if (location == null) {
            return null;
        }
        r rVar = new r();
        rVar.d = location.getLatitude();
        rVar.e = location.getLongitude();
        rVar.f192h = location.getAccuracy();
        rVar.f191g = location.getBearing();
        rVar.f193i = location.getSpeed();
        rVar.f = location.getAltitude();
        rVar.f194j = location.getProvider();
        rVar.a = location.getTime();
        rVar.b = System.currentTimeMillis();
        rVar.f195k = location.isFromMockProvider();
        return rVar;
    }

    private boolean b(String str) {
        try {
            LocationManager locationManager = this.a;
            return locationManager != null && locationManager.isProviderEnabled(str);
        } catch (Throwable th) {
            di.d("LocationUtils", "loc:provider:err:" + th.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018b A[Catch: all -> 0x014e, InterruptedException -> 0x0151, TryCatch #10 {InterruptedException -> 0x0151, blocks: (B:33:0x007d, B:34:0x0083, B:72:0x012f, B:100:0x0176, B:102:0x018b, B:104:0x0195, B:106:0x019b, B:119:0x01cd, B:121:0x01f0, B:135:0x0211, B:120:0x01d1, B:79:0x0144, B:86:0x0154, B:89:0x015e, B:159:0x0247, B:160:0x0248), top: B:200:0x007d, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01d1 A[Catch: all -> 0x014e, InterruptedException -> 0x0151, TryCatch #10 {InterruptedException -> 0x0151, blocks: (B:33:0x007d, B:34:0x0083, B:72:0x012f, B:100:0x0176, B:102:0x018b, B:104:0x0195, B:106:0x019b, B:119:0x01cd, B:121:0x01f0, B:135:0x0211, B:120:0x01d1, B:79:0x0144, B:86:0x0154, B:89:0x015e, B:159:0x0247, B:160:0x0248), top: B:200:0x007d, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:127:0x0204 A[Catch: all -> 0x0209, TryCatch #5 {all -> 0x0209, blocks: (B:125:0x0200, B:127:0x0204, B:130:0x020b), top: B:194:0x0200 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0211 A[Catch: all -> 0x014e, InterruptedException -> 0x0151, TRY_ENTER, TRY_LEAVE, TryCatch #10 {InterruptedException -> 0x0151, blocks: (B:33:0x007d, B:34:0x0083, B:72:0x012f, B:100:0x0176, B:102:0x018b, B:104:0x0195, B:106:0x019b, B:119:0x01cd, B:121:0x01f0, B:135:0x0211, B:120:0x01d1, B:79:0x0144, B:86:0x0154, B:89:0x015e, B:159:0x0247, B:160:0x0248), top: B:200:0x007d, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0226 A[Catch: all -> 0x022b, TryCatch #7 {all -> 0x022b, blocks: (B:138:0x0222, B:140:0x0226, B:143:0x022d), top: B:198:0x0222 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0231  */
    /* JADX WARN: Code duplicated, block: B:151:0x023b A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:149:0x0237, B:151:0x023b, B:154:0x0242), top: B:184:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0200 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0139  */
    /* JADX WARN: Code duplicated, block: B:76:0x013e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0154 A[Catch: all -> 0x014e, InterruptedException -> 0x0151, TryCatch #10 {InterruptedException -> 0x0151, blocks: (B:33:0x007d, B:34:0x0083, B:72:0x012f, B:100:0x0176, B:102:0x018b, B:104:0x0195, B:106:0x019b, B:119:0x01cd, B:121:0x01f0, B:135:0x0211, B:120:0x01d1, B:79:0x0144, B:86:0x0154, B:89:0x015e, B:159:0x0247, B:160:0x0248), top: B:200:0x007d, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:89:0x015e A[Catch: all -> 0x014e, InterruptedException -> 0x0151, TryCatch #10 {InterruptedException -> 0x0151, blocks: (B:33:0x007d, B:34:0x0083, B:72:0x012f, B:100:0x0176, B:102:0x018b, B:104:0x0195, B:106:0x019b, B:119:0x01cd, B:121:0x01f0, B:135:0x0211, B:120:0x01d1, B:79:0x0144, B:86:0x0154, B:89:0x015e, B:159:0x0247, B:160:0x0248), top: B:200:0x007d, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0166  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:94:0x016a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0174  */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x01d1, please report this as an issue */
    private r a(String str) {
        String str2;
        int iHashCode;
        long j2;
        boolean zAwait;
        long jAbs;
        String str3;
        String str4;
        r rVarA;
        r rVar;
        boolean z = this.d;
        String[] strArr = l;
        int length = strArr.length;
        byte b = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                di.d("LocationUtils", "loc:no_provider");
                str2 = null;
                break;
            }
            String str5 = strArr[i2];
            if (!str5.equals(str) && ((z || !"passive".equals(str5)) && b(str5))) {
                di.a("LocationUtils", "loc:best_provider:" + str5);
                str2 = str5;
                break;
            }
            i2++;
        }
        boolean zL = l();
        if (str2 == null) {
            r rVarA2 = a(true, zL);
            if (rVarA2 != null) {
                return rVarA2;
            }
            r rVarF = f();
            if (rVarF != null) {
                return rVarF;
            }
            return null;
        }
        if (!zL && !k()) {
            di.a("LocationUtils", "loc:req:fail:po");
            return null;
        }
        if (!c()) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        hl hlVar = new hl(this, countDownLatch);
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = this.e;
                synchronized (obj) {
                    try {
                        if (!be.a().d()) {
                            this.f169i = hlVar;
                            this.f170j = countDownLatch;
                            try {
                                g();
                                try {
                                    if (this.a != null) {
                                        if (!b(str2)) {
                                            di.d("LocationUtils", "loc:req_err:provider_disabled:" + str2);
                                        } else if (c()) {
                                            this.a.requestLocationUpdates(str2, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 0.0f, hlVar, this.b.getLooper());
                                            di.a("LocationUtils", "loc:req_registered:" + str2);
                                        }
                                        a(countDownLatch);
                                        obj = obj;
                                        iHashCode = str2.hashCode();
                                        if (iHashCode != -792039641) {
                                            if (iHashCode != 102570) {
                                                if (iHashCode == 1843485230 && str2.equals("network")) {
                                                    b = 1;
                                                } else {
                                                    b = -1;
                                                }
                                            } else if (str2.equals("gps")) {
                                                b = 2;
                                            } else {
                                                b = -1;
                                            }
                                        } else if (str2.equals("passive")) {
                                            b = -1;
                                        }
                                        if (b != 0) {
                                            j2 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                                            if (b != 1 && b == 2) {
                                                j2 = 8000;
                                            }
                                        } else {
                                            j2 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
                                        }
                                        zAwait = countDownLatch.await(j2, TimeUnit.MILLISECONDS);
                                        jAbs = Math.abs(System.currentTimeMillis() - jCurrentTimeMillis) / 1000;
                                        if (zAwait) {
                                            rVar = this.c.get();
                                            if (rVar == null && rVar.b >= jCurrentTimeMillis) {
                                                di.a("LocationUtils", "loc:req_ok:time=" + jAbs + CmcdData.Factory.STREAMING_FORMAT_SS);
                                                a(hlVar, countDownLatch);
                                                synchronized (this.e) {
                                                    try {
                                                        if (this.f169i == hlVar) {
                                                            this.f169i = null;
                                                            this.f170j = null;
                                                        }
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                return rVar;
                                            }
                                            str3 = "LocationUtils";
                                            str4 = "loc:req:fail:latch_ok:no_fresh";
                                        } else {
                                            str3 = "LocationUtils";
                                            str4 = "loc:req_timeout:" + str2 + ":" + jAbs + CmcdData.Factory.STREAMING_FORMAT_SS;
                                        }
                                        di.d(str3, str4);
                                        rVarA = a(true, l());
                                        if (rVarA != null) {
                                            a(hlVar, countDownLatch);
                                            synchronized (this.e) {
                                                try {
                                                    if (this.f169i == hlVar) {
                                                        this.f169i = null;
                                                        this.f170j = null;
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            return rVarA;
                                        }
                                        if (str == null) {
                                            di.a("LocationUtils", "loc:req_retry");
                                            r rVarA3 = a(str2);
                                            a(hlVar, countDownLatch);
                                            synchronized (this.e) {
                                                try {
                                                    if (this.f169i == hlVar) {
                                                        this.f169i = null;
                                                        this.f170j = null;
                                                    }
                                                } catch (Throwable th3) {
                                                    throw th3;
                                                }
                                            }
                                            return rVarA3;
                                        }
                                        a(hlVar, countDownLatch);
                                        synchronized (this.e) {
                                            try {
                                                if (this.f169i == hlVar) {
                                                    this.f169i = null;
                                                    this.f170j = null;
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        return null;
                                    }
                                    di.d("LocationUtils", "loc:req_err:null_param");
                                    a(countDownLatch);
                                } catch (Throwable th5) {
                                    th = th5;
                                    try {
                                        di.d("LocationUtils", "loc:req_err:" + th.getMessage());
                                        a(countDownLatch);
                                    } catch (Throwable th6) {
                                        th = th6;
                                        throw th;
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                obj = obj;
                            }
                            iHashCode = str2.hashCode();
                            if (iHashCode != -792039641) {
                                if (iHashCode != 102570) {
                                    if (iHashCode == 1843485230) {
                                        b = 1;
                                    }
                                    b = -1;
                                } else if (str2.equals("gps")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                            } else if (str2.equals("passive")) {
                                b = -1;
                            }
                            if (b != 0) {
                                j2 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                                if (b != 1) {
                                    j2 = 8000;
                                }
                            } else {
                                j2 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
                            }
                            zAwait = countDownLatch.await(j2, TimeUnit.MILLISECONDS);
                            jAbs = Math.abs(System.currentTimeMillis() - jCurrentTimeMillis) / 1000;
                            if (zAwait) {
                                rVar = this.c.get();
                                if (rVar == null) {
                                }
                                str3 = "LocationUtils";
                                str4 = "loc:req:fail:latch_ok:no_fresh";
                            } else {
                                str3 = "LocationUtils";
                                str4 = "loc:req_timeout:" + str2 + ":" + jAbs + CmcdData.Factory.STREAMING_FORMAT_SS;
                            }
                            di.d(str3, str4);
                            rVarA = a(true, l());
                            if (rVarA != null) {
                                a(hlVar, countDownLatch);
                                synchronized (this.e) {
                                    if (this.f169i == hlVar) {
                                        this.f169i = null;
                                        this.f170j = null;
                                    }
                                    return rVarA;
                                }
                            }
                            if (str == null) {
                                di.a("LocationUtils", "loc:req_retry");
                                r rVarA4 = a(str2);
                                a(hlVar, countDownLatch);
                                synchronized (this.e) {
                                    if (this.f169i == hlVar) {
                                        this.f169i = null;
                                        this.f170j = null;
                                    }
                                    return rVarA4;
                                }
                            }
                            a(hlVar, countDownLatch);
                            synchronized (this.e) {
                                if (this.f169i == hlVar) {
                                    this.f169i = null;
                                    this.f170j = null;
                                }
                                return null;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        obj = obj;
                    }
                }
                a(hlVar, countDownLatch);
                synchronized (this.e) {
                    try {
                        if (this.f169i == hlVar) {
                            this.f169i = null;
                            this.f170j = null;
                        }
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
                return null;
            } catch (Throwable th10) {
                a(hlVar, countDownLatch);
                synchronized (this.e) {
                    try {
                        if (this.f169i == hlVar) {
                            this.f169i = null;
                            this.f170j = null;
                        }
                        throw th10;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            }
        } catch (InterruptedException e) {
            di.d("LocationUtils", "loc:err:interrupted:" + e.getMessage());
            Thread.currentThread().interrupt();
            a(hlVar, countDownLatch);
            synchronized (this.e) {
                try {
                    if (this.f169i == hlVar) {
                        this.f169i = null;
                        this.f170j = null;
                    }
                    return null;
                } catch (Throwable th12) {
                    throw th12;
                }
            }
        }
    }

    private r a(boolean z, boolean z2) {
        String str;
        try {
            Location location = null;
            for (String str2 : l) {
                try {
                    if (b(str2)) {
                        try {
                            Location locationA = a(this.a, str2, z2);
                            if (locationA != null) {
                                di.a("LocationUtils", "loc:lk:" + str2 + ":ok");
                            }
                            if (locationA != null) {
                                if (location != null) {
                                    long time = locationA.getTime() - location.getTime();
                                    if (time <= 120000) {
                                        if (time >= -120000) {
                                            float accuracy = locationA.getAccuracy() - location.getAccuracy();
                                            if (accuracy < 0.0f || (time > 0 && accuracy <= 200.0f)) {
                                            }
                                        }
                                    }
                                }
                                location = locationA;
                            }
                        } catch (Throwable th) {
                            th = th;
                            di.d("LocationUtils", "loc:lk:" + str2 + ":err:" + th.getMessage());
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (location != null) {
                long jAbs = Math.abs(System.currentTimeMillis() - location.getTime());
                str = ((jAbs < 40000) || (jAbs < 300000)) ? "loc:lk:null" : "loc:lk:old:age=" + jAbs + "ms";
                di.a("LocationUtils", "loc:lk:valid:age=" + jAbs + "ms,provider=" + location.getProvider());
                return a(location);
            }
            di.a("LocationUtils", str);
        } catch (Throwable th3) {
            di.d("LocationUtils", "loc:lk:err:" + th3.getMessage());
        }
        return null;
    }

    private void a(LocationListener locationListener) {
        try {
            LocationManager locationManager = this.a;
            if (locationManager == null || locationListener == null) {
                return;
            }
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            di.d("LocationUtils", "loc:err:remove_updates:" + th.getMessage());
        }
    }

    private void a(LocationListener locationListener, CountDownLatch countDownLatch) {
        try {
            a(locationListener);
            a(countDownLatch);
        } catch (Throwable th) {
            di.d("LocationUtils", "loc:err:cleanup:" + th.getMessage());
        }
    }

    public static /* synthetic */ void a(hk hkVar) {
        String str;
        boolean zL = hkVar.l();
        r rVarA = null;
        try {
            di.a("LocationUtils", "loc:bg:start request");
            rVarA = hkVar.a((String) null);
            if (rVarA != null) {
                hkVar.b(rVarA);
                str = "loc:bg:ok";
            } else {
                str = "loc:bg:failed";
            }
            di.a("LocationUtils", str);
        } catch (Throwable th) {
            try {
                di.d("LocationUtils", "loc:bg:err:" + th.getMessage());
            } finally {
                hkVar.a(rVarA, zL);
                di.a("LocationUtils", "loc:bg:done");
            }
        }
    }

    private static void a(hp hpVar, r rVar) {
        if (hpVar == null) {
            return;
        }
        try {
            hpVar.a(rVar);
        } catch (Throwable th) {
            di.d("LocationUtils", "loc:cb:err:" + th.getMessage());
        }
    }

    private void a(hp hpVar, boolean z, boolean z2) {
        if (be.a().d()) {
            return;
        }
        synchronized (this.e) {
            if (hpVar != null) {
                try {
                    this.f168h.add(new hq(hpVar, z2));
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                this.f167g = true;
            }
            if (this.f) {
                di.a("LocationUtils", "loc:bg:skip:running");
                return;
            }
            this.f = true;
            if (ei.a().a(new hm(this), ep.LIGHT_TASK)) {
                return;
            }
            di.d("LocationUtils", "loc:bg:submit_fail");
            a((r) null);
        }
    }

    private void a(r rVar) {
        a((r) null, l());
    }

    private void a(r rVar, boolean z) {
        r rVarH;
        boolean z2;
        ArrayList<hq> arrayList;
        boolean z3;
        r rVar2;
        while (true) {
            synchronized (this.e) {
                try {
                    rVarH = null;
                    z2 = false;
                    if (be.a().d() || rVar != null || !this.f167g || z) {
                        arrayList = new ArrayList(this.f168h);
                        this.f168h.clear();
                        this.f167g = false;
                        this.f = false;
                        z3 = false;
                    } else {
                        arrayList = null;
                        z3 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z3) {
                if (be.a().d()) {
                    return;
                }
                for (hq hqVar : arrayList) {
                    if (rVar == null && hqVar.b) {
                        if (!z2) {
                            rVarH = h();
                            z2 = true;
                        }
                        rVar2 = rVarH;
                    } else {
                        rVar2 = rVarH;
                        rVarH = rVar;
                    }
                    a(hqVar.a, rVarH);
                    rVarH = rVar2;
                }
                return;
            }
            if (ei.a().a(new hn(this), ep.LIGHT_TASK)) {
                return;
            }
            di.d("LocationUtils", "loc:bg:rerun_submit_fail");
            rVar = null;
            z = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(CountDownLatch countDownLatch) {
        if (countDownLatch != null) {
            try {
                if (countDownLatch.getCount() > 0) {
                    countDownLatch.countDown();
                }
            } catch (Throwable th) {
                di.d("LocationUtils", "loc:signal:err:" + th.getMessage());
            }
        }
    }

    public final void a(boolean z, ga gaVar) {
        if (be.a().d()) {
            return;
        }
        if (j()) {
            a((hp) gaVar, z, true);
        } else {
            a(gaVar, h());
        }
    }
}
