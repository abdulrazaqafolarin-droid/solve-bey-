package com.flyjingfish.openimageglidelib;

import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ProgressResponseBody extends ResponseBody {
    public Handler a;
    public int b;
    public final ResponseBody c;
    public final ProgressListener[] d;
    public final ProgressInfo e = new ProgressInfo(System.currentTimeMillis());
    public BufferedSource f;

    /* JADX INFO: renamed from: com.flyjingfish.openimageglidelib.ProgressResponseBody$1, reason: invalid class name */
    public class AnonymousClass1 extends ForwardingSource {
        public long a;
        public long b;
        public long c;

        public AnonymousClass1(Source source) {
            super(source);
            this.a = 0L;
            this.b = 0L;
            this.c = 0L;
        }

        public final /* synthetic */ void b(long j, long j2, long j3, long j4, ProgressListener progressListener) {
            ProgressInfo progressInfo = ProgressResponseBody.this.e;
            if (j == -1) {
                j2 = -1;
            }
            progressInfo.h(j2);
            ProgressResponseBody.this.e.g(j3);
            ProgressResponseBody.this.e.j(j4);
            ProgressInfo progressInfo2 = ProgressResponseBody.this.e;
            progressInfo2.i(j == -1 && j3 == progressInfo2.b());
            progressListener.b(ProgressResponseBody.this.e);
        }

        public long read(Buffer buffer, long j) throws IOException {
            AnonymousClass1 anonymousClass1 = this;
            try {
                long j2 = super.read(buffer, j);
                if (ProgressResponseBody.this.e.b() == 0) {
                    ProgressResponseBody progressResponseBody = ProgressResponseBody.this;
                    progressResponseBody.e.f(progressResponseBody.contentLength());
                }
                anonymousClass1.a += j2 != -1 ? j2 : 0L;
                anonymousClass1.c += j2 != -1 ? j2 : 0L;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = jElapsedRealtime - anonymousClass1.b;
                ProgressResponseBody progressResponseBody2 = ProgressResponseBody.this;
                if (j3 < progressResponseBody2.b && j2 != -1 && anonymousClass1.a != progressResponseBody2.e.b()) {
                    return j2;
                }
                final long j4 = anonymousClass1.c;
                long j5 = anonymousClass1.a;
                final long j6 = jElapsedRealtime - anonymousClass1.b;
                ProgressListener[] progressListenerArr = ProgressResponseBody.this.d;
                int length = progressListenerArr.length;
                int i = 0;
                while (i < length) {
                    final ProgressListener progressListener = progressListenerArr[i];
                    final long j7 = j5;
                    final long j8 = j2;
                    ProgressResponseBody.this.a.post(new Runnable() { // from class: com.flyjingfish.openimageglidelib.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.b(j8, j4, j7, j6, progressListener);
                        }
                    });
                    i++;
                    anonymousClass1 = this;
                    progressListenerArr = progressListenerArr;
                    jElapsedRealtime = jElapsedRealtime;
                    length = length;
                    j5 = j7;
                    j2 = j2;
                }
                AnonymousClass1 anonymousClass2 = anonymousClass1;
                long j9 = j2;
                anonymousClass2.b = jElapsedRealtime;
                anonymousClass2.c = 0L;
                return j9;
            } catch (IOException e) {
                e.printStackTrace();
                for (ProgressListener progressListener2 : ProgressResponseBody.this.d) {
                    progressListener2.a(ProgressResponseBody.this.e.d(), e);
                }
                throw e;
            }
        }
    }

    public ProgressResponseBody(Handler handler, ResponseBody responseBody, List<ProgressListener> list, int i) {
        this.c = responseBody;
        this.d = (ProgressListener[]) list.toArray(new ProgressListener[list.size()]);
        this.a = handler;
        this.b = i;
    }

    public final Source a(Source source) {
        return new AnonymousClass1(source);
    }

    public long contentLength() {
        return this.c.contentLength();
    }

    public MediaType contentType() {
        return this.c.contentType();
    }

    public BufferedSource source() {
        if (this.f == null) {
            this.f = Okio.buffer(a(this.c.source()));
        }
        return this.f;
    }
}
