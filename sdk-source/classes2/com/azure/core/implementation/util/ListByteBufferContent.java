package com.azure.core.implementation.util;

import com.azure.core.implementation.ImplUtils;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.ToLongFunction;
import java.util.function.UnaryOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ListByteBufferContent extends BinaryDataContent {
    public static final ClientLogger d = new ClientLogger((Class<?>) ListByteBufferContent.class);
    public static final AtomicReferenceFieldUpdater<ListByteBufferContent, byte[]> e = AtomicReferenceFieldUpdater.newUpdater(ListByteBufferContent.class, byte[].class, "b");
    public final List<ByteBuffer> a;
    public volatile byte[] b;
    public Long c;

    public ListByteBufferContent(List<ByteBuffer> list) {
        Objects.requireNonNull(list, "'content' cannot be null.");
        this.a = list;
    }

    private byte[] b() {
        long jLongValue = getLength().longValue();
        if (jLongValue > 2147483639) {
            throw d.logExceptionAsError(new IllegalStateException("The content length is too large for a byte array. Content length is: " + jLongValue));
        }
        byte[] bArr = new byte[(int) jLongValue];
        Iterator<ByteBuffer> it = this.a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            ByteBuffer byteBufferDuplicate = it.next().duplicate();
            int iRemaining = byteBufferDuplicate.remaining();
            byteBufferDuplicate.get(bArr, i2, iRemaining);
            i2 += iRemaining;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] c(byte[] bArr) {
        return bArr == null ? b() : bArr;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContentType getContentType() {
        return BinaryDataContentType.BINARY;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Long getLength() {
        if (this.c == null) {
            this.c = Long.valueOf(this.a.stream().mapToLong(new ToLongFunction() { // from class: com.azure.core.implementation.util.u
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((ByteBuffer) obj).remaining();
                }
            }).sum());
        }
        return this.c;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public boolean isReplayable() {
        return true;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public ByteBuffer toByteBuffer() {
        return ByteBuffer.wrap(toBytes()).asReadOnlyBuffer();
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public byte[] toBytes() {
        return e.updateAndGet(this, new UnaryOperator() { // from class: com.azure.core.implementation.util.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.c((byte[]) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Flux<ByteBuffer> toFluxByteBuffer() {
        return Flux.fromIterable(this.a).map(new c());
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public <T> T toObject(TypeReference<T> typeReference, ObjectSerializer objectSerializer) {
        return (T) objectSerializer.a(toBytes(), typeReference);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<BinaryDataContent> toReplayableContentAsync() {
        return Mono.just(this);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public InputStream toStream() {
        return new IterableOfByteBuffersInputStream(this.a);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public String toString() {
        return new String(toBytes(), StandardCharsets.UTF_8);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(OutputStream outputStream) throws IOException {
        Iterator<ByteBuffer> it = this.a.iterator();
        while (it.hasNext()) {
            ImplUtils.writeByteBufferToStream(it.next().asReadOnlyBuffer(), outputStream);
        }
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        Iterator<ByteBuffer> it = this.a.iterator();
        while (it.hasNext()) {
            ImplUtils.fullyWriteBuffer(it.next().asReadOnlyBuffer(), writableByteChannel);
        }
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<Void> writeTo(AsynchronousByteChannel asynchronousByteChannel) {
        if (asynchronousByteChannel == null) {
            return FluxUtil.monoError(d, new NullPointerException("'channel' cannot be null."));
        }
        return FluxUtil.writeToAsynchronousByteChannel(toFluxByteBuffer(), asynchronousByteChannel);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContent toReplayableContent() {
        return this;
    }
}
