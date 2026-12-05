package com.bytedance.sdk.openadsdk.common;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wcx {
    private static volatile wcx csi;
    private AdSlot kq;
    private final Map<String, List<com.bytedance.sdk.openadsdk.component.csi.oq>> oq = new ConcurrentHashMap();
    private final Map<String, List<String>> bob = new ConcurrentHashMap();
    private final Object fou = new Object();
    private final Runnable rhi = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.wcx.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.component.rjo.kq.kq(2);
            com.bytedance.sdk.component.rhi.kq.rjo.kq.kq().postDelayed(wcx.this.rhi, com.bytedance.sdk.openadsdk.component.rjo.kq.nn());
        }
    };

    private wcx() {
    }

    private void bob(String str) {
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_material_cache_origin", "material".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_material_cache_encrypt", "material".concat(String.valueOf(str)));
    }

    private void oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.oq.size() >= 10) {
            this.oq.size();
            return;
        }
        List<com.bytedance.sdk.openadsdk.component.csi.oq> list = this.oq.get(str);
        if (list == null || list.isEmpty()) {
            List<com.bytedance.sdk.openadsdk.component.csi.oq> listKq = kq(str);
            if (listKq == null) {
                listKq = new ArrayList<>();
            }
            this.oq.put(str, listKq);
        }
        if (this.bob.containsKey(str)) {
            return;
        }
        this.bob.put(str, new ArrayList());
    }

    public void fou() {
        com.bytedance.sdk.component.rhi.kq.rjo.kq.kq().postDelayed(this.rhi, com.bytedance.sdk.openadsdk.component.rjo.kq.nn());
    }

    public static wcx kq() {
        if (csi == null) {
            synchronized (wcx.class) {
                try {
                    if (csi == null) {
                        csi = new wcx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return csi;
    }

    public AdSlot bob() {
        return this.kq;
    }

    private List<com.bytedance.sdk.openadsdk.component.csi.oq> kq(String str) {
        String strOq;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            strOq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tt_openad_material_cache_origin", "material".concat(String.valueOf(str)), null);
        } else {
            strOq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tt_openad_material_cache_encrypt", "material".concat(String.valueOf(str)), null);
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(strOq)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(strOq);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(com.bytedance.sdk.openadsdk.component.csi.oq.kq(jSONArray.getJSONObject(i)));
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private com.bytedance.sdk.openadsdk.component.csi.oq oq(uml umlVar, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        if (umlVar == null || umlVar.clh() == null || kqVar == null) {
            return null;
        }
        String codeId = umlVar.clh().getCodeId();
        String strJp = umlVar.jp();
        long jFlb = umlVar.flb();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jTm = umlVar.tm();
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            return new com.bytedance.sdk.openadsdk.component.csi.oq(codeId, kqVar.suf(), jFlb, jCurrentTimeMillis, jTm, strJp);
        }
        return new com.bytedance.sdk.openadsdk.component.csi.oq(codeId, com.bytedance.sdk.component.utils.kq.kq(umlVar.ezl()).toString(), jFlb, jCurrentTimeMillis, jTm, strJp);
    }

    private void kq(String str, List<com.bytedance.sdk.openadsdk.component.csi.oq> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (com.bytedance.sdk.openadsdk.component.csi.oq oqVar : list) {
            if (oqVar != null) {
                try {
                    jSONArray.put(oqVar.kq());
                } catch (Exception unused) {
                }
            }
        }
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_material_cache_origin", "material".concat(String.valueOf(str)), jSONArray.toString());
        } else {
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_material_cache_encrypt", "material".concat(String.valueOf(str)), jSONArray.toString());
        }
    }

    public void oq() {
        try {
            synchronized (this.fou) {
                this.oq.clear();
                this.bob.clear();
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_material_cache_origin");
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_material_cache_encrypt");
            }
        } catch (Exception unused) {
        }
    }

    public void kq(uml umlVar, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        AdSlot adSlotClh;
        if (umlVar == null || kqVar == null || (adSlotClh = umlVar.clh()) == null || umlVar.fhf() || !TextUtils.isEmpty(adSlotClh.getBidAdm()) || umlVar.uxv() == 2) {
            return;
        }
        String codeId = adSlotClh.getCodeId();
        if (TextUtils.isEmpty(codeId)) {
            return;
        }
        synchronized (this.fou) {
            try {
                oq(codeId);
                if (!this.oq.containsKey(codeId) && this.oq.size() >= 10) {
                    this.oq.size();
                    return;
                }
                com.bytedance.sdk.openadsdk.component.csi.oq oqVarOq = oq(umlVar, kqVar);
                List<com.bytedance.sdk.openadsdk.component.csi.oq> arrayList = this.oq.get(codeId);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                kq(arrayList);
                int iSyt = com.bytedance.sdk.openadsdk.component.rjo.kq.syt();
                if (arrayList.size() < iSyt) {
                    arrayList.size();
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(umlVar, arrayList.size(), adSlotClh.getCacheScene(), false);
                    arrayList.add(oqVarOq);
                    this.oq.put(codeId, arrayList);
                    kq(adSlotClh, umlVar.jp());
                    kq(codeId, arrayList);
                    return;
                }
                if (kq(arrayList, adSlotClh) && arrayList.size() < iSyt) {
                    arrayList.add(oqVarOq);
                    kq(codeId, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void oq(AdSlot adSlot) {
        if (adSlot != null && TextUtils.isEmpty(adSlot.getBidAdm()) && this.kq == null) {
            this.kq = adSlot;
        }
    }

    public boolean kq(String str, int i, int i2) {
        boolean z2 = true;
        if (!com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            return i2 <= 0;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int iSyt = com.bytedance.sdk.openadsdk.component.rjo.kq.syt();
        synchronized (this.fou) {
            try {
                List<com.bytedance.sdk.openadsdk.component.csi.oq> list = this.oq.get(str);
                if (list != null && !list.isEmpty()) {
                    int size = list.size();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jDgq = com.bytedance.sdk.openadsdk.component.rjo.kq.dgq();
                    for (com.bytedance.sdk.openadsdk.component.csi.oq oqVar : list) {
                        if (oqVar != null && (jCurrentTimeMillis / 1000 > oqVar.bob() || jCurrentTimeMillis - oqVar.fou() > jDgq)) {
                            size--;
                        }
                    }
                    if (i + size >= iSyt) {
                        z2 = false;
                    }
                    list.size();
                    return z2;
                }
                if (i >= iSyt) {
                    z2 = false;
                }
                return z2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.bytedance.sdk.openadsdk.component.csi.oq kq(AdSlot adSlot) {
        if (adSlot == null) {
            return null;
        }
        String codeId = adSlot.getCodeId();
        if (TextUtils.isEmpty(codeId)) {
            return null;
        }
        synchronized (this.fou) {
            try {
                oq(codeId);
                List<com.bytedance.sdk.openadsdk.component.csi.oq> list = this.oq.get(codeId);
                List<String> list2 = this.bob.get(codeId);
                if (list != null && !list.isEmpty()) {
                    boolean zKq = kq(list);
                    if (list.isEmpty()) {
                        list.size();
                        kq(codeId, (String) null);
                        return null;
                    }
                    if (zKq) {
                        kq(codeId, list);
                    }
                    List<com.bytedance.sdk.openadsdk.component.csi.oq> listKq = kq(list, adSlot, list2);
                    if (listKq != null && !listKq.isEmpty()) {
                        Collections.sort(listKq, com.bytedance.sdk.openadsdk.component.csi.oq.kq);
                        com.bytedance.sdk.openadsdk.component.csi.oq oqVar = listKq.get(0);
                        if (com.bytedance.sdk.openadsdk.component.rjo.kq.kq(adSlot) && list2 != null) {
                            if (list2.size() >= list.size()) {
                                return null;
                            }
                            list2.add(oqVar.rhi());
                        }
                        return oqVar;
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void kq(AdSlot adSlot, String str) {
        if (adSlot == null || TextUtils.isEmpty(str)) {
            return;
        }
        boolean z2 = adSlot.getCacheScene() != 0;
        String codeId = adSlot.getCodeId();
        if (TextUtils.isEmpty(codeId) || z2 || !com.bytedance.sdk.openadsdk.component.rjo.kq.kq(adSlot)) {
            return;
        }
        List<String> arrayList = this.bob.get(codeId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
        this.bob.put(codeId, arrayList);
    }

    private boolean kq(List<com.bytedance.sdk.openadsdk.component.csi.oq> list) {
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<com.bytedance.sdk.openadsdk.component.csi.oq> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.openadsdk.component.csi.oq next = it.next();
                if (next != null && jCurrentTimeMillis > next.bob()) {
                    com.bytedance.sdk.openadsdk.component.rhi.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(next.oq());
                    it.remove();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    private boolean kq(List<com.bytedance.sdk.openadsdk.component.csi.oq> list, AdSlot adSlot) {
        if (list != null && !list.isEmpty() && adSlot != null) {
            long jDgq = com.bytedance.sdk.openadsdk.component.rjo.kq.dgq();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<com.bytedance.sdk.openadsdk.component.csi.oq> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.openadsdk.component.csi.oq next = it.next();
                if (next != null && jCurrentTimeMillis - next.fou() > jDgq) {
                    it.remove();
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(next.oq(), list.size(), adSlot.getCacheScene(), true);
                    return true;
                }
            }
        }
        return false;
    }

    private List<com.bytedance.sdk.openadsdk.component.csi.oq> kq(List<com.bytedance.sdk.openadsdk.component.csi.oq> list, AdSlot adSlot, List<String> list2) {
        if (adSlot == null || list == null || list.isEmpty() || list2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.component.csi.oq oqVar : list) {
            if (oqVar != null) {
                if (com.bytedance.sdk.openadsdk.component.rjo.kq.kq(adSlot) && list2.contains(oqVar.rhi())) {
                    adSlot.getCodeId();
                    oqVar.rhi();
                } else {
                    arrayList.add(oqVar);
                }
            }
        }
        return arrayList;
    }

    public void kq(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.fou) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    this.oq.remove(str);
                    bob(str);
                    return;
                }
                List<com.bytedance.sdk.openadsdk.component.csi.oq> list = this.oq.get(str);
                if (list != null && !list.isEmpty()) {
                    Iterator<com.bytedance.sdk.openadsdk.component.csi.oq> it = list.iterator();
                    while (it.hasNext()) {
                        com.bytedance.sdk.openadsdk.component.csi.oq next = it.next();
                        if (next != null && str2.equals(next.rhi())) {
                            list.size();
                            it.remove();
                        }
                    }
                    if (list.isEmpty()) {
                        list.size();
                        this.oq.remove(str);
                        bob(str);
                    } else if (list.size() < com.bytedance.sdk.openadsdk.component.rjo.kq.syt()) {
                        list.size();
                        kq(str, list);
                    }
                    List<String> list2 = this.bob.get(str);
                    if (list2 != null && !list2.isEmpty()) {
                        if (TextUtils.isEmpty(str2)) {
                            this.bob.remove(str);
                        } else {
                            list2.remove(str2);
                            if (list2.isEmpty()) {
                                this.bob.remove(str);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
