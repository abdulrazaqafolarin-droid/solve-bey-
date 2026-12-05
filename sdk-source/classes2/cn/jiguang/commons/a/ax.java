package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ax {
    private Object b(int i2, boolean z, Object... objArr) {
        Object objB = x.a().b(i2);
        if (a(i2, objB)) {
            return objB;
        }
        Object objC = x.a().c(i2);
        return a(i2, objC) ? objC : d(i2, z, objArr);
    }

    private Object c(int i2, boolean z, Object... objArr) {
        StringBuilder sb;
        String str;
        Object objD = d(i2, z, objArr);
        if (id.b(objD)) {
            return objD;
        }
        i iVarA = x.a().a(i2);
        if (iVarA != null) {
            Object objD2 = iVarA.d();
            if (id.b(objD2)) {
                di.a("DataCollectionStrategy", "ds:" + i2 + ",fallback=mem");
                return objD2;
            }
            sb = new StringBuilder("ds:");
            sb.append(i2);
            str = ",cache_invalid";
        } else {
            sb = new StringBuilder("ds:");
            sb.append(i2);
            str = ",no_cache";
        }
        sb.append(str);
        di.a("DataCollectionStrategy", sb.toString());
        return null;
    }

    private static Object d(int i2, boolean z, Object... objArr) {
        return ba.a().a(i2, z, objArr);
    }

    public final Object a(int i2, boolean z, Object... objArr) {
        try {
            if (at.a(i2)) {
                return null;
            }
            di.a("DataCollectionStrategy", "ds:" + i2 + ",cmd=" + z);
            if (z) {
                di.a("DataCollectionStrategy", "ds:" + i2 + ",direct");
                return ba.a().a(i2, z, objArr);
            }
            be unused = bf.a;
            if (ib.a().b("init_state_block_enable", true) && ib.a().b("init_state", -1) == 3) {
                di.a("DataCollectionStrategy", "ds:" + i2 + ",blocked,aux");
                return null;
            }
            int iA = aj.a(i2);
            di.a("DataCollectionStrategy", "ds:" + i2 + ",s=" + iA);
            if (iA == 1) {
                return b(i2, z, objArr);
            }
            if (iA == 2) {
                Object objB = x.a().b(i2);
                if (!id.b(objB)) {
                    objB = x.a().d(i2);
                    if (!id.b(objB)) {
                        return d(i2, z, objArr);
                    }
                }
                return objB;
            }
            if (iA != 3 && iA != 4) {
                di.d("DataCollectionStrategy", "ds:" + i2 + ",unknown s=" + iA);
                return b(i2, z, objArr);
            }
            return c(i2, z, objArr);
        } catch (Throwable th) {
            di.d("DataCollectionStrategy", "ds:" + i2 + ",err=" + th.getMessage());
            return null;
        }
    }

    private static boolean a(int i2, Object obj) {
        return (i2 == 1900 && (obj instanceof String)) ? bw.a((String) obj) : id.b(obj);
    }
}
