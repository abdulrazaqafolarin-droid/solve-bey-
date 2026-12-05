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
public final class GeoLineStringCollection extends GeoObject {
    public final List<GeoLineString> c;

    public GeoLineStringCollection(List<GeoLineString> list) {
        this(list, null, null);
    }

    public static GeoLineStringCollection fromJson(JsonReader jsonReader) throws IOException {
        return (GeoLineStringCollection) jsonReader.readObject(new ReadValueCallback() { // from class: com.azure.core.models.l
            public final Object read(Object obj) {
                return GeoLineStringCollection.h((JsonReader) obj);
            }
        });
    }

    public static /* synthetic */ List g(JsonReader jsonReader) throws IOException {
        return jsonReader.readArray(new j());
    }

    public static /* synthetic */ GeoLineStringCollection h(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = null;
        GeoBoundingBox geoBoundingBoxFromJson = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jsonReader.getFieldName();
            jsonReader.nextToken();
            if ("type".equals(fieldName)) {
                String string = jsonReader.getString();
                if (!GeoObjectType.MULTI_LINE_STRING.toString().equals(string)) {
                    throw new IllegalStateException("'type' was expected to be non-null and equal to 'MultiLineString'. The found 'type' was '" + string + "'.");
                }
            } else if ("coordinates".equals(fieldName)) {
                List array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.m
                    public final Object read(Object obj) {
                        return GeoLineStringCollection.g((JsonReader) obj);
                    }
                });
                ArrayList arrayList2 = new ArrayList(array.size());
                Iterator it = array.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new GeoLineString((List) it.next()));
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
        return new GeoLineStringCollection(arrayList, geoBoundingBoxFromJson, linkedHashMap);
    }

    public static /* synthetic */ void i(JsonWriter jsonWriter, GeoLineString geoLineString) throws IOException {
        jsonWriter.writeArray(geoLineString.getCoordinates(), new i());
    }

    @Override // com.azure.core.models.GeoObject
    public boolean equals(Object obj) {
        if (!(obj instanceof GeoLineStringCollection)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && Objects.equals(this.c, ((GeoLineStringCollection) obj).c);
    }

    public List<GeoLineString> getLines() {
        return this.c;
    }

    @Override // com.azure.core.models.GeoObject
    public GeoObjectType getType() {
        return GeoObjectType.MULTI_LINE_STRING;
    }

    @Override // com.azure.core.models.GeoObject
    public int hashCode() {
        return Objects.hash(this.c, Integer.valueOf(super.hashCode()));
    }

    @Override // com.azure.core.models.GeoObject
    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartObject().writeStringField("type", GeoObjectType.MULTI_LINE_STRING.toString()).writeArrayField("coordinates", this.c, new WriteValueCallback() { // from class: com.azure.core.models.k
            public final void write(Object obj, Object obj2) throws IOException {
                GeoLineStringCollection.i((JsonWriter) obj, (GeoLineString) obj2);
            }
        }).writeJsonField("bbox", getBoundingBox());
        return c(jsonWriter).writeEndObject();
    }

    public GeoLineStringCollection(List<GeoLineString> list, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        super(geoBoundingBox, map);
        Objects.requireNonNull(list, "'lines' cannot be null.");
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }
}
