package com.azure.core.util.serializer;

import java.io.InputStream;
import java.io.OutputStream;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface JsonSerializer extends ObjectSerializer {
    @Override // com.azure.core.util.serializer.ObjectSerializer
    <T> T deserialize(InputStream inputStream, TypeReference<T> typeReference);

    @Override // com.azure.core.util.serializer.ObjectSerializer
    <T> Mono<T> deserializeAsync(InputStream inputStream, TypeReference<T> typeReference);

    @Override // com.azure.core.util.serializer.ObjectSerializer
    /* JADX INFO: renamed from: deserializeFromBytes */
    default <T> T a(byte[] bArr, TypeReference<T> typeReference) {
        return (T) super.a(bArr, typeReference);
    }

    @Override // com.azure.core.util.serializer.ObjectSerializer
    default <T> Mono<T> deserializeFromBytesAsync(byte[] bArr, TypeReference<T> typeReference) {
        return super.deserializeFromBytesAsync(bArr, typeReference);
    }

    @Override // com.azure.core.util.serializer.ObjectSerializer
    void serialize(OutputStream outputStream, Object obj);

    @Override // com.azure.core.util.serializer.ObjectSerializer
    Mono<Void> serializeAsync(OutputStream outputStream, Object obj);

    @Override // com.azure.core.util.serializer.ObjectSerializer
    /* JADX INFO: renamed from: serializeToBytes */
    default byte[] b(Object obj) {
        return super.b(obj);
    }

    @Override // com.azure.core.util.serializer.ObjectSerializer
    default Mono<byte[]> serializeToBytesAsync(Object obj) {
        return super.serializeToBytesAsync(obj);
    }
}
