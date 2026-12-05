package cn.jiguang.y;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.internal.JConstants;
import com.applovin.shadow.okhttp3.internal.http2.Settings;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class l {
    private long a;
    private long b;
    private final Map<String, Pair<LinkedHashSet<cn.jiguang.x.g>, Long>> c;

    public static class a implements Callable<LinkedHashSet<cn.jiguang.x.g>> {
        private String a;
        private l b;

        public a(String str, l lVar) {
            this.a = str;
            this.b = lVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LinkedHashSet<cn.jiguang.x.g> call() {
            LinkedHashSet<cn.jiguang.x.g> linkedHashSetA = l.a(this.a);
            if (linkedHashSetA != null && linkedHashSetA.size() > 0) {
                this.b.a(this.a, (Pair<LinkedHashSet<cn.jiguang.x.g>, Long>) new Pair(linkedHashSetA, Long.valueOf(System.currentTimeMillis())));
            }
            return linkedHashSetA;
        }
    }

    public static final class b {
        private static final l a = new l();
    }

    private l() {
        this.a = JConstants.DAY;
        this.b = 1800000L;
        this.c = new HashMap();
    }

    private Pair<LinkedHashSet<cn.jiguang.x.g>, Boolean> a(String str, long j2, long j3) {
        Object obj;
        Pair<LinkedHashSet<cn.jiguang.x.g>, Long> pair = this.c.get(str);
        boolean z = pair == null || (obj = pair.first) == null || ((LinkedHashSet) obj).size() == 0;
        long jLongValue = ((Long) (z ? cn.jiguang.e.l.a((Context) null, cn.jiguang.e.g.e(str)) : pair.second)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > jLongValue + j2) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z) {
            String str2 = (String) cn.jiguang.e.l.a((Context) null, cn.jiguang.e.g.d(str));
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : str2.split(",")) {
                    cn.jiguang.x.g gVarA = cn.jiguang.x.g.a(str3);
                    if (gVarA != null && gVarA.a()) {
                        linkedHashSet.add(gVarA);
                    }
                }
                this.c.put(str, new Pair<>(linkedHashSet, Long.valueOf(System.currentTimeMillis())));
            }
        } else {
            linkedHashSet = (LinkedHashSet) pair.first;
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return new Pair<>(linkedHashSet, Boolean.valueOf(jCurrentTimeMillis > jLongValue + j3));
    }

    private static byte[] b(String str) {
        return e.a(i.a(g.a(g.a(str), g.a), 33, 1)).c(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
    }

    public static l a() {
        return b.a;
    }

    public static LinkedHashSet<cn.jiguang.x.g> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrB = b(str);
            cn.jiguang.r.f.c("SRVLoader", "srv host:" + str);
            String strA = cn.jiguang.ah.d.a().a(str);
            LinkedHashSet<cn.jiguang.x.g> linkedHashSet = new LinkedHashSet<>();
            try {
                String[] strArrA = k.b().a();
                if (strArrA != null && strArrA.length != 0) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    cn.jiguang.aa.b bVarA = cn.jiguang.aa.b.a();
                    int length = strArrA.length;
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2;
                        InetAddress inetAddressA = bVarA.a((Context) null, strArrA[i2], 3000L, false);
                        if (inetAddressA != null) {
                            linkedHashSet2.add(inetAddressA);
                        }
                        i2 = i3 + 1;
                    }
                    Iterator it = linkedHashSet2.iterator();
                    while (it.hasNext()) {
                        try {
                            e eVar = new e(o.a(null, new InetSocketAddress((InetAddress) it.next(), 53), bArrB, System.currentTimeMillis() + 1000));
                            i iVarA = eVar.a();
                            if (iVarA == null) {
                                break;
                            }
                            for (h hVar : eVar.b(1)) {
                                if (hVar.d() == iVarA.g() && hVar.c() == iVarA.e() && hVar.b().equals(iVarA.d())) {
                                    Iterator itA = hVar.a();
                                    while (itA.hasNext()) {
                                        m mVar = (m) itA.next();
                                        if (mVar.j() > 0) {
                                            String string = mVar.k().toString();
                                            if (!TextUtils.isEmpty(string)) {
                                                if (string.endsWith(".")) {
                                                    string = string.substring(0, string.length() - 1);
                                                }
                                                cn.jiguang.x.g gVar = new cn.jiguang.x.g(string, mVar.j());
                                                if (gVar.a()) {
                                                    linkedHashSet.add(gVar);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (IOException e) {
                            cn.jiguang.r.f.i("SRVLoader", "tcp send to  err:" + e);
                        }
                    }
                    cn.jiguang.ah.d.a().a(strA, 0);
                    return linkedHashSet;
                }
                return linkedHashSet;
            } catch (Throwable th) {
                cn.jiguang.r.f.j("SRVLoader", "Get default ports error with Exception:" + th);
                cn.jiguang.ah.d.a().a(strA, 2);
            }
        } catch (IOException e2) {
            cn.jiguang.r.f.i("SRVLoader", "can't srv, create query:" + e2);
            return null;
        }
    }

    public LinkedHashSet<cn.jiguang.x.g> a(String str, long j2) {
        LinkedHashSet<cn.jiguang.x.g> linkedHashSet;
        StringBuilder sb;
        LinkedHashSet<cn.jiguang.x.g> linkedHashSet2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Pair<LinkedHashSet<cn.jiguang.x.g>, Boolean> pairA = a(str, this.a, this.b);
        if (pairA != null) {
            Object obj = pairA.first;
            linkedHashSet = (obj == null || ((LinkedHashSet) obj).size() <= 0) ? null : (LinkedHashSet) pairA.first;
            if (!((Boolean) pairA.second).booleanValue()) {
                return linkedHashSet;
            }
        } else {
            linkedHashSet = null;
        }
        FutureTask futureTask = new FutureTask(new a(str, this));
        cn.jiguang.v.b.d(futureTask);
        if (j2 == 0) {
            sb = new StringBuilder();
        } else {
            try {
                linkedHashSet2 = (LinkedHashSet) futureTask.get(j2, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                cn.jiguang.r.f.i("SRVLoader", "run futureTask e:" + th);
            }
            if (linkedHashSet2 != null && linkedHashSet2.size() > 0) {
                cn.jiguang.r.f.c("SRVLoader", "use resolved result=" + linkedHashSet2);
                return linkedHashSet2;
            }
            sb = new StringBuilder();
        }
        sb.append("use cache=");
        sb.append(linkedHashSet);
        cn.jiguang.r.f.c("SRVLoader", sb.toString());
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Pair<LinkedHashSet<cn.jiguang.x.g>, Long> pair) {
        Object obj = pair.first;
        if (obj == null || ((LinkedHashSet) obj).size() <= 0 || pair.second == null) {
            return;
        }
        this.c.put(str, pair);
        StringBuilder sb = new StringBuilder();
        Iterator it = ((LinkedHashSet) pair.first).iterator();
        while (it.hasNext()) {
            sb.append(((cn.jiguang.x.g) it.next()).toString());
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        cn.jiguang.e.l.a((Context) null, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.d(str).a(sb.toString()), cn.jiguang.e.g.e(str).a((Long) pair.second)});
    }
}
