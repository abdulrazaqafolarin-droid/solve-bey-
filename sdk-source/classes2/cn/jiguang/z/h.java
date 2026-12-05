package cn.jiguang.z;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import cn.jiguang.ar.n;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.local.JPushConstants;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h {
    public static int a = 290;
    public static int b = 30;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SparseIntArray f310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile AtomicReference<cn.jiguang.x.h> f311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f313k;
    private boolean l;
    private int m;
    private volatile boolean n;
    private int o;
    private long p;
    private boolean q;
    private boolean r;
    private Context s;
    private boolean t;
    private final AtomicBoolean u;
    private cn.jiguang.ad.a v;
    private boolean w;
    private int x;
    private int y;
    public static long d = 10000;
    private static AtomicReference<Long> e = new AtomicReference<>(Long.valueOf(d));
    public static int c = 2;
    private static AtomicReference<Integer> f = new AtomicReference<>(Integer.valueOf(c));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f309g = new AtomicInteger(0);

    public class a extends cn.jiguang.aq.b {
        private Context b;
        private String c;
        private Bundle d;

        public a(Context context, String str, Bundle bundle) {
            this.b = context;
            this.c = str;
            this.d = bundle;
            this.f60h = "TcpManager";
        }

        private int a(String str) {
            return JPushConstants.SDK_TYPE.equals(str) ? 1 : 0;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002c  */
        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
        private void b() {
            String str;
            Bundle bundle;
            int iA;
            if (cn.jiguang.d.a.a(JPushConstants.SDK_TYPE)) {
                Integer numM = cn.jiguang.d.a.m(this.b);
                if (numM == null || numM.intValue() < 590) {
                    h.a(1);
                    str = "updateInitSdkTypeState: JPush version < 590, try set currentInitSdkTypeState to JPUSH";
                }
                bundle = this.d;
                if (bundle != null) {
                    iA = bundle.getInt("jg_init_sdk_type_int", -1);
                    if (iA < 0) {
                        iA = a(this.d.getString("jg_init_sdk_type", ""));
                    }
                    cn.jiguang.r.f.c("JCoreTCPManager", "updateInitSdkTypeState: newState=" + iA + ", currentState=" + h.a());
                    h.a(iA);
                    StringBuilder sb = new StringBuilder();
                    sb.append("updateInitSdkTypeState: currentState after update=");
                    sb.append(h.a());
                    cn.jiguang.r.f.c("JCoreTCPManager", sb.toString());
                }
            }
            str = "updateInitSdkTypeState: No JDispatchActionSdkType branch";
            cn.jiguang.r.f.c("JCoreTCPManager", str);
            bundle = this.d;
            if (bundle != null) {
                iA = bundle.getInt("jg_init_sdk_type_int", -1);
                if (iA < 0) {
                    iA = a(this.d.getString("jg_init_sdk_type", ""));
                }
                cn.jiguang.r.f.c("JCoreTCPManager", "updateInitSdkTypeState: newState=" + iA + ", currentState=" + h.a());
                h.a(iA);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("updateInitSdkTypeState: currentState after update=");
                sb2.append(h.a());
                cn.jiguang.r.f.c("JCoreTCPManager", sb2.toString());
            }
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            h hVar;
            long j2;
            h hVar2;
            int i2;
            try {
                if (this.c.equals("tcp_a1")) {
                    cn.jiguang.i.a.a(this.b, "tcp_a1", null);
                }
                if (this.c.equals("tcp_a1") || this.c.equals("tcp_a28")) {
                    int iA = h.a();
                    b();
                    if (!h.this.p()) {
                        if (iA == h.a() || !h.this.q) {
                            return;
                        }
                        h.this.t();
                        return;
                    }
                    cn.jiguang.ah.e.a(this.b, this.d);
                    hVar = h.this;
                } else if (this.c.equals("tcp_a3") || this.c.equals("tcp_a4") || this.c.equals("tcp_a20")) {
                    if (!h.this.p()) {
                        byte[] byteArray = this.d.getByteArray("body");
                        int i3 = this.d.getInt("cmd", -1);
                        int i4 = this.d.getInt("ver", -1);
                        long j3 = this.d.getLong("rid", -1L);
                        String string = this.d.getString("sdk_type");
                        cn.jiguang.r.f.c("JCoreTCPManager", "send data,cmd:" + i3 + ",ver:" + i4 + ",rid:" + j3 + ",body size:" + byteArray.length);
                        if (i3 >= 0 && i4 >= 0 && j3 >= 0) {
                            if (this.c.equals("tcp_a3")) {
                                j.a().a(this.b, j3, i3, i4, byteArray, string);
                                return;
                            }
                            if (this.c.equals("tcp_a20")) {
                                long j4 = this.d.getLong("uid", 0L);
                                if (j4 == 0) {
                                    cn.jiguang.r.f.i("JCoreTCPManager", "share response uid is 0");
                                    return;
                                }
                                j2 = j4;
                            } else {
                                j2 = 0;
                            }
                            int iA2 = h.b().d().e().a(cn.jiguang.ab.b.a(this.b, i3, i4, j3, byteArray, j2));
                            if (iA2 != 0) {
                                cn.jiguang.x.c.b.a(this.b, 1500, "code:" + iA2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    cn.jiguang.r.f.c("JCoreTCPManager", "send data failed:tcp breaked,will restart");
                    hVar = h.this;
                } else {
                    if (this.c.equals("tcp_a5")) {
                        Bundle bundle = this.d;
                        if (bundle != null) {
                            byte[] byteArray2 = bundle.getByteArray("body");
                            int i5 = this.d.getInt("cmd", -1);
                            int i6 = this.d.getInt("ver", -1);
                            long j5 = this.d.getLong("rid", -1L);
                            String string2 = this.d.getString("sdk_type");
                            long j6 = this.d.getLong("timeout");
                            cn.jiguang.r.f.c("JCoreTCPManager", "send quest,cmd:" + i5 + ",ver:" + i6 + ",rid:" + j5 + ",body size:" + byteArray2.length);
                            if (i5 >= 0 && i6 >= 0 && j5 >= 0 && !TextUtils.isEmpty(string2)) {
                                j.a().a(this.b, j5, i5, i6, byteArray2, string2, j6);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int i7 = 0;
                    if (this.c.equals("tcp_a19")) {
                        Bundle bundle2 = this.d;
                        if (bundle2 != null) {
                            h.this.l = bundle2.getBoolean("connect_state", false);
                            i7 = this.d.getInt("connect_instance_id", 0);
                            i2 = this.d.getInt("connect_code", 0);
                        } else {
                            i2 = 0;
                        }
                        h.this.a(i7, i2);
                        return;
                    }
                    if (this.c.equals("tcp_a11")) {
                        cn.jiguang.r.f.d("JCoreTCPManager", "resgiter success:" + cn.jiguang.d.a.b(this.b));
                        cn.jiguang.ar.a.f(this.b);
                        c cVarA = c.a();
                        Context context = this.b;
                        cVarA.a(context, 0, 0, cn.jiguang.d.a.b(context));
                        cn.jiguang.i.a.a(this.b, "on_register", null);
                        return;
                    }
                    if (this.c.equals("tcp_a10")) {
                        h.this.k();
                        return;
                    }
                    if (this.c.equals("tcp_a9")) {
                        h.this.g(this.b);
                        return;
                    }
                    if (this.c.equals("tcp_a8")) {
                        h.this.e(this.b);
                        return;
                    }
                    if (this.c.equals("tcp_a30")) {
                        h.this.a(this.b, this.d);
                        return;
                    }
                    if (this.c.equals("tcp_a23")) {
                        h.this.m();
                        return;
                    }
                    if (this.c.equals("tcp_a2")) {
                        g.a().a(this.b, false);
                        h.this.a(this.d);
                        return;
                    }
                    if (this.c.equals("tcp_a13")) {
                        cn.jiguang.r.f.d("JCoreTCPManager", "resgiter failed");
                        Bundle bundle3 = this.d;
                        if (bundle3 != null) {
                            int i8 = bundle3.getInt("resCode", 0);
                            h.this.f313k = i8;
                            cn.jiguang.x.c.a(this.b, i8);
                            return;
                        }
                        return;
                    }
                    if (this.c.equals("tcp_a12")) {
                        cn.jiguang.r.f.d("JCoreTCPManager", "login failed");
                        Bundle bundle4 = this.d;
                        if (bundle4 != null) {
                            h.this.b(bundle4.getInt("resCode", 0));
                            return;
                        }
                        return;
                    }
                    if (!this.c.equals("tcp_a14")) {
                        if (this.c.equals("tcp_a15")) {
                            h.this.b(this.d);
                            return;
                        }
                        if (this.c.equals("tcp_a16")) {
                            h.this.c(this.d);
                            return;
                        }
                        if (this.c.equals("tcp_a17")) {
                            hVar2 = h.this;
                        } else if (this.c.equals("tcp_a26")) {
                            cn.jiguang.r.f.c("JCoreTCPManager", "check heartbeat status");
                            hVar2 = h.this;
                        } else {
                            if (this.c.equals("tcp_a18")) {
                                h.this.u();
                                return;
                            }
                            if (this.c.equals("tcp_a6")) {
                                Bundle bundle5 = this.d;
                                if (bundle5 != null) {
                                    long j7 = bundle5.getLong("rid", -1L);
                                    if (j7 > 0) {
                                        j.a().b(this.b, j7);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (this.c.equals("tcp_a7")) {
                                Bundle bundle6 = this.d;
                                if (bundle6 != null) {
                                    long j8 = bundle6.getLong("rid", -1L);
                                    if (j8 > 0) {
                                        j.a().a(this.b, j8);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (this.c.equals("tcp_a21")) {
                                h.this.l();
                                return;
                            }
                            if (this.c.equals("tcp_a22")) {
                                h.this.c();
                                return;
                            }
                            if (this.c.equals("tcp_a23")) {
                                h.this.f(this.b);
                                return;
                            }
                            if (!this.c.equals("tcp_a24") && !this.c.equals("tcp_a25") && !this.c.equals("tcp_a29")) {
                                return;
                            }
                            if (this.c.equals("tcp_a29")) {
                                cn.jiguang.q.k.b = true;
                            }
                            b();
                            h.this.m();
                            h.this.f313k = 0;
                            h.this.f312j = 0;
                            hVar = h.this;
                        }
                        hVar2.s();
                        return;
                    }
                    hVar = h.this;
                }
                hVar.o();
            } catch (Throwable th) {
                cn.jiguang.r.f.j("JCoreTCPManager", "tcp action failed:" + th.getMessage());
            }
        }
    }

    public static final class b {
        private static final h a = new h();
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f310h = sparseIntArray;
        sparseIntArray.put(0, 0);
        sparseIntArray.put(3, 10);
        sparseIntArray.put(1, 20);
        sparseIntArray.put(2, 30);
    }

    private h() {
        this.f311i = new AtomicReference<>();
        this.l = false;
        this.m = 0;
        this.o = 0;
        this.t = false;
        this.u = new AtomicBoolean(false);
        this.v = new cn.jiguang.ad.a() { // from class: cn.jiguang.z.h.1
            @Override // cn.jiguang.ad.a
            public void a(Message message) {
                h hVar;
                Context context;
                String str;
                Bundle bundle;
                boolean z;
                if (message != null) {
                    int i2 = message.what;
                    if (i2 == 1011) {
                        hVar = h.this;
                        context = hVar.s;
                        str = "tcp_a14";
                    } else {
                        if (i2 != 1022) {
                            switch (i2) {
                                case AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED /* 1004 */:
                                    bundle = new Bundle();
                                    z = true;
                                    bundle.putBoolean("force", z);
                                    h hVar2 = h.this;
                                    hVar2.a(hVar2.s, "tcp_a16", bundle);
                                    break;
                                case 1005:
                                    bundle = new Bundle();
                                    z = false;
                                    bundle.putBoolean("force", z);
                                    h hVar3 = h.this;
                                    hVar3.a(hVar3.s, "tcp_a16", bundle);
                                    break;
                                case AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE /* 1006 */:
                                case AnalyticsListener.EVENT_AUDIO_ENABLED /* 1007 */:
                                    hVar = h.this;
                                    context = hVar.s;
                                    str = "tcp_a2";
                                    break;
                                default:
                                    switch (i2) {
                                        case DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT /* 2000 */:
                                            k.a().a(h.this.s);
                                            break;
                                        case 2001:
                                            boolean zP = h.this.p();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("check socket connected=");
                                            sb.append(!zP);
                                            cn.jiguang.r.f.c("JCoreTCPManager", sb.toString());
                                            if (zP) {
                                                cn.jiguang.r.f.c("JCoreTCPManager", "socket disconnect,need to restart");
                                                hVar = h.this;
                                                context = hVar.s;
                                                str = "tcp_a25";
                                            }
                                            break;
                                        case 2002:
                                            if (!h.this.q) {
                                                cn.jiguang.r.f.c("JCoreTCPManager", "Send delayed disconnect event");
                                                c.a().a(h.this.s, -1, -1, "push connect break");
                                            } else {
                                                cn.jiguang.r.f.c("JCoreTCPManager", "Cancel delayed disconnect event: user logged in");
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }
                        hVar = h.this;
                        context = hVar.s;
                        str = "tcp_a17";
                    }
                    hVar.a(context, str, (Bundle) null);
                }
            }
        };
        this.w = false;
        this.x = 0;
        this.y = 0;
        this.r = true;
        this.s = cn.jiguang.ar.d.a();
    }

    public static int a() {
        return f309g.get();
    }

    public static h b() {
        return b.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        cn.jiguang.r.f.c("JCoreTCPManager", "handleStop...");
        if (((Boolean) l.a(context, cn.jiguang.e.g.ar())).booleanValue()) {
            cn.jiguang.r.f.d("JCoreTCPManager", "tcp already stoped");
            return;
        }
        if (!c.a().a(0)) {
            cn.jiguang.r.f.c("JCoreTCPManager", "Action: handleStopPush - can't stop tcp");
            return;
        }
        this.n = false;
        l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ar().a(Boolean.TRUE)});
        b(true);
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        boolean z;
        cn.jiguang.r.f.d("JCoreTCPManager", "Action - onLoggedIn");
        cn.jiguang.ah.e.a(this.s);
        if (cn.jiguang.ad.b.a().a(2002)) {
            cn.jiguang.ad.b.a().b(2002);
            z = true;
        } else {
            z = false;
        }
        if (!this.q) {
            this.q = true;
            cn.jiguang.r.f.c("JCoreTCPManager", "isHasDelayDisconnectEvent = " + z);
            if (!z) {
                c.a().a(this.s, 1, 0, "success");
            }
        }
        c();
        this.m = 0;
        this.o = 0;
        cn.jiguang.a.a.b(this.s);
        cn.jiguang.r.f.c("JCoreTCPManager", "Force to send 12s heartbeat after login");
        cn.jiguang.a.a.a(this.s, true, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        cn.jiguang.i.a.a(this.s, "on_logged", null);
        Bundle bundle = new Bundle();
        bundle.putBoolean(AppLovinEventTypes.USER_LOGGED_IN, true);
        cn.jiguang.i.a.a(this.s, "periodtask", bundle);
        if (l()) {
            cn.jiguang.ad.b.a().b(DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, this.v);
            j.a().a(this.s);
            g.a().a(this.s, true);
            a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        if (cn.jiguang.q.c.a().a(this.s) || k.a().b(this.s)) {
            return true;
        }
        cn.jiguang.r.f.c("JCoreTCPManager", "not keep tcp");
        this.r = false;
        m();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m() {
        try {
            cn.jiguang.x.h hVarD = d();
            if (hVarD != null) {
                hVarD.c();
                this.f311i.set(null);
            } else {
                cn.jiguang.r.f.c("JCoreTCPManager", "tcp has stopeed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int n() {
        int iC;
        String str;
        cn.jiguang.r.f.d("JCoreTCPManager", "Action - retryConnect - disconnectedTimes:" + this.m);
        if (this.n) {
            str = "[retryConnect] skip: paused by background policy";
        } else if (cn.jiguang.e.j.a(this.s)) {
            str = "[retryConnect] push unregistered";
        } else if (!n.a()) {
            str = "[retryConnect] network is not connect";
        } else {
            if (this.f313k <= 0) {
                cn.jiguang.r.f.c("JCoreTCPManager", "[retryConnect] mDisconnectedTimes:" + this.m);
                if (this.m == 0) {
                    return o();
                }
                try {
                    iC = cn.jiguang.ar.a.c(this.s.getApplicationContext());
                } catch (Throwable unused) {
                    iC = -1;
                }
                int iPow = (int) (Math.pow(2.0d, this.m) * 3.0d * 1000.0d);
                int iG = g();
                int i2 = (iG * 1000) / 2;
                if (iPow > i2) {
                    iPow = i2;
                }
                cn.jiguang.r.f.c("JCoreTCPManager", "[retryConnect] mDisconnectedTimes:" + this.m + ",chargedLever:" + iC + ",heartbeatInterval:" + iG + ",delayTime:" + iPow);
                if (cn.jiguang.x.c.f(this.s.getApplicationContext()) && this.l) {
                    cn.jiguang.r.f.c("JCoreTCPManager", "tcp ssl retry connect times use up, use no ssl retry again.");
                    cn.jiguang.x.c.a(false);
                    this.m = 0;
                }
                if (iC != 1 ? this.m >= 5 : this.m >= 30) {
                    return 0;
                }
                if (cn.jiguang.ad.b.a().a(AnalyticsListener.EVENT_AUDIO_UNDERRUN)) {
                    cn.jiguang.r.f.c("JCoreTCPManager", "Already has MSG_RESTART_CONN");
                    return 2;
                }
                cn.jiguang.r.f.c("JCoreTCPManager", "send MSG_RESTART_CONN");
                cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_AUDIO_UNDERRUN, iPow, this.v);
                return 2;
            }
            str = "[retryConnect] registerErrCode >0,registerErrCode:" + this.f313k;
        }
        cn.jiguang.r.f.c("JCoreTCPManager", str);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized int o() {
        cn.jiguang.r.f.d("JCoreTCPManager", "Action - restartNetworkingClient, pid:" + Process.myPid());
        if (this.n) {
            cn.jiguang.r.f.c("JCoreTCPManager", "[retryConnect] skip: paused by background policy");
            return 0;
        }
        if (!this.r) {
            cn.jiguang.r.f.h("JCoreTCPManager", "need not keep tcp,next start app will re login");
            return 0;
        }
        if (!n.a()) {
            cn.jiguang.r.f.h("JCoreTCPManager", "No network connection. Give up to start connection thread.");
            return 0;
        }
        if (((Boolean) l.a(this.s, cn.jiguang.e.g.ar())).booleanValue()) {
            cn.jiguang.r.f.e("JCoreTCPManager", "[restartNetworkingClient] tcp has close by active");
            return 0;
        }
        if (cn.jiguang.e.j.a(this.s)) {
            cn.jiguang.r.f.e("JCoreTCPManager", "[restartNetworkingClient] push unregistered");
            return 0;
        }
        if (!cn.jiguang.ah.c.a().b(this.s)) {
            cn.jiguang.r.f.e("JCoreTCPManager", "[restartNetworkingClient] sdk limit");
            return 0;
        }
        if (!((Boolean) l.a(this.s, cn.jiguang.e.g.ac())).booleanValue()) {
            cn.jiguang.r.f.e("JCoreTCPManager", "[restartNetworkingClient] tcp has close by ups.unregister");
            return 0;
        }
        int i2 = this.f313k;
        if (i2 != 1005 && i2 != 1006 && i2 != 1008 && i2 != 1009) {
            if (this.f312j == 102) {
                cn.jiguang.r.f.k("JCoreTCPManager", "login failed:102,give up start connection thread.reset from next app start");
                return 0;
            }
            if (!p()) {
                cn.jiguang.r.f.d("JCoreTCPManager", "NetworkingClient is running");
                return 1;
            }
            cn.jiguang.x.h hVar = this.f311i.get();
            if (hVar != null && hVar.d()) {
                cn.jiguang.r.f.d("JCoreTCPManager", "socket is  connecting");
                return 1;
            }
            if (hVar != null) {
                try {
                    hVar.c();
                    this.f311i.set(null);
                } catch (Throwable th) {
                    cn.jiguang.r.f.c("JCoreTCPManager", "start throwable =" + th);
                    return 4;
                }
            }
            cn.jiguang.r.f.c("JCoreTCPManager", "start to new NetworkingClient");
            cn.jiguang.x.h hVar2 = new cn.jiguang.x.h(this.s.getApplicationContext());
            cn.jiguang.r.f.c("JCoreTCPManager", "start to connect =" + hVar2);
            hVar2.b();
            this.f311i.set(hVar2);
            cn.jiguang.ad.b.a().b(2001);
            cn.jiguang.ad.b.a().b(2001, 90000L, this.v);
            return 3;
        }
        cn.jiguang.r.f.c("JCoreTCPManager", "[restartNetworkingClient] registerErrCode >0,registerErrCode:" + this.f313k);
        c.a().a(this.s, 2002, this.f313k, "");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        cn.jiguang.x.h hVar = this.f311i.get();
        return hVar == null || hVar.e() == null || !hVar.e().b();
    }

    private void q() {
        cn.jiguang.ad.b bVarA = cn.jiguang.ad.b.a();
        bVarA.b(AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED);
        bVarA.b(1005);
        bVarA.b(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
        bVarA.b(AnalyticsListener.EVENT_AUDIO_UNDERRUN);
        bVarA.b(2001);
        bVarA.b(AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE);
        bVarA.b(AnalyticsListener.EVENT_AUDIO_ENABLED);
        this.u.set(false);
        g.a().b(this.s);
    }

    private boolean r() {
        int i2 = this.x;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
        if (i2 > 0) {
            return jCurrentTimeMillis < ((long) (this.x + (-4))) * 1000;
        }
        return jCurrentTimeMillis < 18000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        boolean z = this.u.get();
        cn.jiguang.r.f.c("JCoreTCPManager", "check isBeating status=" + z);
        if (z) {
            this.u.set(false);
            this.o++;
            cn.jiguang.r.f.d("JCoreTCPManager", "Action - onHeartbeatTimeout - timeoutTimes:" + this.o);
            cn.jiguang.r.f.b("JCoreTCPManager", "============================================================");
            if (d() != null && !this.q) {
                cn.jiguang.r.f.d("JCoreTCPManager", "Is connecting now. Give up to retry.");
                return;
            }
            if (!this.q || this.o > 1) {
                m();
                n();
            } else {
                cn.jiguang.r.f.d("JCoreTCPManager", "Already logged in. Give up to retry.");
                cn.jiguang.ad.b.a().b(1005, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, this.v);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        this.u.set(true);
        cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
        long jC = cn.jiguang.x.c.c(this.s);
        long jF = cn.jiguang.d.a.f(this.s);
        int i2 = cn.jiguang.v.b.a;
        int iA = a();
        cn.jiguang.r.f.e("JCoreTCPManager", "heartbeat initPushSdk:" + iA);
        cn.jiguang.r.f.c("JCoreTCPManager", "heartbeat - juid:" + jF + ", flag:1 ,userType:" + i2 + " ,initPushSdk:" + iA);
        byte[] bArrA = cn.jiguang.ab.b.a(this.s, cn.jiguang.ab.b.a(jC, JConstants.tcpSessionId, jF, (short) 1, i2, JConstants.DEFAULT_HEARTBEAT_INTERVAL, iA));
        if (bArrA != null) {
            d().e().a(bArrA);
        } else {
            cn.jiguang.r.f.j("JCoreTCPManager", "send hb failed:sendData is null");
        }
        cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 10000L, this.v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        cn.jiguang.r.f.d("JCoreTCPManager", "Action - onHeartbeatSucceed");
        c.a().a(this.s, 19, 0, "ack success");
    }

    public void f() {
        cn.jiguang.r.f.c("JCoreTCPManager", "updateHeartBeatInterval  -- current HeartBeatInterval = " + this.y);
        int i2 = this.x;
        if (i2 > 0) {
            int i3 = this.y;
            if (i3 == 0) {
                this.y = i2 * 2;
                return;
            }
            int i4 = i3 * 2;
            int i5 = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
            if (i4 < i5 / 2) {
                this.y = i3 * 2;
            } else {
                this.y = i5;
            }
        }
    }

    public int g() {
        cn.jiguang.r.f.c("JCoreTCPManager", "getHeartBeatInterval  -- current HeartBeatInterval = " + this.y);
        int i2 = this.x;
        if (i2 <= 0) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i3 = this.y;
        return i3 == 0 ? i2 : i3;
    }

    public int h() {
        cn.jiguang.r.f.c("JCoreTCPManager", "getNextHbIntervalForLog  -- current HeartBeatInterval = " + this.y);
        int i2 = this.x;
        if (i2 <= 0) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i3 = this.y;
        if (i3 == 0) {
            int i4 = i2 * 2;
            int i5 = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
            return i4 < i5 / 2 ? i2 * 2 : i5;
        }
        int i6 = i3 * 2;
        int i7 = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        return i6 < i7 / 2 ? i3 * 2 : i7;
    }

    public int i() {
        cn.jiguang.r.f.c("JCoreTCPManager", "getAlarmDelay  -- current HeartBeatInterval = " + this.y);
        int i2 = this.x;
        if (i2 <= 0) {
            return JConstants.DEFAULT_ALARM_DELAY;
        }
        int i3 = this.y;
        return i3 == 0 ? i2 + 5 : i3 + 5;
    }

    public void j() {
        this.y = 0;
        g.a().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        this.f312j = i2;
        cn.jiguang.ah.e.a(this.s, i2, "");
        if (i2 == 1012) {
            cn.jiguang.x.c.a(this.s);
        }
        m();
        cn.jiguang.f.b.b(false);
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context) {
        cn.jiguang.r.f.c("JCoreTCPManager", "handleUnRegister...");
        if (!((Boolean) l.a(context, cn.jiguang.e.g.ac())).booleanValue()) {
            cn.jiguang.r.f.d("JCoreTCPManager", "tcp already stoped");
        } else if (!c.a().a(0)) {
            cn.jiguang.r.f.c("JCoreTCPManager", "Action: handleUnRegister - can't stop tcp");
        } else {
            l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ac().a(Boolean.FALSE)});
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context) {
        cn.jiguang.r.f.c("JCoreTCPManager", "handleResume...");
        this.n = false;
        l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ar().a(Boolean.FALSE)});
        b(false);
        if (this.q) {
            cn.jiguang.r.f.c("JCoreTCPManager", "[handleResume] is loggedin");
        } else if (cn.jiguang.e.j.a(context)) {
            cn.jiguang.r.f.e("JCoreTCPManager", "[handleResume] push unregistered, skip reconnect");
        } else {
            o();
        }
    }

    public void c() {
        cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
        this.p = System.currentTimeMillis();
        this.o = 0;
        this.u.set(false);
        cn.jiguang.r.f.f("JCoreTCPManager", "update rtc state");
    }

    public cn.jiguang.x.h d() {
        return this.f311i.get();
    }

    private synchronized void c(int i2) {
        cn.jiguang.x.h hVarD;
        try {
            cn.jiguang.r.f.c("JCoreTCPManager", "closeTcp instanceId:" + i2);
            if (i2 <= 0 || ((hVarD = d()) != null && hVarD.f() == i2)) {
                m();
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("closeTcp instanceId not match, current:");
                sb.append(hVarD != null ? Integer.valueOf(hVarD.f()) : "null");
                cn.jiguang.r.f.c("JCoreTCPManager", sb.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(Context context) {
        try {
            if (((Boolean) l.a(context != null ? cn.jiguang.ar.d.a(context) : this.s, cn.jiguang.e.g.ar())).booleanValue()) {
                return;
            }
            if (this.n) {
                return;
            }
            this.n = true;
            cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_AUDIO_UNDERRUN);
            m();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d(Context context) {
        this.y = 0;
        if (!this.t) {
            cn.jiguang.r.f.c("JCoreTCPManager", "RuntimeConfigSync cache heartbeat_interval, tcp not init");
            return;
        }
        if (this.s == null) {
            this.s = cn.jiguang.ar.d.a(context);
        }
        cn.jiguang.r.f.c("JCoreTCPManager", "RuntimeConfigSync refresh heartbeat schedule, interval=" + JConstants.DEFAULT_HEARTBEAT_INTERVAL);
        g.a().b();
    }

    public boolean e() {
        return this.q;
    }

    public static void a(int i2) {
        AtomicInteger atomicInteger;
        int i3;
        int i4 = f310h.get(i2, 0);
        do {
            atomicInteger = f309g;
            i3 = atomicInteger.get();
            if (i4 <= f310h.get(i3, 0)) {
                return;
            }
        } while (!atomicInteger.compareAndSet(i3, i2));
        cn.jiguang.f.b.a(i2);
    }

    public void b(Bundle bundle) {
        String str;
        if (((Boolean) l.a(this.s, cn.jiguang.e.g.ar())).booleanValue()) {
            str = "[netWorkChanged] tcp has close by active";
        } else {
            if (!cn.jiguang.e.j.a(this.s)) {
                cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE);
                cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_AUDIO_ENABLED);
                if (!bundle.getBoolean("connected", false)) {
                    cn.jiguang.r.f.c("JCoreTCPManager", "Handle disconnected state.");
                    cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_AUDIO_ENABLED, 3000L, this.v);
                    return;
                }
                cn.jiguang.r.f.c("JCoreTCPManager", "Handle connected state.");
                if (p()) {
                    o();
                    return;
                } else {
                    cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE, 3000L, this.v);
                    return;
                }
            }
            str = "[netWorkChanged] push unregistered";
        }
        cn.jiguang.r.f.i("JCoreTCPManager", str);
    }

    public synchronized void c(Context context) {
        try {
            if (this.n) {
                this.n = false;
                Context contextA = context != null ? cn.jiguang.ar.d.a(context) : this.s;
                if (!((Boolean) l.a(contextA, cn.jiguang.e.g.ar())).booleanValue() && !cn.jiguang.e.j.a(contextA)) {
                    o();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3) {
        cn.jiguang.r.f.d("JCoreTCPManager", "Action - onDisconnected, code: " + i3);
        boolean z = this.q;
        cn.jiguang.f.b.b(false);
        if (this.q) {
            this.q = false;
            a(false);
        }
        if (d() == null && ((Boolean) l.a(this.s, cn.jiguang.e.g.ar())).booleanValue()) {
            cn.jiguang.r.f.c("JCoreTCPManager", "push already stopped!!!");
            a(z, 0, this.m, i3);
        } else {
            this.o = 0;
            c(i2);
            a(z, n(), this.m, i3);
            this.m++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Bundle bundle) {
        String str;
        if (cn.jiguang.e.j.a(this.s)) {
            str = "[rtcKeepAlive] push unregistered";
        } else if (this.u.get()) {
            str = "isBeating, skip this time";
        } else {
            if ((bundle != null ? bundle.getBoolean("force", false) : false) || !r()) {
                cn.jiguang.r.f.d("JCoreTCPManager", "Send heart beat");
                cn.jiguang.ad.b.a().b(1005);
                if (this.q) {
                    t();
                    return;
                } else {
                    cn.jiguang.r.f.c("JCoreTCPManager", "socket is closed or push isn't login");
                    return;
                }
            }
            str = "No need to rtc, Because it have succeed recently";
        }
        cn.jiguang.r.f.c("JCoreTCPManager", str);
    }

    public synchronized void a(Context context) {
        if (this.t) {
            return;
        }
        cn.jiguang.r.f.c("JCoreTCPManager", "hb:" + g() + ",google:true,google pure : false,internal:false");
        cn.jiguang.r.f.c("JCoreTCPManager", "init tcp manager...");
        this.s = cn.jiguang.ar.d.a(context.getApplicationContext());
        cn.jiguang.ad.b.a().a(this.s);
        g.a().a(context, true);
        b(((Boolean) l.a(cn.jiguang.ar.d.a(), cn.jiguang.e.g.ar())).booleanValue());
        this.t = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Context context, Bundle bundle) {
        boolean z;
        if (bundle != null) {
            try {
                z = bundle.getBoolean("push_registered", true);
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z2 = bundle != null && bundle.getBoolean("push_reconnect", false);
        cn.jiguang.r.f.h("JCoreTCPManager", "[handleSetRegisterState] registered:" + z + ", reconnect:" + z2 + ", tcpClosedByStop:" + l.a(context, cn.jiguang.e.g.ar()));
        cn.jiguang.f.b.c(z);
        if (!z) {
            cn.jiguang.e.j.a(context, true);
            a(context, true);
            this.r = false;
            q();
            m();
            cn.jiguang.f.b.d(false);
            cn.jiguang.f.b.b(false);
            return;
        }
        boolean zA = cn.jiguang.e.j.a(context);
        cn.jiguang.e.j.a(context, false);
        a(context, false);
        this.r = true;
        cn.jiguang.f.b.d(cn.jiguang.ar.b.a());
        if (zA) {
            cn.jiguang.r.f.c("JCoreTCPManager", "[handleSetRegisterState] re-registered, refresh banned config");
            cn.jiguang.q.h.b(context);
        }
        g.a().a(context, false);
        if (z2) {
            if (((Boolean) l.a(context, cn.jiguang.e.g.ar())).booleanValue()) {
                cn.jiguang.r.f.e("JCoreTCPManager", "[handleSetRegisterState] push stopped by stopPush, skip reconnect");
            } else if (this.q) {
                cn.jiguang.r.f.c("JCoreTCPManager", "[handleSetRegisterState] is loggedin");
            } else {
                o();
            }
        }
    }

    private void b(boolean z) {
        c.a().a(cn.jiguang.ar.d.a(), 2011, !z ? 1 : 0, "");
    }

    public void a(Context context, String str, Bundle bundle) {
        a(context);
        cn.jiguang.v.b.c(new a(context, str, bundle));
    }

    private void a(Context context, boolean z) {
        try {
            String strA = cn.jiguang.ar.a.a(context);
            if (strA != null && !strA.equals(context.getPackageName())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("unregistered", z);
                cn.jiguang.q.g.a().a("pushRegisterStateChanged", bundle);
                cn.jiguang.r.f.c("JCoreTCPManager", "sync register state to main process, unregistered=" + z);
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JCoreTCPManager", "sync register state to main process failed, " + th.getMessage());
        }
    }

    public void a(Bundle bundle) {
        long j2;
        String str;
        if (((Boolean) l.a(this.s, cn.jiguang.e.g.ar())).booleanValue()) {
            str = "[rtc] tcp has close by active";
        } else {
            if (!cn.jiguang.e.j.a(this.s)) {
                boolean z = true;
                if (bundle != null) {
                    z = bundle.getBoolean("force", true);
                    j2 = bundle.getLong("delay_time", 0L);
                    if (bundle.containsKey("heartbeat_time_out") || bundle.containsKey("heartbeat_time_out_count")) {
                        e.set(Long.valueOf(bundle.getLong("heartbeat_time_out", d)));
                        f.set(Integer.valueOf(bundle.getInt("heartbeat_time_out_count", c)));
                        cn.jiguang.r.f.d("JCoreTCPManager", " update heartbeatTimeOutCount=" + f.get());
                        cn.jiguang.r.f.d("JCoreTCPManager", " update mHeartbeatTimeOut=" + e.get());
                    }
                } else {
                    j2 = 0;
                }
                cn.jiguang.r.f.d("JCoreTCPManager", " current use heartbeatTimeOutCount=" + f.get());
                cn.jiguang.r.f.d("JCoreTCPManager", " current use  mHeartbeatTimeOut=" + e.get());
                if (p()) {
                    cn.jiguang.r.f.d("JCoreTCPManager", "[rtc] rtc restartNetworkingClient");
                    o();
                    return;
                }
                if (j2 <= 0) {
                    c(bundle);
                } else {
                    int i2 = AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED;
                    if (z) {
                        cn.jiguang.ad.b.a().b(1005);
                        cn.jiguang.ad.b.a().b(AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED);
                    }
                    cn.jiguang.ad.b bVarA = cn.jiguang.ad.b.a();
                    if (!z) {
                        i2 = 1005;
                    }
                    bVarA.b(i2, j2, this.v);
                }
                cn.jiguang.r.f.f("JCoreTCPManager", "send rtc force=" + z + " delay=" + j2);
                return;
            }
            str = "[rtc] push unregistered";
        }
        cn.jiguang.r.f.d("JCoreTCPManager", str);
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zOptBoolean = jSONObject.optBoolean("use_ssp");
                this.w = zOptBoolean;
                if (zOptBoolean) {
                    int iOptInt = jSONObject.optInt("hb_interval");
                    if (iOptInt <= 0) {
                        cn.jiguang.r.f.i("JCoreTCPManager", "hb_interval is less than 0, will use 15s");
                        this.x = 15;
                    } else {
                        if (iOptInt >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                            cn.jiguang.r.f.i("JCoreTCPManager", "hb_interval is more than " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + ", will use " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + CmcdData.Factory.STREAMING_FORMAT_SS);
                            iOptInt = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                        } else {
                            cn.jiguang.r.f.i("JCoreTCPManager", "set ssp heartbeat interval:" + iOptInt);
                        }
                        this.x = iOptInt;
                    }
                    if (this.x > 0) {
                        j();
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.i("JCoreTCPManager", "[TcpManager] handleCtrlHeartBeatCmd error:" + th);
            }
        }
    }

    private void a(boolean z) {
        cn.jiguang.r.f.c("JCoreTCPManager", "sync loggedIn state to main process:" + z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("state", z);
        cn.jiguang.q.g.a().a("isTcpLoggedIn", bundle);
    }

    private void a(boolean z, int i2, int i3, int i4) {
        if (!z) {
            cn.jiguang.r.f.c("JCoreTCPManager", "Not dispatch disconnect event: wasLoggedIn=" + z + ", code=" + i4 + ", retryConnectResult=" + i2 + ", mDisconnectedTimes=" + i3);
            return;
        }
        if (i2 == 2 || i3 != 0 || i4 != 1) {
            cn.jiguang.r.f.c("JCoreTCPManager", "Immediately dispatchEvent: retryConnectResult=" + i2 + ", mDisconnectedTimes=" + i3);
            cn.jiguang.ad.b.a().b(2002);
            c.a().a(this.s, -1, -1, "push connect break");
            return;
        }
        boolean zA = cn.jiguang.ad.b.a().a(2002);
        StringBuilder sb = new StringBuilder();
        sb.append("Delay dispatchEvent: retryConnectResult=");
        sb.append(i2);
        sb.append(", mDisconnectedTimes=");
        sb.append(i3);
        sb.append(", b=");
        sb.append(!zA);
        cn.jiguang.r.f.c("JCoreTCPManager", sb.toString());
        if (zA) {
            return;
        }
        cn.jiguang.ad.b.a().b(2002, 1000L, this.v);
    }
}
