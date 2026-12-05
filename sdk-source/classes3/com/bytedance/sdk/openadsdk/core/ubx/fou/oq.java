package com.bytedance.sdk.openadsdk.core.ubx.fou;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.mxq;
import com.bytedance.adsdk.ugeno.core.wki;
import com.bytedance.adsdk.ugeno.oq.bob;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fax.kq.kq.fou;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements mxq, kq.InterfaceC0071kq {
    protected static int kq = 8;
    private final Activity bob;
    private final com.bytedance.sdk.openadsdk.core.ubx.syt.kq csi;
    private JSONObject dgq;
    private boolean fax = true;
    private final uml fou;
    private long gm;
    private float mxq;
    private final com.bytedance.sdk.openadsdk.core.ubx.rjo.oq nn;
    private float nze;
    private kq oq;
    private String rhi;
    private String rjo;
    private float sns;
    private float suf;
    private String syt;
    private com.bytedance.sdk.openadsdk.core.ubx.rjo.kq ubx;
    private String vvw;
    private long wcx;
    private View wki;

    public oq(Activity activity, uml umlVar, com.bytedance.sdk.openadsdk.core.ubx.syt.kq kqVar, String str, com.bytedance.sdk.openadsdk.core.ubx.rjo.oq oqVar) {
        this.bob = activity;
        this.vvw = str;
        this.fou = umlVar;
        this.nn = oqVar;
        this.csi = kqVar;
    }

    private void oq() {
        int iWqw = this.fou.wqw();
        if (iWqw != 2 && iWqw != 3) {
            if (iWqw == 4) {
                fou.kq(this.bob, this.vvw).kq(this.fou);
                return;
            } else {
                if (iWqw != 5) {
                    return;
                }
                wol.oq(this.bob, this.fou.ax());
                return;
            }
        }
        if (iWqw == 3) {
            String strZe = this.fou.ze();
            if (!TextUtils.isEmpty(strZe) && strZe.contains("play.google.com/store")) {
                if (com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(this.bob, strZe, strZe.substring(strZe.indexOf("?id=") + 4), this.vvw, this.fou)) {
                    return;
                }
            }
        }
        Activity activity = this.bob;
        uml umlVar = this.fou;
        int iKq = wol.kq(this.vvw);
        String str = this.vvw;
        nz.kq(activity, umlVar, iKq, null, null, str, fou.kq(this.bob, str), true, 0);
    }

    public void kq() {
        if (this.fou == null) {
            this.nn.kq(1, "material is null", "net");
            return;
        }
        if (this.csi == null) {
            this.nn.kq(1, "material ugen template is null", "net");
            return;
        }
        this.oq = new kq(this.bob);
        this.syt = this.csi.bob();
        this.rhi = this.csi.kq();
        this.rjo = this.csi.oq();
        this.dgq = this.fou.ezl();
        this.nn.kq("endcard");
        com.bytedance.sdk.openadsdk.core.ubx.kq.oq.kq().kq("endcard", this.syt, this.rhi, this.rjo, "", new com.bytedance.sdk.openadsdk.core.ubx.kq.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.ubx.fou.oq.1
            @Override // com.bytedance.sdk.openadsdk.core.ubx.kq.oq.kq
            public void kq(JSONObject jSONObject, String str) {
                oq oqVar = oq.this;
                oqVar.kq(jSONObject, oqVar.dgq);
                oq.this.nn.oq(str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.kq.oq.kq
            public void kq(int i, String str, String str2) {
                oq.this.nn.kq(i, str, str2);
            }
        });
    }

    public void kq(View view) {
        this.wki = view;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.ubx.rjo.kq kqVar) {
        this.ubx = kqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(JSONObject jSONObject, JSONObject jSONObject2) {
        this.oq.kq((kq.InterfaceC0071kq) this);
        this.oq.kq((mxq) this);
        this.nn.kq();
        this.oq.kq(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.ubx.rjo.fou() { // from class: com.bytedance.sdk.openadsdk.core.ubx.fou.oq.2
            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.fou
            public void kq(int i, String str) {
                if (oq.this.nn != null) {
                    oq.this.nn.kq(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.fou
            public void kq(bob<View> bobVar) {
                if (oq.this.nn != null) {
                    oq.this.nn.kq(bobVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.fou.kq.InterfaceC0071kq
    public void kq(wki wkiVar) {
        String strOptString = wkiVar.bob().optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "privacy":
                if (this.bob != null && !TextUtils.isEmpty(sns.fou().wbn())) {
                    TTWebsiteActivity.kq(this.bob, this.fou, this.vvw);
                    break;
                }
                break;
            case "close":
                com.bytedance.sdk.openadsdk.core.ubx.rjo.kq kqVar = this.ubx;
                if (kqVar != null) {
                    kqVar.oq();
                    break;
                }
                break;
            case "creative":
                if (this.bob != null && this.fou != null) {
                    oq();
                    ComponentCallbacks2 componentCallbacks2 = this.bob;
                    if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.wki.fou.oq) {
                        ((com.bytedance.sdk.openadsdk.core.wki.fou.oq) componentCallbacks2).qip();
                    }
                    kq(wkiVar, this.fou);
                    break;
                }
                break;
        }
    }

    private void kq(wki wkiVar, uml umlVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.suf);
            jSONObject.put("down_y", this.nze);
            jSONObject.put("down_time", this.wcx);
            jSONObject.put("up_x", this.mxq);
            jSONObject.put("up_y", this.sns);
            jSONObject.put("up_time", this.gm);
            View viewUbx = wkiVar.kq().ubx();
            int i = 1;
            if (viewUbx != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                float width = viewUbx.getWidth();
                float height = viewUbx.getHeight();
                viewUbx.getLocationOnScreen(iArr);
                float f = iArr[0];
                float f2 = iArr[1];
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, width);
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, height);
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_LEFT_KEY, f);
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, f2);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.wki;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.wki.getWidth());
                jSONObject.put("button_height", this.wki.getHeight());
            }
            View viewFindViewById = this.bob.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int[] iArr3 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, viewFindViewById.getWidth());
                jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, viewFindViewById.getHeight());
            }
            jSONObject.put("click_area_type", wkiVar.kq().xn());
            jSONObject.put("brick_id", wkiVar.kq().wf());
            jSONObject.put("endcard_id", this.rhi);
            jSONObject.put("click_scence", 2);
            if (!this.fax) {
                i = 2;
            }
            jSONObject.put("user_behavior_type", i);
            com.bytedance.sdk.openadsdk.core.ubx.rjo.kq kqVar = this.ubx;
            if (kqVar != null) {
                jSONObject.put("endcard_type", kqVar.kq());
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, this.vvw, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.mxq
    public void kq(bob bobVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.wcx = System.currentTimeMillis();
            this.suf = motionEvent.getRawX();
            this.nze = motionEvent.getRawY();
            this.fax = true;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.suf) >= kq || Math.abs(motionEvent.getRawY() - this.nze) >= kq) {
                this.fax = false;
                return;
            }
            return;
        }
        this.mxq = motionEvent.getRawX();
        this.sns = motionEvent.getRawY();
        if (Math.abs(this.mxq - this.suf) >= kq || Math.abs(this.sns - this.nze) >= kq) {
            this.fax = false;
        }
        this.gm = System.currentTimeMillis();
    }
}
