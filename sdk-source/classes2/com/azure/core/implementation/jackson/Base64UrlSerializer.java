package com.azure.core.implementation.jackson;

import com.azure.core.util.Base64Url;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class Base64UrlSerializer extends JsonSerializer<Base64Url> {
    public static SimpleModule d() {
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addSerializer(Base64Url.class, new Base64UrlSerializer());
        return simpleModule;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(Base64Url base64Url, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeString(base64Url.toString());
    }
}
