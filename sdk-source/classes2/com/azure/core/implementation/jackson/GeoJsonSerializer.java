package com.azure.core.implementation.jackson;

import com.azure.core.implementation.GeoObjectHelper;
import com.azure.core.models.GeoBoundingBox;
import com.azure.core.models.GeoCollection;
import com.azure.core.models.GeoLineString;
import com.azure.core.models.GeoLineStringCollection;
import com.azure.core.models.GeoLinearRing;
import com.azure.core.models.GeoObject;
import com.azure.core.models.GeoObjectType;
import com.azure.core.models.GeoPoint;
import com.azure.core.models.GeoPointCollection;
import com.azure.core.models.GeoPolygon;
import com.azure.core.models.GeoPolygonCollection;
import com.azure.core.models.GeoPosition;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class GeoJsonSerializer extends JsonSerializer<GeoObject> {
    public static final ClientLogger a = new ClientLogger((Class<?>) GeoJsonSerializer.class);
    public static final SimpleModule b = new SimpleModule().addSerializer(GeoObject.class, new GeoJsonSerializer());

    public static SimpleModule d() {
        return b;
    }

    public static void f(GeoObject geoObject, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.writeStartObject();
        if (geoObject instanceof GeoPoint) {
            k(GeoObjectType.POINT, jsonGenerator);
            jsonGenerator.writeFieldName("coordinates");
            i(((GeoPoint) geoObject).getCoordinates(), jsonGenerator);
        } else if (geoObject instanceof GeoLineString) {
            k(GeoObjectType.LINE_STRING, jsonGenerator);
            jsonGenerator.writeFieldName("coordinates");
            j(((GeoLineString) geoObject).getCoordinates(), jsonGenerator);
        } else if (geoObject instanceof GeoPolygon) {
            k(GeoObjectType.POLYGON, jsonGenerator);
            jsonGenerator.writeArrayFieldStart("coordinates");
            Iterator<GeoLinearRing> it = ((GeoPolygon) geoObject).getRings().iterator();
            while (it.hasNext()) {
                j(it.next().getCoordinates(), jsonGenerator);
            }
            jsonGenerator.writeEndArray();
        } else if (geoObject instanceof GeoPointCollection) {
            k(GeoObjectType.MULTI_POINT, jsonGenerator);
            jsonGenerator.writeArrayFieldStart("coordinates");
            Iterator<GeoPoint> it2 = ((GeoPointCollection) geoObject).getPoints().iterator();
            while (it2.hasNext()) {
                i(it2.next().getCoordinates(), jsonGenerator);
            }
            jsonGenerator.writeEndArray();
        } else if (geoObject instanceof GeoLineStringCollection) {
            k(GeoObjectType.MULTI_LINE_STRING, jsonGenerator);
            jsonGenerator.writeArrayFieldStart("coordinates");
            Iterator<GeoLineString> it3 = ((GeoLineStringCollection) geoObject).getLines().iterator();
            while (it3.hasNext()) {
                j(it3.next().getCoordinates(), jsonGenerator);
            }
            jsonGenerator.writeEndArray();
        } else if (geoObject instanceof GeoPolygonCollection) {
            k(GeoObjectType.MULTI_POLYGON, jsonGenerator);
            jsonGenerator.writeArrayFieldStart("coordinates");
            for (GeoPolygon geoPolygon : ((GeoPolygonCollection) geoObject).getPolygons()) {
                jsonGenerator.writeStartArray();
                Iterator<GeoLinearRing> it4 = geoPolygon.getRings().iterator();
                while (it4.hasNext()) {
                    j(it4.next().getCoordinates(), jsonGenerator);
                }
                jsonGenerator.writeEndArray();
            }
            jsonGenerator.writeEndArray();
        } else {
            if (!(geoObject instanceof GeoCollection)) {
                throw a.logExceptionAsError(new IllegalArgumentException(String.format("Geo type '%s' isn't supported.", geoObject.getClass().getName())));
            }
            k(GeoObjectType.GEOMETRY_COLLECTION, jsonGenerator);
            jsonGenerator.writeArrayFieldStart("geometries");
            Iterator<GeoObject> it5 = ((GeoCollection) geoObject).getGeometries().iterator();
            while (it5.hasNext()) {
                f(it5.next(), jsonGenerator);
            }
            jsonGenerator.writeEndArray();
        }
        h(geoObject.getBoundingBox(), jsonGenerator);
        g(GeoObjectHelper.getCustomProperties(geoObject), jsonGenerator);
        jsonGenerator.writeEndObject();
    }

    public static void g(Map<String, Object> map, JsonGenerator jsonGenerator) throws IOException {
        if (CoreUtils.isNullOrEmpty(map)) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            jsonGenerator.writeFieldName(entry.getKey());
            jsonGenerator.writeObject(entry.getValue());
        }
    }

    public static void h(GeoBoundingBox geoBoundingBox, JsonGenerator jsonGenerator) throws IOException {
        if (geoBoundingBox == null) {
            return;
        }
        jsonGenerator.writeArrayFieldStart("bbox");
        jsonGenerator.writeNumber(geoBoundingBox.getWest());
        jsonGenerator.writeNumber(geoBoundingBox.getSouth());
        Double minAltitude = geoBoundingBox.getMinAltitude();
        if (minAltitude != null) {
            jsonGenerator.writeNumber(minAltitude.doubleValue());
        }
        jsonGenerator.writeNumber(geoBoundingBox.getEast());
        jsonGenerator.writeNumber(geoBoundingBox.getNorth());
        Double maxAltitude = geoBoundingBox.getMaxAltitude();
        if (maxAltitude != null) {
            jsonGenerator.writeNumber(maxAltitude.doubleValue());
        }
        jsonGenerator.writeEndArray();
    }

    public static void i(GeoPosition geoPosition, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.writeStartArray();
        jsonGenerator.writeNumber(geoPosition.getLongitude());
        jsonGenerator.writeNumber(geoPosition.getLatitude());
        Double altitude = geoPosition.getAltitude();
        if (altitude != null) {
            jsonGenerator.writeNumber(altitude.doubleValue());
        }
        jsonGenerator.writeEndArray();
    }

    public static void j(List<GeoPosition> list, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.writeStartArray();
        Iterator<GeoPosition> it = list.iterator();
        while (it.hasNext()) {
            i(it.next(), jsonGenerator);
        }
        jsonGenerator.writeEndArray();
    }

    public static void k(GeoObjectType geoObjectType, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.writeStringField("type", geoObjectType.toString());
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(GeoObject geoObject, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        f(geoObject, jsonGenerator);
    }
}
