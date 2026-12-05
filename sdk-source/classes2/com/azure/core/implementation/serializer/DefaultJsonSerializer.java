package com.azure.core.implementation.serializer;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.JacksonAdapter;
import com.azure.core.util.serializer.JsonSerializer;
import com.azure.core.util.serializer.SerializerAdapter;
import com.azure.core.util.serializer.SerializerEncoding;
import com.azure.core.util.serializer.TypeReference;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.util.concurrent.Callable;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class DefaultJsonSerializer implements JsonSerializer {
    public static final ClientLogger b = new ClientLogger((Class<?>) DefaultJsonSerializer.class);
    public final SerializerAdapter a = JacksonAdapter.createDefaultSerializerAdapter();

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public <T> T i(InputStream inputStream, TypeReference<T> typeReference) {
        try {
            return (T) this.a.deserialize(inputStream, typeReference.getJavaType(), SerializerEncoding.JSON);
        } catch (IOException e) {
            throw b.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    public <T> Mono<T> deserializeAsync(final InputStream inputStream, final TypeReference<T> typeReference) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.serializer.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.i(inputStream, typeReference);
            }
        });
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    /* JADX INFO: renamed from: deserializeFromBytes */
    public <T> T a(byte[] bArr, TypeReference<T> typeReference) {
        try {
            return (T) this.a.deserialize(bArr, typeReference.getJavaType(), SerializerEncoding.JSON);
        } catch (IOException e) {
            throw b.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    public <T> Mono<T> deserializeFromBytesAsync(final byte[] bArr, final TypeReference<T> typeReference) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.serializer.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(bArr, typeReference);
            }
        });
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    /* JADX INFO: renamed from: serialize, reason: merged with bridge method [inline-methods] */
    public void j(OutputStream outputStream, Object obj) {
        try {
            this.a.serialize(obj, SerializerEncoding.JSON, outputStream);
        } catch (IOException e) {
            throw b.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    public Mono<Void> serializeAsync(final OutputStream outputStream, final Object obj) {
        return Mono.fromRunnable(new Runnable() { // from class: com.azure.core.implementation.serializer.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(outputStream, obj);
            }
        });
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    /* JADX INFO: renamed from: serializeToBytes, reason: merged with bridge method [inline-methods] */
    public byte[] k(Object obj) {
        try {
            return this.a.serializeToBytes(obj, SerializerEncoding.JSON);
        } catch (IOException e) {
            throw b.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // com.azure.core.util.serializer.JsonSerializer, com.azure.core.util.serializer.ObjectSerializer
    public Mono<byte[]> serializeToBytesAsync(final Object obj) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.serializer.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k(obj);
            }
        });
    }
}
