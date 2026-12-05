package cn.jpush.android.ac;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.g;
import cn.jpush.android.ad.m;
import cn.jpush.android.ad.n;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import com.applovin.shadow.okio.Utf8;
import com.azure.core.http.ContentType;
import com.azure.core.util.AuthorizationChallengeHandler;
import java.util.LinkedList;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static final String a = "I7MUZXCPZWRFZAJS";
    private static final String b = "CBDHJXMDDVXH8THW";
    private static final String c;
    private static final String d;
    private static LinkedList<String> e;

    public static class a extends g {
        private Context a;
        private String b;
        private cn.jpush.android.ac.a c;

        public a(Context context, String str, cn.jpush.android.ac.a aVar) {
            this.a = context;
            this.e = "JPConfig";
            this.c = aVar;
            this.b = str;
        }

        private void b() {
            Bundle bundle = JPushConstants.getBundle();
            if (!JConstants.isTestEnv() || bundle == null) {
                return;
            }
            String string = bundle.getString("test_key_config_url");
            if (TextUtils.isEmpty(string) || n.c(string) == null) {
                return;
            }
            b.e.clear();
            b.e.addAll(n.c(string));
            Logger.d("JPConfig", "test env and use the test urls " + b.e);
        }

        @Override // cn.jpush.android.ad.g
        public void a() {
            String str;
            try {
                if (System.currentTimeMillis() - cn.jpush.android.cache.a.t(this.a) < JConstants.DAY) {
                    Logger.d("JPConfig", "it not sdk config request business time");
                    return;
                }
                byte bE = e.a().e(this.a);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dev_key", this.b);
                jSONObject.put("p_name", this.a.getPackageName());
                jSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, (int) bE);
                String upperCase = cn.jpush.android.ad.b.d(this.b + cn.jpush.android.ad.b.d(jSONObject.toString()).toUpperCase()).toUpperCase();
                if (TextUtils.isEmpty(upperCase)) {
                    Logger.w("JPConfig", "authToken is null");
                    return;
                }
                String strEncodeToString = Base64.encodeToString((this.b + ":" + upperCase).getBytes(), 10);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    Logger.w("JPConfig", "authorization is null");
                    return;
                }
                String strA = m.a(jSONObject.toString().getBytes(), b.a, b.b);
                b();
                n.a(this.a, b.e);
                for (String str2 : b.e) {
                    cn.jpush.android.w.c cVar = new cn.jpush.android.w.c(str2);
                    cVar.a("init_config");
                    cVar.a("Content-Type", ContentType.APPLICATION_JSON);
                    cVar.a("Accept", ContentType.APPLICATION_JSON);
                    cVar.a("X-Http-Platform", "android");
                    cVar.a(AuthorizationChallengeHandler.AUTHORIZATION, "Basic " + strEncodeToString);
                    cVar.a("Charset", "UTF-8");
                    cVar.a((Object) strA);
                    Logger.d("JPConfig", "url: " + str2 + ", request param: " + jSONObject.toString());
                    cn.jpush.android.w.d dVarA = cn.jpush.android.w.e.a(this.a, cVar);
                    int iB = dVarA.b();
                    Logger.d("JPConfig", "responseCode:" + iB);
                    if (200 == iB) {
                        String strA2 = dVarA.a();
                        Logger.d("JPConfig", "responseBody:" + strA2);
                        if (TextUtils.isEmpty(strA2)) {
                            continue;
                        } else {
                            try {
                                str = new String(m.a(strA2, b.a, b.b));
                            } catch (Throwable th) {
                                str = "";
                                Logger.w("JPConfig", "decode response failed, " + th.getMessage());
                            }
                            if (this.c != null && !TextUtils.isEmpty(str)) {
                                Logger.d("JPConfig", "request response - p2:" + str);
                                JSONObject jSONObject2 = new JSONObject(str);
                                if (jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                                    cn.jpush.android.cache.a.d(this.a, System.currentTimeMillis());
                                    this.c.a(this.a, jSONObject2.optJSONObject("data").toString());
                                    return;
                                }
                            }
                        }
                    }
                }
                cn.jpush.android.ac.a aVar = this.c;
                if (aVar != null) {
                    aVar.a();
                }
            } catch (Throwable th2) {
                Logger.w("JPConfig", "request JP config failed, " + th2.getMessage());
            }
        }
    }

    static {
        String strB = cn.jpush.android.ad.e.b(new byte[]{96, 98, 101, 64, 83, 35, 39, 57, 114, 85, 19, 124, Utf8.REPLACEMENT_BYTE, 35, 117, 5, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 122, 102, 122});
        c = strB;
        String strB2 = cn.jpush.android.ad.e.b(new byte[]{113, 124, 98, 97, 67, 26, 54, 39, 117, 116, 3, 69, 46, 61, 114, 36, 29, 73, 105, 126, 32, Utf8.REPLACEMENT_BYTE, 90, 80, 108, 123, 126, Utf8.REPLACEMENT_BYTE, 83, 78, 54, 127, 127, 62, 83, 78, 117});
        d = strB2;
        LinkedList<String> linkedList = new LinkedList<>();
        e = linkedList;
        linkedList.clear();
        e.add(strB);
        e.add(strB2);
    }

    public static void a(Context context, String str, cn.jpush.android.ac.a aVar) {
        JCoreHelper.normalExecutor(context, null, new a(context, str, aVar));
    }
}
