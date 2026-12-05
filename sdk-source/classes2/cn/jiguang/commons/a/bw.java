package cn.jiguang.commons.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jpush.android.service.PluginFCMMessagingService;
import com.adjust.sdk.Constants;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class bw {
    private static final byte[] b = {107, 121, 124, 30, 72, 112, 96, 121, 127, 95, 82, 55, 97, 114};
    private static final byte[] c = {114, 95, 77, 55, 96, 127, 121, 95, 78, 118, 122, 56, 120, 84, 14, 81, 102, 89, 112, 121, 68, 74, 109, 100, 103, 89, 67, 124};
    public static String a = null;
    private static String d = null;
    private static String e = null;
    private static String f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f89g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f90h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f91i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f92j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f93k = null;
    private static String l = null;

    private static IBinder a(LinkedBlockingQueue<IBinder> linkedBlockingQueue, String str) throws InterruptedException {
        IBinder iBinderPoll = linkedBlockingQueue.poll(3L, TimeUnit.SECONDS);
        if (iBinderPoll == null) {
            di.d("IDUtils", str + " service connect timeout");
        }
        return iBinderPoll;
    }

    private static String b(Context context) {
        if (context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(d)) {
            return d;
        }
        cg cgVar = new cg();
        try {
            Intent intent = new Intent(hf.a(c));
            intent.setPackage(hf.a(b));
            boolean zBindService = context.bindService(intent, cgVar, 1);
            if (!zBindService) {
                if (zBindService) {
                    a(context, cgVar);
                }
                return "";
            }
            IBinder iBinderA = a(cgVar.a, PluginFCMMessagingService.ImportanceV.Manufacturer.HONOR);
            if (iBinderA == null) {
                if (zBindService) {
                    a(context, cgVar);
                }
                return "";
            }
            String strB = b(new cb(iBinderA).a(context));
            if (!TextUtils.isEmpty(strB)) {
                d = strB;
            }
            if (zBindService) {
                a(context, cgVar);
            }
            return strB;
        } catch (Throwable th) {
            try {
                di.d("IDUtils", "honor route error: " + th.getMessage());
                return "";
            } finally {
                if (0 != 0) {
                    a(context, cgVar);
                }
            }
        }
    }

    private static String c(Context context) {
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            String str = f.c;
            String strB = hx.b("Mpy0fkBSw1N+kug2cBPj2YJ2JkldBoT0Hj8EbMwXMGU=", str);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            String strB2 = hx.b("Mpy0fkBSw1N+kug2cBPj2dTFEwqSue3aUHyxqBhF0BWQuC1TiTYwRmpXbBFYowSK", str);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            Intent intent = new Intent(strB2);
            intent.setPackage(strB);
            de deVar = new de();
            boolean zBindService = context.bindService(intent, deVar, 1);
            if (zBindService) {
                try {
                    IBinder iBinderA = a(deVar.a, "zui");
                    if (iBinderA == null) {
                        if (zBindService) {
                            a(context, deVar);
                        }
                        return "";
                    }
                    String strB3 = b(new dd(iBinderA).a());
                    if (!TextUtils.isEmpty(strB3)) {
                        e = strB3;
                    }
                    if (zBindService) {
                        a(context, deVar);
                    }
                    return strB3;
                } catch (Throwable th) {
                    try {
                        di.d("IDUtils", "zui service get error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            a(context, deVar);
                        }
                    }
                }
                di.d("IDUtils", "zui route exception: " + th.toString());
            } else {
                di.d("IDUtils", "zui service bind failed");
            }
            return "";
        } catch (Throwable th2) {
            di.d("IDUtils", "zui route exception: " + th2.toString());
        }
    }

    private static String d(Context context) {
        try {
            return b(new co(context).a());
        } catch (Throwable th) {
            di.d("IDUtils", "nubia route error: " + th.getMessage());
            return "";
        }
    }

    private static String e(Context context) {
        try {
            if (!TextUtils.isEmpty(f)) {
                return f;
            }
            String str = f.c;
            String strB = hx.b("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVtSyGK74B1pfv+DoniV/u8H", str);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            String strB2 = hx.b("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVsaSg3goTgfCOA0dOFWjVLPc7dVv4XHGL0Dk7MQTYMVQw==", str);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            Intent intent = new Intent();
            intent.setClassName(strB, strB2);
            cs csVar = new cs();
            boolean zBindService = context.bindService(intent, csVar, 1);
            if (zBindService) {
                try {
                    IBinder iBinderA = a(csVar.a, Constants.REFERRER_API_SAMSUNG);
                    if (iBinderA == null) {
                        if (zBindService) {
                            a(context, csVar);
                        }
                        return "";
                    }
                    String strB3 = b(new cr(iBinderA).a(context));
                    if (!TextUtils.isEmpty(strB3)) {
                        f = strB3;
                    }
                    if (zBindService) {
                        a(context, csVar);
                    }
                    return strB3;
                } catch (Throwable th) {
                    try {
                        di.d("IDUtils", "sumsung service get error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            a(context, csVar);
                        }
                    }
                }
                di.d("IDUtils", "sumsung route exception: " + th.toString());
            } else {
                di.d("IDUtils", "sumsung service bind failed");
            }
            return "";
        } catch (Throwable th2) {
            di.d("IDUtils", "sumsung route exception: " + th2.toString());
        }
    }

    private static String f(Context context) {
        try {
            return b(new cm(context).a());
        } catch (Throwable th) {
            di.d("IDUtils", "meizu route error: " + th.getMessage());
            return "";
        }
    }

    private static String g(Context context) {
        try {
            if (!TextUtils.isEmpty(f89g)) {
                return f89g;
            }
            String str = f.c;
            String strB = hx.b("qFFOesfckPwVmbfqzGl5oG9IMWwJa4PjDfKEUokUsrU=", str);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            String strB2 = hx.b("qFFOesfckPwVmbfqzGl5oOMkBF5tSSPHMYAiT/owwSwoCrUg5HXoJRYDJrCupV3K", str);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            String strB3 = hx.b("/3gurUKcGzqF8/YMsL45D9RvCsSd5y5lQDTuvU2S5vtG2aMIkkluUNr+NKF2loi0", str);
            if (TextUtils.isEmpty(strB3)) {
                return "";
            }
            Intent intent = new Intent(strB3);
            intent.setPackage(strB);
            intent.setAction(strB3);
            String strA = a(context, intent, "action");
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            Intent intent2 = new Intent(strB3);
            intent2.setClassName(strB, strB2);
            String strA2 = a(context, intent2, "class");
            return !TextUtils.isEmpty(strA2) ? strA2 : "";
        } catch (Throwable th) {
            di.d("IDUtils", "oppo route exception: " + th.toString());
        }
    }

    private static String h(Context context) {
        try {
            cw cwVar = new cw(context);
            cwVar.a("");
            return b(cwVar.a());
        } catch (Throwable th) {
            di.d("IDUtils", "vivo route error: " + th.getMessage());
            return "";
        }
    }

    private static String i(Context context) {
        if (context == null) {
            return "";
        }
        try {
            if (!TextUtils.isEmpty(f90h)) {
                return f90h;
            }
            String str = f.c;
            String strB = hx.b("AVy8x+cBVze9OKJHZKioHyNDBGqtEllVM4dvG69zMJc=", str);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            Intent intent = new Intent(strB);
            String strB2 = hx.b("8lAhWp7NB89J3VIJU4lIGQtLf0YkfPcfFvWDnnGUuiQ=", str);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            String strB3 = hx.b("8lAhWp7NB89J3VIJU4lIGQnPwmB8zgbENyN+gUA8dpRI7pO4GGAXufB+HCPmLRg7bL9N6o9V3Rxxk98J3lyy6g==", str);
            if (TextUtils.isEmpty(strB3)) {
                return "";
            }
            ComponentName componentName = new ComponentName(strB2, strB3);
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            by byVar = new by();
            boolean zBindService = context.bindService(intent2, byVar, 1);
            if (zBindService) {
                try {
                    IBinder iBinderA = a(byVar.a, "asus");
                    if (iBinderA == null) {
                        if (zBindService) {
                            a(context, byVar);
                        }
                        return "";
                    }
                    String strB4 = b(new bx(iBinderA).a());
                    if (!TextUtils.isEmpty(strB4)) {
                        f90h = strB4;
                    }
                    if (zBindService) {
                        a(context, byVar);
                    }
                    return strB4;
                } catch (Throwable th) {
                    try {
                        di.d("IDUtils", "asus service get error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            a(context, byVar);
                        }
                    }
                }
                di.d("IDUtils", "asus route exception: " + th.toString());
            }
            return "";
        } catch (Throwable th2) {
            di.d("IDUtils", "asus route exception: " + th2.toString());
        }
    }

    private static String j(Context context) {
        if (!TextUtils.isEmpty(f91i)) {
            return f91i;
        }
        try {
            String strB = b(new cy(context).a());
            if (!TextUtils.isEmpty(strB)) {
                f91i = strB;
            }
            return strB;
        } catch (Throwable th) {
            di.d("IDUtils", "msa route error: " + th.getMessage());
            return "";
        }
    }

    public static String a() {
        try {
            String str = f.c;
            String strB = hx.b("+Fc+/S0DV5xukan0E/9N4RvXQpEI8h8+6y3k9NAvwjLhqIYeN+juscczCl6Sq6PxwLAq9CdDlLtmxsbD83akRg==", str);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            Intent intent = new Intent(strB);
            String strB2 = hx.b("+Fc+/S0DV5xukan0E/9N4VArQdi8pEVBp8UquAC8VbE=", str);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            intent.setPackage(strB2);
            ca caVar = new ca();
            if (gy.a().bindService(intent, caVar, 1)) {
                try {
                    if (caVar.a) {
                        di.d("IDUtils", "google service repeat bind");
                        gy.a().unbindService(caVar);
                        return "";
                    }
                    String strA = new bz(caVar.b.take()).a();
                    gy.a().unbindService(caVar);
                    return strA;
                } catch (Throwable th) {
                    try {
                        di.d("IDUtils", "google service get error: " + th.getMessage());
                        return "";
                    } finally {
                        gy.a().unbindService(caVar);
                    }
                }
            }
            di.d("IDUtils", "google service bind failed");
        } catch (Throwable th2) {
            di.d("IDUtils", "google route exception: " + th2.toString());
        }
        return "";
    }

    private static String b(String str) {
        return a(str) ? str.trim() : "";
    }

    private static String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
            String str = f.c;
            String strB = hx.b("CV+BUnOM9r9hBWkUu5oSnA==", str);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            String strB2 = hx.b("axDZqud6H+CDQBXA/yBXOiEPy9gW6px8eLENPXdBlBHSZeanEgWxhi72s58AM6wZ", str);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            Intent intent = new Intent(strB2);
            intent.setPackage(strB);
            ci ciVar = new ci();
            boolean zBindService = context.bindService(intent, ciVar, 1);
            if (zBindService) {
                try {
                    IBinder iBinderA = a(ciVar.a, PluginFCMMessagingService.ImportanceV.Manufacturer.HUAWEI);
                    if (iBinderA == null) {
                        if (zBindService) {
                            a(context, ciVar);
                        }
                        return "";
                    }
                    String strB3 = b(new ch(iBinderA).a());
                    if (!TextUtils.isEmpty(strB3)) {
                        a = strB3;
                    }
                    if (zBindService) {
                        a(context, ciVar);
                    }
                    return strB3;
                } catch (Throwable th) {
                    try {
                        di.d("IDUtils", "hw service get error: " + th.getMessage());
                        return "";
                    } finally {
                        if (zBindService) {
                            a(context, ciVar);
                        }
                    }
                }
                di.d("IDUtils", "hw route exception: " + th.toString());
            } else {
                di.d("IDUtils", "hw service bind failed");
            }
        } catch (Throwable th2) {
            di.d("IDUtils", "hw route exception: " + th2.toString());
        }
        return "";
    }

    private static String a(Context context, Intent intent, String str) {
        boolean zBindService;
        cq cqVar = new cq();
        try {
            zBindService = context.bindService(intent, cqVar, 1);
            if (!zBindService) {
                if (zBindService) {
                    a(context, cqVar);
                }
                return "";
            }
            try {
                IBinder iBinderA = a(cqVar.a, PluginFCMMessagingService.ImportanceV.Manufacturer.OPPO);
                if (iBinderA == null) {
                    if (zBindService) {
                        a(context, cqVar);
                    }
                    return "";
                }
                String strB = b(new cp(iBinderA).a(context));
                if (!TextUtils.isEmpty(strB)) {
                    f89g = strB;
                }
                if (zBindService) {
                    a(context, cqVar);
                }
                return strB;
            } catch (Throwable th) {
                th = th;
                try {
                    di.d("IDUtils", "oppo service get error " + str + ": " + th.getMessage());
                    return "";
                } finally {
                    if (zBindService) {
                        a(context, cqVar);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            zBindService = false;
        }
    }

    public static String a(boolean z) {
        try {
            Context contextA = gy.a();
            String strB = ay.a().b(AnalyticsListener.EVENT_AUDIO_UNDERRUN, z);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            String lowerCase = strB.trim().toLowerCase(Locale.ROOT);
            String str = f.c;
            String strB2 = hx.b("KACzk43fXSu6fNDY3NHiRg==", str);
            String strB3 = hx.b("1uhzqUdzasJ2ZR3KEL+MzQ==", str);
            if (!TextUtils.isEmpty(strB2) && lowerCase.equals(strB2)) {
                return a(contextA);
            }
            if (!TextUtils.isEmpty(strB3) && lowerCase.equals(strB3)) {
                String strB4 = b(contextA);
                return !TextUtils.isEmpty(strB4) ? strB4 : a(contextA);
            }
            String strB5 = hx.b("abElWL6JFOA3DmtpsVXe5g==", str);
            String strB6 = hx.b("qqDQS9ZdTx8AkhCp5nUUmQ==", str);
            if ((!TextUtils.isEmpty(strB5) && lowerCase.equals(strB5)) || (!TextUtils.isEmpty(strB6) && lowerCase.equals(strB6))) {
                return b(cx.a(contextA));
            }
            String strB7 = hx.b("ZCUqO8ru60AnJTvdxNftwg==", str);
            if (!TextUtils.isEmpty(strB7) && lowerCase.equals(strB7)) {
                return h(contextA);
            }
            String strB8 = hx.b("Sqo/G40afBQEk/ThxiHCDA==", str);
            if ((TextUtils.isEmpty(strB8) || !lowerCase.equals(strB8)) && !PluginFCMMessagingService.ImportanceV.Manufacturer.ONEPLUS.equals(lowerCase) && !PluginFCMMessagingService.ImportanceV.Manufacturer.REALME.equals(lowerCase) && !"oplus".equals(lowerCase)) {
                String strB9 = hx.b("Fl44OKc45ZSCqG4pxdgAdA==", str);
                if (!TextUtils.isEmpty(strB9) && lowerCase.equals(strB9)) {
                    return e(contextA);
                }
                String strB10 = hx.b("v4ibuvMAw0xxYGyCW947bw==", str);
                String strB11 = hx.b("lJTl9z+ZycJlu+D6qavE9g==", str);
                if ((!TextUtils.isEmpty(strB10) && lowerCase.equals(strB10)) || (!TextUtils.isEmpty(strB11) && lowerCase.equals(strB11))) {
                    return f(contextA);
                }
                String strB12 = hx.b("7UUoz3VX0wN8BuYNQ77o2g==", str);
                if (!TextUtils.isEmpty(strB12) && lowerCase.equals(strB12)) {
                    return d(contextA);
                }
                String strB13 = hx.b("NftKgs8fjwuVYJ3VslncvA==", str);
                String strB14 = hx.b("Wq1559o9+HHChTmry59Bkg==", str);
                if ((!TextUtils.isEmpty(strB13) && lowerCase.equals(strB13)) || (!TextUtils.isEmpty(strB14) && lowerCase.equals(strB14))) {
                    return c(contextA);
                }
                String strB15 = hx.b("fmTCWm9ViPlyzM8H0bOrgw==", str);
                if (!TextUtils.isEmpty(strB15) && lowerCase.equals(strB15)) {
                    return i(contextA);
                }
                String strB16 = hx.b("bbyVCf9F4jMXWPUAeT3frw==", str);
                if (!TextUtils.isEmpty(strB16) && lowerCase.equals(strB16)) {
                    if (TextUtils.isEmpty(f92j)) {
                        String strB17 = b(new cy(contextA).a());
                        if (!TextUtils.isEmpty(strB17)) {
                            f92j = strB17;
                        }
                    }
                    return TextUtils.isEmpty(f92j) ? "" : f92j;
                }
                String strB18 = hx.b("0kbg5dLQpyr1z+M/7Qkp7A==", str);
                if (TextUtils.isEmpty(strB18) || !lowerCase.equals(strB18)) {
                    String property = System.getProperty("ro.build.freeme.label");
                    if (TextUtils.isEmpty(property) || !property.equalsIgnoreCase("FREEMEOS")) {
                        String strB19 = hx.b("7kOXkVyi2CnACIIN3msOQg==", str);
                        if (TextUtils.isEmpty(strB19) || !lowerCase.equals(strB19)) {
                            String property2 = System.getProperty("ro.ssui.product");
                            if (TextUtils.isEmpty(property2) || property2.equalsIgnoreCase("unknown")) {
                                di.d("IDUtils", "unsupported device: " + lowerCase);
                                return "";
                            }
                        }
                        if (TextUtils.isEmpty(l)) {
                            String strB20 = b(new cy(contextA).a());
                            if (!TextUtils.isEmpty(strB20)) {
                                l = strB20;
                            }
                        }
                        return TextUtils.isEmpty(l) ? "" : l;
                    }
                }
                if (TextUtils.isEmpty(f93k)) {
                    String strB21 = b(new cy(contextA).a());
                    if (!TextUtils.isEmpty(strB21)) {
                        f93k = strB21;
                    }
                }
                return TextUtils.isEmpty(f93k) ? "" : f93k;
            }
            String strG = g(contextA);
            return (!TextUtils.isEmpty(strG) || PluginFCMMessagingService.ImportanceV.Manufacturer.OPPO.equals(lowerCase)) ? strG : j(contextA);
        } catch (Throwable th) {
            di.d("IDUtils", "local get failed:" + th.getMessage());
        }
    }

    private static void a(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable th) {
            di.d("IDUtils", "unbind service error: " + th.getMessage());
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strTrim = str.trim();
        return (TextUtils.isEmpty(strTrim) || JsonUtils.EMPTY_JSON.equals(strTrim) || "00000000-0000-0000-0000-000000000000".equals(strTrim)) ? false : true;
    }
}
