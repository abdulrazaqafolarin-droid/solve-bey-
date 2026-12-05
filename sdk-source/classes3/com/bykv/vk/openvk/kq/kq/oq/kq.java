package com.bykv.vk.openvk.kq.kq.oq;

import android.text.TextUtils;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bykv.vk.openvk.kq.kq.kq.kq.oq;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static oq a = null;
    public static boolean b = false;
    public static int bob = 10;
    public static int c = 1;
    public static int d = 8192;
    public static int fou = 10;
    public static int kq = 10;
    public static int oq = 10;

    public static int bob() {
        return oq;
    }

    public static int csi() {
        return fou;
    }

    public static int fou() {
        return bob;
    }

    public static void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            kq = jSONObject.optInt("splash", 10);
            oq = jSONObject.optInt("reward", 10);
            bob = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            fou = iOptInt;
            if (kq < 0) {
                kq = 10;
            }
            if (oq < 0) {
                oq = 10;
            }
            if (bob < 0) {
                bob = 10;
            }
            if (iOptInt < 0) {
                fou = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean oq(String str) {
        return b && str != null && str.endsWith(".mp4");
    }

    public static int rhi() {
        return c;
    }

    public static int rjo() {
        return d;
    }

    public static int oq() {
        return kq;
    }

    public static void kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            b = jSONObject.optInt("check_moov", 0) == 1;
            c = jSONObject.optInt("new_media_source", 1);
            d = jSONObject.optInt("read_buffer_size_k", 8) * MemoryConstants.KB;
        } catch (JSONException unused) {
        }
    }

    public static void kq(oq oqVar) {
        a = oqVar;
    }

    public static void kq() {
        oq oqVar = a;
        if (oqVar != null) {
            oqVar.fou();
        }
    }
}
