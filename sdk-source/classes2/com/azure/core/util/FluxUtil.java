package com.azure.core.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.profileinstaller.ProfileVerifier;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.policy.ExponentialBackoffOptions;
import com.azure.core.http.policy.RetryOptions;
import com.azure.core.http.rest.PagedFlux;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.AsynchronousByteChannelWriteSubscriber;
import com.azure.core.implementation.ByteBufferCollector;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.OutputStreamWriteSubscriber;
import com.azure.core.implementation.RetriableDownloadFlux;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.util.io.IOUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LoggingEventBuilder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.CompletionHandler;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.MonoSink;
import reactor.core.publisher.Operators;
import reactor.core.publisher.SynchronousSink;
import reactor.core.scheduler.Schedulers;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class FluxUtil {
    public static final byte[] a = new byte[0];
    public static final ClientLogger b = new ClientLogger((Class<?>) FluxUtil.class);

    public static final class FileReadFlux extends Flux<ByteBuffer> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AsynchronousFileChannel f1256g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f1257h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f1258i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f1259j;

        public static final class FileReadSubscription implements Subscription, CompletionHandler<Integer, ByteBuffer> {
            public static final AtomicIntegerFieldUpdater<FileReadSubscription> m = AtomicIntegerFieldUpdater.newUpdater(FileReadSubscription.class, "k");
            public static final AtomicLongFieldUpdater<FileReadSubscription> n = AtomicLongFieldUpdater.newUpdater(FileReadSubscription.class, CmcdData.Factory.STREAM_TYPE_LIVE);
            public final Subscriber<? super ByteBuffer> a;
            public volatile long b = -1;
            public final AsynchronousFileChannel c;
            public final int d;
            public final long e;
            public final long f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public volatile boolean f1260g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public Throwable f1261h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public volatile ByteBuffer f1262i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public volatile boolean f1263j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public volatile int f1264k;
            public volatile long l;

            public FileReadSubscription(Subscriber<? super ByteBuffer> subscriber, AsynchronousFileChannel asynchronousFileChannel, int i2, long j2, long j3) {
                this.a = subscriber;
                this.c = asynchronousFileChannel;
                this.d = i2;
                this.e = j2;
                this.f = j3;
            }

            private void g() {
                boolean z;
                if (m.getAndIncrement(this) != 0) {
                    return;
                }
                if (this.b == -1) {
                    this.b = this.e;
                    d();
                }
                int iAddAndGet = 1;
                while (!this.f1263j) {
                    AtomicLongFieldUpdater<FileReadSubscription> atomicLongFieldUpdater = n;
                    if (atomicLongFieldUpdater.get(this) > 0) {
                        boolean z2 = this.f1260g;
                        ByteBuffer byteBuffer = this.f1262i;
                        if (byteBuffer != null) {
                            this.f1262i = null;
                            this.a.onNext(byteBuffer);
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z2) {
                            Throwable th = this.f1261h;
                            if (th != null) {
                                this.a.onError(th);
                                return;
                            } else {
                                this.a.onComplete();
                                return;
                            }
                        }
                        if (z) {
                            Operators.produced(atomicLongFieldUpdater, this, 1L);
                            d();
                        }
                    }
                    iAddAndGet = m.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }

            @Override // java.nio.channels.CompletionHandler
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void completed(Integer num, ByteBuffer byteBuffer) {
                if (this.f1263j) {
                    return;
                }
                if (num.intValue() == -1) {
                    this.f1260g = true;
                } else {
                    long j2 = this.b;
                    int iMin = Math.min(num.intValue(), j(j2));
                    long j3 = j2 + ((long) iMin);
                    this.b = j3;
                    byteBuffer.position(iMin);
                    byteBuffer.flip();
                    this.f1262i = byteBuffer;
                    if (j3 >= this.e + this.f) {
                        this.f1260g = true;
                    }
                }
                g();
            }

            public void cancel() {
                this.f1263j = true;
            }

            public final void d() {
                long j2 = this.b;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.min(this.d, j(j2)));
                this.c.read(byteBufferAllocate, j2, byteBufferAllocate, this);
            }

            @Override // java.nio.channels.CompletionHandler
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void failed(Throwable th, ByteBuffer byteBuffer) {
                if (this.f1263j) {
                    return;
                }
                this.f1261h = th;
                this.f1260g = true;
                g();
            }

            public final int j(long j2) {
                long j3 = (this.e + this.f) - j2;
                if (j3 <= 0) {
                    return 0;
                }
                int i2 = (int) j3;
                return i2 < 0 ? Preference.DEFAULT_ORDER : i2;
            }

            public void request(long j2) {
                if (Operators.validate(j2)) {
                    Operators.addCap(n, this, j2);
                    g();
                }
            }
        }

        public FileReadFlux(AsynchronousFileChannel asynchronousFileChannel, int i2, long j2, long j3) {
            this.f1256g = asynchronousFileChannel;
            this.f1257h = i2;
            this.f1258i = j2;
            this.f1259j = j3;
        }

        public void subscribe(CoreSubscriber<? super ByteBuffer> coreSubscriber) {
            coreSubscriber.onSubscribe(new FileReadSubscription(coreSubscriber, this.f1256g, this.f1257h, this.f1258i, this.f1259j));
        }
    }

    public static /* synthetic */ InputStream A(int i2, InputStream inputStream, InputStream inputStream2, SynchronousSink synchronousSink) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            try {
                int i4 = inputStream.read(bArr, i3, i2 - i3);
                if (i4 == -1) {
                    if (i3 > 0) {
                        synchronousSink.next(ByteBuffer.wrap(bArr, 0, i3));
                    }
                    synchronousSink.complete();
                    return inputStream2;
                }
                i3 += i4;
            } catch (IOException e) {
                synchronousSink.error(e);
            }
        }
        synchronousSink.next(ByteBuffer.wrap(bArr));
        return inputStream2;
    }

    public static /* synthetic */ void B(Context[] contextArr, String str, String str2) {
        contextArr[0] = contextArr[0].addData(str, str2);
    }

    public static /* synthetic */ void C(Context[] contextArr, Map.Entry entry) {
        contextArr[0] = contextArr[0].addData(entry.getKey(), entry.getValue());
    }

    public static /* synthetic */ Mono D(Map map, Function function, ContextView contextView) {
        final Context[] contextArr = {Context.NONE};
        if (!CoreUtils.isNullOrEmpty((Map<?, ?>) map)) {
            map.forEach(new BiConsumer() { // from class: com.azure.core.util.o0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    FluxUtil.B(contextArr, (String) obj, (String) obj2);
                }
            });
        }
        if (!contextView.isEmpty()) {
            contextView.stream().forEach(new Consumer() { // from class: com.azure.core.util.p0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FluxUtil.C(contextArr, (Map.Entry) obj);
                }
            });
        }
        return (Mono) function.apply(contextArr[0]);
    }

    public static /* synthetic */ void E(Flux flux, AsynchronousByteChannel asynchronousByteChannel, MonoSink monoSink) {
        flux.subscribe(new AsynchronousByteChannelWriteSubscriber(asynchronousByteChannel, monoSink));
    }

    public static /* synthetic */ void F(Flux flux, OutputStream outputStream, MonoSink monoSink) {
        flux.subscribe(new OutputStreamWriteSubscriber(monoSink, outputStream, b));
    }

    public static /* synthetic */ ByteBuffer G(WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
        try {
            ImplUtils.fullyWriteBuffer(byteBuffer, writableByteChannel);
            return byteBuffer;
        } catch (IOException e) {
            throw Exceptions.propagate(e);
        }
    }

    public static Context H(ContextView contextView) {
        final Context[] contextArr = {Context.NONE};
        if (!contextView.isEmpty()) {
            contextView.stream().forEach(new Consumer() { // from class: com.azure.core.util.q0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FluxUtil.w(contextArr, (Map.Entry) obj);
                }
            });
        }
        return contextArr[0];
    }

    public static Flux<ByteBuffer> addProgressReporting(final Flux<ByteBuffer> flux, ProgressReporter progressReporter) {
        return progressReporter == null ? flux : Mono.just(progressReporter).flatMapMany(new Function() { // from class: com.azure.core.util.r0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FluxUtil.s(flux, (ProgressReporter) obj);
            }
        });
    }

    public static byte[] byteBufferToArray(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static Mono<byte[]> collectBytesFromNetworkResponse(Flux<ByteBuffer> flux, HttpHeaders httpHeaders) {
        Objects.requireNonNull(httpHeaders, "'headers' cannot be null.");
        String value = httpHeaders.getValue(HttpHeaderName.CONTENT_LENGTH);
        if (value == null) {
            return collectBytesInByteBufferStream(flux);
        }
        try {
            int i2 = Integer.parseInt(value);
            return i2 > 0 ? collectBytesInByteBufferStream(flux, i2) : Mono.just(a);
        } catch (NumberFormatException unused) {
            return collectBytesInByteBufferStream(flux);
        }
    }

    public static Mono<byte[]> collectBytesInByteBufferStream(Flux<ByteBuffer> flux) {
        return flux.collect(new Supplier() { // from class: com.azure.core.util.y0
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ByteBufferCollector();
            }
        }, new z0()).map(new h0());
    }

    public static Flux<ByteBuffer> createRetriableDownloadFlux(Supplier<Flux<ByteBuffer>> supplier, BiFunction<Throwable, Long, Flux<ByteBuffer>> biFunction, int i2) {
        return createRetriableDownloadFlux(supplier, biFunction, q(i2), 0L);
    }

    public static <T> Flux<T> fluxContext(final Function<Context, Flux<T>> function) {
        return Flux.deferContextual(new Function() { // from class: com.azure.core.util.s0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FluxUtil.u(function, (ContextView) obj);
            }
        });
    }

    public static <T> Flux<T> fluxError(ClientLogger clientLogger, RuntimeException runtimeException) {
        return Flux.error(clientLogger.logExceptionAsError(Exceptions.propagate(runtimeException)));
    }

    public static boolean isFluxByteBuffer(Type type) {
        if (TypeUtil.isTypeOrSubTypeOf(type, Flux.class)) {
            return TypeUtil.isTypeOrSubTypeOf(TypeUtil.getTypeArguments(type)[0], ByteBuffer.class);
        }
        return false;
    }

    public static <T> Mono<T> monoError(ClientLogger clientLogger, RuntimeException runtimeException) {
        return Mono.error(clientLogger.logExceptionAsError(Exceptions.propagate(runtimeException)));
    }

    public static <T> PagedFlux<T> pagedFluxError(final ClientLogger clientLogger, final RuntimeException runtimeException) {
        return new PagedFlux<>(new Supplier() { // from class: com.azure.core.util.l0
            @Override // java.util.function.Supplier
            public final Object get() {
                return FluxUtil.monoError(clientLogger, runtimeException);
            }
        });
    }

    public static RetryOptions q(int i2) {
        return new RetryOptions(new ExponentialBackoffOptions().setMaxRetries(Integer.valueOf(Math.max(0, i2))));
    }

    public static /* synthetic */ void r(ProgressReporter progressReporter, ByteBuffer byteBuffer) {
        progressReporter.reportProgress(byteBuffer.remaining());
    }

    public static Flux<ByteBuffer> readFile(AsynchronousFileChannel asynchronousFileChannel, int i2, long j2, long j3) {
        return new FileReadFlux(asynchronousFileChannel, i2, j2, j3);
    }

    public static /* synthetic */ Publisher s(Flux flux, final ProgressReporter progressReporter) {
        progressReporter.reset();
        return flux.doOnNext(new Consumer() { // from class: com.azure.core.util.n0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FluxUtil.r(progressReporter, (ByteBuffer) obj);
            }
        });
    }

    public static /* synthetic */ ByteBufferCollector t(int i2) {
        return new ByteBufferCollector(i2);
    }

    public static Flux<ByteBuffer> toFluxByteBuffer(InputStream inputStream) {
        return toFluxByteBuffer(inputStream, 4096);
    }

    public static <T> Mono<T> toMono(Response<T> response) {
        return Mono.justOrEmpty(response.getValue());
    }

    public static reactor.util.context.Context toReactorContext(Context context) {
        if (context == null) {
            return reactor.util.context.Context.empty();
        }
        reactor.util.context.Context contextEmpty = reactor.util.context.Context.empty();
        for (Context context2 : context.c()) {
            if (context2 != null && context2.e() != null) {
                contextEmpty = contextEmpty.put(context2.d(), context2.e());
            }
        }
        return contextEmpty;
    }

    public static /* synthetic */ Publisher u(Function function, ContextView contextView) {
        return (Publisher) function.apply(H(contextView));
    }

    public static /* synthetic */ void w(Context[] contextArr, Map.Entry entry) {
        contextArr[0] = contextArr[0].addData(entry.getKey(), entry.getValue());
    }

    public static <T> Mono<T> withContext(Function<Context, Mono<T>> function) {
        return withContext(function, Collections.emptyMap());
    }

    public static Mono<Void> writeFile(Flux<ByteBuffer> flux, AsynchronousFileChannel asynchronousFileChannel) {
        return writeFile(flux, asynchronousFileChannel, 0L);
    }

    public static Mono<Void> writeToAsynchronousByteChannel(final Flux<ByteBuffer> flux, final AsynchronousByteChannel asynchronousByteChannel) {
        if (flux == null && asynchronousByteChannel == null) {
            return monoError(b, new NullPointerException("'content' and 'channel' cannot be null."));
        }
        if (flux == null) {
            return monoError(b, new NullPointerException("'content' cannot be null."));
        }
        return asynchronousByteChannel == null ? monoError(b, new NullPointerException("'channel' cannot be null.")) : Mono.create(new Consumer() { // from class: com.azure.core.util.g0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FluxUtil.E(flux, asynchronousByteChannel, (MonoSink) obj);
            }
        });
    }

    public static Mono<Void> writeToOutputStream(final Flux<ByteBuffer> flux, final OutputStream outputStream) {
        if (flux == null && outputStream == null) {
            return monoError(b, new NullPointerException("'content' and 'stream' cannot be null."));
        }
        if (flux == null) {
            return monoError(b, new NullPointerException("'content' cannot be null."));
        }
        return outputStream == null ? monoError(b, new NullPointerException("'stream' cannot be null.")) : Mono.create(new Consumer() { // from class: com.azure.core.util.k0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FluxUtil.F(flux, outputStream, (MonoSink) obj);
            }
        });
    }

    public static Mono<Void> writeToWritableByteChannel(Flux<ByteBuffer> flux, final WritableByteChannel writableByteChannel) {
        if (flux == null && writableByteChannel == null) {
            return monoError(b, new NullPointerException("'content' and 'channel' cannot be null."));
        }
        if (flux == null) {
            return monoError(b, new NullPointerException("'content' cannot be null."));
        }
        return writableByteChannel == null ? monoError(b, new NullPointerException("'channel' cannot be null.")) : flux.publishOn(Schedulers.boundedElastic()).map(new Function() { // from class: com.azure.core.util.i0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FluxUtil.G(writableByteChannel, (ByteBuffer) obj);
            }
        }).then();
    }

    public static /* synthetic */ FileChannel y(int i2, FileChannel fileChannel, SynchronousSink synchronousSink) {
        try {
            long jPosition = fileChannel.position();
            long size = fileChannel.size();
            if (jPosition == size) {
                fileChannel.close();
                synchronousSink.complete();
            } else {
                long jMin = (int) Math.min(i2, size - jPosition);
                synchronousSink.next(fileChannel.map(FileChannel.MapMode.READ_ONLY, jPosition, jMin));
                fileChannel.position(jPosition + jMin);
            }
        } catch (IOException e) {
            synchronousSink.error(e);
        }
        return fileChannel;
    }

    public static <T> Mono<T> monoError(LoggingEventBuilder loggingEventBuilder, RuntimeException runtimeException) {
        return Mono.error(loggingEventBuilder.log(Exceptions.propagate(runtimeException)));
    }

    public static Flux<ByteBuffer> readFile(AsynchronousFileChannel asynchronousFileChannel, long j2, long j3) {
        return readFile(asynchronousFileChannel, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST, j2, j3);
    }

    public static Flux<ByteBuffer> toFluxByteBuffer(final InputStream inputStream, final int i2) {
        if (i2 <= 0) {
            return Flux.error(new IllegalArgumentException("'chunkSize' must be greater than 0."));
        }
        if (inputStream == null) {
            return Flux.empty();
        }
        if (!(inputStream instanceof FileInputStream) || System.getProperty("os.name").contains("Windows")) {
            return Flux.generate(new Callable() { // from class: com.azure.core.util.v0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return FluxUtil.z(inputStream);
                }
            }, new BiFunction() { // from class: com.azure.core.util.w0
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return FluxUtil.A(i2, inputStream, (InputStream) obj, (SynchronousSink) obj2);
                }
            }).filter(new Predicate() { // from class: com.azure.core.util.x0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((ByteBuffer) obj).hasRemaining();
                }
            });
        }
        final FileChannel channel = ((FileInputStream) inputStream).getChannel();
        return Flux.generate(new Callable() { // from class: com.azure.core.util.t0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FluxUtil.x(channel);
            }
        }, new BiFunction() { // from class: com.azure.core.util.u0
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return FluxUtil.y(i2, (FileChannel) obj, (SynchronousSink) obj2);
            }
        });
    }

    public static <T> Mono<T> withContext(final Function<Context, Mono<T>> function, final Map<String, String> map) {
        return Mono.deferContextual(new Function() { // from class: com.azure.core.util.j0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FluxUtil.D(map, function, (ContextView) obj);
            }
        });
    }

    public static Mono<Void> writeFile(Flux<ByteBuffer> flux, AsynchronousFileChannel asynchronousFileChannel, long j2) {
        if (flux == null && asynchronousFileChannel == null) {
            return monoError(b, new NullPointerException("'content' and 'outFile' cannot be null."));
        }
        if (flux == null) {
            return monoError(b, new NullPointerException("'content' cannot be null."));
        }
        if (asynchronousFileChannel == null) {
            return monoError(b, new NullPointerException("'outFile' cannot be null."));
        }
        return j2 < 0 ? monoError(b, new IllegalArgumentException("'position' cannot be less than 0.")) : writeToAsynchronousByteChannel(flux, IOUtils.toAsynchronousByteChannel(asynchronousFileChannel, j2));
    }

    public static Mono<byte[]> collectBytesInByteBufferStream(Flux<ByteBuffer> flux, final int i2) {
        return flux.collect(new Supplier() { // from class: com.azure.core.util.m0
            @Override // java.util.function.Supplier
            public final Object get() {
                return FluxUtil.t(i2);
            }
        }, new z0()).map(new h0());
    }

    public static Flux<ByteBuffer> createRetriableDownloadFlux(Supplier<Flux<ByteBuffer>> supplier, BiFunction<Throwable, Long, Flux<ByteBuffer>> biFunction, int i2, long j2) {
        return createRetriableDownloadFlux(supplier, biFunction, q(i2), j2);
    }

    public static Flux<ByteBuffer> readFile(AsynchronousFileChannel asynchronousFileChannel) {
        try {
            return readFile(asynchronousFileChannel, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST, 0L, asynchronousFileChannel.size());
        } catch (IOException e) {
            return Flux.error(new RuntimeException("Failed to read the file.", e));
        }
    }

    public static Flux<ByteBuffer> createRetriableDownloadFlux(Supplier<Flux<ByteBuffer>> supplier, BiFunction<Throwable, Long, Flux<ByteBuffer>> biFunction, RetryOptions retryOptions, long j2) {
        if (retryOptions == null) {
            retryOptions = new RetryOptions(new ExponentialBackoffOptions());
        }
        return new RetriableDownloadFlux(supplier, biFunction, retryOptions, j2);
    }

    public static /* synthetic */ FileChannel x(FileChannel fileChannel) throws Exception {
        return fileChannel;
    }

    public static /* synthetic */ InputStream z(InputStream inputStream) throws Exception {
        return inputStream;
    }
}
