package cn.jiguang.commons.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultLoadControl;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ec {
    private static final String a = e.n;
    private static final String b = e.o;
    private static final ThreadLocal<Boolean> o = new ThreadLocal<>();
    private static final HashMap<Integer, String> r;
    private Context c;
    private AtomicBoolean d;
    private final ConcurrentLinkedQueue<eh> e;
    private final AtomicInteger f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference<HashMap<String, HashMap<String, Integer>>> f125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicLong f126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile ScheduledFuture<?> f128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f129k;
    private final AtomicBoolean l;
    private final AtomicInteger m;
    private final AtomicInteger n;
    private final Runnable p;
    private final Runnable q;

    static {
        HashMap<Integer, String> map = new HashMap<>();
        r = map;
        map.put(1100, "11");
        map.put(1500, "6");
        map.put(1502, "7");
        map.put(1505, "9");
        map.put(1501, "8");
        map.put(1614, "14");
        map.put(1104, "18");
        map.put(1112, "19");
    }

    private ec() {
        this.d = new AtomicBoolean(true);
        this.e = new ConcurrentLinkedQueue<>();
        this.f = new AtomicInteger(0);
        this.f125g = new AtomicReference<>();
        this.f126h = new AtomicLong(0L);
        this.f127i = new AtomicInteger(0);
        this.f129k = new Object();
        this.l = new AtomicBoolean(false);
        this.m = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
        this.p = new ed(this);
        this.q = new ee(this);
        this.c = gy.a();
    }

    private static String a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                Iterator<String> itKeys = jSONObject.keys();
                boolean z = true;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!z) {
                        sb.append("&");
                    }
                    z = false;
                    int iOptInt = jSONObject.optInt(next, 0);
                    sb.append(next);
                    sb.append("_");
                    sb.append(iOptInt);
                }
                return sb.toString();
            } catch (Throwable th) {
                di.d("JEXS", "convert stats err: " + th.getMessage());
            }
        }
        return "";
    }

    public static ec b() {
        return eg.a;
    }

    private HashMap<String, HashMap<String, Integer>> j() {
        HashMap<String, HashMap<String, Integer>> map = this.f125g.get();
        if (map != null) {
            return map;
        }
        try {
            JSONObject jSONObjectC = he.c(a);
            if (jSONObjectC == null) {
                jSONObjectC = new JSONObject();
            }
            HashMap<String, HashMap<String, Integer>> mapB = b(jSONObjectC);
            this.f125g.set(mapB);
            return mapB;
        } catch (Throwable th) {
            di.d("JEXS", "get cache err: " + th.getMessage());
            HashMap<String, HashMap<String, Integer>> map2 = new HashMap<>();
            this.f125g.set(map2);
            return map2;
        }
    }

    public final void h(Object obj) {
        a(String.valueOf(obj), "18");
    }

    public final void i(Object obj) {
        a(String.valueOf(obj), "19");
    }

    public final void k(Object obj) {
        a(String.valueOf(obj), "20");
    }

    public /* synthetic */ ec(byte b2) {
        this();
    }

    public static /* synthetic */ ScheduledFuture a(ec ecVar, ScheduledFuture scheduledFuture) {
        ecVar.f128j = null;
        return null;
    }

    private static HashMap<String, HashMap<String, Integer>> b(JSONObject jSONObject) {
        HashMap<String, HashMap<String, Integer>> map = new HashMap<>();
        if (jSONObject == null) {
            return map;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null) {
                return map;
            }
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(JThirdPlatFormInterface.EXCEPTION_TYPE);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("stats");
                    if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject2 != null) {
                        HashMap<String, Integer> map2 = new HashMap<>();
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map2.put(next, Integer.valueOf(jSONObjectOptJSONObject2.optInt(next, 0)));
                        }
                        map.put(strOptString, map2);
                    }
                }
            }
        } catch (Throwable th) {
            di.d("JEXS", "extract data map err: " + th.getMessage());
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        synchronized (this.f129k) {
            try {
                if (this.f128j == null || this.f128j.isDone()) {
                    if (this.l.get()) {
                        return;
                    }
                    this.f128j = ei.a().a(new ef(this), 100L, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean h() {
        try {
            q qVarA = ap.e().a(3101);
            if (qVarA == null) {
                return false;
            }
            return Math.abs(System.currentTimeMillis() - a.d("JEXS")) >= qVarA.d();
        } catch (Throwable th) {
            di.d("JEXS", "check report interval err: " + th.getMessage());
            return false;
        }
    }

    private boolean i() {
        try {
            File file = new File(this.c.getFilesDir(), a);
            if (!file.exists() || file.length() <= 524288) {
                return false;
            }
            di.d("JEXS", "data too large: " + file.length() + " bytes, force report");
            return true;
        } catch (Throwable th) {
            di.d("JEXS", "check file size err: " + th.getMessage());
            return false;
        }
    }

    public final void c() {
        if (be.a().d() || !this.d.get()) {
            di.a("JEXS", "stats disabled, skip report");
            return;
        }
        boolean zH = h();
        boolean zI = i();
        if (zH || zI) {
            di.a("JEXS", "start report");
            ei.a().a(this.q, ep.NETWORK);
        }
    }

    public final void f(Object obj) {
        a(String.valueOf(obj), "11");
    }

    public final void j(Object obj) {
        a(String.valueOf(obj), "10");
    }

    private static boolean f() {
        Boolean bool = o.get();
        return bool != null && bool.booleanValue();
    }

    public final void c(Object obj) {
        a(String.valueOf(obj), "6");
    }

    public final void d(Object obj) {
        a(String.valueOf(obj), f() ? "16" : "8");
    }

    public final void e(Object obj) {
        a(String.valueOf(obj), f() ? "15" : "9");
    }

    public final void g(Object obj) {
        a(String.valueOf(obj), "14");
    }

    private static JSONObject a(HashMap<String, HashMap<String, Integer>> map) {
        JSONObject jSONObject = new JSONObject();
        if (map.isEmpty()) {
            return jSONObject;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (Object obj : map.keySet()) {
                HashMap<String, Integer> map2 = map.get(obj);
                if (map2 != null && !map2.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(JThirdPlatFormInterface.EXCEPTION_TYPE, obj);
                    JSONObject jSONObject3 = new JSONObject();
                    for (String str : map2.keySet()) {
                        Integer num = map2.get(str);
                        if (num != null && num.intValue() > 0) {
                            jSONObject3.put(str, num);
                        }
                    }
                    jSONObject2.put("stats", jSONObject3);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("data", jSONArray);
        } catch (Throwable th) {
            di.d("JEXS", "convert map to json err: " + th.getMessage());
        }
        return jSONObject;
    }

    public final void b(Object obj) {
        a(String.valueOf(obj), "7");
    }

    public final void a() {
        try {
            this.d.set(ap.e().a(3101) != null);
        } catch (Throwable th) {
            di.d("JEXS", "update switch err: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        if (this.l.compareAndSet(false, true)) {
            synchronized (this.f129k) {
                try {
                    if (this.f128j != null && !this.f128j.isDone()) {
                        this.f128j.cancel(false);
                        this.f128j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ei.a().a(this.p, ep.DEVICE_INFO);
            di.a("JEXS", "trigger save, qsize:" + i2);
        }
    }

    public final void a(int i2, int i3) {
        HashMap<Integer, String> map = r;
        if (map.containsKey(Integer.valueOf(i2))) {
            a(String.valueOf(i3), map.get(Integer.valueOf(i2)));
        }
    }

    private void a(long j2) {
        this.f127i.set(0);
        this.f126h.set(j2);
    }

    public static /* synthetic */ void a(ec ecVar, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            HashMap<String, HashMap<String, Integer>> mapJ = ecVar.j();
            HashMap<String, HashMap<String, Integer>> map = new HashMap<>();
            for (String str : mapJ.keySet()) {
                HashMap<String, Integer> map2 = mapJ.get(str);
                if (map2 != null && !map2.isEmpty()) {
                    map.put(str, new HashMap<>(map2));
                }
            }
            Iterator it = list.iterator();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (it.hasNext()) {
                eh ehVar = (eh) it.next();
                if (ehVar != null) {
                    String str2 = ehVar.a;
                    String str3 = ehVar.b;
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
                        i3++;
                        HashMap<String, Integer> map3 = map.get(str3);
                        if (map3 == null) {
                            map3 = new HashMap<>();
                            map.put(str3, map3);
                        }
                        Integer num = map3.get(str2);
                        map3.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                }
                i4++;
            }
            if (i3 == 0) {
                return;
            }
            JSONObject jSONObjectA = a(map);
            int size = list.size();
            HashMap map4 = new HashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                eh ehVar2 = (eh) it2.next();
                if (ehVar2 != null && !TextUtils.isEmpty(ehVar2.b)) {
                    Integer num2 = (Integer) map4.get(ehVar2.b);
                    map4.put(ehVar2.b, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                }
            }
            if (he.a(a, jSONObjectA)) {
                ecVar.f125g.set(map);
                String str4 = "save ok, poll:" + size + ", valid:" + i3;
                if (i4 > 0) {
                    str4 = str4 + ", invalid:" + i4;
                }
                di.a("JEXS", str4 + ", final size:" + map.size());
                return;
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                eh ehVar3 = (eh) it3.next();
                if (ehVar3 != null && !TextUtils.isEmpty(ehVar3.b) && !TextUtils.isEmpty(ehVar3.a) && ecVar.e.offer(ehVar3)) {
                    i2++;
                    ecVar.f.incrementAndGet();
                }
            }
            String str5 = "save failed, poll:" + size + ", valid:" + i3;
            if (i4 > 0) {
                str5 = str5 + ", invalid:" + i4;
            }
            String str6 = str5 + ", requeued:" + i2;
            if (i2 < i3) {
                str6 = str6 + ", requeue failed:" + (i3 - i2);
            }
            di.d("JEXS", str6);
        } catch (Throwable th) {
            di.d("JEXS", "process data err: " + th.getMessage());
        }
    }

    public static /* synthetic */ void a(ec ecVar, JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("stats")) != null && jSONObjectOptJSONObject.length() > 0) {
                        jSONObjectOptJSONObject2.put("result", a(jSONObjectOptJSONObject));
                        jSONObjectOptJSONObject2.remove("stats");
                    }
                } catch (Throwable th) {
                    di.d("JEXS", "convert result err: " + th.getMessage());
                    return;
                }
            }
        }
    }

    public final void a(Object obj) {
        a(String.valueOf(obj), "4");
    }

    private void a(String str, String str2) {
        if (be.a().d() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if (!this.d.get()) {
                di.a("JEXS", "stats disabled");
                return;
            }
            if (!this.e.offer(new eh(str, str2))) {
                di.d("JEXS", "queue offer failed, dropped:" + this.m.incrementAndGet());
                return;
            }
            int iIncrementAndGet = this.f.incrementAndGet();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - this.f126h.get();
            int iIncrementAndGet2 = this.f127i.incrementAndGet();
            if (iIncrementAndGet >= 1000) {
                int i2 = this.n.get();
                if ((iIncrementAndGet == 1000 || (iIncrementAndGet % DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS == 0 && iIncrementAndGet != i2)) && this.n.compareAndSet(i2, iIncrementAndGet)) {
                    di.d("JEXS", "queue full, size: " + iIncrementAndGet + ", trigger save");
                }
                a(iIncrementAndGet);
            } else {
                if (iIncrementAndGet < 5 && iIncrementAndGet2 < 30 && j2 < 1000) {
                    g();
                    return;
                }
                a(iIncrementAndGet);
            }
            a(jCurrentTimeMillis);
        } catch (Throwable th) {
            di.d("JEXS", "save data err: " + th.getMessage());
        }
    }
}
