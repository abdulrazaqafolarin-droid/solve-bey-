package com.azure.core.implementation.util;

import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class FluxByteBufferContent extends BinaryDataContent {
    public static final ClientLogger f = new ClientLogger((Class<?>) FluxByteBufferContent.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<FluxByteBufferContent, byte[]> f1232g = AtomicReferenceFieldUpdater.newUpdater(FluxByteBufferContent.class, byte[].class, "e");
    public final Flux<ByteBuffer> a;
    public final AtomicReference<FluxByteBufferContent> b;
    public final Long c;
    public final boolean d;
    public volatile byte[] e;

    public FluxByteBufferContent(Flux<ByteBuffer> flux) {
        this(flux, null);
    }

    private byte[] f() {
        Long l = this.c;
        if (l == null || l.longValue() <= 2147483639) {
            return (byte[]) FluxUtil.collectBytesInByteBufferStream(this.a).share().block();
        }
        throw f.logExceptionAsError(new IllegalStateException("The content length is too large for a byte array. Content length is: " + this.c));
    }

    public static /* synthetic */ ByteBuffer g(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] h(byte[] bArr) {
        return bArr == null ? f() : bArr;
    }

    public final Mono<LinkedList<ByteBuffer>> e() {
        return this.a.map(new Function() { // from class: com.azure.core.implementation.util.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FluxByteBufferContent.g((ByteBuffer) obj);
            }
        }).collect(new m(), new n());
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContentType getContentType() {
        return BinaryDataContentType.BINARY;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Long getLength() {
        byte[] bArr = f1232g.get(this);
        return bArr != null ? Long.valueOf(bArr.length) : this.c;
    }

    public final /* synthetic */ FluxByteBufferContent i(LinkedList linkedList) {
        FluxByteBufferContent fluxByteBufferContent = new FluxByteBufferContent(Flux.fromIterable(linkedList).map(new j.e()), this.c, true);
        this.b.set(fluxByteBufferContent);
        return fluxByteBufferContent;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public boolean isReplayable() {
        return this.d;
    }

    public final /* synthetic */ BinaryDataContent j(LinkedList linkedList) {
        FluxByteBufferContent fluxByteBufferContent = new FluxByteBufferContent(Flux.fromIterable(linkedList).map(new c()), this.c, true);
        this.b.set(fluxByteBufferContent);
        return fluxByteBufferContent;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public ByteBuffer toByteBuffer() {
        return ByteBuffer.wrap(toBytes()).asReadOnlyBuffer();
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public byte[] toBytes() {
        return f1232g.updateAndGet(this, new UnaryOperator() { // from class: com.azure.core.implementation.util.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.h((byte[]) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Flux<ByteBuffer> toFluxByteBuffer() {
        return this.a;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public <T> T toObject(TypeReference<T> typeReference, ObjectSerializer objectSerializer) {
        return (T) objectSerializer.a(toBytes(), typeReference);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContent toReplayableContent() {
        if (this.d) {
            return this;
        }
        FluxByteBufferContent fluxByteBufferContent = this.b.get();
        return fluxByteBufferContent != null ? fluxByteBufferContent : (BinaryDataContent) e().map(new Function() { // from class: com.azure.core.implementation.util.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.i((LinkedList) obj);
            }
        }).block();
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<BinaryDataContent> toReplayableContentAsync() {
        if (this.d) {
            return Mono.just(this);
        }
        FluxByteBufferContent fluxByteBufferContent = this.b.get();
        return fluxByteBufferContent != null ? Mono.just(fluxByteBufferContent) : e().cache().map(new Function() { // from class: com.azure.core.implementation.util.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.j((LinkedList) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public InputStream toStream() {
        return new ByteArrayInputStream(toBytes());
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public String toString() {
        return new String(toBytes(), StandardCharsets.UTF_8);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(OutputStream outputStream) throws IOException {
        FluxUtil.writeToOutputStream(this.a, outputStream).block();
    }

    public FluxByteBufferContent(Flux<ByteBuffer> flux, Long l) {
        this(flux, l, false);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        FluxUtil.writeToWritableByteChannel(this.a, writableByteChannel).block();
    }

    public FluxByteBufferContent(Flux<ByteBuffer> flux, Long l, boolean z) {
        this.b = new AtomicReference<>();
        Objects.requireNonNull(flux, "'content' cannot be null.");
        this.a = flux;
        this.c = l;
        this.d = z;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<Void> writeTo(AsynchronousByteChannel asynchronousByteChannel) {
        if (asynchronousByteChannel == null) {
            return FluxUtil.monoError(f, new NullPointerException("'channel' cannot be null."));
        }
        return FluxUtil.writeToAsynchronousByteChannel(this.a, asynchronousByteChannel);
    }
}
