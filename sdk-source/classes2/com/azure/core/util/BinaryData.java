package com.azure.core.util;

import com.azure.core.implementation.util.BinaryDataContent;
import com.azure.core.implementation.util.BinaryDataHelper;
import com.azure.core.implementation.util.ByteArrayContent;
import com.azure.core.implementation.util.ByteBufferContent;
import com.azure.core.implementation.util.FileContent;
import com.azure.core.implementation.util.FluxByteBufferContent;
import com.azure.core.implementation.util.InputStreamContent;
import com.azure.core.implementation.util.ListByteBufferContent;
import com.azure.core.implementation.util.SerializableContent;
import com.azure.core.implementation.util.StringContent;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.JsonSerializer;
import com.azure.core.util.serializer.JsonSerializerProviders;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.Function;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class BinaryData {
    public static final ClientLogger b = new ClientLogger((Class<?>) BinaryData.class);
    public static final JsonSerializer c = JsonSerializerProviders.createInstance(true);
    public final BinaryDataContent a;

    static {
        BinaryDataHelper.setAccessor(new BinaryDataHelper.BinaryDataAccessor() { // from class: com.azure.core.util.BinaryData.1
            @Override // com.azure.core.implementation.util.BinaryDataHelper.BinaryDataAccessor
            public BinaryData createBinaryData(BinaryDataContent binaryDataContent) {
                return new BinaryData(binaryDataContent);
            }

            @Override // com.azure.core.implementation.util.BinaryDataHelper.BinaryDataAccessor
            public BinaryDataContent getContent(BinaryData binaryData) {
                return binaryData.a;
            }
        });
    }

    public BinaryData(BinaryDataContent binaryDataContent) {
        Objects.requireNonNull(binaryDataContent, "'content' cannot be null.");
        this.a = binaryDataContent;
    }

    public static BinaryData fromByteBuffer(ByteBuffer byteBuffer) {
        return new BinaryData(new ByteBufferContent(byteBuffer));
    }

    public static BinaryData fromBytes(byte[] bArr) {
        return new BinaryData(new ByteArrayContent(bArr));
    }

    public static BinaryData fromFile(Path path) {
        return fromFile(path, 8192);
    }

    public static Mono<BinaryData> fromFlux(Flux<ByteBuffer> flux) {
        return fromFlux(flux, null);
    }

    public static BinaryData fromListByteBuffer(List<ByteBuffer> list) {
        return new BinaryData(new ListByteBufferContent(list));
    }

    public static BinaryData fromObject(Object obj) {
        return fromObject(obj, c);
    }

    public static Mono<BinaryData> fromObjectAsync(Object obj) {
        return fromObjectAsync(obj, c);
    }

    public static BinaryData fromStream(InputStream inputStream) {
        return fromStream(inputStream, null);
    }

    public static Mono<BinaryData> fromStreamAsync(InputStream inputStream) {
        return fromStreamAsync(inputStream, null);
    }

    public static BinaryData fromString(String str) {
        return new BinaryData(new StringContent(str));
    }

    public static /* synthetic */ ByteBuffer g(long[] jArr, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iRemaining);
        jArr[0] = jArr[0] + ((long) iRemaining);
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static /* synthetic */ BinaryData h(Long l, long[] jArr, LinkedList linkedList) {
        return new BinaryData(new FluxByteBufferContent(Flux.fromIterable(linkedList).map(new j.e()), Long.valueOf(l != null ? l.longValue() : jArr[0]), true));
    }

    public Long getLength() {
        return this.a.getLength();
    }

    public boolean isReplayable() {
        return this.a.isReplayable();
    }

    public ByteBuffer toByteBuffer() {
        return this.a.toByteBuffer();
    }

    public byte[] toBytes() {
        return this.a.toBytes();
    }

    public Flux<ByteBuffer> toFluxByteBuffer() {
        return this.a.toFluxByteBuffer();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) k(TypeReference.createInstance(cls), c);
    }

    public <T> Mono<T> toObjectAsync(Class<T> cls) {
        return toObjectAsync(TypeReference.createInstance(cls), c);
    }

    public BinaryData toReplayableBinaryData() {
        return isReplayable() ? this : new BinaryData(this.a.toReplayableContent());
    }

    public Mono<BinaryData> toReplayableBinaryDataAsync() {
        return isReplayable() ? Mono.just(this) : this.a.toReplayableContentAsync().map(new Function() { // from class: com.azure.core.util.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new BinaryData((BinaryDataContent) obj);
            }
        });
    }

    public InputStream toStream() {
        return this.a.toStream();
    }

    public String toString() {
        return this.a.toString();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        Objects.requireNonNull(outputStream, "'outputStream' cannot be null.");
        this.a.writeTo(outputStream);
    }

    public static BinaryData fromFile(Path path, int i2) {
        return new BinaryData(new FileContent(path, i2, (Long) null, (Long) null));
    }

    public static Mono<BinaryData> fromFlux(Flux<ByteBuffer> flux, Long l) {
        return fromFlux(flux, l, true);
    }

    public static BinaryData fromObject(Object obj, ObjectSerializer objectSerializer) {
        return new BinaryData(new SerializableContent(obj, objectSerializer));
    }

    public static Mono<BinaryData> fromObjectAsync(final Object obj, final ObjectSerializer objectSerializer) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.util.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BinaryData.fromObject(obj, objectSerializer);
            }
        });
    }

    public static BinaryData fromStream(InputStream inputStream, Long l) {
        return new BinaryData(new InputStreamContent(inputStream, l));
    }

    public static Mono<BinaryData> fromStreamAsync(final InputStream inputStream, final Long l) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.util.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BinaryData.fromStream(inputStream, l);
            }
        });
    }

    public <T> T toObject(TypeReference<T> typeReference) {
        return (T) k(typeReference, c);
    }

    public <T> Mono<T> toObjectAsync(TypeReference<T> typeReference) {
        return toObjectAsync(typeReference, c);
    }

    public static BinaryData fromFile(Path path, Long l, Long l2) {
        return new BinaryData(new FileContent(path, 8192, l, l2));
    }

    public static Mono<BinaryData> fromFlux(Flux<ByteBuffer> flux, final Long l, boolean z) {
        if (flux == null) {
            return FluxUtil.monoError(b, new NullPointerException("'data' cannot be null."));
        }
        if (l != null && l.longValue() < 0) {
            return FluxUtil.monoError(b, new IllegalArgumentException("'length' cannot be less than 0."));
        }
        if (!z) {
            return Mono.just(new BinaryData(new FluxByteBufferContent(flux, l)));
        }
        final long[] jArr = {0};
        return flux.map(new Function() { // from class: com.azure.core.util.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return BinaryData.g(jArr, (ByteBuffer) obj);
            }
        }).collect(new com.azure.core.implementation.util.m(), new com.azure.core.implementation.util.n()).map(new Function() { // from class: com.azure.core.util.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return BinaryData.h(l, jArr, (LinkedList) obj);
            }
        });
    }

    public <T> T toObject(Class<T> cls, ObjectSerializer objectSerializer) {
        return (T) k(TypeReference.createInstance(cls), objectSerializer);
    }

    public <T> Mono<T> toObjectAsync(Class<T> cls, ObjectSerializer objectSerializer) {
        return toObjectAsync(TypeReference.createInstance(cls), objectSerializer);
    }

    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        Objects.requireNonNull(writableByteChannel, "'channel' cannot be null.");
        this.a.writeTo(writableByteChannel);
    }

    public static BinaryData fromFile(Path path, Long l, Long l2, int i2) {
        return new BinaryData(new FileContent(path, i2, l, l2));
    }

    /* JADX INFO: renamed from: toObject, reason: merged with bridge method [inline-methods] */
    public <T> T k(TypeReference<T> typeReference, ObjectSerializer objectSerializer) {
        Objects.requireNonNull(typeReference, "'typeReference' cannot be null.");
        Objects.requireNonNull(objectSerializer, "'serializer' cannot be null.");
        return (T) this.a.toObject(typeReference, objectSerializer);
    }

    public <T> Mono<T> toObjectAsync(final TypeReference<T> typeReference, final ObjectSerializer objectSerializer) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.util.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k(typeReference, objectSerializer);
            }
        });
    }

    public Mono<Void> writeTo(AsynchronousByteChannel asynchronousByteChannel) {
        return this.a.writeTo(asynchronousByteChannel);
    }
}
