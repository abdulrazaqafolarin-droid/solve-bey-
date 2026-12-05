package com.azure.core.models;

import com.azure.core.util.CoreUtils;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JsonPatchDocumentSerializer extends JsonSerializer<JsonPatchDocument> {
    public static final SimpleModule a = new SimpleModule().addSerializer(JsonPatchDocument.class, new JsonPatchDocumentSerializer());

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void serialize(JsonPatchDocument jsonPatchDocument, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        List<JsonPatchOperation> listE = jsonPatchDocument.e();
        if (CoreUtils.isNullOrEmpty(listE)) {
            return;
        }
        jsonGenerator.writeStartArray();
        Iterator<JsonPatchOperation> it = listE.iterator();
        while (it.hasNext()) {
            jsonGenerator.writeObject(it.next());
        }
        jsonGenerator.writeEndArray();
    }
}
