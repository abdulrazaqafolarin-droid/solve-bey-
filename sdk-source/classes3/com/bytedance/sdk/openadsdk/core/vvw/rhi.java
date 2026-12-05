package com.bytedance.sdk.openadsdk.core.vvw;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {
    final Set<Pair<View, FriendlyObstructionPurpose>> kq = new HashSet();
    private rjo oq;

    private rhi() {
        csi.kq(sns.kq());
    }

    private Handler csi() {
        return com.bytedance.sdk.component.utils.dgq.oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rhi() {
        if (this.oq != null) {
            try {
                kq((View) null, (FriendlyObstructionPurpose) null);
                this.oq.oq();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rjo() {
        rjo rjoVar = this.oq;
        if (rjoVar != null) {
            try {
                rjoVar.fou();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syt() {
        rjo rjoVar = this.oq;
        if (rjoVar != null) {
            try {
                rjoVar.bob();
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void fou() {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            syt();
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.7
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.syt();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(WebView webView) {
        try {
            if (this.oq == null) {
                this.oq = syt.kq(webView);
            }
        } catch (Throwable th) {
            fax.bob("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put("message", th.getMessage());
            csi.kq(map);
        }
    }

    @UiThread
    public void bob() {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            rjo();
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.6
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.rjo();
                }
            });
        }
    }

    public static rhi kq() {
        return new rhi();
    }

    @UiThread
    public void kq(final WebView webView) {
        if (webView == null || this.oq != null) {
            return;
        }
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            oq(webView);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.1
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.oq(webView);
                }
            });
        }
    }

    @UiThread
    public void oq() {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            rhi();
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.4
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.rhi();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(boolean z2, float f) {
        if (this.oq != null) {
            try {
                kq((View) null, (FriendlyObstructionPurpose) null);
                this.oq.kq(z2, f);
            } catch (Throwable unused) {
            }
        }
    }

    public void kq(final View view, final uml umlVar) {
        if (this.oq != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = umlVar.ovs();
        final Set<nn> setOq = fouVarOvs != null ? fouVarOvs.oq() : null;
        if (view == null || setOq == null) {
            return;
        }
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            kq(view, setOq, umlVar);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.3
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.kq(view, (Set<nn>) setOq, umlVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        rjo rjoVar = this.oq;
        try {
            if (rjoVar == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.kq.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                rjoVar.kq(view, friendlyObstructionPurpose);
            }
            if (this.kq.size() > 0) {
                rjoVar.kq(this.kq);
                this.kq.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(View view, Set<nn> set, uml umlVar) {
        try {
            if (this.oq == null) {
                this.oq = syt.kq(view, set);
                if (umlVar.bns()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, umlVar.csi(), "track_create", (JSONObject) null);
            }
        } catch (Throwable th) {
            fax.bob("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put("message", th.getMessage());
            csi.kq(map);
        }
    }

    public void oq(long j, boolean z2) {
        rjo rjoVar = this.oq;
        if (rjoVar != null) {
            try {
                rjoVar.kq(j / 1000.0f, z2);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(boolean z2) {
        rjo rjoVar = this.oq;
        if (rjoVar != null) {
            try {
                rjoVar.kq(z2);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(int i) {
        rjo rjoVar = this.oq;
        if (rjoVar != null) {
            try {
                rjoVar.oq(i);
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void kq(final boolean z2, final float f) {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            oq(z2, f);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.5
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.oq(z2, f);
                }
            });
        }
    }

    @UiThread
    public void kq(@Nullable final View view, @Nullable final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            oq(view, friendlyObstructionPurpose);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.8
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.oq(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    @UiThread
    public void kq(final long j, final boolean z2) {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            oq(j, z2);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.9
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.oq(j, z2);
                }
            });
        }
    }

    @UiThread
    public void kq(final boolean z2) {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            oq(z2);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.10
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.oq(z2);
                }
            });
        }
    }

    @UiThread
    public void kq(final int i) {
        if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
            oq(i);
        } else {
            csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.vvw.rhi.2
                @Override // java.lang.Runnable
                public void run() {
                    rhi.this.oq(i);
                }
            });
        }
    }
}
