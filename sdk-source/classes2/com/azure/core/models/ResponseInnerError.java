package com.azure.core.models;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ResponseInnerError implements JsonSerializable<ResponseInnerError> {

    @JsonProperty(JThirdPlatFormInterface.KEY_CODE)
    public String a;

    @JsonProperty("innererror")
    public ResponseInnerError b;

    public static ResponseInnerError b(JsonReader jsonReader) throws IOException {
        return (ResponseInnerError) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.h0
            public final Object read(Object obj) {
                return ResponseInnerError.c((JsonReader) obj);
            }
        });
    }

    public static /* synthetic */ ResponseInnerError c(JsonReader jsonReader) throws IOException {
        ResponseInnerError responseInnerError = new ResponseInnerError();
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if (JThirdPlatFormInterface.KEY_CODE.equals(fieldName)) {
                responseInnerError.a = jsonReader.getString();
            } else if ("innererror".equals(fieldName)) {
                responseInnerError.b = b(jsonReader);
            } else {
                jsonReader.skipChildren();
            }
        }
        return responseInnerError;
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        return jsonWriter.writeStartObject().writeStringField(JThirdPlatFormInterface.KEY_CODE, this.a).writeJsonField("innererror", this.b).writeEndObject();
    }
}
