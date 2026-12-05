package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.fgm;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki {
    protected final String bob;
    protected final AtomicBoolean csi = new AtomicBoolean(false);
    protected boolean fou;
    protected final Context kq;
    protected final com.bytedance.sdk.openadsdk.core.model.kq oq;
    protected boolean rhi;
    protected boolean rjo;
    private final kq syt;

    public interface kq {
        Intent kq(Context context, uml umlVar, @Nullable Activity activity);

        void kq(Intent intent, @Nullable Activity activity, uml umlVar, boolean z2);

        void kq(uml umlVar);

        void kq(boolean z2);
    }

    public wki(Context context, com.bytedance.sdk.openadsdk.core.model.kq kqVar, String str, kq kqVar2) {
        this.kq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context;
        this.oq = kqVar;
        this.bob = str;
        this.fou = false;
        this.syt = kqVar2;
    }

    private void fou() {
        List<uml> listFou = this.oq.fou();
        if (listFou != null) {
            Iterator<uml> it = listFou.iterator();
            while (it.hasNext()) {
                IPBroadcastReceiver.oq(this.kq, it.next());
            }
        }
    }

    public boolean bob() {
        return this.fou;
    }

    public Map<String, Object> oq() {
        com.bytedance.sdk.openadsdk.core.model.kq kqVar = this.oq;
        if (kqVar == null || kqVar.rhi() == null) {
            return null;
        }
        return this.oq.rhi().ll();
    }

    public void kq() {
        if (this.csi.get()) {
            return;
        }
        this.fou = true;
    }

    public Object kq(String str) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVar = this.oq;
        if (kqVar == null || kqVar.rhi() == null || this.oq.rhi().ll() == null) {
            return null;
        }
        try {
            return this.oq.rhi().ll().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob(this.bob, th.getMessage());
            return null;
        }
    }

    public void kq(Double d) {
        if (this.rhi) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.kq kqVar = this.oq;
        if (kqVar != null && kqVar.rhi() != null) {
            fgm.kq(this.oq.rhi(), d);
        }
        this.rhi = true;
    }

    public void kq(Double d, String str, String str2) {
        if (this.rjo) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.kq kqVar = this.oq;
        if (kqVar != null && kqVar.rhi() != null) {
            fgm.kq(this.oq.rhi(), d, str, str2);
        }
        this.rjo = true;
    }

    public void kq(@Nullable Activity activity) {
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.kq kqVar = this.oq;
        if (kqVar == null || !kqVar.csi()) {
            return;
        }
        uml umlVarRhi = this.oq.rhi();
        if (umlVarRhi == null) {
            com.bytedance.sdk.openadsdk.fou.nn.kq(umlVarRhi, "show_ad_fail", this.bob, "video_or_image_empty");
            return;
        }
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            fou();
            if (!this.csi.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.fou.nn.kq(umlVarRhi, "show_ad_fail", this.bob, "repeat_play");
                return;
            }
            if (umlVarRhi.job() == null && umlVarRhi.kiq().isEmpty()) {
                com.bytedance.sdk.openadsdk.fou.nn.kq(umlVarRhi, "show_ad_fail", this.bob, "video_or_image_empty");
                return;
            }
            com.bytedance.sdk.openadsdk.fou.nn.kq(umlVarRhi, "show_start", this.bob, (String) null);
            Context contextKq = activity == null ? this.kq : activity;
            if (contextKq == null) {
                contextKq = com.bytedance.sdk.openadsdk.core.sns.kq();
            }
            Intent intentKq = this.syt.kq(contextKq, umlVarRhi, activity);
            if (intentKq == null) {
                return;
            }
            intentKq.putExtra("start_show_time", SystemClock.elapsedRealtime());
            boolean zDgq = com.bytedance.sdk.openadsdk.jhe.kq.dgq();
            intentKq.putExtra("enable_new_arch", zDgq);
            this.syt.kq(intentKq, activity, umlVarRhi, zDgq);
            if (!com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                this.syt.kq(zDgq);
            }
            kq(contextKq, intentKq, umlVarRhi, zDgq);
            this.syt.kq(umlVarRhi);
            return;
        }
        com.bytedance.sdk.openadsdk.fou.nn.kq(umlVarRhi, "show_ad_fail", this.bob, "not_called_on_main_thread");
        throw new IllegalStateException("Cannot be called in a child thread —— " + this.bob + ".show");
    }

    private void kq(Context context, Intent intent, final uml umlVar, boolean z2) {
        final boolean z3 = com.bytedance.sdk.openadsdk.jhe.kq.kq("start_activity_async", 0) == 1;
        if (z3) {
            com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.component.reward.wki.1
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar.oq("start_activity");
                    kqVar.fou(wki.this.bob);
                    return kqVar;
                }
            });
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.utils.oq.kq(context, intent, new com.bytedance.sdk.component.utils.oq.InterfaceC0049oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.wki.2
            @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
            public void kq() {
                if (z3) {
                    wki.this.kq(jElapsedRealtime);
                }
            }

            @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
            public void kq(Throwable th) {
                com.bytedance.sdk.openadsdk.fou.nn.kq(umlVar, "show_ad_fail", wki.this.bob, "activity_start_fail");
                if (z3) {
                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.component.reward.wki.2.1
                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                            kqVar.oq("start_activity");
                            kqVar.fou(wki.this.bob);
                            return kqVar;
                        }
                    });
                }
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(long j) {
        com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.component.reward.wki.3
            @Override // com.bytedance.sdk.openadsdk.wcx.fou
            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                kqVar.oq("start_activity");
                kqVar.fou(wki.this.bob);
                return kqVar;
            }
        });
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        com.bytedance.sdk.openadsdk.mxq.bob.kq("start_activity_action", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.wki.4
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", jElapsedRealtime);
                return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("start_activity_action").oq(jSONObject.toString());
            }
        });
    }
}
