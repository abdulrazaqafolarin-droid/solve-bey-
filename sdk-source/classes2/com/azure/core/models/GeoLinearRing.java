package com.azure.core.models;

import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class GeoLinearRing implements JsonSerializable<GeoLinearRing> {
    public static final ClientLogger b = new ClientLogger((Class<?>) GeoLinearRing.class);
    public final GeoArray<GeoPosition> a;

    public GeoLinearRing(List<GeoPosition> list) {
        Objects.requireNonNull(list, "'coordinates' cannot be null.");
        int size = list.size();
        if (size < 4) {
            throw b.logExceptionAsError(new IllegalArgumentException("A linear ring requires at least 4 coordinates."));
        }
        if (!Objects.equals(list.get(0), list.get(size - 1))) {
            throw b.logExceptionAsError(new IllegalArgumentException("The first and last coordinates of a linear ring must be equivalent."));
        }
        this.a = new GeoArray<>(new ArrayList(list));
    }

    public static GeoLinearRing fromJson(JsonReader jsonReader) throws IOException {
        List array = jsonReader.readArray(new j());
        if (array == null) {
            return null;
        }
        return new GeoLinearRing(array);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoLinearRing)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Objects.equals(this.a, ((GeoLinearRing) obj).a);
    }

    public List<GeoPosition> getCoordinates() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        return jsonWriter.writeArray(getCoordinates(), new i());
    }
}
