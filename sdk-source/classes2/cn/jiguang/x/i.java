package cn.jiguang.x;

import android.content.Context;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import cn.jiguang.ar.w;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i implements Callable<l> {
    private LinkedHashSet<g> a = new LinkedHashSet<>();
    private k b;

    public i(k kVar) {
        this.b = kVar;
    }

    private void b(p pVar, f fVar) {
        LinkedHashSet<g> linkedHashSetA = a(this.b.a);
        linkedHashSetA.removeAll(this.a);
        LinkedList linkedListA = w.a(linkedHashSetA);
        cn.jiguang.r.f.c("Sis", "main sis: default sis" + linkedListA);
        Iterator it = linkedListA.iterator();
        while (it.hasNext()) {
            if (a((g) it.next(), pVar, fVar)) {
                return;
            }
        }
        LinkedHashSet<g> linkedHashSetA2 = cn.jiguang.y.l.a().a(cn.jiguang.w.a.c(), 10000L);
        linkedListA.clear();
        if (linkedHashSetA2 != null) {
            linkedHashSetA2.removeAll(this.a);
            linkedListA = w.a(linkedHashSetA2);
        }
        cn.jiguang.r.f.c("Sis", "main sis: sis srv" + linkedListA);
        Iterator it2 = linkedListA.iterator();
        while (it2.hasNext() && !a((g) it2.next(), pVar, fVar)) {
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l call() {
        f fVar = new f();
        p pVar = new p(5, DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, null, "ss");
        a(pVar, fVar);
        cn.jiguang.r.f.c("Sis", "main sis: after host and last good, wait Result");
        Object objA = pVar.a(60000L);
        if (objA instanceof l) {
            return (l) objA;
        }
        b(pVar, fVar);
        cn.jiguang.r.f.c("Sis", "main sis: after default and srv, wait Result");
        Object objA2 = pVar.a(60000L);
        pVar.a(false);
        if (objA2 instanceof l) {
            return (l) objA2;
        }
        return null;
    }

    private LinkedHashSet<g> a(Context context) {
        LinkedHashSet<g> linkedHashSetC = g.c((String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aH()));
        return (linkedHashSetC == null || linkedHashSetC.isEmpty()) ? g.a(cn.jiguang.w.a.b()) : linkedHashSetC;
    }

    private void a(p pVar, f fVar) {
        LinkedHashSet<g> linkedHashSetA = g.a(cn.jiguang.w.a.a());
        linkedHashSetA.removeAll(this.a);
        boolean zD = cn.jiguang.ar.b.d(this.b.a);
        List listA = w.a(linkedHashSetA);
        if (zD) {
            listA = w.a((List<g>) listA);
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (a((g) it.next(), pVar, fVar)) {
                return;
            }
        }
        g gVarA = g.a((String) cn.jiguang.e.l.a(this.b.a, cn.jiguang.e.g.b(!zD)));
        StringBuilder sb = new StringBuilder();
        sb.append("main sis: last good sis ");
        sb.append(zD ? "v6" : "v4");
        sb.append(" address=");
        sb.append(gVarA);
        cn.jiguang.r.f.c("Sis", sb.toString());
        if (a(gVarA, pVar, fVar)) {
            return;
        }
        g gVarA2 = g.a((String) cn.jiguang.e.l.a(this.b.a, cn.jiguang.e.g.b(zD)));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("main sis: last good sis ");
        sb2.append(zD ? "v4" : "v6");
        sb2.append(" address=");
        sb2.append(gVarA2);
        cn.jiguang.r.f.c("Sis", sb2.toString());
        a(gVarA2, pVar, fVar);
    }

    private boolean a(g gVar, p pVar, f fVar) {
        if (pVar.a()) {
            return true;
        }
        if (gVar != null && gVar.a() && !this.a.contains(gVar)) {
            cn.jiguang.aa.b bVarA = cn.jiguang.aa.b.a();
            k kVar = this.b;
            InetAddress[] inetAddressArrB = bVarA.b(kVar.a, gVar.a, 3000L, kVar.a());
            if (inetAddressArrB != null && inetAddressArrB.length != 0) {
                for (InetAddress inetAddress : w.a(this.b.a, (LinkedList<InetAddress>) w.a((Collection) Arrays.asList(inetAddressArrB)))) {
                    if (pVar.a()) {
                        return true;
                    }
                    g gVar2 = new g(inetAddress, gVar.b);
                    if (!this.a.contains(gVar2) && fVar.a(gVar2)) {
                        this.a.add(gVar2);
                        pVar.a((Callable<?>) new o(this.b, pVar, fVar));
                        break;
                    }
                }
                this.a.add(gVar);
            }
        }
        return false;
    }
}
