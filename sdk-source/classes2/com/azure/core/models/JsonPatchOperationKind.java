package com.azure.core.models;

import com.fasterxml.jackson.annotation.JsonValue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
enum JsonPatchOperationKind {
    ADD("add"),
    REMOVE("remove"),
    REPLACE("replace"),
    MOVE("move"),
    COPY("copy"),
    TEST("test");

    private final String op;

    JsonPatchOperationKind(String str) {
        this.op = str;
    }

    public static JsonPatchOperationKind e(String str) {
        if (str == null) {
            return null;
        }
        for (JsonPatchOperationKind jsonPatchOperationKind : values()) {
            if (jsonPatchOperationKind.op.equals(str)) {
                return jsonPatchOperationKind;
            }
        }
        return null;
    }

    @Override // java.lang.Enum
    @JsonValue
    public String toString() {
        return this.op;
    }
}
