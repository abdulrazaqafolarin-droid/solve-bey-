package com.azure.json.implementation;

import com.azure.json.JsonOptions;
import com.azure.json.JsonProvider;
import com.azure.json.JsonReader;
import com.azure.json.JsonWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class DefaultJsonProvider implements JsonProvider {
    public static void a(Object obj, JsonOptions jsonOptions, String str) {
        if (obj == null || jsonOptions == null) {
            throw new NullPointerException(str);
        }
    }

    public JsonReader createReader(byte[] bArr, JsonOptions jsonOptions) throws IOException {
        a(bArr, jsonOptions, "Both 'json' and 'options' must be passed as non-null to create an instance of JsonReader.");
        return DefaultJsonReader.fromBytes(bArr, jsonOptions);
    }

    public JsonWriter createWriter(OutputStream outputStream, JsonOptions jsonOptions) throws IOException {
        a(outputStream, jsonOptions, "Both 'json' and 'options' must be passed as non-null to create an instance of JsonWriter.");
        return DefaultJsonWriter.toStream(outputStream, jsonOptions);
    }

    public JsonReader createReader(String str, JsonOptions jsonOptions) throws IOException {
        a(str, jsonOptions, "Both 'json' and 'options' must be passed as non-null to create an instance of JsonReader.");
        return DefaultJsonReader.fromString(str, jsonOptions);
    }

    public JsonWriter createWriter(Writer writer, JsonOptions jsonOptions) throws IOException {
        a(writer, jsonOptions, "Both 'json' and 'options' must be passed as non-null to create an instance of JsonWriter.");
        return DefaultJsonWriter.toWriter(writer, jsonOptions);
    }

    public JsonReader createReader(InputStream inputStream, JsonOptions jsonOptions) throws IOException {
        a(inputStream, jsonOptions, "Both 'json' and 'options' must be passed as non-null to create an instance of JsonReader.");
        return DefaultJsonReader.fromStream(inputStream, jsonOptions);
    }

    public JsonReader createReader(Reader reader, JsonOptions jsonOptions) throws IOException {
        a(reader, jsonOptions, "Both 'json' and 'options' must be passed as non-null to create an instance of JsonReader.");
        return DefaultJsonReader.fromReader(reader, jsonOptions);
    }
}
