package cn.jiguang.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import cn.jiguang.af.i;
import cn.jiguang.ah.e;
import cn.jiguang.android.BuildConfig;
import cn.jiguang.android.IDataShare;
import cn.jiguang.aq.b;
import cn.jiguang.ar.c;
import cn.jiguang.ar.f;
import cn.jiguang.ar.k;
import cn.jiguang.ar.q;
import cn.jiguang.dy.JDynamicLoadBase;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.e.m;
import cn.jiguang.internal.JConstants;
import cn.jiguang.q.d;
import cn.jiguang.q.h;
import cn.jiguang.z.j;
import cn.jpush.android.service.DataShare;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.PushReceiver;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static String a = ".permission.JPUSH_MESSAGE";
    public static String b = "ebf15037";
    public static String c = "5.6.0";
    public static int d = 50600;
    public static String e = "";
    public static Boolean f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Integer f1g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f2h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Date f3i = f.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f4j = k.b(new byte[]{85, 118, 97, 33, 60, 84, 32, 0, 98, 46, 73, 85, 85, 116, 18, 44});

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static List<String> f5k;
    public static boolean l;
    private static final Object m;
    private static boolean n;
    private static ServiceConnection o;

    /* JADX INFO: renamed from: cn.jiguang.a.a$a, reason: collision with other inner class name */
    public static class C0008a extends b {
        Context a;
        boolean b;
        String c;
        Bundle d;

        public C0008a(Context context, boolean z, String str, Bundle bundle) {
            this.a = context;
            this.b = z;
            this.c = str;
            this.d = c.a(bundle);
            this.f60h = "JCoreGlobal";
        }

        private Bundle b(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("is_auth", cn.jiguang.ar.b.a());
            bundle.putBoolean("had_auth", cn.jiguang.ar.b.b());
            bundle.putBoolean("had_init", JConstants.isCallInit.get());
            bundle.putBoolean(DownloadService.KEY_FOREGROUND, cn.jiguang.v.b.b.get());
            cn.jiguang.r.f.c("JCoreGobal", "addAuthToBundle hadAuth=" + cn.jiguang.ar.b.b() + " auth=" + cn.jiguang.ar.b.a() + "  isCallInit=" + JConstants.isCallInit.get() + " isForeGround=" + cn.jiguang.v.b.b.get());
            return bundle;
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            Bundle bundle;
            String str = "tcp_a1";
            try {
                a(this.d);
                if (!cn.jiguang.ar.b.a() && !a.f5k.contains(this.c)) {
                    cn.jiguang.r.f.l("JCoreGobal", "user don't auth, so return init");
                    return;
                }
                if (!this.b) {
                    if (a.a(this.a, this.d)) {
                        this.d = b(this.d);
                        this.d = cn.jiguang.q.f.c.a(this.a).a(this.d);
                        cn.jiguang.r.f.c("JCoreGobal", "do action: " + this.c + ", " + cn.jiguang.q.f.a(this.d) + ", bundle=" + this.d);
                        d.a().a(this.a, this.c, this.d);
                        return;
                    }
                    return;
                }
                cn.jiguang.r.f.c("JCoreGobal", "inService do action: " + this.c + ", " + cn.jiguang.q.f.a(this.d) + ", bundle=" + this.d);
                e.c(this.a);
                if (this.c.equals("tcp_a1") || this.c.equals("tcp_a28")) {
                    cn.jiguang.f.b.d(cn.jiguang.ar.b.a());
                    cn.jiguang.f.b.b(this.a);
                }
                if (this.c.equals("a5")) {
                    cn.jiguang.z.c.a().a(this.a, 2001, 1, "");
                    l.a(this.a, (g<?>[]) new g[]{g.ac().a(Boolean.TRUE)});
                    String string = this.d.getString("appkey");
                    if (TextUtils.isEmpty(string)) {
                        cn.jiguang.z.c.a().a(this.a, 0, 10003, cn.jiguang.ae.d.a(10003));
                        return;
                    }
                    String strB = cn.jiguang.q.a.b(this.a);
                    if (!TextUtils.isEmpty(strB) && !strB.equals(string)) {
                        cn.jiguang.z.c.a().a(this.a, 0, 10002, cn.jiguang.ae.d.a(10002));
                        return;
                    }
                    cn.jiguang.ar.a.f(this.a);
                    JConstants.APP_KEY = string;
                    cn.jiguang.f.b.d(cn.jiguang.ar.b.a());
                    cn.jiguang.f.b.b(this.a);
                    if (cn.jiguang.z.d.a(this.a)) {
                        str = "tcp_a24";
                    } else {
                        String strB2 = cn.jiguang.d.a.b(this.a);
                        if (!TextUtils.isEmpty(strB2)) {
                            cn.jiguang.z.c.a().a(this.a, 2001, 0, strB2);
                        }
                    }
                    this.c = str;
                } else if (this.c.equals("tcp_a23")) {
                    cn.jiguang.z.c.a().a(this.a, DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, 0, "success");
                } else if (this.c.equals("a6")) {
                    h.a(this.a);
                } else if (TextUtils.equals(this.c, "a8")) {
                    Bundle bundle2 = this.d;
                    if (bundle2 != null) {
                        cn.jiguang.ar.b.d(this.a, bundle2.getBoolean("enable_auto_wakeup"));
                    }
                } else if (TextUtils.equals(this.c, "a11")) {
                    Bundle bundle3 = this.d;
                    if (bundle3 != null) {
                        cn.jiguang.ar.b.f(this.a, bundle3.getBoolean("enable_ci_priority"));
                    }
                } else if (TextUtils.equals(this.c, "a9")) {
                    Bundle bundle4 = this.d;
                    if (bundle4 != null) {
                        cn.jiguang.ar.b.e(this.a, bundle4.getBoolean("enable_dy"));
                    }
                } else if (this.c.equals("a7")) {
                    cn.jiguang.f.b.a(this.d);
                } else if (this.c.equals("a10")) {
                    cn.jiguang.i.a.a(this.a, "GET_ANDROID_ID", this.d);
                } else if (this.c.equals("tcp_set_country")) {
                    a.d(this.a, this.d);
                } else if (TextUtils.equals(this.c, "a13") && (bundle = this.d) != null) {
                    cn.jiguang.r.a.a(this.a, bundle);
                }
                int iA = a.a(this.a);
                if (iA == 0) {
                    d.a().b(this.a, this.c, this.d);
                } else if (iA > 0) {
                    cn.jiguang.z.c.a().a(this.a, 2002, iA, cn.jiguang.ae.d.a(iA));
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.l("JCoreGobal", "do action error: action: " + this.c + " bundle=" + this.d);
                StringBuilder sb = new StringBuilder();
                sb.append("do action error:");
                sb.append(th.getMessage());
                cn.jiguang.r.f.l("JCoreGobal", sb.toString());
            }
        }

        private void a(Bundle bundle) {
            if (bundle != null) {
                if (bundle.containsKey("is_auth")) {
                    boolean z = bundle.getBoolean("is_auth", true);
                    boolean z2 = bundle.getBoolean("had_auth", true);
                    cn.jiguang.r.f.c("JCoreGobal", "setAuthFormBundle：auth=" + z + " hadAuth=" + z2);
                    cn.jiguang.ar.b.a(z, z2);
                    cn.jiguang.f.b.d(z);
                }
                if (bundle.containsKey("had_init")) {
                    boolean z3 = bundle.getBoolean("had_init");
                    cn.jiguang.r.f.c("JCoreGobal", "setAuthFormBundle hadInit =" + z3);
                    JConstants.isCallInit.set(z3);
                }
                if (bundle.containsKey(DownloadService.KEY_FOREGROUND)) {
                    boolean z4 = bundle.getBoolean(DownloadService.KEY_FOREGROUND);
                    cn.jiguang.r.f.c("JCoreGobal", "isForeGround  =" + z4);
                    cn.jiguang.v.b.b.set(z4);
                }
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f5k = arrayList;
        arrayList.add("a7");
        f5k.add("a8");
        f5k.add("set_auth");
        f5k.add("set_wake_enable");
        f5k.add("a4");
        m = new Object();
        o = new ServiceConnection() { // from class: cn.jiguang.a.a.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
                cn.jiguang.r.f.c("JCoreGobal", "action - onServiceConnected, ComponentName:" + componentName);
                try {
                    cn.jiguang.v.b.d(new b("onServiceConnected-" + componentName) { // from class: cn.jiguang.a.a.1.1
                        @Override // cn.jiguang.aq.b
                        public void a() {
                            try {
                                cn.jiguang.r.f.f("JCoreGobal", "Remote Service bind success.");
                                DataShare.init(IDataShare.Stub.asInterface(iBinder), d.a(cn.jiguang.ar.d.a(null)));
                                a.d();
                            } catch (Throwable th) {
                                cn.jiguang.r.f.l("JCoreGobal", "onServiceConnected run e:" + th);
                            }
                        }
                    });
                } catch (Throwable th) {
                    cn.jiguang.r.f.l("JCoreGobal", "onServiceConnected e:" + th);
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                cn.jiguang.r.f.c("JCoreGobal", "action - onServiceDisconnected, ComponentName:" + componentName);
                a.l = false;
            }
        };
    }

    public static int a(Context context) {
        synchronized (m) {
            try {
                Integer num = f1g;
                if (num != null) {
                    return num.intValue();
                }
                if (context == null) {
                    cn.jiguang.r.f.m("JCoreGobal", "init failed, context is null");
                    return 1000;
                }
                d(context);
                if (cn.jiguang.ar.a.b(context)) {
                    d();
                }
                cn.jiguang.r.f.h("JCoreGobal", "service process init - jcore, SdkVersion:" + c + ", build id:" + BuildConfig.Build_ID + " build type:" + BuildConfig.BUILD_TYPE);
                JConstants.getAppContext(context);
                Context applicationContext = context.getApplicationContext();
                cn.jiguang.f.b.a(applicationContext);
                int iE = cn.jiguang.q.a.e(applicationContext);
                if (iE != 0) {
                    return iE;
                }
                int iF = cn.jiguang.q.a.f(applicationContext);
                if (iF != 0) {
                    f1g = -1;
                    return iF;
                }
                cn.jiguang.q.c.a();
                e(applicationContext);
                f1g = 0;
                cn.jiguang.aa.a.a().a(applicationContext);
                return f1g.intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(Context context) {
        if (n) {
            return;
        }
        n = true;
        cn.jiguang.v.a.a(context);
        if (b()) {
            try {
                JDynamicLoadBase.getInstance().updatePluin(cn.jiguang.ar.d.a(), 1, "", cn.jiguang.q.l.b.a());
            } catch (Throwable unused) {
                cn.jiguang.r.f.i("JCoreGobal", "u p call failed");
            }
        }
        i.a(context);
        cn.jiguang.af.h.a().b(context);
        cn.jiguang.b.a.a().e(context);
        if (!((Boolean) l.a(context, g.az())).booleanValue()) {
            cn.jiguang.r.b.b(context);
        }
        cn.jiguang.ar.b.a(context);
        cn.jiguang.ah.c.a().b();
        cn.jiguang.ah.d.a().b();
        cn.jiguang.ah.b.a().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d() {
        l = true;
        cn.jiguang.d.a.a().sendCurrentState();
    }

    private static void e(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            PushReceiver pushReceiver = new PushReceiver();
            if (Build.VERSION.SDK_INT < 28) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            q.a(context, pushReceiver, intentFilter, context.getPackageName() + a, null, false);
        } catch (Throwable th) {
            cn.jiguang.r.f.l("JCoreGobal", "registerPushReceiver fail:" + th);
        }
    }

    public static void a(Context context, String str, Bundle bundle) {
        try {
            Context contextA = cn.jiguang.ar.d.a(context);
            String strC = d.c(contextA);
            cn.jiguang.r.f.c("JCoreGobal", "serviceName is " + strC);
            if (cn.jiguang.q.c.a().e() || cn.jiguang.q.c.a().d()) {
                if (TextUtils.isEmpty(strC)) {
                    cn.jiguang.r.f.n("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService. Otherwise no service");
                    return;
                }
            }
            String strA = cn.jiguang.ar.a.a(contextA);
            cn.jiguang.r.f.c("JCoreGobal", "curProcessName is " + strA);
            if (!TextUtils.isEmpty(strC)) {
                String strA2 = d.a(contextA);
                cn.jiguang.r.f.c("JCoreGobal", "curProcessName is " + strA + ", remoteProcessName is " + strA2);
                if (!TextUtils.isEmpty(strC) && contextA.getPackageName().equals(strA)) {
                    cn.jiguang.aq.d.a("MAIN_IPC_ACTION_TASK", new C0008a(contextA, false, str, bundle));
                    return;
                } else if (TextUtils.isEmpty(strA) || !strA.equals(strA2)) {
                    return;
                }
            } else if (!contextA.getPackageName().equals(strA)) {
                return;
            }
            b(contextA, str, bundle);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JCoreGobal", "sendToServiceAction failed, " + th.getMessage());
        }
    }

    public static void c(Context context) {
        try {
            cn.jiguang.r.f.f("JCoreGobal", "unRegisterCommonService start");
            context.unbindService(o);
            String strC = d.c(context);
            if (TextUtils.isEmpty(strC)) {
                cn.jiguang.r.f.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
                return;
            }
            Intent intent = new Intent(JConstants.USER_SERVICE_ACTION);
            intent.setClassName(context, strC);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
            cn.jiguang.r.f.f("JCoreGobal", "unRegisterCommonService end");
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JCoreGobal", "unregister service failed, " + th.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00a9 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:5:0x000b, B:8:0x0026, B:10:0x0065, B:11:0x0083, B:14:0x0099, B:16:0x00a9, B:18:0x00bf, B:19:0x00db, B:12:0x0087, B:13:0x008d), top: B:22:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00bf A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:5:0x000b, B:8:0x0026, B:10:0x0065, B:11:0x0083, B:14:0x0099, B:16:0x00a9, B:18:0x00bf, B:19:0x00db, B:12:0x0087, B:13:0x008d), top: B:22:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00db A[Catch: all -> 0x00e0, TRY_LEAVE, TryCatch #0 {all -> 0x00e0, blocks: (B:5:0x000b, B:8:0x0026, B:10:0x0065, B:11:0x0083, B:14:0x0099, B:16:0x00a9, B:18:0x00bf, B:19:0x00db, B:12:0x0087, B:13:0x008d), top: B:22:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public static void d(Context context) {
        b bVar;
        if (context == null) {
            return;
        }
        cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug");
        try {
            if (((Integer) l.a(context, g.aM())).intValue() == 1) {
                cn.jiguang.r.f.l("JCoreGobal", "setInternalDebug currentTime: " + System.currentTimeMillis() + " expireTime: " + l.a(context, g.aO()));
                if (System.currentTimeMillis() > ((Long) l.a(context, g.aO())).longValue()) {
                    l.a(context, (g<?>[]) new g[]{g.aM().a(0)});
                    m.b(context, 2);
                    cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug is expire!");
                    bVar = new b() { // from class: cn.jiguang.a.a.2
                        @Override // cn.jiguang.aq.b
                        public void a() {
                            cn.jiguang.r.e.a();
                        }
                    };
                } else {
                    cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug open");
                    f2h = true;
                }
                if (((Integer) l.a(context, g.aN())).intValue() == 1) {
                    if (System.currentTimeMillis() > ((Long) l.a(context, g.aO())).longValue()) {
                        cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug open");
                        JConstants.CMD_TO_PRINT_ALL_LOG = true;
                    } else {
                        l.a(context, (g<?>[]) new g[]{g.aN().a(0)});
                        m.b(context, 2);
                        JConstants.CMD_TO_PRINT_ALL_LOG = false;
                        cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug is expire!");
                    }
                }
            }
            cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug close and delete log file");
            bVar = new b() { // from class: cn.jiguang.a.a.3
                @Override // cn.jiguang.aq.b
                public void a() {
                    cn.jiguang.r.e.a();
                }
            };
            cn.jiguang.aq.d.a("FUTURE_TASK", bVar);
            if (((Integer) l.a(context, g.aN())).intValue() == 1) {
                if (System.currentTimeMillis() > ((Long) l.a(context, g.aO())).longValue()) {
                    cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug open");
                    JConstants.CMD_TO_PRINT_ALL_LOG = true;
                } else {
                    l.a(context, (g<?>[]) new g[]{g.aN().a(0)});
                    m.b(context, 2);
                    JConstants.CMD_TO_PRINT_ALL_LOG = false;
                    cn.jiguang.r.f.c("JCoreGobal", "setInternalDebug is expire!");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void e(Context context, Bundle bundle) {
        String str;
        String strC = d.c(context);
        if (TextUtils.isEmpty(strC)) {
            cn.jiguang.r.f.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
            return;
        }
        if (DataShare.isBinding()) {
            cn.jiguang.r.f.c("JCoreGobal", "is binding service");
            return;
        }
        try {
            Intent intent = new Intent();
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            intent.setClass(context, Class.forName(strC));
            if (!context.bindService(intent, o, 1)) {
                cn.jiguang.r.f.a("JCoreGobal", "Remote Service bind failed");
            } else {
                cn.jiguang.r.f.a("JCoreGobal", "Remote Service on binding...");
                DataShare.setBinding();
            }
        } catch (SecurityException unused) {
            str = "Remote Service bind failed caused by SecurityException!";
            cn.jiguang.r.f.j("JCoreGobal", str);
        } catch (Throwable th) {
            str = "Remote Service bind failed :" + th;
            cn.jiguang.r.f.j("JCoreGobal", str);
        }
    }

    public static void a(Context context, boolean z, long j2) {
        a(context, z, j2, 0L, 0, false);
    }

    public static void b(Context context, String str, Bundle bundle) {
        cn.jiguang.aq.d.a("IPC_ACTION_TASK", new C0008a(context, true, str, bundle));
    }

    private static void c(Context context, Bundle bundle) {
        String strC = d.c(context);
        if (TextUtils.isEmpty(strC)) {
            cn.jiguang.r.f.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
            return;
        }
        try {
            Intent intent = new Intent(context.getApplicationContext(), Class.forName(strC));
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            context.startService(intent);
            cn.jiguang.r.f.c("JCoreGobal", "start common service");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context, Bundle bundle) {
        cn.jiguang.r.f.c("JCoreGobal", "setCountry...bundle=" + bundle);
        long jC = cn.jiguang.x.c.c(context);
        String string = bundle.getString("sdk_type");
        if (TextUtils.isEmpty(string)) {
            string = JConstants.SDK_TYPE;
        }
        String str = string;
        String string2 = bundle.getString("set_country");
        if (TextUtils.isEmpty(string2)) {
            cn.jiguang.r.f.m("JCoreGobal", "setCountry is empty");
            return;
        }
        cn.jiguang.r.f.d("JCoreGobal", "setCountry - action:" + string2);
        l.a(context, (g<?>[]) new g[]{g.W().a(string2)});
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(8192);
        bVar.a(string2);
        j.a().a(context, jC, 41, 1, bVar.b(), str, 10000L);
    }

    public static void a(Context context, boolean z, long j2, long j3, int i2, boolean z2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", z);
            bundle.putLong("delay_time", j2);
            if (z2) {
                if (j3 > cn.jiguang.z.h.d || j3 < 3000) {
                    cn.jiguang.r.f.c("JCoreGobal", "set  heartbeatTimeOut=" + j3 + " need force change to default value=" + cn.jiguang.z.h.d);
                    j3 = cn.jiguang.z.h.d;
                }
                if (i2 > cn.jiguang.z.h.c || i2 < 1) {
                    cn.jiguang.r.f.c("JCoreGobal", "set  heartbeatTimeOutCount=" + i2 + " need force change to default value=" + cn.jiguang.z.h.c);
                    i2 = cn.jiguang.z.h.c;
                }
                bundle.putInt("heartbeat_time_out_count", i2);
                bundle.putLong("heartbeat_time_out", j3);
            }
            cn.jiguang.r.f.d("JCoreGobal", " sendRtcToTcp  bundle=" + bundle);
            a(context, "tcp_a2", bundle);
        } catch (Throwable th) {
            cn.jiguang.r.f.j("JCoreGobal", "sendHeartBeat error:" + th);
        }
    }

    public static boolean b() {
        return false;
    }

    public static boolean a() {
        Integer num;
        Boolean bool = f;
        return (bool != null && bool.booleanValue()) || ((num = f1g) != null && num.intValue() == 0);
    }

    public static boolean a(Context context, Bundle bundle) {
        synchronized (m) {
            try {
                Boolean bool = f;
                if (bool != null) {
                    return bool.booleanValue();
                }
                Log.d("JCallback", "cb:3rHevd6e3qbes9693oXepN6J3offpd673rPevd+p3qDeit6T3onfod6d3pTeid6n3p3ek96K3r7est+i36nevt6y3pfeht623rPel96o3rjetd6D36Heud6d3qrend6n3prevd6G3rneit663pXfod6d3pTend+j3prevd6C3rzetN6836neu9613oPeid6k3preut6Z3qfend663onepN6d3oTekd6k3p3eut6V3rfend6E3pHfpt6d3qreid+m3p3eqt6J360=");
                if (context == null) {
                    cn.jiguang.r.f.m("JCoreGobal", "init failed,context is null");
                    return false;
                }
                d(context);
                JConstants.getAppContext(context);
                cn.jiguang.r.f.h("JCoreGobal", "main process init - jcore, SdkVersion:" + c + ", build id:" + BuildConfig.Build_ID + " build type:" + BuildConfig.BUILD_TYPE + " git hash:" + b);
                Context applicationContext = context.getApplicationContext();
                cn.jiguang.f.b.a(applicationContext);
                cn.jiguang.q.c.a();
                String strC = d.c(applicationContext);
                if ((cn.jiguang.q.c.a().e() || cn.jiguang.q.c.a().d()) && TextUtils.isEmpty(strC)) {
                    f = Boolean.FALSE;
                    cn.jiguang.r.f.n("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService. Otherwise no service");
                    return false;
                }
                try {
                    cn.jiguang.b.a.a().b();
                } catch (Throwable unused) {
                }
                i.a(applicationContext);
                c(applicationContext, bundle);
                e(applicationContext, bundle);
                Boolean bool2 = Boolean.TRUE;
                f = bool2;
                return bool2.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
