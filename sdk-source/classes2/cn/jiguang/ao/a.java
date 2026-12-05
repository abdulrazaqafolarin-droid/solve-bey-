package cn.jiguang.ao;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ar.d;
import cn.jiguang.ar.j;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import cn.jpush.android.api.InAppSlotParams;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static Bundle a;
    private static long b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static HashMap<Integer, String> f55i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static List<String> f56j = new ArrayList();
    private Context c;
    private AtomicBoolean d;
    private AtomicBoolean e;
    private final ConcurrentLinkedQueue<Bundle> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f57g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f58h;

    /* JADX INFO: renamed from: cn.jiguang.ao.a$a, reason: collision with other inner class name */
    public static final class C0015a {
        private static final a a = new a();
    }

    private a() {
        this.d = new AtomicBoolean(true);
        this.e = new AtomicBoolean(false);
        this.f = new ConcurrentLinkedQueue<>();
        this.f57g = new AtomicInteger(0);
        this.f58h = new Runnable() { // from class: cn.jiguang.ao.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.e.get()) {
                    return;
                }
                a.this.c();
            }
        };
        Context contextA = d.a();
        this.c = contextA;
        this.d.set(((Boolean) l.a(contextA, g.Z())).booleanValue());
        f.c("ExceptionStatsManager", "default exception_switch=" + this.d.get());
    }

    public static a a() {
        return C0015a.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<JSONArray> b(JSONArray jSONArray) {
        StringBuilder sb;
        String str;
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i2 = 0;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        int length = jSONObjectOptJSONObject.toString().getBytes("UTF-8").length;
                        i2 += length;
                        if (i2 > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(jSONObjectOptJSONObject);
                            i2 = length;
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (UnsupportedEncodingException e) {
                e = e;
                sb = new StringBuilder();
                str = "partition exception:";
                sb.append(str);
                sb.append(e.getMessage());
                f.i("ExceptionStatsManager", sb.toString());
                return null;
            } catch (Throwable th) {
                e = th;
                sb = new StringBuilder();
                str = "partition throwable:";
                sb.append(str);
                sb.append(e.getMessage());
                f.i("ExceptionStatsManager", sb.toString());
                return null;
            }
        }
        return null;
    }

    private Bundle c(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(JThirdPlatFormInterface.KEY_EXTRA, bundle.getString(JThirdPlatFormInterface.KEY_EXTRA));
        bundle2.putString(JThirdPlatFormInterface.EXCEPTION_TYPE, bundle.getString(JThirdPlatFormInterface.EXCEPTION_TYPE));
        bundle2.putString(JThirdPlatFormInterface.KEY_CODE, bundle.getString(JThirdPlatFormInterface.KEY_CODE));
        return bundle2;
    }

    private void d(Bundle bundle) {
        a = c(bundle);
        b = System.currentTimeMillis();
    }

    public void b() {
        boolean z = this.d.get();
        f.c("ExceptionStatsManager", "startReport exception_switch=" + z);
        if (z) {
            cn.jiguang.aq.d.a("DELAY_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ao.a.3
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        if (a.this.c == null) {
                            f.c("ExceptionStatsManager", "context is null,return");
                            return;
                        }
                        if (!a.this.d()) {
                            f.c("ExceptionStatsManager", "no report");
                            return;
                        }
                        j.c("e_s.catch", "e_s.temp");
                        j.d("e_s.catch");
                        f.c("ExceptionStatsManager", "start to  report");
                        JSONObject jSONObjectA = j.a("e_s.temp");
                        f.c("ExceptionStatsManager", "local cache=" + jSONObjectA);
                        if (jSONObjectA == null) {
                            jSONObjectA = new JSONObject();
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("data");
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                        }
                        if (jSONArrayOptJSONArray.length() == 0) {
                            f.c("ExceptionStatsManager", " report content is  null");
                            return;
                        }
                        ArrayList arrayListB = a.b(jSONArrayOptJSONArray);
                        if (arrayListB != null && !arrayListB.isEmpty()) {
                            int size = arrayListB.size();
                            int i2 = 0;
                            while (i2 < size) {
                                JSONObject jSONObject = new JSONObject();
                                JSONArray jSONArray = (JSONArray) arrayListB.get(i2);
                                i2++;
                                jSONObject.put("slice_index", i2);
                                jSONObject.put("slice_count", size);
                                jSONObject.put("data", jSONArray);
                                jSONObject.put(InAppSlotParams.SLOT_KEY.SEQ, UUID.randomUUID().toString());
                                cn.jiguang.v.b.a(a.this.c, jSONObject, "exception_stats");
                            }
                            l.a(a.this.c, (g<?>[]) new g[]{g.ao().a(Long.valueOf(System.currentTimeMillis()))});
                            j.d("e_s.temp");
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ao.a.2
            @Override // cn.jiguang.aq.b
            public void a() {
                a.this.e.set(true);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        Bundle bundle = (Bundle) a.this.f.poll();
                        if (bundle == null) {
                            break;
                        }
                        arrayList.add(bundle);
                        a.this.f57g.decrementAndGet();
                    }
                    if (!arrayList.isEmpty()) {
                        a.this.a(arrayList);
                    }
                } finally {
                    a.this.e.set(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        return Math.abs(System.currentTimeMillis() - ((Long) l.a(this.c, g.ao())).longValue()) >= JConstants.HOUR;
    }

    public void b(int i2) {
        a(i2 + "", "3");
    }

    private JSONObject a(JSONObject jSONObject, Bundle bundle) {
        JSONObject jSONObject2;
        String string;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (Throwable unused) {
                return jSONObject;
            }
        } else {
            jSONObject2 = jSONObject;
        }
        try {
            if (TextUtils.isEmpty(bundle.getString(JThirdPlatFormInterface.KEY_CODE))) {
                return jSONObject2;
            }
            String string2 = bundle.getString(JThirdPlatFormInterface.KEY_CODE);
            if (jSONObject2.has("result")) {
                String[] strArrSplit = jSONObject2.optString("result").split("&");
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    String[] strArrSplit2 = strArrSplit[i2].split("_");
                    String str = strArrSplit2[0];
                    int iIntValue = Integer.valueOf(strArrSplit2[1]).intValue();
                    sb.append(str);
                    sb.append("_");
                    if (string2.equals(str)) {
                        sb.append(iIntValue + 1);
                        z = true;
                    } else {
                        sb.append(iIntValue);
                    }
                    if (i2 != strArrSplit.length - 1) {
                        sb.append("&");
                    }
                }
                if (!z) {
                    sb.append("&");
                    sb.append(string2);
                    sb.append("_1");
                }
                string = sb.toString();
            } else {
                string = string2 + "_1";
            }
            jSONObject2.put("result", string);
            jSONObject2.put(JThirdPlatFormInterface.EXCEPTION_TYPE, bundle.getString(JThirdPlatFormInterface.EXCEPTION_TYPE));
            jSONObject2.put(JThirdPlatFormInterface.KEY_EXTRA, new JSONObject(bundle.getString(JThirdPlatFormInterface.KEY_EXTRA)));
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    private boolean b(Bundle bundle) {
        if (a == null) {
            d(bundle);
            return false;
        }
        Bundle bundleC = c(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a(a, bundleC) && jCurrentTimeMillis - b < 300) {
            return true;
        }
        d(bundle);
        return false;
    }

    public void a(int i2) {
        a(i2 + "", WakedResultReceiver.WAKE_TYPE_KEY);
    }

    public void a(Bundle bundle) {
        cn.jiguang.ar.l lVarA;
        Runnable runnable;
        long j2;
        if (this.d.get() && bundle != null && this.f.offer(bundle)) {
            if (this.f57g.incrementAndGet() >= 50) {
                lVarA = cn.jiguang.ar.l.a();
                runnable = this.f58h;
                j2 = 0;
            } else {
                lVarA = cn.jiguang.ar.l.a();
                runnable = this.f58h;
                j2 = 500;
            }
            lVarA.a("exception_stats_save", runnable, j2);
        }
    }

    public void a(String str, String str2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, str);
            bundle.putString(JThirdPlatFormInterface.EXCEPTION_TYPE, str2);
            a(bundle);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Bundle> list) {
        JSONObject jSONObjectA;
        if (this.c == null || list == null || list.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObjectA2 = j.a("e_s.catch");
            if (jSONObjectA2 == null) {
                jSONObjectA2 = new JSONObject();
            }
            for (Bundle bundle : list) {
                if (bundle != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray("data");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    String string = bundle.getString(JThirdPlatFormInterface.EXCEPTION_TYPE);
                    if (!TextUtils.isEmpty(string) && (!string.equals("1") || !b(bundle))) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= jSONArrayOptJSONArray.length()) {
                                jSONObjectA = a((JSONObject) null, bundle);
                                break;
                            }
                            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i2);
                            if (jSONObject != null) {
                                String strOptString = jSONObject.optString(JThirdPlatFormInterface.EXCEPTION_TYPE);
                                if (!TextUtils.isEmpty(strOptString) && strOptString.equals(string)) {
                                    if ("1".equals(string) && jSONObject.has(JThirdPlatFormInterface.KEY_EXTRA)) {
                                        String string2 = bundle.getString(JThirdPlatFormInterface.KEY_EXTRA);
                                        String string3 = jSONObject.getString(JThirdPlatFormInterface.KEY_EXTRA);
                                        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && string3.equals(string2)) {
                                            jSONObjectA = a(jSONObject, bundle);
                                        }
                                    } else {
                                        jSONObjectA = a(jSONObject, bundle);
                                    }
                                    jSONArrayOptJSONArray.remove(i2);
                                    break;
                                }
                            }
                            i2++;
                        }
                        jSONArrayOptJSONArray.put(jSONObjectA);
                        jSONObjectA2.put("data", jSONArrayOptJSONArray);
                    }
                }
            }
            j.a("e_s.catch", jSONObjectA2);
            f.c("ExceptionStatsManager", "saveData success, cache=" + jSONObjectA2);
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z) {
        this.d.set(z);
        f.c("ExceptionStatsManager", "updateSwitchState exception_switch=" + this.d.get() + " origin switchState=" + z);
    }

    private boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null || bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!(obj2 instanceof Bundle) || !a((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }
}
