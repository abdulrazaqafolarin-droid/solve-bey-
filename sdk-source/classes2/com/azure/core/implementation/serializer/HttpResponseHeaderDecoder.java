package com.azure.core.implementation.serializer;

import com.azure.core.exception.HttpResponseException;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.serializer.SerializerAdapter;
import java.io.IOException;
import java.lang.reflect.Type;
import reactor.core.Exceptions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class HttpResponseHeaderDecoder {
    public static Object a(HttpResponse httpResponse, SerializerAdapter serializerAdapter, Type type) {
        if (type == null) {
            return null;
        }
        try {
            return serializerAdapter.deserialize(httpResponse.getHeaders(), type);
        } catch (IOException e) {
            throw Exceptions.propagate(new HttpResponseException("HTTP response has malformed headers", httpResponse, (Throwable) e));
        }
    }
}
