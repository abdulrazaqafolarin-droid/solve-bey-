package cn.jiguang.z;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class k {
    private Map<Long, String> a;

    public static final class a {
        private static final k a = new k();
    }

    private k() {
        this.a = new ConcurrentHashMap();
    }

    public static k a() {
        return a.a;
    }

    public void b(Context context, long j2) {
        cn.jiguang.r.f.c("UserCtrlHelper", "onUserCtrlTimeout rid:" + j2);
        this.a.remove(Long.valueOf(j2));
    }

    private String a(Context context, String str, String str2) {
        String str3 = (String) l.a(context, cn.jiguang.e.g.a(str));
        if (!TextUtils.isEmpty(str2) && !str2.equals(str3)) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("need not ");
        sb.append(str);
        sb.append(" userctrl,newest version:");
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        sb.append(str2);
        cn.jiguang.r.f.a("UserCtrlHelper", sb.toString());
        return "";
    }

    public boolean b(Context context) {
        if (context == null) {
            cn.jiguang.r.f.j("UserCtrlHelper", "get isNeedUserCtrl failed,context is null");
            return false;
        }
        HashMap<String, JDispatchAction> map = c.a;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, JDispatchAction> entry : map.entrySet()) {
                JDispatchAction value = entry.getValue();
                if (value != null && !TextUtils.isEmpty(a(context, entry.getKey(), value.getSdkVersion(entry.getKey())))) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a(Context context) {
        if (context == null) {
            cn.jiguang.r.f.i("UserCtrlHelper", "handleUserCtrl failed,context is null");
            return;
        }
        HashMap<String, JDispatchAction> map = c.a;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, JDispatchAction> entry : map.entrySet()) {
            JDispatchAction value = entry.getValue();
            if (value != null) {
                String strA = a(context, entry.getKey(), value.getSdkVersion(entry.getKey()));
                if (!TextUtils.isEmpty(strA)) {
                    a(context, value.getUserCtrlProperty(entry.getKey()), strA, entry.getKey());
                }
            }
        }
    }

    public void a(Context context, long j2) {
        String str;
        Map<Long, String> map;
        String strRemove = this.a.remove(Long.valueOf(j2));
        if (!TextUtils.isEmpty(strRemove)) {
            cn.jiguang.r.f.c("UserCtrlHelper", "userCtrlSuccess rid:" + j2 + ",sdkType:" + strRemove);
            String strB = c.a().b(strRemove, "");
            if (TextUtils.isEmpty(strB)) {
                str = "userCtrlSuccess but not found sdkversion by sdkType:" + strRemove;
            } else {
                l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.a(strRemove).a(strB)});
            }
            map = this.a;
            if (map == null && map.isEmpty() && !cn.jiguang.q.c.a().a(context)) {
                h.b().a(context, "tcp_a21", (Bundle) null);
                return;
            }
            return;
        }
        str = "userCtrlSuccess but not found rid:" + j2;
        cn.jiguang.r.f.c("UserCtrlHelper", str);
        map = this.a;
        if (map == null) {
        }
    }

    public void a(Context context, long j2, int i2) {
        String str;
        String strRemove = this.a.remove(Long.valueOf(j2));
        if (TextUtils.isEmpty(strRemove)) {
            str = "onUserCtrlFailed but not found rid:" + j2;
        } else {
            cn.jiguang.r.f.c("UserCtrlHelper", "onUserCtrlFailed rid:" + j2 + ",sdkType:" + strRemove + ",errorCode:" + i2);
            if (!TextUtils.isEmpty(c.a().b(strRemove, ""))) {
                return;
            }
            str = "onUserCtrlFailed but not found sdkversion by sdkType:" + strRemove;
        }
        cn.jiguang.r.f.c("UserCtrlHelper", str);
    }

    private void a(Context context, short s, String str, String str2) {
        cn.jiguang.r.f.c("UserCtrlHelper", "sendUserCtrlInfo sdkType:" + str2 + ",property:" + ((int) s) + ",verInfo:" + str);
        long jB = j.b();
        j.a().a(context, jB, 26, 0, cn.jiguang.ab.b.a(s, (short) 1, str), JConstants.SDK_TYPE, 10000L);
        this.a.put(Long.valueOf(jB), str2);
    }
}
