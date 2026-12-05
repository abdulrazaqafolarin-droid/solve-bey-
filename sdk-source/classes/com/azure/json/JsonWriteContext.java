package com.azure.json;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public final class JsonWriteContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonWriteContext f1212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriteState f1213b;
    public static final JsonWriteContext ROOT = new JsonWriteContext(null, JsonWriteState.ROOT);
    public static final JsonWriteContext COMPLETED = new JsonWriteContext(null, JsonWriteState.COMPLETED);

    public JsonWriteContext(JsonWriteContext jsonWriteContext, JsonWriteState jsonWriteState) {
        this.f1212a = jsonWriteContext;
        this.f1213b = jsonWriteState;
    }

    public static boolean a(JsonToken jsonToken) {
        return jsonToken == JsonToken.BOOLEAN || jsonToken == JsonToken.NULL || jsonToken == JsonToken.NUMBER || jsonToken == JsonToken.STRING;
    }

    public JsonWriteContext getParent() {
        return this.f1212a;
    }

    public JsonWriteState getWriteState() {
        return this.f1213b;
    }

    public JsonWriteContext updateContext(JsonToken jsonToken) {
        if (a(jsonToken)) {
            JsonWriteState jsonWriteState = this.f1213b;
            if (jsonWriteState == JsonWriteState.ROOT) {
                return COMPLETED;
            }
            return jsonWriteState == JsonWriteState.ARRAY ? this : this.f1212a;
        }
        if (jsonToken == JsonToken.END_ARRAY || jsonToken == JsonToken.END_OBJECT) {
            JsonWriteContext jsonWriteContext = this.f1212a;
            JsonWriteState jsonWriteState2 = jsonWriteContext.f1213b;
            if (jsonWriteState2 == JsonWriteState.ROOT) {
                return COMPLETED;
            }
            return jsonWriteState2 == JsonWriteState.FIELD ? jsonWriteContext.f1212a : jsonWriteContext;
        }
        if (jsonToken == JsonToken.START_OBJECT) {
            return new JsonWriteContext(this, JsonWriteState.OBJECT);
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            return new JsonWriteContext(this, JsonWriteState.ARRAY);
        }
        return jsonToken == JsonToken.FIELD_NAME ? new JsonWriteContext(this, JsonWriteState.FIELD) : this;
    }

    public void validateToken(JsonToken jsonToken) {
        JsonWriteState jsonWriteState = this.f1213b;
        if (jsonWriteState == JsonWriteState.ROOT) {
            if (jsonToken == JsonToken.END_OBJECT || jsonToken == JsonToken.END_ARRAY || jsonToken == JsonToken.FIELD_NAME) {
                throw new IllegalStateException("Writing context is 'ROOT', only 'START_OBJECT', 'START_ARRAY', 'BOOLEAN', 'NULL', 'NUMBER', or 'STRING' tokens are allowed. Attempted: '" + jsonToken + "'.");
            }
            return;
        }
        if (jsonWriteState == JsonWriteState.OBJECT) {
            if (jsonToken == JsonToken.START_OBJECT || jsonToken == JsonToken.START_ARRAY || jsonToken == JsonToken.END_ARRAY || a(jsonToken)) {
                throw new IllegalStateException("Writing context is 'OBJECT', only 'END_OBJECT' and 'FIELD_NAME' tokens are allowed. Attempted: '" + jsonToken + "'.");
            }
            return;
        }
        if (jsonWriteState == JsonWriteState.ARRAY) {
            if (jsonToken == JsonToken.END_OBJECT || jsonToken == JsonToken.FIELD_NAME) {
                throw new IllegalStateException("Writing context is 'ARRAY', only 'START_OBJECT', 'START_ARRAY',, 'END_ARRAY', 'BOOLEAN', 'NULL', 'NUMBER', or 'STRING' tokens are allowed. Attempted: '" + jsonToken + "'.");
            }
            return;
        }
        if (jsonWriteState != JsonWriteState.FIELD) {
            throw new IllegalStateException("Writing context is 'COMPLETED', no further tokens are allowed. Attempted: '" + jsonToken + "'.");
        }
        if (jsonToken == JsonToken.END_OBJECT || jsonToken == JsonToken.END_ARRAY || jsonToken == JsonToken.FIELD_NAME) {
            throw new IllegalStateException("Writing context is 'FIELD', only 'START_OBJECT', 'START_ARRAY', 'BOOLEAN', 'NULL', 'NUMBER', or 'STRING' tokens are allowed. Attempted: '" + jsonToken + "'.");
        }
    }
}
