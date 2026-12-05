package cn.jpush.android.thirdpush.fcm.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class a {
    private static boolean a;
    private static boolean b;
    public static final String c = "FCM".toLowerCase();
    public static String d = "fcm_appkey";
    public static String e = "fcm_appid";
    private static String f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f384g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f385h = "[^0-9]";

    /* JADX INFO: renamed from: cn.jpush.android.thirdpush.fcm.a.a$a, reason: collision with other inner class name */
    public class C0035a implements OnCompleteListener {
        final /* synthetic */ Context a;

        public C0035a(Context context) {
            this.a = context;
        }

        public void onComplete(Task task) {
            if (task.isSuccessful()) {
                String str = (String) task.getResult();
                a.c(this.a, "0");
                Logger.kd("FCMPushHelper", "fcm token is success " + String.valueOf(str));
                a.d(this.a, str);
                return;
            }
            String strB = a.b(task.getException());
            if (!TextUtils.isEmpty(strB)) {
                a.c(this.a, strB);
            }
            Logger.kd("FCMPushHelper", "Fetching FCM registration token failed=" + task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Exception exc) {
        try {
            return Pattern.compile(f385h).matcher(exc.getMessage()).replaceAll("").trim();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, String.valueOf(8));
            jSONObject.put(JThirdPlatFormInterface.KEY_PLUGIN_SDK_VER, "5.6.0");
            jSONObject.put(JThirdPlatFormInterface.KEY_VENDOR_SDK_VER, f(context));
            bundle.putString(JThirdPlatFormInterface.KEY_EXTRA, jSONObject.toString());
            JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_SEND_EXCEPTION, bundle);
        } catch (Throwable unused) {
        }
    }

    public static byte d(Context context) {
        return (byte) 8;
    }

    public static String e(Context context) {
        try {
            if (context == null) {
                Logger.d("FCMPushHelper", "context is null");
                return null;
            }
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new C0035a(context));
            return null;
        } catch (Throwable th) {
            Logger.kw("FCMPushHelper", "get token error:" + th.getMessage());
        }
    }

    public static String f(Context context) {
        return "24.1.0";
    }

    public static synchronized void g(Context context) {
        if (b) {
            return;
        }
        if (context == null) {
            Logger.d("FCMPushHelper", "context is null");
            return;
        }
        a = h(context);
        StringBuilder sb = new StringBuilder();
        sb.append(a ? "support " : "not support ");
        sb.append(c);
        Logger.kd("FCMPushHelper", sb.toString());
        b = true;
    }

    public static boolean h(Context context) {
        if (context != null) {
            return a(context);
        }
        Logger.ww("FCMPushHelper", "context was null");
        return false;
    }

    public static boolean i(Context context) {
        String appKey = JCoreHelper.getAppKey(context);
        if (TextUtils.isEmpty(appKey)) {
            Logger.ii("FCMPushHelper", "jpush appkey is empty,need not clear plugin rid");
            return false;
        }
        String str = (String) Sp.get(context, Key.ThirdPush_ClearFlag());
        String hash = JThirdPlatFormInterface.toHash(appKey + JCoreHelper.getJCoreSDKVersionInt() + JCoreHelper.getJPushSDKVersionInt());
        if (TextUtils.isEmpty(str)) {
            Sp.set(context, Key.ThirdPush_ClearFlag().set(hash));
            return false;
        }
        if (TextUtils.isEmpty(hash)) {
            return true;
        }
        if (TextUtils.equals(str, hash)) {
            return false;
        }
        Sp.set(context, Key.ThirdPush_ClearFlag().set(hash));
        return true;
    }

    public static boolean j(Context context) {
        g(context);
        return a;
    }

    private static void k(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            f384g = applicationInfo.icon;
            f = context.getPackageManager().getApplicationLabel(applicationInfo).toString();
        } catch (Throwable unused) {
        }
    }

    public static void l(Context context) {
        Logger.d("FCMPushHelper", "register");
        g(context);
        try {
            FirebaseApp.initializeApp(context);
        } catch (Throwable th) {
            c(context, JThirdPlatFormInterface.KEY_VENDOR_PUSH_INIT_UNKNOWN_EXCEPTION);
            Logger.kw("FCMPushHelper", "register error:" + th.getMessage());
        }
    }

    public static void d(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 8);
            JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_REGISTER_TOKEN, bundle);
        } catch (Throwable th) {
            Logger.w("FCMPushHelper", "tokenRefesh error:" + th.getMessage());
        }
    }

    private static boolean a(Context context) {
        if (b(context, "cn.jpush.android.service.PluginFCMMessagingService")) {
            try {
                boolean zA = a();
                int iIsGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context);
                if (zA && iIsGooglePlayServicesAvailable == 0) {
                    return true;
                }
            } catch (Throwable th) {
                Logger.ee("FCMPushHelper", "Please check *.jar files your project depends on, can't load class - com.google.firebase.iid.FirebaseInstanceId \nerror:" + th);
                throw new RuntimeException("Please check *.jar files your project depends on.", th);
            }
        } else {
            Logger.d("FCMPushHelper", "AndroidManifest.xml missing service: cn.jpush.android.platforms.PluginFCMMessagingService");
        }
        return false;
    }

    public static boolean b(Context context, String str) {
        try {
            context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(Context context) {
        if (TextUtils.isEmpty(f)) {
            k(context);
        }
        return f;
    }

    private static boolean a() {
        String str = FirebaseMessaging.INSTANCE_ID_SCOPE;
        return true;
    }

    public static int c(Context context) {
        if (f384g < 0) {
            k(context);
        }
        return f384g;
    }

    public static void a(Context context, String str, String str2, int i2, String str3) {
        try {
            Logger.d("FCMPushHelper", "FCMPushMessage,content:" + str + ",msgid:" + str2 + ",notiId:" + i2 + ",ation:" + str3);
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("data", str);
            bundle.putString(JThirdPlatFormInterface.KEY_MSG_ID, str2);
            bundle.putInt(JThirdPlatFormInterface.KEY_NOTI_ID, i2);
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 8);
            JThirdPlatFormInterface.doAction(context, str3, bundle);
        } catch (Throwable th) {
            Logger.w("FCMPushHelper", "doFCMPushMessage error:" + th.getMessage());
        }
    }
}
