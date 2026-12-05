package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jpush.android.ad.g;
import cn.jpush.android.api.CmdMessage;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.InitProvider;
import cn.jpush.android.service.JPushMessageReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static boolean a = false;
    private static Boolean c;
    private ThreadPoolExecutor b;

    /* JADX INFO: renamed from: cn.jpush.android.helper.a$a, reason: collision with other inner class name */
    public class C0030a extends g {
        private Context b;
        private JPushMessageReceiver c;
        private Intent d;

        public C0030a(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
            this.b = context;
            this.c = jPushMessageReceiver;
            this.d = intent;
            this.e = "JMessageReceiverHelper#MessageReceiverRunable";
        }

        @Override // cn.jpush.android.ad.g
        public void a() {
            a.b(this.b, this.c, this.d);
            cn.jpush.android.ac.e.a().a(this.b, this.d);
        }
    }

    public static final class b {
        private static final a a = new a();
    }

    private a() {
        b();
    }

    public static a a() {
        return b.a;
    }

    private void b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque());
        this.b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void a(Context context, Intent intent) {
        String str;
        if (context == null) {
            return;
        }
        try {
            String packageName = context.getPackageName();
            if (JPushConstants.isForeGround == 0) {
                Logger.d("JMessageReceiverHelper", "foreground no need provider,use sendBroadcast");
                str = packageName + ".permission.JPUSH_MESSAGE";
            } else {
                if (a(context)) {
                    Logger.d("JMessageReceiverHelper", "send by provider intent=" + intent);
                    context.getContentResolver().call(Uri.parse("content://" + (packageName + ".jiguang.InitProvider") + "/"), "null", "null", cn.jpush.android.ad.b.a(intent));
                    return;
                }
                Logger.d("JMessageReceiverHelper", "no support provider ,use sendBroadcast");
                str = packageName + ".permission.JPUSH_MESSAGE";
            }
            context.sendBroadcast(intent, str);
        } catch (Throwable th) {
            Logger.d("JMessageReceiverHelper", "send Throwable: " + th);
        }
    }

    public static void b(Context context, Intent intent) {
        try {
            Logger.i("JMessageReceiverHelper", "Click notification action with extra: " + intent.getExtras().getString(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA));
            Intent intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
            intent2.putExtras(intent.getExtras());
            intent2.addCategory(context.getPackageName());
            intent2.setPackage(context.getPackageName());
            context.sendBroadcast(intent2, context.getPackageName() + ".permission.JPUSH_MESSAGE");
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "Click notification sendBroadcast :" + th.getMessage());
        }
    }

    public static void a(Context context, CustomMessage customMessage) {
        if (context == null || customMessage == null) {
            Logger.dd("JMessageReceiverHelper", "Send custom message to app failed, param is invalid!");
            return;
        }
        Logger.dd("JMessageReceiverHelper", "not found user push message,use old action to user");
        Intent intent = new Intent(JPushInterface.ACTION_MESSAGE_RECEIVED);
        intent.putExtra(JPushInterface.EXTRA_APP_KEY, customMessage.senderId);
        intent.putExtra(JPushInterface.EXTRA_MESSAGE, customMessage.message);
        intent.putExtra(JPushInterface.EXTRA_CONTENT_TYPE, customMessage.contentType);
        intent.putExtra(JPushInterface.EXTRA_TITLE, customMessage.title);
        intent.putExtra(JPushInterface.EXTRA_EXTRA, customMessage.extra);
        intent.putExtra(JPushInterface.EXTRA_MSG_ID, customMessage.messageId);
        if (JPushConstants.SDK_VERSION_CODE >= 387) {
            intent.putExtra(JPushInterface.EXTRA_TYPE_PLATFORM, customMessage.platform);
        }
        intent.addCategory(customMessage.appId);
        intent.setPackage(context.getPackageName());
        Locale locale = Locale.ENGLISH;
        context.sendBroadcast(intent, String.format(locale, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
        Logger.i("JMessageReceiverHelper", "Send broadcast to app: " + String.format(locale, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
    }

    public static void b(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        try {
            if (intent == null) {
                Logger.w("JMessageReceiverHelper", "intent  was null");
                return;
            }
            if (jPushMessageReceiver != null || (jPushMessageReceiver = JPushConstants.getPushMessageReceiver(context)) != null) {
                JPushMessageReceiver jPushMessageReceiver2 = jPushMessageReceiver;
                String action = intent.getAction();
                Logger.d("JMessageReceiverHelper", "do receiver action :" + action);
                if (action == null) {
                    Logger.w("JMessageReceiverHelper", "Unexpected error, action is null");
                    return;
                }
                if (action.equals("tag_alias_message")) {
                    int intExtra = intent.getIntExtra("message_type", -1);
                    JPushMessage jPushMessageA = (1 == intExtra || 2 == intExtra || 3 == intExtra) ? cn.jpush.android.ab.d.a().a(context, intent) : null;
                    Logger.d("JMessageReceiverHelper", "messageType:" + intExtra + ",jPushMessage:" + jPushMessageA);
                    if (jPushMessageA == null) {
                        Logger.w("JMessageReceiverHelper", "parse tagalias message failed");
                        return;
                    }
                    if (intExtra == 1) {
                        if (jPushMessageA.isTagCheckOperator()) {
                            jPushMessageReceiver2.onCheckTagOperatorResult(context, jPushMessageA);
                            return;
                        } else {
                            jPushMessageReceiver2.onTagOperatorResult(context, jPushMessageA);
                            return;
                        }
                    }
                    if (intExtra == 2) {
                        jPushMessageReceiver2.onAliasOperatorResult(context, jPushMessageA);
                        return;
                    } else if (intExtra == 3) {
                        jPushMessageReceiver2.onPropertyOperatorResult(context, jPushMessageA);
                        return;
                    } else {
                        Logger.w("JMessageReceiverHelper", "unsupport message type");
                        return;
                    }
                }
                if (action.equals("mobile_result")) {
                    jPushMessageReceiver2.onMobileNumberOperatorResult(context, d.a().a(context, intent));
                    return;
                }
                if (action.equals(cn.jpush.android.ad.b.e(context, "custom_msg"))) {
                    jPushMessageReceiver2.onMessage(context, cn.jpush.android.d.b.a(intent));
                    return;
                }
                if (action.equals(cn.jpush.android.ad.b.e(context, "cmd_msg"))) {
                    a(jPushMessageReceiver2, context, intent);
                    return;
                }
                if (action.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                    jPushMessageReceiver2.onNotifyMessageArrived(context, cn.jpush.android.x.b.c(context, intent));
                    return;
                }
                if (action.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                    try {
                        jPushMessageReceiver2.onNotifyMessageUnShow(context, cn.jpush.android.x.b.c(context, intent));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (action.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                    jPushMessageReceiver2.onNotifyMessageOpened(context, cn.jpush.android.x.b.c(context, intent));
                    return;
                }
                if (action.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                    jPushMessageReceiver2.onNotifyMessageDismiss(context, cn.jpush.android.x.b.c(context, intent));
                    return;
                }
                if (action.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                    jPushMessageReceiver2.onInAppMessageShow(context, cn.jpush.android.x.b.c(context, intent));
                    return;
                }
                if (action.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                    jPushMessageReceiver2.onInAppMessageClick(context, cn.jpush.android.x.b.c(context, intent));
                    return;
                }
                if (JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY.equals(intent.getAction())) {
                    Intent intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                    if (intent.getExtras() != null) {
                        intent2.putExtras(intent.getExtras());
                    }
                    jPushMessageReceiver2.onMultiActionClicked(context, intent2);
                    return;
                }
                if ("on_noti_settings_check".equals(action)) {
                    jPushMessageReceiver2.onNotificationSettingsCheck(context, intent.getBooleanExtra("isOn", false), intent.getIntExtra("source", 0));
                    return;
                }
                String str = "";
                if ("cn.jpush.android.intent.GEO_RECEIVED".equals(action)) {
                    String stringExtra = intent.getStringExtra("geo");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        str = stringExtra;
                    }
                    jPushMessageReceiver2.onGeofenceReceived(context, str);
                    return;
                }
                if ("cn.jpush.android.intent.GEO_REGION".equals(action)) {
                    jPushMessageReceiver2.onGeofenceRegion(context, intent.getStringExtra("geo"), intent.getDoubleExtra("geoLng", 200.0d), intent.getDoubleExtra("geoLat", 200.0d));
                    return;
                }
                if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_ARRIVED".equals(action)) {
                    cn.jpush.android.d.d dVarB = cn.jpush.android.x.b.b(context, intent);
                    Logger.d("JMessageReceiverHelper", "notify inapp received by receiver");
                    if (dVarB != null) {
                        cn.jpush.android.q.a.a().a(context, dVarB, 1001);
                        return;
                    }
                    return;
                }
                if ("check_can_show_message".equals(action)) {
                    cn.jpush.android.d.d dVarB2 = cn.jpush.android.x.b.b(context, intent);
                    if (dVarB2 != null) {
                        cn.jpush.android.q.a.a().a(context, dVarB2, AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE);
                        return;
                    }
                    return;
                }
                if ("handle_message_failed".equals(action)) {
                    cn.jpush.android.d.d dVarB3 = cn.jpush.android.x.b.b(context, intent);
                    if (dVarB3 != null) {
                        cn.jpush.android.q.a.a().a(context, dVarB3, AnalyticsListener.EVENT_AUDIO_ENABLED);
                        return;
                    }
                    return;
                }
                if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_CANCEL".equals(action)) {
                    cn.jpush.android.d.d dVarB4 = cn.jpush.android.x.b.b(context, intent);
                    if (dVarB4 != null) {
                        cn.jpush.android.q.a.a().a(context, dVarB4, AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("notify inapp cancel cmd, cancel messageId: ");
                    if (dVarB4 != null) {
                        str = dVarB4.d;
                    }
                    sb.append(str);
                    Logger.dd("JMessageReceiverHelper", sb.toString());
                    return;
                }
                Logger.d("JMessageReceiverHelper", "unsupport action type, action: " + action);
                return;
            }
            Logger.w("JMessageReceiverHelper", "jPushMessageReceiver  was null");
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "MessageReceiver run failed:" + th.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00da A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0103 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0150 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x015f A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0166 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:22:0x0081, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:64:0x013c, B:66:0x0142, B:68:0x0150, B:69:0x0155, B:71:0x015f, B:72:0x0162, B:73:0x0166, B:74:0x016f, B:75:0x0178, B:23:0x0085, B:25:0x008a, B:27:0x0092, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:81:0x0019 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00ad, please report this as an issue */
    public static void a(Context context, NotificationMessage notificationMessage, String str) {
        String str2;
        String str3;
        int i2;
        ArrayList<String> arrayList;
        StringBuilder sb;
        String strC;
        Iterator<String> it;
        String next;
        String str4;
        if (context == null || notificationMessage == null || TextUtils.isEmpty(str)) {
            Logger.dd("JMessageReceiverHelper", "Send broad cast to app failed,the params are incorrect!");
            return;
        }
        Intent intent = new Intent(str);
        try {
            Logger.dd("JMessageReceiverHelper", "Send push received broadcast to developer defined receiver");
            Bundle bundle = new Bundle();
            bundle.putString(JPushInterface.EXTRA_MSG_ID, notificationMessage.msgId);
            bundle.putInt(JPushInterface.EXTRA_NOTIFICATION_ID, notificationMessage.notificationId);
            bundle.putString(JPushInterface.EXTRA_ALERT, notificationMessage.notificationContent);
            bundle.putString(JPushInterface.EXTRA_ALERT_TYPE, notificationMessage.notificationAlertType + "");
            if (!TextUtils.isEmpty(notificationMessage.notificationTitle)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_TITLE, notificationMessage.notificationTitle);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationExtras)) {
                bundle.putString(JPushInterface.EXTRA_EXTRA, notificationMessage.notificationExtras);
            }
            if (notificationMessage.notificationStyle == 1 && !TextUtils.isEmpty(notificationMessage.notificationBigText)) {
                str2 = JPushInterface.EXTRA_BIG_TEXT;
                str3 = notificationMessage.notificationBigText;
            } else {
                if (notificationMessage.notificationStyle != 2 || TextUtils.isEmpty(notificationMessage.notificationInbox)) {
                    if (notificationMessage.notificationStyle == 3 && !TextUtils.isEmpty(notificationMessage.notificationBigPicPath)) {
                        str2 = JPushInterface.EXTRA_BIG_PIC_PATH;
                        str3 = notificationMessage.notificationBigPicPath;
                    }
                    if (notificationMessage.notificationPriority != 0) {
                        bundle.putString(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
                    }
                    if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                        bundle.putString(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
                    }
                    if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                        bundle.putString(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
                    }
                    if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                        bundle.putString(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
                    }
                    if (!TextUtils.isEmpty(notificationMessage.developerArg0)) {
                        intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_DEVELOPER_ARG0, notificationMessage.developerArg0);
                    }
                    if (notificationMessage.isRichPush) {
                        i2 = notificationMessage.richType;
                        if (i2 != 0 && i2 != 4 && (str4 = notificationMessage._webPagePath) != null && str4.startsWith("file://")) {
                            String strReplaceFirst = notificationMessage._webPagePath.replaceFirst("file://", "");
                            notificationMessage._webPagePath = strReplaceFirst;
                            intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_PATH, strReplaceFirst);
                        }
                        arrayList = notificationMessage.showResourceList;
                        if (arrayList != null && arrayList.size() > 0) {
                            sb = new StringBuilder();
                            strC = cn.jpush.android.ad.d.c(context, notificationMessage.msgId);
                            it = notificationMessage.showResourceList.iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                if (next.startsWith(JPushConstants.HTTP_PRE)) {
                                    next = cn.jpush.android.ad.d.a(next, false);
                                }
                                if (TextUtils.isEmpty(sb.toString())) {
                                    sb.append(strC);
                                } else {
                                    sb.append(",");
                                    sb.append(strC);
                                }
                                sb.append(next);
                            }
                            intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_RES, sb.toString());
                        }
                    }
                    intent.putExtras(bundle);
                    intent.addCategory(notificationMessage.appId);
                    intent.setPackage(context.getPackageName());
                    context.sendBroadcast(intent, notificationMessage.appId + ".permission.JPUSH_MESSAGE");
                }
                str2 = JPushInterface.EXTRA_INBOX;
                str3 = notificationMessage.notificationInbox;
            }
            bundle.putString(str2, str3);
            if (notificationMessage.notificationPriority != 0) {
                bundle.putString(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                bundle.putString(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
            }
            if (!TextUtils.isEmpty(notificationMessage.developerArg0)) {
                intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_DEVELOPER_ARG0, notificationMessage.developerArg0);
            }
            if (notificationMessage.isRichPush) {
                i2 = notificationMessage.richType;
                if (i2 != 0) {
                    String strReplaceFirst2 = notificationMessage._webPagePath.replaceFirst("file://", "");
                    notificationMessage._webPagePath = strReplaceFirst2;
                    intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_PATH, strReplaceFirst2);
                }
                arrayList = notificationMessage.showResourceList;
                if (arrayList != null) {
                    sb = new StringBuilder();
                    strC = cn.jpush.android.ad.d.c(context, notificationMessage.msgId);
                    it = notificationMessage.showResourceList.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (next.startsWith(JPushConstants.HTTP_PRE)) {
                            next = cn.jpush.android.ad.d.a(next, false);
                        }
                        if (TextUtils.isEmpty(sb.toString())) {
                            sb.append(strC);
                        } else {
                            sb.append(",");
                            sb.append(strC);
                        }
                        sb.append(next);
                    }
                    intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_RES, sb.toString());
                }
            }
            intent.putExtras(bundle);
            intent.addCategory(notificationMessage.appId);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent, notificationMessage.appId + ".permission.JPUSH_MESSAGE");
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "sendNotificationReceivedBroadcast error:" + th.getMessage());
            cn.jpush.android.ad.b.a(context, intent, notificationMessage.appId + ".permission.JPUSH_MESSAGE");
        }
    }

    public void a(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        if (context == null) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor = this.b;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            b();
        }
        this.b.execute(new C0030a(context.getApplicationContext(), jPushMessageReceiver, intent));
    }

    public static void a(JPushMessageReceiver jPushMessageReceiver, Context context, Intent intent) {
        CmdMessage cmdMessage;
        try {
            int intExtra = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -2);
            int intExtra2 = intent.getIntExtra("cmd", -2);
            String stringExtra = intent.getStringExtra("message");
            Logger.d("JMessageReceiverHelper", "[callCmdMessage] code:" + intExtra + ",cmd:" + intExtra2 + ",message:" + stringExtra);
            Bundle extras = intent.getExtras();
            if (intExtra2 == -1) {
                jPushMessageReceiver.onConnected(context, false);
                return;
            }
            if (intExtra2 == 0) {
                if (intExtra == 0) {
                    jPushMessageReceiver.onRegister(context, stringExtra);
                    return;
                }
                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
            } else if (intExtra2 == 1) {
                jPushMessageReceiver.onConnected(context, true);
                if (a) {
                    return;
                }
                a = true;
                Bundle bundle = new Bundle();
                bundle.putInt("cmd", 2008);
                bundle.putInt(JThirdPlatFormInterface.KEY_CODE, 0);
                bundle.putString("message", "success");
                cmdMessage = new CmdMessage(2008, 0, stringExtra, bundle);
            } else {
                if (intExtra2 == 2001) {
                    return;
                }
                if (intExtra2 != 2009) {
                    if (intExtra2 == 2011) {
                        Logger.d("debug_110", "CMD_TCP_STATE code=" + intExtra);
                        cn.jpush.android.cache.a.b(context, intExtra == 0);
                        return;
                    }
                    if (intExtra2 != 10000) {
                        switch (intExtra2) {
                            default:
                                switch (intExtra2) {
                                    case 100001:
                                    case 100002:
                                    case 100003:
                                    case 100004:
                                    case 100005:
                                        break;
                                    default:
                                        Logger.dd("JMessageReceiverHelper", "unkown cmd:" + intExtra2);
                                        break;
                                }
                            case 2003:
                            case 2004:
                            case 2005:
                            case 2006:
                            case 2007:
                                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
                                break;
                        }
                    }
                }
                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
            }
            jPushMessageReceiver.onCommandResult(context, cmdMessage);
        } catch (Throwable th) {
            Logger.e("JMessageReceiverHelper", "callCmdMessage failed:" + th.getMessage());
        }
    }

    private static boolean a(Context context) {
        try {
            if (cn.jpush.android.m.a.c < 470) {
                Logger.d("JMessageReceiverHelper", "jcore < 470");
                return false;
            }
            Boolean bool = c;
            if (bool != null) {
                return bool.booleanValue();
            }
            String packageName = context.getPackageName();
            int i2 = InitProvider.a;
            ComponentInfo componentInfoA = cn.jpush.android.ad.b.a(context, packageName, (Class<?>) InitProvider.class);
            if (componentInfoA != null) {
                c = Boolean.valueOf(context.getPackageName().equals(componentInfoA.processName));
                Logger.d("JMessageReceiverHelper", "isSupportProvider info=" + c);
            } else {
                Logger.d("JMessageReceiverHelper", "ComponentInfo is null");
                c = Boolean.FALSE;
            }
            return c.booleanValue();
        } catch (Throwable th) {
            c = Boolean.FALSE;
            Logger.d("JMessageReceiverHelper", "throwable=" + th);
        }
    }
}
