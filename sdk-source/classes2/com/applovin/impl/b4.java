package com.applovin.impl;

import android.os.Process;
import android.os.SystemClock;
import androidx.core.util.Consumer;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b4 {
    private final PriorityBlockingQueue a = new PriorityBlockingQueue();
    private final com.applovin.impl.sdk.k b;

    public static class b extends Thread {
        private final BlockingQueue a;
        private final com.applovin.impl.sdk.k b;

        private void a() {
            b((c) this.a.take());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i2, com.applovin.impl.sdk.k kVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (kVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.a = blockingQueue;
            this.b = kVar;
            setPriority(((Integer) kVar.a(x4.S)).intValue());
        }

        /* JADX WARN: Code duplicated, block: B:106:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:110:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x00f3 A[Catch: all -> 0x00ff, TRY_LEAVE, TryCatch #15 {all -> 0x00ff, blocks: (B:58:0x00db, B:60:0x00f3, B:86:0x0136), top: B:119:0x00db }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0166  */
        private void b(final c cVar) {
            Throwable th;
            HttpURLConnection httpURLConnectionA;
            byte[] bArrA;
            long jElapsedRealtime;
            byte[] bArr;
            byte[] bArr2;
            byte[] bArr3;
            InputStream errorStream;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            int responseCode = 0;
            try {
                httpURLConnectionA = a(cVar);
                try {
                    if (cVar.d != null && cVar.d.length > 0) {
                        httpURLConnectionA.setDoOutput(true);
                        httpURLConnectionA.setFixedLengthStreamingMode(cVar.d.length);
                        try {
                            OutputStream outputStream = httpURLConnectionA.getOutputStream();
                            try {
                                outputStream.write(cVar.d);
                                outputStream.close();
                            } catch (Throwable th2) {
                                if (outputStream == null) {
                                    throw th2;
                                }
                                try {
                                    outputStream.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            HashMap map = new HashMap();
                            CollectionUtils.putStringIfValid("details", "outputStream", map);
                            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, cVar.a, map);
                            CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, Integer.toString(0), map);
                            this.b.D().a("NetworkCommunicationThread", "processRequest", th4, map);
                            throw th4;
                        }
                    }
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    responseCode = httpURLConnectionA.getResponseCode();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (responseCode > 0) {
                        try {
                            InputStream inputStream = httpURLConnectionA.getInputStream();
                            try {
                                bArrA = r0.a(inputStream, this.b);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th5) {
                                        th = th5;
                                        try {
                                            HashMap map2 = new HashMap();
                                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map2);
                                            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, cVar.a, map2);
                                            CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, Integer.toString(responseCode), map2);
                                            this.b.D().a("NetworkCommunicationThread", "processRequest", th, map2);
                                            throw th;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            try {
                                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                                this.b.O().a("NetworkCommunicationThread", th);
                                                this.b.O();
                                                if (com.applovin.impl.sdk.o.a()) {
                                                    this.b.O().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                                }
                                                if (httpURLConnectionA != null) {
                                                    try {
                                                        errorStream = httpURLConnectionA.getErrorStream();
                                                        try {
                                                            byte[] bArrA2 = r0.a(errorStream, this.b);
                                                            if (errorStream != null) {
                                                                try {
                                                                    errorStream.close();
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    jElapsedRealtime2 = jElapsedRealtime2;
                                                                    bArr = bArrA2;
                                                                    this.b.O().a("NetworkCommunicationThread", th);
                                                                    HashMap map3 = new HashMap();
                                                                    CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map3);
                                                                    CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, cVar.a, map3);
                                                                    CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, Integer.toString(responseCode), map3);
                                                                    this.b.D().a("NetworkCommunicationThread", "processRequest", th, map3);
                                                                    bArr2 = bArr;
                                                                    bArr3 = bArrA;
                                                                    jElapsedRealtime2 = jElapsedRealtime2;
                                                                }
                                                            }
                                                            bArr3 = bArrA;
                                                            bArr2 = bArrA2;
                                                        } catch (Throwable th8) {
                                                            if (errorStream == null) {
                                                                throw th8;
                                                            }
                                                            try {
                                                                try {
                                                                    errorStream.close();
                                                                    throw th8;
                                                                } catch (Throwable th9) {
                                                                    th8.addSuppressed(th9);
                                                                    throw th8;
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                bArr = null;
                                                                this.b.O().a("NetworkCommunicationThread", th);
                                                                HashMap map4 = new HashMap();
                                                                CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map4);
                                                                CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, cVar.a, map4);
                                                                CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, Integer.toString(responseCode), map4);
                                                                this.b.D().a("NetworkCommunicationThread", "processRequest", th, map4);
                                                                bArr2 = bArr;
                                                                bArr3 = bArrA;
                                                                jElapsedRealtime2 = jElapsedRealtime2;
                                                                n7.a(httpURLConnectionA, this.b);
                                                                final d dVarA = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th).a();
                                                                cVar.f741g.execute(new Runnable() { // from class: com.applovin.impl.g9
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        b4.b.a(cVar, dVarA);
                                                                    }
                                                                });
                                                            }
                                                            th = th10;
                                                            bArr = null;
                                                            this.b.O().a("NetworkCommunicationThread", th);
                                                            HashMap map5 = new HashMap();
                                                            CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map5);
                                                            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, cVar.a, map5);
                                                            CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, Integer.toString(responseCode), map5);
                                                            this.b.D().a("NetworkCommunicationThread", "processRequest", th, map5);
                                                            bArr2 = bArr;
                                                            bArr3 = bArrA;
                                                            jElapsedRealtime2 = jElapsedRealtime2;
                                                            n7.a(httpURLConnectionA, this.b);
                                                            final d dVarA2 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th).a();
                                                            cVar.f741g.execute(new Runnable() { // from class: com.applovin.impl.g9
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    b4.b.a(cVar, dVarA2);
                                                                }
                                                            });
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                    }
                                                } else {
                                                    bArr3 = bArrA;
                                                    bArr2 = null;
                                                }
                                                n7.a(httpURLConnectionA, this.b);
                                                final d dVarA3 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th).a();
                                                cVar.f741g.execute(new Runnable() { // from class: com.applovin.impl.g9
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        b4.b.a(cVar, dVarA3);
                                                    }
                                                });
                                            } catch (Throwable th12) {
                                                n7.a(httpURLConnectionA, this.b);
                                                throw th12;
                                            }
                                        }
                                    }
                                }
                                bArr3 = bArrA;
                                bArr2 = null;
                            } catch (Throwable th13) {
                                if (inputStream == null) {
                                    throw th13;
                                }
                                try {
                                    inputStream.close();
                                    throw th13;
                                } catch (Throwable th14) {
                                    th13.addSuppressed(th14);
                                    throw th13;
                                }
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            bArrA = null;
                            HashMap map6 = new HashMap();
                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map6);
                            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, cVar.a, map6);
                            CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, Integer.toString(responseCode), map6);
                            this.b.D().a("NetworkCommunicationThread", "processRequest", th, map6);
                            throw th;
                        }
                    } else {
                        bArr2 = null;
                        bArr3 = null;
                    }
                    th = null;
                } catch (Throwable th16) {
                    th = th16;
                    bArrA = null;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.b.O().a("NetworkCommunicationThread", th);
                    this.b.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.b.O().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                    }
                    if (httpURLConnectionA != null) {
                        errorStream = httpURLConnectionA.getErrorStream();
                        byte[] bArrA3 = r0.a(errorStream, this.b);
                        if (errorStream != null) {
                            errorStream.close();
                        }
                        bArr3 = bArrA;
                        bArr2 = bArrA3;
                    } else {
                        bArr3 = bArrA;
                        bArr2 = null;
                    }
                    n7.a(httpURLConnectionA, this.b);
                    final d dVarA4 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th).a();
                    cVar.f741g.execute(new Runnable() { // from class: com.applovin.impl.g9
                        @Override // java.lang.Runnable
                        public final void run() {
                            b4.b.a(cVar, dVarA4);
                        }
                    });
                }
            } catch (Throwable th17) {
                th = th17;
                httpURLConnectionA = null;
            }
            n7.a(httpURLConnectionA, this.b);
            final d dVarA5 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th).a();
            cVar.f741g.execute(new Runnable() { // from class: com.applovin.impl.g9
                @Override // java.lang.Runnable
                public final void run() {
                    b4.b.a(cVar, dVarA5);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(c cVar, d dVar) {
            cVar.f.accept(dVar);
        }

        private HttpURLConnection a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(cVar.a).openConnection()));
            httpURLConnection.setRequestMethod(cVar.b);
            httpURLConnection.setConnectTimeout(cVar.e);
            httpURLConnection.setReadTimeout(cVar.e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.c.isEmpty()) {
                for (Map.Entry entry : cVar.c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final AtomicInteger f740i = new AtomicInteger();
        private final String a;
        private final String b;
        private final Map c;
        private final byte[] d;
        private final int e;
        private final Consumer f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Executor f741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f742h;

        public static class a {
            private String a;
            private String b;
            private Map c = new HashMap();
            private byte[] d;
            private int e;
            private Consumer f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Executor f743g;

            public a a(String str) {
                this.a = str;
                return this;
            }

            public a b(String str) {
                this.b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public a a(int i2) {
                this.e = i2;
                return this;
            }

            public a a(Consumer consumer) {
                this.f = consumer;
                return this;
            }

            public a a(Executor executor) {
                this.f743g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.f742h - cVar.f742h;
        }

        private c(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c != null ? aVar.c : Collections.emptyMap();
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.f741g = aVar.f743g;
            this.f742h = f740i.incrementAndGet();
        }
    }

    public static class d {
        private final int a;
        private final byte[] b;
        private final byte[] c;
        private final long d;
        private final Throwable e;

        public static class a {
            private int a;
            private byte[] b;
            private byte[] c;
            private long d;
            private Throwable e;

            public a a(int i2) {
                this.a = i2;
                return this;
            }

            public a b(byte[] bArr) {
                this.c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.e = th;
                return this;
            }

            public a a(long j2) {
                this.d = j2;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.a;
        }

        public int c() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.a;
            }
            throw th;
        }

        public byte[] d() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.b;
            }
            throw th;
        }

        public long e() {
            return this.d;
        }

        public byte[] f() {
            return this.c;
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }
    }

    public b4(com.applovin.impl.sdk.k kVar) {
        this.b = kVar;
    }

    public void a() {
        for (int i2 = 0; i2 < ((Integer) this.b.a(x4.R)).intValue(); i2++) {
            new b(this.a, i2, this.b).start();
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
