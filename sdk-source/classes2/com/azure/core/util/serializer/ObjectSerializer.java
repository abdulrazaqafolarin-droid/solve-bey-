package com.azure.core.util.serializer;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface ObjectSerializer {
    <T> T deserialize(InputStream inputStream, TypeReference<T> typeReference);

    <T> Mono<T> deserializeAsync(InputStream inputStream, TypeReference<T> typeReference);

    /* JADX INFO: renamed from: deserializeFromBytes, reason: merged with bridge method [inline-methods] */
    default <T> T a(byte[] bArr, TypeReference<T> typeReference) {
        return bArr == null ? (T) deserialize(new ByteArrayInputStream(new byte[0]), typeReference) : (T) deserialize(new ByteArrayInputStream(bArr), typeReference);
    }

    default <T> Mono<T> deserializeFromBytesAsync(final byte[] bArr, final TypeReference<T> typeReference) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.util.serializer.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(bArr, typeReference);
            }
        });
    }

    void serialize(OutputStream outputStream, Object obj);

    Mono<Void> serializeAsync(OutputStream outputStream, Object obj);

    /* JADX INFO: renamed from: serializeToBytes, reason: merged with bridge method [inline-methods] */
    default byte[] b(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        serialize(byteArrayOutputStream, obj);
        return byteArrayOutputStream.toByteArray();
    }

    default Mono<byte[]> serializeToBytesAsync(final Object obj) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.util.serializer.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(obj);
            }
        });
    }
}
