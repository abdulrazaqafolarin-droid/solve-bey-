package com.bytedance.sdk.openadsdk.nn;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.sdk.component.csi.mxq;
import com.bytedance.sdk.component.csi.ubx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq<T> implements mxq<T> {
    private final mxq<T> bob;
    private final uml fou;
    private final long kq = SystemClock.elapsedRealtime();
    private final String oq;

    public oq(final uml umlVar, String str, mxq<T> mxqVar) {
        this.bob = mxqVar;
        this.fou = umlVar;
        this.oq = str;
        if (fou.oq()) {
            com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.nn.oq.1
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar.oq("load_img");
                    uml umlVar2 = umlVar;
                    if (umlVar2 != null) {
                        kqVar.bob(umlVar2.zfx("-1"));
                        kqVar.fou(wol.bob(umlVar.uc()));
                    }
                    kqVar.kq(BuildConfig.VERSION_NAME);
                    return kqVar;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.csi.mxq
    public void kq(ubx<T> ubxVar) {
        mxq<T> mxqVar = this.bob;
        if (mxqVar != null) {
            mxqVar.kq(ubxVar);
        }
        if (this.fou != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.kq;
            final int iRjo = ubxVar.rjo() / MemoryConstants.KB;
            final int i = ubxVar.rhi() ? 1 : 0;
            com.bytedance.sdk.openadsdk.mxq.bob.kq("load_image_success", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.nn.oq.2
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                @Nullable
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jElapsedRealtime);
                    jSONObject.put("url", oq.this.oq);
                    jSONObject.put("preload_size", iRjo);
                    jSONObject.put("local_cache", i);
                    jSONObject.put("image_mode", oq.this.fou.pcj());
                    jSONObject.put("use_new_img", fou.oq() ? 1 : 0);
                    return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("load_image_success").kq(oq.this.fou.uc()).oq(jSONObject.toString());
                }
            });
            if (fou.oq()) {
                com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.nn.oq.3
                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                        kqVar.oq("load_img");
                        if (oq.this.fou != null) {
                            kqVar.bob(oq.this.fou.zfx("-1"));
                            kqVar.fou(wol.bob(oq.this.fou.uc()));
                        }
                        kqVar.kq(BuildConfig.VERSION_NAME);
                        return kqVar;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.component.csi.mxq
    public void kq(final int i, final String str, @Nullable final Throwable th) {
        mxq<T> mxqVar = this.bob;
        if (mxqVar != null) {
            mxqVar.kq(i, str, th);
        }
        uml umlVar = this.fou;
        if (umlVar != null) {
            if (!TextUtils.isEmpty(wol.kq(umlVar))) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.kq;
                com.bytedance.sdk.openadsdk.mxq.bob.kq("load_image_error", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.nn.oq.4
                    @Override // com.bytedance.sdk.openadsdk.mxq.oq
                    @Nullable
                    public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", jElapsedRealtime);
                        jSONObject.put("url", oq.this.oq);
                        jSONObject.put("error_code", i);
                        Throwable th2 = th;
                        if (th2 instanceof NullPointerException) {
                            ApmHelper.reportCustomError("image load fail", "image_load", th2);
                        }
                        jSONObject.put("error_message", str);
                        jSONObject.put("image_mode", oq.this.fou.pcj());
                        jSONObject.put("use_new_img", fou.oq() ? 1 : 0);
                        return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("load_image_error").kq(oq.this.fou.uc()).oq(jSONObject.toString());
                    }
                });
            }
            if (fou.oq()) {
                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.nn.oq.5
                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                        kqVar.oq("load_img");
                        if (oq.this.fou != null) {
                            kqVar.bob(oq.this.fou.zfx("-1"));
                            kqVar.fou(wol.bob(oq.this.fou.uc()));
                        }
                        kqVar.kq(BuildConfig.VERSION_NAME);
                        return kqVar;
                    }
                });
            }
        }
    }
}
