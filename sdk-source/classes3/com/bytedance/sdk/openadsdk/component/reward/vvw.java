package com.bytedance.sdk.openadsdk.component.reward;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw {
    private long bob;
    private boolean csi;
    private long fou;
    private final kq kq;
    private long oq;
    private boolean rhi;

    public interface kq {
        void kq();
    }

    public vvw(kq kqVar) {
        this.csi = true;
        this.kq = kqVar;
        int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("reward_callback_fallback", 0);
        if (iKq != 0) {
            this.csi = false;
            if (iKq == 2) {
                this.rhi = true;
            }
        }
    }

    public static void kq(uml umlVar, boolean z2, final int i) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, wol.kq(umlVar), z2 ? "reward_callback" : "reward_fail_callback", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.vvw.1
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reason", i);
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }

    public void bob() {
        this.csi = true;
    }

    public void fou() {
        if (this.kq != null) {
            long jElapsedRealtime = (this.fou + (this.bob > 0 ? SystemClock.elapsedRealtime() - this.bob : 0L)) / 1000;
            if (this.csi) {
                return;
            }
            if (this.rhi || jElapsedRealtime >= this.oq) {
                this.kq.kq();
            }
        }
    }

    public void oq() {
        if (this.csi) {
            return;
        }
        this.bob = SystemClock.elapsedRealtime();
    }

    public void kq(long j) {
        if (j <= this.oq) {
            return;
        }
        this.oq = j;
    }

    public void kq() {
        if (!this.csi && this.bob > 0) {
            this.fou += SystemClock.elapsedRealtime() - this.bob;
            this.bob = 0L;
        }
    }
}
