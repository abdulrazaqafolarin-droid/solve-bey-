package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: OkHttpClient.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class v implements Cloneable {
    static final List<w> A = com.mbridge.msdk.thrid.okhttp.internal.c.a(w.HTTP_2, w.HTTP_1_1);
    static final List<j> B = com.mbridge.msdk.thrid.okhttp.internal.c.a(j.h, j.j);
    final m a;

    @Nullable
    final Proxy b;
    final List<w> c;
    final List<j> d;
    final List<t> e;
    final List<t> f;
    final o.c g;
    final ProxySelector h;
    final l i;
    final SocketFactory j;
    final SSLSocketFactory k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.tls.c f611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final HostnameVerifier f612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final f f613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.b f614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.b f615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final i f616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final n f617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final boolean f618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final boolean f619t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final boolean f620u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f621v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f622w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f624y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f625z;

    /* JADX INFO: compiled from: OkHttpClient.java */
    public static class a extends com.mbridge.msdk.thrid.okhttp.internal.a {
        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(r.a aVar, String str) {
            aVar.a(str);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void b(i iVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
            iVar.b(cVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(r.a aVar, String str, String str2) {
            aVar.b(str, str2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public boolean a(i iVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
            return iVar.a(cVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public com.mbridge.msdk.thrid.okhttp.internal.connection.c a(i iVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c0 c0Var) {
            return iVar.a(aVar, gVar, c0Var);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public boolean a(com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.a aVar2) {
            return aVar.a(aVar2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public Socket a(i iVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar) {
            return iVar.a(aVar, gVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public com.mbridge.msdk.thrid.okhttp.internal.connection.d a(i iVar) {
            return iVar.e;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public int a(a0.a aVar) {
            return aVar.c;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(j jVar, SSLSocket sSLSocket, boolean z2) {
            jVar.a(sSLSocket, z2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        @Nullable
        public IOException a(d dVar, @Nullable IOException iOException) {
            return ((x) dVar).a(iOException);
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.java */
    public static final class b {
        m a;

        @Nullable
        Proxy b;
        List<w> c;
        List<j> d;
        final List<t> e;
        final List<t> f;
        o.c g;
        ProxySelector h;
        l i;
        SocketFactory j;

        @Nullable
        SSLSocketFactory k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        com.mbridge.msdk.thrid.okhttp.internal.tls.c f626l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        HostnameVerifier f627m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        f f628n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.b f629o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.b f630p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f631q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        n f632r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f633s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f634t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f635u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f636v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f637w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f638x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f639y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f640z;

        public b() {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.a = new m();
            this.c = v.A;
            this.d = v.B;
            this.g = o.factory(o.NONE);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.h = proxySelector;
            if (proxySelector == null) {
                this.h = new com.mbridge.msdk.thrid.okhttp.internal.proxy.a();
            }
            this.i = l.a;
            this.j = SocketFactory.getDefault();
            this.f627m = com.mbridge.msdk.thrid.okhttp.internal.tls.d.a;
            this.f628n = f.c;
            com.mbridge.msdk.thrid.okhttp.b bVar = com.mbridge.msdk.thrid.okhttp.b.a;
            this.f629o = bVar;
            this.f630p = bVar;
            this.f631q = new i();
            this.f632r = n.a;
            this.f633s = true;
            this.f634t = true;
            this.f635u = true;
            this.f636v = 0;
            this.f637w = 10000;
            this.f638x = 10000;
            this.f639y = 10000;
            this.f640z = 0;
        }

        public b a(long j, TimeUnit timeUnit) {
            this.f636v = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b b(long j, TimeUnit timeUnit) {
            this.f637w = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b c(long j, TimeUnit timeUnit) {
            this.f640z = com.mbridge.msdk.thrid.okhttp.internal.c.a("interval", j, timeUnit);
            return this;
        }

        public b d(long j, TimeUnit timeUnit) {
            this.f638x = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b e(long j, TimeUnit timeUnit) {
            this.f639y = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j, timeUnit);
            return this;
        }

        public b a(n nVar) {
            if (nVar == null) {
                throw new NullPointerException("dns == null");
            }
            this.f632r = nVar;
            return this;
        }

        public b b(boolean z2) {
            this.f635u = z2;
            return this;
        }

        public b a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f627m = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        public b a(i iVar) {
            if (iVar != null) {
                this.f631q = iVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        public b a(boolean z2) {
            this.f634t = z2;
            return this;
        }

        public b a(m mVar) {
            if (mVar != null) {
                this.a = mVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b a(List<w> list) {
            ArrayList arrayList = new ArrayList(list);
            w wVar = w.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(wVar) && !arrayList.contains(w.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(wVar) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (!arrayList.contains(w.HTTP_1_0)) {
                if (!arrayList.contains(null)) {
                    arrayList.remove(w.SPDY_3);
                    this.c = Collections.unmodifiableList(arrayList);
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null");
            }
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
        }

        public b a(o oVar) {
            if (oVar != null) {
                this.g = o.factory(oVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public v a() {
            return new v(this);
        }

        public b(v vVar) {
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            this.a = vVar.a;
            this.b = vVar.b;
            this.c = vVar.c;
            this.d = vVar.d;
            arrayList.addAll(vVar.e);
            arrayList2.addAll(vVar.f);
            this.g = vVar.g;
            this.h = vVar.h;
            this.i = vVar.i;
            this.j = vVar.j;
            this.k = vVar.k;
            this.f626l = vVar.f611l;
            this.f627m = vVar.f612m;
            this.f628n = vVar.f613n;
            this.f629o = vVar.f614o;
            this.f630p = vVar.f615p;
            this.f631q = vVar.f616q;
            this.f632r = vVar.f617r;
            this.f633s = vVar.f618s;
            this.f634t = vVar.f619t;
            this.f635u = vVar.f620u;
            this.f636v = vVar.f621v;
            this.f637w = vVar.f622w;
            this.f638x = vVar.f623x;
            this.f639y = vVar.f624y;
            this.f640z = vVar.f625z;
        }
    }

    static {
        com.mbridge.msdk.thrid.okhttp.internal.a.a = new a();
    }

    public v() {
        this(new b());
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextE = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().e();
            sSLContextE.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextE.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw com.mbridge.msdk.thrid.okhttp.internal.c.a("No System TLS", (Exception) e);
        }
    }

    public SocketFactory A() {
        return this.j;
    }

    public SSLSocketFactory B() {
        return this.k;
    }

    public int C() {
        return this.f624y;
    }

    public int b() {
        return this.f621v;
    }

    public f c() {
        return this.f613n;
    }

    public int e() {
        return this.f622w;
    }

    public i f() {
        return this.f616q;
    }

    public List<j> g() {
        return this.d;
    }

    public l i() {
        return this.i;
    }

    public m j() {
        return this.a;
    }

    public n k() {
        return this.f617r;
    }

    public o.c l() {
        return this.g;
    }

    public boolean m() {
        return this.f619t;
    }

    public boolean n() {
        return this.f618s;
    }

    public HostnameVerifier o() {
        return this.f612m;
    }

    public List<t> p() {
        return this.e;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.cache.c q() {
        return null;
    }

    public List<t> r() {
        return this.f;
    }

    public b s() {
        return new b(this);
    }

    public int t() {
        return this.f625z;
    }

    public List<w> u() {
        return this.c;
    }

    @Nullable
    public Proxy v() {
        return this.b;
    }

    public com.mbridge.msdk.thrid.okhttp.b w() {
        return this.f614o;
    }

    public ProxySelector x() {
        return this.h;
    }

    public int y() {
        return this.f623x;
    }

    public boolean z() {
        return this.f620u;
    }

    public v(b bVar) {
        boolean z2;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        List<j> list = bVar.d;
        this.d = list;
        this.e = com.mbridge.msdk.thrid.okhttp.internal.c.a(bVar.e);
        this.f = com.mbridge.msdk.thrid.okhttp.internal.c.a(bVar.f);
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        Iterator<j> it = list.iterator();
        loop0: while (true) {
            z2 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z2 = (z2 || it.next().b()) ? true : z2;
                }
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.k;
        if (sSLSocketFactory == null && z2) {
            X509TrustManager x509TrustManagerA = com.mbridge.msdk.thrid.okhttp.internal.c.a();
            this.k = a(x509TrustManagerA);
            this.f611l = com.mbridge.msdk.thrid.okhttp.internal.tls.c.a(x509TrustManagerA);
        } else {
            this.k = sSLSocketFactory;
            this.f611l = bVar.f626l;
        }
        if (this.k != null) {
            com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(this.k);
        }
        this.f612m = bVar.f627m;
        this.f613n = bVar.f628n.a(this.f611l);
        this.f614o = bVar.f629o;
        this.f615p = bVar.f630p;
        this.f616q = bVar.f631q;
        this.f617r = bVar.f632r;
        this.f618s = bVar.f633s;
        this.f619t = bVar.f634t;
        this.f620u = bVar.f635u;
        this.f621v = bVar.f636v;
        this.f622w = bVar.f637w;
        this.f623x = bVar.f638x;
        this.f624y = bVar.f639y;
        this.f625z = bVar.f640z;
        if (this.e.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.e);
        }
        if (this.f.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.b a() {
        return this.f615p;
    }

    public d a(y yVar) {
        return x.a(this, yVar, false);
    }
}
