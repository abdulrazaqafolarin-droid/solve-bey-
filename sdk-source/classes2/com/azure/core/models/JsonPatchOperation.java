package com.azure.core.models;

import com.azure.core.implementation.Option;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@JsonSerialize(using = JsonPatchOperationSerializer.class)
final class JsonPatchOperation implements JsonSerializable<JsonPatchOperation> {
    public final JsonPatchOperationKind a;
    public final String b;
    public final String c;
    public final Option<String> d;

    public JsonPatchOperation(JsonPatchOperationKind jsonPatchOperationKind, String str, String str2, Option<String> option) {
        this.a = jsonPatchOperationKind;
        this.b = str;
        this.c = str2;
        this.d = option;
    }

    public static JsonPatchOperation c(JsonReader jsonReader) throws IOException {
        return (JsonPatchOperation) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.c0
            public final Object read(Object obj) {
                return JsonPatchOperation.h((JsonReader) obj);
            }
        });
    }

    public static /* synthetic */ JsonPatchOperation h(JsonReader jsonReader) throws IOException {
        Option optionUninitialized = Option.uninitialized();
        JsonPatchOperationKind jsonPatchOperationKindE = null;
        String string = null;
        String string2 = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("op".equals(fieldName)) {
                jsonPatchOperationKindE = JsonPatchOperationKind.e(jsonReader.getString());
            } else if ("from".equals(fieldName)) {
                string = jsonReader.getString();
            } else if ("path".equals(fieldName)) {
                string2 = jsonReader.getString();
            } else if ("value".equals(fieldName)) {
                optionUninitialized = Option.of(jsonReader.getString());
            } else {
                jsonReader.skipChildren();
            }
        }
        return new JsonPatchOperation(jsonPatchOperationKindE, string, string2, optionUninitialized);
    }

    public StringBuilder b(StringBuilder sb) {
        sb.append("{\"op\":\"");
        sb.append(this.a.toString());
        sb.append("\"");
        if (this.b != null) {
            sb.append(",\"from\":\"");
            sb.append(this.b);
            sb.append("\"");
        }
        sb.append(",\"path\":\"");
        sb.append(this.c);
        sb.append("\"");
        if (this.d.isInitialized()) {
            sb.append(",\"value\":");
            sb.append(this.d.getValue());
        }
        sb.append("}");
        return sb;
    }

    public String d() {
        return this.b;
    }

    public JsonPatchOperationKind e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JsonPatchOperation)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        JsonPatchOperation jsonPatchOperation = (JsonPatchOperation) obj;
        return Objects.equals(this.a, jsonPatchOperation.a) && Objects.equals(this.b, jsonPatchOperation.b) && Objects.equals(this.c, jsonPatchOperation.c) && Objects.equals(this.d, jsonPatchOperation.d);
    }

    public String f() {
        return this.c;
    }

    public Option<String> g() {
        return this.d;
    }

    public int hashCode() {
        String string = this.a.toString();
        String str = this.b;
        String str2 = this.c;
        Option<String> option = this.d;
        return Objects.hash(string, str, str2, option == null ? null : option.getValue());
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("op", this.a.toString()).writeStringField("from", this.b).writeStringField("path", this.c);
        if (this.d.isInitialized()) {
            if (this.d.getValue() == null) {
                jsonWriter.writeNullField("value");
            } else {
                jsonWriter.writeRawField("value", this.d.getValue());
            }
        }
        return jsonWriter.writeEndObject();
    }

    public String toString() {
        return b(new StringBuilder()).toString();
    }
}
