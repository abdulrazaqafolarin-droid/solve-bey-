package com.bytedance.sdk.openadsdk.core.dgq;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ktb;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf {
    /* JADX INFO: Access modifiers changed from: private */
    public static void bob(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strKq = com.bytedance.sdk.openadsdk.core.ubx.fou.kq(strOptString, str);
                File fileKq = kq(strKq);
                if (fileKq != null && fileKq.exists() && fileKq.length() > 0) {
                    return;
                } else {
                    bob(strKq);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fou(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strKq = com.bytedance.sdk.openadsdk.core.ubx.fou.kq(strOptString, str);
                File fileKq = kq(strKq);
                if (fileKq != null && fileKq.exists() && fileKq.length() > 0) {
                    return;
                } else {
                    bob(strKq);
                }
            }
        }
    }

    public static void kq(final com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        nz.oq(new com.bytedance.sdk.component.syt.syt("preloadStaticRes") { // from class: com.bytedance.sdk.openadsdk.core.dgq.suf.1
            @Override // java.lang.Runnable
            public void run() {
                ktb ktbVarYo;
                ktb.kq kqVarRhi;
                com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = umlVar;
                if (umlVar2 == null || (ktbVarYo = umlVar2.yo()) == null || (kqVarRhi = ktbVarYo.rhi()) == null) {
                    return;
                }
                String strMq = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().mq();
                suf.kq(umlVar, kqVarRhi.kq(), strMq);
                suf.bob(kqVarRhi.oq(), strMq);
                suf.fou(kqVarRhi.bob(), strMq);
            }
        });
    }

    public static boolean oq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        ktb ktbVarYo;
        return (umlVar == null || (ktbVarYo = umlVar.yo()) == null || ktbVarYo.rhi() == null) ? false : true;
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                String strKq = com.bytedance.sdk.openadsdk.core.ubx.fou.kq(strOptString, str);
                String strKq2 = com.bytedance.sdk.component.utils.csi.kq(strKq);
                InputStream inputStreamKq = com.bytedance.sdk.openadsdk.nn.fou.kq(strKq, strKq2);
                if (inputStreamKq != null) {
                    try {
                        inputStreamKq.close();
                    } catch (IOException unused) {
                    }
                } else {
                    com.bytedance.sdk.openadsdk.nn.fou.kq(strKq).bob(1).kq(strKq2).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, strKq, new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.suf.2
                        @Override // com.bytedance.sdk.component.csi.mxq
                        public void kq(int i2, String str2, @Nullable Throwable th) {
                        }

                        @Override // com.bytedance.sdk.component.csi.mxq
                        public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                            ubxVar.kq();
                        }
                    }), 4);
                }
            }
        }
    }

    public static InputStream oq(String str) {
        File fileKq = kq(str);
        if (fileKq != null && fileKq.exists() && fileKq.length() > 0) {
            try {
                return new FileInputStream(fileKq);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.bob("ExpressStaticResPreload", th.getMessage());
            }
        }
        return null;
    }

    private static void bob(String str) {
        File fileKq = kq(str);
        if (fileKq == null) {
            return;
        }
        File file = new File(fileKq + ".tmp");
        com.bytedance.sdk.component.rjo.oq.kq kqVarFou = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().fou();
        kqVarFou.kq(8);
        kqVarFou.kq("preloadStaticRes");
        kqVarFou.oq(str);
        kqVarFou.kq(fileKq.getParent(), fileKq.getName());
        com.bytedance.sdk.component.rjo.oq oqVarKq = kqVarFou.kq();
        if (oqVarKq != null && oqVarKq.rhi() && oqVarKq.csi() != null && oqVarKq.csi().exists()) {
            com.bytedance.sdk.component.utils.fax.kq("ExpressStaticResPreload", "downloadFile: success url=".concat(String.valueOf(str)));
            return;
        }
        if (fileKq.exists()) {
            try {
                fileKq.delete();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.bob("ExpressStaticResPreload", th.getMessage());
            }
        }
        if (file.exists()) {
            try {
                file.delete();
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.fax.bob("ExpressStaticResPreload", th2.getMessage());
            }
        }
    }

    public static File kq(String str) {
        String str2;
        String strKq = com.bytedance.sdk.component.utils.csi.kq(str);
        if (strKq == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            str2 = name + "/express_static_res/";
        } else {
            str2 = name + "/express_static_res/";
        }
        return com.bytedance.sdk.component.utils.rjo.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), com.bytedance.sdk.openadsdk.multipro.oq.bob(), str2, strKq);
    }
}
