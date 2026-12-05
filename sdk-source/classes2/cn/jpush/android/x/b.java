package cn.jpush.android.x;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityOptions;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.profileinstaller.ProfileVerifier;
import cn.jpush.android.ad.m;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.api.PushNotificationBuilder;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.JNotifyActivity;
import cn.jpush.android.service.JPushMessageReceiver;
import cn.jpush.android.support.JPushSupport;
import cn.jpush.android.ui.PopWinActivity;
import cn.jpush.android.ui.PushActivity;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import java.io.File;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.UUID;
import java.util.zip.Adler32;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static Integer a;
    private static Boolean b;

    public static class a extends cn.jpush.android.ad.g {
        private Context a;
        private cn.jpush.android.d.d b;

        public a(Context context, cn.jpush.android.d.d dVar) {
            this.a = context;
            this.b = dVar;
            this.e = "NotificationHelper#NotifyAction";
        }

        @Override // cn.jpush.android.ad.g
        public void a() {
            try {
                long jB = cn.jpush.android.ad.c.b(this.b.av);
                long jB2 = cn.jpush.android.ad.c.b(this.b.aw);
                if (jB > 0 && jB == jB2) {
                    Logger.ww("NotificationHelper", "the beginTime == endTime,not deal this notification");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jB2 > 0) {
                    if (jB2 < jB) {
                        Logger.e("NotificationHelper", "illegal argument, endTime earlier than beginTime");
                        return;
                    } else if (jB2 < jCurrentTimeMillis) {
                        Logger.w("NotificationHelper", this.b.d + " already end");
                        cn.jpush.android.helper.c.a(this.b.d, 1034L, this.a);
                        return;
                    }
                }
                if (jB >= jCurrentTimeMillis) {
                    e.a().a(this.a, new e.a(jB, this.b, false));
                    cn.jpush.android.helper.c.a(this.b.d, 1035L, this.a);
                } else {
                    a(this.a, this.b);
                    if (jB2 > 0) {
                        e.a().a(this.a, new e.a(jB2, b.a(this.b)));
                    }
                }
            } catch (Throwable th) {
                Logger.w("NotificationHelper", "run NotifyAction failed:" + th.getMessage());
            }
        }

        public static void a(Context context, cn.jpush.android.d.d dVar) {
            b.g(context, dVar);
            int i2 = dVar.ad;
            if (i2 != 0 && i2 != 4) {
                b.f(context, dVar);
            } else {
                cn.jpush.android.helper.c.a(dVar.d, 995L, context);
                b.b(context, dVar);
            }
        }
    }

    private static int a(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 != 1) {
            return i2 != 2 ? 1 : 32;
        }
        return 16;
    }

    public static Intent b(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PopWinActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        return intent;
    }

    private static Intent c(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, JNotifyActivity.class);
        intent.setFlags(8388608);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        return intent;
    }

    public static int d(Context context) {
        if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
            Logger.ww("NotificationHelper", "sdk is banned, call failed");
            return 0;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                return -1;
            }
            boolean zAreNotificationsEnabled = notificationManager.areNotificationsEnabled();
            Logger.d("NotificationHelper", "from NotificationManager enable=" + zAreNotificationsEnabled);
            return zAreNotificationsEnabled ? 1 : 0;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "isNotificationEnabled e:" + th);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Context context, cn.jpush.android.d.d dVar) {
        boolean z;
        String str = dVar.d;
        String str2 = dVar.Z;
        String str3 = "";
        if (TextUtils.isEmpty(str2)) {
            Logger.w("NotificationHelper", "Show url is Empty! Give up to download!");
            z = false;
        } else {
            String strA = cn.jpush.android.w.b.a(context, str2, "rich", 5, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            boolean zIsEmpty = TextUtils.isEmpty(strA);
            str3 = zIsEmpty ? "" : strA;
            z = !zIsEmpty;
        }
        String strC = cn.jpush.android.ad.d.c(context, str);
        if (!z) {
            Logger.w("NotificationHelper", "NOTE: failed to download html page. Give up this.");
            cn.jpush.android.helper.c.a(str, 1014L, context);
            cn.jpush.android.helper.c.a(str, 1021L, (String) null, context);
            return;
        }
        String str4 = strC + str + ".html";
        String strSubstring = str2.substring(0, str2.lastIndexOf("/") + 1);
        if (dVar.af.isEmpty()) {
            dVar.ab = dVar.Z;
        } else {
            if (!h.a(dVar.af, context, strSubstring, str, true)) {
                Logger.d("NotificationHelper", "Loads rich push resources failed, webView will open url!");
                cn.jpush.android.helper.c.a(str, 1014L, context);
                b(context, dVar);
                return;
            }
            Logger.d("NotificationHelper", "Loads rich push resources succeed, webView will open cache!");
            if (!cn.jpush.android.ad.d.b(str4, str3.replaceAll("img src=\"" + strSubstring, "img src=\"" + strC))) {
                cn.jpush.android.helper.c.a(str, 1014L, context);
                return;
            }
            dVar.ab = "file://" + str4;
            cn.jpush.android.helper.c.a(str, 995L, context);
        }
        b(context, dVar);
    }

    private static String g(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.LAUNCHER");
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST);
            if (resolveInfoResolveActivity == null) {
                resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            }
            if (resolveInfoResolveActivity != null) {
                return resolveInfoResolveActivity.activityInfo.name;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String h(Context context) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null && launchIntentForPackage.getComponent() != null) {
                return launchIntentForPackage.getComponent().getClassName();
            }
        } catch (Throwable unused) {
        }
        return g(context);
    }

    public static int a(cn.jpush.android.d.d dVar) {
        return a(TextUtils.isEmpty(dVar.f355h) ? dVar.d : dVar.f355h, 0);
    }

    public static cn.jpush.android.d.d b(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("msg_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return cn.jpush.android.d.d.b(stringExtra);
    }

    public static synchronized Bitmap c(Context context, String str) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            Drawable applicationIcon = packageManager.getApplicationIcon(packageManager.getApplicationInfo(str, 0));
            if (applicationIcon != null) {
                if (!(applicationIcon instanceof AdaptiveIconDrawable)) {
                    return ((BitmapDrawable) applicationIcon).getBitmap();
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                applicationIcon.draw(canvas);
                Logger.d("NotificationHelper", "adaptive-icon to bitmap");
                return bitmapCreateBitmap;
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "getTargetAppBitmap failed:" + th.getMessage());
        }
        return null;
    }

    private static String d(Context context, String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith(JPushConstants.HTTP_PRE) && !str.startsWith(JPushConstants.HTTPS_PRE)) {
            return null;
        }
        String strC = c(context, str, i2);
        if (!TextUtils.isEmpty(strC)) {
            return strC;
        }
        Logger.ww("NotificationHelper", "Get network picture failed.");
        return null;
    }

    public static boolean e(Context context) {
        try {
            if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
                Logger.ww("NotificationHelper", "sdk is banned, call failed");
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean f(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Context context, cn.jpush.android.d.d dVar) {
        String strA;
        String str;
        String str2 = dVar.B;
        dVar.B = "";
        if (dVar.z != 3 || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.startsWith(JPushConstants.HTTP_PRE) || str2.startsWith(JPushConstants.HTTPS_PRE)) {
            strA = a(context, str2, dVar.d);
            if (TextUtils.isEmpty(strA)) {
                str = "Get network picture failed, show basic notification only.";
                Logger.ww("NotificationHelper", str);
                return;
            }
            dVar.B = strA;
        }
        strA = cn.jpush.android.ad.d.e(context, str2);
        if (TextUtils.isEmpty(strA)) {
            str = "Get developer picture failed, show basic notification only.";
            Logger.ww("NotificationHelper", str);
            return;
        }
        dVar.B = strA;
    }

    private static boolean h(Context context, int i2) {
        try {
            Logger.d("NotificationHelper", "【setEMUIBadge】number：" + i2);
            Bundle bundle = new Bundle();
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", h(context));
            bundle.putInt("badgenumber", i2);
            context.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
            return true;
        } catch (Exception e) {
            Logger.e("NotificationHelper", "e: " + e);
            return false;
        }
    }

    public static int a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            Logger.d("NotificationHelper", "action:getNotificationID - empty messageId");
            return 0;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            Logger.w("NotificationHelper", "Ths msgId is not a integer");
            Adler32 adler32 = new Adler32();
            adler32.update(str.getBytes());
            int value = (int) adler32.getValue();
            return value < 0 ? Math.abs(value) : value;
        }
    }

    public static Object b(Context context, String str) {
        return b(context, str, 307200);
    }

    public static NotificationMessage c(Context context, Intent intent) {
        cn.jpush.android.d.d dVarB = b(context, intent);
        NotificationMessage notificationMessage = new NotificationMessage();
        if (dVarB != null) {
            notificationMessage = dVarB.b();
        }
        if (TextUtils.isEmpty(notificationMessage.appkey)) {
            notificationMessage.appkey = JCoreHelper.getAppKey(context);
        }
        return notificationMessage;
    }

    public static void d(Context context, int i2) {
        try {
            Logger.d("NotificationHelper", "action:cleanNotification - notificationId:" + i2);
            ((NotificationManager) context.getSystemService("notification")).cancel(i2);
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "cancelNotification failed:" + th.getMessage());
        }
    }

    private static boolean e(Context context, int i2) {
        try {
            Object objInvoke = Class.forName("com.skyui.push.sdk.SkyPushAgent").getMethod("getPushService", null).invoke(null, null);
            objInvoke.getClass().getMethod("setAppBadgeCount", Context.class, Integer.TYPE, String.class).invoke(objInvoke, context, Integer.valueOf(i2), null);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean f(Context context, int i2) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = Uri.parse("content://com.hihonor.android.launcher.settings/badge/");
            if (TextUtils.isEmpty(contentResolver.getType(uri))) {
                uri = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
                if (TextUtils.isEmpty(contentResolver.getType(uri))) {
                    Logger.e("NotificationHelper", " setHonorBadge fail, uri is null");
                    return false;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", h(context));
            bundle.putInt("badgenumber", i2);
            contentResolver.call(uri, "change_badge", (String) null, bundle);
            return true;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setHonorBadge wrong error:" + th);
            return false;
        }
    }

    @SuppressLint({"WrongConstant"})
    private static boolean g(Context context, int i2) {
        try {
            Intent intent = new Intent();
            intent.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent.putExtra("packageName", context.getPackageName());
            intent.putExtra("className", h(context));
            intent.putExtra("notificationNum", i2);
            intent.addFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            context.sendBroadcast(intent);
            return true;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setVivoBadge wrong error:" + th);
            return false;
        }
    }

    private static Notification a(Notification.Builder builder) {
        try {
            return builder.build();
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "Build notification error:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:18:0x0054, B:19:0x006e, B:31:0x00a4, B:32:0x00ba, B:41:0x00e2, B:33:0x00be, B:35:0x00c4, B:37:0x00ca, B:22:0x0075, B:24:0x007b, B:26:0x0086), top: B:45:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00be A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:18:0x0054, B:19:0x006e, B:31:0x00a4, B:32:0x00ba, B:41:0x00e2, B:33:0x00be, B:35:0x00c4, B:37:0x00ca, B:22:0x0075, B:24:0x007b, B:26:0x0086), top: B:45:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:18:0x0054, B:19:0x006e, B:31:0x00a4, B:32:0x00ba, B:41:0x00e2, B:33:0x00be, B:35:0x00c4, B:37:0x00ca, B:22:0x0075, B:24:0x007b, B:26:0x0086), top: B:45:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:18:0x0054, B:19:0x006e, B:31:0x00a4, B:32:0x00ba, B:41:0x00e2, B:33:0x00be, B:35:0x00c4, B:37:0x00ca, B:22:0x0075, B:24:0x007b, B:26:0x0086), top: B:45:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:18:0x0054, B:19:0x006e, B:31:0x00a4, B:32:0x00ba, B:41:0x00e2, B:33:0x00be, B:35:0x00c4, B:37:0x00ca, B:22:0x0075, B:24:0x007b, B:26:0x0086), top: B:45:0x0052 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00ca, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003a -> B:45:0x0052). Please report as a decompilation issue!!! */
    public static Object b(Context context, String str, int i2) {
        Bitmap bitmapDecodeFile;
        String str2;
        Icon iconA;
        String str3;
        if (TextUtils.isEmpty(str)) {
            Logger.d("NotificationHelper", "large icon is empty");
            return null;
        }
        String strD = "";
        int identifier = 0;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (cn.jpush.android.ad.b.c(str)) {
                    strD = d(JPushConstants.mApplicationContext, str, i2);
                } else {
                    identifier = JPushConstants.mApplicationContext.getResources().getIdentifier(str, "drawable", JPushConstants.mApplicationContext.getPackageName());
                }
            }
        } catch (Throwable th) {
            Logger.d("NotificationHelper", "load large icon failed:" + th.getMessage());
        }
        try {
            if (identifier == 0) {
                if (TextUtils.isEmpty(strD) || !new File(strD).exists()) {
                    bitmapDecodeFile = null;
                } else {
                    bitmapDecodeFile = BitmapFactory.decodeFile(strD);
                    str2 = "set large icon with path bitmap:" + strD;
                }
                if (bitmapDecodeFile != null) {
                    return bitmapDecodeFile;
                }
                if (identifier != 0) {
                    if (TextUtils.isEmpty(strD)) {
                        iconA = null;
                    } else {
                        iconA = a(strD);
                        if (iconA != null) {
                            str3 = "set large icon with path:" + strD;
                        }
                    }
                    if (iconA != null) {
                        return iconA;
                    }
                    Logger.d("NotificationHelper", "not set large icon");
                    return null;
                }
                iconA = Icon.createWithResource(context, identifier);
                str3 = "set large icon with res:" + identifier;
                Logger.d("NotificationHelper", str3);
                if (iconA != null) {
                    return iconA;
                }
                Logger.d("NotificationHelper", "not set large icon");
                return null;
            }
            bitmapDecodeFile = BitmapFactory.decodeResource(context.getResources(), identifier);
            str2 = "set large icon with res bitmap:" + identifier;
            Logger.d("NotificationHelper", str2);
            if (bitmapDecodeFile != null) {
                return bitmapDecodeFile;
            }
            if (identifier != 0) {
                if (TextUtils.isEmpty(strD)) {
                    iconA = a(strD);
                    if (iconA != null) {
                        str3 = "set large icon with path:" + strD;
                    }
                } else {
                    iconA = null;
                }
                if (iconA != null) {
                    return iconA;
                }
                Logger.d("NotificationHelper", "not set large icon");
                return null;
            }
            iconA = Icon.createWithResource(context, identifier);
            str3 = "set large icon with res:" + identifier;
            Logger.d("NotificationHelper", str3);
            if (iconA != null) {
                return iconA;
            }
            Logger.d("NotificationHelper", "not set large icon");
            return null;
        } catch (Throwable th2) {
            Logger.w("NotificationHelper", "setLargeIcon failed:" + th2.getMessage());
            return null;
        }
    }

    public static String c(Context context, String str, int i2) {
        if (!cn.jpush.android.ad.b.a(str, false)) {
            Logger.i("NotificationHelper", "The url is not a picture resources.");
            return "";
        }
        Logger.i("NotificationHelper", "The url is a picture resources.");
        String strD = cn.jpush.android.ad.b.d(str);
        if (TextUtils.isEmpty(strD)) {
            strD = UUID.randomUUID().toString();
        }
        String str2 = cn.jpush.android.ad.d.c(context, "noti_res") + (strD + cn.jpush.android.ad.b.b(str));
        Logger.i("NotificationHelper", "picture notification resource path: " + str2);
        if (!new File(str2).exists()) {
            byte[] bArrA = cn.jpush.android.w.b.a(context, str, "notify_img", 2, i2);
            return (bArrA == null || !cn.jpush.android.ad.d.a(str2, bArrA)) ? "" : str2;
        }
        Logger.d("NotificationHelper", "need not download again with same url:" + str);
        return str2;
    }

    private static Notification a(Context context, cn.jpush.android.d.d dVar, c cVar, c cVar2) {
        StringBuilder sb;
        String str;
        cn.jpush.android.x.a.C0036a c0036a = new cn.jpush.android.x.a.C0036a(dVar.I, "", dVar.D, dVar.H, dVar.au, dVar.E);
        cn.jpush.android.x.a.a(context, c0036a);
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle(dVar.v).setContentText(dVar.y).setTicker(dVar.y);
        if (!TextUtils.isEmpty(dVar.u)) {
            builder.setColor(Color.parseColor(dVar.u));
        }
        a(JPushConstants.mApplicationContext, builder, cVar, cVar2);
        builder.setShowWhen(true);
        a(context, builder, c0036a);
        if (!d(context, c0036a.a)) {
            cn.jpush.android.helper.c.a(dVar.d, 1037L, context);
        }
        if (dVar.z == 1 && !TextUtils.isEmpty(dVar.A)) {
            Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
            bigTextStyle.bigText(dVar.A);
            builder.setStyle(bigTextStyle);
        }
        if (dVar.z == 2 && !TextUtils.isEmpty(dVar.C)) {
            Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
            try {
                TreeMap treeMap = new TreeMap();
                JSONObject jSONObject = new JSONObject(dVar.C);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    treeMap.put(next, jSONObject.optString(next));
                }
                Iterator it = treeMap.values().iterator();
                while (it.hasNext()) {
                    inboxStyle.addLine((String) it.next());
                }
                inboxStyle.setSummaryText(" + " + jSONObject.length() + " new messages");
            } catch (Throwable th) {
                Logger.ee("NotificationHelper", "Set inbox style error: " + th.getMessage());
            }
            builder.setStyle(inboxStyle);
        }
        if (dVar.z == 3 && !TextUtils.isEmpty(dVar.B)) {
            Logger.i("NotificationHelper", "Set notification BPS with picture path:" + dVar.B);
            try {
                Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
                bigPictureStyle.bigPicture(BitmapFactory.decodeFile(dVar.B));
                builder.setStyle(bigPictureStyle);
            } catch (OutOfMemoryError e) {
                e = e;
                sb = new StringBuilder();
                str = "Create bitmap failed caused by OutOfMemoryError.error:";
                sb.append(str);
                sb.append(e);
                Logger.ww("NotificationHelper", sb.toString());
            } catch (Throwable th2) {
                e = th2;
                sb = new StringBuilder();
                str = "Create big picture style failed. error:";
                sb.append(str);
                sb.append(e);
                Logger.ww("NotificationHelper", sb.toString());
            }
        }
        if (!TextUtils.isEmpty(dVar.F)) {
            builder.setCategory(dVar.F);
        }
        return a(builder);
    }

    public static void b(Context context, int i2) {
        int iA;
        if (!f.b(i2)) {
            f.a(i2);
        }
        int iJ = cn.jpush.android.cache.a.j(context);
        Logger.d("NotificationHelper", "queueSize:" + f.b() + ", max num:" + iJ);
        if (f.b() <= iJ || (iA = f.a()) == 0) {
            return;
        }
        d(context, iA);
    }

    public static void c(Context context, int i2) {
        if (i2 <= 0) {
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int iA = f.a();
            if (iA != 0) {
                d(context, iA);
            }
        }
    }

    private static boolean d(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
            if (notificationChannel != null && notificationChannel.getImportance() != 0) {
                Logger.dd("NotificationHelper", str + " channel is opened,will use it");
                return true;
            }
            Logger.ww("NotificationHelper", str + " channel maybe closed,please check it");
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static Intent a(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PushActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        if (!cn.jpush.android.ad.b.j(context)) {
            intent.addFlags(DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE);
        }
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df A[PHI: r0 r8
  0x00df: PHI (r0v13 android.app.Notification) = (r0v12 android.app.Notification), (r0v28 android.app.Notification) binds: [B:35:0x00c4, B:39:0x00d4] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v26 java.lang.String) binds: [B:35:0x00c4, B:39:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee A[Catch: all -> 0x00f8, TRY_ENTER, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:65:0x0147 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0173 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0184 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0190 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c4 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d3 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d7 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e0 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01f4 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x020c A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #1 {all -> 0x00f8, blocks: (B:45:0x00e0, B:48:0x00ee, B:50:0x00f3, B:55:0x0105, B:62:0x013e, B:66:0x014b, B:70:0x0169, B:72:0x0173, B:73:0x0175, B:75:0x0184, B:76:0x0186, B:78:0x0190, B:80:0x01c9, B:83:0x01cf, B:91:0x0208, B:93:0x020c, B:84:0x01d3, B:86:0x01d7, B:88:0x01e0, B:89:0x01ec, B:90:0x01f4, B:79:0x01c4, B:69:0x0165, B:65:0x0147, B:53:0x00fc, B:54:0x0101), top: B:102:0x00e0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x0190, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x01f4, please report this as an issue */
    public static void b(Context context, cn.jpush.android.d.d dVar) {
        boolean z;
        Notification notification;
        boolean z2;
        int iA;
        Intent intentC;
        ActivityOptions activityOptionsMakeBasic;
        Bundle bundle;
        Bundle bundle2;
        NotificationManager notificationManager;
        String str;
        Logger.d("NotificationHelper", "showNotification start");
        JCoreHelper.triggerSceneCheck(context);
        try {
            if (TextUtils.isEmpty(dVar.y)) {
                a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                Logger.w("NotificationHelper", "notificationContent is empty");
                return;
            }
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            NotificationMessage notificationMessageB = dVar.b();
            if (a(context, messageReceiverClass, dVar, notificationMessageB)) {
                return;
            }
            String developerArg0 = "";
            c cVarA = a(JPushConstants.mApplicationContext, dVar.K, dVar.R, !TextUtils.isEmpty(dVar.K) ? dVar.L : dVar.N, dVar.d, dVar.O);
            if (cVarA.e() != 0) {
                cn.jpush.android.helper.c.a(dVar.d, cVarA.e(), context);
                Logger.ww("NotificationHelper", "build small icon failed,will not notify this notification");
                return;
            }
            c cVar = new c();
            if (!TextUtils.isEmpty(dVar.M)) {
                cVar = a(JPushConstants.mApplicationContext, dVar.M, 307200);
                if (cVar.e() != 0) {
                    cVar = new c();
                }
            }
            try {
                notification = !TextUtils.isEmpty(messageReceiverClass) ? ((JPushMessageReceiver) Class.forName(messageReceiverClass).newInstance()).getNotification(context, notificationMessageB) : null;
            } catch (Throwable th) {
                Logger.ww("NotificationHelper", "get notification from JPushMessageReceiver failed:" + th.getMessage());
            }
            z = true;
            if (notification != null) {
                z2 = false;
                try {
                    iA = a(dVar);
                    dVar.e = iA;
                    dVar.at = developerArg0;
                    if (dVar.Y) {
                        intentC = c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                    } else if (2 == dVar.ad) {
                        intentC = b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                    } else {
                        intentC = a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        try {
                            activityOptionsMakeBasic = ActivityOptions.makeBasic();
                            try {
                                int i2 = ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOWED").getInt(null);
                                ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_DENIED").getInt(null);
                                ActivityOptions.class.getMethod("setPendingIntentCreatorBackgroundActivityStartMode", Integer.TYPE).invoke(activityOptionsMakeBasic, Integer.valueOf(i2));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            activityOptionsMakeBasic = null;
                        }
                    } else {
                        activityOptionsMakeBasic = null;
                    }
                    int iCurrentTimeMillis = (int) System.currentTimeMillis();
                    if (activityOptionsMakeBasic == null) {
                        bundle = null;
                    } else {
                        bundle = activityOptionsMakeBasic.toBundle();
                    }
                    notification.contentIntent = PendingIntent.getActivity(context, iCurrentTimeMillis, intentC, 1140850688, bundle);
                    Intent intentC2 = c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar);
                    int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() + 1);
                    if (activityOptionsMakeBasic == null) {
                        bundle2 = null;
                    } else {
                        bundle2 = activityOptionsMakeBasic.toBundle();
                    }
                    notification.deleteIntent = PendingIntent.getActivity(context, iCurrentTimeMillis2, intentC2, 1140850688, bundle2);
                    if (dVar.m == 1) {
                        dVar.t = 1;
                    }
                    notification.flags = a(dVar.t) | 1;
                    if (c(context)) {
                        notification.defaults = 0;
                    }
                    notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        Logger.dd("NotificationHelper", "notify: id=" + iA + " messageId=" + dVar.d + " overmessageid=" + dVar.f355h);
                        a(context, dVar.aj, notification);
                        notificationManager.notify(iA, notification);
                        a(context, iA);
                    } else {
                        Logger.w("NotificationHelper", "NotificationManager is null");
                    }
                    if (dVar.m == 1) {
                        if (dVar.ai == 0) {
                            b(context, iA);
                            if (d(context) == 0) {
                                Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
                                cn.jpush.android.helper.c.a(dVar.d, 1036L, context);
                            }
                            cn.jpush.android.helper.c.a(dVar.d, 1018L, context);
                        } else {
                            str = "Third notification:" + ((int) dVar.ai);
                        }
                        if (dVar.ai == 0) {
                            a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                            return;
                        }
                        return;
                    }
                    str = "local notification not offer to notification queue";
                    Logger.d("NotificationHelper", str);
                    if (dVar.ai == 0) {
                        a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    z = z2;
                }
            } else {
                PushNotificationBuilder pushNotificationBuilderA = a(context, notificationMessageB);
                if (pushNotificationBuilderA != null) {
                    notification = pushNotificationBuilderA.buildNotification(context, notificationMessageB);
                    developerArg0 = pushNotificationBuilderA.getDeveloperArg0();
                }
                if (notification == null) {
                    try {
                        notification = a(context, dVar, cVarA, cVar);
                        z2 = true;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    z2 = false;
                }
                iA = a(dVar);
                dVar.e = iA;
                dVar.at = developerArg0;
                if (dVar.Y) {
                    intentC = c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                } else if (2 == dVar.ad) {
                    intentC = b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                } else {
                    intentC = a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                }
                if (Build.VERSION.SDK_INT >= 34) {
                    activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    int i3 = ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOWED").getInt(null);
                    ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_DENIED").getInt(null);
                    ActivityOptions.class.getMethod("setPendingIntentCreatorBackgroundActivityStartMode", Integer.TYPE).invoke(activityOptionsMakeBasic, Integer.valueOf(i3));
                } else {
                    activityOptionsMakeBasic = null;
                }
                int iCurrentTimeMillis3 = (int) System.currentTimeMillis();
                if (activityOptionsMakeBasic == null) {
                    bundle = null;
                } else {
                    bundle = activityOptionsMakeBasic.toBundle();
                }
                notification.contentIntent = PendingIntent.getActivity(context, iCurrentTimeMillis3, intentC, 1140850688, bundle);
                Intent intentC3 = c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar);
                int iCurrentTimeMillis4 = (int) (System.currentTimeMillis() + 1);
                if (activityOptionsMakeBasic == null) {
                    bundle2 = null;
                } else {
                    bundle2 = activityOptionsMakeBasic.toBundle();
                }
                notification.deleteIntent = PendingIntent.getActivity(context, iCurrentTimeMillis4, intentC3, 1140850688, bundle2);
                if (dVar.m == 1) {
                    dVar.t = 1;
                }
                notification.flags = a(dVar.t) | 1;
                if (c(context)) {
                    notification.defaults = 0;
                }
                notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    Logger.dd("NotificationHelper", "notify: id=" + iA + " messageId=" + dVar.d + " overmessageid=" + dVar.f355h);
                    a(context, dVar.aj, notification);
                    notificationManager.notify(iA, notification);
                    a(context, iA);
                } else {
                    Logger.w("NotificationHelper", "NotificationManager is null");
                }
                if (dVar.m == 1) {
                    if (dVar.ai == 0) {
                        b(context, iA);
                        if (d(context) == 0) {
                            Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
                            cn.jpush.android.helper.c.a(dVar.d, 1036L, context);
                        }
                        cn.jpush.android.helper.c.a(dVar.d, 1018L, context);
                    } else {
                        str = "Third notification:" + ((int) dVar.ai);
                    }
                    if (dVar.ai == 0) {
                        a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                        return;
                    }
                    return;
                }
                str = "local notification not offer to notification queue";
                Logger.d("NotificationHelper", str);
                if (dVar.ai == 0) {
                    a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                    return;
                }
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
        if (!z) {
            a(context, 1000, 0, th.getMessage());
        }
        cn.jpush.android.helper.c.a(dVar.d, 1080L, context);
        Logger.e("NotificationHelper", "showNotification failed:" + th.getMessage());
    }

    public static void c(Context context, cn.jpush.android.d.d dVar) {
        if (dVar != null) {
            d(context, a(dVar));
        }
    }

    @TargetApi(23)
    private static Icon a(String str) {
        try {
            if (new File(str).exists()) {
                return Icon.createWithFilePath(str);
            }
            Logger.w("NotificationHelper", "icon file doesn't exist, path=" + str);
            return null;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "createIcon err:" + th);
            return null;
        }
    }

    public static boolean b(Context context) {
        try {
            if (!cn.jpush.android.cache.a.g(context)) {
                Logger.ii("NotificationHelper", "Notification was disabled by JPushInterface.setPushTime !");
                return false;
            }
            String strH = cn.jpush.android.cache.a.h(context);
            if (TextUtils.isEmpty(strH)) {
                Logger.i("NotificationHelper", "no time limited");
                return true;
            }
            Logger.i("NotificationHelper", "push time is ：" + strH);
            String[] strArrSplit = strH.split("_");
            String str = strArrSplit[0];
            String str2 = strArrSplit[1];
            char[] charArray = str.toCharArray();
            String[] strArrSplit2 = str2.split("\\^");
            Calendar calendar = Calendar.getInstance();
            int i2 = calendar.get(7);
            int i3 = calendar.get(11);
            for (char c : charArray) {
                if (i2 == Integer.valueOf(String.valueOf(c)).intValue() + 1) {
                    int iIntValue = Integer.valueOf(strArrSplit2[0]).intValue();
                    int iIntValue2 = Integer.valueOf(strArrSplit2[1]).intValue();
                    if (i3 >= iIntValue && i3 <= iIntValue2) {
                        return true;
                    }
                }
            }
            Logger.ii("NotificationHelper", "Current time is out of the push time - " + strH);
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c5, code lost:
    
        if (r7 <= r2) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(android.content.Context r11) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.x.b.c(android.content.Context):boolean");
    }

    public static Uri a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (context.getResources().getIdentifier(str, "raw", context.getPackageName()) != 0) {
                Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
                StringBuilder sb = new StringBuilder();
                sb.append("found sound uri=");
                sb.append(uri);
                Logger.d("NotificationHelper", sb.toString());
                return uri;
            }
            Logger.d("NotificationHelper", "not found sound=" + str);
            return null;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "find sound e:" + th);
            return null;
        }
    }

    private static PushNotificationBuilder a(Context context, NotificationMessage notificationMessage) {
        try {
            int i2 = JPushSupport.b;
            return (PushNotificationBuilder) JPushSupport.class.getDeclaredMethod("getNotificationBuilder", Context.class, NotificationMessage.class).invoke(JPushSupport.class, context, notificationMessage);
        } catch (Throwable unused) {
            return null;
        }
    }

    @TargetApi(11)
    public static c a(Context context, String str, int i2) {
        c cVar = new c();
        Object objB = b(context, str, i2);
        if (objB == null) {
            cVar.a(973L);
            return cVar;
        }
        if (objB instanceof Icon) {
            cVar.a(102);
            cVar.a(objB);
        } else {
            if (!(objB instanceof Bitmap)) {
                cVar.a(973L);
                return cVar;
            }
            cVar.a(100);
            cVar.a((Bitmap) objB);
        }
        return cVar;
    }

    @TargetApi(11)
    public static c a(Context context, String str, String str2, String str3, String str4, String str5) {
        c cVar = new c();
        String strD = "";
        int identifier = 0;
        try {
            if (TextUtils.isEmpty(str3)) {
                Logger.d("NotificationHelper", "[buildSmallIcon] smallIcon is empty");
            } else if (cn.jpush.android.ad.b.c(str3)) {
                strD = d(JPushConstants.mApplicationContext, str3, 307200);
            } else {
                identifier = JPushConstants.mApplicationContext.getResources().getIdentifier(str3, "drawable", JPushConstants.mApplicationContext.getPackageName());
            }
        } catch (Throwable th) {
            Logger.d("NotificationHelper", "load small icon failed:" + th.getMessage());
        }
        if (!TextUtils.isEmpty(strD)) {
            try {
                Bitmap bitmapDecodeFile = cn.jpush.android.ad.d.a(strD) ? BitmapFactory.decodeFile(strD) : null;
                if (bitmapDecodeFile != null) {
                    Logger.d("NotificationHelper", "set small icon with path bitmap:" + bitmapDecodeFile);
                    cVar.a(100);
                    cVar.a(bitmapDecodeFile);
                    return cVar;
                }
                Logger.d("NotificationHelper", "not set small icon by bitmap");
                Icon iconA = a(strD);
                if (iconA != null) {
                    Logger.d("NotificationHelper", "set small icon success by path:" + strD);
                    cVar.a(102);
                    cVar.a(iconA);
                    return cVar;
                }
            } catch (Throwable unused) {
                Logger.w("NotificationHelper", "resource not found with sdcard path");
            }
        }
        if (identifier != 0) {
            cVar.a(101);
            cVar.b(identifier);
            Logger.d("NotificationHelper", "set small icon success by resId:" + identifier + ",resName:" + str3);
            return cVar;
        }
        if (TextUtils.isEmpty(str2) || str2.equals(context.getPackageName())) {
            int iA = g.a(context);
            if (iA == 0) {
                cVar.a(972L);
                return cVar;
            }
            cVar.a(101);
            cVar.b(iA);
            Logger.d("NotificationHelper", "set small icon success by mine icon resId:" + iA);
            return cVar;
        }
        try {
            if (!cn.jpush.android.ad.b.a(context, str2, str5)) {
                Logger.w("NotificationHelper", "targetApp ：" + str2 + " is not install,will give up notify the msg");
                cVar.a(993L);
                return cVar;
            }
            Bitmap bitmapC = c(context, str2);
            if (bitmapC == null) {
                Logger.w("NotificationHelper", "not found targetApp small icon bitmap,will give up notify the msg");
                cVar.a(972L);
                return cVar;
            }
            cVar.a(100);
            cVar.a(bitmapC);
            Logger.d("NotificationHelper", "set small icon success by targetAppBitmap");
            return cVar;
        } catch (Throwable th2) {
            Logger.w("NotificationHelper", "set small icon by targetApp icon bitmap failed:" + th2.getMessage());
            cVar.a(972L);
            return cVar;
        }
    }

    private static String a(Context context, String str, String str2) {
        if (!cn.jpush.android.ad.b.a(str, false)) {
            Logger.i("NotificationHelper", "The url is not a picture resources.");
            return "";
        }
        Logger.i("NotificationHelper", "The url is a picture resources.");
        String str3 = cn.jpush.android.ad.d.c(context, str2) + (str2 + cn.jpush.android.ad.b.b(str));
        Logger.i("NotificationHelper", "Big picture notification resource path: " + str3);
        byte[] bArrA = cn.jpush.android.w.b.a(context, str, "notify_img", 5, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, 4);
        return (bArrA == null || !cn.jpush.android.ad.d.a(str3, bArrA)) ? "" : str3;
    }

    public static void a(Notification notification, Context context, String str, String str2, PendingIntent pendingIntent) {
        try {
            Class.forName("android.app.Notification").getDeclaredMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, str, str2, pendingIntent);
        } catch (Exception unused) {
        }
    }

    public static void a(Notification notification, cn.jpush.android.x.a.C0036a c0036a) {
    }

    public static void a(Context context) {
        while (true) {
            int iA = f.a();
            if (iA == 0) {
                return;
            } else {
                d(context, iA);
            }
        }
    }

    public static void a(Context context, int i2, int i3, String str) {
        a(context, i2, i3, str, (Bundle) null);
    }

    public static void a(Context context, int i2, int i3, String str, Bundle bundle) {
        try {
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            if (TextUtils.isEmpty(messageReceiverClass)) {
                return;
            }
            boolean zA = true;
            if (i2 == -1 || i2 == 1) {
                try {
                    zA = a((Class<?>) JPushMessageReceiver.class, Class.forName(messageReceiverClass), "onConnected", (Class<?>[]) new Class[]{Context.class, Boolean.TYPE});
                    Logger.d("NotificationHelper", "method isImplemented: " + zA);
                } catch (Throwable unused) {
                }
            }
            if (zA) {
                Intent intent = new Intent();
                intent.setClassName(context, messageReceiverClass);
                intent.setAction(cn.jpush.android.ad.b.e(context, "cmd_msg"));
                intent.putExtra("cmd", i2);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i3);
                intent.putExtra("message", str);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                if (JPushConstants.getPushMessageReceiver(context) != null) {
                    cn.jpush.android.helper.a.a(JPushConstants.getPushMessageReceiver(context), context, intent);
                } else {
                    cn.jpush.android.helper.a.a(context, intent);
                }
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "sendCmdMsgToUser failed:" + th.getMessage());
        }
    }

    public static void a(Context context, int i2, boolean z) {
        try {
            boolean z2 = true;
            if (d(context) != 1) {
                z2 = false;
            }
            Logger.d("NotificationHelper", "[checkNotificationSettings] new state:" + z2 + ",last state:" + b + ",soucre:" + i2 + ",isFocre:" + z);
            if (!z2) {
                Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
            }
            Boolean bool = b;
            if (bool != null && z2 == bool.booleanValue() && !z) {
                Logger.d("NotificationHelper", "[checkNotificationSettings] no change");
                return;
            }
            b = Boolean.valueOf(z2);
            JPushMessageReceiver pushMessageReceiver = JPushConstants.getPushMessageReceiver(context);
            if (pushMessageReceiver != null) {
                pushMessageReceiver.onNotificationSettingsCheck(context, b.booleanValue(), i2);
            } else {
                try {
                    Intent intent = new Intent(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
                    intent.setAction("on_noti_settings_check");
                    intent.putExtra("isOn", b);
                    intent.putExtra("source", i2);
                    cn.jpush.android.helper.a.a(context, intent);
                } catch (Throwable th) {
                    Logger.w("NotificationHelper", "checkNotificationSettings send to user e:" + th);
                }
            }
            cn.jpush.android.aa.a.a().a(context, "on_check");
        } catch (Throwable th2) {
            Logger.w("NotificationHelper", "checkNotificationSettings e:" + th2);
        }
    }

    public static void a(Context context, Notification.Builder builder, cn.jpush.android.x.a.C0036a c0036a) {
        if (c0036a != null) {
            try {
                if (c0036a.f420i) {
                    Logger.d("NotificationHelper", "setChannelId =" + c0036a.a);
                    d(context, c0036a.a);
                    builder.setChannelId(c0036a.a);
                }
                builder.setPriority(c0036a.c);
                builder.setDefaults(c0036a.f);
                builder.setSound(c0036a.f419h);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context, cn.jpush.android.d.d dVar) {
        Logger.d("NotificationHelper", "[processMessage] pushEntity:" + dVar);
        if (dVar.ae == 0) {
            JCoreHelper.majorExecutor(context, JPushConstants.SDK_TYPE, new a(context, dVar));
            return;
        }
        Logger.d("NotificationHelper", "Unexpected: unknown show  mode - " + dVar.ae);
    }

    public static void a(Context context, Integer num, Notification notification) {
        if (num == null) {
            return;
        }
        Key<Integer> keyBadgeCurNum = Key.BadgeCurNum();
        int iIntValue = ((Integer) Sp.get(context, keyBadgeCurNum)).intValue();
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        if (num.intValue() != 0) {
            if (num.intValue() + iIntValue < 0) {
                num = Integer.valueOf(-iIntValue);
            }
            iIntValue += num.intValue();
            Sp.set(context, keyBadgeCurNum.set(Integer.valueOf(iIntValue)));
        }
        Logger.d("NotificationHelper", "curNum：" + iIntValue + ",addNum:" + num);
        a(context, notification, num.intValue(), iIntValue);
    }

    public static void a(Context context, String str, cn.jpush.android.d.d dVar, Intent intent) {
        a(context, str, dVar, intent, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0103 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0002, B:5:0x0011, B:7:0x0017, B:10:0x001e, B:12:0x0023, B:14:0x0029, B:15:0x002c, B:16:0x004e, B:19:0x0056, B:21:0x005e, B:48:0x00fd, B:50:0x0103, B:22:0x006c, B:24:0x0073, B:25:0x0077, B:27:0x007f, B:28:0x0085, B:30:0x008d, B:31:0x0095, B:33:0x009b, B:34:0x00a3, B:36:0x00ab, B:37:0x00b3, B:39:0x00bb, B:40:0x00c3, B:42:0x00cb, B:43:0x00d3, B:45:0x00db, B:46:0x00e3, B:47:0x00e7), top: B:54:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static void a(Context context, String str, cn.jpush.android.d.d dVar, Intent intent, String str2) {
        Bundle extras;
        try {
            Intent intent2 = new Intent(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
            if (intent != null && (extras = intent.getExtras()) != null) {
                intent2.putExtras(extras);
            }
            intent2.setAction(str);
            if (dVar != null) {
                if (!TextUtils.isEmpty(str2)) {
                    dVar.a(str2);
                }
                intent2.putExtra("msg_data", dVar.c());
                Logger.d("NotificationHelper", "send broadcast pushEntry: " + dVar.c());
            }
            if (JPushConstants.getPushMessageReceiver(context) != null) {
                if (str.equals(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY)) {
                    intent2.setAction(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                    JPushConstants.getPushMessageReceiver(context).onMultiActionClicked(context, intent2);
                } else {
                    NotificationMessage notificationMessage = new NotificationMessage();
                    if (dVar != null) {
                        notificationMessage = dVar.b();
                    }
                    if (TextUtils.isEmpty(notificationMessage.appkey)) {
                        notificationMessage.appkey = JCoreHelper.getAppKey(context);
                    }
                    if (str.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                        JPushConstants.getPushMessageReceiver(context).onNotifyMessageArrived(context, notificationMessage);
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                        JPushConstants.getPushMessageReceiver(context).onNotifyMessageDismiss(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                        JPushConstants.getPushMessageReceiver(context).onNotifyMessageOpened(context, notificationMessage);
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                        JPushConstants.getPushMessageReceiver(context).onNotifyMessageUnShow(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                        JPushConstants.getPushMessageReceiver(context).onInAppMessageShow(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                        JPushConstants.getPushMessageReceiver(context).onInAppMessageClick(context, notificationMessage);
                    }
                }
                if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                    cn.jpush.android.k.a.b(context, dVar);
                }
            }
            Logger.d("NotificationHelper", "send intent: " + intent2);
            cn.jpush.android.helper.a.a(context, intent2);
            if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                cn.jpush.android.k.a.b(context, dVar);
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "sendToUserReceiver failed:" + th.getMessage());
        }
    }

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
            if (!TextUtils.isEmpty(str)) {
                Logger.i("NotificationHelper", "get EMUI version is:" + str);
                return cn.jpush.android.ad.b.a(str.toLowerCase().replace("emotionui_", ""), "8.0") >= 0;
            }
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " getEmuiVersion wrong error:" + th);
        }
        return false;
    }

    private static boolean a(Notification notification, int i2) {
        try {
            if (a == null) {
                try {
                    a = Integer.valueOf(cn.jpush.android.ad.b.e("ro.miui.ui.version.name"));
                } catch (Throwable unused) {
                    a = 7;
                }
            }
            if (notification == null) {
                return false;
            }
            if (a.intValue() >= 12) {
                notification.number = i2;
                return false;
            }
            Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
            obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i2));
            return true;
        } catch (Exception unused2) {
        }
    }

    public static boolean a(Context context, int i2) {
        boolean z = false;
        try {
            StatusBarNotification[] activeNotifications = ((NotificationManager) context.getSystemService("notification")).getActiveNotifications();
            Logger.d("NotificationHelper", "active size:" + activeNotifications.length);
            int length = activeNotifications.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (activeNotifications[i3].getId() == i2) {
                    z = true;
                    break;
                }
            }
            Logger.dd("NotificationHelper", z ? "show  notification success:" + i2 : "show  notification maybe failed:" + i2);
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "[checkNotficationShow] failed:" + th.getMessage());
        }
        return z;
    }

    @TargetApi(11)
    private static boolean a(Context context, Notification.Builder builder, c cVar, c cVar2) {
        boolean z;
        int iA = cVar.a();
        if (iA == 102) {
            builder.setSmallIcon((Icon) cVar.b());
            z = true;
        } else {
            z = false;
        }
        if (!z && iA == 100) {
            builder.setSmallIcon(Icon.createWithBitmap(cVar.c()));
            z = true;
        }
        if (!z && iA == 101) {
            try {
                context.getResources().getDrawable(cVar.d());
                Logger.d("NotificationHelper", "set small icon by local resId:" + cVar.d());
                builder.setSmallIcon(cVar.d());
                z = true;
            } catch (Throwable unused) {
                Logger.w("NotificationHelper", "resource not found with local app");
            }
        }
        if (!z) {
            return false;
        }
        int iA2 = cVar2.a();
        if (iA2 == 102) {
            builder.setLargeIcon((Icon) cVar2.b());
        } else if (iA2 == 100) {
            builder.setLargeIcon(cVar2.c());
        } else {
            Logger.d("NotificationHelper", "not set large icon");
        }
        return true;
    }

    public static boolean a(Context context, Notification notification, int i2, int i3) {
        String str = Build.MANUFACTURER;
        if (str.equalsIgnoreCase("xiaomi")) {
            return a(notification, i2);
        }
        if (a()) {
            if (i3 == 0 || i2 != 0) {
                return h(context, i3);
            }
            return false;
        }
        if (cn.jpush.android.ad.b.b()) {
            if (i3 == 0 || i2 != 0) {
                return g(context, i3);
            }
            return false;
        }
        if (str.equalsIgnoreCase("HONOR")) {
            if (i3 == 0 || i2 != 0) {
                return f(context, i3);
            }
            return false;
        }
        if (!str.equalsIgnoreCase("NIO")) {
            Logger.d("NotificationHelper", "not support");
            return false;
        }
        if (i3 == 0 || i2 != 0) {
            return e(context, i3);
        }
        return false;
    }

    public static boolean a(Context context, Intent intent) {
        String strOptString;
        String str = "";
        try {
            String stringExtra = intent.getStringExtra("msg_data");
            if (TextUtils.isEmpty(stringExtra)) {
                return true;
            }
            Logger.d("NotificationHelper", "handleOriginalMessage string=" + stringExtra);
            JSONObject jSONObject = new JSONObject(stringExtra);
            Logger.d("NotificationHelper", "handleOriginalMessage json=" + jSONObject);
            strOptString = jSONObject.optString("messageId");
            try {
                Logger.d("NotificationHelper", "handleOriginalMessage msgID=" + strOptString);
                String strOptString2 = jSONObject.optString("originalMessage");
                Logger.d("NotificationHelper", "handleOriginalMessage originalMessage=" + strOptString2);
                JSONObject jSONObject2 = new JSONObject(strOptString2);
                Logger.d("NotificationHelper", "handleOriginalMessage jsonObject=" + jSONObject2);
                if (1 == jSONObject2.optInt("notificaion_type")) {
                    Logger.d("NotificationHelper", "handleOriginalMessage local notification return true");
                    return true;
                }
                String strOptString3 = jSONObject2.optString("n_ssl");
                Logger.d("NotificationHelper", "handleOriginalMessage server ssl=" + strOptString3);
                String strA = m.a(JCoreHelper.getUid(context) + strOptString);
                if (!TextUtils.isEmpty(strA)) {
                    strA = strA.toLowerCase().replace(":", "");
                }
                Logger.d("NotificationHelper", "handleOriginalMessage local ssl=" + strA);
                if (TextUtils.equals(strA, strOptString3)) {
                    Logger.d("NotificationHelper", "handleOriginalMessage check success");
                    return true;
                }
                Logger.d("NotificationHelper", "handleOriginalMessage check fail drop it");
                cn.jpush.android.helper.c.a(strOptString, 1107L, context);
                return false;
            } catch (Throwable unused) {
                str = strOptString;
                strOptString = str;
            }
        } catch (Throwable unused2) {
        }
        strOptString = str;
        Logger.d("NotificationHelper", "handleOriginalMessage check fail drop it");
        cn.jpush.android.helper.c.a(strOptString, 1107L, context);
        return false;
    }

    public static boolean a(Context context, String str, cn.jpush.android.d.d dVar, NotificationMessage notificationMessage) {
        try {
            if (Class.forName(str).getMethod("onNotifyMessageUnShow", Context.class, NotificationMessage.class) == null) {
                Logger.dd("NotificationHelper", "not found onNotifyMessageUnShow method");
                return false;
            }
            if (!TextUtils.isEmpty(dVar.J)) {
                if (dVar.J.equals("0")) {
                    if (cn.jpush.android.ad.b.j(context)) {
                        Logger.dd("NotificationHelper", "displayForeground...");
                        a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                        cn.jpush.android.helper.c.a(dVar.d, 1060L, context);
                        return true;
                    }
                } else if (!((JPushMessageReceiver) Class.forName(str).newInstance()).isNeedShowNotification(context, notificationMessage, cn.jpush.android.ad.b.d(context))) {
                    Logger.dd("NotificationHelper", "need not show notication by user");
                    a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                    cn.jpush.android.helper.c.a(dVar.d, 1061L, context);
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "check display foreground failed:" + th.getMessage());
        }
    }

    public static boolean a(Class<?> cls, Class<?> cls2, String str, Class<?>... clsArr) {
        try {
            return !cls2.getDeclaredMethod(str, clsArr).getDeclaringClass().equals(cls.getDeclaredMethod(str, clsArr).getDeclaringClass());
        } catch (NoSuchMethodException unused) {
            return false;
        } catch (Throwable unused2) {
            return true;
        }
    }
}
