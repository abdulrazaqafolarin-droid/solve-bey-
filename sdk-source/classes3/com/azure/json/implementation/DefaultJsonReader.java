package com.azure.json.implementation;

import com.azure.json.JsonOptions;
import com.azure.json.JsonReader;
import com.azure.json.JsonToken;
import com.azure.json.implementation.jackson.core.JsonFactory;
import com.azure.json.implementation.jackson.core.JsonParser;
import com.azure.json.implementation.jackson.core.json.JsonReadFeature;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class DefaultJsonReader extends JsonReader {
    public static final JsonFactory h = JsonFactory.builder().build();
    public final JsonParser b;
    public final byte[] c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public JsonToken g;

    /* JADX INFO: renamed from: com.azure.json.implementation.DefaultJsonReader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.azure.json.implementation.jackson.core.JsonToken.values().length];
            a = iArr;
            try {
                iArr[com.azure.json.implementation.jackson.core.JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[com.azure.json.implementation.jackson.core.JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public DefaultJsonReader(JsonParser jsonParser, boolean z2, byte[] bArr, String str, JsonOptions jsonOptions) {
        this(jsonParser, z2, bArr, str, jsonOptions.isNonNumericNumbersSupported());
    }

    public static JsonReader fromBytes(byte[] bArr, JsonOptions jsonOptions) throws IOException {
        return new DefaultJsonReader(h.createParser(bArr), true, bArr, (String) null, jsonOptions);
    }

    public static JsonReader fromReader(Reader reader, JsonOptions jsonOptions) throws IOException {
        return new DefaultJsonReader(h.createParser(reader), reader.markSupported(), (byte[]) null, (String) null, jsonOptions);
    }

    public static JsonReader fromStream(InputStream inputStream, JsonOptions jsonOptions) throws IOException {
        return new DefaultJsonReader(h.createParser(inputStream), inputStream.markSupported(), (byte[]) null, (String) null, jsonOptions);
    }

    public static JsonReader fromString(String str, JsonOptions jsonOptions) throws IOException {
        return new DefaultJsonReader(h.createParser(str), true, (byte[]) null, str, jsonOptions);
    }

    public static JsonToken j(com.azure.json.implementation.jackson.core.JsonToken jsonToken, JsonToken jsonToken2) {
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
                throw new IllegalStateException("Unsupported token type: '" + jsonToken + "'.");
        }
    }

    public JsonReader bufferObject() throws IOException {
        JsonToken jsonTokenCurrentToken = currentToken();
        if (jsonTokenCurrentToken == JsonToken.START_OBJECT || jsonTokenCurrentToken == JsonToken.FIELD_NAME) {
            String remainingFieldsAsJsonObject = readRemainingFieldsAsJsonObject();
            return new DefaultJsonReader(h.createParser(remainingFieldsAsJsonObject), true, (byte[]) null, remainingFieldsAsJsonObject, this.f);
        }
        throw new IllegalStateException("Cannot buffer a JSON object from a non-object, non-field name starting location. Starting location: " + currentToken());
    }

    public void close() throws IOException {
        this.b.close();
    }

    public JsonToken currentToken() {
        return this.g;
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
        JsonToken jsonTokenJ = j(this.b.nextToken(), this.g);
        this.g = jsonTokenJ;
        return jsonTokenJ;
    }

    public JsonReader reset() throws IOException {
        if (!this.e) {
            throw new IllegalStateException("'reset' isn't supported by this JsonReader.");
        }
        byte[] bArr = this.c;
        return bArr != null ? new DefaultJsonReader(h.createParser(bArr), true, this.c, (String) null, this.f) : new DefaultJsonReader(h.createParser(this.d), true, (byte[]) null, this.d, this.f);
    }

    public void skipChildren() throws IOException {
        this.b.skipChildren();
    }

    public DefaultJsonReader(JsonParser jsonParser, boolean z2, byte[] bArr, String str, boolean z3) {
        this.b = jsonParser;
        jsonParser.configure(JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS.mappedFeature(), z3);
        this.e = z2;
        this.c = bArr;
        this.d = str;
        this.f = z3;
    }
}
