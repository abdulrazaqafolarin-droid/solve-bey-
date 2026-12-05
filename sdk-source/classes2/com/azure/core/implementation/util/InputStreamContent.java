package com.azure.core.implementation.util;

import com.azure.core.implementation.AccessibleByteArrayOutputStream;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.io.IOUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.util.function.Tuple2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class InputStreamContent extends BinaryDataContent {
    public static final ClientLogger f = new ClientLogger((Class<?>) InputStreamContent.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<InputStreamContent, byte[]> f1233g = AtomicReferenceFieldUpdater.newUpdater(InputStreamContent.class, byte[].class, "e");
    public final Supplier<InputStream> a;
    public final Long b;
    public final boolean c;
    public final List<ByteBuffer> d;
    public volatile byte[] e;

    public InputStreamContent(final InputStream inputStream, Long l) {
        Objects.requireNonNull(inputStream, "'inputStream' cannot be null.");
        this.b = l;
        boolean zG = g(inputStream, l);
        this.c = zG;
        if (zG) {
            inputStream.mark(l.intValue());
            this.a = new Supplier() { // from class: com.azure.core.implementation.util.r
                @Override // java.util.function.Supplier
                public final Object get() {
                    return InputStreamContent.p(inputStream);
                }
            };
        } else {
            this.a = new Supplier() { // from class: com.azure.core.implementation.util.s
                @Override // java.util.function.Supplier
                public final Object get() {
                    return InputStreamContent.j(inputStream);
                }
            };
        }
        this.d = null;
    }

    public static boolean g(InputStream inputStream, Long l) {
        return l != null && l.longValue() < 2147483639 && inputStream.markSupported();
    }

    private byte[] h() {
        try {
            Long l = this.b;
            AccessibleByteArrayOutputStream accessibleByteArrayOutputStream = (l == null || l.longValue() < 2147483639) ? new AccessibleByteArrayOutputStream() : new AccessibleByteArrayOutputStream(this.b.intValue());
            byte[] bArr = new byte[8192];
            InputStream inputStream = this.a.get();
            while (true) {
                int i2 = inputStream.read(bArr, 0, 8192);
                if (i2 == -1) {
                    return accessibleByteArrayOutputStream.toByteArray();
                }
                accessibleByteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException e) {
            throw f.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    public static /* synthetic */ InputStream k(List list) {
        return new IterableOfByteBuffersInputStream(list);
    }

    public static /* synthetic */ InputStream l(List list) {
        return new IterableOfByteBuffersInputStream(list);
    }

    public static InputStreamContent o(InputStream inputStream, Long l) {
        try {
            Tuple2<Long, List<ByteBuffer>> streamToListOfByteBuffers = StreamUtil.readStreamToListOfByteBuffers(inputStream, l, 8192, 8388608);
            Long l2 = (Long) streamToListOfByteBuffers.getT1();
            long jLongValue = l2.longValue();
            final List list = (List) streamToListOfByteBuffers.getT2();
            if (l != null && l.longValue() == jLongValue) {
                return new InputStreamContent(new Supplier() { // from class: com.azure.core.implementation.util.p
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return InputStreamContent.l(list);
                    }
                }, l, list);
            }
            return new InputStreamContent(new Supplier() { // from class: com.azure.core.implementation.util.o
                @Override // java.util.function.Supplier
                public final Object get() {
                    return InputStreamContent.k(list);
                }
            }, l2, list);
        } catch (IOException e) {
            throw f.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    public static InputStream p(InputStream inputStream) {
        try {
            inputStream.reset();
            return inputStream;
        } catch (IOException e) {
            throw f.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContentType getContentType() {
        return BinaryDataContentType.BINARY;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Long getLength() {
        byte[] bArr = f1233g.get(this);
        return bArr != null ? Long.valueOf(bArr.length) : this.b;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public boolean isReplayable() {
        return this.c;
    }

    public final /* synthetic */ byte[] m(byte[] bArr) {
        return bArr == null ? h() : bArr;
    }

    public final /* synthetic */ BinaryDataContent n(InputStream inputStream) {
        return o(inputStream, this.b);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public ByteBuffer toByteBuffer() {
        return ByteBuffer.wrap(toBytes()).asReadOnlyBuffer();
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public byte[] toBytes() {
        return f1233g.updateAndGet(this, new UnaryOperator() { // from class: com.azure.core.implementation.util.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.m((byte[]) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Flux<ByteBuffer> toFluxByteBuffer() {
        List<ByteBuffer> list = this.d;
        return list != null ? Flux.fromIterable(list).map(new c()) : FluxUtil.toFluxByteBuffer(this.a.get(), 8192);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public <T> T toObject(TypeReference<T> typeReference, ObjectSerializer objectSerializer) {
        return (T) objectSerializer.a(toBytes(), typeReference);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContent toReplayableContent() {
        return this.c ? this : o(this.a.get(), this.b);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<BinaryDataContent> toReplayableContentAsync() {
        return this.c ? Mono.just(this) : Mono.just(this.a.get()).publishOn(Schedulers.boundedElastic()).map(new Function() { // from class: com.azure.core.implementation.util.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.n((InputStream) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public InputStream toStream() {
        return this.a.get();
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public String toString() {
        return new String(toBytes(), StandardCharsets.UTF_8);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(OutputStream outputStream) throws IOException {
        writeTo(Channels.newChannel(outputStream));
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        InputStream inputStream = this.a.get();
        List<ByteBuffer> list = this.d;
        if (list == null) {
            IOUtils.transfer(Channels.newChannel(inputStream), writableByteChannel, this.b);
            return;
        }
        Iterator<ByteBuffer> it = list.iterator();
        while (it.hasNext()) {
            ImplUtils.fullyWriteBuffer(it.next().duplicate(), writableByteChannel);
        }
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<Void> writeTo(AsynchronousByteChannel asynchronousByteChannel) {
        if (asynchronousByteChannel == null) {
            return FluxUtil.monoError(f, new NullPointerException("'channel' cannot be null."));
        }
        return FluxUtil.writeToAsynchronousByteChannel(toFluxByteBuffer(), asynchronousByteChannel);
    }

    public InputStreamContent(Supplier<InputStream> supplier, Long l, List<ByteBuffer> list) {
        Objects.requireNonNull(supplier, "'inputStreamSupplier' cannot be null.");
        this.a = supplier;
        this.b = l;
        this.c = true;
        this.d = list;
    }

    public static /* synthetic */ InputStream j(InputStream inputStream) {
        return inputStream;
    }
}
