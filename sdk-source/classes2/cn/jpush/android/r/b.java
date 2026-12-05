package cn.jpush.android.r;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static HashMap<Integer, HashMap<Integer, cn.jpush.android.t.a>> a = new HashMap<>();
    private static HashMap<Integer, HashMap<Integer, cn.jpush.android.t.a>> b = new HashMap<>();

    private static long a(Context context) {
        long j2 = 0;
        try {
            String strB = cn.jpush.android.p.a.b(context);
            if (!TextUtils.isEmpty(strB)) {
                String[] strArrSplit = strB.split(",");
                long j3 = Long.parseLong(strArrSplit[0]);
                int i2 = Integer.parseInt(strArrSplit[1]);
                Logger.d("InAppHelper", "checkUnionTopBannerTime, topBanner exposureTime: " + j3 + ", server exposureTime: " + i2);
                long jCurrentTimeMillis = System.currentTimeMillis() - (j3 + 3000);
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 0;
                }
                long j4 = i2;
                if (jCurrentTimeMillis < j4) {
                    j2 = j4 - jCurrentTimeMillis;
                }
                Logger.d("InAppHelper", "checkUnionTopBannerTime, should delay time: " + j2 + ", leftTime: " + jCurrentTimeMillis);
            }
        } catch (Throwable unused) {
        }
        return j2;
    }

    public static long b(Context context, long j2) {
        try {
            long jA = cn.jpush.android.p.a.a(context);
            Logger.d("InAppHelper", "getIntervalTime lastShowMessageTime=" + jA);
            if (jA <= 0) {
                return j2;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAbs = Math.abs(jCurrentTimeMillis - jA);
            Logger.d("InAppHelper", "getIntervalTime currentTimeMillis=" + jCurrentTimeMillis);
            Logger.d("InAppHelper", "getIntervalTime diff=" + jAbs);
            if (jAbs > j2) {
                Logger.d("InAppHelper", "getIntervalTime return value= 0");
                return 0L;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("getIntervalTime return value= ");
            long j3 = j2 - jAbs;
            sb.append(j3);
            Logger.d("InAppHelper", sb.toString());
            return j3;
        } catch (Throwable unused) {
            Logger.d("InAppHelper", "getIntervalTime return intervalTime= " + j2);
            return j2;
        }
    }

    private static cn.jpush.android.t.a c(Context context, cn.jpush.android.d.d dVar, int i2) {
        boolean zC = cn.jpush.android.u.b.c(i2);
        if (40 != i2 && !zC) {
            return new cn.jpush.android.t.a().e(-1).f(-1);
        }
        DisplayMetrics displayMetricsA = n.a(context);
        cn.jpush.android.t.a aVarF = new cn.jpush.android.t.a().a(Float.valueOf(0.3f)).b(Float.valueOf(0.3f)).a(Integer.valueOf((int) (displayMetricsA.heightPixels * 0.5f))).b(Integer.valueOf((int) (displayMetricsA.widthPixels * 0.9f))).c(Integer.valueOf(dVar.aH == 0 ? 48 : 80)).d(65824).e(Integer.valueOf(displayMetricsA.heightPixels)).f(Integer.valueOf(zC ? -2 : n.a(context, 94)));
        Boolean bool = Boolean.TRUE;
        return aVarF.a(true).a(bool).b(bool).b(true).a(dVar.bb * 1000).b(500.0f).c(500.0f);
    }

    public static long a(Context context, long j2, boolean z) {
        long j3;
        StringBuilder sb;
        long jMax = Math.max(System.currentTimeMillis() - cn.jpush.android.s.a.a(), 0L);
        long jMax2 = Math.max(j2, 0L);
        long jA = a(context);
        if (z) {
            j3 = jMax2 > jMax ? jMax2 - jMax : 0L;
        } else {
            j3 = jMax2;
        }
        long jMax3 = Math.max(jA, j3);
        Logger.d("InAppHelper", "getDelayDisplayTime - stayForegroundTime: " + jMax + ", delayDisTime: " + jMax2 + ", unionDelayTime: " + jA + ", foreDelayTime: " + j3 + ", realDelayTime: " + jMax3);
        if (jMax3 > 0) {
            sb = new StringBuilder();
            sb.append("notify inapp should delay to show, delay time: ");
            sb.append(jMax3);
        } else {
            sb = new StringBuilder();
            sb.append("notify inapp display directory, stay foreground time: ");
            sb.append(jMax);
        }
        sb.append(", server delay time: ");
        sb.append(jMax2);
        Logger.d("InAppHelper", sb.toString());
        return jMax3;
    }

    private static cn.jpush.android.t.a b(Context context, cn.jpush.android.d.d dVar, int i2) {
        boolean zC = cn.jpush.android.u.b.c(i2);
        if (40 != i2 && !zC) {
            return new cn.jpush.android.t.a().e(-1).f(-1);
        }
        DisplayMetrics displayMetricsA = n.a(context);
        cn.jpush.android.t.a aVarB = new cn.jpush.android.t.a().a(Float.valueOf(0.3f)).b(Float.valueOf(0.3f)).a(Integer.valueOf((int) (displayMetricsA.heightPixels * 0.5f))).b(Integer.valueOf((int) (displayMetricsA.widthPixels * 0.9f))).e(-1).f(Integer.valueOf(zC ? -2 : n.a(context, 94))).c(Integer.valueOf(dVar.aH == 0 ? 48 : 80)).d(65824).a(Integer.valueOf((int) (displayMetricsA.heightPixels * 0.5f))).b(Integer.valueOf((int) (displayMetricsA.widthPixels * 0.9f)));
        Boolean bool = Boolean.TRUE;
        return aVarB.a(true).a(bool).b(bool).b(true).a(dVar.bb * 1000).b(500.0f).c(500.0f);
    }

    public static cn.jpush.android.t.a a(Context context, int i2) {
        HashMap<Integer, cn.jpush.android.t.a> map;
        HashMap<Integer, HashMap<Integer, cn.jpush.android.t.a>> map2;
        String str;
        int i3 = context.getResources().getConfiguration().orientation;
        Logger.d("InAppHelper", "current orientation state: " + i3 + " type=" + i2);
        if (i3 < 0) {
            str = "[getLayoutConfig] get screen orientation failed, curOrientation: " + i3;
        } else {
            if (i3 == 2) {
                map2 = b;
            } else {
                if (i3 == 1) {
                    map2 = a;
                } else {
                    map = null;
                }
                Logger.d("InAppHelper", "current map: " + map + " type=" + i2);
                if (map == null && map.size() != 0) {
                    return map.get(Integer.valueOf(i3));
                }
                str = "current is null ";
            }
            map = map2.get(Integer.valueOf(i2));
            Logger.d("InAppHelper", "current map: " + map + " type=" + i2);
            if (map == null) {
            }
            str = "current is null ";
        }
        Logger.d("InAppHelper", str);
        return null;
    }

    public static void a(Context context, long j2) {
        cn.jpush.android.p.a.a(context, System.currentTimeMillis() + "," + (j2 * 1000));
    }

    public static void a(Context context, cn.jpush.android.d.d dVar, int i2) {
        a.clear();
        b.clear();
        cn.jpush.android.t.a aVarB = b(context, dVar, i2);
        HashMap<Integer, cn.jpush.android.t.a> map = new HashMap<>();
        map.put(1, aVarB);
        a.put(Integer.valueOf(i2), map);
        cn.jpush.android.t.a aVarC = c(context, dVar, i2);
        HashMap<Integer, cn.jpush.android.t.a> map2 = new HashMap<>();
        map2.put(2, aVarC);
        b.put(Integer.valueOf(i2), map2);
    }
}
