package cn.jiguang.commons.a;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fu extends a {
    private final AtomicReference<BroadcastReceiver> a;
    private final AtomicBoolean b;

    private fu() {
        this.a = new AtomicReference<>();
        this.b = new AtomicBoolean(false);
    }

    public static fu b() {
        return fx.a;
    }

    private fv e() {
        return new fv(this);
    }

    private void f() {
        try {
            BroadcastReceiver andSet = this.a.getAndSet(null);
            if (andSet == null) {
                di.a("JDeviceScreen", "screen receiver not registered");
            } else {
                a(andSet);
                di.a("JDeviceScreen", "screen receiver unregistered success");
            }
        } catch (Throwable th) {
            di.e("JDeviceScreen", "unregister screen receiver error: " + th.getMessage());
        }
    }

    private static IntentFilter g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        return intentFilter;
    }

    private static boolean h() {
        try {
            q qVarA = ap.e().a(2900);
            if (qVarA == null) {
                return false;
            }
            long jD = a.d("JDeviceScreen");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD2 = qVarA.d();
            long jAbs = Math.abs(jCurrentTimeMillis - jD);
            long j2 = jAbs / 1000;
            long j3 = jD2 / 1000;
            boolean z = jAbs >= jD2;
            di.a("JDeviceScreen", "report interval check: elapsed:" + j2 + "s, limit:" + j3 + "s, result:" + z);
            return z;
        } catch (Throwable th) {
            di.d("JDeviceScreen", "check report interval error: " + th.getMessage());
            return false;
        }
    }

    private static String i() {
        try {
            String strB = ay.a().b(2004, false);
            String strB2 = ay.a().b(1900, false);
            String strB3 = ay.a().b(1901, false);
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2) && TextUtils.isEmpty(strB3)) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(strB)) {
                strB = "";
            }
            sb.append(strB);
            sb.append("|");
            if (TextUtils.isEmpty(strB2)) {
                strB2 = "";
            }
            sb.append(strB2);
            sb.append("|");
            if (TextUtils.isEmpty(strB3)) {
                strB3 = "";
            }
            sb.append(strB3);
            return sb.toString();
        } catch (Throwable th) {
            di.d("JDeviceScreen", "get device id error: " + th.getMessage());
            return "";
        }
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JDeviceScreen";
    }

    public final void c() {
        di.a("JDeviceScreen", "screen monitoring disabled");
        f();
    }

    public final void d() {
        if (this.a.get() != null) {
            di.a("JDeviceScreen", "screen receiver already registered");
            return;
        }
        fv fvVarE = e();
        try {
            if (!androidx.camera.view.q.a(this.a, (Object) null, fvVarE)) {
                di.a("JDeviceScreen", "another thread handling registration");
                return;
            }
            hw.a(gy.a(), fvVarE, g(), gy.a().getPackageName() + ".permission.JPUSH_MESSAGE", null, false);
            di.a("JDeviceScreen", "screen receiver registered success");
        } catch (Throwable th) {
            di.e("JDeviceScreen", "register screen receiver error: " + th.getMessage());
            this.a.set(null);
            try {
                a(fvVarE);
            } catch (Throwable unused) {
            }
        }
    }

    public /* synthetic */ fu(byte b) {
        this();
    }

    private static void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            gy.a().unregisterReceiver(broadcastReceiver);
        }
    }

    private void e(String str) {
        try {
            if (this.b.get() || TextUtils.isEmpty(str)) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[1]) || !this.b.compareAndSet(false, true)) {
                return;
            }
            di.b("JDevice", "dev_rpt_state|1900_v3=ok");
        } catch (Throwable th) {
            di.d("JDeviceScreen", "check oa state error: " + th.getMessage());
        }
    }

    public static /* synthetic */ void a(fu fuVar, String str) {
        try {
            q qVarA = ap.e().a(2900);
            if (qVarA == null || au.a().a(qVarA)) {
                di.a("JDeviceScreen", "data collection disabled for screen events");
                fuVar.c();
                return;
            }
            try {
                if (!h()) {
                    di.a("JDeviceScreen", "skip screen event report due to interval");
                } else {
                    a.c("JDeviceScreen");
                    Context contextA = gy.a();
                    PowerManager powerManager = (PowerManager) contextA.getSystemService("power");
                    KeyguardManager keyguardManager = (KeyguardManager) contextA.getSystemService("keyguard");
                    boolean zIsScreenOn = powerManager.isScreenOn();
                    boolean zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
                    int i2 = 1;
                    boolean z = zIsScreenOn && !zInKeyguardRestrictedInputMode;
                    di.a("JDeviceScreen", "screen state - on: " + zIsScreenOn + ", locked: " + zInKeyguardRestrictedInputMode);
                    String strI = i();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", z);
                    if (!zIsScreenOn || zInKeyguardRestrictedInputMode) {
                        i2 = (zIsScreenOn && zInKeyguardRestrictedInputMode) ? 2 : 3;
                    }
                    jSONObject.put("state", i2);
                    jSONObject.put("dev_id", strI);
                    di.a("JDeviceScreen", "screen report success");
                    be.a().a(jSONObject, "sc_status");
                    StringBuilder sb = new StringBuilder("screen event reported: ");
                    sb.append(str);
                    sb.append(", status: ");
                    sb.append(z ? "unlock" : "lock");
                    di.a("JDeviceScreen", sb.toString());
                    fuVar.e(strI);
                }
            } catch (Throwable th) {
                di.d("JDeviceScreen", "screen err:" + th.getMessage());
            }
        } catch (Throwable th2) {
            di.e("JDeviceScreen", "process screen event error: " + th2.getMessage());
        }
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            di.a("JDeviceScreen", "starting doBusiness");
        } catch (Throwable th) {
            di.d("JDeviceScreen", "doBusiness screen err:" + th.getMessage());
        }
    }
}
