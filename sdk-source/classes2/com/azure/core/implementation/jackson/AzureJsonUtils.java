package com.azure.core.implementation.jackson;

import com.azure.json.JsonOptions;
import com.azure.json.JsonReader;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class AzureJsonUtils {
    public static final JsonFactory a = JsonFactory.builder().build();

    public static JsonParser a(JsonParser jsonParser, JsonOptions jsonOptions) {
        return jsonParser.configure(JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS.mappedFeature(), jsonOptions == null || jsonOptions.isNonNumericNumbersSupported());
    }

    public static JsonReader b(JsonParser jsonParser) {
        return new JacksonJsonReader(jsonParser, null, null, false, null);
    }

    public static JsonReader c(String str, JsonOptions jsonOptions) throws IOException {
        Objects.requireNonNull(str, "JSON source cannot be null when creating a JsonReader.");
        return new JacksonJsonReader(a(a.createParser(str), jsonOptions), null, str, true, jsonOptions);
    }

    public static JsonReader d(byte[] bArr, JsonOptions jsonOptions) throws IOException {
        Objects.requireNonNull(bArr, "JSON source cannot be null when creating a JsonReader.");
        return new JacksonJsonReader(a(a.createParser(bArr), jsonOptions), bArr, null, true, jsonOptions);
    }
}
