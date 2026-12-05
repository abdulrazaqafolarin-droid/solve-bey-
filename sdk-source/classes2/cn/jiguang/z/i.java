package cn.jiguang.z;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.ar.n;
import cn.jiguang.ar.s;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.e.l;
import com.adjust.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i {
    private static int d;
    private final AtomicBoolean a;
    private final Map<cn.jiguang.x.g, Pair<Integer, cn.jiguang.ac.a>> b;
    private final Map<cn.jiguang.x.g, ConcurrentHashMap<Integer, c>> c;
    private Map<cn.jiguang.x.g, Long> e;
    private Map<String, LinkedHashSet<cn.jiguang.x.g>> f;

    public static final class a {
        private static final i a = new i();
    }

    public static class b extends cn.jiguang.ad.a implements Runnable {
        private Context a;
        private int d;
        private final Object e;
        private int f;

        public b(Context context, int i2, Object obj) {
            this.a = context;
            this.d = i2;
            this.e = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i2 = this.d;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            Object obj = this.e;
                            if (obj instanceof c) {
                                c cVar = (c) obj;
                                cn.jiguang.r.f.c("TcpReporter", "onResult, data=" + cVar + " code=" + this.f);
                                cn.jiguang.t.g.a(this.a, this.f, cVar.a, cVar.b, cVar.c, cVar.d, cVar.f316i, cVar.f317j);
                            }
                        }
                    } else if (this.e instanceof cn.jiguang.x.g) {
                        i.a().b(this.a, (cn.jiguang.x.g) this.e);
                    }
                } else if (this.e instanceof cn.jiguang.x.g) {
                    i.a().a(this.a, (cn.jiguang.x.g) this.e);
                }
            } catch (Throwable unused) {
            }
        }

        public b(Context context, Object obj) {
            this.a = context;
            this.e = obj;
        }

        @Override // cn.jiguang.ad.a
        public void a(Message message) {
            int i2 = message.what;
            if (i2 >= 60000) {
                if (this.e instanceof cn.jiguang.x.g) {
                    cn.jiguang.r.f.c("TcpReporter", "time to idle=" + this.e);
                    i.a().a(this.a, (cn.jiguang.x.g) this.e, 0);
                    return;
                }
                return;
            }
            if (i2 >= 50000) {
                Object obj = this.e;
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    cn.jiguang.r.f.c("TcpReporter", "onTimeout=" + cVar);
                    i.a().a(cVar.f, cVar.e);
                    i.a().a(this.a, cVar);
                }
            }
        }
    }

    public static class c {
        JSONObject a;
        public cn.jiguang.t.g.a b;
        File c;
        Set<String> d;
        int e = -1;
        cn.jiguang.x.g f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        LinkedHashSet<cn.jiguang.x.g> f314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        transient ReportCallBack f316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        transient String f317j;

        public String toString() {
            return "TcpReportData{types=" + this.d + ", seqId=" + this.e + ", ipPort=" + this.f + ", restUrls=" + this.f314g + '}';
        }
    }

    private i() {
        this.a = new AtomicBoolean(false);
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.e = new HashMap();
        this.f = new HashMap();
    }

    private static synchronized int b() {
        int i2;
        i2 = (d + 1) % 10000;
        d = i2;
        return i2;
    }

    private void c(Context context) {
        Map<String, LinkedHashSet<cn.jiguang.x.g>> map = this.f;
        if (map == null || map.isEmpty()) {
            String str = (String) l.a(context, cn.jiguang.e.g.aK());
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                a(new JSONObject(str));
            } catch (JSONException unused) {
            }
        }
    }

    public c a(Context context, JSONObject jSONObject, cn.jiguang.t.g.a aVar, File file, Set<String> set, ReportCallBack reportCallBack, String str) {
        c cVar = new c();
        cVar.a = jSONObject;
        cVar.b = aVar;
        cVar.c = file;
        cVar.d = set;
        cVar.e = b(context);
        cVar.f316i = reportCallBack;
        cVar.f317j = str;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c a(cn.jiguang.x.g gVar, int i2) {
        ConcurrentHashMap<Integer, c> concurrentHashMap;
        if (gVar == null || (concurrentHashMap = this.c.get(gVar)) == null) {
            return null;
        }
        c cVar = concurrentHashMap.get(Integer.valueOf(i2));
        concurrentHashMap.remove(Integer.valueOf(i2));
        return cVar;
    }

    public static synchronized int b(Context context) {
        int iIntValue;
        try {
            Integer numValueOf = (Integer) l.b(context, cn.jiguang.e.g.aB());
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(Math.abs(new SecureRandom().nextInt(10000)));
            }
            iIntValue = (numValueOf.intValue() + 1) % 10000;
            l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aB().a(Integer.valueOf(iIntValue))});
        } catch (Throwable th) {
            throw th;
        }
        return iIntValue;
    }

    private Set<cn.jiguang.x.g> b(Context context, Set<String> set, boolean z) {
        c(context);
        boolean zA = a(context, set);
        String str = z ? Constants.LARGE : Constants.NORMAL;
        if (zA) {
            str = "ssl";
        }
        if (set != null && !set.isEmpty()) {
            Iterator<String> it = set.iterator();
            LinkedHashSet<cn.jiguang.x.g> linkedHashSet = null;
            while (it.hasNext()) {
                LinkedHashSet<cn.jiguang.x.g> linkedHashSet2 = this.f.get(a(it.next(), zA, z));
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
        return this.f.get(str);
    }

    public static i a() {
        return a.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, cn.jiguang.x.g gVar) {
        cn.jiguang.ac.a aVar;
        cn.jiguang.r.f.c("TcpReporter", "socket at " + gVar + " is connected, deal with waiting request");
        ConcurrentHashMap<Integer, c> concurrentHashMap = this.c.get(gVar);
        Pair<Integer, cn.jiguang.ac.a> pair = this.b.get(gVar);
        if (pair == null) {
            return;
        }
        if (concurrentHashMap != null && (aVar = (cn.jiguang.ac.a) pair.second) != null && aVar.b()) {
            for (c cVar : concurrentHashMap.values()) {
                if (cVar != null && !cVar.f315h) {
                    a(context, ((Integer) pair.first).intValue(), aVar, gVar, cVar);
                }
            }
        }
        cn.jiguang.ad.b.a().b(((Integer) pair.first).intValue() + 60000, 31000L, new b(context, gVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00e2, code lost:
    
        if (r10 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00ea, code lost:
    
        if (r10 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:?, code lost:
    
        return "ssl";
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.lang.String r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.z.i.a(java.lang.String, boolean, boolean):java.lang.String");
    }

    private void b(Context context, cn.jiguang.x.g gVar, int i2) {
        if (gVar == null) {
            return;
        }
        try {
            InetAddress inetAddress = gVar.c;
            new cn.jiguang.x.k(context).a(3, inetAddress != null ? inetAddress.getHostAddress() : gVar.a, gVar.b, cn.jiguang.d.b.b(context), 0L, i2);
        } catch (Throwable unused) {
        }
        this.e.put(gVar, Long.valueOf(System.currentTimeMillis()));
    }

    private LinkedHashSet<cn.jiguang.x.g> a(Context context, Set<String> set, boolean z) {
        LinkedHashSet<cn.jiguang.x.g> linkedHashSet = new LinkedHashSet<>();
        cn.jiguang.x.g gVarA = cn.jiguang.x.g.a(cn.jiguang.w.a.d());
        if (gVarA == null || !gVarA.a()) {
            Set<cn.jiguang.x.g> setB = b(context, set, z);
            if (setB != null) {
                for (cn.jiguang.x.g gVar : setB) {
                    if (gVar != null && gVar.a()) {
                        linkedHashSet.add(gVar);
                    }
                }
            }
        } else {
            linkedHashSet.add(gVarA);
        }
        cn.jiguang.r.f.c("TcpReporter", "tcp report find urls=" + linkedHashSet);
        try {
            Iterator<Map.Entry<cn.jiguang.x.g, Long>> it = this.e.entrySet().iterator();
            while (it.hasNext()) {
                if (System.currentTimeMillis() - it.next().getValue().longValue() > 600000) {
                    it.remove();
                }
            }
            Iterator<cn.jiguang.x.g> it2 = this.e.keySet().iterator();
            while (it2.hasNext()) {
                linkedHashSet.remove(it2.next());
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.d("TcpReporter", "remove black tcp urls err", th);
        }
        cn.jiguang.r.f.c("TcpReporter", "tcp report find urls and remove black List Tcp Urls =" + linkedHashSet);
        return linkedHashSet;
    }

    private void b(Context context, c cVar, int i2) {
        cn.jiguang.t.g.a aVar;
        cn.jiguang.r.f.c("TcpReporter", "onBackendDecryptFailed: code=" + i2 + ", data=" + cVar);
        if (cVar == null || (aVar = cVar.b) == null) {
            a(context, cVar, i2);
            return;
        }
        if (aVar.f() != null && aVar.f().d() == 1) {
            a(context, cVar, i2);
            return;
        }
        if (aVar.f() == null) {
            a(context, cVar);
            return;
        }
        try {
            s.a.a(context, aVar.f().d());
            cn.jiguang.z.b.a(context, aVar);
            cn.jiguang.t.g.a aVarA = cn.jiguang.t.g.a.a(context, aVar.c(), cVar.d, true);
            if (aVarA == null) {
                a(context, cVar, i2);
            } else {
                cVar.b = aVarA;
                a(context, cVar);
            }
        } catch (Throwable th) {
            a(context, cVar, i2);
            cn.jiguang.r.f.d("TcpReporter", "Exception in onBackendDecryptFailed", th);
        }
    }

    public void a(Context context) {
        cn.jiguang.r.f.c("TcpReporter", "closeSocket sockets:" + this.b);
        Iterator<Map.Entry<cn.jiguang.x.g, Pair<Integer, cn.jiguang.ac.a>>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            cn.jiguang.x.g key = it.next().getKey();
            cn.jiguang.r.f.c("TcpReporter", "closeSocket IpPort:" + key);
            a(context, key, -3);
        }
    }

    private void a(Context context, int i2, cn.jiguang.ac.a aVar, cn.jiguang.x.g gVar, c cVar) {
        byte[] bArrA = a(context, cVar.b, cVar.e, cVar.d);
        if (bArrA == null || bArrA.length == 0) {
            cn.jiguang.r.f.c("TcpReporter", "package data failed, give up, data=" + cVar);
            a(context, cVar, -1);
            return;
        }
        cn.jiguang.ad.b.a().b(cVar.e + 50000, 15000L, new b(context, cVar));
        cVar.f315h = true;
        cn.jiguang.r.f.c("TcpReporter", "before send tcp data, socket(" + i2 + ") seqId=" + cVar.e + ", len=" + bArrA.length + ", ipPort=" + gVar);
        int iA = aVar.a(bArrA);
        StringBuilder sb = new StringBuilder();
        sb.append("after send tcp data, socket(");
        sb.append(i2);
        sb.append(") seqId=");
        sb.append(cVar.e);
        sb.append(", ssl=");
        sb.append(aVar instanceof cn.jiguang.ac.b);
        sb.append(", ");
        sb.append(iA == 0 ? "succeed" : "failed");
        cn.jiguang.r.f.c("TcpReporter", sb.toString());
        cn.jiguang.ah.c.a().b(aVar.f17h + ":" + aVar.f18i, cVar.d.toString(), bArrA.length);
        cn.jiguang.ad.b.a().b(i2 + 60000, 31000L, new b(context, gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f1  */
    public void a(Context context, cn.jiguang.x.g gVar) {
        cn.jiguang.ac.a aVar;
        String str;
        if (gVar == null) {
            return;
        }
        try {
            Pair<Integer, cn.jiguang.ac.a> pair = this.b.get(gVar);
            if (pair != null && (aVar = (cn.jiguang.ac.a) pair.second) != null && !aVar.b()) {
                cn.jiguang.r.f.c("TcpReporter", "socket(" + pair.first + ") start task running, ipPort=" + gVar);
                String strD = cn.jiguang.ah.d.a().d(gVar.a, gVar.b, aVar.f16g);
                int iA = aVar.a(gVar.a, gVar.b);
                cn.jiguang.r.f.c("TcpReporter", "start tcp report socket(" + pair.first + "):" + gVar + ", code: " + iA);
                if (iA != 0) {
                    a(context, gVar, 0);
                    cn.jiguang.ah.d.a().g(strD, iA);
                } else {
                    cn.jiguang.v.b.c(new b(context, 2, gVar));
                    cn.jiguang.ah.d.a().g(strD, 0);
                    b bVar = new b(context, gVar);
                    while (!this.a.get()) {
                        try {
                            a(context, aVar.a(), gVar);
                            cn.jiguang.ad.b.a().b(((Integer) pair.first).intValue() + 60000, 31000L, bVar);
                        } catch (f e) {
                            if (e.a != -997) {
                                cn.jiguang.r.f.i("TcpReporter", "recv failed with error:" + e);
                            }
                            a(context, gVar, 0);
                            if (this.a.get()) {
                                str = "Break receiving by wantStop";
                            } else {
                                str = "disconnected";
                            }
                            cn.jiguang.r.f.i("TcpReporter", str);
                        }
                    }
                }
                a(context, gVar, 0);
                if (this.a.get()) {
                    str = "Break receiving by wantStop";
                } else {
                    str = "disconnected";
                }
                cn.jiguang.r.f.i("TcpReporter", str);
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.b("TcpReporter", "socket exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, cn.jiguang.x.g gVar, int i2) {
        int iIntValue;
        StringBuilder sb;
        Pair<Integer, cn.jiguang.ac.a> pairRemove = this.b.remove(gVar);
        if (pairRemove != null) {
            iIntValue = ((Integer) pairRemove.first).intValue();
            w.a((Closeable) pairRemove.second);
            cn.jiguang.ad.b.a().b(60000 + iIntValue);
            cn.jiguang.r.f.c("TcpReporter", "closeSocket final");
        } else {
            iIntValue = 0;
        }
        ConcurrentHashMap<Integer, c> concurrentHashMapRemove = this.c.remove(gVar);
        if (i2 == 0 && !n.a()) {
            i2 = -2;
        }
        if (concurrentHashMapRemove == null || concurrentHashMapRemove.size() <= 0) {
            if (iIntValue > 0) {
                cn.jiguang.r.f.c("TcpReporter", "socket(" + iIntValue + ") at " + gVar + " is disconnected, no task left");
                return;
            }
            return;
        }
        if (i2 == 0) {
            sb = new StringBuilder();
            sb.append("socket(");
            sb.append(iIntValue);
            sb.append(") at ");
            sb.append(gVar);
            sb.append(" is disconnected, go on send waiting request");
        } else {
            sb = new StringBuilder();
            sb.append("socket(");
            sb.append(iIntValue);
            sb.append(") at ");
            sb.append(gVar);
            sb.append(" is disconnected, finish waiting request, code=");
            sb.append(i2);
        }
        cn.jiguang.r.f.c("TcpReporter", sb.toString());
        for (c cVar : concurrentHashMapRemove.values()) {
            if (cVar != null) {
                cn.jiguang.ad.b.a().b(cVar.e + 50000);
                if (i2 == 0) {
                    a(context, cVar);
                } else {
                    b bVar = new b(context, 3, cVar);
                    bVar.f = i2;
                    cn.jiguang.v.b.c(bVar);
                }
            }
        }
    }

    private synchronized void a(Context context, cn.jiguang.x.g gVar, c cVar) {
        String str;
        try {
            Pair<Integer, cn.jiguang.ac.a> pair = this.b.get(gVar);
            cn.jiguang.ac.a aVar = pair != null ? (cn.jiguang.ac.a) pair.second : null;
            boolean zA = a(context, cVar.d);
            if (aVar == null) {
                Object bVar = zA ? new cn.jiguang.ac.b(204800, 19) : new cn.jiguang.ac.c(204800, 19);
                int iB = b();
                this.b.put(gVar, new Pair<>(Integer.valueOf(iB), bVar));
                b bVar2 = new b(context, 1, gVar);
                if (zA || !cn.jiguang.x.c.g(context)) {
                    cn.jiguang.r.f.c("TcpReporter", "socket(" + iB + ") start task submitted to TCP_REPORT_TASK, ipPort=" + gVar);
                    str = "TCP_REPORT_TASK";
                } else {
                    cn.jiguang.r.f.c("TcpReporter", "socket(" + iB + ") start task submitted to FUTURE_TASK, ipPort=" + gVar);
                    str = "FUTURE_TASK";
                }
                cn.jiguang.aq.d.a(str, bVar2);
            } else if (aVar.b()) {
                a(context, ((Integer) pair.first).intValue(), aVar, gVar, cVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(Context context, c cVar) {
        cn.jiguang.x.g next;
        try {
            boolean z = cVar.f314g == null;
            if (z) {
                cn.jiguang.ad.b.a().a(context);
                cVar.f314g = a(context, cVar.d, a(cVar.b));
                cn.jiguang.r.f.c("TcpReporter", "tcp report begin=" + cVar);
            }
            if (!n.a()) {
                a(context, cVar, -2);
                return;
            }
            LinkedHashSet<cn.jiguang.x.g> linkedHashSet = cVar.f314g;
            if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
                Iterator<cn.jiguang.x.g> it = this.b.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (cVar.f314g.contains(next)) {
                        cn.jiguang.r.f.c("TcpReporter", "use exist ipPort=" + next);
                        break;
                    }
                }
                if (next == null) {
                    try {
                        Iterator<cn.jiguang.x.g> it2 = cVar.f314g.iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            cn.jiguang.r.f.c("TcpReporter", "use next ipPort=" + next);
                        } else {
                            a(context, cVar, -1);
                            cn.jiguang.r.f.c("TcpReporter", "use next no has ipPort ");
                            return;
                        }
                    } catch (Throwable th) {
                        a(context, cVar, -1);
                        cn.jiguang.r.f.c("TcpReporter", "use next no has ipPort err:" + th.getMessage());
                        return;
                    }
                }
                cVar.f = next;
                cVar.f314g.remove(next);
                if (z) {
                    cn.jiguang.ad.b.a().b(cVar.e + 50000, 15000L, new b(context, cVar));
                }
                ConcurrentHashMap<Integer, c> concurrentHashMap = this.c.get(next);
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    this.c.put(next, concurrentHashMap);
                }
                cVar.f315h = false;
                concurrentHashMap.put(Integer.valueOf(cVar.e), cVar);
                a(context, next, cVar);
                return;
            }
            a(context, cVar, -1);
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("TcpReporter", "tcp upload e:" + th2);
        }
    }

    private void a(Context context, c cVar, int i2) {
        ConcurrentHashMap<Integer, c> concurrentHashMap;
        cn.jiguang.x.g gVar = cVar.f;
        if (gVar != null && (concurrentHashMap = this.c.get(gVar)) != null) {
            concurrentHashMap.remove(Integer.valueOf(cVar.e));
        }
        cn.jiguang.ad.b.a().b(cVar.e + 50000);
        b bVar = new b(context, 3, cVar);
        bVar.f = i2;
        cn.jiguang.v.b.c(bVar);
    }

    private void a(Context context, ByteBuffer byteBuffer, cn.jiguang.x.g gVar) {
        if (byteBuffer != null) {
            try {
                if (byteBuffer.array() != null) {
                    cn.jiguang.r.f.c("TcpReporter", "Received bytes - len:" + byteBuffer.array().length + ", ipPort: " + gVar);
                    if (byteBuffer.array().length != 19) {
                        b(context, gVar, 1);
                        a(context, gVar, -1);
                        cn.jiguang.ah.c.a().c(gVar.toString(), "unknown_receive", byteBuffer.array().length);
                        return;
                    }
                    byte b2 = byteBuffer.get(2);
                    if (b2 != 4 && b2 != 0) {
                        cn.jiguang.r.f.i("TcpReporter", "wrong version " + ((int) b2));
                        b(context, gVar, 2);
                        a(context, gVar, -1);
                        cn.jiguang.ah.c.a().c(gVar.toString(), "unknown_receive", (long) byteBuffer.array().length);
                        return;
                    }
                    short s = byteBuffer.getShort(15);
                    short s2 = byteBuffer.getShort(17);
                    cn.jiguang.r.f.c("TcpReporter", "onResult seqId=" + ((int) s) + " code=" + ((int) s2));
                    cn.jiguang.ad.b.a().b(50000 + s);
                    c cVarA = a(gVar, s);
                    if (cVarA != null) {
                        if (s2 == 0) {
                            cn.jiguang.ah.c.a().c(gVar.toString(), cVarA.d.toString(), byteBuffer.array().length);
                            b bVar = new b(context, 3, cVarA);
                            bVar.f = s2;
                            cn.jiguang.v.b.c(bVar);
                            return;
                        }
                        if (s2 == 401) {
                            a(context, gVar, s2);
                            return;
                        } else if (s2 == 1015) {
                            b(context, cVarA, s2);
                            return;
                        } else {
                            a(context, cVarA);
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.i("TcpReporter", "tcp reporter onReceive err:" + th);
                return;
            }
        }
        cn.jiguang.r.f.i("TcpReporter", "onReceive buffer is null");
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
                        cn.jiguang.x.g gVarA = cn.jiguang.x.g.a(jSONArrayOptJSONArray.getString(i2));
                        if (gVarA != null && gVarA.a()) {
                            linkedHashSet.add(gVarA);
                        }
                    }
                }
                map.put(next, linkedHashSet);
            }
            if (map.isEmpty()) {
                return;
            }
            this.f = map;
        } catch (JSONException unused) {
        }
    }

    private boolean a(Context context, Set<String> set) {
        return cn.jiguang.x.c.g(context) && !(set != null && set.contains("sdk_jid") && set.size() == 1);
    }

    private static boolean a(cn.jiguang.t.g.a aVar) {
        if (aVar == null || aVar.d() == null) {
            return false;
        }
        byte[] bArrA = aVar.f() != null ? aVar.f().a() : null;
        return (aVar.d().length + 48) + (bArrA != null ? bArrA.length : 0) >= 30720;
    }

    private static byte[] a(Context context, long j2, String str, byte[] bArr) {
        byte[] bArrC = u.c(j2 + u.f(str) + u.c(bArr));
        if (bArrC == null) {
            return new byte[16];
        }
        if (bArrC.length == 16) {
            return bArrC;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArrC.length, 16));
        return bArr2;
    }

    private static byte[] a(Context context, cn.jiguang.t.g.a aVar, int i2, Set<String> set) {
        byte[] bArrD = aVar.d();
        if (bArrD == null || bArrD.length == 0) {
            return null;
        }
        int iD = aVar.f().d();
        byte[] bArrA = aVar.f().a();
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(bArrD.length + 48 + (bArrA != null ? bArrA.length : 0));
        bVar.b(0);
        bVar.a(4);
        int iA = bVar.a();
        bVar.a(0L);
        bVar.a(cn.jiguang.z.c.a().b());
        long jA = aVar.a();
        bVar.b(jA);
        bVar.a(a(context, jA, aVar.b(), bArrD));
        bVar.a(0);
        bVar.b(i2);
        bVar.a(aVar.e());
        bVar.a(0);
        bVar.a(iD);
        bVar.b(aVar.g());
        bVar.b(bArrA);
        if (bVar.a() + bArrD.length > 204800) {
            return null;
        }
        bVar.a(bArrD);
        bVar.a(bVar.a(), iA);
        return bVar.b();
    }
}
