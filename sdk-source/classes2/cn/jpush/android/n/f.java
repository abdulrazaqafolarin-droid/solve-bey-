package cn.jpush.android.n;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jpush.android.ad.n;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private final LocationManager a;
    private Context b;
    private Handler c;
    private volatile a e;
    private volatile b f;
    private HashMap<String, JSONObject> d = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f373g = false;

    public class a {
        public long a;
        public double b;
        public double c;

        public a() {
        }

        public void a(Context context) {
            String strN = cn.jpush.android.cache.a.n(context);
            if (TextUtils.isEmpty(strN)) {
                return;
            }
            Logger.d("GeofencePullHelper", "last pull state:" + strN);
            try {
                a(new JSONObject(strN));
            } catch (JSONException unused) {
            }
        }

        public void a(Context context, JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            Logger.d("GeofencePullHelper", "saveGeofenceLastPullState:" + jSONObject.toString());
            a(jSONObject);
            cn.jpush.android.cache.a.f(f.this.b, jSONObject.toString());
        }

        public void a(JSONObject jSONObject) {
            f.this.e.b = jSONObject.optDouble("lat", 200.0d);
            f.this.e.c = jSONObject.optDouble("lng", 200.0d);
            f.this.e.a = jSONObject.optLong("time", 0L);
        }
    }

    public class b {
        public int a = 1800;
        public int b = 10800;
        public int c = 900;
        public int d = 20;

        public b() {
        }

        public void a(Context context) {
            String strM = cn.jpush.android.cache.a.m(context);
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            Logger.d("GeofencePullHelper", "pull limit:" + strM);
            try {
                a(new JSONObject(strM));
            } catch (Throwable unused) {
            }
        }

        public void a(Context context, JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            try {
                a(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                a(jSONObject, jSONObject2, "minInterval", f.this.f.a);
                a(jSONObject, jSONObject2, "nextInterval", f.this.f.b);
                a(jSONObject, jSONObject2, "minLBSInterval", f.this.f.c);
                a(jSONObject, jSONObject2, "minLBSKilo", f.this.f.d);
                cn.jpush.android.cache.a.e(context, jSONObject2.toString());
            } catch (Throwable unused) {
                Logger.d("GeofencePullHelper", "save limit failed");
            }
        }

        private void a(JSONObject jSONObject) {
            f.this.f.a = jSONObject.optInt("minInterval", f.this.f.a);
            f.this.f.b = jSONObject.optInt("nextInterval", f.this.f.b);
            f.this.f.c = jSONObject.optInt("minLBSInterval", f.this.f.c);
            f.this.f.d = jSONObject.optInt("minLBSKilo", f.this.f.d);
        }

        private void a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i2) throws JSONException {
            if (jSONObject.has(str)) {
                jSONObject2.put(str, i2);
            }
        }
    }

    public f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = (LocationManager) applicationContext.getSystemService(PollingConstants.LOCATION_LOWER_CASE);
        c();
        i();
        j();
    }

    private void c() {
        try {
            HandlerThread handlerThread = new HandlerThread("jg_gph_thread") { // from class: cn.jpush.android.n.f.1
                @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        super.run();
                    } catch (RuntimeException e) {
                        Logger.e("GeofencePullHelper", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                    }
                }
            };
            handlerThread.start();
            this.c = new Handler(handlerThread.getLooper()) { // from class: cn.jpush.android.n.f.2
                @Override // android.os.Handler
                @SuppressLint({"MissingPermission"})
                public void handleMessage(Message message) {
                    switch (message.what) {
                        case 1000:
                            f fVar = f.this;
                            fVar.a(fVar.f.b);
                            break;
                        case 1001:
                            break;
                        case AnalyticsListener.EVENT_LOAD_CANCELED /* 1002 */:
                            if (f.this.g()) {
                                f.this.a(0L);
                            }
                            f fVar2 = f.this;
                            fVar2.b(fVar2.f.c);
                            return;
                        default:
                            return;
                    }
                    f.this.f();
                }
            };
        } catch (Throwable th) {
            Logger.ww("GeofencePullHelper", "init geofence pull handler failed:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void f() {
        Logger.dd("GeofencePullHelper", "try pull...");
        Location locationA = c.a(this.b, this.a, false);
        if (locationA == null) {
            Logger.dd("GeofencePullHelper", "stop pull,get loction failed");
        } else {
            a(locationA.getLatitude(), locationA.getLongitude());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        Location locationA = c.a(this.b, this.a, false);
        if (locationA != null) {
            double dA = n.a(locationA.getLongitude(), locationA.getLatitude(), this.e.c, this.e.b);
            Logger.d("GeofencePullHelper", "check current distance to last pull distance:" + dA + ",lbsKilo:" + (this.f.d * 1000));
            if (dA > this.f.d * 1000) {
                return true;
            }
        }
        Logger.dd("GeofencePullHelper", "loc limit");
        return false;
    }

    private boolean h() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j2 = this.e.a;
        Logger.dd("GeofencePullHelper", "lastPullTime:" + j2 + ",currentTime:" + jCurrentTimeMillis + ",minInterval:" + this.f.a);
        if (jCurrentTimeMillis - j2 >= this.f.a) {
            return true;
        }
        Logger.dd("GeofencePullHelper", "time limit");
        return false;
    }

    private void i() {
        this.e = new a();
        this.e.a(this.b);
    }

    private void j() {
        this.f = new b();
        this.f.a(this.b);
        this.f373g = cn.jpush.android.cache.a.l(this.b);
    }

    public void b() {
        Logger.d("GeofencePullHelper", "onTcpDisconnected");
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append("compile loc after ");
        long j3 = j2 * 1000;
        sb.append(j3);
        sb.append("ms");
        Logger.dd("GeofencePullHelper", sb.toString());
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(AnalyticsListener.EVENT_LOAD_CANCELED)) {
            this.c.removeMessages(AnalyticsListener.EVENT_LOAD_CANCELED);
        }
        this.c.sendEmptyMessageDelayed(AnalyticsListener.EVENT_LOAD_CANCELED, j3);
    }

    private void d() {
        Logger.dd("GeofencePullHelper", "start schedule geofence pull");
        a((h() || g()) ? 0L : this.f.b);
        b(this.f.c);
    }

    private void e() {
        Logger.dd("GeofencePullHelper", "stop schedule geofence pull");
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.c.removeMessages(1000);
        }
        if (this.c.hasMessages(1001)) {
            this.c.removeMessages(1001);
        }
        if (this.c.hasMessages(AnalyticsListener.EVENT_LOAD_CANCELED)) {
            this.c.removeMessages(AnalyticsListener.EVENT_LOAD_CANCELED);
        }
    }

    public void a() {
        Logger.d("GeofencePullHelper", "onLogin");
        if (this.f373g) {
            d();
        } else {
            Logger.dd("GeofencePullHelper", "do not support pull");
        }
    }

    private void a(double d, double d2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lat", d);
            jSONObject.put("lng", d2);
            jSONObject.put("time", System.currentTimeMillis() / 1000);
            long jA = cn.jpush.android.helper.f.a();
            Logger.dd("GeofencePullHelper", "will send report geo request:" + jSONObject + ",requestid:" + jA);
            HashMap<String, JSONObject> map = this.d;
            StringBuilder sb = new StringBuilder();
            sb.append(jA);
            sb.append("");
            map.put(sb.toString(), jSONObject);
            JCoreHelper.sendRequest(this.b, JPushConstants.SDK_TYPE, 37, 1, jA, 0L, cn.jpush.android.z.b.c(jSONObject.toString()));
        } catch (Throwable th) {
            Logger.dd("GeofencePullHelper", "send report geo request failed:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append("pull geofence after ");
        long j3 = j2 * 1000;
        sb.append(j3);
        sb.append("ms");
        Logger.dd("GeofencePullHelper", sb.toString());
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.c.removeMessages(1000);
        }
        this.c.sendEmptyMessageDelayed(1000, j3);
    }

    public void a(long j2, int i2, d dVar) {
        String string;
        StringBuilder sb;
        String str;
        JSONObject jSONObjectRemove = this.d.remove(j2 + "");
        if (i2 != JPushInterface.ErrorCode.TIMEOUT) {
            if (jSONObjectRemove == null) {
                sb = new StringBuilder();
                str = "can not find request from requestid:";
            } else {
                JSONObject jSONObjectA = dVar.a();
                if (jSONObjectA != null) {
                    this.f.a(this.b, jSONObjectA);
                    JSONArray jSONArrayB = dVar.b();
                    if (jSONArrayB == null) {
                        jSONArrayB = new JSONArray();
                    }
                    Logger.dd("GeofencePullHelper", "onPullResponse:" + jSONArrayB);
                    if (jSONArrayB.length() == 0) {
                        this.f373g = false;
                        cn.jpush.android.cache.a.d(this.b, false);
                        e();
                    }
                    this.e.a(this.b, jSONObjectRemove);
                    e.a().a(jSONArrayB);
                    cn.jpush.android.n.a.a(this.b, jSONArrayB.toString());
                    return;
                }
                string = "onPullResponse empty pull response";
            }
            Logger.dd("GeofencePullHelper", string);
        }
        sb = new StringBuilder();
        str = "pull geo is timeout,requestid:";
        sb.append(str);
        sb.append(j2);
        string = sb.toString();
        Logger.dd("GeofencePullHelper", string);
    }

    public void a(cn.jpush.android.n.b bVar) {
        if (bVar == null) {
            return;
        }
        int iA = bVar.a();
        Logger.d("GeofencePullHelper", "control pull geo type:" + iA);
        if (this.f373g ^ (iA == 1)) {
            boolean z = iA == 1;
            this.f373g = z;
            cn.jpush.android.cache.a.d(this.b, z);
            if (this.f373g) {
                d();
            } else {
                e();
            }
        }
    }
}
