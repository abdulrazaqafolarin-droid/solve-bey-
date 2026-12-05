package com.azure.core.implementation.jackson;

import com.azure.core.http.HttpHeaders;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class HttpHeadersSerializer extends JsonSerializer<HttpHeaders> {
    public static SimpleModule d() {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addSerializer(HttpHeaders.class, new HttpHeadersSerializer());
        return simpleModule;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(HttpHeaders httpHeaders, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeObject(httpHeaders.toMap());
    }
}
