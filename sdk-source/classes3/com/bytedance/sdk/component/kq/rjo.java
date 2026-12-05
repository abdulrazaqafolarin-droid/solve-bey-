package com.bytedance.sdk.component.kq;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class rjo {
    private nn kq;

    private rjo(nn nnVar) {
        this.kq = nnVar;
    }

    public static rjo kq(nn nnVar) {
        return new rjo(nnVar);
    }

    public <T> T kq(String str, Type type) throws JSONException {
        kq(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.kq.kq(str, type);
    }

    public <T> String kq(T t2) {
        String string;
        if (t2 == null) {
            return "{}";
        }
        if (!(t2 instanceof JSONObject) && !(t2 instanceof JSONArray)) {
            string = this.kq.kq(t2);
        } else {
            string = t2.toString();
        }
        kq(string);
        return string;
    }

    private static void kq(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        syt.kq(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
