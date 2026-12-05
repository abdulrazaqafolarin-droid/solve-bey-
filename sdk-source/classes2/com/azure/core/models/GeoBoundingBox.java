package com.azure.core.models;

import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonToken;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoBoundingBox implements JsonSerializable<GeoBoundingBox> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1241g = new ClientLogger((Class<?>) GeoBoundingBox.class);
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final Double e;
    public final Double f;

    public GeoBoundingBox(double d, double d2, double d3, double d4) {
        this(d, d2, d3, d4, null, null, null);
    }

    public static /* synthetic */ Number b(JsonReader jsonReader) throws IOException {
        if (jsonReader.currentToken() == JsonToken.NUMBER) {
            return Double.valueOf(jsonReader.getDouble());
        }
        return null;
    }

    public static GeoBoundingBox fromJson(JsonReader jsonReader) throws IOException {
        List array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.d
            public final Object read(Object obj) {
                return GeoBoundingBox.b((JsonReader) obj);
            }
        });
        if (array == null) {
            return null;
        }
        int size = array.size();
        if (size == 4 || size == 6) {
            return new GeoBoundingBox(((Number) array.get(0)).doubleValue(), ((Number) array.get(1)).doubleValue(), ((Number) array.get(size == 6 ? 3 : 2)).doubleValue(), ((Number) array.get(size != 6 ? 3 : 4)).doubleValue(), size == 6 ? Double.valueOf(((Number) array.get(2)).doubleValue()) : null, size == 6 ? Double.valueOf(((Number) array.get(5)).doubleValue()) : null, null);
        }
        throw f1241g.logExceptionAsError(new IllegalStateException("Only 2 or 3 dimension bounding boxes are supported."));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoBoundingBox)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        GeoBoundingBox geoBoundingBox = (GeoBoundingBox) obj;
        return Double.compare(this.a, geoBoundingBox.a) == 0 && Double.compare(this.b, geoBoundingBox.b) == 0 && Double.compare(this.c, geoBoundingBox.c) == 0 && Double.compare(this.d, geoBoundingBox.d) == 0 && Objects.equals(this.e, geoBoundingBox.e) && Objects.equals(this.f, geoBoundingBox.f);
    }

    public double getEast() {
        return this.c;
    }

    public Double getMaxAltitude() {
        return this.f;
    }

    public Double getMinAltitude() {
        return this.e;
    }

    public double getNorth() {
        return this.d;
    }

    public double getSouth() {
        return this.b;
    }

    public double getWest() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.a), Double.valueOf(this.b), Double.valueOf(this.c), Double.valueOf(this.d), this.e, this.f);
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartArray().writeDouble(this.a).writeDouble(this.b);
        Double d = this.e;
        if (d != null) {
            jsonWriter.writeDouble(d.doubleValue());
        }
        jsonWriter.writeDouble(this.c).writeDouble(this.d);
        Double d2 = this.f;
        if (d2 != null) {
            jsonWriter.writeDouble(d2.doubleValue());
        }
        return jsonWriter.writeEndArray();
    }

    public String toString() {
        return (this.e == null || this.f == null) ? String.format("[%s, %s, %s, %s]", Double.valueOf(this.a), Double.valueOf(this.b), Double.valueOf(this.c), Double.valueOf(this.d)) : String.format("[%s, %s, %s, %s, %s, %s]", Double.valueOf(this.a), Double.valueOf(this.b), this.e, Double.valueOf(this.c), Double.valueOf(this.d), this.f);
    }

    public GeoBoundingBox(double d, double d2, double d3, double d4, double d5, double d6) {
        this(d, d2, d3, d4, Double.valueOf(d5), Double.valueOf(d6), null);
    }

    public GeoBoundingBox(double d, double d2, double d3, double d4, Double d5, Double d6, String str) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
    }
}
