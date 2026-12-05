package com.bytedance.sdk.openadsdk.fou.kq;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt implements com.bytedance.sdk.component.rhi.kq.csi {
    private final String kq = "[7859]";

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean bob() {
        return true;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public Executor csi() {
        return nz.syt();
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public String dgq() {
        return wol.fou();
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public Executor fou() {
        return nz.fou();
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public com.bytedance.sdk.component.rhi.kq.fou.kq kq(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean mxq() {
        return com.bytedance.sdk.openadsdk.jhe.kq.kq("batch_log_config", "log_list_reuse", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public com.bytedance.sdk.component.rhi.kq.csi.bob nn() {
        return new fou();
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean nze() {
        return com.bytedance.sdk.openadsdk.jhe.kq.kq("batch_log_config", "enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean oq() {
        return false;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public int rhi() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean rjo() {
        return false;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public int sns() {
        return com.bytedance.sdk.openadsdk.jhe.kq.kq("batch_log_config", "once_max", 10);
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public long suf() {
        long jKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("log_queue_timeout", 40000);
        if (jKq < 30000 || jKq > 120000) {
            return 40000L;
        }
        return jKq;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean syt() {
        return true;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public com.bytedance.sdk.component.rhi.kq.rhi ubx() {
        com.bytedance.sdk.component.rhi.kq.rhi rhiVarKq;
        synchronized (this) {
            rhiVarKq = com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq());
        }
        return rhiVarKq;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public com.bytedance.sdk.component.rhi.kq.rjo vvw() {
        return null;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean wki() {
        return BinderPoolService.kq;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public int bob(String str) {
        ubx ubxVarClh = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().clh();
        if (ubxVarClh == null) {
            return 3;
        }
        return ubxVarClh.kq(str);
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean kq() {
        return false;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public String oq(String str) {
        return com.bytedance.sdk.component.fou.kq.kq(str, com.bytedance.sdk.openadsdk.core.kq.kq());
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public boolean kq(Context context) {
        return wcx.kq(context);
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public String kq(String str) {
        return com.bytedance.sdk.component.fou.kq.oq(str, com.bytedance.sdk.openadsdk.core.kq.kq());
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public void kq(boolean z2, int i, long j, com.bytedance.sdk.component.rhi.kq.rhi.fou fouVar) {
        Runnable runnableKq;
        if (fouVar == null) {
            return;
        }
        if (z2) {
            com.bytedance.sdk.openadsdk.mxq.bob.kq("track_link_result", false, new nn(true, fouVar));
            return;
        }
        ubx ubxVarClh = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().clh();
        if (ubxVarClh == null || fouVar.fou() >= ubxVarClh.kq(fouVar.rhi())) {
            com.bytedance.sdk.openadsdk.mxq.bob.kq("track_link_result", false, new nn(false, fouVar));
        } else {
            if (!ubxVarClh.kq() || (runnableKq = fouVar.kq(vvw.kq(sns.kq()), null)) == null) {
                return;
            }
            nz.kq().schedule(runnableKq, ubxVarClh.oq(fouVar.rhi()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.rhi.kq.csi
    public HandlerThread kq(String str, int i) {
        return com.bytedance.sdk.component.utils.syt.kq(str, i);
    }
}
