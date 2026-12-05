package com.azure.core.models;

import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoPolygon extends GeoObject {
    public final List<GeoLinearRing> c;

    public GeoPolygon(GeoLinearRing geoLinearRing) {
        this(geoLinearRing, (GeoBoundingBox) null, (Map<String, Object>) null);
    }

    public static /* synthetic */ GeoPolygon f(JsonReader jsonReader) throws IOException {
        List array = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.POLYGON.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'Polygon'. The found 'type' was '" + string + "'.");
                }
            } else if ("coordinates".equals(fieldName)) {
                array = jsonReader.readArray(new v());
            } else if ("bbox".equals(fieldName)) {
                geoBoundingBoxFromJson = GeoBoundingBox.fromJson(jsonReader);
            } else {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(fieldName, jsonReader.readUntyped());
            }
        }
        return new GeoPolygon((List<GeoLinearRing>) array, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static GeoPolygon fromJson(JsonReader jsonReader) throws IOException {
        return (GeoPolygon) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.t
            public final Object read(Object obj) {
                return GeoPolygon.f((JsonReader) obj);
            }
        });
    }

    public GeoArray<GeoArray<GeoPosition>> e() {
        return new GeoArray<>(this);
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoPolygon)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && Objects.equals(this.c, ((GeoPolygon) obj).c);
    }

    public GeoLinearRing getOuterRing() {
        return this.c.get(0);
    }

    public List<GeoLinearRing> getRings() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.POLYGON;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.POLYGON.toString()).writeArrayField("coordinates", getRings(), new u()).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GeoPolygon(GeoLinearRing geoLinearRing, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        this((List<GeoLinearRing>) Collections.singletonList(geoLinearRing), geoBoundingBox, map);
        Objects.requireNonNull(geoLinearRing, "'ring' cannot be null.");
    }

    public GeoPolygon(List<GeoLinearRing> list) {
        this(list, (GeoBoundingBox) null, (Map<String, Object>) null);
    }

    public GeoPolygon(List<GeoLinearRing> list, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(list, "'rings' cannot be null.");
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }
}
