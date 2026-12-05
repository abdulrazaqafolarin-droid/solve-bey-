package cn.jiguang.q;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jiguang.ar.o;
import cn.jiguang.ar.p;
import cn.jiguang.ar.u;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static String a = "";
    private static String b;
    private static Boolean c;
    private static volatile boolean d;
    private static Pair<String, Long> e;
    private static final ArrayList<String> f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayList<String> f248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ArrayList<String> f249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ArrayList<String> f250i;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f248g = arrayList;
        f249h = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        f250i = arrayList2;
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList2.add("com.huawei.android.launcher.permission.CHANGE_BADGE");
        arrayList2.add("com.vivo.notification.permission.BADGE_ICON");
        arrayList2.add("com.hihonor.android.launcher.permission.CHANGE_BADGE");
    }

    public static long a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : b(packageInfo);
    }

    private static long b(PackageInfo packageInfo) {
        return packageInfo.versionCode;
    }

    public static String c(Context context) {
        StringBuilder sb;
        Bundle bundle;
        if (b == null && context != null) {
            try {
                String strC = cn.jiguang.d.a.c(context);
                b = strC;
                if (strC != null) {
                    sb = new StringBuilder();
                    sb.append("get option channel - ");
                    sb.append(b);
                } else {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                        String strA = a(bundle, "JPUSH_CHANNEL");
                        b = strA;
                        if (!TextUtils.isEmpty(strA)) {
                            b = u.b(b);
                        }
                    }
                    sb = new StringBuilder();
                    sb.append("manifest:channel - ");
                    sb.append(b);
                }
                cn.jiguang.r.f.d("CheckManifestHelper", sb.toString());
            } catch (Throwable unused) {
            }
        }
        return b;
    }

    public static Pair<String, Long> d(Context context) {
        if (e == null) {
            try {
                PackageInfo packageInfoA = o.a(context, 0);
                if (packageInfoA != null) {
                    String str = packageInfoA.versionName;
                    byte[] bytes = str.getBytes("UTF-8");
                    if (bytes.length > 30) {
                        str = new String(bytes, 0, 30);
                    }
                    e = new Pair<>(str, Long.valueOf(a(packageInfoA)));
                } else {
                    cn.jiguang.r.f.d("CheckManifestHelper", "NO versionCode or versionName defined in manifest.");
                }
            } catch (Throwable unused) {
                cn.jiguang.r.f.d("CheckManifestHelper", "NO versionCode or versionName defined in manifest.");
            }
        }
        return e;
    }

    public static int e(Context context) {
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            cn.jiguang.r.f.n("CheckManifestHelper", "errorcode:10001,metadata: JCore appKey - not defined in manifest");
            cn.jiguang.ar.a.a(context, " 未在manifest中配置AppKey", -1);
            return 10001;
        }
        if (strA.length() == 24) {
            return 0;
        }
        cn.jiguang.r.f.n("CheckManifestHelper", "errorcode:1008,Invalid appKey : " + strA + ", Please get your Appkey from JIGUANG web console!");
        cn.jiguang.ar.a.a(context, " AppKey:" + strA + " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致", -1);
        return AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED;
    }

    public static int f(Context context) {
        c(context);
        if (c.a().e() || c.a().d()) {
            String str = context.getPackageName() + cn.jiguang.a.a.a;
            if (!p.b(context, str)) {
                cn.jiguang.r.f.m("CheckManifestHelper", "The permission should be defined - " + str);
                return 1001;
            }
        }
        for (String str2 : f248g) {
            if (!p.a(context, str2)) {
                cn.jiguang.r.f.m("CheckManifestHelper", "The permissoin is required - " + str2);
                return AnalyticsListener.EVENT_LOAD_CANCELED;
            }
        }
        for (String str3 : f249h) {
            if (!p.b(context, str3)) {
                cn.jiguang.r.f.i("CheckManifestHelper", "We recommend you add the permission - " + str3);
            }
        }
        for (String str4 : f250i) {
            if (!p.b(context, str4)) {
                cn.jiguang.r.f.k("CheckManifestHelper", "We recommend you add the permission - " + str4 + ",Otherwise set badge number will failed");
            }
        }
        for (String str5 : f) {
            if (!p.b(context, str5)) {
                cn.jiguang.r.f.i("CheckManifestHelper", "We recommend you add the permission - " + str5 + ", otherwise you can not locate the devices.");
            }
        }
        return 0;
    }

    private static String g(Context context) {
        try {
            String strA = cn.jiguang.e.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            if (!d) {
                d = true;
                cn.jiguang.r.f.h("CheckManifestHelper", "runtime/manifest appkey empty, fallback to persisted appkey");
            }
            return strA;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("CheckManifestHelper", "[getAppKey] read persisted appkey failed: " + th.getMessage());
            return "";
        }
    }

    public static String a(Context context) {
        try {
            if (c == null && !TextUtils.isEmpty(JConstants.APP_KEY)) {
                return JConstants.APP_KEY;
            }
        } catch (Throwable unused) {
            c = Boolean.FALSE;
        }
        String strB = b(context);
        return !TextUtils.isEmpty(strB) ? strB : g(context);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:10:0x0017, B:13:0x0029, B:15:0x002d, B:17:0x0039, B:19:0x0043, B:21:0x0049, B:23:0x004f, B:26:0x0060, B:25:0x005d, B:27:0x0082), top: B:31:0x0015 }] */
    public static String b(Context context) {
        String strA;
        Bundle bundle;
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        if (TextUtils.isEmpty(a)) {
            try {
                if (context != null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                        strA = "";
                    } else {
                        strA = a(bundle, "JPUSH_APPKEY");
                        if (!TextUtils.isEmpty(strA)) {
                            strA = strA.toLowerCase(Locale.getDefault());
                        }
                    }
                    if (TextUtils.isEmpty("") || TextUtils.isEmpty(strA)) {
                        a = strA;
                    } else {
                        String lowerCase = "".toLowerCase(Locale.getDefault());
                        if (lowerCase.contains(strA)) {
                            a = strA;
                        } else {
                            cn.jiguang.r.f.d("CheckManifestHelper", "[key-step]appkey " + strA + " not in limitAppkeys:" + lowerCase);
                            cn.jiguang.r.f.l("CheckManifestHelper", "[key-step]You use the customized sdk, but your appkey not in valid appkey list. If you want to enable it, please contact us.");
                        }
                    }
                } else {
                    cn.jiguang.r.f.c("CheckManifestHelper", "[getAppKey] context is null");
                }
            } catch (Throwable unused) {
            }
        }
        return a;
    }

    public static String a(Bundle bundle, String str) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return null;
        }
        return obj.toString();
    }

    public static void a(Context context, String str) {
        b = str;
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aa().a(str)});
        c(context);
        cn.jiguang.f.b.a(str);
    }
}
