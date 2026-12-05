package com.azure.core.models;

import com.azure.core.implementation.GeoObjectHelper;
import com.azure.core.util.CoreUtils;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.azure.json.WriteValueCallback;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "Point", value = GeoPoint.class), @JsonSubTypes.Type(name = "LineString", value = GeoLineString.class), @JsonSubTypes.Type(name = "Polygon", value = GeoPolygon.class), @JsonSubTypes.Type(name = "MultiPoint", value = GeoPointCollection.class), @JsonSubTypes.Type(name = "MultiLineString", value = GeoLineStringCollection.class), @JsonSubTypes.Type(name = "MultiPolygon", value = GeoPolygonCollection.class), @JsonSubTypes.Type(name = "GeometryCollection", value = GeoCollection.class)})
public abstract class GeoObject implements JsonSerializable<GeoObject> {
    public final GeoBoundingBox a;
    public final Map<String, Object> b;

    static {
        GeoObjectHelper.setAccessor(new GeoObjectHelper.GeoObjectAccessor() { // from class: com.azure.core.models.p
            @Override // com.azure.core.implementation.GeoObjectHelper.GeoObjectAccessor
            public final Map getCustomProperties(GeoObject geoObject) {
                return geoObject.getCustomProperties();
            }
        });
    }

    public GeoObject(GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        this.a = geoBoundingBox;
        if (map == null) {
            this.b = null;
        } else {
            this.b = Collections.unmodifiableMap(new HashMap(map));
        }
    }

    public static /* synthetic */ GeoObject b(JsonReader jsonReader) throws IOException {
        String string;
        JsonReader jsonReaderBufferObject = jsonReader.bufferObject();
        jsonReaderBufferObject.nextToken();
        while (true) {
            if (jsonReaderBufferObject.nextToken() == JsonToken.END_OBJECT) {
                string = null;
                break;
            }
            String fieldName = jsonReaderBufferObject.getFieldName();
            jsonReaderBufferObject.nextToken();
            if ("type".equals(fieldName)) {
                string = jsonReaderBufferObject.getString();
                break;
            }
            jsonReaderBufferObject.skipChildren();
        }
        if (string != null) {
            jsonReaderBufferObject = jsonReaderBufferObject.reset();
        }
        if ("Point".equals(string)) {
            return GeoPoint.fromJson(jsonReaderBufferObject);
        }
        if ("MultiPoint".equals(string)) {
            return GeoPointCollection.fromJson(jsonReaderBufferObject);
        }
        if ("Polygon".equals(string)) {
            return GeoPolygon.fromJson(jsonReaderBufferObject);
        }
        if ("MultiPolygon".equals(string)) {
            return GeoPolygonCollection.fromJson(jsonReaderBufferObject);
        }
        if ("LineString".equals(string)) {
            return GeoLineString.fromJson(jsonReaderBufferObject);
        }
        if ("MultiLineString".equals(string)) {
            return GeoLineStringCollection.fromJson(jsonReaderBufferObject);
        }
        if ("GeometryCollection".equals(string)) {
            return GeoCollection.fromJson(jsonReaderBufferObject);
        }
        throw new IllegalStateException("Discriminator field 'type' didn't match one of the expected values 'Point', 'MultiPoint', 'Polygon', 'MultiPolygon', 'LineString', 'MultiLineString', or 'GeometryCollection'. It was: '" + string + "'.");
    }

    public static GeoObject fromJson(JsonReader jsonReader) throws IOException {
        return (GeoObject) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.n
            public final Object read(Object obj) {
                return GeoObject.b((JsonReader) obj);
            }
        });
    }

    public JsonWriter c(JsonWriter jsonWriter) throws IOException {
        if (!CoreUtils.isNullOrEmpty(this.b)) {
            for (Map.Entry<String, Object> entry : this.b.entrySet()) {
                jsonWriter.writeUntypedField(String.valueOf(entry.getKey()), entry.getValue());
            }
        }
        return jsonWriter;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoObject)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        GeoObject geoObject = (GeoObject) obj;
        return Objects.equals(this.a, geoObject.a) && Objects.equals(this.b, geoObject.b);
    }

    public final GeoBoundingBox getBoundingBox() {
        return this.a;
    }

    public final Map<String, Object> getCustomProperties() {
        return this.b;
    }

    @JsonProperty("type")
    public abstract GeoObjectType getType();

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeJsonField("bbox", getBoundingBox());
        Map<String, Object> customProperties = getCustomProperties();
        if (!CoreUtils.isNullOrEmpty(customProperties)) {
            jsonWriter.writeMap(customProperties, new WriteValueCallback() { // from class: com.azure.core.models.o
                public final void write(Object obj, Object obj2) {
                    ((JsonWriter) obj).writeUntyped(obj2);
                }
            });
        }
        return jsonWriter.writeEndObject();
    }
}
