package cn.jiguang.i;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.offline.DownloadService;
import cn.jiguang.ah.e;
import cn.jiguang.ar.h;
import cn.jiguang.ar.s;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.m.d;
import cn.jiguang.r.f;
import cn.jiguang.z.j;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.sdk.AppLovinEventTypes;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static String a = ".permission.JPUSH_MESSAGE";
    private static long b;

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Object obj) {
        return ((obj instanceof Bundle) && ((Bundle) obj).getBoolean(AppLovinEventTypes.USER_LOGGED_IN)) ? 2 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0196  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    public static Object a(final Context context, String str, final Object obj) {
        String str2;
        try {
            if (context == null) {
                f.i("JCommonActionHelper", "context is null,give up continue");
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                f.i("JCommonActionHelper", "action is null,give up continue");
                return null;
            }
            switch (str) {
                case "periodtask":
                    f.c("JCommonActionHelper", "action period task..");
                    cn.jiguang.v.b.a(new Runnable() { // from class: cn.jiguang.i.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            e.b(context);
                            e.c(context);
                            cn.jiguang.ao.a.a().b();
                            a.b(context, obj);
                        }
                    });
                    break;
                case "get_loc_info":
                    return cn.jiguang.f.b.z();
                case "getwakeenable":
                    return cn.jiguang.m.a.c(context);
                case "filter_pkg_list":
                    return cn.jiguang.m.a.a(context, obj);
                case "deviceinfo":
                    return cn.jiguang.f.b.B();
                case "on_register":
                    if (cn.jiguang.f.b.c(1800)) {
                        cn.jiguang.k.a.a(context, 1);
                    }
                    cn.jiguang.f.b.a(cn.jiguang.d.a.f(context), cn.jiguang.d.a.j(context), cn.jiguang.d.a.b(context));
                    break;
                case "on_logged":
                    f.c("JCommonActionHelper", "action on logged...");
                    cn.jiguang.f.b.a(((Long) l.a(context, g.U())).longValue());
                    cn.jiguang.f.b.b(true);
                    break;
                case "tcp_a1":
                    f.c("JCommonActionHelper", "action service  create..");
                    cn.jiguang.m.b.a(context);
                    break;
                case "get_imei":
                    return cn.jiguang.f.b.m();
            }
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle != null) {
                switch (str) {
                    case "set_ctrl_url":
                        cn.jiguang.p.b.a(a(bundle.getString("test_wake_controll_url")));
                        cn.jiguang.f.b.b(bundle);
                        break;
                    case "cmd":
                        a(context, bundle);
                        break;
                    case "waked":
                        int i2 = bundle.getInt("type", -1);
                        if (!TextUtils.isEmpty(bundle.getString("from_package"))) {
                            if (i2 != -1) {
                                cn.jiguang.p.f.a(context, bundle, i2);
                            } else {
                                str2 = "[waked]wrong waked type";
                            }
                            break;
                        } else {
                            str2 = "[waked]empty packageName waked from ";
                        }
                        f.i("JCommonActionHelper", str2);
                        break;
                    case "set_sdktype_info":
                        new cn.jiguang.l.a().a(context, bundle);
                        break;
                    case "notification_state":
                        if (cn.jiguang.f.b.c(1800)) {
                            cn.jiguang.k.a.a(context, bundle.getInt("scence"));
                            break;
                        }
                        break;
                    case "set_wake_enable":
                        cn.jiguang.h.b.a(context, bundle.getBoolean("enable"));
                        break;
                    case "open_log":
                        cn.jiguang.d.a.a(context, new JSONObject(s.b(bundle.getString("aes"), cn.jiguang.h.c.a.f221j)), true);
                        break;
                    case "foreground_state_change":
                        cn.jiguang.p.e.a().a(context, bundle.getBoolean(DownloadService.KEY_FOREGROUND));
                        break;
                    case "GET_ANDROID_ID":
                        if (bundle.getInt("s_a_id") == 2000) {
                            cn.jiguang.ar.a.a().c(context, true);
                            break;
                        }
                        break;
                    case "action_net_changed":
                        if (bundle.getBoolean("connected")) {
                            cn.jiguang.ar.a.a().a(context, true);
                            cn.jiguang.ar.a.a().b(context, true);
                            break;
                        }
                        break;
                    case "init_local_ctrl":
                    case "lbsenable":
                    case "lbsforenry":
                    default:
                        break;
                }
            }
            return null;
        } catch (Throwable th) {
            f.i("JCommonActionHelper", "onEvent throwable:" + th.getMessage());
        }
    }

    public static String b(Context context, int i2) {
        if (i2 != 53) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a(context));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(JThirdPlatFormInterface.KEY_ROM_TYPE, (int) cn.jiguang.z.c.a().b(context));
            jSONObject2.put("regid", cn.jiguang.z.c.a().c(context));
            jSONObject.put("rom_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("cmd", 53);
            jSONObject3.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONObject);
            return jSONObject3.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String a(Context context) {
        try {
            cn.jiguang.ae.a aVarA = cn.jiguang.ae.a.a(context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sim_slots", cn.jiguang.f.b.D());
            jSONObject.put("packagename", context.getPackageName());
            jSONObject.put("appkey", cn.jiguang.q.a.a(context));
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            jSONObject.put("apkversion", aVarA.a);
            jSONObject.put("systemversion", aVarA.b);
            jSONObject.put("modelnumber", aVarA.c);
            jSONObject.put("basebandversion", aVarA.d);
            jSONObject.put("buildnumber", aVarA.e);
            jSONObject.put("channel", aVarA.f);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PushSDKVer", cn.jiguang.z.c.a().b(0));
            jSONObject2.put("StatisticSDKVer", cn.jiguang.z.c.a().b(1));
            jSONObject2.put("ShareSDKVer", cn.jiguang.z.c.a().b(2));
            jSONObject2.put("CoreSDKVer", cn.jiguang.z.c.a().b(3));
            jSONObject2.put("SspSDKVer", cn.jiguang.z.c.a().b(4));
            jSONObject2.put("VerificationSDKVer", cn.jiguang.z.c.a().b(5));
            jSONObject.put("sdkver", jSONObject2);
            jSONObject.put("installation", aVarA.f23g);
            jSONObject.put("business", (int) cn.jiguang.z.c.a().b());
            jSONObject.put("device_id_status", h.a);
            jSONObject.put("device_id", h.b(context));
            jSONObject.put("resolution", aVarA.f24h);
            jSONObject.put("android_id", aVarA.f25i);
            jSONObject.put("mac_address", cn.jiguang.ar.a.a().a(context, "", false));
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final Object obj) {
        if (cn.jiguang.f.b.c(1800)) {
            cn.jiguang.v.b.a(new cn.jiguang.aq.b() { // from class: cn.jiguang.i.a.2
                @Override // cn.jiguang.aq.b
                public void a() {
                    cn.jiguang.k.a.a(context, a.b(obj));
                }
            }, cn.jiguang.f.b.g(1800));
        }
        cn.jiguang.m.a.a(context, "heartbeat");
        d.d().a(context);
    }

    private static LinkedList<String> a(String str) {
        try {
            LinkedList<String> linkedList = new LinkedList<>();
            if (str != null && str.length() > 0) {
                for (String str2 : str.split(",")) {
                    if (!TextUtils.isEmpty(str2)) {
                        linkedList.add(str2);
                    }
                }
            }
            return linkedList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static JSONObject a(Bundle bundle) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bundle.getByteArray("RESPONSE_BODY"));
            b = byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            f.c("JCommonActionHelper", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            f.i("JCommonActionHelper", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    public static void a(Context context, int i2) {
        j.a().a(context, b.a(), 25, 1, b.a(b, b(context, i2)), "JCOMMON");
    }

    private static void a(Context context, Bundle bundle) {
        a(context, a(bundle));
        cn.jiguang.f.b.c(bundle);
    }

    public static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("cmd");
        a(context, iOptInt);
        if (iOptInt == 50) {
            cn.jiguang.m.b.a(context, jSONObject);
        } else if (iOptInt == 70) {
            cn.jiguang.m.a.a(context);
        } else {
            if (iOptInt != 82) {
                return;
            }
            cn.jiguang.d.a.a(context, jSONObject, true);
        }
    }
}
