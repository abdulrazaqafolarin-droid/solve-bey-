package com.azure.core.models;

import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.azure.json.WriteValueCallback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoCollection extends GeoObject {
    public final List<GeoObject> c;

    public GeoCollection(List<GeoObject> list) {
        this(list, null, null);
    }

    public static /* synthetic */ GeoCollection e(JsonReader jsonReader) throws IOException {
        List array = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.GEOMETRY_COLLECTION.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'GeometryCollection'. The found 'type' was '" + string + "'.");
                }
            } else if ("geometries".equals(fieldName)) {
                array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.g
                    public final Object read(Object obj) {
                        return GeoObject.fromJson((JsonReader) obj);
                    }
                });
            } else if ("bbox".equals(fieldName)) {
                geoBoundingBoxFromJson = GeoBoundingBox.fromJson(jsonReader);
            } else {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(fieldName, jsonReader.readUntyped());
            }
        }
        return new GeoCollection(array, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static GeoCollection fromJson(JsonReader jsonReader) throws IOException {
        return (GeoCollection) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.f
            public final Object read(Object obj) {
                return GeoCollection.e((JsonReader) obj);
            }
        });
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoCollection)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        GeoCollection geoCollection = (GeoCollection) obj;
        return super.equals(geoCollection) && Objects.equals(this.c, geoCollection.c);
    }

    public List<GeoObject> getGeometries() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.GEOMETRY_COLLECTION;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.GEOMETRY_COLLECTION.toString()).writeArrayField("geometries", this.c, new WriteValueCallback() { // from class: com.azure.core.models.e
            public final void write(Object obj, Object obj2) {
                ((JsonWriter) obj).writeJson((GeoObject) obj2);
            }
        }).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    public GeoCollection(List<GeoObject> list, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(list, "'geometries' cannot be null.");
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }
}
