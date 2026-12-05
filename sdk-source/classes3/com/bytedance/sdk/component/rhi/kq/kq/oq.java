package com.bytedance.sdk.component.rhi.kq.kq;

import android.text.TextUtils;
import com.bytedance.sdk.component.rhi.kq.syt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends kq {
    private final Queue<String> bob;
    private final fou kq;
    private final bob oq;

    public oq() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.bob = concurrentLinkedQueue;
        this.kq = new rhi(concurrentLinkedQueue);
        this.oq = new bob();
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public synchronized void kq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar, int i) {
        fou fouVar;
        if (i != 5) {
            try {
                if (syt.rjo().mxq().kq(syt.rjo().rhi()) && (fouVar = this.kq) != null && kqVar != null) {
                    fouVar.kq(kqVar, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bob bobVar = this.oq;
        if (bobVar != null && kqVar != null) {
            bobVar.kq(kqVar, i);
        }
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public synchronized void kq(int i, List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
        try {
            Iterator<com.bytedance.sdk.component.rhi.kq.fou.kq> it = list.iterator();
            while (it.hasNext()) {
                this.bob.remove(it.next().bob());
            }
            fou fouVar = this.kq;
            if (fouVar != null) {
                fouVar.kq(i, list);
            }
            bob bobVar = this.oq;
            if (bobVar != null) {
                bobVar.kq(i, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public synchronized List<com.bytedance.sdk.component.rhi.kq.fou.kq> kq(int i, int i2, List<String> list) {
        List list2;
        try {
            List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq = this.kq.kq(i, i2, list);
            if (listKq != null && listKq.size() != 0) {
                listKq.size();
                if (i == 1 || i == 2) {
                    list2 = listKq;
                    List<com.bytedance.sdk.component.rhi.kq.fou.kq> listOq = this.oq.oq((com.bytedance.sdk.component.rhi.kq.fou.kq) listKq.get(0), listKq.size());
                    list2 = listKq;
                    if (listOq != null && listOq.size() != 0) {
                        list2 = listKq;
                        listOq.size();
                        HashMap map = new HashMap();
                        for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar : listOq) {
                            map.put(kqVar.bob(), kqVar);
                        }
                        ArrayList arrayList = new ArrayList(this.bob);
                        for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar2 : listOq) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (TextUtils.equals(kqVar2.bob(), (String) it.next())) {
                                    map.remove(kqVar2.bob());
                                    break;
                                }
                            }
                        }
                        for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar3 : listKq) {
                            map.put(kqVar3.bob(), kqVar3);
                        }
                        listKq.clear();
                        Iterator it2 = map.keySet().iterator();
                        while (it2.hasNext()) {
                            listKq.add(map.get((String) it2.next()));
                        }
                        listOq.clear();
                        list2 = listKq;
                    }
                }
            } else {
                ArrayList<String> arrayList2 = new ArrayList(this.bob);
                if (list != null && !list.isEmpty()) {
                    arrayList2.addAll(list);
                }
                List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq2 = this.oq.kq(i, i2, arrayList2);
                if (listKq2 != null && listKq2.size() != 0) {
                    HashMap map2 = new HashMap();
                    for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar4 : listKq2) {
                        map2.put(kqVar4.bob(), kqVar4);
                    }
                    arrayList2.size();
                    if (arrayList2.size() != 0) {
                        for (String str : arrayList2) {
                            if (map2.get(str) != null) {
                                map2.remove(str);
                            }
                        }
                    }
                    listKq2.clear();
                    Iterator it3 = map2.keySet().iterator();
                    while (it3.hasNext()) {
                        listKq2.add(map2.get((String) it3.next()));
                    }
                }
                list2 = listKq2;
            }
            if (list2 != null && !list2.isEmpty()) {
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    this.bob.offer(((com.bytedance.sdk.component.rhi.kq.fou.kq) it4.next()).bob());
                }
                return list2;
            }
            return new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public synchronized boolean kq(int i, boolean z2) {
        if (this.kq.kq(i, z2)) {
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.zfx(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.oq.kq(i, z2)) {
            return false;
        }
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.ktb(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.rhi.kq.kq.fou
    public void kq(int i, long j) {
        this.oq.kq(i, j);
        this.kq.kq(i, j);
    }
}
