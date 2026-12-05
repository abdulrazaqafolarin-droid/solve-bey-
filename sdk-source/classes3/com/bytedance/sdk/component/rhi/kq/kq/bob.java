package com.bytedance.sdk.component.rhi.kq.kq;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.rhi.kq.kq.kq.kq.rjo;
import com.bytedance.sdk.component.rhi.kq.syt;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements fou {
    private com.bytedance.sdk.component.rhi.kq.kq.kq.kq.oq bob;
    private com.bytedance.sdk.component.rhi.kq.kq.kq.kq.rhi csi;
    private com.bytedance.sdk.component.rhi.kq.fou.oq.kq dgq;
    private rjo fou;
    private com.bytedance.sdk.component.rhi.kq.kq.kq.kq.fou kq;
    private com.bytedance.sdk.component.rhi.kq.fou.oq.kq nn;
    private com.bytedance.sdk.component.rhi.kq.kq.kq.kq.kq oq;
    private com.bytedance.sdk.component.rhi.kq.kq.kq.kq.csi rhi;
    private com.bytedance.sdk.component.rhi.kq.fou.oq.kq rjo;
    private com.bytedance.sdk.component.rhi.kq.fou.oq.kq syt;
    private com.bytedance.sdk.component.rhi.kq.fou.oq.kq ubx;
    private com.bytedance.sdk.component.rhi.kq.fou.oq.kq vvw;

    public bob() {
        Context contextRhi = syt.rjo().rhi();
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.kq()) {
            this.rjo = syt.rjo().vvw();
            this.kq = new com.bytedance.sdk.component.rhi.kq.kq.kq.kq.fou(contextRhi, this.rjo);
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.csi()) {
            if (syt.rjo().nn() != null) {
                this.dgq = syt.rjo().nn();
            } else {
                this.dgq = syt.rjo().wki();
            }
            this.bob = new com.bytedance.sdk.component.rhi.kq.kq.kq.kq.oq(contextRhi, this.dgq);
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.oq()) {
            this.syt = syt.rjo().wki();
            this.oq = new com.bytedance.sdk.component.rhi.kq.kq.kq.kq.kq(contextRhi, this.syt);
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.bob()) {
            this.nn = syt.rjo().wki();
            this.fou = new rjo(contextRhi, this.nn);
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.fou()) {
            this.ubx = syt.rjo().suf();
            this.csi = new com.bytedance.sdk.component.rhi.kq.kq.kq.kq.rhi(contextRhi, this.ubx);
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.rhi()) {
            this.vvw = syt.rjo().nze();
            this.rhi = new com.bytedance.sdk.component.rhi.kq.kq.kq.kq.csi(contextRhi, this.vvw);
        }
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public void kq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar, int i) {
        if (kqVar == null) {
            return;
        }
        try {
            kqVar.oq(System.currentTimeMillis());
            if (kqVar.fou() == 0 && kqVar.csi() == 1) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.kq()) {
                    this.kq.kq(kqVar);
                    return;
                }
                return;
            }
            if (kqVar.fou() == 3 && kqVar.csi() == 2) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.csi()) {
                    this.bob.kq(kqVar);
                    return;
                }
                return;
            }
            if (kqVar.fou() == 0 && kqVar.csi() == 2) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.oq()) {
                    this.oq.kq(kqVar);
                    return;
                }
                return;
            }
            if (kqVar.fou() == 1 && kqVar.csi() == 2) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.bob()) {
                    this.fou.kq(kqVar);
                }
            } else if (kqVar.fou() == 1 && kqVar.csi() == 3) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.fou()) {
                    this.csi.kq(kqVar);
                }
            } else if (kqVar.fou() == 2 && kqVar.csi() == 3 && com.bytedance.sdk.component.rhi.kq.oq.kq.rhi()) {
                this.rhi.kq(kqVar);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.wf(), 1);
        }
    }

    public List<com.bytedance.sdk.component.rhi.kq.fou.kq> oq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar, int i) {
        if (kqVar.fou() == 0 && kqVar.csi() == 1 && com.bytedance.sdk.component.rhi.kq.oq.kq.kq()) {
            if (this.rjo.oq() <= i) {
                return null;
            }
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq = this.kq.kq(this.rjo.oq() - i, "_id");
            if (listKq != null && listKq.size() != 0) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.ibd(), 1);
            }
            return listKq;
        }
        if (kqVar.fou() == 3 && kqVar.csi() == 2 && com.bytedance.sdk.component.rhi.kq.oq.kq.csi()) {
            if (this.dgq.oq() > i) {
                return this.bob.kq(this.dgq.oq() - i, "_id");
            }
        } else if (kqVar.fou() == 0 && kqVar.csi() == 2 && com.bytedance.sdk.component.rhi.kq.oq.kq.oq()) {
            if (this.syt.oq() > i) {
                List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq2 = this.oq.kq(this.syt.oq() - i, "_id");
                if (listKq2 != null && listKq2.size() != 0) {
                    com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.rs(), 1);
                }
                return listKq2;
            }
        } else if (kqVar.fou() == 1 && kqVar.csi() == 2 && com.bytedance.sdk.component.rhi.kq.oq.kq.bob()) {
            if (this.nn.oq() > i) {
                List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq3 = this.fou.kq(this.nn.oq() - i, "_id");
                if (listKq3 != null && listKq3.size() != 0) {
                    com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.ha(), 1);
                }
                return listKq3;
            }
        } else if (kqVar.fou() == 1 && kqVar.csi() == 3 && com.bytedance.sdk.component.rhi.kq.oq.kq.fou()) {
            if (this.ubx.oq() > i) {
                List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq4 = this.csi.kq(this.ubx.oq() - i, "_id");
                if (listKq4 != null && listKq4.size() != 0) {
                    com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.fgm(), 1);
                }
                return listKq4;
            }
        } else if (kqVar.fou() == 2 && kqVar.csi() == 3 && com.bytedance.sdk.component.rhi.kq.oq.kq.rhi() && this.vvw.oq() > i) {
            return this.rhi.kq(this.vvw.oq() - i, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public void kq(int i, List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.rhi.kq.fou.kq kqVar = list.get(0);
        if (i == 200 || i == -1) {
            com.bytedance.sdk.component.rhi.kq.oq.kq.kq kqVar2 = com.bytedance.sdk.component.rhi.kq.oq.fou.fou;
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar2.xp(), list.size());
            if (i != 200) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar2.qip(), list.size());
            }
            if (kqVar.fou() == 0 && kqVar.csi() == 1) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.kq()) {
                    this.kq.oq(list);
                    return;
                }
                return;
            }
            if (kqVar.fou() == 3 && kqVar.csi() == 2) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.csi()) {
                    this.bob.oq(list);
                    return;
                }
                return;
            }
            if (kqVar.fou() == 0 && kqVar.csi() == 2) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.oq()) {
                    this.oq.oq(list);
                    return;
                }
                return;
            }
            if (kqVar.fou() == 1 && kqVar.csi() == 2) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.bob()) {
                    this.fou.oq(list);
                }
            } else if (kqVar.fou() == 1 && kqVar.csi() == 3) {
                if (com.bytedance.sdk.component.rhi.kq.oq.kq.fou()) {
                    this.csi.oq(list);
                }
            } else if (kqVar.fou() == 2 && kqVar.csi() == 3 && com.bytedance.sdk.component.rhi.kq.oq.kq.rhi()) {
                this.rhi.oq(list);
            }
        }
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public List<com.bytedance.sdk.component.rhi.kq.fou.kq> kq(int i, int i2, List<String> list) {
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.kq()) {
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq = this.kq.kq("_id");
            if (kq(listKq, list)) {
                listKq.size();
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.uml(), 1);
                return listKq;
            }
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.csi()) {
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq2 = this.bob.kq("_id");
            if (kq(listKq2, list)) {
                listKq2.size();
                return listKq2;
            }
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.oq()) {
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq3 = this.oq.kq("_id");
            if (kq(listKq3, list)) {
                listKq3.size();
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.nb(), 1);
                return listKq3;
            }
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.bob()) {
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listOq = this.fou.oq("_id");
            if (kq(listOq, list)) {
                listOq.size();
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.ou(), 1);
                return listOq;
            }
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.fou()) {
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listOq2 = this.csi.oq("_id");
            if (kq(listOq2, list)) {
                listOq2.size();
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.ebt(), 1);
                return listOq2;
            }
        }
        if (!com.bytedance.sdk.component.rhi.kq.oq.kq.rhi()) {
            return null;
        }
        List<com.bytedance.sdk.component.rhi.kq.fou.kq> listOq3 = this.rhi.oq("_id");
        if (!kq(listOq3, list)) {
            return null;
        }
        listOq3.size();
        return listOq3;
    }

    private boolean kq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.rhi.kq.fou.kq> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.rhi.kq.fou.kq next = it.next();
                    if (next != null) {
                        String strBob = next.bob();
                        if (!TextUtils.isEmpty(strBob) && list2.contains(strBob)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public boolean kq(int i, boolean z2) {
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.csi csiVar;
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.rhi rhiVar;
        rjo rjoVar;
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.kq kqVar;
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.oq oqVar;
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.fou fouVar;
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.kq() && (fouVar = this.kq) != null && fouVar.kq(i)) {
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.suf(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.csi() && (oqVar = this.bob) != null && oqVar.kq(i)) {
            return true;
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.oq() && (kqVar = this.oq) != null && kqVar.kq(i)) {
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.nze(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.rhi.kq.oq.kq.bob() && (rjoVar = this.fou) != null && rjoVar.kq(i)) {
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.mxq(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.rhi.kq.oq.kq.fou() || (rhiVar = this.csi) == null || !rhiVar.kq(i)) {
            return com.bytedance.sdk.component.rhi.kq.oq.kq.rhi() && (csiVar = this.rhi) != null && csiVar.kq(i);
        }
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.sns(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public void kq(int i, long j) {
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.kq(i, j);
        }
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.oq oqVar = this.bob;
        if (oqVar != null) {
            oqVar.kq(i, j);
        }
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.kq(i, j);
        }
        rjo rjoVar = this.fou;
        if (rjoVar != null) {
            rjoVar.kq(i, j);
        }
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.rhi rhiVar = this.csi;
        if (rhiVar != null) {
            rhiVar.kq(i, j);
        }
        com.bytedance.sdk.component.rhi.kq.kq.kq.kq.csi csiVar = this.rhi;
        if (csiVar != null) {
            csiVar.kq(i, j);
        }
    }
}
