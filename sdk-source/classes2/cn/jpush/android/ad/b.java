package cn.jpush.android.ad;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.JNotifyActivity;
import cn.jpush.android.ui.PopWinActivity;
import cn.jpush.android.ui.PushActivity;
import com.applovin.shadow.okio.Utf8;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static List<String> a = new ArrayList();
    private static LinkedHashMap<String, String> b = new LinkedHashMap<>();
    private static String c;
    private static Boolean d;
    private static String e;
    private static final byte[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Class<?> f331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f332k;
    private static String l;
    private static String m;

    static {
        a.add("image/png");
        a.add("image/jpg");
        a.add("image/jpeg");
        a.add("image/webp");
        c = "";
        f = new byte[]{105, 120, 117, 66, 79, 112, 108, 56, 102, 85, 66, 114, 97, 98, Utf8.REPLACEMENT_BYTE, 103, 69, 123, 91, 115, 101, 68, 73, 119, 111, 101};
        f328g = new byte[]{83, 124, 124, 87, 125, 92, 79, 110, 78, 127, 125, 85, 97, 122, 107, 115, 98, 67};
        f329h = new byte[]{123, 115, 101, 122, 65, 111, 105, 69, 114, 66, 73, 105, 124, 83, 127, 81, 66, 117, 109, 114};
        f330i = "";
        l = "android.permission.POST_NOTIFICATIONS";
        m = "";
    }

    public static int a(String str, String str2) {
        if (str.equals(str2)) {
            return 0;
        }
        try {
            String[] strArrSplit = str.split("[._]");
            String[] strArrSplit2 = str2.split("[._]");
            if (strArrSplit.length > strArrSplit2.length) {
                strArrSplit2 = (String[]) Arrays.copyOf(strArrSplit2, strArrSplit.length);
            } else if (strArrSplit.length < strArrSplit2.length) {
                strArrSplit = (String[]) Arrays.copyOf(strArrSplit, strArrSplit2.length);
            }
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                long j2 = (TextUtils.isEmpty(strArrSplit[i2]) ? 0L : Long.parseLong(strArrSplit[i2])) - (TextUtils.isEmpty(strArrSplit2[i2]) ? 0L : Long.parseLong(strArrSplit2[i2]));
                if (j2 > 0) {
                    return 1;
                }
                if (j2 < 0) {
                    return -1;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return str.compareTo(str2);
        }
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        try {
            c = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (Throwable unused) {
        }
        return c;
    }

    public static String c() {
        if (!TextUtils.isEmpty(m)) {
            return m;
        }
        try {
            m = Build.MANUFACTURER;
        } catch (Throwable unused) {
        }
        return m;
    }

    private static String d() {
        if (!TextUtils.isEmpty(f330i)) {
            return f330i;
        }
        String strE = e("ro.vivo.os.build.display.id");
        f330i = strE;
        return strE;
    }

    public static String e(Context context, String str) {
        return context.getPackageName() + "." + str;
    }

    public static void f(Context context) {
        b(context, (String) null);
    }

    public static Intent g(Context context) {
        Throwable th;
        Intent launchIntentForPackage;
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getApplicationContext().getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                Logger.ww("AndroidUtil", "The package with the given name cannot be found!");
                return null;
            }
            launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
            try {
                if (launchIntentForPackage == null) {
                    Logger.ww("AndroidUtil", "Can't get launch intent for this package!");
                    return null;
                }
                launchIntentForPackage.addFlags(268435456);
                return launchIntentForPackage;
            } catch (Throwable th2) {
                th = th2;
                Logger.w("AndroidUtil", "getLaunchIntent error:" + th.getMessage());
            }
        } catch (Throwable th3) {
            th = th3;
            launchIntentForPackage = null;
        }
    }

    public static boolean h(Context context) {
        Logger.dd("AndroidUtil", "action:checkValidManifest");
        if (!a(context, (Class<?>) PushActivity.class)) {
            Logger.ww("AndroidUtil", "AndroidManifest.xml missing required activity: " + PushActivity.class.getCanonicalName());
            Logger.ww("AndroidUtil", "You will unable to use rich push type.");
        }
        if (!a(context, (Class<?>) PopWinActivity.class)) {
            Logger.ww("AndroidUtil", "AndroidManifest.xml missing activity: " + PopWinActivity.class.getCanonicalName());
            Logger.ww("AndroidUtil", "You will unable to use pop-window rich push type.");
        }
        if (!d(context, "cn.jpush.android.ui.PushActivity")) {
            Logger.w("AndroidUtil", "AndroidManifest.xml missing required intent filter for PushActivity: cn.jpush.android.ui.PushActivity");
        }
        if (!i(context)) {
            return false;
        }
        if (!TextUtils.isEmpty(JPushConstants.getMessageReceiverClass(context))) {
            return true;
        }
        Logger.ke("AndroidUtil", "AndroidManifest.xml missing required receiver: please custom receiver extends JPushMessageReceiver. Otherwise no service");
        return false;
    }

    public static boolean i(Context context) {
        if (context != null) {
            try {
                String packageName = context.getPackageName();
                PackageManager packageManager = context.getPackageManager();
                ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent(context, (Class<?>) JNotifyActivity.class), 0);
                if (resolveInfoResolveActivity == null) {
                    Logger.ke("AndroidUtil", "AndroidManifest.xml missing required activity: " + JNotifyActivity.class.getCanonicalName() + ", Otherwise no service");
                    return false;
                }
                if (JCoreHelper.getJCoreSDKVersionInt() < 336 && JPushConstants.SDK_VERSION_CODE >= 483) {
                    Logger.ke("AndroidUtil", "JPush current version is " + JPushConstants.SDK_VERSION_CODE + "，must use JCore 336 or higher.");
                }
                if (context.getResources().getIdentifier("JPushTheme", TtmlNode.TAG_STYLE, packageName) != resolveInfoResolveActivity.activityInfo.theme) {
                    Logger.ke("AndroidUtil", "JNotifyActivity theme must use android:theme=\\\"@style/JPushTheme\\\">\\n\" ,and the JPushTheme name not confused keep it. Otherwise no service");
                    return false;
                }
                Intent intent = new Intent();
                intent.setAction("cn.jpush.android.intent.JNotifyActivity");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.addCategory(context.getPackageName());
                if (packageManager.resolveActivity(intent, 0) != null) {
                    return true;
                }
                Logger.ke("AndroidUtil", "AndroidManifest.xml activity JNotifyActivity Action Must be <action android:name=\"cn.jpush.android.intent.JNotifyActivity\" />");
                Logger.ke("AndroidUtil", "AndroidManifest.xml activity JNotifyActivity Action Must be <category android:name=\"android.intent.category.DEFAULT\" />");
                Logger.ke("AndroidUtil", "AndroidManifest.xml activity JNotifyActivity Action Must be <category android:name=\"${applicationId}\" />\n");
                Logger.ke("AndroidUtil", "AndroidManifest.xml activity JNotifyActivity not set <data>. Otherwise no service");
                return false;
            } catch (Throwable th) {
                Logger.kd("AndroidUtil", "checkJNotifyActivity error:" + th.getMessage());
            }
        }
        return false;
    }

    public static boolean j(Context context) {
        return JPushConstants.isForeGround == 0;
    }

    public static Activity k(Context context) {
        try {
            Activity activityA = a.a();
            if (activityA != null) {
                return activityA;
            }
            if (context != null) {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
                Field declaredField = cls.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(objInvoke);
                if (map == null) {
                    Logger.w("AndroidUtil", "get current activities for currentActivityThread, activities is null");
                    return null;
                }
                for (Object obj : map.values()) {
                    Class<?> cls2 = obj.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        Activity activity = (Activity) declaredField3.get(obj);
                        if (activity == null) {
                            Logger.w("AndroidUtil", "[getCurrentActivity] activity is null");
                            return null;
                        }
                        if (activity.getPackageName().equals(context.getPackageName())) {
                            Logger.d("AndroidUtil", "getCurrentActivity: " + activity.getLocalClassName());
                            return activity;
                        }
                        Logger.w("AndroidUtil", "current activity packageName: " + activity.getPackageName() + ", appPackageName: " + context.getPackageName());
                        return null;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            Logger.w("AndroidUtil", "[getCurrentActivity] error: " + th.getMessage());
        }
    }

    public static void l(Context context) {
        if (!(context instanceof Activity)) {
            Logger.ww("AndroidUtil", "[requestRequiredPermission] context must instanceof Activity");
            return;
        }
        try {
            LinkedList linkedList = new LinkedList();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 33) {
                linkedList.add(l);
                if (!((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled()) {
                    Logger.ww("AndroidUtil", "request " + l + "，need go to settings and turn on app notification switch");
                }
            } else {
                Logger.d("AndroidUtil", " Build.VERSION.SDK_INT:" + i2 + " < 33, not need to request POST_NOTIFICATIONS");
            }
            List<String> listA = a(context, linkedList);
            if (listA != null && !listA.isEmpty()) {
                Logger.v("AndroidUtil", "lackPermissions:" + listA);
                Class.forName("android.app.Activity").getDeclaredMethod("requestPermissions", String[].class, Integer.TYPE).invoke(context, listA.toArray(new String[listA.size()]), 1);
            }
        } catch (Exception e2) {
            Logger.ww("AndroidUtil", "#unexcepted - requestRequiredPermission e:" + e2);
        }
    }

    public static Intent a(Bundle bundle) {
        Intent intent = new Intent();
        if (bundle == null) {
            return intent;
        }
        try {
            String string = bundle.getString("intent_action");
            if (!TextUtils.isEmpty(string)) {
                intent.setAction(string);
            }
            Uri uri = (Uri) bundle.getParcelable("intent_data");
            if (uri != null) {
                intent.setData(uri);
            }
            String[] stringArray = bundle.getStringArray("intent_categories");
            if (stringArray != null && stringArray.length > 0) {
                for (String str : stringArray) {
                    intent.addCategory(str);
                }
            }
            Parcelable parcelable = bundle.getParcelable("intent_component");
            if (parcelable != null) {
                intent.setComponent((ComponentName) parcelable);
            }
            intent.putExtras(bundle);
            intent.setFlags(bundle.getInt("intent_flags"));
            String string2 = bundle.getString("intent_package");
            if (!TextUtils.isEmpty(string2)) {
                intent.setPackage(string2);
            }
            String string3 = bundle.getString("intent_type");
            if (!TextUtils.isEmpty(string3)) {
                intent.setType(string3);
            }
        } catch (Throwable unused) {
        }
        return intent;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            int iIndexOf = str.indexOf("?");
            if (iIndexOf > 0) {
                str = str.substring(0, iIndexOf);
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
            }
            return str.substring(str.lastIndexOf("."));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void c(WebSettings webSettings) {
        webSettings.setAllowFileAccess(false);
        webSettings.setUseWideViewPort(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setDomStorageEnabled(true);
        b(webSettings);
        webSettings.setDefaultTextEncodingName("UTF-8");
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);
        webSettings.setCacheMode(2);
        webSettings.setSaveFormData(false);
        webSettings.setSavePassword(false);
    }

    public static String d(Context context) {
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        try {
            e = j.a(JPushConstants.getAppContext(context));
        } catch (Throwable th) {
            Logger.ww("AndroidUtil", "#unexcepted - getCurProcessName failed:" + th.getMessage());
        }
        return e;
    }

    public static String e(String str) {
        return b(str, "");
    }

    private static boolean f(String str) {
        try {
            return a.contains(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent a(String str, int i2) throws URISyntaxException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intent uri = Intent.parseUri(str, i2);
        Intent intent = new Intent(uri);
        uri.addCategory("android.intent.category.BROWSABLE");
        uri.setComponent(null);
        uri.setSelector(null);
        return intent;
    }

    public static String b(String str, String str2) {
        try {
            if (f331j == null) {
                f331j = Class.forName("android.os.SystemProperties");
            }
            if (f332k == null) {
                f332k = f331j.getMethod("get", String.class, String.class);
            }
            return (String) f332k.invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    private static void c(String str, String str2) {
        try {
            if (b.containsKey(str)) {
                return;
            }
            b.put(str, str2);
        } catch (Throwable unused) {
        }
    }

    public static String d(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        return a(str.getBytes());
    }

    public static void e(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String strD = d(context);
                String packageName = context.getPackageName();
                if (strD == null || packageName == null || packageName.equals(strD)) {
                    return;
                }
                WebView.setDataDirectorySuffix(strD);
                Logger.d("AndroidUtil", "setDataDirectorySuffix =" + strD);
            }
        } catch (Throwable th) {
            Logger.e("AndroidUtil", "fixWebViewProcess e:" + th);
        }
    }

    public static ComponentInfo a(Context context, String str, Class<?> cls) {
        int i2;
        ComponentInfo[] componentInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            Logger.w("AndroidUtil", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            if (Service.class.isAssignableFrom(cls)) {
                i2 = 4;
            } else if (BroadcastReceiver.class.isAssignableFrom(cls)) {
                i2 = 2;
            } else if (Activity.class.isAssignableFrom(cls)) {
                i2 = 1;
            } else {
                i2 = ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            }
            PackageInfo packageInfo = JCoreHelper.getPackageInfo(context, str, i2);
            if (packageInfo == null) {
                return null;
            }
            if (i2 == 1) {
                componentInfoArr = packageInfo.activities;
            } else if (i2 == 2) {
                componentInfoArr = packageInfo.receivers;
            } else if (i2 != 4) {
                componentInfoArr = i2 != 8 ? null : packageInfo.providers;
            } else {
                componentInfoArr = packageInfo.services;
            }
            if (componentInfoArr == null) {
                return null;
            }
            for (ComponentInfo componentInfo : componentInfoArr) {
                try {
                    if (cls.isAssignableFrom(Class.forName(componentInfo.name, false, cls.getClassLoader()))) {
                        return componentInfo;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            Logger.ww("AndroidUtil", "hasComponent error:" + th.getMessage());
        }
        return null;
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            a(stringBuffer, b2);
        }
        return stringBuffer.toString();
    }

    public static boolean c(Context context) {
        if (d == null) {
            d = Boolean.valueOf(context.getPackageName().equals(d(context)));
        }
        return d.booleanValue();
    }

    public static boolean d(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(str);
            intent.addCategory(context.getPackageName());
            return packageManager.resolveActivity(intent, 0) != null;
        } catch (Throwable th) {
            Logger.dd("AndroidUtil", "hasActivityIntentFilter error:" + th.getMessage());
            return true;
        }
    }

    public static Bundle a(Intent intent) {
        Bundle bundle = new Bundle();
        if (intent == null) {
            return bundle;
        }
        try {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                bundle.putString("intent_action", action);
            }
            Uri data = intent.getData();
            if (data != null) {
                bundle.putParcelable("intent_data", data);
            }
            Set<String> categories = intent.getCategories();
            if (categories != null && categories.size() > 0) {
                bundle.putStringArray("intent_categories", (String[]) categories.toArray(new String[0]));
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                bundle.putParcelable("intent_component", component);
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                bundle.putAll(extras);
            }
            bundle.putInt("intent_flags", intent.getFlags());
            String str = intent.getPackage();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("intent_package", str);
            }
            String type = intent.getType();
            if (!TextUtils.isEmpty(type)) {
                bundle.putString("intent_type", type);
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    public static List<String> b(Context context, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null) {
                    String str2 = activityInfo.name;
                    if (!TextUtils.isEmpty(str2) && (TextUtils.isEmpty(str) || packageManager.checkPermission(str, resolveInfo.activityInfo.packageName) == 0)) {
                        arrayList.add(str2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static boolean c(Context context, String str) {
        return (TextUtils.isEmpty(str) || JCoreHelper.getPackageInfo(context, str, 0) == null) ? false : true;
    }

    public static String a(String str) {
        try {
            String str2 = b.get(str);
            b.remove(str);
            return str2;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void b(Context context, String str) {
        try {
            Intent intentG = g(context);
            if (intentG != null) {
                if (!TextUtils.isEmpty(str)) {
                    intentG.putExtra(JThirdPlatFormInterface.KEY_EXTRA, str);
                }
                context.startActivity(intentG);
            }
        } catch (Throwable th) {
            Logger.dd("AndroidUtil", "startMainActivity error:" + th.getMessage());
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strTrim = str.trim();
        boolean zMatches = strTrim.matches("^[http|https]+://.*");
        if (!zMatches) {
            Logger.w("AndroidUtil", "Invalid url - " + strTrim);
        }
        return zMatches;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(m.a);
            messageDigest.update(bArr);
            return b(messageDigest.digest());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void b(WebSettings webSettings) {
        try {
            Class.forName(e.b(f)).getMethod(e.b(f329h), Boolean.TYPE).invoke(webSettings, Boolean.TRUE);
        } catch (Throwable th) {
            Logger.w("AndroidUtil", "something is wrong:" + th.getMessage());
        }
    }

    private static List<String> a(Context context, List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!a(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static boolean b() {
        try {
            String strD = d();
            Logger.d("AndroidUtil", "vivoVersion:" + strD);
            if (!Build.MANUFACTURER.equalsIgnoreCase("vivo") && !strD.startsWith("Funtouch")) {
                String strE = e("ro.iqoo.os.build.display.id");
                Logger.d("AndroidUtil", "iqooMonsterUI:" + strE);
                if (strE == null || TextUtils.isEmpty(strE.trim())) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void a(Context context, Intent intent, String str) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (JPushInterface.ACTION_NOTIFICATION_RECEIVED.equals(action) || JPushInterface.ACTION_NOTIFICATION_OPENED.equals(action)) {
            List<String> listB = b(context, intent, str);
            if (listB == null || listB.isEmpty()) {
                Logger.ww("AndroidUtil", "sendBroadcast failed again: receiver not found, action:" + intent.getAction());
                return;
            }
            for (String str2 : listB) {
                try {
                    Intent intent2 = (Intent) intent.clone();
                    intent2.setComponent(new ComponentName(context.getPackageName(), str2));
                    if (TextUtils.isEmpty(str)) {
                        context.sendBroadcast(intent2);
                    } else {
                        context.sendBroadcast(intent2, str);
                    }
                } catch (Exception e2) {
                    Logger.ww("AndroidUtil", "sendBroadcast failed again:" + e2.getMessage() + ", action:" + intent.getAction());
                }
            }
        }
    }

    public static boolean b(Context context, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            Logger.d("AndroidUtil", "try d:" + str2);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
            }
            if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void a(WebSettings webSettings) {
        try {
            Logger.d("AndroidUtil", "fix.");
            webSettings.setAllowFileAccess(false);
            Class.forName(e.b(f)).getMethod(e.b(f328g), Boolean.TYPE).invoke(webSettings, Boolean.TRUE);
        } catch (Throwable th) {
            Logger.w("AndroidUtil", "something is wrong:" + th.getMessage());
        }
    }

    public static void a(final WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.getSettings().setMixedContentMode(0);
        } catch (Throwable th) {
            Logger.e("AndroidUtil", "fixSecure failed, error:" + th);
            webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: cn.jpush.android.ad.b.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    WebSettings settings = webView.getSettings();
                    if (settings != null) {
                        try {
                            Method declaredMethod = settings.getClass().getDeclaredMethod("removeJavascriptInterface", String.class);
                            if (declaredMethod != null) {
                                declaredMethod.invoke(webView, "searchBoxJavaBridge_");
                                declaredMethod.invoke(webView, "accessibility");
                                declaredMethod.invoke(webView, "accessibilityTraversal");
                            }
                        } catch (Throwable th2) {
                            Logger.e("AndroidUtil", "removeJavascriptInterface failed, error:" + th2);
                        }
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        }
    }

    private static void a(StringBuffer stringBuffer, byte b2) {
        stringBuffer.append("0123456789ABCDEF".charAt((b2 >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b2 & 15));
    }

    public static boolean a() {
        return false;
    }

    public static boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(Context context, Class<?> cls) {
        if (context != null) {
            try {
                boolean z = context.getPackageManager().resolveActivity(new Intent(context, cls), 0) != null;
                if (z) {
                    return z;
                }
                return a(context, context.getPackageName(), cls) != null;
            } catch (Throwable th) {
                Logger.dd("AndroidUtil", "hasActivityResolves error:" + th.getMessage());
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public static boolean a(Context context, String str) {
        String str2;
        boolean z = false;
        try {
            boolean z2 = true;
            if (context.getApplicationInfo().targetSdkVersion >= 23) {
                if (context.checkSelfPermission(str) == 0) {
                }
                StringBuilder sb = new StringBuilder();
                sb.append("use ");
                if (z) {
                    str2 = " had current permission,no need to request";
                } else {
                    str2 = " need to request permission";
                }
                sb.append(str2);
                Logger.w("AndroidUtil", sb.toString());
                return z;
            }
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                z2 = ((AppOpsManager) context.getSystemService("appops")).noteProxyOpNoThrow(strPermissionToOp, context.getPackageName()) == 0;
            }
            z = z2;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("use ");
            if (z) {
                str2 = " had current permission,no need to request";
            } else {
                str2 = " need to request permission";
            }
            sb2.append(str2);
            Logger.w("AndroidUtil", sb2.toString());
        } catch (Throwable th) {
            Logger.w("AndroidUtil", "checkPermission error:" + th.getMessage());
        }
        return z;
    }

    public static boolean a(Context context, String str, String str2) {
        if (c(context, str)) {
            return true;
        }
        Logger.d("AndroidUtil", "p not:" + str);
        try {
            return b(context, str, str2);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                try {
                    String contentType = httpURLConnection2.getContentType();
                    Logger.v("AndroidUtil", "httpGetIconBytes contentType:" + contentType);
                    if (f(contentType)) {
                        if (z) {
                            c(str, contentType);
                        }
                        try {
                            httpURLConnection2.disconnect();
                            return true;
                        } catch (Throwable unused) {
                            return true;
                        }
                    }
                    Logger.ke("AndroidUtil", "only support suffix jpg/jpeg/png!! current type=" + contentType);
                    httpURLConnection2.disconnect();
                    return false;
                } catch (Throwable unused2) {
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
    }
}
