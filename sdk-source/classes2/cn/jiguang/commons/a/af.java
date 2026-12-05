package cn.jiguang.commons.a;

import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class af<T> {
    protected final AtomicLong d;
    protected final String e;
    protected final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final String f70g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f71h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ConcurrentLinkedQueue<ai<T>> f73j;
    protected final CopyOnWriteArrayList<String> a = new CopyOnWriteArrayList<>();
    protected final AtomicReference<T> b = new AtomicReference<>();
    protected final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f72i = new AtomicBoolean(false);

    public af(String str, String str2, long j2, String str3) {
        AtomicLong atomicLong = new AtomicLong(0L);
        this.d = atomicLong;
        this.f73j = new ConcurrentLinkedQueue<>();
        this.e = str2;
        this.f = JConstants.DAY;
        this.f70g = str3;
        this.f71h = str;
        a();
        long jB = ib.a().b(str3 + "config_last_request_time", 0L);
        atomicLong.set(jB);
        di.a(this.f71h, "loaded last request time:" + jB);
    }

    private String e() {
        try {
            if (!gx.a()) {
                di.d(this.f71h, "network not available, skipping config request");
                return null;
            }
            JSONObject jSONObjectB = b();
            if (jSONObjectB == null) {
                di.d(this.f71h, "failed to build request parameters");
                return null;
            }
            di.a(this.f71h, "requesting config with params:" + jSONObjectB.toString());
            Iterator<String> it = this.a.iterator();
            while (it.hasNext()) {
                String strB = b(it.next(), jSONObjectB);
                if (strB != null) {
                    return strB;
                }
            }
            return null;
        } catch (Throwable th) {
            di.e(this.f71h, "request config failed:" + th.getMessage());
            return null;
        }
    }

    public abstract dl a(String str, JSONObject jSONObject);

    public abstract T a(String str);

    public abstract void a();

    public abstract boolean a(T t);

    public abstract JSONObject b();

    public abstract T c();

    public final void d() {
        try {
            String strB = he.b(this.e);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            di.a(this.f71h, "recovering config from cache:" + this.e);
            T tA = a(strB);
            if (a(tA)) {
                this.b.set(tA);
                di.a(this.f71h, "config recovered from cache successfully");
            } else {
                he.a(this.e);
                di.d(this.f71h, "invalid config recovered from cache");
            }
        } catch (Throwable th) {
            di.e(this.f71h, "error recovering config from cache:" + th.getMessage());
        }
    }

    public static /* synthetic */ void a(af afVar, ai aiVar) {
        ai<T> aiVar2;
        Object objC;
        try {
            if (!gx.a()) {
                di.d(afVar.f71h, "network not available, using cached/default config");
                Object objC2 = afVar.c();
                afVar.b.set((T) objC2);
                a((ai<Object>) aiVar, objC2);
                afVar.c.set(false);
                while (true) {
                    ai<T> aiVarPoll = afVar.f73j.poll();
                    if (aiVarPoll == null) {
                        return;
                    } else {
                        aiVarPoll.a(afVar.b.get());
                    }
                }
            } else if (afVar.c.compareAndSet(false, true)) {
                di.a(afVar.f71h, "requesting config from network");
                if (afVar.e() != null) {
                    di.a(afVar.f71h, "network config request successful");
                    dq.a(afVar.f71h);
                    objC = afVar.b.get();
                } else {
                    objC = afVar.b.get();
                    if (objC == null) {
                        objC = afVar.c();
                        afVar.b.set((T) objC);
                    }
                }
                a((ai<Object>) aiVar, objC);
                afVar.c.set(false);
                while (true) {
                    ai<T> aiVarPoll2 = afVar.f73j.poll();
                    if (aiVarPoll2 == null) {
                        return;
                    } else {
                        aiVarPoll2.a(afVar.b.get());
                    }
                }
            } else {
                di.a(afVar.f71h, "request already in progress, adding callback to queue");
                if (aiVar != null) {
                    afVar.f73j.offer(aiVar);
                }
                afVar.c.set(false);
                while (true) {
                    ai<T> aiVarPoll3 = afVar.f73j.poll();
                    if (aiVarPoll3 == null) {
                        return;
                    } else {
                        aiVarPoll3.a(afVar.b.get());
                    }
                }
            }
        } catch (Throwable unused) {
            try {
                a((ai<Object>) aiVar, (Object) null);
                while (true) {
                    if (aiVar2 == null) {
                        return;
                    }
                }
            } finally {
                afVar.c.set(false);
                while (true) {
                    ai<T> aiVarPoll4 = afVar.f73j.poll();
                    if (aiVarPoll4 != null) {
                        aiVarPoll4.a(afVar.b.get());
                    }
                }
            }
        }
    }

    private String b(String str, JSONObject jSONObject) {
        String str2;
        String str3;
        try {
            dl dlVarA = a(str, jSONObject);
            if (dlVarA == null) {
                di.d(this.f71h, "failed to create config request for " + str);
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ib.a().a(this.f70g + "config_last_request_time", jCurrentTimeMillis);
            this.d.set(jCurrentTimeMillis);
            di.a(this.f71h, "saved last request time:" + jCurrentTimeMillis);
            dm dmVarA = dn.a(dlVarA);
            if (dmVarA == null) {
                di.d(this.f71h, "empty http response from " + str);
                return null;
            }
            int iC = dmVarA.c();
            di.a(this.f71h, "response code from " + str + ":" + iC);
            if (iC == 200) {
                String strA = dmVarA.a();
                di.a(this.f71h, "ori response=" + strA);
                if (TextUtils.isEmpty(strA)) {
                    str2 = this.f71h;
                    str3 = "response body is empty from " + str;
                } else {
                    try {
                        T tA = a(strA);
                        if (a(tA)) {
                            he.a(this.e, strA);
                            this.b.set(tA);
                            return strA;
                        }
                    } catch (Throwable th) {
                        di.e(this.f71h, "error parsing config from " + str + ":" + th.getMessage());
                        return null;
                    }
                }
                return null;
            }
            str2 = this.f71h;
            str3 = "response code is not 200 from " + str + ": " + iC;
            di.d(str2, str3);
            return null;
        } catch (Throwable th2) {
            di.e(this.f71h, "error sending request to " + str + ":" + th2.getMessage());
            return null;
        }
    }

    public final void a(ai<T> aiVar) {
        if (aiVar == null) {
            return;
        }
        ei.a().a(new ag(this, aiVar), ep.NETWORK);
    }

    public final void b(ai<T> aiVar) {
        this.f72i.set(true);
        a((ai) aiVar);
    }

    private static void a(ai<T> aiVar, T t) {
        if (aiVar != null) {
            aiVar.a(t);
        }
    }
}
