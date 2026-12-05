package com.azure.core.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.azure.core.util.BinaryData;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonProviders;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class CloudEvent implements JsonSerializable<CloudEvent> {
    public static final ClientLogger m = new ClientLogger((Class<?>) CloudEvent.class);
    public static final Set<String> n;
    public static final String o;

    @JsonProperty(required = true, value = TtmlNode.ATTR_ID)
    public String a;

    @JsonProperty(required = true, value = "source")
    public String b;

    @JsonProperty("data")
    @JsonDeserialize(using = AnyToStringDeserializer.class)
    @JsonRawValue
    public String c;

    @JsonProperty("data_base64")
    public String d;

    @JsonProperty(required = true, value = "type")
    public String e;

    @JsonProperty("time")
    public OffsetDateTime f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JsonProperty(required = true, value = "specversion")
    public String f1236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JsonProperty("dataschema")
    public String f1237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @JsonProperty("datacontenttype")
    public String f1238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @JsonProperty("subject")
    public String f1239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @JsonIgnore
    public Map<String, Object> f1240k;

    @JsonIgnore
    public BinaryData l;

    public static final class AnyToStringDeserializer extends JsonDeserializer<String> {
        public String deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return jsonParser.readValueAsTree().toString();
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("specversion", TtmlNode.ATTR_ID, "source", "type", "datacontenttype", "dataschema", "subject", "time", "data", "data_base64"));
        n = hashSet;
        o = "Extension attribute 'name' must have only lower-case alphanumeric characters and not be one of the CloudEvent reserved attribute names: " + String.join(", ", hashSet);
    }

    public CloudEvent(String str, String str2, BinaryData binaryData, CloudEventDataFormat cloudEventDataFormat, String str3) {
        Objects.requireNonNull(str, "'source' cannot be null.");
        this.b = str;
        Objects.requireNonNull(str2, "'type' cannot be null.");
        this.e = str2;
        if (binaryData != null) {
            Objects.requireNonNull(cloudEventDataFormat, "'format' cannot be null when 'data' isn't null.");
            if (CloudEventDataFormat.BYTES == cloudEventDataFormat) {
                this.d = Base64.getEncoder().encodeToString(binaryData.toBytes());
            } else {
                try {
                    JsonReader jsonReaderCreateReader = JsonProviders.createReader(binaryData.toBytes());
                    try {
                        JsonToken jsonTokenNextToken = jsonReaderCreateReader.nextToken();
                        if (jsonTokenNextToken == JsonToken.START_OBJECT || jsonTokenNextToken == JsonToken.START_ARRAY) {
                            this.c = jsonReaderCreateReader.readChildren();
                        } else if (jsonTokenNextToken == JsonToken.STRING) {
                            this.c = "\"" + jsonReaderCreateReader.getString() + "\"";
                        } else {
                            this.c = jsonReaderCreateReader.getString();
                        }
                        jsonReaderCreateReader.close();
                    } catch (Throwable th) {
                        if (jsonReaderCreateReader != null) {
                            try {
                                jsonReaderCreateReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    throw m.logExceptionAsError(new IllegalArgumentException("'data' isn't in valid Json format", e));
                }
            }
        }
        this.f1238i = str3;
        this.a = CoreUtils.randomUuid().toString();
        this.f1236g = "1.0";
        this.l = binaryData;
        this.f = OffsetDateTime.now(ZoneOffset.UTC);
    }

    public static /* synthetic */ OffsetDateTime c(JsonReader jsonReader) throws IOException {
        return OffsetDateTime.parse(jsonReader.getString());
    }

    public static /* synthetic */ CloudEvent d(JsonReader jsonReader, JsonReader jsonReader2) throws IOException {
        CloudEvent cloudEvent = new CloudEvent();
        while (jsonReader2.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader2.getFieldName();
            JsonToken jsonTokenNextToken = jsonReader2.nextToken();
            if (TtmlNode.ATTR_ID.equals(fieldName)) {
                cloudEvent.a = jsonReader2.getString();
            } else if ("source".equals(fieldName)) {
                cloudEvent.b = jsonReader2.getString();
            } else if ("data".equals(fieldName)) {
                if (jsonTokenNextToken == JsonToken.START_OBJECT || jsonTokenNextToken == JsonToken.START_ARRAY) {
                    cloudEvent.c = jsonReader.readChildren();
                } else if (jsonTokenNextToken == JsonToken.STRING) {
                    cloudEvent.c = "\"" + jsonReader.getRawText() + "\"";
                } else {
                    cloudEvent.c = jsonReader.getString();
                }
            } else if ("data_base64".equals(fieldName)) {
                cloudEvent.d = jsonReader2.getString();
            } else if ("type".equals(fieldName)) {
                cloudEvent.e = jsonReader2.getString();
            } else if ("time".equals(fieldName)) {
                cloudEvent.f = (OffsetDateTime) jsonReader2.getNullable(new ReadValueCallback() { // from class: com.azure.core.models.c
                    public final Object read(Object obj) {
                        return CloudEvent.c((JsonReader) obj);
                    }
                });
            } else if ("specversion".equals(fieldName)) {
                cloudEvent.f1236g = jsonReader2.getString();
            } else if ("dataschema".equals(fieldName)) {
                cloudEvent.f1237h = jsonReader2.getString();
            } else if ("datacontenttype".equals(fieldName)) {
                cloudEvent.f1238i = jsonReader2.getString();
            } else if ("subject".equals(fieldName)) {
                cloudEvent.f1239j = jsonReader2.getString();
            } else {
                if (cloudEvent.f1240k == null) {
                    cloudEvent.f1240k = new LinkedHashMap();
                }
                cloudEvent.f1240k.put(fieldName, jsonReader2.readUntyped());
            }
        }
        return cloudEvent;
    }

    public static boolean e(String str) {
        if (n.contains(str)) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < '0' || cCharAt > '9')) {
                return false;
            }
        }
        return true;
    }

    public static CloudEvent fromJson(final JsonReader jsonReader) throws IOException {
        return (CloudEvent) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.b
            public final Object read(Object obj) {
                return CloudEvent.d(jsonReader, (JsonReader) obj);
            }
        });
    }

    public static List<CloudEvent> fromString(String str) {
        return fromString(str, false);
    }

    @JsonAnySetter
    public CloudEvent addExtensionAttribute(String str, Object obj) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        Objects.requireNonNull(obj, "'value' cannot be null.");
        if (!e(str)) {
            throw m.logExceptionAsError(new IllegalArgumentException(o));
        }
        if (this.f1240k == null) {
            this.f1240k = new HashMap();
        }
        this.f1240k.put(str, obj);
        return this;
    }

    public BinaryData getData() {
        if (this.l == null) {
            String str = this.c;
            if (str != null) {
                this.l = BinaryData.fromString(str);
            } else if (this.d != null) {
                this.l = BinaryData.fromBytes(Base64.getDecoder().decode(this.d));
            }
        }
        return this.l;
    }

    public String getDataContentType() {
        return this.f1238i;
    }

    public String getDataSchema() {
        return this.f1237h;
    }

    @JsonAnyGetter
    public Map<String, Object> getExtensionAttributes() {
        Map<String, Object> map = this.f1240k;
        return map == null ? Collections.emptyMap() : Collections.unmodifiableMap(map);
    }

    public String getId() {
        return this.a;
    }

    public String getSource() {
        return this.b;
    }

    public String getSubject() {
        return this.f1239j;
    }

    public OffsetDateTime getTime() {
        return this.f;
    }

    public String getType() {
        return this.e;
    }

    public CloudEvent setDataSchema(String str) {
        this.f1237h = str;
        return this;
    }

    public CloudEvent setId(String str) {
        Objects.requireNonNull(str, "'id' cannot be null");
        if (str.isEmpty()) {
            throw m.logExceptionAsError(new IllegalArgumentException("'id' cannot be empty"));
        }
        this.a = str;
        return this;
    }

    public CloudEvent setSubject(String str) {
        this.f1239j = str;
        return this;
    }

    public CloudEvent setTime(OffsetDateTime offsetDateTime) {
        this.f = offsetDateTime;
        return this;
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField(TtmlNode.ATTR_ID, this.a).writeStringField("source", this.b);
        String str = this.d;
        if (str != null) {
            jsonWriter.writeStringField("data_base64", str);
        } else {
            String str2 = this.c;
            if (str2 != null) {
                jsonWriter.writeRawField("data", str2);
            } else {
                jsonWriter.writeNullField("data");
            }
        }
        jsonWriter.writeStringField("type", this.e);
        OffsetDateTime offsetDateTime = this.f;
        if (offsetDateTime != null) {
            jsonWriter.writeStringField("time", offsetDateTime.toString());
        }
        jsonWriter.writeStringField("specversion", this.f1236g).writeStringField("dataschema", this.f1237h).writeStringField("datacontenttype", this.f1238i).writeStringField("subject", this.f1239j);
        if (!CoreUtils.isNullOrEmpty(this.f1240k)) {
            for (Map.Entry<String, Object> entry : this.f1240k.entrySet()) {
                jsonWriter.writeUntypedField(String.valueOf(entry.getKey()), entry.getValue());
            }
        }
        return jsonWriter.writeEndObject();
    }

    public static List<CloudEvent> fromString(String str, boolean z) {
        List<CloudEvent> array;
        Objects.requireNonNull(str, "'cloudEventsJson' cannot be null");
        try {
            JsonReader jsonReaderCreateReader = JsonProviders.createReader(str);
            try {
                JsonToken jsonTokenNextToken = jsonReaderCreateReader.nextToken();
                if (jsonTokenNextToken == JsonToken.START_OBJECT) {
                    array = new ArrayList<>(1);
                    array.add((CloudEvent) jsonReaderCreateReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.a
                        public final Object read(Object obj) {
                            return CloudEvent.fromJson((JsonReader) obj);
                        }
                    }));
                } else {
                    if (jsonTokenNextToken != JsonToken.START_ARRAY) {
                        if (jsonTokenNextToken == JsonToken.NULL) {
                            jsonReaderCreateReader.close();
                            return null;
                        }
                        throw m.logExceptionAsError(new IllegalArgumentException("JSON string started at an invalid state for reading a single instance or an array of CloudEvents. Starting token was: " + jsonTokenNextToken));
                    }
                    array = jsonReaderCreateReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.a
                        public final Object read(Object obj) {
                            return CloudEvent.fromJson((JsonReader) obj);
                        }
                    });
                }
                jsonReaderCreateReader.close();
                if (!z && array != null) {
                    for (int i2 = 0; i2 < array.size(); i2++) {
                        CloudEvent cloudEvent = array.get(i2);
                        if (cloudEvent.getId() == null || cloudEvent.getSource() == null || cloudEvent.getType() == null) {
                            ArrayList arrayList = new ArrayList();
                            if (cloudEvent.getId() == null) {
                                arrayList.add("'id'");
                            }
                            if (cloudEvent.getSource() == null) {
                                arrayList.add("'source'");
                            }
                            if (cloudEvent.getType() == null) {
                                arrayList.add("'type'");
                            }
                            throw m.logExceptionAsError(new IllegalArgumentException("'id', 'source' and 'type' are mandatory attributes for a CloudEvent according to the spec. This JSON string doesn't have " + CoreUtils.stringJoin(", ", arrayList) + " for the object at index " + i2 + ". Please make sure the input Json string has the required attributes or use CloudEvent.fromString(cloudEventsJson, true) to skip the null check."));
                        }
                    }
                }
                return array;
            } catch (Throwable th) {
                if (jsonReaderCreateReader != null) {
                    try {
                        jsonReaderCreateReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw m.logExceptionAsError(new IllegalArgumentException(e));
        }
    }

    public CloudEvent() {
    }
}
