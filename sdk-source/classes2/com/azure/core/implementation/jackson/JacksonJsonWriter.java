package com.azure.core.implementation.jackson;

import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriteContext;
import com.azure.json.JsonWriter;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JacksonJsonWriter extends JsonWriter {
    public static final ClientLogger c = new ClientLogger((Class<?>) JacksonJsonWriter.class);
    public final JsonGenerator a;
    public JsonWriteContext b = JsonWriteContext.ROOT;

    public JacksonJsonWriter(JsonGenerator jsonGenerator) {
        Objects.requireNonNull(jsonGenerator, "Cannot create a Jackson-based instance of com.azure.json.JsonWriter with a null Jackson JsonGenerator.");
        this.a = jsonGenerator;
    }

    public void close() throws IOException {
        if (this.b == JsonWriteContext.COMPLETED) {
            this.a.flush();
            this.a.close();
            return;
        }
        throw c.logExceptionAsError(new IllegalStateException("Writing of the JSON object must be completed before the writer can be closed. Current writing state is '" + this.b.getWriteState() + "'."));
    }

    public JsonWriter flush() throws IOException {
        this.a.flush();
        return this;
    }

    public JsonWriteContext getWriteContext() {
        return this.b;
    }

    public JsonWriter writeBinary(byte[] bArr) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.STRING;
        jsonWriteContext.validateToken(jsonToken);
        if (bArr == null) {
            this.a.writeNull();
        } else {
            this.a.writeBinary(bArr);
        }
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeBoolean(boolean z) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.BOOLEAN;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeBoolean(z);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeDouble(double d) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NUMBER;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNumber(d);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeEndArray() throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.END_ARRAY;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeEndArray();
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeEndObject() throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.END_OBJECT;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeEndObject();
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeFieldName(String str) throws IOException {
        Objects.requireNonNull(str, "'fieldName' cannot be null.");
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.FIELD_NAME;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeFieldName(str);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeFloat(float f) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NUMBER;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNumber(f);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeInt(int i2) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NUMBER;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNumber(i2);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeLong(long j2) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NUMBER;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNumber(j2);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeNull() throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NULL;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNull();
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeRawValue(String str) throws IOException {
        Objects.requireNonNull(str, "'value' cannot be null.");
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.STRING;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeRawValue(str);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeStartArray() throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.START_ARRAY;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeStartArray();
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeStartObject() throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.START_OBJECT;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeStartObject();
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeString(String str) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.STRING;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeString(str);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }
}
