package cn.jiguang.t;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import com.adjust.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private long a;
    private Map<String, LinkedHashSet<String>> b;

    /* JADX INFO: renamed from: cn.jiguang.t.a$a, reason: collision with other inner class name */
    public static final class C0025a {
        private static final a a = new a();
    }

    private a() {
        this.b = new HashMap();
    }

    public static a b() {
        return C0025a.a;
    }

    public a a(final Context context, boolean z) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            b(context);
            long jLongValue = ((Long) l.a(context, cn.jiguang.e.g.ak())).longValue();
            if (jLongValue < 0) {
                jLongValue = JConstants.HOUR;
            } else if (jLongValue < 60000) {
                jLongValue = 60000;
            }
            long j2 = 604800000;
            if (jLongValue <= 604800000) {
                j2 = jLongValue;
            }
            SimpleDateFormat simpleDateFormatA = cn.jiguang.ar.f.a("yyyy-MM-dd HH:mm:ss");
            cn.jiguang.r.f.c("AddressGroupManager", "lastUpdateTime=" + simpleDateFormatA.format(new Date(this.a)) + " now=" + simpleDateFormatA.format(new Date(jCurrentTimeMillis)) + " expire=" + (j2 / 1000));
            long j3 = this.a;
            if (j3 == 0 || j3 + j2 < jCurrentTimeMillis) {
                cn.jiguang.r.f.c("AddressGroupManager", "cache invalid, fetch new urls");
                Map<String, LinkedHashSet<String>> map = this.b;
                boolean z2 = false;
                boolean z3 = map == null || map.isEmpty();
                if (z3) {
                    cn.jiguang.r.f.c("AddressGroupManager", "cacheInvalid is true");
                } else {
                    z2 = z;
                }
                if (!cn.jiguang.q.l.b.a(context, z2, jCurrentTimeMillis, this.a, j2, "sis", new Runnable() { // from class: cn.jiguang.t.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.a(context, false);
                    }
                })) {
                    cn.jiguang.r.f.c("AddressGroupManager", "fetch run");
                    f.a(context, z3);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("AddressGroupManager", "refresh e" + th);
        }
        return this;
    }

    public Integer a() {
        return null;
    }

    public a b(Context context) {
        try {
            long jLongValue = ((Long) l.a(context, cn.jiguang.e.g.aj())).longValue();
            long j2 = this.a;
            if (j2 == 0 || j2 != jLongValue) {
                this.a = jLongValue;
                String str = (String) l.a(context, cn.jiguang.e.g.ah());
                if (!TextUtils.isEmpty(str)) {
                    a(new JSONObject(str));
                }
            }
        } catch (Throwable unused) {
        }
        return this;
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return Constants.NORMAL;
        }
        str.hashCode();
        switch (str) {
            case "scenarios_state":
                return "scenarios_state";
            case "active_launch":
            case "active_user":
            case "active_terminate":
                return "active_user";
            case "account":
            case "detach_account":
            case "identify_account":
                return "account";
            case "scenarios_msg":
                return "scenarios_msg";
            case "android_awake_target2":
            case "android_awake":
            case "android_awake2":
            case "aa3":
            case "aat3":
            case "awake":
            case "android_awake_target":
                return "awake";
            case "normal":
                break;
            case "android_notification_state":
                return "android_notification_state";
            case "sc_status":
                return "sc_status";
            default:
                if (this.b.containsKey(str)) {
                    return str;
                }
                break;
        }
        return Constants.NORMAL;
    }

    public Set<String> b(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            Iterator<String> it = set.iterator();
            LinkedHashSet<String> linkedHashSet = null;
            while (it.hasNext()) {
                LinkedHashSet<String> linkedHashSet2 = this.b.get(a(it.next()));
                if (linkedHashSet2 != null && !linkedHashSet2.isEmpty()) {
                    if (linkedHashSet == null) {
                        linkedHashSet = linkedHashSet2;
                    } else {
                        linkedHashSet.retainAll(linkedHashSet2);
                    }
                    if (linkedHashSet.isEmpty()) {
                    }
                }
            }
            return linkedHashSet;
        }
        return this.b.get(Constants.NORMAL);
    }

    public String a(Set<String> set) {
        if (set != null) {
            try {
                if (!set.isEmpty()) {
                    Iterator<String> it = set.iterator();
                    String str = null;
                    while (it.hasNext()) {
                        String strA = a(it.next());
                        if (str == null) {
                            str = strA;
                        } else if (!str.equals(strA)) {
                            cn.jiguang.r.f.i("AddressGroupManager", "Report JSONArray belong more than one space, using normal-space");
                            return Constants.NORMAL;
                        }
                    }
                    return str;
                }
            } catch (Throwable unused) {
            }
        }
        return Constants.NORMAL;
    }

    public void a(Context context) {
        f.a(context, false);
    }

    public void a(Context context, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sis_ips");
        long j2 = JConstants.HOUR;
        try {
            long j3 = jSONObject.getLong("ttl");
            if (j3 >= 0) {
                j2 = j3;
            }
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ips");
        l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ai().a(jSONArrayOptJSONArray.toString()), cn.jiguang.e.g.ak().a(Long.valueOf(j2 * 1000)), cn.jiguang.e.g.aj().a(Long.valueOf(System.currentTimeMillis())), cn.jiguang.e.g.ah().a(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "")});
        a(jSONObjectOptJSONObject);
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (jSONArrayOptJSONArray != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        linkedHashSet.add(jSONArrayOptJSONArray.getString(i2));
                    }
                }
                map.put(next, linkedHashSet);
            }
            if (map.isEmpty()) {
                return;
            }
            this.b = map;
        } catch (JSONException unused) {
        }
    }
}
