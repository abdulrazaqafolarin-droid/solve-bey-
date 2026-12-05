package com.bytedance.sdk.openadsdk.fou;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class gm implements com.bytedance.sdk.openadsdk.fou.fou.csi {
    private Boolean bob;
    private Boolean csi;
    private Boolean fou;
    private String kq;
    private uml oq;
    private JSONObject rhi;
    private JSONArray rjo;
    private JSONArray syt;

    public gm(int i, String str, uml umlVar) {
        Boolean bool = Boolean.FALSE;
        this.bob = bool;
        this.fou = bool;
        this.csi = bool;
        this.kq = str;
        this.oq = umlVar;
        this.rhi = new JSONObject();
        this.rjo = new JSONArray();
        this.syt = new JSONArray();
        kq(this.rhi, "webview_source", Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sns() {
        if (this.csi.booleanValue()) {
            return true;
        }
        return this.fou.booleanValue() && this.bob.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.bob
    public void dgq() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.3
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "type", "native_enterBackground");
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rjo, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.fou
    public void mxq() {
        try {
            com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.17
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    gm gmVar = gm.this;
                    gmVar.kq(gmVar.rhi, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.bob
    public void nn() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.4
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "type", "native_enterForeground");
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rjo, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.fou
    public void nze() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.16
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.bob
    public void rjo() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.31
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.oq
    public void suf() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.15
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.bob
    public void syt() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.csi
    public void ubx() {
        this.bob = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.csi
    public void vvw() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.10
            @Override // java.lang.Runnable
            public void run() {
                if (gm.this.sns()) {
                    if (gm.this.rjo != null && gm.this.rjo.length() != 0) {
                        try {
                            gm.this.rhi.put("native_switchBackgroundAndForeground", gm.this.rjo);
                        } catch (Exception unused) {
                        }
                    }
                    if (gm.this.syt != null && gm.this.syt.length() != 0) {
                        try {
                            gm.this.rhi.put("intercept_source", gm.this.syt);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", gm.this.rhi);
                    } catch (JSONException e) {
                        fax.kq("WebviewTimeTrack", "trySendTrackInfo json error", e);
                    }
                    if (com.bytedance.sdk.openadsdk.core.dgq.oq().sns() && gm.this.rhi != null) {
                        JSONObject unused3 = gm.this.rhi;
                    }
                    bob.oq(gm.this.oq, gm.this.kq, "webview_time_track", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.oq
    public void wki() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.14
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "native_render_end", jSONObject);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                gm.this.kq(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis2));
                gm gmVar2 = gm.this;
                gmVar2.kq(gmVar2.rhi, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.oq
    public void bob() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.26
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void csi() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.28
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.bob
    public void fou() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.27
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.fou
    public void oq() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.12
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void rhi() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.29
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void rjo(final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.24
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void bob(final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.11
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void csi(final String str) {
        try {
            com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.20
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    gm gmVar = gm.this;
                    gmVar.kq(gmVar.rhi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void fou(final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.18
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void oq(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j2 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "start_ts", Long.valueOf(j));
                gm.this.kq(jSONObject, "end_ts", Long.valueOf(j2));
                gm.this.kq(jSONObject, "intercept_type", Integer.valueOf(i));
                gm.this.kq(jSONObject, "type", "intercept_js");
                gm.this.kq(jSONObject, "url", str);
                gm.this.kq(jSONObject, "duration", Long.valueOf(j2 - j));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.syt, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void rhi(final String str) {
        try {
            com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    gm gmVar = gm.this;
                    gmVar.kq(gmVar.rhi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void bob(final int i, final String str) {
        try {
            com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.22
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    gm.this.kq(jSONObject, "code", Integer.valueOf(i));
                    gm gmVar = gm.this;
                    gmVar.kq(gmVar.rhi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void oq(final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "jsb", str);
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void oq(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (gm.this.rhi == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    gm gmVar = gm.this;
                    gmVar.kq(gmVar.rhi, next, jSONObject.opt(next));
                }
                gm.this.fou = Boolean.TRUE;
                gm.this.vvw();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.fou
    public void kq() {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm gmVar = gm.this;
                gmVar.kq(jSONObject, "render_sequence", Integer.valueOf(gmVar.oq.mz()));
                if (gm.this.oq != null) {
                    if (gm.this.oq.zp() != null) {
                        if (gm.this.oq.zp().vvw()) {
                            gm.this.kq(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.csi.csi.kq().fou()));
                            gm.this.kq(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.csi.csi.kq().fou()));
                        } else {
                            gm.this.kq(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.csi.csi.kq().bob()));
                            gm.this.kq(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.csi.csi.kq().bob()));
                        }
                    } else if (gm.this.oq.yo() != null) {
                        gm.this.kq(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.csi.csi.kq().fou()));
                        gm.this.kq(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.csi.csi.kq().fou()));
                    }
                }
                gm gmVar2 = gm.this;
                gmVar2.kq(gmVar2.rhi, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void oq(final int i, final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.13
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "code", Integer.valueOf(i));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.fou
    public void kq(final int i, final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.23
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "code", Integer.valueOf(i));
                String str2 = str;
                if (str2 != null) {
                    gm.this.kq(jSONObject, "reason", str2);
                }
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void kq(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.30
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                gm.this.kq(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void kq(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j2 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "start_ts", Long.valueOf(j));
                gm.this.kq(jSONObject, "end_ts", Long.valueOf(j2));
                gm.this.kq(jSONObject, "intercept_type", Integer.valueOf(i));
                gm.this.kq(jSONObject, "type", "intercept_html");
                gm.this.kq(jSONObject, "url", str);
                gm.this.kq(jSONObject, "duration", Long.valueOf(j2 - j));
                gm gmVar = gm.this;
                gmVar.kq(gmVar.syt, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void kq(final String str) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "jsb", str);
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "webview_jsb_start", jSONObject);
            }
        });
    }

    public gm() {
        this.kq = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.bob = bool;
        this.fou = bool;
        this.csi = bool;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.csi
    public void kq(boolean z2) {
        this.csi = Boolean.valueOf(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(JSONObject jSONObject, String str, Object obj, boolean z2) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(JSONObject jSONObject, String str, Object obj) {
        kq(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.kq
    public void kq(final String str, final boolean z2) {
        try {
            com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.19
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    gm.this.kq(jSONObject, "isReuse", Integer.valueOf(z2 ? 1 : 0));
                    gm gmVar = gm.this;
                    gmVar.kq(gmVar.rhi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fou.fou.rhi
    public void kq(final int i) {
        com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.gm.25
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                gm.this.kq(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                gm.this.kq(jSONObject, "isWebViewCache", Integer.valueOf(i));
                if (gm.this.oq != null) {
                    if (gm.this.oq.ymy()) {
                        gm.this.kq(jSONObject, "engine_version", "v3");
                    } else {
                        gm.this.kq(jSONObject, "engine_version", "v1");
                    }
                }
                gm gmVar = gm.this;
                gmVar.kq(gmVar.rhi, "before_webview_request", jSONObject);
            }
        });
    }
}
