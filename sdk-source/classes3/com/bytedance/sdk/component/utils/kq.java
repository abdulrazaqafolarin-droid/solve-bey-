package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.kq$kq, reason: collision with other inner class name */
    public static class C0048kq {
        static final Random kq = kq.bob();
    }

    public static String bob(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strKq = kq(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strKq == null) ? str : com.bytedance.sdk.component.fou.kq.oq(str.substring(49), strSubstring, strKq);
    }

    public static JSONObject kq(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : kq(jSONObject.toString());
    }

    public static String oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strKq = kq();
        String strKq2 = kq(strKq, 32);
        String strOq = oq();
        return 3 + strKq + strOq + ((strKq2 == null || strOq == null) ? null : com.bytedance.sdk.component.fou.kq.kq(str, strOq, strKq2));
    }

    public static JSONObject kq(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String strOq = oq(str);
                if (!TextUtils.isEmpty(strOq)) {
                    jSONObject.put("message", strOq);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static Random bob() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public static String oq() {
        String strKq = kq(8);
        if (strKq == null || strKq.length() != 16) {
            return null;
        }
        return strKq;
    }

    public static String kq() {
        String strKq = kq(16);
        if (strKq == null || strKq.length() != 32) {
            return null;
        }
        return strKq;
    }

    public static String kq(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String kq(int i) {
        try {
            byte[] bArr = new byte[i];
            C0048kq.kq.nextBytes(bArr);
            return csi.kq(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
