package com.azure.json;

import com.azure.json.implementation.jackson.core.io.JsonStringEncoder;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonStringEncoder f1209a = JsonStringEncoder.getInstance();

    /* JADX INFO: renamed from: com.azure.json.JsonReader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1210a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f1210a = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1210a[JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1210a[JsonToken.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1210a[JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1210a[JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1210a[JsonToken.BOOLEAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1210a[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1210a[JsonToken.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1210a[JsonToken.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static boolean d(JsonToken jsonToken) {
        return jsonToken == JsonToken.END_ARRAY || jsonToken == JsonToken.END_OBJECT;
    }

    public static boolean e(JsonToken jsonToken) {
        return jsonToken == JsonToken.START_ARRAY || jsonToken == JsonToken.START_OBJECT;
    }

    public final void b(StringBuilder sb, JsonToken jsonToken) throws IOException {
        if (jsonToken == JsonToken.FIELD_NAME) {
            sb.append("\"");
            f1209a.quoteAsString(getFieldName(), sb);
            sb.append("\":");
        } else {
            if (jsonToken != JsonToken.STRING) {
                sb.append(getText());
                return;
            }
            sb.append("\"");
            f1209a.quoteAsString(getString(), sb);
            sb.append("\"");
        }
    }

    public abstract JsonReader bufferObject() throws IOException;

    public final String c(boolean z) throws IOException {
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == null) {
            throw new IllegalStateException("Current token cannot be null.");
        }
        switch (AnonymousClass1.f1210a[jsonTokenCurrentToken.ordinal()]) {
            case 1:
                return "{";
            case 2:
                return "}";
            case 3:
                return "[";
            case 4:
                return "]";
            case 5:
                return z ? new String(f1209a.quoteAsUTF8(getFieldName()), StandardCharsets.UTF_8) : getFieldName();
            case 6:
                return String.valueOf(getBoolean());
            case 7:
                return getString();
            case 8:
                return z ? new String(f1209a.quoteAsUTF8(getString()), StandardCharsets.UTF_8) : getString();
            case 9:
                return "null";
            default:
                return "";
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    public abstract JsonToken currentToken();

    public final /* synthetic */ Map f(ReadValueCallback readValueCallback, JsonReader jsonReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (nextToken() != JsonToken.END_OBJECT) {
            String fieldName = getFieldName();
            nextToken();
            linkedHashMap.put(fieldName, readValueCallback.read(this));
        }
        return linkedHashMap;
    }

    public final StringBuilder g(StringBuilder sb, boolean z, boolean z2) throws IOException {
        Objects.requireNonNull(sb, "The 'buffer' used to read the JSON object cannot be null.");
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken != JsonToken.START_OBJECT && ((!z || jsonTokenCurrentToken != JsonToken.START_ARRAY) && (!z2 || jsonTokenCurrentToken != JsonToken.FIELD_NAME))) {
            return sb;
        }
        if (jsonTokenCurrentToken == JsonToken.FIELD_NAME) {
            sb.append("{\"");
            f1209a.quoteAsString(getFieldName(), sb);
            sb.append("\":");
            jsonTokenCurrentToken = nextToken();
        }
        b(sb, jsonTokenCurrentToken);
        int i = 1;
        while (i > 0) {
            JsonToken jsonTokenNextToken = nextToken();
            if (e(jsonTokenNextToken)) {
                i++;
            } else if (d(jsonTokenNextToken)) {
                i--;
            } else if (jsonTokenNextToken == null) {
                return sb;
            }
            if (!e(jsonTokenCurrentToken) && !d(jsonTokenNextToken) && jsonTokenCurrentToken != JsonToken.FIELD_NAME) {
                sb.append(',');
            }
            b(sb, jsonTokenNextToken);
            jsonTokenCurrentToken = jsonTokenNextToken;
        }
        return sb;
    }

    public abstract byte[] getBinary() throws IOException;

    public abstract boolean getBoolean() throws IOException;

    public abstract double getDouble() throws IOException;

    public abstract String getFieldName() throws IOException;

    public abstract float getFloat() throws IOException;

    public abstract int getInt() throws IOException;

    public abstract long getLong() throws IOException;

    public final <T> T getNullable(ReadValueCallback<JsonReader, T> readValueCallback) throws IOException {
        if (currentToken() == JsonToken.NULL) {
            return null;
        }
        return readValueCallback.read(this);
    }

    public String getRawText() throws IOException {
        return c(true);
    }

    public abstract String getString() throws IOException;

    public final String getText() throws IOException {
        return c(false);
    }

    public final <T> T h(ReadValueCallback<JsonReader, T> readValueCallback, boolean z) throws IOException {
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == null) {
            jsonTokenCurrentToken = nextToken();
        }
        if (jsonTokenCurrentToken == JsonToken.NULL || jsonTokenCurrentToken == null) {
            return null;
        }
        if (jsonTokenCurrentToken == JsonToken.START_OBJECT) {
            return readValueCallback.read(this);
        }
        throw new IllegalStateException("Unexpected token to begin " + (z ? "map" : "object") + " deserialization: " + jsonTokenCurrentToken);
    }

    public final Object i(int i) throws IOException {
        if (i >= 999) {
            throw new IllegalStateException("Untyped object exceeded allowed object nested depth of 1000.");
        }
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == JsonToken.NULL || jsonTokenCurrentToken == null) {
            return null;
        }
        if (jsonTokenCurrentToken == JsonToken.BOOLEAN) {
            return Boolean.valueOf(getBoolean());
        }
        if (jsonTokenCurrentToken == JsonToken.NUMBER) {
            String text = getText();
            if ("INF".equals(text) || "Infinity".equals(text) || "-INF".equals(text) || "-Infinity".equals(text) || "NaN".equals(text)) {
                return text;
            }
            if (text.contains(".")) {
                return Double.valueOf(Double.parseDouble(text));
            }
            try {
                return Integer.valueOf(Integer.parseInt(text));
            } catch (NumberFormatException unused) {
                return Long.valueOf(Long.parseLong(text));
            }
        }
        if (jsonTokenCurrentToken == JsonToken.STRING) {
            return getString();
        }
        if (jsonTokenCurrentToken == JsonToken.START_ARRAY) {
            ArrayList arrayList = new ArrayList();
            while (nextToken() != JsonToken.END_ARRAY) {
                arrayList.add(i(i + 1));
            }
            return arrayList;
        }
        if (jsonTokenCurrentToken != JsonToken.START_OBJECT) {
            throw new IllegalStateException("Unknown token type while reading an untyped field: " + jsonTokenCurrentToken);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (nextToken() != JsonToken.END_OBJECT) {
            String fieldName = getFieldName();
            nextToken();
            linkedHashMap.put(fieldName, i(i + 1));
        }
        return linkedHashMap;
    }

    public final boolean isEndArrayOrObject() {
        return d(currentToken());
    }

    public abstract boolean isResetSupported();

    public final boolean isStartArrayOrObject() {
        return e(currentToken());
    }

    public abstract JsonToken nextToken() throws IOException;

    public final <T> List<T> readArray(ReadValueCallback<JsonReader, T> readValueCallback) throws IOException {
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == null) {
            jsonTokenCurrentToken = nextToken();
        }
        if (jsonTokenCurrentToken == JsonToken.NULL || jsonTokenCurrentToken == null) {
            return null;
        }
        if (jsonTokenCurrentToken == JsonToken.START_ARRAY) {
            LinkedList linkedList = new LinkedList();
            while (nextToken() != JsonToken.END_ARRAY) {
                linkedList.add(readValueCallback.read(this));
            }
            return linkedList;
        }
        throw new IllegalStateException("Unexpected token to begin array deserialization: " + jsonTokenCurrentToken);
    }

    public final String readChildren() throws IOException {
        return g(new StringBuilder(), true, false).toString();
    }

    public final <T> Map<String, T> readMap(final ReadValueCallback<JsonReader, T> readValueCallback) throws IOException {
        return (Map) h(new ReadValueCallback() { // from class: com.azure.json.a
            @Override // com.azure.json.ReadValueCallback
            public final Object read(Object obj) {
                return this.f1215a.f(readValueCallback, (JsonReader) obj);
            }
        }, true);
    }

    public final <T> T readObject(ReadValueCallback<JsonReader, T> readValueCallback) throws IOException {
        return (T) h(readValueCallback, false);
    }

    public final String readRemainingFieldsAsJsonObject() throws IOException {
        return g(new StringBuilder(), false, true).toString();
    }

    public final Object readUntyped() throws IOException {
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == null) {
            jsonTokenCurrentToken = nextToken();
        }
        if (jsonTokenCurrentToken != JsonToken.END_ARRAY && jsonTokenCurrentToken != JsonToken.END_OBJECT && jsonTokenCurrentToken != JsonToken.FIELD_NAME) {
            return i(0);
        }
        throw new IllegalStateException("Unexpected token to begin an untyped field: " + jsonTokenCurrentToken);
    }

    public abstract JsonReader reset() throws IOException;

    public abstract void skipChildren() throws IOException;

    public final void readChildren(StringBuilder sb) throws IOException {
        g(sb, true, false);
    }

    public final void readRemainingFieldsAsJsonObject(StringBuilder sb) throws IOException {
        g(sb, false, true);
    }
}
