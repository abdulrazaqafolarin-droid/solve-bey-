package cn.jpush.android.ad;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.PluginFCMMessagingService;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h {
    private static String c;
    private static final byte[] d = {84, 85, 108, 72, 90, 107, 49, 66, 77, 69, 100, 68, 85, 51, 70, 72, 85, 48, 108, 105, 77, 48, 82, 82, 82, 85, 74, 66, 85, 86, 86, 66, 81, 84, 82, 72, 84, 107, 70, 69, 81, 48, 74, 112, 85, 85, 116, 67, 90, 49, 70, 68, 99, 108, 108, 108, 81, 122, 78, 81, 90, 69, 120, 122, 89, 88, 90, 77, 90, 106, 104, 69, 90, 84, 108, 71, 89, 122, 81, 51, 78, 50, 104, 78, 83, 119, 112, 110, 100, 108, 90, 68, 78, 72, 104, 85, 99, 50, 53, 89, 87, 71, 86, 78, 99, 85, 104, 111, 87, 85, 120, 68, 98, 88, 108, 77, 82, 72, 85, 51, 81, 122, 90, 82, 78, 70, 107, 120, 77, 71, 82, 49, 100, 106, 100, 76, 98, 108, 112, 105, 99, 105, 116, 110, 98, 51, 100, 90, 82, 87, 81, 53, 85, 122, 82, 78, 77, 48, 108, 72, 98, 122, 100, 110, 90, 106, 66, 118, 99, 85, 112, 117, 67, 107, 120, 77, 100, 107, 90, 54, 83, 69, 116, 54, 90, 70, 74, 106, 99, 87, 115, 49, 99, 88, 112, 117, 89, 87, 57, 118, 90, 50, 120, 68, 81, 122, 65, 48, 82, 109, 104, 74, 97, 108, 74, 80, 87, 72, 104, 50, 81, 108, 90, 54, 79, 71, 100, 66, 98, 51, 90, 104, 90, 107, 53, 90, 99, 109, 120, 76, 78, 109, 104, 105, 90, 85, 82, 79, 84, 107, 49, 78, 84, 50, 57, 73, 83, 108, 65, 75, 82, 50, 100, 112, 85, 71, 82, 87, 97, 50, 70, 109, 89, 108, 82, 107, 81, 108, 78, 89, 97, 110, 112, 51, 83, 85, 82, 66, 85, 85, 70, 67};
    private static final String e = e.b(new byte[]{68, 66, 113, 15, 87, 103, 120, 116, 31, 112, 82, 75, 69, 32, 96, 65, 125, 108, 127, 127, 87});
    private int A;
    private Context a;
    private final String b;
    private final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f337k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;
    private final String r;
    private final String s;
    private final String t;
    private final int u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    public static final class a {
        private static final h a = new h();
    }

    private h() {
        this.b = "JPUSH_JUMP";
        this.f = JThirdPlatFormInterface.KEY_MSG_ID;
        this.f333g = JThirdPlatFormInterface.KEY_ROM_TYPE;
        this.f334h = "n_title";
        this.f335i = "n_content";
        this.f336j = "m_content";
        this.f337k = "n_extras";
        this.l = "n_intent";
        this.m = "n_url";
        this.n = "n_ssl";
        this.o = "n_fail_handle_type";
        this.p = "n_fail_handle_url";
        this.q = "n_package_name";
        this.r = "notification_id";
        this.s = "_j_data_";
        this.t = "n_type";
        this.u = 1;
        this.v = 2;
        this.w = 3;
        this.x = 1;
        this.y = 2;
        this.z = 3;
        this.A = 0;
    }

    private Intent a(String str) {
        return b.a(str, 4);
    }

    private String b() {
        return new String(Base64.decode(d, 2));
    }

    private String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return m.b(str, b(), e);
        } catch (Throwable th) {
            Logger.dd("JumpManager", "checkJumpConfig rsa=" + th);
            return "";
        }
    }

    public static h a() {
        return a.a;
    }

    private String b(String str) {
        try {
            Intent intentA = a(str);
            intentA.setPackage(this.a.getPackageName());
            return this.a.getPackageManager().resolveActivity(intentA, 0).activityInfo.name;
        } catch (Throwable unused) {
            return "";
        }
    }

    private void c(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
            if (bundle != null) {
                c = bundle.getString("JPUSH_JUMP");
                Logger.d("JumpManager", "getJumpConfig config =" + c);
            }
        } catch (Throwable th) {
            Logger.d("JumpManager", "getJumpConfig =" + th.getMessage());
        }
    }

    private String a(byte b) {
        if (b == 16) {
            return "nio";
        }
        switch (b) {
            case 1:
                return "xiaomi";
            case 2:
                return PluginFCMMessagingService.ImportanceV.Manufacturer.HUAWEI;
            case 3:
                return PluginFCMMessagingService.ImportanceV.Manufacturer.MEIZU;
            case 4:
                return PluginFCMMessagingService.ImportanceV.Manufacturer.OPPO;
            case 5:
                return "vivo";
            case 6:
                return "asus";
            case 7:
                return "HONOR";
            case 8:
                return "fcm";
            default:
                return "jpush";
        }
    }

    private void b(Context context) {
        if (this.a == null) {
            this.a = context;
        }
    }

    private String a(Intent intent) {
        String string;
        if (intent.getData() != null) {
            string = intent.getData().toString();
            Logger.d("JumpManager", "华为：" + string);
            this.A = 1;
        } else {
            string = null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return string;
        }
        if (TextUtils.isEmpty(string)) {
            string = extras.getString("JMessageExtra");
            Logger.d("JumpManager", "fcm、oppo、vivo、华硕、小米、HONOR：" + string);
            this.A = 2;
        }
        if (TextUtils.isEmpty(string)) {
            string = extras.getString("key_app_data");
            Logger.d("JumpManager", "nio_data：" + string);
            this.A = 2;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String string2 = extras.getString("asus_data");
        Logger.d("JumpManager", "asus_data：" + string2);
        this.A = 3;
        return string2;
    }

    private void b(Context context, Intent intent) {
        if ("com.mt.mtxx.mtxx".equals(context.getPackageName())) {
            intent.putExtra("infoProvider", "JPush");
        }
    }

    private void a(int i2, String str, Intent intent) {
        if (i2 == 1) {
            intent.setData(Uri.parse(str));
        } else if (i2 != 2) {
            if (i2 != 3) {
                return;
            } else {
                intent.putExtra("asus_data", str);
            }
        }
        intent.putExtra("JMessageExtra", str);
    }

    private boolean b(Context context, int i2, String str, String str2) {
        String str3;
        Intent intentA;
        if (TextUtils.isEmpty(str)) {
            Logger.d("JumpManager", "jumpWebUrl link uri is empty");
            return false;
        }
        Logger.d("JumpManager", "jumpWebUrl:" + str);
        try {
            if (b.c(context, "com.android.browser")) {
                Logger.d("JumpManager", "start android default browser ");
                intentA = new Intent();
                intentA.setAction("android.intent.action.VIEW");
                intentA.setData(Uri.parse(str));
                intentA.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
            } else {
                Logger.d("JumpManager", "start browser by android ");
                intentA = b.a(str, 0);
            }
            a(context, intentA, i2, str2);
            return true;
        } catch (ActivityNotFoundException e2) {
            try {
                a(context, b.a(str, 0), i2, str2);
                return true;
            } catch (Throwable unused) {
                str3 = "start ActivityNotFoundException  fail=" + e2;
                Logger.d("JumpManager", str3);
                return false;
            }
        } catch (Throwable th) {
            str3 = "start uri fail=" + th;
            Logger.d("JumpManager", str3);
            return false;
        }
    }

    private boolean b(Context context, int i2, String str, String str2, String str3) {
        try {
            Intent intentA = a(str);
            intentA.setFlags(268435456);
            if (!TextUtils.isEmpty(str2)) {
                intentA.setPackage(str2);
            }
            if (context.getPackageManager().resolveActivity(intentA, 0) == null) {
                Logger.d("JumpManager", "deeplink is wrong, " + str);
                return false;
            }
            if (i2 == 1) {
                i2 = 2;
            }
            if (i2 != -1 && !TextUtils.isEmpty(str3)) {
                a(i2, str3, intentA);
            }
            b(context, intentA);
            context.startActivity(intentA);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void a(Context context) {
        Logger.d("JumpManager", " init config");
        this.a = context;
        c(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void a(Context context, Intent intent) {
        ?? r9;
        b(context);
        Logger.d("JumpManager", "third user click notification");
        try {
            String strA = a(intent);
            Logger.d("JumpManager", "handleThirdNotificationClick msg content is= " + String.valueOf(strA));
            if (TextUtils.isEmpty(strA)) {
                cn.jpush.android.x.b.a(context, intent.getAction(), (cn.jpush.android.d.d) null, intent);
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            if (jSONObject.has("o-l-l")) {
                Bundle bundle = new Bundle();
                bundle.putString("aes", jSONObject.optString("aes"));
                JCoreHelper.openLog(context, bundle);
                return;
            }
            String strOptString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            byte bOptInt = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE);
            Logger.d("JumpManager", "通道：" + a(bOptInt));
            boolean zHas = jSONObject.has(JThirdPlatFormInterface.KEY_MSG_ID);
            boolean zHas2 = jSONObject.has(JThirdPlatFormInterface.KEY_ROM_TYPE);
            boolean zHas3 = jSONObject.has("n_title");
            boolean zHas4 = jSONObject.has("n_content");
            Logger.d("JumpManager", "hasMsgid:" + zHas);
            Logger.d("JumpManager", "hasWhich:" + zHas2);
            Logger.d("JumpManager", "hasTitle:" + zHas3);
            Logger.d("JumpManager", "hasContent:" + zHas4);
            try {
                if (!zHas || !zHas2 || !zHas3 || !zHas4) {
                    Logger.d("JumpManager", "参数缺失");
                    return;
                }
                a(context, jSONObject);
                cn.jpush.android.helper.c.a(context, strOptString, bOptInt, strA);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("n_intent");
                jSONObject.remove("n_intent");
                if (jSONObjectOptJSONObject == null) {
                    Logger.d("JumpManager", "handleThirdNotificationClick n_intent is null,sendToUserReceiver");
                    a(context, jSONObject, bOptInt);
                    return;
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("n_url", "");
                String strOptString3 = jSONObjectOptJSONObject.optString("n_ssl", "");
                int iOptInt = jSONObjectOptJSONObject.optInt("n_type", 1);
                Logger.d("JumpManager", "n_url:" + strOptString2);
                Logger.d("JumpManager", "n_ssl:" + strOptString3);
                Logger.d("JumpManager", "n_type:" + iOptInt);
                if (iOptInt == 3 || !TextUtils.isEmpty(strOptString2)) {
                    if (cn.jpush.android.cache.a.r(this.a)) {
                        Logger.d("JumpManager", "notification callback enable, sendToUserReceiver");
                        a(context, jSONObject, bOptInt);
                    }
                    String str = new String(Base64.decode(strOptString2, 0));
                    ?? IsEmpty = TextUtils.isEmpty(strOptString2);
                    try {
                        if (IsEmpty == 0) {
                            try {
                                if (!a(context, strOptString2, strOptString3, iOptInt)) {
                                    Logger.e("JumpManager", "illegal jump,so return url_intent=" + str);
                                    cn.jpush.android.helper.c.a(strOptString, "", bOptInt, 1107L, context, strA, null);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                IsEmpty = "JumpManager";
                                r9 = IsEmpty;
                                Logger.w(r9, "handleThirdNotificationClick  error : " + th.getMessage());
                                return;
                            }
                        }
                        Logger.d("JumpManager", "url_intent:" + str);
                        String string = jSONObject.toString();
                        Logger.d("JumpManager", "extraData:" + string);
                        a(iOptInt, this.A, str, string, "");
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    Logger.d("JumpManager", "handleThirdNotificationClick url is null,sendToUserReceiver");
                    a(context, jSONObject, bOptInt);
                }
            } catch (Throwable th3) {
                th = th3;
                r9 = zHas4;
            }
        } catch (Throwable th4) {
            th = th4;
            r9 = "JumpManager";
        }
    }

    private void a(Context context, Intent intent, int i2, String str) {
        intent.setFlags(268435456);
        if (i2 == 1) {
            i2 = 2;
        }
        if (i2 != -1 && !TextUtils.isEmpty(str)) {
            a(i2, str, intent);
        }
        b(context, intent);
        context.startActivity(intent);
    }

    public void a(Context context, cn.jpush.android.d.d dVar) {
        b(context);
        try {
            Logger.d("JumpManager", "Notification to InApp click notification");
            cn.jpush.android.helper.c.a(dVar.d, 1601L, context);
            cn.jpush.android.k.a.a(context, dVar);
            cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_IN_APP_MSG_CLICK, dVar, (Intent) null, (String) null);
            cn.jpush.android.helper.c.a(dVar.d, a(dVar, (Intent) null, true) ? 1605L : 1606L, context);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationToInAppClick  error : " + th.getMessage());
        }
    }

    public void a(Context context, cn.jpush.android.d.d dVar, Intent intent) {
        b(context);
        try {
            Logger.d("JumpManager", "JG user click notification");
            if (dVar.m != 1) {
                byte b = dVar.ai;
                if (b == 0) {
                    cn.jpush.android.helper.c.a(dVar.d, 1000L, context);
                } else {
                    cn.jpush.android.helper.c.a(context, dVar.d, b, (String) null);
                }
            }
            cn.jpush.android.k.a.a(context, dVar);
            a(dVar, intent, false);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationClick  error : " + th.getMessage());
        }
    }

    private void a(Context context, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            String strOptString2 = jSONObject.optString("n_title");
            String strOptString3 = jSONObject.optString("n_content");
            String strOptString4 = jSONObject.optString("n_extras");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("n_target_event");
            cn.jpush.android.d.d dVar = new cn.jpush.android.d.d();
            dVar.v = strOptString2;
            dVar.d = strOptString;
            dVar.y = strOptString3;
            dVar.G = strOptString4;
            dVar.w = jSONArrayOptJSONArray;
            cn.jpush.android.k.a.a(context, dVar);
        } catch (Throwable unused) {
        }
    }

    private void a(Context context, JSONObject jSONObject, byte b) {
        Log.d("JumpManager", "whichPushSDK=" + ((int) b) + " jsonObject=" + jSONObject);
        Bundle bundle = new Bundle();
        bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, b);
        bundle.putString("data", jSONObject.toString());
        JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED, bundle);
    }

    private boolean a(int i2, int i3, String str, String str2, String str3) {
        if (i2 == 1) {
            return str.contains("android.intent.action.MAIN") ? a(this.a, i3, str2) : a(this.a, i3, str, str2);
        }
        if (i2 == 2) {
            return a(this.a, i3, str, str3, str2);
        }
        if (i2 != 3) {
            return false;
        }
        return a(this.a, i3, str2);
    }

    private boolean a(Context context, int i2, String str) {
        Intent intentG = b.g(context);
        if (intentG == null) {
            return false;
        }
        try {
            a(i2, str, intentG);
            context.startActivity(intentG);
            return true;
        } catch (Throwable th) {
            Logger.ww("JumpManager", "start main intent error:" + th.getMessage());
            return false;
        }
    }

    private boolean a(Context context, int i2, String str, String str2) {
        try {
            Intent intentA = a(str);
            intentA.setFlags(268435456);
            intentA.setPackage(context.getPackageName());
            a(i2, str2, intentA);
            context.startActivity(intentA);
            return true;
        } catch (Throwable th) {
            Logger.ww("JumpManager", "jumpIntent Throwable:" + th.getMessage());
            return false;
        }
    }

    public boolean a(Context context, int i2, String str, String str2, String str3) {
        boolean zB;
        if (TextUtils.isEmpty(str)) {
            Logger.d("JumpManager", "jumpDeepLink link uri is empty");
            return false;
        }
        try {
            Logger.d("JumpManager", "jumpDeepLink url:" + str);
            if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
                zB = b(context, i2, str, str3);
            } else {
                Logger.d("JumpManager", "jumpDeepLink intent:" + str);
                zB = b(context, i2, str, str2, str3);
            }
            return zB;
        } catch (Throwable th) {
            Logger.d("JumpManager", "jumpDeepLink start fail uri error:" + th.getMessage());
            return false;
        }
    }

    private boolean a(Context context, String str, String str2, int i2) {
        b(context);
        Logger.d("JumpManager", "checkConfig url=" + str + " ssl=" + str2);
        StringBuilder sb = new StringBuilder();
        sb.append("checkConfig user jump Config=");
        sb.append(c);
        Logger.d("JumpManager", sb.toString());
        try {
            String strD = b.d(str);
            Logger.d("JumpManager", "checkConfig url hash=" + strD);
            String strC = c(str2);
            Logger.d("JumpManager", "checkConfig decodeData=" + strC);
            if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(strD) && strC.equalsIgnoreCase(strD)) {
                return a(new String(Base64.decode(str.getBytes(), 2)), i2);
            }
            Logger.dd("JumpManager", "checkConfig fail, so return");
            return false;
        } catch (Throwable th) {
            Logger.dd("JumpManager", "checkConfig Throwable=" + th);
            return false;
        }
    }

    private boolean a(cn.jpush.android.d.d dVar, Intent intent, boolean z) {
        int i2;
        try {
            String str = dVar.f356i;
            Logger.d("JumpManager", "handleOriginalMessage msg content is= " + String.valueOf(str));
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("m_content");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("n_intent");
            Logger.d("JumpManager", "handleOriginalMessage n_intent=" + jSONObjectOptJSONObject2);
            if (jSONObjectOptJSONObject2 != null || z) {
                int iOptInt = jSONObjectOptJSONObject2.optInt("n_type");
                String strOptString = jSONObjectOptJSONObject2.optString("n_url");
                Logger.d("JumpManager", "handleOriginalMessage url=" + strOptString);
                Logger.d("JumpManager", "handleOriginalMessage jumpType=" + iOptInt);
                if (!a(strOptString, iOptInt)) {
                    Logger.e("JumpManager", "illegal jump,so return");
                    cn.jpush.android.helper.c.a(dVar.d, 1107L, this.a);
                    return false;
                }
                String strOptString2 = jSONObjectOptJSONObject2.optString("n_package_name", "");
                if (iOptInt == 0 && !TextUtils.isEmpty(strOptString)) {
                    iOptInt = strOptString.startsWith("intent") ? 1 : 2;
                }
                if (iOptInt == 3 || !TextUtils.isEmpty(strOptString) || z) {
                    if (cn.jpush.android.cache.a.r(this.a) && !z) {
                        cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                        Logger.d("JumpManager", "notification callback enable, sendToUserReceiver");
                    }
                    Logger.d("JumpManager", "handleOriginalMessage targetPkgName=" + strOptString2);
                    jSONObjectOptJSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, dVar.d);
                    jSONObjectOptJSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, "0");
                    jSONObjectOptJSONObject.put("notification_id", cn.jpush.android.x.b.a(dVar));
                    jSONObjectOptJSONObject.put("_j_data_", jSONObject.optString("_j_data_"));
                    jSONObjectOptJSONObject.remove("n_intent");
                    String string = jSONObjectOptJSONObject.toString();
                    Logger.d("JumpManager", "handleOriginalMessage extraData=" + string);
                    boolean zA = a(iOptInt, 2, strOptString, string, strOptString2);
                    if (zA || !z) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("handleOriginalMessage jump ");
                        sb.append(zA ? "success" : "fail");
                        Logger.d("JumpManager", sb.toString());
                        return zA;
                    }
                    int iOptInt2 = jSONObjectOptJSONObject2.optInt("n_fail_handle_type", 3);
                    String strOptString3 = jSONObjectOptJSONObject2.optString("n_fail_handle_url", "");
                    if (iOptInt2 == 0) {
                        i2 = 3;
                    } else if (iOptInt2 != 1) {
                        i2 = 2;
                        if (iOptInt2 != 2) {
                            i2 = iOptInt2;
                        }
                    } else {
                        i2 = 2;
                    }
                    Logger.d("JumpManager", "handleOriginalMessage inapp jump  failed use failedJumpUrl= " + strOptString3 + " failedJumpType=" + i2);
                    return a(i2, 2, strOptString3, string, strOptString2);
                }
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "handleOriginalMessage url is null, sendToUserReceiver");
                return false;
            }
            cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
            Logger.d("JumpManager", "handleOriginalMessage n_intent is null, sendToUserReceiver");
            return false;
        } catch (Throwable th) {
            Logger.d("JumpManager", "handleOriginalMessage throwable " + th);
            return false;
        }
    }

    private boolean a(String str, int i2) {
        if (i2 == 2) {
            return true;
        }
        if (c == null) {
            Logger.dd("JumpManager", "jumpConfig is null goto get config");
            c(this.a);
        }
        String str2 = c;
        if (str2 == null) {
            Logger.dd("JumpManager", "jumpConfig is null,return true");
            return true;
        }
        try {
            String[] strArrSplit = str2.split("/");
            Logger.d("JumpManager", "jumpConfig =" + Arrays.toString(strArrSplit));
            String strB = b(str);
            Logger.d("JumpManager", " origin className=" + strB);
            int length = strArrSplit.length;
            for (int i3 = 0; i3 < length; i3++) {
                String str3 = strArrSplit[i3];
                if (!TextUtils.isEmpty(strB) && str3.equals(strB)) {
                    Logger.d("JumpManager", " match user config className");
                    return true;
                }
            }
        } catch (Throwable th) {
            Logger.dd("JumpManager", "jumpConfig Throwable=" + th);
        }
        return false;
    }
}
