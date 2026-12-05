package com.azure.core.models;

import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoPoint extends GeoObject {
    public final GeoPosition c;

    public GeoPoint(double d, double d2) {
        this(d, d2, (Double) null);
    }

    public static /* synthetic */ GeoPoint e(JsonReader jsonReader) throws IOException {
        GeoPosition geoPositionFromJson = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.POINT.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'Point'. The found 'type' was '" + string + "'.");
                }
            } else if ("coordinates".equals(fieldName)) {
                geoPositionFromJson = GeoPosition.fromJson(jsonReader);
            } else if ("bbox".equals(fieldName)) {
                geoBoundingBoxFromJson = GeoBoundingBox.fromJson(jsonReader);
            } else {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(fieldName, jsonReader.readUntyped());
            }
        }
        return new GeoPoint(geoPositionFromJson, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static GeoPoint fromJson(JsonReader jsonReader) throws IOException {
        return (GeoPoint) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.q
            public final Object read(Object obj) {
                return GeoPoint.e((JsonReader) obj);
            }
        });
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoPoint)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && Objects.equals(this.c, ((GeoPoint) obj).c);
    }

    public GeoPosition getCoordinates() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.POINT;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.POINT.toString()).writeJsonField("coordinates", this.c).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    public GeoPoint(double d, double d2, Double d3) {
        this(new GeoPosition(d, d2, d3));
    }

    public GeoPoint(GeoPosition geoPosition) {
        this(geoPosition, (GeoBoundingBox) null, (Map<String, Object>) null);
    }

    public GeoPoint(GeoPosition geoPosition, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(geoPosition, "'position' cannot be null.");
        this.c = geoPosition;
    }
}
