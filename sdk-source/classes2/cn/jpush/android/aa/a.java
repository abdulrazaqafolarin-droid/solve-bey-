package cn.jpush.android.aa;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.g;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.c;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private Context a;
    private cn.jpush.android.aa.b b;

    /* JADX INFO: renamed from: cn.jpush.android.aa.a$a, reason: collision with other inner class name */
    public class C0027a extends g {
        private String b;

        public C0027a(String str) {
            this.b = str;
        }

        @Override // cn.jpush.android.ad.g
        public void a() {
            try {
                if (TextUtils.isEmpty(this.b)) {
                    Map<String, Integer> mapA = a.this.b.a();
                    if (mapA != null && mapA.size() > 0) {
                        Sp.set(a.this.a, Key.LastReportApiStatisticTime().set(Long.valueOf(System.currentTimeMillis())));
                        if (c.a(a.this.a, mapA)) {
                            a.this.b.b();
                        }
                    }
                } else {
                    a.this.b.a(this.b);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static class b {
        private static final a a = new a();
    }

    private a() {
    }

    public static final a a() {
        return b.a;
    }

    public void b() {
        long jLongValue = ((Long) Sp.get(this.a, Key.LastReportApiStatisticTime())).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - jLongValue);
        if (jLongValue == 0 || jAbs >= JConstants.DAY) {
            JCoreHelper.normalExecutor(this.a, null, new C0027a(""));
            return;
        }
        Logger.dd("JPushApiStatistics", "Less 24 hours since the last report so return. lastTime=" + jLongValue + " currentTime=" + jCurrentTimeMillis + " diffTime=" + jAbs);
    }

    public void a(Context context) {
        if (this.a == null || this.b == null) {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            this.b = new cn.jpush.android.aa.b(applicationContext);
        }
    }

    public void a(Context context, String str) {
        String str2;
        a(context);
        str.hashCode();
        switch (str) {
            case "clear_all_notify":
                str2 = "JPushInterface#clearAllNotifications";
                break;
            case "set_mobile":
                str2 = "JPushInterface#setMobileNumber";
                break;
            case "clear_by_id":
                str2 = "JPushInterface#clearNotificationById";
                break;
            case "is_enable":
                str2 = "JPushInterface#isNotificationEnabled";
                break;
            case "clear_local_notify":
                str2 = "JPushInterface#clearLocalNotifications";
                break;
            case "geo_interval":
                str2 = "JPushInterface#setGeofenceInterval";
                break;
            case "add_local_notify":
                str2 = "JPushInterface#addLocalNotification";
                break;
            case "geo_fence_max_num":
                str2 = "JPushInterface#setMaxGeofenceNumber";
                break;
            case "delete_geo_fence":
                str2 = "JPushInterface#deleteGeofence";
                break;
            case "go_settings":
                str2 = "JPushInterface#goToAppNotificationSettings";
                break;
            case "rm_local_notify":
                str2 = "JPushInterface#removeLocalNotification";
                break;
            case "on_check":
                str2 = "JPushMessageReceiver#onNotificationSettingsCheck";
                break;
            default:
                str2 = "";
                break;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Logger.d("JPushApiStatistics", "  statistic api =" + str2);
        JCoreHelper.normalExecutor(this.a, null, new C0027a(str2));
    }
}
