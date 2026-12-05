package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.c0;
import com.mbridge.msdk.thrid.okhttp.i;
import com.mbridge.msdk.thrid.okhttp.internal.http2.n;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: compiled from: StreamAllocation.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ boolean f586o = true;
    public final com.mbridge.msdk.thrid.okhttp.a a;
    private f.a b;
    private c0 c;
    private final i d;
    public final com.mbridge.msdk.thrid.okhttp.d e;
    public final o f;
    private final Object g;
    private final f h;
    private int i;
    private c j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.thrid.okhttp.internal.http.c f589n;

    /* JADX INFO: compiled from: StreamAllocation.java */
    public static final class a extends WeakReference<g> {
        public final Object a;

        public a(g gVar, Object obj) {
            super(gVar);
            this.a = obj;
        }
    }

    public g(i iVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.d dVar, o oVar, Object obj) {
        this.d = iVar;
        this.a = aVar;
        this.e = dVar;
        this.f = oVar;
        this.h = new f(aVar, i(), dVar, oVar);
        this.g = obj;
    }

    private Socket g() {
        if (!f586o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        c cVar = this.j;
        if (cVar == null || !cVar.k) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d);
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c a(v vVar, t.a aVar, boolean z2) {
        try {
            com.mbridge.msdk.thrid.okhttp.internal.http.c cVarA = a(aVar.a(), aVar.b(), aVar.c(), vVar.t(), vVar.z(), z2).a(vVar, aVar, this);
            synchronized (this.d) {
                this.f589n = cVarA;
            }
            return cVarA;
        } catch (IOException e) {
            throw new e(e);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c b() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        synchronized (this.d) {
            cVar = this.f589n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.j;
    }

    public boolean d() {
        f.a aVar;
        return this.c != null || ((aVar = this.b) != null && aVar.b()) || this.h.a();
    }

    public void e() {
        c cVar;
        Socket socketA;
        synchronized (this.d) {
            cVar = this.j;
            socketA = a(true, false, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket socketA;
        synchronized (this.d) {
            cVar = this.j;
            socketA = a(false, true, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, (IOException) null);
            this.f.connectionReleased(this.e, cVar);
            this.f.callEnd(this.e);
        }
    }

    public c0 h() {
        return this.c;
    }

    public String toString() {
        c cVarC = c();
        return cVarC != null ? cVarC.toString() : this.a.toString();
    }

    public Socket b(c cVar) {
        if (!f586o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.f589n == null && this.j.f584n.size() == 1) {
            Reference<g> reference = this.j.f584n.get(0);
            Socket socketA = a(true, false, false);
            this.j = cVar;
            cVar.f584n.add(reference);
            return socketA;
        }
        throw new IllegalStateException();
    }

    private c a(int i, int i2, int i3, int i4, boolean z2, boolean z3) throws Throwable {
        while (true) {
            c cVarA = a(i, i2, i3, i4, z2);
            synchronized (this.d) {
                try {
                    if (cVarA.f582l == 0 && !cVarA.f()) {
                        return cVarA;
                    }
                    if (cVarA.a(z3)) {
                        return cVarA;
                    }
                    e();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private c a(int i, int i2, int i3, int i4, boolean z2) throws Throwable {
        c cVar;
        Socket socketG;
        c cVar2;
        Socket socketA;
        c0 c0VarC;
        boolean z3;
        boolean z4;
        f.a aVar;
        synchronized (this.d) {
            try {
                if (!this.f587l) {
                    if (this.f589n == null) {
                        if (!this.f588m) {
                            cVar = this.j;
                            socketG = g();
                            cVar2 = this.j;
                            socketA = null;
                            if (cVar2 != null) {
                                cVar = null;
                            } else {
                                cVar2 = null;
                            }
                            if (!this.k) {
                                cVar = null;
                            }
                            if (cVar2 == null) {
                                com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this, null);
                                c cVar3 = this.j;
                                if (cVar3 != null) {
                                    z3 = true;
                                    cVar2 = cVar3;
                                    c0VarC = null;
                                } else {
                                    c0VarC = this.c;
                                }
                            } else {
                                c0VarC = null;
                            }
                            z3 = false;
                        } else {
                            throw new IOException("Canceled");
                        }
                    } else {
                        throw new IllegalStateException("codec != null");
                    }
                } else {
                    throw new IllegalStateException("released");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketG);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
        if (z3) {
            this.f.connectionAcquired(this.e, cVar2);
        }
        if (cVar2 != null) {
            this.c = this.j.c();
            return cVar2;
        }
        if (c0VarC != null || ((aVar = this.b) != null && aVar.b())) {
            z4 = false;
        } else {
            this.b = this.h.c();
            z4 = true;
        }
        synchronized (this.d) {
            try {
                if (this.f588m) {
                    throw new IOException("Canceled");
                }
                if (z4) {
                    List<c0> listA = this.b.a();
                    int size = listA.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        c0 c0Var = listA.get(i5);
                        com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this, c0Var);
                        c cVar4 = this.j;
                        if (cVar4 != null) {
                            this.c = c0Var;
                            z3 = true;
                            cVar2 = cVar4;
                            break;
                        }
                    }
                }
                if (!z3) {
                    if (c0VarC == null) {
                        c0VarC = this.b.c();
                    }
                    this.c = c0VarC;
                    this.i = 0;
                    cVar2 = new c(this.d, c0VarC);
                    a(cVar2, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z3) {
            this.f.connectionAcquired(this.e, cVar2);
            return cVar2;
        }
        cVar2.a(i, i2, i3, i4, z2, this.e, this.f);
        i().a(cVar2.c());
        synchronized (this.d) {
            try {
                this.k = true;
                com.mbridge.msdk.thrid.okhttp.internal.a.a.b(this.d, cVar2);
                if (cVar2.f()) {
                    socketA = com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this);
                    cVar2 = this.j;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        this.f.connectionAcquired(this.e, cVar2);
        return cVar2;
    }

    public void a(boolean z2, com.mbridge.msdk.thrid.okhttp.internal.http.c cVar, long j, IOException iOException) {
        c cVar2;
        Socket socketA;
        boolean z3;
        this.f.responseBodyEnd(this.e, j);
        synchronized (this.d) {
            if (cVar != null) {
                try {
                    if (cVar == this.f589n) {
                        if (!z2) {
                            this.j.f582l++;
                        }
                        cVar2 = this.j;
                        socketA = a(z2, false, true);
                        if (this.j != null) {
                            cVar2 = null;
                        }
                        z3 = this.f587l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.f589n + " but was " + cVar);
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar2 != null) {
            this.f.connectionReleased(this.e, cVar2);
        }
        if (iOException != null) {
            this.f.callFailed(this.e, com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, iOException));
        } else if (z3) {
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, (IOException) null);
            this.f.callEnd(this.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    private Socket a(boolean z2, boolean z3, boolean z4) {
        Socket socketG;
        if (!f586o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (z4) {
            this.f589n = null;
        }
        if (z3) {
            this.f587l = true;
        }
        c cVar = this.j;
        if (cVar == null) {
            return null;
        }
        if (z2) {
            cVar.k = true;
        }
        if (this.f589n != null) {
            return null;
        }
        if (!this.f587l && !cVar.k) {
            return null;
        }
        a(cVar);
        if (this.j.f584n.isEmpty()) {
            this.j.f585o = System.nanoTime();
            if (com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.j)) {
                socketG = this.j.g();
            } else {
                socketG = null;
            }
        } else {
            socketG = null;
        }
        this.j = null;
        return socketG;
    }

    public void a() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        c cVar2;
        synchronized (this.d) {
            this.f588m = true;
            cVar = this.f589n;
            cVar2 = this.j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    public void a(IOException iOException) {
        c cVar;
        boolean z2;
        Socket socketA;
        synchronized (this.d) {
            try {
                cVar = null;
                if (iOException instanceof n) {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar = ((n) iOException).a;
                    if (bVar == com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM) {
                        int i = this.i + 1;
                        this.i = i;
                        if (i > 1) {
                            this.c = null;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else if (bVar != com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL) {
                        this.c = null;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    c cVar2 = this.j;
                    if (cVar2 == null || (cVar2.f() && !(iOException instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a))) {
                        z2 = false;
                    } else {
                        if (this.j.f582l == 0) {
                            c0 c0Var = this.c;
                            if (c0Var != null && iOException != null) {
                                this.h.a(c0Var, iOException);
                            }
                            this.c = null;
                        }
                        z2 = true;
                    }
                }
                c cVar3 = this.j;
                socketA = a(z2, false, true);
                if (this.j == null && this.k) {
                    cVar = cVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
    }

    public void a(c cVar, boolean z2) {
        if (!f586o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.j == null) {
            this.j = cVar;
            this.k = z2;
            cVar.f584n.add(new a(this, this.g));
            return;
        }
        throw new IllegalStateException();
    }

    private void a(c cVar) {
        int size = cVar.f584n.size();
        for (int i = 0; i < size; i++) {
            if (cVar.f584n.get(i).get() == this) {
                cVar.f584n.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
