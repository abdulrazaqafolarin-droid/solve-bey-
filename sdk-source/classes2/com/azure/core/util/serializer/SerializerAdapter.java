package com.azure.core.util.serializer;

import com.azure.core.http.HttpHeaders;
import com.azure.core.util.Header;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface SerializerAdapter {
    static /* synthetic */ String a(String str) {
        return str == null ? "" : str;
    }

    <T> T deserialize(HttpHeaders httpHeaders, Type type) throws IOException;

    <T> T deserialize(String str, Type type, SerializerEncoding serializerEncoding) throws IOException;

    default <T> T deserialize(byte[] bArr, Type type, SerializerEncoding serializerEncoding) throws IOException {
        return (T) deserialize(new String(bArr, StandardCharsets.UTF_8), type, serializerEncoding);
    }

    default <T> T deserializeHeader(Header header, Type type) throws IOException {
        return (T) deserialize(new HttpHeaders().add(header.getName(), header.getValue()), type);
    }

    String serialize(Object obj, SerializerEncoding serializerEncoding) throws IOException;

    default void serialize(Object obj, SerializerEncoding serializerEncoding, OutputStream outputStream) throws IOException {
        String strSerialize = serialize(obj, serializerEncoding);
        if (strSerialize != null) {
            outputStream.write(strSerialize.getBytes(StandardCharsets.UTF_8));
        }
    }

    default String serializeIterable(Iterable<?> iterable, CollectionFormat collectionFormat) {
        if (iterable == null) {
            return null;
        }
        return (String) StreamSupport.stream(iterable.spliterator(), false).map(new Function() { // from class: com.azure.core.util.serializer.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.serializeRaw(obj);
            }
        }).map(new Function() { // from class: com.azure.core.util.serializer.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SerializerAdapter.a((String) obj);
            }
        }).collect(Collectors.joining(collectionFormat.getDelimiter()));
    }

    String serializeList(List<?> list, CollectionFormat collectionFormat);

    String serializeRaw(Object obj);

    default byte[] serializeToBytes(Object obj, SerializerEncoding serializerEncoding) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        serialize(obj, serializerEncoding, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    default <T> T deserialize(InputStream inputStream, Type type, SerializerEncoding serializerEncoding) throws IOException {
        if (inputStream == null) {
            return (T) deserialize((String) null, type, serializerEncoding);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return (T) deserialize(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name()), type, serializerEncoding);
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }
}
