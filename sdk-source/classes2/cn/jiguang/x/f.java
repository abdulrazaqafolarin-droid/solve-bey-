package cn.jiguang.x;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private LinkedHashSet<g> a = new LinkedHashSet<>();
    private LinkedHashSet<g> b = new LinkedHashSet<>();
    private List<Boolean> c = new ArrayList();

    public g a(int i2) {
        g gVarA;
        List<Boolean> list;
        Boolean bool;
        cn.jiguang.r.f.c("IpPool", "current ipv4List=" + this.a + " ipv6List=" + this.b);
        if (i2 == 0) {
            gVarA = a(false, false);
        } else if (i2 == 1) {
            gVarA = a(false, true);
        } else if (i2 != 2) {
            gVarA = i2 != 3 ? null : a(true, false);
        } else {
            gVarA = a(true, true);
        }
        cn.jiguang.r.f.c("IpPool", "get ipPort=" + gVarA);
        if (gVarA != null) {
            InetAddress inetAddress = gVarA.c;
            if (inetAddress instanceof Inet4Address) {
                list = this.c;
                bool = Boolean.FALSE;
            } else if (inetAddress instanceof Inet6Address) {
                list = this.c;
                bool = Boolean.TRUE;
            }
            list.add(bool);
        }
        return gVarA;
    }

    private g a(boolean z, boolean z2) {
        LinkedHashSet<g> linkedHashSet;
        LinkedHashSet<g> linkedHashSet2 = z ? this.b : this.a;
        if (z2) {
            linkedHashSet = null;
        } else {
            linkedHashSet = z ? this.a : this.b;
        }
        return (g) ((linkedHashSet == null || linkedHashSet.isEmpty() || !(linkedHashSet2 == null || linkedHashSet2.isEmpty() || a(z))) ? a(linkedHashSet2) : a(linkedHashSet));
    }

    private static <T> T a(Collection<T> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        Iterator<T> it = collection.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    public void a() {
        try {
            this.a.clear();
            this.b.clear();
        } catch (Throwable unused) {
        }
    }

    public boolean a(g gVar) {
        LinkedHashSet<g> linkedHashSet;
        if (gVar == null || !gVar.a()) {
            return false;
        }
        InetAddress inetAddress = gVar.c;
        if (inetAddress instanceof Inet4Address) {
            linkedHashSet = this.a;
        } else {
            if (!(inetAddress instanceof Inet6Address)) {
                return false;
            }
            linkedHashSet = this.b;
        }
        return linkedHashSet.add(gVar);
    }

    private boolean a(boolean z) {
        if (this.c.size() < 2) {
            return false;
        }
        for (int size = this.c.size() - 1; size >= this.c.size() - 2; size--) {
            if (this.c.get(size).booleanValue() != z) {
                return false;
            }
        }
        return true;
    }
}
