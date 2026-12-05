package com.bytedance.sdk.openadsdk.fou.kq;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo implements com.bytedance.sdk.component.rhi.kq.oq.bob {
    public jhe<com.bytedance.sdk.openadsdk.fou.kq> kq;
    private final kq oq = kq.kq();

    private boolean bob(List<com.bytedance.sdk.openadsdk.fou.kq> list) {
        JSONObject jSONObjectBob;
        if (list == null || list.size() == 0 || (jSONObjectBob = list.get(0).bob()) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObjectBob.optString("app_log_url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.rhi.kq.fou.kq>> fou(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
        HashMap<String, List<com.bytedance.sdk.component.rhi.kq.fou.kq>> map = new HashMap<>();
        new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.component.rhi.kq.fou.kq kqVar = list.get(i);
            JSONObject jSONObjectRjo = kqVar.rjo();
            if (jSONObjectRjo != null) {
                String strOptString = jSONObjectRjo.optString("app_log_url");
                List<com.bytedance.sdk.component.rhi.kq.fou.kq> arrayList = map.get(strOptString);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strOptString, arrayList);
                }
                arrayList.add(kqVar);
            }
        }
        return map;
    }

    public com.bytedance.sdk.openadsdk.fou.csi oq(List<com.bytedance.sdk.openadsdk.mxq.bob.fou.kq> list) {
        if (this.kq == null) {
            this.kq = sns.bob();
        }
        if (list != null && list.size() != 0 && com.bytedance.sdk.openadsdk.core.settings.rjo.kq()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<com.bytedance.sdk.openadsdk.mxq.bob.fou.kq> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().oq);
                }
                jSONObject.put("stats_list", jSONArray);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis / 1000;
                jSONObject.put("ts", j);
                jSONObject.put("ts_ms", jCurrentTimeMillis);
                String strFou = com.bytedance.sdk.openadsdk.core.dgq.oq().fou();
                if (strFou == null) {
                    strFou = "";
                }
                StringBuilder sb = new StringBuilder(ebt.kq());
                sb.append("-");
                sb.append(jCurrentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.csi.kq(strFou + j + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.csi.kq(sb.toString()));
                return this.kq.oq(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.oq.bob
    public void kq(final List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, @Nullable final com.bytedance.sdk.component.rhi.kq.oq.oq oqVar) {
        com.bytedance.sdk.component.rhi.kq.fou.kq kqVar;
        if (list == null || list.isEmpty() || !sns.fou().ysx() || (kqVar = list.get(0)) == null) {
            return;
        }
        byte bFou = kqVar.fou();
        final ArrayList arrayList = new ArrayList();
        if (bFou == 0) {
            com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.1
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar2 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar2.oq("applog");
                    return kqVar2;
                }
            });
            nz.kq(new com.bytedance.sdk.component.syt.bob.oq(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = rjo.this.fou(list).entrySet().iterator();
                    } catch (Throwable th) {
                        fax.bob("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    if (it == null) {
                        com.bytedance.sdk.component.rhi.kq.oq.oq oqVar2 = oqVar;
                        if (oqVar2 != null) {
                            oqVar2.kq(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it.hasNext()) {
                        try {
                            List<com.bytedance.sdk.component.rhi.kq.fou.kq> list2 = (List) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.fou.kq(kqVar2.bob(), kqVar2.rjo()));
                            }
                            com.bytedance.sdk.openadsdk.fou.csi csiVarKq = rjo.this.kq(arrayList2);
                            if (oqVar != null && csiVarKq != null) {
                                boolean z2 = csiVarKq.fou;
                                if (rjo.this.kq(arrayList2, csiVarKq)) {
                                    z2 = true;
                                }
                                arrayList.add(new com.bytedance.sdk.component.rhi.kq.oq.bob.kq(new com.bytedance.sdk.component.rhi.kq.oq.bob.oq(csiVarKq.kq, csiVarKq.oq, csiVarKq.bob, z2, ""), list2));
                                if (csiVarKq.oq == 200) {
                                    com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.2.1
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar3.oq("applog");
                                            return kqVar3;
                                        }
                                    });
                                } else if (z2) {
                                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.2.2
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar3.oq("applog");
                                            return kqVar3;
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.2.3
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar3.oq("applog");
                                            return kqVar3;
                                        }
                                    });
                                }
                            }
                            if (oqVar != null && csiVarKq == null) {
                                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.2.4
                                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                        kqVar3.oq("applog");
                                        return kqVar3;
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            fax.bob("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.rhi.kq.oq.oq oqVar3 = oqVar;
                    if (oqVar3 != null) {
                        oqVar3.kq(arrayList);
                    }
                }
            });
            return;
        }
        if (bFou == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar2 : list) {
                arrayList2.add(new com.bytedance.sdk.openadsdk.mxq.bob.fou.kq(kqVar2.bob(), kqVar2.rjo()));
            }
            if (arrayList2.size() > 0) {
                com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.3
                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                        kqVar3.oq("stats");
                        return kqVar3;
                    }
                });
                nz.kq(new com.bytedance.sdk.component.syt.bob.oq(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.fou.csi csiVarOq = rjo.this.oq(arrayList2);
                        if (oqVar != null && csiVarOq != null) {
                            arrayList.add(new com.bytedance.sdk.component.rhi.kq.oq.bob.kq(new com.bytedance.sdk.component.rhi.kq.oq.bob.oq(csiVarOq.kq, csiVarOq.oq, csiVarOq.bob, csiVarOq.fou, ""), list));
                            oqVar.kq(arrayList);
                            if (csiVarOq.oq == 200) {
                                com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.4.1
                                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                        kqVar3.oq("stats");
                                        return kqVar3;
                                    }
                                });
                            } else if (csiVarOq.fou) {
                                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.4.2
                                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                        kqVar3.oq("stats");
                                        return kqVar3;
                                    }
                                });
                            } else {
                                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.4.3
                                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                        kqVar3.oq("stats");
                                        return kqVar3;
                                    }
                                });
                            }
                        }
                        if (oqVar == null || csiVarOq != null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.fou.kq.rjo.4.4
                            @Override // com.bytedance.sdk.openadsdk.wcx.fou
                            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                kqVar3.oq("stats");
                                return kqVar3;
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(List<com.bytedance.sdk.openadsdk.fou.kq> list, com.bytedance.sdk.openadsdk.fou.csi csiVar) {
        int i;
        return !bob(list) && (i = csiVar.oq) >= 400 && i < 500;
    }

    public com.bytedance.sdk.openadsdk.fou.csi kq(List<com.bytedance.sdk.openadsdk.fou.kq> list) {
        if (this.kq == null) {
            this.kq = sns.bob();
        }
        if (this.kq == null) {
            return null;
        }
        return this.kq.kq(this.oq.kq(this.oq.kq(list, false), System.currentTimeMillis(), this.oq.oq(), true), this.oq.kq(list), true);
    }
}
