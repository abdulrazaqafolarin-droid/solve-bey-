package com.azure.core.models;

import com.azure.core.implementation.Option;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JsonPatchOperationSerializer extends JsonSerializer<JsonPatchOperation> {
    public static final SimpleModule a = new SimpleModule().addSerializer(JsonPatchOperation.class, new JsonPatchOperationSerializer());

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void serialize(JsonPatchOperation jsonPatchOperation, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeStringField("op", jsonPatchOperation.e().toString());
        String strD = jsonPatchOperation.d();
        if (strD != null) {
            jsonGenerator.writeStringField("from", strD);
        }
        jsonGenerator.writeStringField("path", jsonPatchOperation.f());
        Option<String> optionG = jsonPatchOperation.g();
        if (optionG.isInitialized()) {
            String value = optionG.getValue();
            if (value != null) {
                jsonGenerator.writeFieldName("value");
                jsonGenerator.writeRawValue(value);
            } else {
                jsonGenerator.writeNullField("value");
            }
        }
        jsonGenerator.writeEndObject();
    }
}
