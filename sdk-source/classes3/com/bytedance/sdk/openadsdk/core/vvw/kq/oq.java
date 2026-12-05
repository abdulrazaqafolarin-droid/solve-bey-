package com.bytedance.sdk.openadsdk.core.vvw.kq;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.vvw.oq.bob;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class oq {
    protected int bob;
    public int csi;
    protected double fou;
    public int kq;
    protected final Context oq;
    public kq rhi;

    public static class kq {
        public boolean bob;
        public int kq;
        public int oq;
    }

    public oq(Context context, int i, int i2) {
        this.bob = 0;
        this.fou = 0.0d;
        if (i2 > 0 && i > 0) {
            this.fou = ((double) i) / ((double) i2);
        }
        float fSyt = bss.syt(context);
        if (fSyt != 0.0f && i > 0) {
            this.bob = (int) (i / fSyt);
        }
        this.oq = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.vvw.kq kq(String str, File file, List<bob> list);

    public void kq(Exception exc, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i);
            com.bytedance.sdk.openadsdk.mxq.bob.kq().kq("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public boolean kq(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    public String kq(String str, List<bob> list) {
        int i = this.kq;
        String strFou = null;
        if (i >= 5) {
            return null;
        }
        this.kq = i + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.rjo.oq.oq oqVarBob = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().bob();
            oqVarBob.oq(str);
            com.bytedance.sdk.component.rjo.oq oqVarKq = oqVarBob.kq();
            strFou = oqVarKq.fou();
            oqVarKq.kq();
            return strFou;
        } catch (Exception e) {
            kq(e, 0);
            if (list.isEmpty()) {
                return strFou;
            }
            bob.oq((uml) null, list, com.bytedance.sdk.openadsdk.core.vvw.kq.kq.WRAPPER_TIMEOUT, -1L, (String) null, (String) null);
            return strFou;
        }
    }
}
