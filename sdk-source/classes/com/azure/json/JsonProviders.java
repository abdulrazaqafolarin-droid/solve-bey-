package com.azure.json;

import com.azure.json.implementation.DefaultJsonProvider;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public final class JsonProviders {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonOptions f1207a = new JsonOptions();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonProvider f1208b;

    static {
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(JsonProvider.class, JsonProvider.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        Iterator it = serviceLoaderLoad.iterator();
        if (it.hasNext()) {
            JsonProvider jsonProvider = (JsonProvider) it.next();
            arrayList.add(jsonProvider.getClass().getName());
            f1208b = jsonProvider;
        } else {
            f1208b = new DefaultJsonProvider();
        }
        while (it.hasNext()) {
            arrayList.add(((JsonProvider) it.next()).getClass().getName());
        }
        if (arrayList.size() <= 1) {
            return;
        }
        throw new IllegalStateException("More than one implementation of 'com.azure.json.JsonProvider' was found on the classpath. At this time 'azure-json' only supports one implementation being on the classpath. Remove all implementations, except the one that should be used during runtime, from 'META-INF/services/com.azure.json.JsonProvider'. Found implementations were: " + String.join(", ", arrayList));
    }

    public static JsonReader createReader(byte[] bArr) throws IOException {
        return createReader(bArr, f1207a);
    }

    public static JsonWriter createWriter(OutputStream outputStream) throws IOException {
        return createWriter(outputStream, f1207a);
    }

    public static JsonReader createReader(byte[] bArr, JsonOptions jsonOptions) throws IOException {
        return f1208b.createReader(bArr, jsonOptions);
    }

    public static JsonWriter createWriter(OutputStream outputStream, JsonOptions jsonOptions) throws IOException {
        return f1208b.createWriter(outputStream, jsonOptions);
    }

    public static JsonReader createReader(String str) throws IOException {
        return createReader(str, f1207a);
    }

    public static JsonWriter createWriter(Writer writer) throws IOException {
        return createWriter(writer, f1207a);
    }

    public static JsonReader createReader(String str, JsonOptions jsonOptions) throws IOException {
        return f1208b.createReader(str, jsonOptions);
    }

    public static JsonWriter createWriter(Writer writer, JsonOptions jsonOptions) throws IOException {
        return f1208b.createWriter(writer, jsonOptions);
    }

    public static JsonReader createReader(InputStream inputStream) throws IOException {
        return createReader(inputStream, f1207a);
    }

    public static JsonReader createReader(InputStream inputStream, JsonOptions jsonOptions) throws IOException {
        return f1208b.createReader(inputStream, jsonOptions);
    }

    public static JsonReader createReader(Reader reader) throws IOException {
        return createReader(reader, f1207a);
    }

    public static JsonReader createReader(Reader reader, JsonOptions jsonOptions) throws IOException {
        return f1208b.createReader(reader, jsonOptions);
    }
}
