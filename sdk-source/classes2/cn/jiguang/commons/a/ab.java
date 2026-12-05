package cn.jiguang.commons.a;

import com.applovin.sdk.AppLovinEventTypes;
import java.util.Calendar;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ab {
    private static final TimeZone a = TimeZone.getTimeZone("Asia/Shanghai");
    private static final int[] b = {1, 2, 3, 4, 6, 8, 12, 24};

    private ab() {
    }

    private static int a(String str) {
        try {
            return Math.max(ib.a().b(str, 0), 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    private ac b(int i2, JSONObject jSONObject) {
        try {
            if (jSONObject == null) {
                di.a("CmdColCtrl", "c=" + i2 + ", env=null");
                return null;
            }
            if (jSONObject.optInt("cmd", -1) != i2) {
                di.a("CmdColCtrl", "cm: exp=" + i2 + ", act=" + jSONObject.optInt("cmd", -1));
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            if (jSONObjectOptJSONObject != null) {
                return c(i2, jSONObjectOptJSONObject);
            }
            di.a("CmdColCtrl", "c=" + i2 + ", ct=null");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static ac c(int i2, JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("col_delay_times", -1);
            int iOptInt2 = jSONObject.optInt("hour_on", -1);
            int iOptInt3 = jSONObject.optInt("hour_times", -1);
            ac acVar = new ac(i2, iOptInt, iOptInt2, iOptInt3);
            if (b(acVar)) {
                return acVar;
            }
            di.a("CmdColCtrl", "c=" + i2 + ", fi: cs=" + iOptInt + ", ph=" + iOptInt2 + ", ms=" + iOptInt3);
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public /* synthetic */ ab(byte b2) {
        this();
    }

    private static long a(long j2, int i2) {
        try {
            Calendar calendar = Calendar.getInstance(a);
            calendar.setTimeInMillis(j2);
            int i3 = calendar.get(11);
            calendar.set(11, i3 - (i3 % i2));
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public final synchronized void b() {
        try {
            int iA = a("cmd_collect_cold_start_count");
            if (iA >= Integer.MAX_VALUE) {
                di.a("CmdColCtrl", "ecs=max");
                return;
            }
            int i2 = iA + 1;
            ib.a().a("cmd_collect_cold_start_count", i2);
            di.a("CmdColCtrl", "ecs=" + i2);
        } catch (Throwable unused) {
        }
    }

    public static ab a() {
        return ad.a;
    }

    private static boolean b(int i2) {
        try {
            for (int i3 : b) {
                if (i3 == i2) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean a(int i2) {
        return i2 == 4 || i2 == 5 || i2 == 88;
    }

    private static boolean b(ac acVar) {
        if (acVar != null) {
            try {
                if (a(acVar.a) && acVar.b >= 0 && b(acVar.c) && acVar.d > 0) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public final synchronized boolean a(int i2, JSONObject jSONObject) {
        try {
            if (!a(i2)) {
                return true;
            }
            di.a("CmdColCtrl", "ck c=" + i2);
            ac acVarB = b(i2, jSONObject);
            if (acVarB != null) {
                return a(acVarB);
            }
            di.a("CmdColCtrl", "c=" + i2 + ", cfg=inv");
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized boolean a(ac acVar) {
        if (acVar != null) {
            try {
                if (b(acVar)) {
                    di.a("CmdColCtrl", "c=" + acVar.a + ", cs=" + acVar.b + ", ph=" + acVar.c + ", ms=" + acVar.d);
                    int iA = a("cmd_collect_cold_start_count");
                    if (iA < acVar.b) {
                        di.a("CmdColCtrl", "c=" + acVar.a + ", cb: cur=" + iA + ", req=" + acVar.b);
                        return false;
                    }
                    long jA = a(System.currentTimeMillis(), acVar.c);
                    if (jA == -1) {
                        di.a("CmdColCtrl", "c=" + acVar.a + ", ps=inv");
                        return false;
                    }
                    ib ibVarA = ib.a();
                    String str = "cmd_collect_period_start_" + acVar.a;
                    String str2 = "cmd_collect_period_count_" + acVar.a;
                    int iMax = ibVarA.b(str, -1L) == jA ? Math.max(ibVarA.b(str2, 0), 0) : 0;
                    if (iMax >= acVar.d) {
                        di.a("CmdColCtrl", "c=" + acVar.a + ", qb: ps=" + jA + ", use=" + iMax + ", max=" + acVar.d);
                        return false;
                    }
                    int i2 = iMax + 1;
                    ibVarA.a(str, jA);
                    ibVarA.a(str2, i2);
                    di.a("CmdColCtrl", "c=" + acVar.a + ", ok: ps=" + jA + ", use=" + i2 + "/" + acVar.d);
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        di.a("CmdColCtrl", "cfg=inv");
        return false;
    }
}
