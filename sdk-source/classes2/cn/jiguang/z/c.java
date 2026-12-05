package cn.jiguang.z;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JPushInterface;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public static HashMap<String, JDispatchAction> a;

    public static final class a {
        private static final c a = new c();
    }

    private c() {
        a = ActionManager.getDispatchActionMap();
        cn.jiguang.r.f.c("DispatchActionManager", "actiom map :" + a);
        cn.jiguang.r.f.c("DispatchActionManager", "actiom map size :" + a.size());
        a(JConstants.SDK_TYPE, cn.jiguang.c.a.class.getCanonicalName());
    }

    public static c a() {
        return a.a;
    }

    public byte b(Context context) {
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                Object objBeforLogin = value.beforLogin(context, entry.getKey(), 30, "platformtype");
                if (objBeforLogin instanceof Byte) {
                    return ((Byte) objBeforLogin).byteValue();
                }
            }
        }
        return (byte) 0;
    }

    public String c(Context context) {
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                Object objBeforLogin = value.beforLogin(context, entry.getKey(), 30, "platformregid");
                if (objBeforLogin instanceof String) {
                    return (String) objBeforLogin;
                }
            }
        }
        return "";
    }

    public Map<Integer, Bundle> d() {
        int i2;
        HashMap map = new HashMap();
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            Bundle pInfo = entry.getValue().getPInfo(entry.getKey());
            if (pInfo != null && (i2 = pInfo.getInt("pid", 0)) > 0) {
                map.put(Integer.valueOf(i2), pInfo);
            }
        }
        return map;
    }

    public String e() {
        String sdkVersion;
        StringBuilder sb = new StringBuilder();
        short s = 3;
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            short regPriority = entry.getValue().getRegPriority(entry.getKey());
            if (s < regPriority) {
                s = regPriority;
            }
        }
        cn.jiguang.r.f.c("DispatchActionManager", "max reg priority: " + ((int) s));
        for (int i2 = 0; i2 <= s; i2++) {
            if (i2 == 3) {
                sdkVersion = cn.jiguang.a.a.c;
            } else {
                for (Map.Entry<String, JDispatchAction> entry2 : a.entrySet()) {
                    JDispatchAction value = entry2.getValue();
                    if (value.getRegPriority(entry2.getKey()) == i2) {
                        sdkVersion = value.getSdkVersion(entry2.getKey());
                    }
                }
            }
            sb.append(sdkVersion);
            sb.append("|");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public String f() {
        StringBuilder sb = new StringBuilder();
        sb.append(b(cn.jiguang.a.a.c));
        sb.append("|");
        short sMax = 0;
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            sMax = (short) Math.max((int) sMax, (int) entry.getValue().getLogPriority(entry.getKey()));
        }
        cn.jiguang.r.f.c("DispatchActionManager", "max login priority: " + ((int) sMax));
        for (int i2 = 1; i2 <= sMax; i2++) {
            for (Map.Entry<String, JDispatchAction> entry2 : a.entrySet()) {
                JDispatchAction value = entry2.getValue();
                if (value.getLogPriority(entry2.getKey()) == i2) {
                    sb.append(b(value.getSdkVersion(entry2.getKey())));
                    sb.append("|");
                    break;
                }
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        return (Integer.parseInt(strArrSplit[0]) << 16) + (Integer.parseInt(strArrSplit[1]) << 8) + Integer.parseInt(strArrSplit[2]);
    }

    public Object a(Context context, String str, int i2) {
        String str2;
        if (JConstants.SDK_VERSION_INT <= 284) {
            return null;
        }
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            Object dataByCmd = jDispatchAction.getDataByCmd(context, i2);
            if (dataByCmd != null) {
                return dataByCmd;
            }
            str2 = str + " sdk action data:" + dataByCmd + ", actionType: " + i2;
        } else {
            str2 = str + " sdk action is null";
        }
        cn.jiguang.r.f.a("DispatchActionManager", str2);
        return null;
    }

    public short c() {
        short loginFlag;
        short s = 0;
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null && (loginFlag = value.getLoginFlag(entry.getKey())) != 0) {
                s = (short) (s | loginFlag);
            }
        }
        return s;
    }

    public JSONArray a(Context context) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(cn.jiguang.l.a.C0022a.a(1, cn.jiguang.l.a.d(), cn.jiguang.l.a.e()));
        if (JConstants.SDK_VERSION_INT <= 284) {
            return jSONArray;
        }
        Iterator<Map.Entry<String, JDispatchAction>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            try {
                JDispatchAction value = it.next().getValue();
                Object dataByCmd = value.getDataByCmd(context, 30003);
                if (dataByCmd instanceof Integer) {
                    Object dataByCmd2 = value.getDataByCmd(context, 30004);
                    Object dataByCmd3 = value.getDataByCmd(context, 30005);
                    if ((dataByCmd2 instanceof Integer) && (dataByCmd3 instanceof Integer)) {
                        jSONArray.put(cn.jiguang.l.a.C0022a.a(((Integer) dataByCmd).intValue(), ((Integer) dataByCmd2).intValue(), ((Integer) dataByCmd3).intValue()));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }

    public String b(int i2) {
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null && value.getRegPriority(entry.getKey()) == i2) {
                return value.getSdkVersion(entry.getKey());
            }
        }
        return "";
    }

    public void a(Context context, int i2, int i3, String str) {
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                value.onEvent(context, entry.getKey(), i2, i3, str);
            }
        }
        b(context, i2, i3, str);
    }

    public String b(String str, String str2) {
        String str3;
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            String sdkVersion = jDispatchAction.getSdkVersion(str);
            if (!TextUtils.isEmpty(sdkVersion)) {
                return sdkVersion;
            }
            str3 = str + " sdk action sdkversion:" + sdkVersion;
        } else {
            str3 = str + " sdk action is null";
        }
        cn.jiguang.r.f.a("DispatchActionManager", str3);
        return str2;
    }

    public void a(Context context, cn.jiguang.ab.c cVar, ByteBuffer byteBuffer) {
        if (cVar == null) {
            cn.jiguang.r.f.i("DispatchActionManager", "Action - dispatchMessage unexcepted - head was null");
            return;
        }
        e eVarA = j.a().a(cVar.e);
        if (eVarA == null) {
            for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
                JDispatchAction value = entry.getValue();
                if (value != null && value.isSupportedCMD(entry.getKey(), cVar.c)) {
                    value.dispatchMessage(context, entry.getKey(), cVar.c, cVar.b, cVar.e, -1L, byteBuffer);
                }
            }
            return;
        }
        cn.jiguang.r.f.c("DispatchActionManager", "dispacth msg with reuqest :" + eVarA);
        JDispatchAction jDispatchAction = a.get(eVarA.c);
        if (jDispatchAction != null) {
            jDispatchAction.dispatchMessage(context, eVarA.c, cVar.c, cVar.b, cVar.e, eVarA.b, byteBuffer);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("rid", cVar.e);
        h.b().a(context, "tcp_a7", bundle);
    }

    public short b() {
        short regFlag;
        short s = 0;
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null && (regFlag = value.getRegFlag(entry.getKey())) != 0) {
                s = (short) (s | regFlag);
            }
        }
        return s;
    }

    private void b(Context context, int i2, int i3, String str) {
        Intent intent;
        try {
            if (i2 == 0 && i3 == 0) {
                intent = new Intent(JPushInterface.ACTION_REGISTRATION_ID);
                intent.putExtra(JPushInterface.EXTRA_REGISTRATION_ID, str);
            } else if (i2 == -1 || i2 == 1) {
                Intent intent2 = new Intent(JPushInterface.ACTION_CONNECTION_CHANGE);
                if (i2 == -1) {
                    intent2.putExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, false);
                } else {
                    intent2.putExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, true);
                }
                intent = intent2;
            } else {
                intent = null;
            }
            if (intent != null) {
                String packageName = context.getPackageName();
                intent.addCategory(packageName);
                intent.setPackage(packageName);
                cn.jiguang.ar.a.a(context, intent);
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("DispatchActionManager", "sendToOldPushUser failed:" + th.getMessage());
        }
    }

    public void a(Context context, String str, long j2, int i2) {
        if (!TextUtils.isEmpty(str) && str.equals(JConstants.SDK_TYPE)) {
            if (i2 == 26) {
                k.a().b(context, j2);
                return;
            } else {
                if (i2 != 41) {
                    return;
                }
                cn.jiguang.r.f.d("DispatchActionManager", "setCountry time out");
                h.b().a(context, "tcp_a25", new Bundle());
                return;
            }
        }
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            jDispatchAction.dispatchTimeOutMessage(context, str, j2, i2);
            return;
        }
        cn.jiguang.r.f.i("DispatchActionManager", "not found dispatch action by sdktype:" + str);
    }

    public void a(Context context, String str, Bundle bundle) {
        if (bundle == null) {
            cn.jiguang.r.f.j("DispatchActionManager", "run action bundle is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.r.f.j("DispatchActionManager", "run action sdktype is empty");
            return;
        }
        if (JConstants.SDK_TYPE.contains(str)) {
            str = JConstants.SDK_TYPE;
        }
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            jDispatchAction.onActionRun(context, str, bundle.getString("internal_action"), bundle);
            return;
        }
        cn.jiguang.r.f.j("DispatchActionManager", "dispacth action is null by sdktype:" + str);
    }

    public void a(String str, String str2) {
        cn.jiguang.r.f.c("DispatchActionManager", "addAction type:" + str + ",action:" + str2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (a.containsKey(str)) {
            cn.jiguang.r.f.c("DispatchActionManager", "has same type action");
            return;
        }
        try {
            Object objNewInstance = Class.forName(str2).newInstance();
            if (objNewInstance instanceof JDispatchAction) {
                a.put(str, (JDispatchAction) objNewInstance);
                cn.jiguang.r.f.c("DispatchActionManager", "action init:" + objNewInstance.getClass().getName());
            } else {
                cn.jiguang.r.f.i("DispatchActionManager", "this action is not a JDispatchAction,please check and extends JDispatchAction");
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.j("DispatchActionManager", "#unexcepted - instance " + str2 + " class failed:" + th);
        }
    }

    public boolean a(int i2) {
        for (Map.Entry<String, JDispatchAction> entry : a.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                try {
                    cn.jiguang.r.f.d("DispatchActionManager", "isAllowAction actionType:" + i2 + ",sdktype:" + entry.getKey() + ",action:" + value.checkAction(entry.getKey(), i2));
                    if (!value.checkAction(entry.getKey(), i2)) {
                        return false;
                    }
                } catch (Throwable th) {
                    cn.jiguang.r.f.i("DispatchActionManager", "isAllowAction error:" + th.getMessage());
                }
            }
        }
        return true;
    }

    public boolean a(String str) {
        return a.get(str) != null;
    }
}
