package com.azure.core.models;

import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoLineString extends GeoObject {
    public final GeoArray<GeoPosition> c;

    public GeoLineString(List<GeoPosition> list) {
        this(list, null, null);
    }

    public static /* synthetic */ GeoLineString e(JsonReader jsonReader) throws IOException {
        List array = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.LINE_STRING.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'LineString'. The found 'type' was '" + string + "'.");
                }
            } else if ("coordinates".equals(fieldName)) {
                array = jsonReader.readArray(new j());
            } else if ("bbox".equals(fieldName)) {
                geoBoundingBoxFromJson = GeoBoundingBox.fromJson(jsonReader);
            } else {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(fieldName, jsonReader.readUntyped());
            }
        }
        return new GeoLineString(array, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static GeoLineString fromJson(JsonReader jsonReader) throws IOException {
        return (GeoLineString) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.h
            public final Object read(Object obj) {
                return GeoLineString.e((JsonReader) obj);
            }
        });
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoLineString)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        GeoLineString geoLineString = (GeoLineString) obj;
        return super.equals(geoLineString) && Objects.equals(this.c, geoLineString.c);
    }

    public List<GeoPosition> getCoordinates() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.LINE_STRING;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.LINE_STRING.toString()).writeArrayField("coordinates", getCoordinates(), new i()).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    public GeoLineString(List<GeoPosition> list, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(list, "'positions' cannot be null.");
        this.c = new GeoArray<>(new ArrayList(list));
    }
}
