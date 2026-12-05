package cn.jpush.android.service;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.thirdpush.fcm.a.a;
import cn.jpush.android.thirdpush.fcm.a.b;
import cn.jpush.android.thirdpush.fcm.a.c;
import cn.jpush.android.thirdpush.fcm.a.d;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PluginFCMMessagingService extends FirebaseMessagingService {
    private static final int MAX_PIC_SIZE = 307200;
    private static final String TAG = "PluginFCMMessagingService";
    private static String curProcessName;
    private static int mId;
    private static String messageId;

    public static class FcmNotificationHelper extends d {
        private Bundle mBundle;
        private Context mContext;
        private RemoteMessage.Notification mNotification;

        public FcmNotificationHelper(Context context, Bundle bundle, RemoteMessage.Notification notification) {
            this.mContext = context;
            this.mBundle = bundle;
            this.mNotification = notification;
            this.mName = "FcmNotificationHelper";
        }

        @Override // cn.jpush.android.thirdpush.fcm.a.d
        public void JRun() {
            Logger.d(PluginFCMMessagingService.TAG, "handle fcm notification by major thread, context: " + this.mContext);
            Context context = this.mContext;
            if (context != null) {
                PluginFCMMessagingService.handleNotification(context, this.mBundle, this.mNotification);
            }
        }
    }

    public static class ImportanceV {
        private static final Map<String, String> IMPORTANCE_MAP;
        public static final String KEY_NOTI_IMPORTANCE = "n_importance";
        public static final String KEY_NOTI_PRIORITY = "n_priority";
        private static final int NOT_IMPORTANCE = -1;

        public interface Manufacturer {
            public static final String BLACKSHARK = "blackshark";
            public static final String GOOGLE = "google";
            public static final String HONOR = "honor";
            public static final String HUAWEI = "huawei";
            public static final String MEIZU = "meizu";
            public static final String ONEPLUS = "oneplus";
            public static final String OPPO = "oppo";
            public static final String REALME = "realme";
            public static final String VIVO = "vivo";
            public static final String XIAOMI = "xiaomi";
        }

        static {
            HashMap map = new HashMap();
            IMPORTANCE_MAP = map;
            map.put("google", "fc");
            map.put(Manufacturer.HUAWEI, "hw");
            map.put(Manufacturer.HONOR, "hn");
            map.put(Manufacturer.MEIZU, "mz");
            map.put("vivo", "vi");
            map.put(Manufacturer.OPPO, "op");
            map.put(Manufacturer.REALME, "op");
            map.put(Manufacturer.ONEPLUS, "op");
            map.put("xiaomi", "xm");
            map.put(Manufacturer.BLACKSHARK, "xm");
        }

        private ImportanceV() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getNotificationImportance(JSONObject jSONObject) {
            String str;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(KEY_NOTI_IMPORTANCE);
            if (jSONObjectOptJSONObject == null || (str = Build.MANUFACTURER) == null) {
                return -1;
            }
            String str2 = IMPORTANCE_MAP.get(str.toLowerCase());
            if (str2 != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt(str2, -1);
                Logger.d(PluginFCMMessagingService.TAG, "im_v:" + iOptInt);
                return iOptInt;
            }
            return -1;
        }

        private static int getPriority(int i2) {
            if (i2 == 0 || i2 == 1) {
                return -2;
            }
            if (i2 != 2) {
                return (i2 == 4 || i2 == 5) ? 1 : 0;
            }
            return -1;
        }

        public static int getPriority(JSONObject jSONObject) {
            int priority;
            int iOptInt = jSONObject.optInt(KEY_NOTI_PRIORITY, 0);
            int notificationImportance = getNotificationImportance(jSONObject);
            return (-1 != notificationImportance && iOptInt > (priority = getPriority(notificationImportance))) ? priority : iOptInt;
        }
    }

    private static boolean checkDisplayForeGround(Context context, String str) {
        try {
            NotificationMessage message = JThirdPlatFormInterface.parseMessage(context, str);
            JPushMessageReceiver jPushMessageReceiver = (JPushMessageReceiver) Class.forName(JPushConstants.getMessageReceiverClass(context)).newInstance();
            if (TextUtils.isEmpty(message.displayForeground)) {
                return false;
            }
            if (message.displayForeground.equals("0")) {
                Logger.dd(TAG, "displayForeground...");
                jPushMessageReceiver.onNotifyMessageUnShow(context, message);
                JThirdPlatFormInterface.reportThirdSDKMsgActionResult(message.msgId, "", (byte) 8, 1060L, context);
                return true;
            }
            if (jPushMessageReceiver.isNeedShowNotification(context, message, getCurProcessName(context))) {
                return false;
            }
            Logger.dd(TAG, "need not show notication by user");
            jPushMessageReceiver.onNotifyMessageUnShow(context, message);
            JThirdPlatFormInterface.reportThirdSDKMsgActionResult(message.msgId, "", (byte) 8, 1061L, context);
            return true;
        } catch (Throwable th) {
            Logger.ww(TAG, "check display foreground failed:" + th.getMessage());
            return false;
        }
    }

    private static String getCurProcessName(Context context) {
        if (!TextUtils.isEmpty(curProcessName)) {
            return curProcessName;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String processName = Application.getProcessName();
                curProcessName = processName;
                if (!TextUtils.isEmpty(processName)) {
                    return curProcessName;
                }
            }
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                if (objInvoke instanceof String) {
                    String str = (String) objInvoke;
                    curProcessName = str;
                    if (!TextUtils.isEmpty(str)) {
                        return curProcessName;
                    }
                }
            } catch (Throwable unused) {
            }
            curProcessName = getCurProcessNameByCmd();
        } catch (Throwable th) {
            Logger.ww(TAG, "#unexcepted - getCurProcessName failed:" + th.getMessage());
        }
        Logger.d(TAG, "curProcessName:" + curProcessName);
        return curProcessName;
    }

    private static String getCurProcessNameByCmd() {
        FileInputStream fileInputStream;
        try {
            try {
                fileInputStream = new FileInputStream("/proc/self/cmdline");
                try {
                    byte[] bArr = new byte[256];
                    int i2 = 0;
                    while (true) {
                        int i3 = fileInputStream.read();
                        if (i3 <= 0 || i2 >= 256) {
                            break;
                        }
                        bArr[i2] = (byte) i3;
                        i2++;
                    }
                    if (i2 > 0) {
                        String str = new String(bArr, 0, i2, "UTF-8");
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused) {
                        }
                        return str;
                    }
                    fileInputStream.close();
                } catch (Throwable unused2) {
                    if (fileInputStream == null) {
                        return "";
                    }
                    fileInputStream.close();
                }
            } catch (Throwable unused3) {
                return "";
            }
        } catch (Throwable unused4) {
            fileInputStream = null;
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0189  */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x019c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ee  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x019c, please report this as an issue */
    private static Notification getNotification(Context context, Bundle bundle, RemoteMessage.Notification notification, int i2) {
        int iC;
        String str;
        String str2;
        String strOptString;
        int notificationImportance;
        String strOptString2;
        String strOptString3;
        int priority;
        int i3;
        String str3;
        int i4;
        String str4;
        String str5;
        Notification.Style notificationStyle;
        Notification.Builder ticker;
        Intent intent;
        String strHandleBigPicStyle;
        Bitmap bitmapDecodeFile;
        int i5;
        Bundle bundle2;
        String strOptString4 = "";
        if (context == null) {
            Logger.ww(TAG, "[getNotification] unexpected error, context is null");
            return null;
        }
        String title = notification.getTitle();
        String body = notification.getBody();
        String clickAction = notification.getClickAction();
        Logger.dd(TAG, "收到通知 title:" + String.valueOf(title) + ",content:" + String.valueOf(body) + ",clickAction:" + String.valueOf(clickAction));
        if (TextUtils.isEmpty(title)) {
            title = a.b(context);
        }
        String str6 = title;
        int i6 = 0;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            iC = (applicationInfo == null || (bundle2 = applicationInfo.metaData) == null) ? 0 : bundle2.getInt("com.google.firebase.messaging.default_notification_icon");
        } catch (Throwable th) {
            Logger.ww(TAG, "get fcm icon res error" + th);
        }
        if (iC == 0) {
            Logger.vv(TAG, "did not config fcm icon meta");
            if (a.c(context) != 0) {
                iC = a.c(context);
            }
        }
        int i7 = -1;
        try {
            String string = bundle.getString("JMessageExtra");
            Logger.d(TAG, "JMessageExtra content: " + string);
            JSONObject jSONObject = new JSONObject(string);
            strOptString2 = jSONObject.optString("n_sound");
            try {
                String strOptString5 = jSONObject.optString("n_category", "");
                try {
                    strOptString3 = jSONObject.optString("n_channel_id", "");
                    try {
                        priority = ImportanceV.getPriority(jSONObject);
                        try {
                            notificationImportance = ImportanceV.getNotificationImportance(jSONObject);
                            try {
                                int iOptInt = jSONObject.optInt("n_alert_type", -1);
                                try {
                                    int iOptInt2 = jSONObject.optInt("n_style", 0);
                                    String strOptString6 = jSONObject.optString("n_big_text", "");
                                    i5 = iOptInt;
                                    try {
                                        String strOptString7 = jSONObject.optString("n_big_pic_path", "");
                                        strOptString2 = strOptString2;
                                        try {
                                            String strOptString8 = jSONObject.optString("n_inbox", "");
                                            str2 = strOptString5;
                                            try {
                                                strOptString = jSONObject.optString("n_large_icon", "");
                                                try {
                                                    strOptString4 = jSONObject.optString("n_small_icon_uri", "");
                                                    notificationStyle = getNotificationStyle(context, iOptInt2, strOptString6, strOptString7, strOptString8);
                                                    i3 = i5;
                                                    i4 = notificationImportance;
                                                    str3 = strOptString2;
                                                    str4 = str2;
                                                    str5 = strOptString;
                                                } catch (Throwable unused) {
                                                    i7 = i5;
                                                    str = strOptString4;
                                                    strOptString4 = strOptString3;
                                                    i6 = priority;
                                                    strOptString2 = strOptString2;
                                                    strOptString3 = strOptString4;
                                                    strOptString4 = str;
                                                    priority = i6;
                                                    i3 = i7;
                                                    str3 = strOptString2;
                                                    i4 = notificationImportance;
                                                    str4 = str2;
                                                    str5 = strOptString;
                                                    notificationStyle = null;
                                                }
                                            } catch (Throwable unused2) {
                                                i7 = i5;
                                                str = "";
                                                strOptString = str;
                                                strOptString4 = strOptString3;
                                                i6 = priority;
                                                strOptString2 = strOptString2;
                                                strOptString3 = strOptString4;
                                                strOptString4 = str;
                                                priority = i6;
                                                i3 = i7;
                                                str3 = strOptString2;
                                                i4 = notificationImportance;
                                                str4 = str2;
                                                str5 = strOptString;
                                                notificationStyle = null;
                                                ticker = new Notification.Builder(context).setContentTitle(str6).setContentText(body).setTicker(body);
                                                if (!handleSmallIcon(context, strOptString4, ticker)) {
                                                    ticker.setSmallIcon(iC);
                                                }
                                                if (!TextUtils.isEmpty(str5)) {
                                                    strHandleBigPicStyle = handleBigPicStyle(context, str5);
                                                    if (!TextUtils.isEmpty(strHandleBigPicStyle)) {
                                                        Logger.d(TAG, "success download large icon, path: " + strHandleBigPicStyle);
                                                        bitmapDecodeFile = BitmapFactory.decodeFile(strHandleBigPicStyle);
                                                        if (bitmapDecodeFile != null) {
                                                            ticker.setLargeIcon(bitmapDecodeFile);
                                                        }
                                                    }
                                                }
                                                if (notificationStyle != null) {
                                                    ticker.setStyle(notificationStyle);
                                                }
                                                JThirdPlatFormInterface.setNotificationChannel(context, ticker, strOptString3, "", priority, i3, str3, i4);
                                                if (!TextUtils.isEmpty(str4)) {
                                                    ticker.setCategory(str4);
                                                }
                                                Notification notificationBuild = ticker.build();
                                                if (TextUtils.isEmpty(clickAction)) {
                                                    intent = new Intent(JPushInterface.ACTION_NOTIFICATION_OPENED);
                                                    intent.setClass(context, JNotifyActivity.class);
                                                    intent.putExtras(bundle);
                                                } else {
                                                    intent = new Intent(clickAction);
                                                    intent.setPackage(context.getPackageName());
                                                    intent.putExtras(bundle);
                                                }
                                                intent.setFlags(335544320);
                                                notificationBuild.contentIntent = PendingIntent.getActivity(context, i2, intent, 201326592);
                                                notificationBuild.flags |= 16;
                                                return notificationBuild;
                                            }
                                        } catch (Throwable unused3) {
                                            str2 = strOptString5;
                                            i7 = i5;
                                            str = "";
                                            strOptString = str;
                                            strOptString4 = strOptString3;
                                            i6 = priority;
                                            strOptString2 = strOptString2;
                                            strOptString3 = strOptString4;
                                            strOptString4 = str;
                                            priority = i6;
                                            i3 = i7;
                                            str3 = strOptString2;
                                            i4 = notificationImportance;
                                            str4 = str2;
                                            str5 = strOptString;
                                            notificationStyle = null;
                                            ticker = new Notification.Builder(context).setContentTitle(str6).setContentText(body).setTicker(body);
                                            if (!handleSmallIcon(context, strOptString4, ticker)) {
                                                ticker.setSmallIcon(iC);
                                            }
                                            if (!TextUtils.isEmpty(str5)) {
                                                strHandleBigPicStyle = handleBigPicStyle(context, str5);
                                                if (!TextUtils.isEmpty(strHandleBigPicStyle)) {
                                                    Logger.d(TAG, "success download large icon, path: " + strHandleBigPicStyle);
                                                    bitmapDecodeFile = BitmapFactory.decodeFile(strHandleBigPicStyle);
                                                    if (bitmapDecodeFile != null) {
                                                        ticker.setLargeIcon(bitmapDecodeFile);
                                                    }
                                                }
                                            }
                                            if (notificationStyle != null) {
                                                ticker.setStyle(notificationStyle);
                                            }
                                            JThirdPlatFormInterface.setNotificationChannel(context, ticker, strOptString3, "", priority, i3, str3, i4);
                                            if (!TextUtils.isEmpty(str4)) {
                                                ticker.setCategory(str4);
                                            }
                                            Notification notificationBuild2 = ticker.build();
                                            if (TextUtils.isEmpty(clickAction)) {
                                                intent = new Intent(clickAction);
                                                intent.setPackage(context.getPackageName());
                                                intent.putExtras(bundle);
                                            } else {
                                                intent = new Intent(JPushInterface.ACTION_NOTIFICATION_OPENED);
                                                intent.setClass(context, JNotifyActivity.class);
                                                intent.putExtras(bundle);
                                            }
                                            intent.setFlags(335544320);
                                            notificationBuild2.contentIntent = PendingIntent.getActivity(context, i2, intent, 201326592);
                                            notificationBuild2.flags |= 16;
                                            return notificationBuild2;
                                        }
                                    } catch (Throwable unused4) {
                                        strOptString2 = strOptString2;
                                        str2 = strOptString5;
                                        i7 = i5;
                                        str = "";
                                        strOptString = str;
                                        strOptString4 = strOptString3;
                                        i6 = priority;
                                        strOptString2 = strOptString2;
                                        strOptString3 = strOptString4;
                                        strOptString4 = str;
                                        priority = i6;
                                        i3 = i7;
                                        str3 = strOptString2;
                                        i4 = notificationImportance;
                                        str4 = str2;
                                        str5 = strOptString;
                                        notificationStyle = null;
                                        ticker = new Notification.Builder(context).setContentTitle(str6).setContentText(body).setTicker(body);
                                        if (!handleSmallIcon(context, strOptString4, ticker)) {
                                            ticker.setSmallIcon(iC);
                                        }
                                        if (!TextUtils.isEmpty(str5)) {
                                            strHandleBigPicStyle = handleBigPicStyle(context, str5);
                                            if (!TextUtils.isEmpty(strHandleBigPicStyle)) {
                                                Logger.d(TAG, "success download large icon, path: " + strHandleBigPicStyle);
                                                bitmapDecodeFile = BitmapFactory.decodeFile(strHandleBigPicStyle);
                                                if (bitmapDecodeFile != null) {
                                                    ticker.setLargeIcon(bitmapDecodeFile);
                                                }
                                            }
                                        }
                                        if (notificationStyle != null) {
                                            ticker.setStyle(notificationStyle);
                                        }
                                        JThirdPlatFormInterface.setNotificationChannel(context, ticker, strOptString3, "", priority, i3, str3, i4);
                                        if (!TextUtils.isEmpty(str4)) {
                                            ticker.setCategory(str4);
                                        }
                                        Notification notificationBuild3 = ticker.build();
                                        if (TextUtils.isEmpty(clickAction)) {
                                            intent = new Intent(clickAction);
                                            intent.setPackage(context.getPackageName());
                                            intent.putExtras(bundle);
                                        } else {
                                            intent = new Intent(JPushInterface.ACTION_NOTIFICATION_OPENED);
                                            intent.setClass(context, JNotifyActivity.class);
                                            intent.putExtras(bundle);
                                        }
                                        intent.setFlags(335544320);
                                        notificationBuild3.contentIntent = PendingIntent.getActivity(context, i2, intent, 201326592);
                                        notificationBuild3.flags |= 16;
                                        return notificationBuild3;
                                    }
                                } catch (Throwable unused5) {
                                    i5 = iOptInt;
                                }
                            } catch (Throwable unused6) {
                                strOptString2 = strOptString2;
                                str2 = strOptString5;
                            }
                        } catch (Throwable unused7) {
                            str2 = strOptString5;
                            str = "";
                            strOptString = str;
                            notificationImportance = 0;
                            strOptString4 = strOptString3;
                            i6 = priority;
                            strOptString3 = strOptString4;
                            strOptString4 = str;
                            priority = i6;
                            i3 = i7;
                            str3 = strOptString2;
                            i4 = notificationImportance;
                            str4 = str2;
                            str5 = strOptString;
                            notificationStyle = null;
                        }
                    } catch (Throwable unused8) {
                        str2 = strOptString5;
                        str = "";
                        strOptString = str;
                        notificationImportance = 0;
                        strOptString4 = strOptString3;
                    }
                } catch (Throwable unused9) {
                    str2 = strOptString5;
                    str = "";
                    strOptString = str;
                    notificationImportance = 0;
                    strOptString2 = strOptString2;
                    strOptString3 = strOptString4;
                    strOptString4 = str;
                    priority = i6;
                    i3 = i7;
                    str3 = strOptString2;
                    i4 = notificationImportance;
                    str4 = str2;
                    str5 = strOptString;
                    notificationStyle = null;
                    ticker = new Notification.Builder(context).setContentTitle(str6).setContentText(body).setTicker(body);
                    if (!handleSmallIcon(context, strOptString4, ticker)) {
                        ticker.setSmallIcon(iC);
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        strHandleBigPicStyle = handleBigPicStyle(context, str5);
                        if (!TextUtils.isEmpty(strHandleBigPicStyle)) {
                            Logger.d(TAG, "success download large icon, path: " + strHandleBigPicStyle);
                            bitmapDecodeFile = BitmapFactory.decodeFile(strHandleBigPicStyle);
                            if (bitmapDecodeFile != null) {
                                ticker.setLargeIcon(bitmapDecodeFile);
                            }
                        }
                    }
                    if (notificationStyle != null) {
                        ticker.setStyle(notificationStyle);
                    }
                    JThirdPlatFormInterface.setNotificationChannel(context, ticker, strOptString3, "", priority, i3, str3, i4);
                    if (!TextUtils.isEmpty(str4)) {
                        ticker.setCategory(str4);
                    }
                    Notification notificationBuild4 = ticker.build();
                    if (TextUtils.isEmpty(clickAction)) {
                        intent = new Intent(clickAction);
                        intent.setPackage(context.getPackageName());
                        intent.putExtras(bundle);
                    } else {
                        intent = new Intent(JPushInterface.ACTION_NOTIFICATION_OPENED);
                        intent.setClass(context, JNotifyActivity.class);
                        intent.putExtras(bundle);
                    }
                    intent.setFlags(335544320);
                    notificationBuild4.contentIntent = PendingIntent.getActivity(context, i2, intent, 201326592);
                    notificationBuild4.flags |= 16;
                    return notificationBuild4;
                }
            } catch (Throwable unused10) {
                str = "";
                str2 = str;
                strOptString = str2;
            }
        } catch (Throwable unused11) {
            str = "";
            str2 = str;
            strOptString = str2;
            notificationImportance = 0;
            strOptString2 = null;
        }
        ticker = new Notification.Builder(context).setContentTitle(str6).setContentText(body).setTicker(body);
        if (!handleSmallIcon(context, strOptString4, ticker)) {
            ticker.setSmallIcon(iC);
        }
        if (!TextUtils.isEmpty(str5)) {
            strHandleBigPicStyle = handleBigPicStyle(context, str5);
            if (!TextUtils.isEmpty(strHandleBigPicStyle)) {
                Logger.d(TAG, "success download large icon, path: " + strHandleBigPicStyle);
                bitmapDecodeFile = BitmapFactory.decodeFile(strHandleBigPicStyle);
                if (bitmapDecodeFile != null) {
                    ticker.setLargeIcon(bitmapDecodeFile);
                }
            }
        }
        if (notificationStyle != null) {
            ticker.setStyle(notificationStyle);
        }
        JThirdPlatFormInterface.setNotificationChannel(context, ticker, strOptString3, "", priority, i3, str3, i4);
        if (!TextUtils.isEmpty(str4)) {
            ticker.setCategory(str4);
        }
        Notification notificationBuild5 = ticker.build();
        if (TextUtils.isEmpty(clickAction)) {
            intent = new Intent(clickAction);
            intent.setPackage(context.getPackageName());
            intent.putExtras(bundle);
        } else {
            intent = new Intent(JPushInterface.ACTION_NOTIFICATION_OPENED);
            intent.setClass(context, JNotifyActivity.class);
            intent.putExtras(bundle);
        }
        intent.setFlags(335544320);
        notificationBuild5.contentIntent = PendingIntent.getActivity(context, i2, intent, 201326592);
        notificationBuild5.flags |= 16;
        return notificationBuild5;
    }

    private static Notification.Style getNotificationStyle(Context context, int i2, String str, String str2, String str3) {
        Logger.d(TAG, "[getNotificationStyle] style: " + i2 + ", bigText: " + str + ", inbox: " + str3 + ", bigPic: " + str2);
        if (i2 == 1 && !TextUtils.isEmpty(str)) {
            Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
            bigTextStyle.bigText(str);
            return bigTextStyle;
        }
        if (i2 == 2 && !TextUtils.isEmpty(str3)) {
            Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
            try {
                TreeMap treeMap = new TreeMap();
                JSONObject jSONObject = new JSONObject(str3);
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
                Logger.ee(TAG, "Set inbox style error: " + th.getMessage());
            }
            return inboxStyle;
        }
        if (i2 != 3 || TextUtils.isEmpty(str2)) {
            return null;
        }
        Logger.i(TAG, "Set notification BPS with picture path:" + str2 + ", messageId: " + messageId);
        try {
            String strHandleBigPicStyle = handleBigPicStyle(context, str2);
            if (TextUtils.isEmpty(strHandleBigPicStyle)) {
                return null;
            }
            Logger.d(TAG, "success download big picture, path: " + strHandleBigPicStyle);
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.bigPicture(BitmapFactory.decodeFile(strHandleBigPicStyle));
            return bigPictureStyle;
        } catch (OutOfMemoryError e) {
            Logger.ww(TAG, "Create bitmap failed caused by OutOfMemoryError.error:" + e);
            return null;
        } catch (Throwable th2) {
            Logger.ww(TAG, "Create big picture style failed. error:" + th2);
            return null;
        }
    }

    private static String handleBigPicStyle(Context context, String str) {
        if (context != null) {
            try {
                if (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) {
                    String strLoadBigPictureResource = loadBigPictureResource(context, str, messageId, MAX_PIC_SIZE);
                    if (!TextUtils.isEmpty(strLoadBigPictureResource)) {
                        return strLoadBigPictureResource;
                    }
                    Logger.ww(TAG, "Get network picture failed, show basic notification only.");
                } else {
                    String strA = b.a(context, str);
                    if (!TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    Logger.ww(TAG, "Get developer picture failed, show basic notification only.");
                }
            } catch (Throwable th) {
                Logger.w(TAG, "handle big picture failed, " + th.getMessage());
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleMessage(Bundle bundle) {
        bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 8);
        JThirdPlatFormInterface.sendActionByJCore(this, bundle, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleNotification(Context context, Bundle bundle, RemoteMessage.Notification notification) {
        try {
            String string = bundle.getString("JMessageExtra");
            JSONObject jSONObject = new JSONObject(string);
            String strOptString = jSONObject.optString("_jmsgid_");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            }
            String strOptString2 = jSONObject.optString("override_msg_id");
            if (!TextUtils.isEmpty(strOptString2)) {
                strOptString = strOptString2;
            }
            messageId = strOptString;
            if (checkDisplayForeGround(context, string)) {
                return;
            }
            int nofiticationID = JThirdPlatFormInterface.getNofiticationID(strOptString, 0);
            Notification notification2 = getNotification(context, bundle, notification, nofiticationID);
            if (notification2 != null) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.notify(nofiticationID, notification2);
                }
            } else {
                Logger.ww(TAG, "notify is null");
            }
            a.a(context, string, "", nofiticationID, JThirdPlatFormInterface.ACTION_NOTIFICATION_ARRIVED);
        } catch (Throwable th) {
            Logger.ww(TAG, "#unexcepted - action handleNotification error:" + th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0053, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0078, please report this as an issue */
    private static boolean handleSmallIcon(Context context, String str, Notification.Builder builder) {
        int identifier;
        Bitmap bitmapDecodeFile;
        String strLoadBigPictureResource = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                if (b.a(str)) {
                    strLoadBigPictureResource = loadBigPictureResource(context, str, messageId, MAX_PIC_SIZE);
                } else {
                    identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
                }
                if (!TextUtils.isEmpty(strLoadBigPictureResource)) {
                    Logger.d(TAG, "success download small icon, path: " + strLoadBigPictureResource);
                    bitmapDecodeFile = BitmapFactory.decodeFile(strLoadBigPictureResource);
                    if (bitmapDecodeFile != null) {
                        builder.setSmallIcon(Icon.createWithBitmap(bitmapDecodeFile));
                        return true;
                    }
                }
                if (identifier != 0) {
                    return false;
                }
                builder.setSmallIcon(identifier);
                Logger.d(TAG, "set small icon success by resId:" + identifier + ",resName:" + str);
                return true;
            }
            Logger.d(TAG, "[handleSmallIcon] smallIcon is empty");
        } catch (Throwable th) {
            Logger.d(TAG, "load small icon failed:" + th.getMessage());
        }
        identifier = 0;
        if (!TextUtils.isEmpty(strLoadBigPictureResource)) {
            Logger.d(TAG, "success download small icon, path: " + strLoadBigPictureResource);
            bitmapDecodeFile = BitmapFactory.decodeFile(strLoadBigPictureResource);
            if (bitmapDecodeFile != null) {
                builder.setSmallIcon(Icon.createWithBitmap(bitmapDecodeFile));
                return true;
            }
        }
        if (identifier != 0) {
            return false;
        }
        builder.setSmallIcon(identifier);
        Logger.d(TAG, "set small icon success by resId:" + identifier + ",resName:" + str);
        return true;
    }

    private static String loadBigPictureResource(Context context, String str, String str2, int i2) throws Throwable {
        if (!b.a(str)) {
            Logger.i(TAG, "The url is not a picture resources.");
            return "";
        }
        Logger.i(TAG, "The url is a picture resources.");
        String str3 = b.b(context, str2) + (str2 + b.b(str));
        Logger.i(TAG, "picture notification resource path: " + str3);
        byte[] bArrA = c.a(str, 3, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, 1, i2);
        return (bArrA == null || !b.a(str3, bArrA)) ? "" : str3;
    }

    public void onDeletedMessages() {
        Logger.dd(TAG, "onDeletedMessages is called");
        super.onDeletedMessages();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Logger.dd(TAG, "onMessageReceived is called:" + remoteMessage);
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        Map data = remoteMessage.getData();
        if (data == null || data.isEmpty()) {
            Logger.ww(TAG, "data is null");
            return;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : data.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (notification == null) {
            handleMessage(bundle);
            return;
        }
        try {
            Context applicationContext = getApplicationContext();
            if (applicationContext != null) {
                if (JCoreHelper.getJCoreSDKVersionInt() < 238 || JCoreHelper.getJPushSDKVersionInt() < 366) {
                    Logger.d(TAG, "handle fcm notification by Firebase-Messaging-Intent-Handle thread");
                    handleNotification(applicationContext, bundle, notification);
                } else {
                    JCoreHelper.majorExecutor(applicationContext, TAG, new FcmNotificationHelper(applicationContext, bundle, notification));
                }
            }
        } catch (Throwable th) {
            Logger.w(TAG, "[onMessageReceived] handleNotification failed:" + th.getMessage());
        }
    }

    public void onMessageSent(String str) {
        Logger.dd(TAG, "onMessageSent is called " + String.valueOf(str));
        super.onMessageSent(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewToken(String str) {
        Logger.ki(TAG, "onNewToken:" + str);
        a.d(JPushConstants.getAppContext(this), str);
    }

    public void onSendError(String str, Exception exc) {
        Logger.dd(TAG, "onSendError is called:" + exc);
        super.onSendError(str, exc);
    }
}
