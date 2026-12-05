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
public final class GeoPointCollection extends GeoObject {
    public final List<GeoPoint> c;

    public GeoPointCollection(List<GeoPoint> list) {
        this(list, null, null);
    }

    public static /* synthetic */ GeoPointCollection f(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.MULTI_POINT.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'MultiPoint'. The found 'type' was '" + string + "'.");
                }
            } else if ("coordinates".equals(fieldName)) {
                List array = jsonReader.readArray(new j());
                ArrayList arrayList2 = new ArrayList(array.size());
                Iterator it = array.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new GeoPoint((GeoPosition) it.next()));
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
        return new GeoPointCollection(arrayList, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static GeoPointCollection fromJson(JsonReader jsonReader) throws IOException {
        return (GeoPointCollection) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.s
            public final Object read(Object obj) {
                return GeoPointCollection.f((JsonReader) obj);
            }
        });
    }

    public static /* synthetic */ void g(JsonWriter jsonWriter, GeoPoint geoPoint) throws IOException {
        geoPoint.getCoordinates().toJson(jsonWriter);
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoPointCollection)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && Objects.equals(this.c, ((GeoPointCollection) obj).c);
    }

    public List<GeoPoint> getPoints() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.MULTI_POINT;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.MULTI_POINT.toString()).writeArrayField("coordinates", this.c, new WriteValueCallback() { // from class: com.azure.core.models.r
            public final void write(Object obj, Object obj2) throws IOException {
                GeoPointCollection.g((JsonWriter) obj, (GeoPoint) obj2);
            }
        }).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    public GeoPointCollection(List<GeoPoint> list, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(list, "'points' cannot be null.");
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }
}
