package com.azure.core.models;

import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.azure.json.WriteValueCallback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoPolygonCollection extends GeoObject {
    public final List<GeoPolygon> c;

    public GeoPolygonCollection(List<GeoPolygon> list) {
        this(list, null, null);
    }

    public static GeoPolygonCollection fromJson(JsonReader jsonReader) throws IOException {
        return (GeoPolygonCollection) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.x
            public final Object read(Object obj) {
                return GeoPolygonCollection.h((JsonReader) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List g(JsonReader jsonReader) throws IOException {
        return jsonReader.readArray(new v());
    }

    public static /* synthetic */ GeoPolygonCollection h(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.MULTI_POLYGON.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'MultiPolygon'. The found 'type' was '" + string + "'.");
                }
            } else if ("coordinates".equals(fieldName)) {
                List array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.y
                    public final Object read(Object obj) {
                        return GeoPolygonCollection.g((JsonReader) obj);
                    }
                });
                ArrayList arrayList2 = new ArrayList(array.size());
                Iterator it = array.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new GeoPolygon((List<GeoLinearRing>) it.next()));
                }
                arrayList = arrayList2;
            } else if ("bbox".equals(fieldName)) {
                geoBoundingBoxFromJson = GeoBoundingBox.fromJson(jsonReader);
            } else {
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(fieldName, jsonReader.readUntyped());
            }
        }
        return new GeoPolygonCollection(arrayList, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static /* synthetic */ void i(JsonWriter jsonWriter, GeoPolygon geoPolygon) throws IOException {
        jsonWriter.writeArray(geoPolygon.getRings(), new u());
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoPolygonCollection)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && Objects.equals(this.c, ((GeoPolygonCollection) obj).c);
    }

    public List<GeoPolygon> getPolygons() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.MULTI_POLYGON;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.MULTI_POLYGON.toString()).writeArrayField("coordinates", this.c, new WriteValueCallback() { // from class: com.azure.core.models.w
            public final void write(Object obj, Object obj2) throws IOException {
                GeoPolygonCollection.i((JsonWriter) obj, (GeoPolygon) obj2);
            }
        }).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    public GeoPolygonCollection(List<GeoPolygon> list, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(list, "'polygons' cannot be null.");
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }
}
