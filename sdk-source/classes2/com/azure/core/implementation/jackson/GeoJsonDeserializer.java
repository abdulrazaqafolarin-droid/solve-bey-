package com.azure.core.implementation.jackson;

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
import com.azure.core.util.logging.ClientLogger;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class GeoJsonDeserializer extends JsonDeserializer<GeoObject> {
    public static final ClientLogger a = new ClientLogger((Class<?>) GeoJsonDeserializer.class);
    public static final SimpleModule b = new SimpleModule().addDeserializer(GeoObject.class, new GeoJsonDeserializer()).addDeserializer(GeoPoint.class, k(GeoPoint.class)).addDeserializer(GeoLineString.class, k(GeoLineString.class)).addDeserializer(GeoPolygon.class, k(GeoPolygon.class)).addDeserializer(GeoPointCollection.class, k(GeoPointCollection.class)).addDeserializer(GeoLineStringCollection.class, k(GeoLineStringCollection.class)).addDeserializer(GeoPolygonCollection.class, k(GeoPolygonCollection.class)).addDeserializer(GeoCollection.class, k(GeoCollection.class));

    /* JADX INFO: renamed from: com.azure.core.implementation.jackson.GeoJsonDeserializer$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonNodeType.values().length];
            a = iArr;
            try {
                iArr[JsonNodeType.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonNodeType.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonNodeType.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonNodeType.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonNodeType.MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonNodeType.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[JsonNodeType.ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static List<GeoPosition> A(JsonNode jsonNode) {
        final ArrayList arrayList = new ArrayList();
        jsonNode.forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                GeoJsonDeserializer.t(arrayList, (JsonNode) obj);
            }
        });
        return arrayList;
    }

    public static GeoPolygonCollection B(JsonNode jsonNode, GeoBoundingBox geoBoundingBox, Map<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = jsonNode.iterator();
        while (it.hasNext()) {
            JsonNode jsonNode2 = (JsonNode) it.next();
            final ArrayList arrayList2 = new ArrayList();
            jsonNode2.forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.o
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GeoJsonDeserializer.v(arrayList2, (JsonNode) obj);
                }
            });
            arrayList.add(new GeoPolygon(arrayList2));
        }
        return new GeoPolygonCollection(arrayList, geoBoundingBox, map);
    }

    public static Map<String, Object> C(JsonNode jsonNode) {
        return D(jsonNode, "coordinates");
    }

    public static Map<String, Object> D(JsonNode jsonNode, String str) {
        Iterator itFields = jsonNode.fields();
        HashMap map = null;
        while (itFields.hasNext()) {
            Map.Entry entry = (Map.Entry) itFields.next();
            String str2 = (String) entry.getKey();
            if (!str2.equalsIgnoreCase("type") && !str2.equalsIgnoreCase("bbox") && !str2.equalsIgnoreCase(str)) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str2, x((JsonNode) entry.getValue()));
            }
        }
        return map;
    }

    public static <T extends GeoObject> JsonDeserializer<T> k(final Class<T> cls) {
        return (JsonDeserializer<T>) new JsonDeserializer<T>() { // from class: com.azure.core.implementation.jackson.GeoJsonDeserializer.1
            /* JADX WARN: Incorrect return type in method signature: (Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)TT; */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public GeoObject deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
                return (GeoObject) cls.cast(GeoJsonDeserializer.w(deserializationContext.readTree(jsonParser)));
            }
        };
    }

    public static SimpleModule l() {
        return b;
    }

    public static JsonNode m(JsonNode jsonNode, String str) {
        JsonNode jsonNode2 = jsonNode.get(str);
        if (jsonNode2 != null) {
            return jsonNode2;
        }
        throw a.logExceptionAsError(new IllegalStateException(String.format("GeoJSON object expected to have '%s' property.", str)));
    }

    public static boolean n(String str, GeoObjectType geoObjectType) {
        return geoObjectType.toString().equalsIgnoreCase(str);
    }

    public static /* synthetic */ void o(List list, JsonNode jsonNode) {
        list.add(new GeoLinearRing(A(jsonNode)));
    }

    public static /* synthetic */ void p(List list, GeoPosition geoPosition) {
        list.add(new GeoPoint(geoPosition));
    }

    public static /* synthetic */ void q(List list, JsonNode jsonNode) {
        list.add(new GeoLineString(A(jsonNode)));
    }

    public static /* synthetic */ void r(Map map, Map.Entry entry) {
        map.put((String) entry.getKey(), x((JsonNode) entry.getValue()));
    }

    public static /* synthetic */ void s(List list, JsonNode jsonNode) {
        list.add(x(jsonNode));
    }

    public static /* synthetic */ void t(List list, JsonNode jsonNode) {
        list.add(z(jsonNode));
    }

    public static /* synthetic */ void v(List list, JsonNode jsonNode) {
        list.add(new GeoLinearRing(A(jsonNode)));
    }

    public static GeoObject w(JsonNode jsonNode) {
        String strAsText = m(jsonNode, "type").asText();
        if (n(strAsText, GeoObjectType.GEOMETRY_COLLECTION)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = m(jsonNode, "geometries").iterator();
            while (it.hasNext()) {
                arrayList.add(w((JsonNode) it.next()));
            }
            return new GeoCollection(arrayList, y(jsonNode), D(jsonNode, "geometries"));
        }
        JsonNode jsonNodeM = m(jsonNode, "coordinates");
        GeoBoundingBox geoBoundingBoxY = y(jsonNode);
        Map<String, Object> mapC = C(jsonNode);
        if (n(strAsText, GeoObjectType.POINT)) {
            return new GeoPoint(z(jsonNodeM), geoBoundingBoxY, mapC);
        }
        if (n(strAsText, GeoObjectType.LINE_STRING)) {
            return new GeoLineString(A(jsonNodeM), geoBoundingBoxY, mapC);
        }
        if (n(strAsText, GeoObjectType.POLYGON)) {
            final ArrayList arrayList2 = new ArrayList();
            jsonNodeM.forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.k
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GeoJsonDeserializer.o(arrayList2, (JsonNode) obj);
                }
            });
            return new GeoPolygon(arrayList2, geoBoundingBoxY, mapC);
        }
        if (n(strAsText, GeoObjectType.MULTI_POINT)) {
            final ArrayList arrayList3 = new ArrayList();
            A(jsonNodeM).forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.l
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GeoJsonDeserializer.p(arrayList3, (GeoPosition) obj);
                }
            });
            return new GeoPointCollection(arrayList3, geoBoundingBoxY, mapC);
        }
        if (n(strAsText, GeoObjectType.MULTI_LINE_STRING)) {
            final ArrayList arrayList4 = new ArrayList();
            jsonNodeM.forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.m
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GeoJsonDeserializer.q(arrayList4, (JsonNode) obj);
                }
            });
            return new GeoLineStringCollection(arrayList4, geoBoundingBoxY, mapC);
        }
        if (n(strAsText, GeoObjectType.MULTI_POLYGON)) {
            return B(jsonNodeM, geoBoundingBoxY, mapC);
        }
        throw a.logExceptionAsError(new IllegalStateException(String.format("Unsupported geo type %s.", strAsText)));
    }

    public static Object x(JsonNode jsonNode) {
        switch (AnonymousClass2.a[jsonNode.getNodeType().ordinal()]) {
            case 1:
                return jsonNode.asText();
            case 2:
                if (jsonNode.isInt()) {
                    return Integer.valueOf(jsonNode.asInt());
                }
                if (jsonNode.isLong()) {
                    return Long.valueOf(jsonNode.asLong());
                }
                return jsonNode.isFloat() ? Float.valueOf(jsonNode.floatValue()) : Double.valueOf(jsonNode.asDouble());
            case 3:
                return Boolean.valueOf(jsonNode.asBoolean());
            case 4:
            case 5:
                return null;
            case 6:
                final HashMap map = new HashMap();
                jsonNode.fields().forEachRemaining(new Consumer() { // from class: com.azure.core.implementation.jackson.p
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        GeoJsonDeserializer.r(map, (Map.Entry) obj);
                    }
                });
                return map;
            case 7:
                final ArrayList arrayList = new ArrayList();
                jsonNode.forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.q
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        GeoJsonDeserializer.s(arrayList, (JsonNode) obj);
                    }
                });
                return arrayList;
            default:
                throw a.logExceptionAsError(new IllegalStateException(String.format("Unsupported additional property type %s.", jsonNode.getNodeType())));
        }
    }

    public static GeoBoundingBox y(JsonNode jsonNode) {
        JsonNode jsonNode2 = jsonNode.get("bbox");
        if (jsonNode2 == null) {
            return null;
        }
        int size = jsonNode2.size();
        if (size == 4) {
            return new GeoBoundingBox(jsonNode2.get(0).asDouble(), jsonNode2.get(1).asDouble(), jsonNode2.get(2).asDouble(), jsonNode2.get(3).asDouble());
        }
        if (size == 6) {
            return new GeoBoundingBox(jsonNode2.get(0).asDouble(), jsonNode2.get(1).asDouble(), jsonNode2.get(3).asDouble(), jsonNode2.get(4).asDouble(), jsonNode2.get(2).asDouble(), jsonNode2.get(5).asDouble());
        }
        throw a.logExceptionAsError(new IllegalStateException("Only 2 or 3 dimension bounding boxes are supported."));
    }

    public static GeoPosition z(JsonNode jsonNode) {
        int size = jsonNode.size();
        if (size < 2 || size > 3) {
            throw a.logExceptionAsError(new IllegalStateException("Only 2 or 3 element coordinates supported."));
        }
        return new GeoPosition(jsonNode.get(0).asDouble(), jsonNode.get(1).asDouble(), size > 2 ? Double.valueOf(jsonNode.get(2).asDouble()) : null);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public GeoObject deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return w(deserializationContext.readTree(jsonParser));
    }
}
