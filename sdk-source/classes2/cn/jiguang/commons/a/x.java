package cn.jiguang.commons.a;

import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class x {
    private final ConcurrentHashMap<Integer, i> a;
    private z b;

    private x() {
        this.b = new z();
        this.a = new ConcurrentHashMap<>();
    }

    private static long a(int i2, long j2) {
        try {
            q qVarA = ap.e().a(i2);
            if (qVarA == null) {
                return j2;
            }
            long jI = qVarA.i();
            return jI < 0 ? j2 : jI;
        } catch (Throwable th) {
            di.a("CacheManager", "exp err:" + i2, th);
            return j2;
        }
    }

    private Object e(int i2) {
        try {
            String strA = he.a(i2);
            String strB = he.b(strA);
            if (TextUtils.isEmpty(strB)) {
                di.a("CacheManager", "file empty:" + i2);
                return null;
            }
            i iVarA = a(String.valueOf(i2));
            if (iVarA == null || !iVarA.a()) {
                he.a(strA);
                ib.a().a(String.valueOf(i2));
                di.a("CacheManager", "file expired:" + i2);
                return null;
            }
            i iVar = this.a.get(Integer.valueOf(i2));
            if (iVar != null) {
                iVar.a(strB, iVarA.a, iVarA.b);
            } else {
                this.a.put(Integer.valueOf(i2), new i(strB, iVarA.a, iVarA.b));
            }
            di.a("CacheManager", "file valid:" + i2);
            return strB;
        } catch (Throwable th) {
            di.d("CacheManager", "file cache err:" + i2 + ":" + th.getMessage());
            return null;
        }
    }

    public final Object b(int i2) {
        try {
            i iVar = this.a.get(Integer.valueOf(i2));
            if (iVar == null || !iVar.a()) {
                if (iVar == null || iVar.a()) {
                    return null;
                }
                this.a.remove(Integer.valueOf(i2));
                if (1100 != i2 && 1110 != i2) {
                    return null;
                }
                gr.b(String.valueOf(i2));
                return null;
            }
            if (1100 == i2 || 1110 == i2) {
                List<n> listA = gr.a(i2);
                if (!id.b(listA)) {
                    return null;
                }
                di.a("CacheManager", "get:" + i2 + ":mem");
                return listA;
            }
            Object objD = iVar.d();
            if (!id.b(objD)) {
                return null;
            }
            di.a("CacheManager", "get:" + i2 + ":mem");
            return objD;
        } catch (Throwable th) {
            di.d("CacheManager", "mem err:" + i2 + ":" + th.getMessage());
            return null;
        }
    }

    public final Object c(int i2) {
        try {
            i iVarA = a(String.valueOf(i2));
            if (iVarA == null || !iVarA.a()) {
                ib.a().a(String.valueOf(i2));
                return null;
            }
            Object objD = iVarA.d();
            if (!id.b(objD)) {
                return null;
            }
            this.a.put(Integer.valueOf(i2), iVarA);
            di.a("CacheManager", "get:" + i2 + ":sp");
            return objD;
        } catch (Throwable th) {
            di.d("CacheManager", "sp err:" + i2 + ":" + th.getMessage());
            return null;
        }
    }

    public final Object d(int i2) {
        Object objE;
        String str;
        if (i2 == 1100 || i2 == 1110) {
            objE = null;
        } else {
            try {
                objE = e(i2);
            } catch (Throwable th) {
                di.d("CacheManager", "file err:" + i2 + ":" + th.getMessage());
                return null;
            }
        }
        if (objE != null) {
            str = "get:" + i2 + ":file";
        } else {
            str = "miss:" + i2 + ":file";
        }
        di.a("CacheManager", str);
        return objE;
    }

    public /* synthetic */ x(byte b) {
        this();
    }

    private void b(int i2, Object obj, long j2, long j3) {
        try {
            i iVar = this.a.get(Integer.valueOf(i2));
            if (iVar != null) {
                iVar.a(obj, j2, j3);
            } else {
                this.a.put(Integer.valueOf(i2), new i(obj, j2, j3));
            }
        } catch (Throwable th) {
            di.d("CacheManager", "mem update err:" + i2 + ":" + th.getMessage());
        }
    }

    public final i a(int i2) {
        return this.a.get(Integer.valueOf(i2));
    }

    private static i a(String str) {
        try {
            String strC = ib.a().c(str, null);
            if (!TextUtils.isEmpty(strC)) {
                return i.a(strC);
            }
        } catch (Throwable th) {
            di.d("CacheManager", "read sp err:" + str + ":" + th.getMessage());
        }
        return null;
    }

    public static x a() {
        return aa.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final void a(int i2, Object obj) {
        String str;
        String str2;
        x xVar = this;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iA = aj.a(i2);
            long jA = a(i2, xVar.b.c);
            try {
                if (iA == 0) {
                    a(i2, obj, jA, jCurrentTimeMillis);
                    return;
                }
                if ((i2 == 1100 || i2 == 1110) && iA == 2) {
                    try {
                        i iVar = xVar.a.get(Integer.valueOf(i2));
                        if (iVar != null) {
                            iVar.a(null, jA, jCurrentTimeMillis);
                            str2 = ":";
                        } else {
                            str2 = ":";
                            try {
                                xVar.a.put(Integer.valueOf(i2), new i(null, jA, jCurrentTimeMillis));
                            } catch (Throwable th) {
                                th = th;
                                str = str2;
                                di.d("CacheManager", "update cache err:" + i2 + str + th.getMessage());
                            }
                        }
                        ib ibVarA = ib.a();
                        String strValueOf = String.valueOf(i2);
                        ibVarA.a(strValueOf, new i(null, jA, jCurrentTimeMillis).c());
                        xVar = strValueOf;
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = ":";
                    }
                } else {
                    str2 = ":";
                    xVar = xVar;
                }
                if (iA == 1) {
                    a(i2, obj, jA, jCurrentTimeMillis);
                    return;
                }
                if (iA != 2) {
                    if (iA == 3 || iA == 4) {
                        b(i2, obj, jA, jCurrentTimeMillis);
                        return;
                    } else {
                        a(i2, obj, jA, jCurrentTimeMillis);
                        return;
                    }
                }
                try {
                    y yVar = new y((byte) 0);
                    yVar.a(i2, obj, jA, jCurrentTimeMillis);
                    if (ei.a().a(yVar, ep.DEVICE_INFO)) {
                        return;
                    }
                    di.d("CacheManager", "set bulk submit failed: cid=" + i2);
                    return;
                } catch (Throwable th3) {
                    StringBuilder sb = new StringBuilder("set bulk err: cid=");
                    sb.append(i2);
                    sb.append(str2);
                    sb.append(th3.getMessage());
                    di.d("CacheManager", sb.toString());
                    return;
                }
            } catch (Throwable th4) {
                th = th4;
                str = xVar;
            }
        } catch (Throwable th5) {
            th = th5;
            str = ":";
        }
        di.d("CacheManager", "update cache err:" + i2 + str + th.getMessage());
    }

    private void a(int i2, Object obj, long j2, long j3) {
        try {
            i iVar = this.a.get(Integer.valueOf(i2));
            if (iVar != null) {
                iVar.a(obj, j2, j3);
            } else {
                i iVar2 = new i(obj, j2, j3);
                this.a.put(Integer.valueOf(i2), iVar2);
                iVar = iVar2;
            }
            ib.a().a(String.valueOf(i2), iVar.b());
        } catch (Throwable th) {
            di.d("CacheManager", "sp+mem update err:" + i2 + ":" + th.getMessage());
        }
    }
}
