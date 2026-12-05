package cn.jpush.android.x;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {

    /* JADX INFO: renamed from: cn.jpush.android.x.a$a, reason: collision with other inner class name */
    public static class C0036a {
        public String a;
        public CharSequence b;
        public int c;
        public int d;
        public boolean e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f418g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Uri f419h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f420i;

        public C0036a(String str, CharSequence charSequence, int i2, int i3, String str2, int i4) {
            this.a = str;
            this.b = charSequence;
            this.c = i2;
            this.f = i3;
            this.f418g = str2;
            this.d = i4;
            this.e = -1 != i4;
        }
    }

    public static int a(int i2) {
        if (i2 == -2) {
            return 1;
        }
        if (i2 != -1) {
            return (i2 == 1 || i2 == 2) ? 4 : 3;
        }
        return 2;
    }

    public static int b(int i2) {
        if (i2 == 0 || i2 == 1) {
            return -2;
        }
        if (i2 != 2) {
            return (i2 == 4 || i2 == 5) ? 1 : 0;
        }
        return -1;
    }

    private static String a(Context context, int i2) {
        String str;
        boolean zContains;
        String str2;
        if (i2 == -2) {
            str = "MIN";
        } else if (i2 != -1) {
            str = (i2 == 1 || i2 == 2) ? "HIGH" : "DEFAULT";
        } else {
            str = "LOW";
        }
        String string = "";
        try {
            String str3 = "jg_channel_name_p_" + str.toLowerCase();
            int identifier = context.getResources().getIdentifier(str3, "string", context.getPackageName());
            if (identifier != 0) {
                string = context.getResources().getString(identifier);
                str2 = "found " + string + " from resource by name:" + str3;
            } else {
                str2 = "not found string value from resource by name:" + str3;
            }
            Logger.dd("ChannelHelper", str2);
        } catch (Throwable th) {
            Logger.ww("ChannelHelper", "get resource channel ID failed:" + th.getMessage());
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            zContains = Locale.getDefault().getLanguage().contains("zh");
        } catch (Throwable th2) {
            Logger.ww("ChannelHelper", "get language failed:" + th2.getMessage());
            zContains = true;
        }
        if (i2 == -2 || i2 == -1) {
            return zContains ? "不重要" : "LOW";
        }
        if (i2 == 1 || i2 == 2) {
            return zContains ? "重要" : "HIGH";
        }
        return zContains ? "普通" : "NORMAL";
    }

    private static NotificationChannel b(Context context, C0036a c0036a) {
        if (c0036a == null) {
            return null;
        }
        try {
            String str = c0036a.a;
            if (!TextUtils.isEmpty(str)) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
                if (notificationChannel != null) {
                    if (c0036a.e) {
                        int iA = a(c0036a.c);
                        notificationChannel.setImportance(iA);
                        Logger.dd("ChannelHelper", "channel has created: " + str + ",set importance:" + iA);
                    }
                    Logger.dd("ChannelHelper", "channel has created: " + str);
                    return notificationChannel;
                }
                Logger.dd("ChannelHelper", "not found channed id from user set,will use sdk default channel ID");
            }
        } catch (Throwable th) {
            Logger.e("ChannelHelper", "config channelID error,will use sdk default channel ID:" + th);
        }
        return null;
    }

    private static String a(Context context, int i2, int i3) {
        int iA = a(i2);
        String str = "JPush_" + iA + "_" + i3;
        String strA = a(context, i2);
        Logger.d("ChannelHelper", "channelId:" + str + ",channelName:" + strA + ",importance:" + iA);
        return a(context, str, strA, iA, i3, null, false) ? str : "";
    }

    private static String a(C0036a c0036a) {
        String str = "JPush_" + c0036a.d + "_" + c0036a.f;
        if (c0036a.f419h == null) {
            return str;
        }
        return str + "_" + c0036a.f418g;
    }

    public static void a(Context context) {
        a(context, -1, 0);
        a(context, 0, 7);
    }

    public static void a(Context context, Notification.Builder builder, String str, CharSequence charSequence, int i2, int i3, String str2, int i4) {
        C0036a c0036a = new C0036a(str, charSequence, i2, i3, str2, i4);
        a(context, c0036a);
        b.a(context, builder, c0036a);
    }

    public static void a(Context context, Notification notification, String str, CharSequence charSequence, int i2, int i3, String str2, int i4) {
        C0036a c0036a = new C0036a(str, charSequence, i2, i3, str2, i4);
        a(context, c0036a);
        b.a(notification, c0036a);
    }

    public static void a(Context context, C0036a c0036a) {
        if (b.c(context)) {
            Logger.d("ChannelHelper", "in silence push time,change defaults to 0");
            c0036a.a = "";
            c0036a.f = 0;
            c0036a.f418g = null;
        } else {
            NotificationChannel notificationChannelB = b(context, c0036a);
            if (notificationChannelB != null) {
                c0036a.a = notificationChannelB.getId();
                c0036a.b = notificationChannelB.getName();
                int importance = notificationChannelB.getImportance();
                c0036a.d = importance;
                c0036a.c = b(importance);
                Uri sound = notificationChannelB.getSound();
                c0036a.f419h = sound;
                if (sound != null) {
                    c0036a.f418g = sound.getPath();
                }
                c0036a.f420i = true;
                return;
            }
        }
        int i2 = c0036a.c;
        if (i2 == -2 || i2 == -1) {
            c0036a.f = 0;
            c0036a.f418g = null;
        } else if (i2 >= 0 && c0036a.f == 0 && TextUtils.isEmpty(c0036a.f418g)) {
            c0036a.c = -1;
        }
        c0036a.f &= 7;
        if (c0036a.c == 2) {
            c0036a.c = 1;
        }
        int iA = a(c0036a.c);
        c0036a.d = iA;
        c0036a.c = b(iA);
        Uri uriA = b.a(context, c0036a.f418g);
        c0036a.f419h = uriA;
        if (uriA != null) {
            c0036a.f &= -2;
        } else {
            c0036a.f418g = null;
        }
        if (TextUtils.isEmpty(c0036a.a)) {
            c0036a.a = a(c0036a);
            NotificationChannel notificationChannelB2 = b(context, c0036a);
            if (notificationChannelB2 != null) {
                c0036a.a = notificationChannelB2.getId();
                c0036a.b = notificationChannelB2.getName();
                c0036a.f420i = true;
                return;
            }
        }
        if (TextUtils.isEmpty(c0036a.b)) {
            c0036a.b = ("KG_channel_normal".equals(c0036a.a) && "com.tencent.karaoke".equals(context.getPackageName())) ? "普通_K歌" : a(context, c0036a.c);
        }
        Logger.d("ChannelHelper", "create channelId:" + c0036a.a + ",channelName:" + ((Object) c0036a.b) + ",soundUri:" + c0036a.f419h + ",importance:" + c0036a.d + ", hasImportance:" + c0036a.e);
        c0036a.f420i = a(context, c0036a.a, c0036a.b, c0036a.d, c0036a.f, c0036a.f419h, c0036a.e);
    }

    private static boolean a(Context context, String str, CharSequence charSequence, int i2, int i3, Uri uri, boolean z) {
        if (context.getApplicationInfo().targetSdkVersion < 26) {
            Logger.d("ChannelHelper", "sdkversion < 26, no need use notificationChannel!");
            return false;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                Logger.ee("ChannelHelper", "NotificationManager is null!");
                return false;
            }
            Logger.dd("ChannelHelper", "prepare NotificationChannel, channelId=" + str + "");
            try {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
                if (notificationChannel != null) {
                    notificationChannel.setName(charSequence);
                    if (z) {
                        notificationChannel.setImportance(i2);
                        Logger.dd("ChannelHelper", "prepare NotificationChannel, channelId: " + str + "set importance:" + i2);
                    }
                    notificationManager.createNotificationChannel(notificationChannel);
                    return true;
                }
                NotificationChannel notificationChannel2 = new NotificationChannel(str, charSequence, i2);
                try {
                    if (Build.VERSION.SDK_INT < 28 || notificationManager.getNotificationChannelGroup("JIGUANG_CHANNEL_GROUP") == null) {
                        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("JIGUANG_CHANNEL_GROUP", cn.jpush.android.ad.b.b(context)));
                    }
                    notificationChannel2.setGroup("JIGUANG_CHANNEL_GROUP");
                } catch (Throwable th) {
                    Logger.ww("ChannelHelper", "config channel group failed:" + th.getMessage());
                }
                try {
                    notificationChannel2.enableLights((i3 & 4) != 0);
                } catch (Throwable th2) {
                    Logger.ww("ChannelHelper", "enableLights fail:" + th2);
                }
                try {
                    notificationChannel2.enableVibration((i3 & 2) != 0);
                } catch (Throwable th3) {
                    Logger.ww("ChannelHelper", "enableVibration fail:" + th3);
                }
                try {
                    if (uri != null) {
                        notificationChannel2.setSound(uri, null);
                    } else if ((i3 & 1) == 0) {
                        notificationChannel2.setSound(null, null);
                    }
                } catch (Throwable th4) {
                    Logger.ww("ChannelHelper", "setSound fail:" + th4);
                }
                notificationManager.createNotificationChannel(notificationChannel2);
                return true;
            } catch (Throwable th5) {
                Logger.w("ChannelHelper", "check channelID failed:" + th5.getMessage());
            }
            Logger.ee("ChannelHelper", "new NotificationChannel fail:" + th);
            return false;
        } catch (Throwable th6) {
            Logger.ee("ChannelHelper", "new NotificationChannel fail:" + th6);
            return false;
        }
    }
}
