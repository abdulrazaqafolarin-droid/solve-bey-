package com.bytedance.sdk.openadsdk.core.ubx.fou;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.mxq;
import com.bytedance.adsdk.ugeno.core.nze;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.adsdk.ugeno.core.wki;
import com.bytedance.adsdk.ugeno.fou.rhi;
import com.bytedance.adsdk.ugeno.oq.bob;
import com.bytedance.sdk.openadsdk.core.ubx.rjo.fou;
import com.bytedance.sdk.openadsdk.utils.nz;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements mxq, nze {
    private InterfaceC0071kq bob;
    private mxq fou;
    private final Context kq;
    private bob<View> oq;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ubx.fou.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0071kq {
        void kq(wki wkiVar);
    }

    public kq(Context context) {
        this.kq = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(JSONObject jSONObject, JSONObject jSONObject2, fou fouVar) {
        try {
            vvw vvwVar = new vvw(this.kq);
            bob<View> bobVarKq = vvwVar.kq(jSONObject);
            this.oq = bobVarKq;
            if (bobVarKq == null) {
                if (fouVar != null) {
                    fouVar.kq(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View viewUbx = bobVarKq.ubx();
            if (viewUbx != null) {
                viewUbx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ubx.fou.kq.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            vvwVar.kq((nze) this);
            vvwVar.kq((mxq) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put("language", com.bytedance.sdk.openadsdk.core.vvw.oq());
                    jSONObject2.put("os", "Android");
                } catch (JSONException unused) {
                }
            }
            vvwVar.oq(jSONObject2);
            if (fouVar != null) {
                fouVar.kq(this.oq);
            }
        } catch (Exception e) {
            if (fouVar != null) {
                fouVar.kq(3000, "ugen render fail exception is" + e.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.nze
    public void kq(bob bobVar, String str, rhi.kq kqVar) {
    }

    public void kq(final JSONObject jSONObject, final JSONObject jSONObject2, final fou fouVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            oq(jSONObject, jSONObject2, fouVar);
        } else {
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ubx.fou.kq.1
                @Override // java.lang.Runnable
                public void run() {
                    kq.this.oq(jSONObject, jSONObject2, fouVar);
                }
            });
        }
    }

    public void kq(InterfaceC0071kq interfaceC0071kq) {
        this.bob = interfaceC0071kq;
    }

    public void kq(mxq mxqVar) {
        this.fou = mxqVar;
    }

    @Override // com.bytedance.adsdk.ugeno.core.nze
    public void kq(wki wkiVar, nze.oq oqVar, nze.kq kqVar) {
        InterfaceC0071kq interfaceC0071kq;
        if (wkiVar == null) {
            return;
        }
        if ((wkiVar.oq() == 1 || wkiVar.oq() == 4) && (interfaceC0071kq = this.bob) != null) {
            interfaceC0071kq.kq(wkiVar);
        }
        if (oqVar == null || wkiVar.fou() == null) {
            return;
        }
        oqVar.kq(wkiVar.fou());
    }

    @Override // com.bytedance.adsdk.ugeno.core.mxq
    public void kq(bob bobVar, MotionEvent motionEvent) {
        mxq mxqVar = this.fou;
        if (mxqVar != null) {
            mxqVar.kq(bobVar, motionEvent);
        }
    }
}
