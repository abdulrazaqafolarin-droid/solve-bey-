package com.azure.core.util.io;

import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.profileinstaller.ProfileVerifier;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.rest.StreamResponse;
import com.azure.core.implementation.AsynchronousFileChannelAdapter;
import com.azure.core.implementation.ByteCountingAsynchronousByteChannel;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.ProgressReporter;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.logging.LoggingEventBuilder;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.CompletionHandler;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongConsumer;
import reactor.core.publisher.Mono;
import reactor.core.publisher.MonoSink;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class IOUtils {
    public static final ClientLogger a = new ClientLogger((Class<?>) IOUtils.class);

    public static LoggingEventBuilder h(LogLevel logLevel, StreamResponse streamResponse) {
        ClientLogger clientLogger = a;
        LoggingEventBuilder loggingEventBuilderAtLevel = clientLogger.atLevel(logLevel);
        if (clientLogger.canLogAtLevel(logLevel)) {
            HttpHeaders headers = streamResponse.getRequest().getHeaders();
            HttpHeaderName httpHeaderName = HttpHeaderName.X_MS_CLIENT_REQUEST_ID;
            String value = headers.getValue(httpHeaderName);
            if (value != null) {
                loggingEventBuilderAtLevel.addKeyValue(httpHeaderName.getCaseInsensitiveName(), value);
            }
            HttpHeaders headers2 = streamResponse.getRequest().getHeaders();
            HttpHeaderName httpHeaderName2 = HttpHeaderName.TRACEPARENT;
            String value2 = headers2.getValue(httpHeaderName2);
            if (value2 != null) {
                loggingEventBuilderAtLevel.addKeyValue(httpHeaderName2.getCaseInsensitiveName(), value2);
            }
        }
        return loggingEventBuilderAtLevel;
    }

    public static int i(long j2) {
        if (j2 > 1073741824) {
            return ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST;
        }
        if (j2 > 1048576) {
            return DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE;
        }
        return 8192;
    }

    public static int j(ReadableByteChannel readableByteChannel) {
        if (!(readableByteChannel instanceof SeekableByteChannel)) {
            return 8192;
        }
        SeekableByteChannel seekableByteChannel = (SeekableByteChannel) readableByteChannel;
        try {
            return i(seekableByteChannel.size() - seekableByteChannel.position());
        } catch (IOException unused) {
            return 8192;
        }
    }

    public static /* synthetic */ void k(int i2, ReadableByteChannel readableByteChannel, AsynchronousByteChannel asynchronousByteChannel, MonoSink monoSink, long j2) {
        try {
            q(readableByteChannel, asynchronousByteChannel, ByteBuffer.allocate(i2), monoSink);
        } catch (IOException e) {
            monoSink.error(e);
        }
    }

    public static /* synthetic */ void l(final int i2, final ReadableByteChannel readableByteChannel, final AsynchronousByteChannel asynchronousByteChannel, final MonoSink monoSink) {
        monoSink.onRequest(new LongConsumer() { // from class: com.azure.core.util.io.f
            @Override // java.util.function.LongConsumer
            public final void accept(long j2) {
                IOUtils.k(i2, readableByteChannel, asynchronousByteChannel, monoSink, j2);
            }
        });
    }

    public static /* synthetic */ Mono n(ByteCountingAsynchronousByteChannel byteCountingAsynchronousByteChannel, BiFunction biFunction, int i2, int i3, StreamResponse streamResponse) {
        return r(byteCountingAsynchronousByteChannel, streamResponse, biFunction, i2, i3);
    }

    public static /* synthetic */ Mono o(StreamResponse streamResponse, int i2, final int i3, final ByteCountingAsynchronousByteChannel byteCountingAsynchronousByteChannel, final BiFunction biFunction, Exception exc) {
        streamResponse.close();
        final int i4 = i2 + 1;
        if (i4 > i3) {
            h(LogLevel.ERROR, streamResponse).addKeyValue(LoggingKeys.TRY_COUNT_KEY, i2).log("Retry attempts have been exhausted.", exc);
            return Mono.error(exc);
        }
        long bytesWritten = byteCountingAsynchronousByteChannel.getBytesWritten();
        h(LogLevel.INFORMATIONAL, streamResponse).addKeyValue(LoggingKeys.TRY_COUNT_KEY, i2).addKeyValue("maxRetries", i3).addKeyValue("bytesWritten", bytesWritten).log("Attempt failed. Scheduling retry.", exc);
        return ((Mono) biFunction.apply(exc, Long.valueOf(bytesWritten))).flatMap(new Function() { // from class: com.azure.core.util.io.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IOUtils.n(byteCountingAsynchronousByteChannel, biFunction, i3, i4, (StreamResponse) obj);
            }
        });
    }

    public static /* synthetic */ Mono p(final ByteCountingAsynchronousByteChannel byteCountingAsynchronousByteChannel, final StreamResponse streamResponse, final int i2, final int i3, final BiFunction biFunction, StreamResponse streamResponse2) {
        return streamResponse2.writeValueToAsync(byteCountingAsynchronousByteChannel).onErrorResume(Exception.class, new Function() { // from class: com.azure.core.util.io.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IOUtils.o(streamResponse, i2, i3, byteCountingAsynchronousByteChannel, biFunction, (Exception) obj);
            }
        });
    }

    public static void q(final ReadableByteChannel readableByteChannel, final AsynchronousByteChannel asynchronousByteChannel, final ByteBuffer byteBuffer, final MonoSink<Void> monoSink) throws IOException {
        byteBuffer.clear();
        if (readableByteChannel.read(byteBuffer) < 0) {
            monoSink.success();
        } else {
            byteBuffer.flip();
            asynchronousByteChannel.write(byteBuffer, byteBuffer, new CompletionHandler<Integer, ByteBuffer>() { // from class: com.azure.core.util.io.IOUtils.1
                @Override // java.nio.channels.CompletionHandler
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void completed(Integer num, ByteBuffer byteBuffer2) {
                    try {
                        if (byteBuffer.hasRemaining()) {
                            AsynchronousByteChannel asynchronousByteChannel2 = asynchronousByteChannel;
                            ByteBuffer byteBuffer3 = byteBuffer;
                            asynchronousByteChannel2.write(byteBuffer3, byteBuffer3, this);
                        } else {
                            IOUtils.q(readableByteChannel, asynchronousByteChannel, byteBuffer, monoSink);
                        }
                    } catch (IOException e) {
                        monoSink.error(e);
                    }
                }

                @Override // java.nio.channels.CompletionHandler
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void failed(Throwable th, ByteBuffer byteBuffer2) {
                    monoSink.error(th);
                }
            });
        }
    }

    public static Mono<Void> r(final ByteCountingAsynchronousByteChannel byteCountingAsynchronousByteChannel, final StreamResponse streamResponse, final BiFunction<Throwable, Long, Mono<StreamResponse>> biFunction, final int i2, final int i3) {
        return Mono.using(new Callable() { // from class: com.azure.core.util.io.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return IOUtils.m(streamResponse);
            }
        }, new Function() { // from class: com.azure.core.util.io.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IOUtils.p(byteCountingAsynchronousByteChannel, streamResponse, i3, i2, biFunction, (StreamResponse) obj);
            }
        }, new Consumer() { // from class: com.azure.core.util.io.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((StreamResponse) obj).close();
            }
        });
    }

    public static AsynchronousByteChannel toAsynchronousByteChannel(AsynchronousFileChannel asynchronousFileChannel, long j2) {
        Objects.requireNonNull(asynchronousFileChannel, "'fileChannel' must not be null");
        if (j2 >= 0) {
            return new AsynchronousFileChannelAdapter(asynchronousFileChannel, j2);
        }
        throw a.logExceptionAsError(new IllegalArgumentException("'position' cannot be less than 0."));
    }

    public static void transfer(ReadableByteChannel readableByteChannel, WritableByteChannel writableByteChannel) throws IOException {
        transfer(readableByteChannel, writableByteChannel, null);
    }

    public static Mono<Void> transferAsync(ReadableByteChannel readableByteChannel, AsynchronousByteChannel asynchronousByteChannel) {
        return transferAsync(readableByteChannel, asynchronousByteChannel, null);
    }

    public static Mono<Void> transferStreamResponseToAsynchronousByteChannel(AsynchronousByteChannel asynchronousByteChannel, StreamResponse streamResponse, BiFunction<Throwable, Long, Mono<StreamResponse>> biFunction, ProgressReporter progressReporter, int i2) {
        return r(new ByteCountingAsynchronousByteChannel(asynchronousByteChannel, null, progressReporter), streamResponse, biFunction, i2, 0);
    }

    public static void transfer(ReadableByteChannel readableByteChannel, WritableByteChannel writableByteChannel, Long l) throws IOException {
        int i2;
        if (readableByteChannel == null && writableByteChannel == null) {
            throw new NullPointerException("'source' and 'destination' cannot be null.");
        }
        if (readableByteChannel == null) {
            throw new NullPointerException("'source' cannot be null.");
        }
        if (writableByteChannel == null) {
            throw new NullPointerException("'destination' cannot be null.");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(l == null ? j(readableByteChannel) : i(l.longValue()));
        do {
            byteBufferAllocate.clear();
            i2 = readableByteChannel.read(byteBufferAllocate);
            byteBufferAllocate.flip();
            ImplUtils.fullyWriteBuffer(byteBufferAllocate, writableByteChannel);
        } while (i2 >= 0);
    }

    public static Mono<Void> transferAsync(final ReadableByteChannel readableByteChannel, final AsynchronousByteChannel asynchronousByteChannel, Long l) {
        if (readableByteChannel == null && asynchronousByteChannel == null) {
            return Mono.error(new NullPointerException("'source' and 'destination' cannot be null."));
        }
        if (readableByteChannel == null) {
            return Mono.error(new NullPointerException("'source' cannot be null."));
        }
        if (asynchronousByteChannel == null) {
            return Mono.error(new NullPointerException("'destination' cannot be null."));
        }
        final int iJ = l == null ? j(readableByteChannel) : i(l.longValue());
        return Mono.create(new Consumer() { // from class: com.azure.core.util.io.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                IOUtils.l(iJ, readableByteChannel, asynchronousByteChannel, (MonoSink) obj);
            }
        });
    }

    public static /* synthetic */ StreamResponse m(StreamResponse streamResponse) throws Exception {
        return streamResponse;
    }
}
