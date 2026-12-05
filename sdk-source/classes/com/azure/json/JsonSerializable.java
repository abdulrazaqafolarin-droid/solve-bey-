package com.azure.json;

import com.azure.json.JsonSerializable;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public interface JsonSerializable<T extends JsonSerializable<T>> {
    static <T extends JsonSerializable<T>> T fromJson(JsonReader jsonReader) throws IOException {
        throw new UnsupportedOperationException("Implementation of JsonSerializable must define this factory method.");
    }

    JsonWriter toJson(JsonWriter jsonWriter) throws IOException;
}
