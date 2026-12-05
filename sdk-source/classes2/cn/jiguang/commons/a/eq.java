package cn.jiguang.commons.a;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class eq {
    private eq() {
        ab.a().b();
    }

    public static eq a() {
        return er.a;
    }

    public final void b() {
        if (be.a().d()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        di.d("TopicManager", "rece hb time=" + jCurrentTimeMillis);
        ep epVar = ep.LIGHT_TASK;
        try {
            if (au.a().a("JBattery", jCurrentTimeMillis)) {
                fk.b().a(epVar);
            }
            if (au.a().a("JDevice", jCurrentTimeMillis)) {
                fm.b().a(epVar);
            }
            a(epVar, jCurrentTimeMillis);
        } catch (Throwable th) {
            di.d("TopicManager", "light tasks err:" + th.getMessage());
        }
        ep epVar2 = ep.LIGHT_TASK;
        ec.b().f((Object) 3003);
        ec.b().f((Object) 3004);
        ec ecVarB = ec.b();
        ecVarB.h(3003);
        ecVarB.i(3003);
        ecVarB.h(3004);
        ecVarB.i(3004);
        ep epVar3 = ep.NETWORK;
        try {
            ec.b().g((Object) 3003);
            ec.b().g((Object) 3004);
            if (au.a().a("JDeviceMac", jCurrentTimeMillis)) {
                fs.b().a(epVar3);
            }
            if (au.a().a("JDeviceIp", jCurrentTimeMillis)) {
                fq.b().a(epVar3);
            }
        } catch (Throwable th2) {
            di.d("TopicManager", "network related tasks err:" + th2.getMessage());
        }
        ep epVar4 = ep.DEVICE_INFO;
        try {
            if (au.a().a("JDeviceIds", jCurrentTimeMillis)) {
                fo.b().a(epVar4);
            }
            q qVarA = ap.e().a(2900);
            if (qVarA == null || au.a().a(qVarA)) {
                fu.b().c();
            } else {
                fu fuVarB = fu.b();
                di.a("JDeviceScreen", "screen monitoring enabled");
                fuVarB.d();
            }
            gl.a().a(gy.a());
            ec.b().c();
        } catch (Throwable th3) {
            di.d("TopicManager", "device info tasks err:" + th3.getMessage());
        }
    }

    public /* synthetic */ eq(byte b) {
        this();
    }

    private static void b(int i2, JSONObject jSONObject) {
        try {
            ea.a(be.j(), be.a().f(), i2, jSONObject.optString("s_c"));
        } catch (Throwable th) {
            di.d("TopicManager", "code err:" + th.getMessage());
        }
    }

    public final void a(int i2, JSONObject jSONObject) {
        String str;
        if (be.a().d()) {
        }
        if (i2 == 4) {
            ec.b().f((Object) 3003);
            ec.b().f((Object) 3004);
            return;
        }
        if (i2 == 5 || i2 == 45) {
            ec.b().c((Object) 3003);
            if (ab.a().a(i2, jSONObject)) {
                fy.b().a(ep.LIGHT_TASK, jSONObject);
                return;
            }
            return;
        }
        if (i2 == 52) {
            ec.b().g((Object) 3003);
            ec.b().g((Object) 3004);
            return;
        }
        if (i2 == 81) {
            if (!ar.a().a(2400)) {
                di.a("TopicManager", "user ctrl bluetooth not can collect");
                return;
            } else if (an.a().b()) {
                ff.b().b(ep.DEVICE_INFO);
                return;
            } else {
                di.a("TopicManager", "not contain jpush sdk, give up collect bluetooth");
                return;
            }
        }
        if (i2 == 83) {
            fq.b().b(ep.NETWORK);
            return;
        }
        if (i2 == 84) {
            ak.a(jSONObject);
            return;
        }
        switch (i2) {
            case 86:
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
                        if (jSONObjectOptJSONObject != null) {
                            int iOptInt = jSONObjectOptJSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
                            if (iOptInt == 157) {
                                String strOptString = jSONObjectOptJSONObject.optString("zm");
                                int iOptInt2 = jSONObjectOptJSONObject.optInt("en");
                                int iOptInt3 = jSONObjectOptJSONObject.optInt("dy");
                                String strOptString2 = jSONObjectOptJSONObject.optString("ul");
                                StringBuilder sb = new StringBuilder("all sdk: zm=");
                                String str2 = "empty";
                                sb.append(TextUtils.isEmpty(strOptString) ? "empty" : strOptString);
                                sb.append(", en=");
                                sb.append(iOptInt2);
                                sb.append(", dy=");
                                sb.append(iOptInt3);
                                sb.append(", ul=");
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    str2 = "set";
                                }
                                sb.append(str2);
                                di.a("TopicManager", sb.toString());
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    dz.d(dz.a(strOptString2));
                                }
                                dz.a(iOptInt2 == 1);
                                dz.b(iOptInt3 == 1);
                                a(strOptString);
                            } else if (iOptInt == 163) {
                                String strOptString3 = jSONObjectOptJSONObject.optString("s_c");
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    dz.d(dz.a(strOptString3));
                                } else {
                                    str = "url empty";
                                }
                            } else if (iOptInt == 159) {
                                dz.a(jSONObjectOptJSONObject.optInt("e_n", 0) == 1);
                            } else if (iOptInt == 160) {
                                int iOptInt4 = jSONObjectOptJSONObject.optInt("e_n", 0);
                                String strOptString4 = jSONObjectOptJSONObject.optString("s_c");
                                dz.b(iOptInt4 == 1);
                                a(strOptString4);
                            } else {
                                b(iOptInt, jSONObjectOptJSONObject);
                            }
                        } else {
                            str = "content null";
                        }
                        di.d("TopicManager", str);
                    } catch (Throwable th) {
                        di.d("TopicManager", "deal err:" + th.getMessage());
                        return;
                    }
                }
                break;
            case 87:
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
                    int iOptInt5 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("enable", 0) : 0;
                    be.a();
                    ib.a().a("init_state_block_enable", iOptInt5 == 1);
                    break;
                }
                break;
            case 88:
                if (ab.a().a(i2, jSONObject)) {
                    fo.b().b(ep.DEVICE_INFO);
                }
                break;
        }
    }

    private static void a(ep epVar, long j2) {
        ec.b().c((Object) 3003);
        try {
            if (au.a().a("JLocation", j2)) {
                fy.b().a(epVar);
                ec.b().j(3004);
            }
        } catch (Throwable th) {
            di.d("TopicManager", "location tasks err:" + th.getMessage());
        }
    }

    private static void a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "check empty";
        } else {
            try {
                String strA = dz.a();
                StringBuilder sb = new StringBuilder("check so: new md5=");
                sb.append(str);
                sb.append(", cached md5=");
                sb.append(TextUtils.isEmpty(strA) ? "empty" : strA);
                di.a("TopicManager", sb.toString());
                if (TextUtils.isEmpty(strA) || !str.equalsIgnoreCase(strA)) {
                    dv.a();
                    return;
                }
                return;
            } catch (Throwable th) {
                str2 = "download err:" + th.getMessage();
            }
        }
        di.d("TopicManager", str2);
    }
}
