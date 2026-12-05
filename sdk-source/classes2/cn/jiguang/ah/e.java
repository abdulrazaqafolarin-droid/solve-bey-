package cn.jiguang.ah;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.am.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static volatile long a;
    private static final Object b = new Object();
    private static final Object c = new Object();
    private static Boolean d;

    public static class a {
        private static final Map<Integer, cn.jiguang.am.b> a = new HashMap();

        public static cn.jiguang.am.b a(Context context, int i2) {
            if (context == null) {
                f.i("MonitorCache", "context is null, cannot get monitor");
                return null;
            }
            Map<Integer, cn.jiguang.am.b> map = a;
            cn.jiguang.am.b bVar = map.get(Integer.valueOf(i2));
            if (bVar == null) {
                synchronized (map) {
                    try {
                        bVar = map.get(Integer.valueOf(i2));
                        if (bVar == null) {
                            cn.jiguang.am.b bVarB = b(context, i2);
                            if (bVarB != null) {
                                bVarB.j();
                                map.put(Integer.valueOf(i2), bVarB);
                            }
                            bVar = bVarB;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return bVar;
        }

        private static cn.jiguang.am.b b(Context context, int i2) {
            return e.c(context, i2, e.e(context));
        }

        public static void a() {
            Map<Integer, cn.jiguang.am.b> map = a;
            synchronized (map) {
                map.clear();
            }
        }
    }

    public static long a(Context context, int i2) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot start");
            return 0L;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip start");
            return 0L;
        }
        e(context);
        cn.jiguang.am.b bVarA = a.a(context, i2);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: " + i2);
            return 0L;
        }
        long jD = bVarA.d();
        f.c("TCPTimeManager", "start type: " + i2 + ", id: " + jD);
        return jD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static cn.jiguang.am.b c(Context context, int i2, long j2) {
        switch (i2) {
            case 1:
                return new cn.jiguang.am.c(context, j2);
            case 2:
                return new cn.jiguang.am.f(context, j2);
            case 3:
                return new cn.jiguang.am.e(context, j2);
            case 4:
                return new g(context, j2);
            case 5:
                return new cn.jiguang.am.a(context, j2);
            case 6:
                return new cn.jiguang.am.d(context, j2);
            default:
                f.i("TCPTimeManager", "Unknown type: " + i2);
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long e(Context context) {
        String str;
        String str2;
        if (a == 0) {
            synchronized (b) {
                try {
                    if (a == 0) {
                        long jLongValue = ((Long) l.a(context, cn.jiguang.e.g.E())).longValue();
                        if (jLongValue == 0) {
                            a = System.currentTimeMillis();
                            l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.E().a(Long.valueOf(a))});
                            str = "TCPTimeManager";
                            str2 = "Generated and saved boot timestamp to SP: " + a;
                        } else {
                            a = jLongValue;
                            str = "TCPTimeManager";
                            str2 = "Loaded boot timestamp from SP: " + a;
                        }
                        f.c(str, str2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private static boolean f(Context context) {
        Boolean bool = (Boolean) l.a(context, cn.jiguang.e.g.o());
        if (d == null || !bool.equals(bool)) {
            d = bool;
            f.c("TCPTimeManager", "getUseReportTcpTimeSwitch useReportTcpTimeSwitch: " + bool);
        }
        return bool.booleanValue();
    }

    public static void a(Context context) {
        if (f(context)) {
            a(context, 6, 1L);
        } else {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endInit");
        }
    }

    public static boolean b(Context context) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot check report condition");
            return false;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip check report condition");
            return false;
        }
        synchronized (c) {
            try {
                long jLongValue = ((Long) l.a(context, cn.jiguang.e.g.G())).longValue();
                if (jLongValue <= 0) {
                    jLongValue = System.currentTimeMillis();
                    l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.G().a(Long.valueOf(jLongValue))});
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jLongValue > 0 && jCurrentTimeMillis - jLongValue < JConstants.DAY) {
                    f.c("TCPTimeManager", "Not yet time to report, last report time: " + jLongValue + ", current time: " + jCurrentTimeMillis);
                    return false;
                }
                long jE = e(context);
                if (jE == 0) {
                    f.i("TCPTimeManager", "bootTimestamp is 0, cannot prepare report");
                    return false;
                }
                f.c("TCPTimeManager", "Report condition met, preparing report. bootTimestamp: " + jE);
                l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.F().a(Long.valueOf(jE))});
                f.c("TCPTimeManager", "Saved bootTimestamp to report SP: " + jE);
                a.a();
                f.c("TCPTimeManager", "Cleared all monitor cache");
                synchronized (b) {
                    a = 0L;
                    l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.E().a(0L)});
                    f.c("TCPTimeManager", "Reset bootTimestamp, will generate new one on next call");
                }
                l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.G().a(Long.valueOf(jCurrentTimeMillis))});
                c(context);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(final Context context) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot report data");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, not report data");
            return;
        }
        final long jLongValue = ((Long) l.a(context, cn.jiguang.e.g.F())).longValue();
        if (jLongValue == 0) {
            return;
        }
        cn.jiguang.ar.l lVarA = cn.jiguang.ar.l.a();
        String str = "tcp_time_report_task_" + jLongValue;
        if (lVarA.b(str)) {
            return;
        }
        lVarA.a(str, new Runnable() { // from class: cn.jiguang.ah.e.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    f.c("TCPTimeManager", "Starting to report data with bootTimestamp: " + jLongValue);
                    JSONArray jSONArray = new JSONArray();
                    ArrayList<cn.jiguang.am.b> arrayList = new ArrayList();
                    int[] iArr = {1, 2, 3, 4, 5, 6};
                    for (int i2 = 0; i2 < 6; i2++) {
                        int i3 = iArr[i2];
                        try {
                            cn.jiguang.am.b bVarC = e.c(context, i3, jLongValue);
                            if (bVarC != null) {
                                arrayList.add(bVarC);
                                bVarC.j();
                                JSONObject jSONObjectB = bVarC.b();
                                if (jSONObjectB != null) {
                                    jSONArray.put(jSONObjectB);
                                    f.c("TCPTimeManager", "Added monitor data for type: " + i3);
                                }
                            }
                        } catch (Throwable th) {
                            f.i("TCPTimeManager", "Failed to load and add monitor data for type: " + i3 + ", error: " + th.getMessage());
                        }
                    }
                    if (jSONArray.length() <= 0) {
                        f.i("TCPTimeManager", "No data to report");
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("data", jSONArray);
                    } catch (Throwable unused) {
                    }
                    cn.jiguang.v.b.a(context, jSONObject, "sdk_moniter");
                    f.c("TCPTimeManager", "Reported " + jSONArray.length() + " monitor data items");
                    StringBuilder sb = new StringBuilder();
                    sb.append("Reported json:");
                    sb.append(jSONObject.toString());
                    f.c("TCPTimeManager", sb.toString());
                    l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.F().a(0L)});
                    f.c("TCPTimeManager", "Cleared report bootTimestamp from SP");
                    for (cn.jiguang.am.b bVar : arrayList) {
                        if (bVar != null) {
                            try {
                                bVar.i();
                            } catch (Throwable th2) {
                                f.i("TCPTimeManager", "Failed to delete file, error: " + th2.getMessage());
                            }
                        }
                    }
                    f.c("TCPTimeManager", "Finished deleting report files for bootTimestamp: " + jLongValue);
                } catch (Throwable th3) {
                    f.b("TCPTimeManager", "Exception in report task: " + th3.getMessage(), th3);
                }
            }
        }, 3000L);
        f.c("TCPTimeManager", "Scheduled report task (delay 3s) with key: " + str);
    }

    public static void a(Context context, int i2, long j2) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot end");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endSucc");
            return;
        }
        if (j2 <= 0) {
            f.i("TCPTimeManager", "id is invalid, cannot end");
            return;
        }
        cn.jiguang.am.b bVarA = a.a(context, i2);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: " + i2);
            return;
        }
        long jB = bVarA.b(j2);
        f.c("TCPTimeManager", "endSucc type: " + i2 + ", costTime: " + jB + "ms, id: " + j2);
        if (i2 == 6 || jB <= 0) {
            return;
        }
        a(context, jB);
    }

    public static void a(Context context, int i2, long j2, int i3, String str) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot end");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endFail");
            return;
        }
        if (j2 <= 0) {
            f.i("TCPTimeManager", "id is invalid, cannot end");
            return;
        }
        cn.jiguang.am.b bVarA = a.a(context, i2);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: " + i2);
            return;
        }
        long jA = bVarA.a(j2, i3, str);
        f.c("TCPTimeManager", "endFail type: " + i2 + ", costTime: " + jA + "ms, id: " + j2 + ", code: " + i3 + ", msg: " + str);
        if (i2 == 6 || jA <= 0) {
            return;
        }
        a(context, jA);
    }

    public static void a(Context context, int i2, String str) {
        if (f(context)) {
            a(context, 6, 1L, i2, str);
        } else {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endInit");
        }
    }

    private static void a(Context context, long j2) {
        cn.jiguang.am.b bVarA;
        if (context == null || j2 <= 0 || (bVarA = a.a(context, 6)) == null || !(bVarA instanceof cn.jiguang.am.d)) {
            return;
        }
        ((cn.jiguang.am.d) bVarA).d(j2);
    }

    public static void a(Context context, Bundle bundle) {
        f.c("TCPTimeManager", "startInit");
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot start");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip startInit");
            return;
        }
        b(context);
        if (bundle == null) {
            f.c("TCPTimeManager", "bundle is null, cannot get start time");
            return;
        }
        long j2 = bundle.getLong("jg_init_start_time", 0L);
        if (j2 <= 0) {
            f.c("TCPTimeManager", "startTime is invalid: " + j2);
            return;
        }
        if (((Boolean) l.a(context, cn.jiguang.e.g.ar())).booleanValue()) {
            f.c("TCPTimeManager", "tcp has close by active");
            return;
        }
        e(context);
        cn.jiguang.am.b bVarA = a.a(context, 6);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: 6");
            return;
        }
        f.c("TCPTimeManager", "startInit startTime: " + j2);
        bVarA.a(j2);
    }
}
