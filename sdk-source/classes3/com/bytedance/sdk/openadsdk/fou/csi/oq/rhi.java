package com.bytedance.sdk.openadsdk.fou.csi.oq;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.fax;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends bob {
    private long bob;
    private int fou = 0;
    private final com.bykv.vk.openvk.kq.kq.kq.bob.bob kq;
    private long oq;

    public rhi(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        this.kq = bobVar;
    }

    public void kq(long j) {
        this.oq = j;
    }

    public void oq(long j) {
        this.bob = j;
    }

    public void kq(int i) {
        this.fou = i;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.oq);
            jSONObject.put("buffers_time", this.bob);
            jSONObject.put("video_backup", this.fou);
        } catch (Throwable th) {
            fax.bob("FeedOverModel", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(kq kqVar) {
        super.kq(kqVar);
        JSONObject jSONObjectFou = kqVar.fou();
        if (com.bytedance.sdk.openadsdk.jhe.kq.kq("re_vi_en_le", 0) != 1) {
            return;
        }
        File file = new File(this.kq.csi(), this.kq.sns());
        if (file.exists()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                jSONObjectFou.put("level", com.bykv.vk.openvk.kq.kq.kq.rjo.fou.kq(file.getAbsolutePath()));
                jSONObjectFou.put("level_cost_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
            } catch (JSONException unused) {
            }
        }
    }
}
