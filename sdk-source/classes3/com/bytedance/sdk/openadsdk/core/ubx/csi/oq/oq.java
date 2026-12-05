package com.bytedance.sdk.openadsdk.core.ubx.csi.oq;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.adsdk.ugeno.fou.fou.bob {
    private String ubx;

    public oq(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.fou.fou.bob
    public boolean kq(Object... objArr) {
        com.bytedance.adsdk.ugeno.oq.bob bobVar;
        com.bytedance.adsdk.ugeno.oq.bob bobVarOq;
        Map<String, String> map = this.csi;
        if (map != null && map.size() > 0) {
            String str = this.csi.get("id");
            this.ubx = this.csi.get(ServerProtocol.DIALOG_PARAM_STATE);
            if (TextUtils.isEmpty(str) || (bobVarOq = (bobVar = this.oq).oq(bobVar)) == null) {
                return false;
            }
            com.bytedance.adsdk.ugeno.oq.bob bobVarCsi = bobVarOq.csi(str);
            if (bobVarCsi instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.oq.kq) {
                ((com.bytedance.sdk.openadsdk.core.ubx.oq.oq.kq) bobVarCsi).kq(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.ubx.csi.oq.oq.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!TextUtils.equals(oq.this.ubx, "complete") || ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).kq == null) {
                            return;
                        }
                        ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).kq.kq(((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).oq, ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).rhi, ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).bob.oq());
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        if (!TextUtils.equals(oq.this.ubx, "start") || ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).kq == null) {
                            return;
                        }
                        ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).kq.kq(((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).oq, ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).rhi, ((com.bytedance.adsdk.ugeno.fou.fou.bob) oq.this).bob.oq());
                    }
                });
            }
        }
        return false;
    }
}
