package com.flyjingfish.openimageglidelib;

import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ProgressRequestBody extends RequestBody {
    public Handler b;
    public int c;
    public final RequestBody d;
    public final ProgressListener[] e;
    public final ProgressInfo f = new ProgressInfo(System.currentTimeMillis());
    public BufferedSink g;

    public final class CountingSink extends ForwardingSink {
        public long b;
        public long c;
        public long d;

        public CountingSink(Sink sink) {
            super(sink);
            this.b = 0L;
            this.c = 0L;
            this.d = 0L;
        }

        public final /* synthetic */ void b(long j, long j2, long j3, ProgressListener progressListener) {
            ProgressRequestBody.this.f.h(j);
            ProgressRequestBody.this.f.g(j2);
            ProgressRequestBody.this.f.j(j3);
            ProgressInfo progressInfo = ProgressRequestBody.this.f;
            progressInfo.i(j2 == progressInfo.b());
            progressListener.b(ProgressRequestBody.this.f);
        }

        public void write(Buffer buffer, long j) throws IOException {
            try {
                super.write(buffer, j);
                if (ProgressRequestBody.this.f.b() == 0) {
                    ProgressRequestBody progressRequestBody = ProgressRequestBody.this;
                    progressRequestBody.f.f(progressRequestBody.contentLength());
                }
                this.b += j;
                this.d += j;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = jElapsedRealtime - this.c;
                ProgressRequestBody progressRequestBody2 = ProgressRequestBody.this;
                if (j2 >= progressRequestBody2.c || this.b == progressRequestBody2.f.b()) {
                    long j3 = this.d;
                    final long j4 = this.b;
                    final long j5 = jElapsedRealtime - this.c;
                    ProgressListener[] progressListenerArr = ProgressRequestBody.this.e;
                    int i = 0;
                    for (int length = progressListenerArr.length; i < length; length = length) {
                        final ProgressListener progressListener = progressListenerArr[i];
                        int i2 = i;
                        final long j6 = j3;
                        ProgressRequestBody.this.b.post(new Runnable() { // from class: com.flyjingfish.openimageglidelib.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.b(j6, j4, j5, progressListener);
                            }
                        });
                        i = i2 + 1;
                        progressListenerArr = progressListenerArr;
                        j3 = j3;
                    }
                    this.c = jElapsedRealtime;
                    this.d = 0L;
                }
            } catch (IOException e) {
                e.printStackTrace();
                for (ProgressListener progressListener2 : ProgressRequestBody.this.e) {
                    progressListener2.a(ProgressRequestBody.this.f.d(), e);
                }
                throw e;
            }
        }
    }

    public ProgressRequestBody(Handler handler, RequestBody requestBody, List<ProgressListener> list, int i) {
        this.d = requestBody;
        this.e = (ProgressListener[]) list.toArray(new ProgressListener[list.size()]);
        this.b = handler;
        this.c = i;
    }

    public long contentLength() {
        try {
            return this.d.contentLength();
        } catch (IOException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public MediaType contentType() {
        return this.d.contentType();
    }

    public void writeTo(BufferedSink bufferedSink) throws IOException {
        if (this.g == null) {
            this.g = Okio.buffer(new CountingSink(bufferedSink));
        }
        try {
            this.d.writeTo(this.g);
            this.g.flush();
        } catch (IOException e) {
            e.printStackTrace();
            int i = 0;
            while (true) {
                ProgressListener[] progressListenerArr = this.e;
                if (i >= progressListenerArr.length) {
                    throw e;
                }
                progressListenerArr[i].a(this.f.d(), e);
                i++;
            }
        }
    }
}
