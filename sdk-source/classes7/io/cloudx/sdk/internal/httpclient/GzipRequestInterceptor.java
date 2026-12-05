package io.cloudx.sdk.internal.httpclient;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GzipRequestInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/GzipRequestInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/RequestBody;", "body", "a", "(Lokhttp3/RequestBody;)Lokhttp3/RequestBody;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GzipRequestInterceptor implements Interceptor {
    public final RequestBody a(final RequestBody body) throws IOException {
        final Buffer buffer = new Buffer();
        BufferedSink bufferedSinkBuffer = Okio.buffer(new GzipSink(buffer));
        try {
            body.writeTo(bufferedSinkBuffer);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedSinkBuffer, null);
            final long size = buffer.size();
            return new RequestBody() { // from class: io.cloudx.sdk.internal.httpclient.GzipRequestInterceptor$gzip$2
                /* JADX INFO: renamed from: contentLength, reason: from getter */
                public long getC() {
                    return size;
                }

                public MediaType contentType() {
                    return body.contentType();
                }

                public void writeTo(BufferedSink sink) {
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    sink.writeAll(buffer.clone());
                }
            };
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedSinkBuffer, th);
                throw th2;
            }
        }
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody == null) {
            return chain.proceed(request);
        }
        if (request.header("Content-Encoding") != null) {
            return chain.proceed(request);
        }
        RequestBody requestBodyA = a(requestBodyBody);
        return chain.proceed(request.newBuilder().header("Content-Encoding", "gzip").header("Content-Length", String.valueOf(requestBodyA.contentLength())).method(request.method(), requestBodyA).build());
    }
}
