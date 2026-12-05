package com.azure.core.models;

import com.azure.core.implementation.Option;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.serializer.JsonSerializer;
import com.azure.core.util.serializer.JsonSerializerProviders;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonWriter;
import com.azure.json.ReadValueCallback;
import com.azure.json.WriteValueCallback;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonValue;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class JsonPatchDocument implements JsonSerializable<JsonPatchDocument> {
    public static final Object c = new Object();
    public static volatile JsonSerializer d;

    @JsonIgnore
    public final JsonSerializer a;

    @JsonValue
    public final List<JsonPatchOperation> b;

    public JsonPatchDocument() {
        this(null);
    }

    public static JsonPatchDocument fromJson(JsonReader jsonReader) throws IOException {
        List array = jsonReader.readArray(new ReadValueCallback() { // from class: com.azure.core.models.b0
            public final Object read(Object obj) {
                return JsonPatchOperation.c((JsonReader) obj);
            }
        });
        JsonPatchDocument jsonPatchDocument = new JsonPatchDocument();
        if (array != null) {
            jsonPatchDocument.b.addAll(array);
        }
        return jsonPatchDocument;
    }

    public final JsonPatchDocument a(String str, Option<String> option) {
        Objects.requireNonNull(str, "'path' cannot be null.");
        return b(JsonPatchOperationKind.ADD, null, str, option);
    }

    public JsonPatchDocument appendAdd(String str, Object obj) {
        return a(str, f(obj));
    }

    public JsonPatchDocument appendAddRaw(String str, String str2) {
        return a(str, Option.of(str2));
    }

    public JsonPatchDocument appendCopy(String str, String str2) {
        Objects.requireNonNull(str, "'from' cannot be null.");
        Objects.requireNonNull(str2, "'path' cannot be null.");
        return b(JsonPatchOperationKind.COPY, str, str2, Option.uninitialized());
    }

    public JsonPatchDocument appendMove(String str, String str2) {
        Objects.requireNonNull(str, "'from' cannot be null.");
        Objects.requireNonNull(str2, "'path' cannot be null.");
        return b(JsonPatchOperationKind.MOVE, str, str2, Option.uninitialized());
    }

    public JsonPatchDocument appendRemove(String str) {
        Objects.requireNonNull(str, "'path' cannot be null.");
        return b(JsonPatchOperationKind.REMOVE, null, str, Option.uninitialized());
    }

    public JsonPatchDocument appendReplace(String str, Object obj) {
        return c(str, f(obj));
    }

    public JsonPatchDocument appendReplaceRaw(String str, String str2) {
        return c(str, Option.of(str2));
    }

    public JsonPatchDocument appendTest(String str, Object obj) {
        return d(str, f(obj));
    }

    public JsonPatchDocument appendTestRaw(String str, String str2) {
        return d(str, Option.of(str2));
    }

    public final JsonPatchDocument b(JsonPatchOperationKind jsonPatchOperationKind, String str, String str2, Option<String> option) {
        this.b.add(new JsonPatchOperation(jsonPatchOperationKind, str, str2, option));
        return this;
    }

    public final JsonPatchDocument c(String str, Option<String> option) {
        Objects.requireNonNull(str, "'path' cannot be null.");
        return b(JsonPatchOperationKind.REPLACE, null, str, option);
    }

    public final JsonPatchDocument d(String str, Option<String> option) {
        Objects.requireNonNull(str, "'path' cannot be null.");
        return b(JsonPatchOperationKind.TEST, null, str, option);
    }

    public List<JsonPatchOperation> e() {
        return new ArrayList(this.b);
    }

    public final Option<String> f(Object obj) {
        byte[] bArrK;
        if (obj == null) {
            return Option.empty();
        }
        JsonSerializer jsonSerializer = this.a;
        if (jsonSerializer == null) {
            if (d == null) {
                synchronized (c) {
                    try {
                        if (d == null) {
                            d = JsonSerializerProviders.createInstance();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            bArrK = d.k(obj);
        } else {
            bArrK = jsonSerializer.k(obj);
        }
        return Option.of(new String(bArrK, StandardCharsets.UTF_8));
    }

    public JsonWriter toJson(JsonWriter jsonWriter) throws IOException {
        return CoreUtils.isNullOrEmpty(this.b) ? jsonWriter : jsonWriter.writeArray(this.b, new WriteValueCallback() { // from class: com.azure.core.models.a0
            public final void write(Object obj, Object obj2) {
                ((JsonWriter) obj).writeJson((JsonPatchOperation) obj2);
            }
        });
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            if (i2 > 0) {
                sb.append(",");
            }
            this.b.get(i2).b(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    public JsonPatchDocument(JsonSerializer jsonSerializer) {
        this.b = new ArrayList();
        this.a = jsonSerializer;
    }
}
