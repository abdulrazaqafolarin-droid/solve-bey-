package com.azure.core.models;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.azure.json.WriteValueCallback;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ResponseError implements JsonSerializable<ResponseError> {

    @JsonProperty(JThirdPlatFormInterface.KEY_CODE)
    public final String a;

    @JsonProperty("message")
    public final String b;

    @JsonProperty("target")
    public String c;

    @JsonProperty("innererror")
    public ResponseInnerError d;

    @JsonProperty("details")
    public List<ResponseError> e;

    @JsonCreator
    public ResponseError(@JsonProperty(required = true, value = JThirdPlatFormInterface.KEY_CODE) String str, @JsonProperty(required = true, value = "message") String str2) {
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ ResponseError c(JsonReader jsonReader) throws IOException {
        JsonReader jsonReaderBufferObject = jsonReader.bufferObject();
        jsonReaderBufferObject.nextToken();
        while (jsonReaderBufferObject.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReaderBufferObject.getFieldName();
            jsonReaderBufferObject.nextToken();
            if ("error".equals(fieldName)) {
                return e(jsonReaderBufferObject);
            }
            jsonReaderBufferObject.skipChildren();
        }
        return e(jsonReaderBufferObject.reset());
    }

    public static /* synthetic */ ResponseError d(JsonReader jsonReader) throws IOException {
        String string = null;
        String string2 = null;
        ResponseInnerError responseInnerErrorB = null;
        List<ResponseError> array = null;
        boolean z = false;
        boolean z2 = false;
        String string3 = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if (JThirdPlatFormInterface.KEY_CODE.equalsIgnoreCase(fieldName)) {
                string = jsonReader.getString();
                z = true;
            } else if ("message".equalsIgnoreCase(fieldName)) {
                string3 = jsonReader.getString();
                z2 = true;
            } else if ("target".equalsIgnoreCase(fieldName)) {
                string2 = jsonReader.getString();
            } else if ("innererror".equalsIgnoreCase(fieldName)) {
                responseInnerErrorB = ResponseInnerError.b(jsonReader);
            } else if ("details".equalsIgnoreCase(fieldName)) {
                array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.g0
                    public final Object read(Object obj) {
                        return ResponseError.fromJson((JsonReader) obj);
                    }
                });
            } else {
                jsonReader.skipChildren();
            }
        }
        if (!z && !z2) {
            throw new IllegalStateException("Missing required properties: code, message");
        }
        if (!z) {
            throw new IllegalStateException("Missing required property: code");
        }
        if (z2) {
            return new ResponseError(string, string3).h(string2).g(responseInnerErrorB).f(array);
        }
        throw new IllegalStateException("Missing required property: message");
    }

    public static ResponseError e(JsonReader jsonReader) throws IOException {
        return (ResponseError) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.f0
            public final Object read(Object obj) {
                return ResponseError.d((JsonReader) obj);
            }
        });
    }

    public static ResponseError fromJson(JsonReader jsonReader) throws IOException {
        return (ResponseError) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.d0
            public final Object read(Object obj) {
                return ResponseError.c((JsonReader) obj);
            }
        });
    }

    public ResponseError f(List<ResponseError> list) {
        this.e = list;
        return this;
    }

    public ResponseError g(ResponseInnerError responseInnerError) {
        this.d = responseInnerError;
        return this;
    }

    public String getCode() {
        return this.a;
    }

    public String getMessage() {
        return this.b;
    }

    public ResponseError h(String str) {
        this.c = str;
        return this;
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        return jsonWriter.writeStartObject().writeStringField(JThirdPlatFormInterface.KEY_CODE, this.a).writeStringField("message", this.b).writeStringField("target", this.c).writeJsonField("innererror", this.d).writeArrayField("details", this.e, new WriteValueCallback() { // from class: com.azure.core.models.e0
            public final void write(Object obj, Object obj2) {
                ((JsonWriter) obj).writeJson((ResponseError) obj2);
            }
        }).writeEndObject();
    }
}
