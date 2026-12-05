package cn.jiguang.commons.a;

import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class au {
    private List<Integer> a;
    private List<String> b;
    private ConcurrentHashMap<Integer, i> c;
    private List<Integer> d;

    private au() {
        this.a = new ArrayList(aj.d);
        this.b = new ArrayList();
        this.c = new ConcurrentHashMap<>();
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(1106);
    }

    public static int a(String str) {
        Integer num = aj.b.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public static long b(String str) {
        Long l = aj.c.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public /* synthetic */ au(byte b) {
        this();
    }

    private i b(int i2) {
        return (i) hs.a((ConcurrentHashMap<Integer, V>) this.c, Integer.valueOf(i2), (Callable) new av(this, i2));
    }

    public final long a(String str, int i2, long j2) {
        try {
            q qVarA = ap.e().a(i2);
            if (qVarA == null) {
                di.a("DataCollectionController", "tag:" + str + " scd:" + i2 + " no config, delay:" + (j2 / 1000) + CmcdData.Factory.STREAMING_FORMAT_SS);
                return j2;
            }
            long jA = qVarA.a();
            if (this.b.contains(str)) {
                jA = 0;
            } else {
                this.b.add(str);
            }
            long j3 = jA + j2;
            di.a("DataCollectionController", "tag:" + str + " scd:" + i2 + " calc delay:" + (j3 / 1000) + "s (cold:" + (jA / 1000) + "s + extra:" + (j2 / 1000) + "s)");
            return j3;
        } catch (Throwable th) {
            di.e("DataCollectionController", "calc task delay failed, tag:" + str + " scd:" + i2 + ", err:" + th.getMessage());
            return j2;
        }
    }

    public static au a() {
        return aw.a;
    }

    private boolean b(int i2, q qVar) {
        long jB = qVar.b();
        if (jB <= 0) {
            return true;
        }
        i iVarB = b(i2);
        synchronized (iVarB) {
            try {
                int i3 = iVarB.e;
                if (i3 >= jB) {
                    di.a("DataCollectionController", "scd:" + i2 + " count limited:" + iVarB.e + "/" + jB);
                    return false;
                }
                iVarB.e = i3 + 1;
                di.a("DataCollectionController", "scd:" + i2 + " count check ok:" + iVarB.e + "/" + jB);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean b(int i2, boolean z) {
        try {
            if (z) {
                ec.b().a(i2, 3009);
                return true;
            }
            q qVarA = ap.e().a(i2);
            if (qVarA == null) {
                di.a("DataCollectionController", "scd:" + i2 + " disabled");
                ec.b().a(i2, 3010);
                return false;
            }
            if (a(qVarA)) {
                ec.b().a(i2, 3011);
                return false;
            }
            if (!b(qVarA)) {
                di.a("DataCollectionController", "scd:" + i2 + " not fg");
                ec.b().a(i2, 3012);
                return false;
            }
            if (!a(i2, qVarA)) {
                ec.b().a(i2, 3013);
                return false;
            }
            if (!b(i2, qVarA)) {
                ec.b().a(i2, 3014);
                return false;
            }
            di.a("DataCollectionController", "scd:" + i2 + ",allow");
            ec.b().a(i2, 3015);
            return true;
        } catch (Throwable th) {
            di.d("DataCollectionController", "scd:" + i2 + ",svc err=" + th.getMessage());
            return false;
        }
    }

    public final Object a(int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        try {
            if (!bf.a.c()) {
                di.a("DataCollectionController", "scd:" + i2 + ",no_auth");
                return Boolean.FALSE;
            }
            if (z && !ar.a().a(i2)) {
                di.a("DataCollectionController", "scd:" + i2 + ",usr=f");
                return Boolean.FALSE;
            }
            q qVarA = ap.e().a(i2);
            if (qVarA == null) {
                di.a("DataCollectionController", "scd:" + i2 + " disabled");
                return Boolean.FALSE;
            }
            if (z2 && a(qVarA)) {
                return Boolean.FALSE;
            }
            if (z3 && !b(qVarA)) {
                return Boolean.FALSE;
            }
            if (!z4 || a(i2, qVarA)) {
                return (!z5 || b(i2, qVarA)) ? Boolean.TRUE : Boolean.FALSE;
            }
            return Boolean.FALSE;
        } catch (Throwable th) {
            di.d("DataCollectionController", "scd:" + i2 + ",all err=" + th.getMessage());
            return Boolean.FALSE;
        }
    }

    private static boolean b(q qVar) {
        boolean zB = bf.a.b();
        di.a("DataCollectionController", "fg check:" + zB);
        return zB || qVar.g() != 0;
    }

    public final boolean a(int i2) {
        return a(1037, false);
    }

    private boolean a(int i2, q qVar) {
        String str;
        StringBuilder sb;
        String str2;
        int iH = qVar.h();
        if (iH == 0) {
            str = "DataCollectionController";
            sb = new StringBuilder("scd:");
            sb.append(i2);
            str2 = " freq 0";
        } else {
            i iVarB = b(i2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (iH != -1) {
                if (iH <= 0) {
                    return true;
                }
                synchronized (iVarB) {
                    try {
                        long jAbs = Math.abs(jCurrentTimeMillis - iVarB.c);
                        long j2 = jAbs / 1000;
                        long j3 = iH / 1000;
                        if (jAbs < iH) {
                            di.a("DataCollectionController", "scd:" + i2 + " freq check: elapsed:" + j2 + "s, limit:" + j3 + "s, result:skip");
                            return false;
                        }
                        iVarB.c = jCurrentTimeMillis;
                        di.a("DataCollectionController", "scd:" + i2 + " freq check: elapsed:" + j2 + "s, limit:" + j3 + "s, result:allow");
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (iVarB.d.compareAndSet(false, true)) {
                str = "DataCollectionController";
                sb = new StringBuilder("scd:");
                sb.append(i2);
                str2 = " freq -1 check ok";
            } else {
                di.a("DataCollectionController", "scd:" + i2 + " freq -1 collected");
                return false;
            }
        }
        sb.append(str2);
        di.a(str, sb.toString());
        return true;
    }

    public final boolean a(int i2, boolean z) {
        try {
            if (!bf.a.c()) {
                di.a("DataCollectionController", "scd:" + i2 + ",no_auth");
                ec.b().a(i2, 3007);
                return false;
            }
            if (ar.a().a(i2)) {
                return b(i2, z);
            }
            di.a("DataCollectionController", "scd:" + i2 + ",usr=f");
            ec.b().a(i2, 3008);
            return false;
        } catch (Throwable th) {
            di.d("DataCollectionController", "scd:" + i2 + ",err=" + th.getMessage());
            return false;
        }
    }

    public final boolean a(q qVar) {
        int iC = qVar.c();
        long jE = qVar.e();
        if (this.d.contains(Integer.valueOf(iC))) {
            jE = Math.max(jE, 604800000L);
        }
        if (jE <= 0) {
            return false;
        }
        be unused = bf.a;
        long jK = be.k();
        if (jK <= 0) {
            di.a("DataCollectionController", "scd:" + iC + " server time <=0,value=" + jK + "result: in rpp");
            return true;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - jK);
        long j2 = jAbs / 1000;
        long j3 = jE / 1000;
        boolean z = jAbs < jE;
        if (z) {
            di.a("DataCollectionController", "scd:" + iC + " elapsed:" + j2 + "s, limit:" + j3 + "s, result: in rpp");
        }
        return z;
    }

    public final boolean a(String str, long j2) {
        int iA = a(str);
        if (iA == -1) {
            di.a("TopicManager", str + " no config mapping, skip");
            return false;
        }
        try {
            if (!bf.a.c()) {
                di.a("TopicManager", str + " scd:" + iA + ",no_auth");
                ec.b().a(iA, 3007);
                return false;
            }
            if (!ar.a().a(iA)) {
                di.a("TopicManager", str + " scd:" + iA + ",usr=f");
                ec.b().a(iA, 3008);
                return false;
            }
            q qVarA = ap.e().a(iA);
            if (qVarA == null) {
                di.a("TopicManager", str + " scd:" + iA + " disabled");
                ec.b().a(iA, 3010);
                return false;
            }
            if (a(qVarA)) {
                di.a("TopicManager", str + " scd:" + iA + " in rpp");
                ec.b().a(iA, 3011);
                return false;
            }
            long jB = a.b(str);
            long jF = qVarA.f() > 0 ? qVarA.f() : JConstants.DAY;
            boolean z = true;
            if (jB == 0) {
                di.a("TopicManager", str + " scd:" + iA + " interval:first,allow");
                ec.b().a(iA, 3015);
                return true;
            }
            long jAbs = Math.abs(j2 - jB);
            if (jAbs <= jF) {
                z = false;
            }
            long j3 = jAbs / 1000;
            long j4 = jF / 1000;
            if (z) {
                di.a("TopicManager", str + " scd:" + iA + " elapsed:" + j3 + "s,limit:" + j4 + "s,allow");
                ec.b().a(iA, 3015);
            } else {
                di.a("TopicManager", str + " scd:" + iA + " elapsed:" + j3 + "s,limit:" + j4 + "s,skip");
                ec.b().a(iA, 3016);
            }
            return z;
        } catch (Throwable th) {
            di.d("DataCollectionController", "shouldCollectTopic failed: " + th.getMessage());
            return false;
        }
    }
}
