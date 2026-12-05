package cn.jiguang.p;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import cn.jiguang.ar.k;
import com.applovin.shadow.okio.Utf8;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static final ArrayList<String> a;
    private static final ArrayList<String> b;
    private static boolean c;
    private static Boolean d;
    private static final String e;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        a = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        b = arrayList2;
        arrayList.add(k.b(new byte[]{122, 103, 123, Utf8.REPLACEMENT_BYTE, 67, 79, 113, 125, 56, 127, 85, 87, 106, 107, 122, 120, 85, 78, 109}));
        arrayList2.add(k.b(new byte[]{107, 121, 124, 30, 84, 124, 102, 117, 116, 94, 84, 55, 105, 120, 117, 66, 79, 112, 108, 56, 96, 65, 68, 118, 127, 120, 125, 95, 65, 125, 109, 100}));
        e = "Xiaomi".toLowerCase();
    }

    public static cn.jiguang.n.c a(Context context, PackageManager packageManager, String str, String str2) {
        StringBuilder sb;
        String message;
        if (packageManager != null && !TextUtils.isEmpty(str)) {
            try {
                int iCheckPermission = packageManager.checkPermission(str + ".permission.JPUSH_MESSAGE", str);
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    String strA = cn.jiguang.q.a.a(context);
                    Intent intent = new Intent();
                    intent.setClassName(str, "cn.jpush.android.service.PushService");
                    boolean z = packageManager.resolveService(intent, 0) != null;
                    if (iCheckPermission == 0 && z && !TextUtils.isEmpty(strA) && strA.length() == 24) {
                        cn.jiguang.n.c cVar = new cn.jiguang.n.c(str, str2, applicationInfo.targetSdkVersion);
                        cVar.d = str + ".DownloadProvider";
                        return cVar;
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                sb = new StringBuilder();
                sb.append("checkWhetherToStart exception:");
                message = e2.toString();
                sb.append(message);
                cn.jiguang.r.f.i("JComponentHelper", sb.toString());
            } catch (Throwable th) {
                sb = new StringBuilder();
                sb.append("checkWhetherToStart throwable:");
                message = th.getMessage();
                sb.append(message);
                cn.jiguang.r.f.i("JComponentHelper", sb.toString());
            }
        }
        return null;
    }

    private static void b(Context context, boolean z, Class cls) {
        try {
            if (context == null) {
                cn.jiguang.r.f.j("JComponentHelper", "context is null, give up setComponentEnabled");
                return;
            }
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            if (packageManager == null) {
                cn.jiguang.r.f.j("JComponentHelper", "PackageManager is null, give up setComponentEnabled");
                return;
            }
            int i2 = z ? 1 : 2;
            ComponentName componentName = new ComponentName(context, (Class<?>) cls);
            if (packageManager.getComponentEnabledSetting(componentName) == i2) {
                cn.jiguang.r.f.c("JComponentHelper", componentName.getClassName() + " enabled is :" + z + ", no need repeat set.");
                return;
            }
            cn.jiguang.r.f.c("JComponentHelper", componentName + " setDownloadProviderEnabledSetting newState: " + i2);
            packageManager.setComponentEnabledSetting(componentName, i2, 1);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JComponentHelper", "setContentProviderEnabled throwable:" + th.getMessage());
        }
    }

    public static void a(Context context, boolean z) {
        try {
            if (c == z) {
                return;
            }
            c = z;
            a(context, z, "cn.jpush.android.intent.DaemonService", Class.forName("cn.jpush.android.service.DaemonService", false, context.getClassLoader()));
            b(context, z, Class.forName("cn.jpush.android.service.DownloadProvider", false, context.getClassLoader()));
            a(context, z, Class.forName("cn.jpush.android.service.DActivity", false, context.getClassLoader()));
            a(context, z, Class.forName("cn.jpush.android.service.BActivity", false, context.getClassLoader()));
        } catch (Throwable th) {
            cn.jiguang.r.f.c("JComponentHelper", "setComponentEnable failed, " + th.getMessage());
        }
    }

    private static boolean b(Context context) {
        try {
            String strT = cn.jiguang.ar.a.a().t(context);
            return !TextUtils.isEmpty(strT) && TextUtils.equals(e, strT.toLowerCase());
        } catch (Throwable th) {
            cn.jiguang.r.f.j("JComponentHelper", "get MANUFACTURER failed - error:" + th);
            return false;
        }
    }

    private static void a(Context context, boolean z, Class cls) {
        try {
            if (context == null) {
                cn.jiguang.r.f.j("JComponentHelper", "context is null, give up setComponentEnabled");
                return;
            }
            if (cls == null) {
                return;
            }
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            if (packageManager == null) {
                cn.jiguang.r.f.j("JComponentHelper", "PackageManager is null, give up setComponentEnabled");
                return;
            }
            int i2 = z ? 1 : 2;
            ComponentName componentName = new ComponentName(context, (Class<?>) cls);
            if (packageManager.getComponentEnabledSetting(componentName) == i2) {
                cn.jiguang.r.f.c("JComponentHelper", componentName.getClassName() + " enabled is :" + z + ", no need repeat set.");
                return;
            }
            cn.jiguang.r.f.c("JComponentHelper", componentName + " setActivityEnabledSetting newState: " + i2);
            packageManager.setComponentEnabledSetting(componentName, i2, 1);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JComponentHelper", "setActivityEnabled throwable:" + th.getMessage());
        }
    }

    private static void a(Context context, boolean z, String str, Class cls) {
        String str2;
        try {
            if (context == null) {
                cn.jiguang.r.f.j("JComponentHelper", "context is null, give up setComponentEnabled");
                return;
            }
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            if (packageManager == null) {
                cn.jiguang.r.f.j("JComponentHelper", "PackageManager is null, give up setComponentEnabled");
                return;
            }
            String packageName = context.getPackageName();
            int i2 = z ? 1 : 2;
            Intent intent = new Intent();
            intent.setPackage(packageName);
            intent.setAction(str);
            ResolveInfo resolveInfoResolveService = packageManager.resolveService(intent, 512);
            if (resolveInfoResolveService != null) {
                ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                if (serviceInfo == null) {
                    return;
                }
                String str3 = serviceInfo.name;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                try {
                    if (cls.isAssignableFrom(Class.forName(str3))) {
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        cn.jiguang.r.f.c("JComponentHelper", componentName + " setComponentEnabledSetting newState: " + i2);
                        if (packageManager.getComponentEnabledSetting(componentName) != i2) {
                            packageManager.setComponentEnabledSetting(componentName, i2, 1);
                            return;
                        }
                        cn.jiguang.r.f.c("JComponentHelper", "DaemonService  enabled is :" + z + ", no need repeat set.");
                        return;
                    }
                    cn.jiguang.r.f.j("JComponentHelper", "give up setting, as " + str3 + " is not extend from: " + cls.getName());
                    return;
                } catch (ClassNotFoundException unused) {
                    str2 = "cant't find service class:" + str3;
                }
            } else {
                str2 = "cant't find DaemonService";
            }
            cn.jiguang.r.f.i("JComponentHelper", str2);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JComponentHelper", "setServiceEnabled throwable:" + th.getMessage());
        }
    }

    public static boolean a(Context context) {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        d = b(context) ? Boolean.TRUE : Boolean.FALSE;
        return d.booleanValue();
    }

    public static boolean a(Context context, String str, Intent intent, boolean z) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            intent.setPackage(str);
            if (!z) {
                intent.setAction("cn.jpush.android.intent.DActivity");
                intent.addCategory(str);
            }
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            if (resolveInfoResolveActivity == null) {
                cn.jiguang.r.f.i("JComponentHelper", "getDActivity resolveInfo was null from:" + intent);
                return false;
            }
            cn.jiguang.r.f.c("JComponentHelper", "target actvity name:" + resolveInfoResolveActivity.activityInfo.name + ", theme:" + resolveInfoResolveActivity.activityInfo.theme + ", exported:" + resolveInfoResolveActivity.activityInfo.exported + ", enable: " + resolveInfoResolveActivity.activityInfo.enabled);
            if (resolveInfoResolveActivity.activityInfo.exported && (!a(str) || a(packageManager, resolveInfoResolveActivity))) {
                if (b.contains(str) || resolveInfoResolveActivity.activityInfo.theme == 16973840) {
                    cn.jiguang.r.f.c("JComponentHelper", "dIntent:" + intent);
                    return true;
                }
                cn.jiguang.r.f.i("JComponentHelper", resolveInfoResolveActivity.activityInfo.name + "activity theme must config as @android:style/Theme.Translucent.NoTitleBar");
                return false;
            }
            cn.jiguang.r.f.i("JComponentHelper", "activity muse be exported and enabled");
            return false;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JComponentHelper", "get deeplink activity error#" + th);
            return false;
        }
    }

    private static boolean a(PackageManager packageManager, ResolveInfo resolveInfo) {
        int componentEnabledSetting;
        if (packageManager != null && resolveInfo != null && resolveInfo.activityInfo != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            try {
                componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
            } catch (Throwable th) {
                cn.jiguang.r.f.i("JComponentHelper", "getComponentEnabledSetting failed:" + th.getMessage());
                componentEnabledSetting = 0;
            }
            cn.jiguang.r.f.c("JComponentHelper", "activity component:" + componentName + ", enableState:" + componentEnabledSetting + ", manifestEnable:" + resolveInfo.activityInfo.enabled);
            if (componentEnabledSetting == 1) {
                return true;
            }
            if (componentEnabledSetting != 2 && componentEnabledSetting != 3 && componentEnabledSetting != 4) {
                return resolveInfo.activityInfo.enabled;
            }
        }
        return false;
    }

    private static boolean a(String str) {
        boolean zContains = a.contains(str);
        StringBuilder sb = new StringBuilder();
        sb.append("package[");
        sb.append(str);
        sb.append("] need check activity enable state, ");
        sb.append(!zContains);
        cn.jiguang.r.f.f("JComponentHelper", sb.toString());
        return !zContains;
    }
}
