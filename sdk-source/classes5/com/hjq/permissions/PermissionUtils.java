package com.hjq.permissions;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class PermissionUtils {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static boolean a(@NonNull Context context, @Nullable Intent intent) {
        if (intent == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        return AndroidVersion.f() ? !packageManager.queryIntentActivities(intent, g.a.a(65536L)).isEmpty() : !packageManager.queryIntentActivities(intent, 65536).isEmpty();
    }

    @NonNull
    public static <T> ArrayList<T> b(@Nullable T... tArr) {
        ArrayList<T> arrayList = new ArrayList<>(tArr != null ? tArr.length : 0);
        if (tArr != null && tArr.length != 0) {
            for (T t : tArr) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @NonNull
    @SafeVarargs
    public static <T> ArrayList<T> c(@Nullable T[]... tArr) {
        ArrayList<T> arrayList = new ArrayList<>();
        if (tArr != null && tArr.length != 0) {
            for (T[] tArr2 : tArr) {
                arrayList.addAll(b(tArr2));
            }
        }
        return arrayList;
    }

    @RequiresApi(19)
    public static boolean d(Context context, String str) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        return (AndroidVersion.c() ? appOpsManager.unsafeCheckOpNoThrow(str, context.getApplicationInfo().uid, context.getPackageName()) : appOpsManager.checkOpNoThrow(str, context.getApplicationInfo().uid, context.getPackageName())) == 0;
    }

    @RequiresApi(19)
    public static boolean e(Context context, String str, int i) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i2 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            try {
                i = ((Integer) cls.getDeclaredField(str).get(Integer.class)).intValue();
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            }
            Class cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(i), Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    @RequiresApi(api = 23)
    public static boolean f(@NonNull Context context, @NonNull String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static boolean g(@NonNull Collection<String> collection, @NonNull String str) {
        if (collection.isEmpty()) {
            return false;
        }
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            if (h(it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(@NonNull String str, @NonNull String str2) {
        int length = str.length();
        if (length != str2.length()) {
            return false;
        }
        for (int i = length - 1; i >= 0; i--) {
            if (str.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public static Activity i(@NonNull Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper) || (context = ((ContextWrapper) context).getBaseContext()) == null) {
                return null;
            }
        }
        return (Activity) context;
    }

    @SuppressLint({"PrivateApi"})
    public static int j(@NonNull Context context, @NonNull String str) {
        AssetManager assets = context.getAssets();
        try {
            if (AndroidVersion.b(context) >= 28 && AndroidVersion.a() >= 28 && AndroidVersion.a() < 30) {
                Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                declaredMethod.setAccessible(true);
                Method method = (Method) declaredMethod.invoke(AssetManager.class, "findCookieForPath", new Class[]{String.class});
                if (method != null) {
                    method.setAccessible(true);
                    Integer num = (Integer) method.invoke(context.getAssets(), str);
                    if (num != null) {
                        return num.intValue();
                    }
                }
            }
            Integer num2 = (Integer) assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, str);
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return 0;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    @Nullable
    public static AndroidManifestInfo k(Context context) {
        int iJ = j(context, context.getApplicationInfo().sourceDir);
        AndroidManifestInfo androidManifestInfo = null;
        if (iJ == 0) {
            return null;
        }
        try {
            AndroidManifestInfo androidManifestInfoB = AndroidManifestParser.b(context, iJ);
            try {
                if (TextUtils.equals(context.getPackageName(), androidManifestInfoB.a)) {
                    return androidManifestInfoB;
                }
                return null;
            } catch (IOException e) {
                e = e;
                androidManifestInfo = androidManifestInfoB;
                e.printStackTrace();
                return androidManifestInfo;
            } catch (XmlPullParserException e2) {
                e = e2;
                androidManifestInfo = androidManifestInfoB;
                e.printStackTrace();
                return androidManifestInfo;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (XmlPullParserException e4) {
            e = e4;
        }
    }

    public static Uri l(@NonNull Context context) {
        return Uri.parse("package:" + context.getPackageName());
    }

    public static Intent m(@NonNull Context context, @Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return PermissionIntentManager.b(context);
        }
        if (!PermissionApi.a(list)) {
            return list.size() == 1 ? PermissionApi.f(context, list.get(0)) : PermissionIntentManager.b(context);
        }
        int size = list.size();
        if (size == 1) {
            return PermissionApi.f(context, list.get(0));
        }
        if (size != 2) {
            if (size == 3 && AndroidVersion.d() && g(list, Permission.MANAGE_EXTERNAL_STORAGE) && g(list, Permission.READ_EXTERNAL_STORAGE) && g(list, Permission.WRITE_EXTERNAL_STORAGE)) {
                return PermissionApi.f(context, Permission.MANAGE_EXTERNAL_STORAGE);
            }
        } else if (!AndroidVersion.f() && g(list, Permission.NOTIFICATION_SERVICE) && g(list, Permission.POST_NOTIFICATIONS)) {
            return PermissionApi.f(context, Permission.NOTIFICATION_SERVICE);
        }
        return PermissionIntentManager.b(context);
    }

    public static boolean n(@NonNull Activity activity) {
        int rotation = AndroidVersion.d() ? activity.getDisplay().getRotation() : activity.getWindowManager().getDefaultDisplay().getRotation();
        return rotation == 2 || rotation == 3;
    }

    public static boolean o(@NonNull Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static boolean p(@NonNull Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null || !bundle.containsKey("ScopedStorage")) {
                return false;
            }
            return Boolean.parseBoolean(String.valueOf(bundle.get("ScopedStorage")));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean q(@NonNull String str) {
        return h(str, Permission.MANAGE_EXTERNAL_STORAGE) || h(str, Permission.REQUEST_INSTALL_PACKAGES) || h(str, Permission.SYSTEM_ALERT_WINDOW) || h(str, Permission.WRITE_SETTINGS) || h(str, Permission.NOTIFICATION_SERVICE) || h(str, Permission.PACKAGE_USAGE_STATS) || h(str, Permission.SCHEDULE_EXACT_ALARM) || h(str, Permission.BIND_NOTIFICATION_LISTENER_SERVICE) || h(str, Permission.ACCESS_NOTIFICATION_POLICY) || h(str, Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS) || h(str, Permission.BIND_VPN_SERVICE) || h(str, Permission.PICTURE_IN_PICTURE);
    }

    @SuppressLint({"SwitchIntDef"})
    public static void r(@NonNull Activity activity) {
        try {
            int i = activity.getResources().getConfiguration().orientation;
            if (i == 1) {
                activity.setRequestedOrientation(n(activity) ? 9 : 1);
            } else if (i == 2) {
                activity.setRequestedOrientation(n(activity) ? 8 : 0);
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public static void s(Activity activity, String[] strArr, int[] iArr) {
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            boolean zK = PermissionApi.k(str);
            if (AndroidVersion.f() && AndroidVersion.b(activity) >= 33 && h(str, Permission.WRITE_EXTERNAL_STORAGE)) {
                zK = true;
            }
            if (!AndroidVersion.f() && (h(str, Permission.POST_NOTIFICATIONS) || h(str, Permission.NEARBY_WIFI_DEVICES) || h(str, Permission.BODY_SENSORS_BACKGROUND) || h(str, Permission.READ_MEDIA_IMAGES) || h(str, Permission.READ_MEDIA_VIDEO) || h(str, Permission.READ_MEDIA_AUDIO))) {
                zK = true;
            }
            if (!AndroidVersion.e() && (h(str, Permission.BLUETOOTH_SCAN) || h(str, Permission.BLUETOOTH_CONNECT) || h(str, Permission.BLUETOOTH_ADVERTISE))) {
                zK = true;
            }
            if (!AndroidVersion.c() && (h(str, Permission.ACCESS_BACKGROUND_LOCATION) || h(str, Permission.ACTIVITY_RECOGNITION) || h(str, Permission.ACCESS_MEDIA_LOCATION))) {
                zK = true;
            }
            if (!AndroidVersion.o() && h(str, Permission.ACCEPT_HANDOVER)) {
                zK = true;
            }
            if (!AndroidVersion.n() && (h(str, Permission.ANSWER_PHONE_CALLS) || h(str, Permission.READ_PHONE_NUMBERS))) {
                zK = true;
            }
            if (h(str, Permission.GET_INSTALLED_APPS) ? true : zK) {
                iArr[i] = PermissionApi.g(activity, str) ? 0 : -1;
            }
        }
    }

    public static void t(@NonNull List<String> list, @NonNull Runnable runnable) {
        long j = 300;
        long j2 = AndroidVersion.d() ? 200L : 300L;
        if (!PhoneRomUtils.j() && !PhoneRomUtils.k()) {
            j = (PhoneRomUtils.m() && AndroidVersion.d() && g(list, Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)) ? 1000L : j2;
        } else if (!AndroidVersion.n()) {
            j = 500;
        }
        u(runnable, j);
    }

    public static void u(@NonNull Runnable runnable, long j) {
        a.postDelayed(runnable, j);
    }

    @RequiresApi(api = 23)
    public static boolean v(@NonNull Activity activity, @NonNull String str) {
        if (AndroidVersion.a() == 31) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
