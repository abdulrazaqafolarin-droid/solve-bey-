package com.bytedance.sdk.openadsdk.core.ubx.dgq;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.mxq;
import com.bytedance.adsdk.ugeno.core.nze;
import com.bytedance.adsdk.ugeno.core.ubx;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.adsdk.ugeno.core.wki;
import com.bytedance.adsdk.ugeno.fou.rhi;
import com.bytedance.adsdk.ugeno.oq.bob;
import com.bytedance.sdk.openadsdk.core.ubx.rjo.fou;
import com.bytedance.sdk.openadsdk.utils.nz;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements mxq, nze {
    private bob bob;
    private Context kq;
    private vvw oq;

    public kq(Context context) {
        this.kq = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, fou fouVar) {
        this.oq = new vvw(this.kq);
        kq();
        this.oq.kq((nze) this);
        this.oq.kq((mxq) this);
        if (jSONObject == null || jSONObject2 == null) {
            if (fouVar != null) {
                fouVar.kq(133, "template or data is null");
                return;
            }
            return;
        }
        try {
            bob<View> bobVarKq = this.oq.kq(jSONObject, jSONObject2, jSONObject3);
            this.bob = bobVarKq;
            if (bobVarKq != null) {
                fouVar.kq(bobVarKq);
            } else if (fouVar != null) {
                fouVar.kq(3000, "ugen render fail");
            }
        } catch (NoClassDefFoundError unused) {
            if (fouVar != null) {
                fouVar.kq(138, "ugen render yoga error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (fouVar != null) {
                fouVar.kq(139, "ugen render yoga error");
            }
        } catch (Throwable unused3) {
            if (fouVar != null) {
                fouVar.kq(138, "ugen render error");
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.nze
    public void kq(wki wkiVar, nze.oq oqVar, nze.kq kqVar) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.mxq
    public void kq(bob bobVar, MotionEvent motionEvent) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.nze
    public void kq(bob bobVar, String str, rhi.kq kqVar) {
    }

    public void kq(final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final fou fouVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            oq(jSONObject, jSONObject2, jSONObject3, fouVar);
        } else {
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ubx.dgq.kq.1
                @Override // java.lang.Runnable
                public void run() {
                    kq.this.oq(jSONObject, jSONObject2, jSONObject3, fouVar);
                }
            });
        }
    }

    private void kq() {
        ubx ubxVar = new ubx();
        ubxVar.kq(this.kq);
        this.oq.kq("page", ubxVar);
    }
}
