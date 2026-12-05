package cn.jiguang.aa;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.work.PeriodicWorkRequest;
import cn.jiguang.ah.d;
import cn.jiguang.ah.e;
import cn.jiguang.ar.u;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.r.f;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private long a;
    private long b;
    private final Map<String, Pair<InetAddress[], Long>> c;

    public static class a implements Callable<InetAddress[]> {
        private Context a;
        private String b;
        private b c;

        public a(Context context, String str, b bVar) {
            this.a = context;
            this.b = str;
            this.c = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0081  */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InetAddress[] call() {
            InetAddress[] inetAddressArr;
            InetAddress[] allByName;
            boolean z;
            String strA = d.a().a(this.b);
            long jA = e.a(this.a, 5);
            try {
                allByName = InetAddress.getAllByName(this.b);
                try {
                    e.a(this.a, 5, jA);
                    d.a().a(strA, 0);
                } catch (UnknownHostException e) {
                    e = e;
                    inetAddressArr = allByName;
                    e.a(this.a, 5, jA, -1, "UnknownHostException");
                    d.a().a(strA, 1);
                    f.i("DNSLoader", "dns resolve failed:" + e);
                    allByName = inetAddressArr;
                }
            } catch (UnknownHostException e2) {
                e = e2;
                inetAddressArr = null;
            }
            if (allByName == null || allByName.length <= 0) {
                return allByName;
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            int i3 = 0;
            for (InetAddress inetAddress : allByName) {
                if (i2 >= 3 || !(inetAddress instanceof Inet4Address)) {
                    if (i3 >= 3 || !(inetAddress instanceof Inet6Address)) {
                        z = false;
                    } else {
                        i3++;
                    }
                    if (z) {
                        arrayList.add(inetAddress);
                        sb.append(inetAddress.getHostAddress());
                        sb.append(",");
                    }
                    if (i2 != 3 && i3 == 3) {
                        break;
                    }
                } else {
                    i2++;
                }
                z = true;
                if (z) {
                    arrayList.add(inetAddress);
                    sb.append(inetAddress.getHostAddress());
                    sb.append(",");
                }
                if (i2 != 3) {
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            InetAddress[] inetAddressArr2 = (InetAddress[]) arrayList.toArray(new InetAddress[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            f.c("DNSLoader", "update dns cache url=" + this.b + " resolved=" + Arrays.toString(inetAddressArr2));
            this.c.c.put(this.b, new Pair(inetAddressArr2, Long.valueOf(jCurrentTimeMillis)));
            try {
                sb.deleteCharAt(sb.length() - 1);
                l.a(this.a, (g<?>[]) new g[]{g.b(this.b).a(sb.toString()), g.c(this.b).a(Long.valueOf(jCurrentTimeMillis))});
                return inetAddressArr2;
            } catch (Throwable unused) {
                return inetAddressArr2;
            }
        }
    }

    /* JADX INFO: renamed from: cn.jiguang.aa.b$b, reason: collision with other inner class name */
    public static final class C0010b {
        private static final b a = new b();
    }

    private b() {
        this.a = 36000000L;
        this.b = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;
        this.c = new HashMap();
    }

    private Pair<InetAddress[], Boolean> a(Context context, String str, long j2, long j3) {
        InetAddress[] inetAddressArrA;
        Pair<InetAddress[], Long> pair = this.c.get(str);
        boolean z = pair == null || pair.first == null;
        long jLongValue = ((Long) (z ? l.a(context, g.c(str)) : pair.second)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > j2 + jLongValue) {
            return null;
        }
        if (z) {
            inetAddressArrA = a(context, str);
            if (inetAddressArrA != null) {
                this.c.put(str, new Pair<>(inetAddressArrA, Long.valueOf(jLongValue)));
            }
        } else {
            inetAddressArrA = (InetAddress[]) pair.first;
        }
        if (inetAddressArrA != null) {
            return new Pair<>(inetAddressArrA, Boolean.valueOf(jCurrentTimeMillis > jLongValue + j3));
        }
        return null;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public java.net.InetAddress[] b(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static b a() {
        return C0010b.a;
    }

    public InetAddress a(Context context, String str, long j2, boolean z) {
        InetAddress[] inetAddressArrB = b(context, str, j2, z);
        if (inetAddressArrB == null || inetAddressArrB.length <= 0) {
            return null;
        }
        return inetAddressArrB[0];
    }

    private InetAddress a(String str) {
        if (u.g(str) || u.h(str)) {
            try {
                return InetAddress.getByName(str);
            } catch (UnknownHostException e) {
                f.i("DNSLoader", "dns resolve failed:" + e);
            }
        }
        return null;
    }

    private InetAddress[] a(Context context, String str) {
        String str2 = (String) l.a(context, g.b(str));
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String[] strArrSplit = str2.split(",");
        LinkedList linkedList = new LinkedList();
        for (String str3 : strArrSplit) {
            InetAddress inetAddressA = a(str3);
            if (inetAddressA != null) {
                linkedList.add(inetAddressA);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return (InetAddress[]) linkedList.toArray(new InetAddress[0]);
    }
}
