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
public final class GeoPosition implements JsonSerializable<GeoPosition> {
    public static final ClientLogger d = new ClientLogger((Class<?>) GeoPosition.class);
    public final double a;
    public final double b;
    public final Double c;

    public GeoPosition(double d2, double d3) {
        this(d2, d3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Number b(JsonReader jsonReader) throws IOException {
        if (jsonReader.currentToken() == JsonToken.NUMBER) {
            return Double.valueOf(jsonReader.getDouble());
        }
        return null;
    }

    public static GeoPosition fromJson(JsonReader jsonReader) throws IOException {
        List array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.z
            public final Object read(Object obj) {
                return GeoPosition.b((JsonReader) obj);
            }
        });
        if (array == null) {
            return null;
        }
        int size = array.size();
        if (size < 2 || size > 3) {
            throw d.logExceptionAsError(new IllegalStateException("Only 2 or 3 element coordinates supported."));
        }
        return new GeoPosition(((Number) array.get(0)).doubleValue(), ((Number) array.get(1)).doubleValue(), size == 3 ? Double.valueOf(((Number) array.get(2)).doubleValue()) : null);
    }

    public int count() {
        return this.c == null ? 2 : 3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoPosition)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        GeoPosition geoPosition = (GeoPosition) obj;
        return Double.compare(this.a, geoPosition.a) == 0 && Double.compare(this.b, geoPosition.b) == 0 && Objects.equals(this.c, geoPosition.c);
    }

    public Double getAltitude() {
        return this.c;
    }

    public double getLatitude() {
        return this.b;
    }

    public double getLongitude() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.a), Double.valueOf(this.b), this.c);
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        jsonWriter.writeStartArray().writeDouble(this.a).writeDouble(this.b);
        Double d2 = this.c;
        if (d2 != null) {
            jsonWriter.writeDouble(d2.doubleValue());
        }
        return jsonWriter.writeEndArray();
    }

    public String toString() {
        return this.c != null ? String.format("[%s, %s, %s]", Double.valueOf(this.a), Double.valueOf(this.b), this.c) : String.format("[%s, %s]", Double.valueOf(this.a), Double.valueOf(this.b));
    }

    public GeoPosition(double d2, double d3, Double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }
}
