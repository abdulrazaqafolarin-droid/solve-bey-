package com.microsoft.cognitiveservices.speech.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class JsonBuilder implements AutoCloseable {
    public SafeHandle a;
    public int root;

    public JsonBuilder() {
        JsonBuilder jsonBuilderCreateBuilder = JsonBuilderJNI.createBuilder();
        this.a = jsonBuilderCreateBuilder.a;
        this.root = jsonBuilderCreateBuilder.root;
    }

    public int addItem(int i, int i2, String str) {
        return JsonBuilderJNI.addItem(this.a, i, i2, str);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
    }

    public int setBoolean(int i, boolean z) {
        return JsonBuilderJNI.setItem(this.a, i, null, JsonValueJNI.ValueKind.BOOLEAN, null, z, 0, 0.0d);
    }

    public int setDouble(int i, double d) {
        return JsonBuilderJNI.setItem(this.a, i, null, JsonValueJNI.ValueKind.NUMBER, null, false, 0, d);
    }

    public int setInteger(int i, int i2) {
        return JsonBuilderJNI.setItem(this.a, i, null, JsonValueJNI.ValueKind.NUMBER, null, false, i2, 0.0d);
    }

    public int setJson(int i, String str) {
        return JsonBuilderJNI.setItem(this.a, i, str, JsonValueJNI.ValueKind.OBJECT, null, false, 0, 0.0d);
    }

    public int setString(int i, String str) {
        return JsonBuilderJNI.setItem(this.a, i, null, JsonValueJNI.ValueKind.STRING, str, false, 0, 0.0d);
    }

    public String toString() {
        return JsonBuilderJNI.asJsonCopy(this.a, this.root);
    }

    public JsonBuilder(SafeHandle safeHandle, int i) {
        this.a = safeHandle;
        this.root = i;
    }
}
