package com.azure.core.implementation.jackson;

import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonOptions;
import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.fasterxml.jackson.core.JsonParser;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JacksonJsonReader extends JsonReader {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ClientLogger f1225h = new ClientLogger((Class<?>) JacksonJsonReader.class);
    public final JsonParser b;
    public final byte[] c;
    public final String d;
    public final boolean e;
    public final JsonOptions f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JsonToken f1226g;

    /* JADX INFO: renamed from: com.azure.core.implementation.jackson.JacksonJsonReader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.fasterxml.jackson.core.JsonToken.values().length];
            a = iArr;
            try {
                iArr[com.fasterxml.jackson.core.JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[com.fasterxml.jackson.core.JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public JacksonJsonReader(JsonParser jsonParser, byte[] bArr, String str, boolean z, JsonOptions jsonOptions) {
        Objects.requireNonNull(jsonParser, "Cannot create a Jackson-based instance of com.azure.json.JsonReader with a null Jackson JsonParser.");
        this.b = jsonParser;
        this.c = bArr;
        this.d = str;
        this.e = z;
        this.f = jsonOptions;
        this.f1226g = j(jsonParser.currentToken(), null);
    }

    public static JsonToken j(com.fasterxml.jackson.core.JsonToken jsonToken, JsonToken jsonToken2) {
        if (jsonToken == null && jsonToken2 == null) {
            return null;
        }
        if (jsonToken == null) {
            return JsonToken.END_DOCUMENT;
        }
        switch (AnonymousClass1.a[jsonToken.ordinal()]) {
            case 1:
                return JsonToken.START_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.START_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
                return JsonToken.FIELD_NAME;
            case 6:
                return JsonToken.STRING;
            case 7:
            case 8:
                return JsonToken.NUMBER;
            case 9:
            case 10:
                return JsonToken.BOOLEAN;
            case 11:
                return JsonToken.NULL;
            default:
                throw f1225h.logExceptionAsError(new IllegalStateException("Unsupported token type: '" + jsonToken + "'."));
        }
    }

    public JsonReader bufferObject() throws IOException {
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == JsonToken.START_OBJECT || jsonTokenCurrentToken == JsonToken.FIELD_NAME) {
            return AzureJsonUtils.c(readRemainingFieldsAsJsonObject(), this.f);
        }
        throw f1225h.logExceptionAsError(new IllegalStateException("Cannot buffer a JSON object from a non-object, non-field name starting location. Starting location: " + currentToken()));
    }

    public void close() throws IOException {
        this.b.close();
    }

    public JsonToken currentToken() {
        return this.f1226g;
    }

    public byte[] getBinary() throws IOException {
        if (currentToken() == JsonToken.NULL) {
            return null;
        }
        return this.b.getBinaryValue();
    }

    public boolean getBoolean() throws IOException {
        return this.b.getBooleanValue();
    }

    public double getDouble() throws IOException {
        return this.b.getDoubleValue();
    }

    public String getFieldName() throws IOException {
        return this.b.currentName();
    }

    public float getFloat() throws IOException {
        return this.b.getFloatValue();
    }

    public int getInt() throws IOException {
        return this.b.getIntValue();
    }

    public long getLong() throws IOException {
        return this.b.getLongValue();
    }

    public String getString() throws IOException {
        return this.b.getValueAsString();
    }

    public boolean isResetSupported() {
        return this.e;
    }

    public JsonToken nextToken() throws IOException {
        JsonToken jsonTokenJ = j(this.b.nextToken(), this.f1226g);
        this.f1226g = jsonTokenJ;
        return jsonTokenJ;
    }

    public JsonReader reset() throws IOException {
        if (!this.e) {
            throw f1225h.logExceptionAsError(new IllegalStateException("'reset' isn't supported by this JsonReader."));
        }
        byte[] bArr = this.c;
        return bArr != null ? AzureJsonUtils.d(bArr, this.f) : AzureJsonUtils.c(this.d, this.f);
    }

    public void skipChildren() throws IOException {
        this.b.skipChildren();
    }
}
