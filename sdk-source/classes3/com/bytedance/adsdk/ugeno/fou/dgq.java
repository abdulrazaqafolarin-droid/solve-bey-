package com.bytedance.adsdk.ugeno.fou;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq implements ubx {
    private com.bytedance.adsdk.ugeno.oq.bob bob;
    private wki csi;
    private boolean dgq;
    private com.bytedance.adsdk.ugeno.core.csi fou;
    private kq kq;
    private Map<String, List<com.bytedance.adsdk.ugeno.fou.fou.bob>> oq;
    private com.bytedance.adsdk.ugeno.core.oq.kq rhi;
    private boolean rjo;
    private boolean syt;

    public static class kq {
        public Map<String, List<com.bytedance.adsdk.ugeno.fou.fou.bob>> kq;
        public Map<String, com.bytedance.adsdk.ugeno.fou.fou.bob> oq;

        public kq(Map<String, List<com.bytedance.adsdk.ugeno.fou.fou.bob>> map, Map<String, com.bytedance.adsdk.ugeno.fou.fou.bob> map2) {
            this.kq = map;
            this.oq = map2;
        }
    }

    public dgq(com.bytedance.adsdk.ugeno.oq.bob bobVar, kq kqVar) {
        this.bob = bobVar;
        this.kq = kqVar;
        if (kqVar != null) {
            this.oq = kqVar.kq;
        }
        if (bobVar != null && bobVar.jq() && this.rhi == null) {
            this.rhi = new com.bytedance.adsdk.ugeno.core.oq.kq();
        }
    }

    public void bob() {
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> value;
        kq kqVar = this.kq;
        if (kqVar == null) {
            return;
        }
        for (Map.Entry<String, List<com.bytedance.adsdk.ugeno.fou.fou.bob>> entry : kqVar.kq.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar : value) {
                    if (bobVar instanceof com.bytedance.adsdk.ugeno.fou.fou.fou) {
                        bobVar.kq(this);
                        bobVar.kq(new Object[0]);
                    }
                }
            }
        }
    }

    public void csi() {
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq = kq("timer");
        if (listKq == null || listKq.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar : listKq) {
            if (bobVar != null) {
                bobVar.kq(this);
                bobVar.kq(new Object[0]);
            }
        }
    }

    public void fou() {
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq = kq("animateState");
        if (listKq == null || listKq.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar : listKq) {
            if (bobVar != null) {
                bobVar.kq(this);
                bobVar.kq(new Object[0]);
            }
        }
    }

    public void kq(com.bytedance.adsdk.ugeno.core.csi csiVar) {
        this.fou = csiVar;
    }

    public void oq() {
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq = kq("twist");
        if (listKq == null || listKq.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar : listKq) {
            if (bobVar != null) {
                bobVar.kq(this);
                bobVar.kq(new Object[0]);
            }
        }
    }

    public void kq(wki wkiVar) {
        this.csi = wkiVar;
    }

    public void kq() {
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq = kq("shake");
        if (listKq == null || listKq.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar : listKq) {
            if (bobVar != null) {
                bobVar.kq(this);
                bobVar.kq(new Object[0]);
            }
        }
    }

    public com.bytedance.adsdk.ugeno.fou.fou.bob oq(String str) {
        Map<String, com.bytedance.adsdk.ugeno.fou.fou.bob> map;
        if (this.kq == null || TextUtils.isEmpty(str) || (map = this.kq.oq) == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean kq(MotionEvent motionEvent) {
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq = kq("touchStart");
        if (listKq != null && !listKq.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar : listKq) {
                if (bobVar instanceof com.bytedance.adsdk.ugeno.fou.fou.vvw) {
                    bobVar.kq(this);
                    bobVar.kq(motionEvent);
                }
            }
        }
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq2 = kq("touchEnd");
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq3 = kq("tap");
        List<com.bytedance.adsdk.ugeno.fou.fou.bob> listKq4 = kq("slide");
        if (listKq != null && !listKq.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar2 : listKq2) {
                if (bobVar2 instanceof com.bytedance.adsdk.ugeno.fou.fou.ubx) {
                    bobVar2.kq(this);
                    this.dgq = bobVar2.kq(motionEvent);
                }
            }
        }
        if ((listKq3 != null && !listKq3.isEmpty()) || (listKq4 != null && !listKq4.isEmpty())) {
            if (this.dgq && motionEvent.getAction() == 1) {
                return true;
            }
            com.bytedance.adsdk.ugeno.core.oq.kq kqVar = this.rhi;
            if (kqVar != null) {
                if (kqVar.kq(motionEvent)) {
                    Log.d("GesThrough_UGEveFacade", "mockEvent，skip");
                    return false;
                }
                this.rhi.kq(this.bob, motionEvent);
            }
            if (listKq3 != null && !listKq3.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar3 : listKq3) {
                    if (bobVar3 instanceof com.bytedance.adsdk.ugeno.fou.fou.dgq) {
                        ((com.bytedance.adsdk.ugeno.fou.fou.dgq) bobVar3).kq(this.csi);
                        bobVar3.kq(this);
                        this.rjo = bobVar3.kq(motionEvent);
                    }
                }
            }
            int action = motionEvent.getAction();
            if ((action == 1 || action == 3) && this.rjo) {
                return true;
            }
            if (listKq4 != null && !listKq4.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.fou.fou.bob bobVar4 : listKq4) {
                    if (bobVar4 instanceof com.bytedance.adsdk.ugeno.fou.fou.csi) {
                        bobVar4.kq(this);
                        this.syt = bobVar4.kq(motionEvent);
                    }
                }
            }
            if ((action == 1 || action == 3) && !this.rjo && !this.syt && this.rhi != null) {
                Log.d("GesThrough_UGEveFacade", "Non-tap event & not satisfy slide requirements, need gesture through");
                this.rhi.kq(this.bob);
            }
            return this.rjo || this.syt;
        }
        return this.dgq;
    }

    private void kq(String str, List<rhi.kq> list) {
        com.bytedance.adsdk.ugeno.fou.oq.kq kqVarKq;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (rhi.kq kqVar : list) {
            if (kqVar != null && (kqVarKq = com.bytedance.adsdk.ugeno.fou.oq.kq.C0017kq.kq(this.bob, str, kqVar)) != null) {
                kqVarKq.kq();
                kqVarKq.oq();
            }
        }
    }

    public List<com.bytedance.adsdk.ugeno.fou.fou.bob> kq(String str) {
        Map<String, List<com.bytedance.adsdk.ugeno.fou.fou.bob>> map = this.oq;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.oq.get(str);
    }

    public void kq(String str, Object... objArr) {
        com.bytedance.adsdk.ugeno.fou.fou.bob bobVarOq = oq(str);
        if (bobVarOq != null) {
            bobVarOq.kq(this);
            bobVarOq.kq(objArr);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fou.ubx
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, List<rhi.kq> list) {
        com.bytedance.adsdk.ugeno.core.csi csiVar = this.fou;
        if (csiVar != null) {
            csiVar.kq(bobVar, str, list);
        }
        kq(str, list);
    }

    public static dgq kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str) {
        com.bytedance.adsdk.ugeno.fou.fou.bob bobVarKq;
        if (bobVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                kq kqVar = new kq(new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (bobVarKq = com.bytedance.adsdk.ugeno.fou.fou.bob.kq.kq(bobVar.ubx().getContext(), bobVar, jSONObjectOptJSONObject, bobVar.vvw())) != null) {
                        if (kqVar.kq.containsKey(bobVarKq.fou())) {
                            List<com.bytedance.adsdk.ugeno.fou.fou.bob> list = kqVar.kq.get(bobVarKq.fou());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(bobVarKq);
                                kqVar.kq.put(bobVarKq.fou(), arrayList);
                            } else {
                                list.add(bobVarKq);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bobVarKq);
                            kqVar.kq.put(bobVarKq.fou(), arrayList2);
                        }
                        kqVar.oq.put(bobVarKq.csi(), bobVarKq);
                    }
                }
                return new dgq(bobVar, kqVar);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
