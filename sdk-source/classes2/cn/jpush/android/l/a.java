package cn.jpush.android.l;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.ac.e;
import cn.jpush.android.ad.h;
import cn.jpush.android.ad.n;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.d.d;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushAction;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.local.JPushResponse;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.service.JPushMessageReceiver;
import cn.jpush.android.service.SchedulerReceiver;
import cn.jpush.android.ui.c;
import cn.jpush.android.ups.UPSPushHelper;
import cn.jpush.android.x.b;
import cn.jpush.android.x.f;
import com.adjust.sdk.Constants;
import com.applovin.sdk.AppLovinEventTypes;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends JPushAction {
    private static boolean e = false;
    private static int f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f371g = 1001;
    private Boolean a;
    private Boolean b;
    private Context c;
    private cn.jpush.android.s.a d = new cn.jpush.android.s.a();

    /* JADX INFO: renamed from: cn.jpush.android.l.a$a, reason: collision with other inner class name */
    public static class C0031a {
        public static int a() {
            return 1;
        }

        public static int b() {
            return cn.jpush.android.m.a.a != JPushConstants.SDK_VERSION_CODE ? 2 : 0;
        }
    }

    private static JSONObject a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteBuffer.array());
            byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            Logger.d("JPushActionImpl", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e2) {
            Logger.w("JPushActionImpl", "parseBundle2Json exception:" + e2.getMessage());
            return null;
        }
    }

    private static void b(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setSilenceTime] bundle is bull");
            return;
        }
        String string = bundle.getString("time");
        Logger.dd("JPushActionImpl", "action:setSilenceTime pushTime:" + string);
        cn.jpush.android.cache.a.c(context, string);
    }

    private void c(Context context) {
        Logger.d("JPushActionImpl", "serviceInit...");
        try {
            if (this.b != null) {
                return;
            }
            this.b = Boolean.TRUE;
            n.b(context);
            b.a(context, 0, true);
            h.a().a(context);
            d(context);
            Logger.d("JPushActionImpl", "google:true");
        } catch (Throwable unused) {
        }
    }

    private void d(Context context) {
        try {
            Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("update", Context.class).invoke(null, context);
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object beforLogin(Context context, String str, int i2, String str2) {
        String str3;
        b(context);
        if (context == null) {
            str3 = "context was null";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                if ("platformtype".equals(str2)) {
                    if (i2 >= 16) {
                        return Byte.valueOf(e.a().d(context));
                    }
                } else if ("platformregid".equals(str2)) {
                    return e.a().b(context);
                }
                return null;
            }
            str3 = " filed name was empty";
        }
        Logger.e("JPushActionImpl", str3);
        return null;
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object getDataByCmd(Context context, int i2) {
        int iB;
        if (30003 == i2) {
            iB = 2;
        } else if (30004 == i2) {
            iB = C0031a.a();
        } else {
            if (30005 != i2) {
                return null;
            }
            iB = C0031a.b();
        }
        return Integer.valueOf(iB);
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPopWinActivity(Context context) {
        return new cn.jpush.android.ui.b();
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPushActivity(Context context) {
        return new c();
    }

    @Override // cn.jpush.android.local.JPushAction
    public String getSdkVersion(String str) {
        return cn.jpush.android.m.a.b;
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object handleAction(Context context, String str, Object obj) {
        d dVarB;
        String str2;
        int i2;
        Logger.d("JPushActionImpl", "handleAction:" + str);
        try {
            if (!b(context)) {
                Logger.ke("JPushActionImpl", "check config failed, will drop current action:" + str);
                return null;
            }
            Context context2 = context == null ? this.c : context;
            if (TextUtils.isEmpty(str)) {
                Logger.w("JPushActionImpl", "action is empty");
                return null;
            }
            cn.jpush.android.aa.a.a().a(context2, str);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (str.equals("init")) {
                c(context2);
            } else if (str.equals("resume")) {
                if (cn.jpush.android.cache.a.b(context2, 0)) {
                    b.a(context2, 2006, 1, "set failed");
                    return null;
                }
                cn.jpush.android.cache.a.a(context2, 0);
                JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 1, null, null, new Object[0]);
            } else if (str.equals("stop")) {
                if (cn.jpush.android.cache.a.b(context2, 0)) {
                    b.a(context2, 2007, 1, "set failed");
                    return null;
                }
                Logger.dd("JPushActionImpl", "The service is stopped, it will give up all the actions until you call resumePush method to resume the service");
                b.a(context2, 2007, 0, "set success");
                cn.jpush.android.cache.a.a(context2, 1);
                JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
            } else if (str.equals("send_exception_stats")) {
                JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 106, null, bundle, new Object[0]);
            } else if (str.equals("clear_all_notify")) {
                b.a(context2);
            } else if (str.equals("disable_push")) {
                cn.jpush.android.cache.a.c(context2, false);
            } else if (str.equals("geo_interval")) {
                if (bundle != null) {
                    long j2 = bundle.getLong("interval", -1L);
                    if (j2 != -1) {
                        cn.jpush.android.b.d.a().a(j2);
                    }
                }
            } else if (str.equals("max_num")) {
                a(context2, bundle);
            } else if (str.equals("set_mobile")) {
                cn.jpush.android.helper.d.a().a(context2, bundle);
            } else if (str.equals("pushtime")) {
                c(context2, bundle);
            } else if (str.equals("silenceTime")) {
                b(context2, bundle);
            } else if (str.equals("geo_fence_max_num")) {
                if (bundle != null && (i2 = bundle.getInt("num", -1)) > 0) {
                    cn.jpush.android.b.d.a().a(i2);
                }
            } else if (str.equals("enable_lbs")) {
                if (bundle != null) {
                    boolean z = bundle.getBoolean("enable", true);
                    cn.jpush.android.cache.a.e(context2, z);
                    if (z) {
                        Logger.dd("JPushActionImpl", "lbs is enabled");
                        cn.jpush.android.b.d.a().b();
                    } else {
                        Logger.dd("JPushActionImpl", "lbs is disabled,stop geo");
                        cn.jpush.android.b.d.a().c();
                    }
                }
            } else if (str.equals("enable_notification_callback")) {
                if (bundle != null) {
                    cn.jpush.android.cache.a.h(context2, bundle.getBoolean("enable", false));
                }
            } else if (str.equals("enable_smart_push") || str.equals("enable_link_push") || str.equals("enable_data_insights") || str.equals("enable_geo_push")) {
                if (bundle != null) {
                    a(context2, bundle, str);
                }
            } else if (str.equals("third_enable")) {
                if (bundle != null) {
                    boolean z2 = bundle.getBoolean("enable", true);
                    boolean zA = cn.jpush.android.m.a.a();
                    if (context2.getPackageName().equals(cn.jpush.android.ad.b.d(context2))) {
                        str2 = "third enable:" + z2;
                    } else {
                        str2 = "third enable:" + z2 + ",last :" + zA;
                    }
                    Logger.dd("JPushActionImpl", str2);
                    try {
                        JPushConstants.THIRD_ENABLE = z2;
                    } catch (Throwable unused) {
                    }
                    if (z2) {
                        e.a().b(context2, str, bundle);
                    } else {
                        e.a().a(context2, str, bundle);
                    }
                }
            } else if (str.equals("delete_geo_fence")) {
                if (bundle != null) {
                    String string = bundle.getString(TtmlNode.ATTR_ID);
                    if (!TextUtils.isEmpty(string)) {
                        cn.jpush.android.b.d.a().a(string);
                    }
                }
            } else if (str.equals("set_badge")) {
                if (bundle != null) {
                    int i3 = bundle.getInt("num");
                    Sp.set(context2, Key.BadgeCurNum().set(Integer.valueOf(i3)));
                    b.a(context2, (Notification) null, i3, i3);
                }
            } else if (str.equals(JThirdPlatFormInterface.KEY_MSG)) {
                if (obj instanceof JPushResponse) {
                    a(context2, (JPushResponse) obj);
                }
            } else if (str.equals("msg_time_out")) {
                if (bundle != null) {
                    a(context2, bundle.getInt("cmd", -1), bundle.getLong("rid", -1L));
                }
            } else if (str.equals("tagalis")) {
                cn.jpush.android.ab.b.a(context2, bundle);
            } else if (str.equals("add_local_notify")) {
                if (bundle != null) {
                    cn.jpush.android.v.a.a(context2).a(context2, (JPushLocalNotification) bundle.getSerializable("local_notify"));
                }
            } else if (str.equals("rm_local_notify")) {
                if (bundle != null) {
                    cn.jpush.android.v.a.a(context2).a(context2, bundle.getLong("local_notify_ID"));
                }
            } else if (str.equals("clear_local_notify")) {
                cn.jpush.android.v.a.a(context2).b(context2);
            } else if (!str.equals("show_local_notify")) {
                if (str.equals("set_custom_notify")) {
                    if (bundle != null) {
                        int i4 = bundle.getInt("buidler_id", -1);
                        String string2 = bundle.getString("buidler_string");
                        Logger.d("JPushActionImpl", "builderId:" + i4 + ",buildString:" + string2);
                        if (i4 >= 0 && !TextUtils.isEmpty(string2)) {
                            cn.jpush.android.cache.a.a(context2, i4 + "", string2);
                        }
                    }
                } else if ("third_push_upload_regid".equals(str)) {
                    if (bundle != null) {
                        e.a().c(context2, bundle);
                    }
                } else if (JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING.equals(str)) {
                    String string3 = bundle.getString("appId");
                    String string4 = bundle.getString("senderId");
                    String string5 = bundle.getString("JMessageExtra");
                    byte b = bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM);
                    Logger.d("JPushActionImpl", "appId:" + string3 + ",senderId:" + string4 + ",JMessageExtra:" + string5 + ", romType: " + ((int) b));
                    if (TextUtils.isEmpty(string5)) {
                        return null;
                    }
                    if (TextUtils.isEmpty(string3)) {
                        string3 = context2.getPackageName();
                    }
                    cn.jpush.android.d.b.a(context2, 2, string5, string3, TextUtils.isEmpty(string4) ? JCoreHelper.getAppKey(context2) : string4, 0L, b);
                } else if ("change_foreground".equals(str)) {
                    if (bundle != null) {
                        boolean z3 = bundle.getBoolean(DownloadService.KEY_FOREGROUND);
                        if (JPushConstants.isForeGround == -1 && z3) {
                            Logger.d("JPushActionImpl", "first in foreground");
                            cn.jpush.android.b.d.a().b();
                        }
                        JPushConstants.isForeGround = !z3 ? 1 : 0;
                        Logger.d("JPushActionImpl", "change foregroud:" + JPushConstants.isForeGround);
                        if (z3) {
                            b.a(context2, 1, false);
                        }
                    }
                } else if (str.equals("check_stop")) {
                    boolean zE = cn.jpush.android.cache.a.e(context2);
                    b.a(context2, 2003, zE ? 1 : 0, zE ? "stopped" : "not stop");
                } else if (str.equals("get_connection")) {
                    boolean zIsTcpConnected = JPushConstants.isTcpConnected();
                    b.a(context2, 2004, !zIsTcpConnected ? 1 : 0, zIsTcpConnected ? "connected" : "not connect");
                } else if (str.equals("get_rid")) {
                    b.a(context2, 2005, 0, JCoreHelper.getRegistrationID(context2));
                } else if (str.equals("synce_platform")) {
                    e.a().a(context2, bundle);
                } else if ("jcore_on_event".equals(str)) {
                    if (bundle != null) {
                        try {
                            int i5 = bundle.getInt("type");
                            int i6 = bundle.getInt(JThirdPlatFormInterface.KEY_CODE);
                            String string6 = bundle.getString(JThirdPlatFormInterface.KEY_MSG);
                            Logger.d("JPushActionImpl", "eventType:" + i5 + ",code:" + i6 + ",msg:" + string6);
                            if (i5 == -1 || i5 == 0 || i5 == 1 || i5 == 2000 || i5 == 2001 || i5 == 2002) {
                                if (i5 == 2000 || i5 == 2001 || i5 == 0 || i5 == 2002) {
                                    if (i5 == 2000) {
                                        Sp.set(context2, Key.UPSRegister().set(Boolean.FALSE));
                                        UPSPushHelper.upsCallBack(context2, 0, "ups.unregister", i6, string6);
                                        return null;
                                    }
                                    Sp.set(context2, Key.UPSRegister().set(Boolean.TRUE));
                                    if ((i6 != 1 && i5 == 2001) || i5 == 2002) {
                                        UPSPushHelper.upsCallBack(context2, 0, "ups.register", i6, string6);
                                        return null;
                                    }
                                    if (i5 == 0) {
                                        UPSPushHelper.upsCallBack(context2, 0, "ups.register", i6, string6);
                                    }
                                }
                                b.a(context2, i5, i6, string6);
                                if (i5 == 1) {
                                    JPushConstants.setTcpConnected(true);
                                    a(context2);
                                    e.a().c(context2);
                                    cn.jpush.android.b.d.a().d();
                                    cn.jpush.android.aa.a.a().b();
                                    cn.jpush.android.ab.c.a().a(context2);
                                } else if (i5 == -1) {
                                    JPushConstants.setTcpConnected(false);
                                    cn.jpush.android.b.d.a().e();
                                }
                            } else if (i5 == 19) {
                                cn.jpush.android.v.a.a(context2).d(context2);
                            } else if (i5 == 35) {
                                b.a(context2, 2009, 0, "");
                            } else if (i5 == 2011) {
                                b.a(context2, i5, i6, string6, (Bundle) null);
                            }
                        } catch (Throwable th) {
                            Logger.w("JPushActionImpl", "onEvent failed:" + th.getMessage());
                        }
                    }
                } else if (!"handle_msg".equals(str)) {
                    if ("third_init".equals(str)) {
                        e.a().a(context2, bundle, str);
                    } else if ("third_resume".equals(str)) {
                        e.a().a(context2, str);
                    } else if ("third_stop".equals(str)) {
                        e.a().c(context2, str);
                    } else if ("third_all_notify".equals(str)) {
                        e.a().b(context2, str);
                    } else if ("clear_by_id".equals(str)) {
                        if (bundle != null) {
                            e.a().a(context2, bundle.getInt(TtmlNode.ATTR_ID), str);
                        }
                    } else if ("third_action".equals(str)) {
                        if (bundle != null) {
                            e.a().a(context2, bundle.getString("third_key_action"), bundle, str);
                        }
                    } else if ("set_third_token".equals(str)) {
                        if (bundle != null) {
                            e.a().b(context2, bundle.getString("third_token"), str);
                        }
                    } else if ("dy_register".equals(str)) {
                        e.a().a(context2, bundle.getString("dev_key"), str);
                    } else if ("third_unbind".equals(str)) {
                        e.a().b(context2, bundle);
                    } else if ("sync_fragment_life".equals(str)) {
                        if (bundle != null) {
                            String string7 = bundle.getString("activity_name");
                            boolean z4 = bundle.getBoolean("state");
                            try {
                                Activity activityA = cn.jpush.android.s.a.a(context2);
                                String canonicalName = activityA != null ? activityA.getClass().getCanonicalName() : "";
                                if (z4) {
                                    cn.jpush.android.o.a.a().a(context2, true, canonicalName + "&" + string7);
                                } else {
                                    cn.jpush.android.o.a.a().a(context2, canonicalName);
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    } else if (SchedulerReceiver.DELAY_NOTIFY.equals(str)) {
                        cn.jpush.android.x.e.a().a(context2, null);
                    } else if ("ups.turnOn".equals(str)) {
                        if (bundle != null) {
                            int i7 = bundle.getInt(UPSPushHelper.KEY_RID);
                            if (cn.jpush.android.cache.a.b(context2, 1)) {
                                UPSPushHelper.upsCallBack(context2, i7, "ups.turnOn", 1, JCoreHelper.getRegistrationID(context2));
                                return null;
                            }
                            UPSPushHelper.upsCallBack(context2, i7, "ups.turnOn", 0, JCoreHelper.getRegistrationID(context2));
                        }
                        cn.jpush.android.cache.a.a(context2, true);
                        JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 1, null, null, new Object[0]);
                    } else if (!"ups.unregister".equals(str)) {
                        if ("ups.turnOff".equals(str)) {
                            if (bundle != null) {
                                int i8 = bundle.getInt(UPSPushHelper.KEY_RID);
                                if (cn.jpush.android.cache.a.b(context2, 1)) {
                                    UPSPushHelper.upsCallBack(context2, i8, "ups.turnOff", 1, JCoreHelper.getRegistrationID(context2));
                                    return null;
                                }
                                UPSPushHelper.upsCallBack(context2, i8, "ups.turnOff", 0, JCoreHelper.getRegistrationID(context2));
                            }
                            cn.jpush.android.cache.a.a(context2, false);
                            JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
                        } else if ("handle_cache_message".equals(str)) {
                            cn.jpush.android.q.a.a().a(context2);
                        } else if ("sync_target".equals(str)) {
                            if (bundle != null) {
                                cn.jpush.android.q.a.a().b(context2, bundle.getString("targert"));
                            }
                        } else {
                            if (!"sync_view_show_success".equals(str)) {
                                if ("handle_notify_inapp_message".equals(str) && bundle != null) {
                                    String string8 = bundle.getString(AppLovinEventTypes.USER_VIEWED_CONTENT);
                                    if (!TextUtils.isEmpty(string8) && (dVarB = d.b(string8)) != null) {
                                        cn.jpush.android.q.a.a().a(context2, dVarB);
                                    }
                                }
                                return null;
                            }
                            if (bundle != null) {
                                cn.jpush.android.q.a.a().a(context2, bundle.getBoolean("result"));
                            }
                        }
                    }
                }
            } else if (cn.jpush.android.cache.a.e(context2)) {
                Logger.dd("JPushActionImpl", "push has stoped");
            } else if (bundle != null) {
                String string9 = bundle.getString("local_notify_msg");
                if (TextUtils.isEmpty(string9)) {
                    Logger.d("JPushActionImpl", "local message is empty");
                } else {
                    d dVarA = d.a(string9, context2.getPackageName(), JCoreHelper.getAppKey(context2), 0L);
                    if (dVarA != null) {
                        dVarA.a(context2);
                        b.a(context2, dVarA);
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.e("JPushActionImpl", "handleAction failed:" + th2.getMessage());
        }
        return null;
    }

    @Override // cn.jpush.android.local.JPushAction
    public void handleNotificationIntent(Context context, Intent intent) {
        if (b.a(context, intent)) {
            d dVarB = b.b(context, intent);
            Logger.i("JPushActionImpl", "handleNotificationIntent:" + dVarB);
            if (dVarB == null) {
                h.a().a(context, intent);
                Logger.i("JPushActionImpl", "handleNotificationIntent handleOpenClick");
            } else if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
                h.a().a(context, dVarB, intent);
            } else {
                b.a(context, intent.getAction(), dVarB, intent);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // cn.jpush.android.local.JPushAction
    public void onActivityLifeCallback(Activity activity, String str) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -1897185151:
                    if (!str.equals("started")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case -1884319283:
                    if (!str.equals("stopped")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -995321554:
                    if (!str.equals("paused")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 1097547223:
                    if (!str.equals("resumed")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 1986762265:
                    if (!str.equals("destroyed")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                cn.jpush.android.ad.a.a(activity);
                this.d.b(activity);
                return;
            }
            if (b == 1) {
                cn.jpush.android.ad.a.b(activity);
                this.d.c(activity);
                return;
            }
            if (b == 2) {
                cn.jpush.android.ad.a.c(activity);
                this.d.d(activity);
            } else if (b == 3) {
                cn.jpush.android.ad.a.d(activity);
                this.d.e(activity);
            } else {
                if (b != 4) {
                    return;
                }
                cn.jpush.android.ad.a.e(activity);
                this.d.f(activity);
            }
        } catch (Throwable th) {
            Logger.w("JPushActionImpl", "onActivityLifeCallback failed. " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_CLICK);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageShow(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_SHOW);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onJPushMessageReceive(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        cn.jpush.android.helper.a.a().a(context, jPushMessageReceiver, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMessage(Context context, CustomMessage customMessage) {
        cn.jpush.android.helper.a.a(context, customMessage);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMultiAction(Context context, Intent intent) {
        cn.jpush.android.helper.a.b(context, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_RECEIVED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_OPENED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onTagAliasResponse(Context context, long j2, int i2, Intent intent) {
        cn.jpush.android.ab.d.a().a(context.getApplicationContext(), j2, i2, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void setAliasAndTags(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        cn.jpush.android.ab.b.a(context, str, set, callBackParams);
    }

    public static void a(Context context) {
        if (e) {
            return;
        }
        e = true;
        int i2 = JPushConstants.SDK_VERSION_CODE;
        int iA = C0031a.a();
        int iB = C0031a.b();
        Logger.d("JPushActionImpl", "custom:" + iA + ",dynamic:" + iB);
        cn.jpush.android.x.e.a().a(context, null);
        JCoreHelper.reportSdkType(context, Constants.PUSH, iA, iB, cn.jpush.android.m.a.a);
        if (JPushConstants.canGetLbsInBackGround(context)) {
            cn.jpush.android.b.d.a().b();
        }
        cn.jpush.android.p.b.a().a(context);
        cn.jpush.android.ab.a.a(context);
    }

    private boolean b(Context context) {
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            Logger.ww("JPushActionImpl", "context is null");
            return false;
        }
        this.c = context.getApplicationContext();
        Boolean boolValueOf = Boolean.valueOf(cn.jpush.android.ad.b.h(context));
        this.a = boolValueOf;
        return boolValueOf.booleanValue();
    }

    private static void c(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setPushTime] bundle is bull");
            return;
        }
        cn.jpush.android.cache.a.c(context, true);
        String string = bundle.getString("time");
        if (!Pattern.compile("([0-6]{0,7})_((([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3]))|(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])-)+(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])))").matcher(string).matches()) {
            Logger.ee("JPushActionImpl", "Invalid time format - " + string);
            return;
        }
        String strH = cn.jpush.android.cache.a.h(context);
        if (string.equals(strH)) {
            Logger.dd("JPushActionImpl", "Already SetPushTime, give up - " + strH);
            return;
        }
        Logger.dd("JPushActionImpl", "action:setPushTime pushTime:" + string);
        cn.jpush.android.cache.a.b(context, string);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onJPushMessageReceive(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            cn.jpush.android.helper.a.a().a(context, JPushConstants.getPushMessageReceiver(context), cn.jpush.android.ad.b.a(bundle));
        } catch (Throwable unused) {
        }
    }

    private static void a(Context context, int i2, long j2) {
        if (i2 != 10) {
            if (i2 == 37) {
                cn.jpush.android.b.d.a().a(j2, JPushInterface.ErrorCode.TIMEOUT, null);
                return;
            } else if (i2 != 38) {
                switch (i2) {
                    case 26:
                        cn.jpush.android.helper.d.a().a(context, j2, JPushInterface.ErrorCode.TIMEOUT);
                        break;
                    case 27:
                        cn.jpush.android.ac.c.a().b(context, j2);
                        break;
                }
            }
        }
        cn.jpush.android.ab.b.a(context, cn.jpush.android.ab.c.a().a(j2), JPushInterface.ErrorCode.TIMEOUT, j2);
    }

    private static void a(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setMaxNotificationNum] bundle is bull");
            return;
        }
        int i2 = bundle.getInt("num");
        Logger.dd("JPushActionImpl", "action:setMaxNotificationNum :" + i2);
        int iB = f.b();
        Logger.v("JPushActionImpl", "number in queue: " + iB);
        if (i2 < iB) {
            int i3 = iB - i2;
            Logger.v("JPushActionImpl", "decreaseNotification:" + i3);
            b.c(context, i3);
        }
        cn.jpush.android.cache.a.c(context, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r5 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r10 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        if (r3 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        r10 = cn.jpush.android.l.a.f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.Context r8, android.os.Bundle r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.l.a.a(android.content.Context, android.os.Bundle, java.lang.String):void");
    }

    private static void a(Context context, JPushResponse jPushResponse) {
        Logger.dd("JPushActionImpl", "action:handleMsg:" + jPushResponse);
        if (jPushResponse == null) {
            return;
        }
        int cmd = jPushResponse.getCmd();
        int i2 = 3;
        if (cmd == 3) {
            cn.jpush.android.z.c cVar = new cn.jpush.android.z.c(jPushResponse);
            if (cn.jpush.android.cache.a.e(context)) {
                Logger.d("JPushActionImpl", "JPush was stoped");
                if (cVar.a() != 20) {
                    return;
                }
            }
            cn.jpush.android.d.b.a(context, cVar);
            return;
        }
        int i3 = 2;
        if (cmd != 10 && cmd != 40) {
            switch (cmd) {
                case 25:
                    JSONObject jSONObjectA = a(jPushResponse.getBody());
                    if (jSONObjectA != null) {
                        switch (jSONObjectA.optInt("cmd")) {
                            case 56:
                                cn.jpush.android.b.d.a().a(jSONObjectA);
                                break;
                            case 57:
                                break;
                            case 58:
                            default:
                                Logger.d("JPushActionImpl", "Unknown command for ctrl");
                                break;
                            case 59:
                                a(context, jSONObjectA);
                                break;
                            case 60:
                                b.a(context, 2, true);
                                break;
                        }
                        return;
                    }
                    return;
                case 26:
                    cn.jpush.android.z.a aVar = new cn.jpush.android.z.a(jPushResponse);
                    cn.jpush.android.helper.d.a().a(context, aVar.getRquestId(), aVar.a());
                    return;
                case 27:
                    cn.jpush.android.z.a aVar2 = new cn.jpush.android.z.a(jPushResponse);
                    if (aVar2.a() == 0) {
                        cn.jpush.android.ac.c.a().a(context, jPushResponse.getRquestId());
                        return;
                    } else {
                        cn.jpush.android.ac.c.a().a(context, jPushResponse.getRquestId(), aVar2.a());
                        return;
                    }
                case 28:
                case 29:
                    break;
                default:
                    switch (cmd) {
                        case 36:
                            cn.jpush.android.b.d.a().a(new cn.jpush.android.n.b(jPushResponse));
                            break;
                        case 37:
                            cn.jpush.android.b.d.a().a(jPushResponse.getRquestId(), 0, new cn.jpush.android.n.d(jPushResponse));
                            break;
                        case 38:
                            break;
                        default:
                            Logger.w("JPushActionImpl", "Unknown command for parsing inbound. Union AD cmd: " + jPushResponse.getCmd());
                            break;
                    }
                    return;
            }
        }
        cn.jpush.android.z.e eVar = new cn.jpush.android.z.e(jPushResponse);
        int cmd2 = jPushResponse.getCmd();
        if (cmd2 == 28) {
            i3 = 1;
        } else if (cmd2 == 38) {
            i3 = i2;
        } else if (cmd2 == 40) {
            i2 = 4;
            i3 = i2;
        }
        cn.jpush.android.ab.b.a(context, eVar.a(), i3, jPushResponse.getRquestId(), eVar.a);
    }

    private static void a(Context context, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT).optString("ids");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            Logger.d("JPushActionImpl", "dealCancelNotification ids=" + strOptString);
            String[] strArrSplit = strOptString.split(",");
            LinkedList linkedList = new LinkedList();
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    if (cn.jpush.android.x.d.a(context, str)) {
                        int iA = b.a(str, 0);
                        Logger.d("JPushActionImpl", "message id:" + str + " is in local history ,try cancel notificationID : " + iA);
                        if (b.a(context, iA)) {
                            b.d(context, iA);
                            cn.jpush.android.helper.c.a(strArrSplit.length == 2 ? strArrSplit[1] : str, 1068L, context);
                        }
                    } else if (!cn.jpush.android.x.d.a(context, str, null, 1)) {
                        byte bD = e.a().d(context, str);
                        Logger.d("JPushActionImpl", "message id:" + str + " may be ospush channel,try cancel by sdkType: " + ((int) bD));
                        if (bD != -1) {
                            cn.jpush.android.helper.c.a(str, "", bD, 1069L, context);
                        }
                    } else {
                        Logger.d("JPushActionImpl", "dealCancelNotification , do nothing ");
                    }
                    linkedList.add(str);
                }
            }
            cn.jpush.android.q.a.a().a(context, strOptString);
            cn.jpush.android.x.d.a(context, linkedList, -1);
        } catch (Throwable th) {
            Logger.w("JPushActionImpl", "dealCancelNotification e:" + th);
        }
    }
}
