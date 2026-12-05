package com.azure.core.util.polling;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.azure.core.models.ResponseError;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PollOperationDetails implements JsonSerializable<PollOperationDetails> {

    @JsonProperty(required = true, value = TtmlNode.ATTR_ID)
    public final String a;

    @JsonProperty("error")
    public ResponseError b;

    @JsonCreator
    public PollOperationDetails(@JsonProperty(required = true, value = TtmlNode.ATTR_ID) String str) {
        this.a = str;
    }

    public static /* synthetic */ PollOperationDetails b(JsonReader jsonReader) throws IOException {
        boolean z = false;
        String string = null;
        ResponseError responseErrorFromJson = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if (TtmlNode.ATTR_ID.equals(fieldName)) {
                string = jsonReader.getString();
                z = true;
            } else if ("error".equals(fieldName)) {
                responseErrorFromJson = ResponseError.fromJson(jsonReader);
            } else {
                jsonReader.skipChildren();
            }
        }
        if (!z) {
            throw new IllegalStateException("Missing required property: id");
        }
        PollOperationDetails pollOperationDetails = new PollOperationDetails(string);
        pollOperationDetails.b = responseErrorFromJson;
        return pollOperationDetails;
    }

    public static PollOperationDetails fromJson(JsonReader jsonReader) throws IOException {
        return (PollOperationDetails) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.util.polling.c0
            public final Object read(Object obj) {
                return PollOperationDetails.b((JsonReader) obj);
            }
        });
    }

    public ResponseError getError() {
        return this.b;
    }

    public String getOperationId() {
        return this.a;
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        return jsonWriter.writeStartObject().writeStringField(TtmlNode.ATTR_ID, this.a).writeJsonField("error", this.b).writeEndObject();
    }
}
