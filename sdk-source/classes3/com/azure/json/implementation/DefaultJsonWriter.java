package com.azure.json.implementation;

import com.azure.json.JsonOptions;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriteContext;
import com.azure.json.JsonWriter;
import com.azure.json.implementation.jackson.core.JsonFactory;
import com.azure.json.implementation.jackson.core.JsonGenerator;
import com.azure.json.implementation.jackson.core.json.JsonWriteFeature;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class DefaultJsonWriter extends JsonWriter {
    public static final JsonFactory c = JsonFactory.builder().build();
    public final JsonGenerator a;
    public JsonWriteContext b = JsonWriteContext.ROOT;

    public DefaultJsonWriter(JsonGenerator jsonGenerator, JsonOptions jsonOptions) {
        this.a = jsonGenerator;
        jsonGenerator.configure(JsonWriteFeature.WRITE_NAN_AS_STRINGS.mappedFeature(), jsonOptions.isNonNumericNumbersSupported());
    }

    public static JsonWriter toStream(OutputStream outputStream, JsonOptions jsonOptions) throws IOException {
        Objects.requireNonNull(outputStream, "'json' cannot be null.");
        return new DefaultJsonWriter(c.createGenerator(outputStream), jsonOptions);
    }

    public static JsonWriter toWriter(Writer writer, JsonOptions jsonOptions) throws IOException {
        Objects.requireNonNull(writer, "'json' cannot be null.");
        return new DefaultJsonWriter(c.createGenerator(writer), jsonOptions);
    }

    public void close() throws IOException {
        if (this.b == JsonWriteContext.COMPLETED) {
            this.a.flush();
            this.a.close();
        } else {
            throw new IllegalStateException("Writing of the JSON object must be completed before the writer can be closed. Current writing state is '" + this.b.getWriteState() + "'.");
        }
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

    public JsonWriter writeBoolean(boolean z2) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.BOOLEAN;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeBoolean(z2);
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

    public JsonWriter writeInt(int i) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NUMBER;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNumber(i);
        this.b = this.b.updateContext(jsonToken);
        return this;
    }

    public JsonWriter writeLong(long j) throws IOException {
        JsonWriteContext jsonWriteContext = this.b;
        JsonToken jsonToken = JsonToken.NUMBER;
        jsonWriteContext.validateToken(jsonToken);
        this.a.writeNumber(j);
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
