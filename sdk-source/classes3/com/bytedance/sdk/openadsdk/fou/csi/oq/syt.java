package com.bytedance.sdk.openadsdk.fou.csi.oq;

import com.bytedance.sdk.component.utils.fax;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends bob {
    private long bob;
    private int fou;
    private final com.bykv.vk.openvk.kq.kq.kq.bob.bob kq;
    private long oq;

    public syt(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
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
            jSONObject.put("video_start_duration", this.oq);
            jSONObject.put("video_cache_size", this.bob);
            jSONObject.put("is_auto_play", this.fou);
        } catch (Throwable th) {
            fax.bob("FeedPlayModel", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(kq kqVar) throws Throwable {
        if (this.kq.ebt()) {
            String strCsi = this.kq.csi();
            String strSns = this.kq.sns();
            File fileOq = com.bykv.vk.openvk.kq.kq.oq.fou.oq.oq(strCsi, strSns);
            File fileBob = com.bykv.vk.openvk.kq.kq.oq.fou.oq.bob(strCsi, strSns);
            if (fileBob.exists()) {
                fileOq = fileBob;
            }
            try {
                kqVar.fou().put("moov_box_pos", com.bykv.vk.openvk.kq.kq.kq.rjo.fou.kq(fileOq));
            } catch (JSONException unused) {
            }
        }
    }
}
