package com.azure.core.implementation;

import com.azure.core.http.policy.RetryOptions;
import com.azure.core.http.policy.RetryStrategy;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RetriableDownloadFlux extends Flux<ByteBuffer> {
    public static final ClientLogger m = new ClientLogger((Class<?>) RetriableDownloadFlux.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Supplier<Flux<ByteBuffer>> f1213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BiFunction<Throwable, Long, Flux<ByteBuffer>> f1214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RetryStrategy f1215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1217k;
    public final int l;

    public RetriableDownloadFlux(Supplier<Flux<ByteBuffer>> supplier, BiFunction<Throwable, Long, Flux<ByteBuffer>> biFunction, RetryOptions retryOptions, long j2) {
        this(supplier, biFunction, ImplUtils.getRetryStrategyFromOptions(retryOptions), j2, 0);
    }

    public static /* synthetic */ ByteBuffer T1(long[] jArr, ByteBuffer byteBuffer) {
        jArr[0] = jArr[0] + ((long) byteBuffer.remaining());
        return byteBuffer;
    }

    public final /* synthetic */ String U1() {
        return "Exhausted all retry attempts while downloading, " + this.f1216j + " of " + this.f1216j + ".";
    }

    public final /* synthetic */ String V1(int i2) {
        return "Using retry attempt " + i2 + " of " + this.f1216j + " while downloading.";
    }

    public final /* synthetic */ Flux W1(Exception exc, long[] jArr) {
        return this.f1214h.apply(exc, Long.valueOf(jArr[0]));
    }

    public final /* synthetic */ Publisher X1(final long[] jArr, final Exception exc) {
        final int i2 = this.l + 1;
        if (i2 > this.f1216j) {
            m.log(LogLevel.ERROR, new Supplier() { // from class: com.azure.core.implementation.b0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.a.U1();
                }
            }, exc);
            return Flux.error(exc);
        }
        m.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.implementation.c0
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.V1(i2);
            }
        }, exc);
        Duration durationCalculateRetryDelay = this.f1215i.calculateRetryDelay(i2);
        RetriableDownloadFlux retriableDownloadFlux = new RetriableDownloadFlux(new Supplier() { // from class: com.azure.core.implementation.d0
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.W1(exc, jArr);
            }
        }, this.f1214h, this.f1215i, jArr[0], i2);
        return (durationCalculateRetryDelay == null || durationCalculateRetryDelay.isNegative() || durationCalculateRetryDelay.isZero()) ? retriableDownloadFlux : retriableDownloadFlux.delaySubscription(durationCalculateRetryDelay);
    }

    public void subscribe(CoreSubscriber<? super ByteBuffer> coreSubscriber) {
        final long[] jArr = {this.f1217k};
        this.f1213g.get().map(new Function() { // from class: com.azure.core.implementation.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RetriableDownloadFlux.T1(jArr, (ByteBuffer) obj);
            }
        }).onErrorResume(Exception.class, new Function() { // from class: com.azure.core.implementation.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.X1(jArr, (Exception) obj);
            }
        }).subscribe(coreSubscriber);
    }

    public RetriableDownloadFlux(Supplier<Flux<ByteBuffer>> supplier, BiFunction<Throwable, Long, Flux<ByteBuffer>> biFunction, RetryStrategy retryStrategy, long j2, int i2) {
        this.f1213g = supplier;
        this.f1214h = biFunction;
        this.f1215i = retryStrategy;
        this.f1216j = retryStrategy.getMaxRetries();
        this.f1217k = j2;
        this.l = i2;
    }
}
