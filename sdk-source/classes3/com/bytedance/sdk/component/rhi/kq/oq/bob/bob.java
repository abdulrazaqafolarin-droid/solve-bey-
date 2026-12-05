package com.bytedance.sdk.component.rhi.kq.oq.bob;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.rhi.kq.csi;
import com.bytedance.sdk.component.rhi.kq.kq.fou;
import com.bytedance.sdk.component.rhi.kq.syt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends HandlerThread implements Handler.Callback {
    private static int gm = 200;
    private static int sns = 10;
    private final Object bob;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.rhi.kq.fou.kq> csi;
    private final AtomicInteger dgq;
    private final int fax;
    private com.bytedance.sdk.component.rhi.kq.oq.bob fou;
    private final int jhe;
    protected fou kq;
    private final int mq;
    private final AtomicInteger mxq;
    private final long nn;
    private final AtomicInteger nze;
    private volatile boolean oq;
    private volatile int rhi;
    private volatile long rjo;
    private final List<com.bytedance.sdk.component.rhi.kq.fou.kq> suf;
    private volatile long syt;
    private final long ubx;
    private final AtomicInteger vvw;
    private long wcx;
    private volatile Handler wki;

    public bob(PriorityBlockingQueue<com.bytedance.sdk.component.rhi.kq.fou.kq> priorityBlockingQueue) {
        super("csj_log");
        this.oq = true;
        this.bob = new Object();
        this.rjo = 0L;
        this.syt = 0L;
        this.dgq = new AtomicInteger(0);
        this.nn = 5000L;
        this.ubx = 5000000000L;
        this.vvw = new AtomicInteger(0);
        this.suf = new ArrayList();
        this.nze = new AtomicInteger(0);
        this.mxq = new AtomicInteger(0);
        this.wcx = 60000L;
        this.fax = 1;
        this.mq = 2;
        this.jhe = 3;
        this.csi = priorityBlockingQueue;
        this.kq = new com.bytedance.sdk.component.rhi.kq.kq.oq();
        if (com.bytedance.sdk.component.rhi.kq.oq.oq()) {
            return;
        }
        long jSuf = syt.rjo().mxq().suf();
        if (jSuf > 0) {
            this.wcx = jSuf;
        }
    }

    private void bob() {
        fou();
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.nz(), 1);
        bob(1);
    }

    private void csi() {
        while (kq()) {
            try {
                com.bytedance.sdk.component.rhi.kq.oq.kq.kq kqVar = com.bytedance.sdk.component.rhi.kq.oq.fou.fou;
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.syt(), 1);
                com.bytedance.sdk.component.rhi.kq.fou.kq kqVarPoll = this.csi.poll(this.wcx, TimeUnit.MILLISECONDS);
                int size = this.csi.size();
                if (kqVarPoll instanceof com.bytedance.sdk.component.rhi.kq.fou.oq) {
                    kq(kqVarPoll, size);
                } else if (kqVarPoll == null) {
                    int iIncrementAndGet = this.dgq.incrementAndGet();
                    com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.wbn(), 1);
                    if (fou(iIncrementAndGet)) {
                        rhi();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        this.rhi = 1;
                        oq((com.bytedance.sdk.component.rhi.kq.fou.kq) null);
                    }
                } else {
                    kq(kqVarPoll);
                    oq(kqVarPoll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.wol(), 1);
            }
        }
    }

    private void dgq() {
        try {
            if (this.csi.size() == 0 && this.wki.hasMessages(11) && kq()) {
                kq(false);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void fou() {
        if (!isAlive()) {
            com.bytedance.sdk.component.rhi.kq.oq.fou.kq.fou();
        } else {
            if (kq()) {
                return;
            }
            bob(6);
        }
    }

    private void nn() {
        if (this.wki.hasMessages(11)) {
            dgq();
        } else {
            csi(1);
        }
        com.bytedance.sdk.component.rhi.kq.oq.kq.kq kqVar = com.bytedance.sdk.component.rhi.kq.oq.fou.fou;
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.oq(), 1);
        if (this.rhi != 2) {
            return;
        }
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.rjo(), 1);
        synchronized (this.bob) {
            try {
                try {
                    long jNanoTime = System.nanoTime();
                    this.bob.wait(5000L);
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    com.bytedance.sdk.component.rhi.kq.oq.fou fouVar = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
                    if (!fouVar.oq) {
                        boolean z2 = fouVar.bob;
                    }
                    if (jNanoTime2 < 5000000000L && 5000000000L - jNanoTime2 >= 50000000) {
                        if (!fouVar.oq && !fouVar.bob) {
                            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.yyl(), 1);
                            bob(2);
                            return;
                        }
                        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.ubx(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.nn(), 1);
                } catch (InterruptedException e) {
                    e.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void rhi() {
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.jhe(), 1);
        kq(false);
        com.bytedance.sdk.component.rhi.kq.oq.fou.kq.bob();
    }

    private void rjo() {
        if (this.csi.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                com.bytedance.sdk.component.rhi.kq.fou.kq kqVarPoll = this.csi.poll();
                if (!(kqVarPoll instanceof com.bytedance.sdk.component.rhi.kq.fou.oq) && kqVarPoll != null) {
                    kq(kqVarPoll);
                }
            }
        }
    }

    private boolean syt() {
        if (com.bytedance.sdk.component.rhi.kq.oq.fou.kq.oq) {
            return this.rhi == 4 || this.rhi == 7 || this.rhi == 6 || this.rhi == 5 || this.rhi == 2;
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i == 1) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.dgq(), 1);
                oq();
                kq(true);
                csi();
            } else {
                if (i != 2 && i != 3) {
                    if (i == 11) {
                        ArrayList arrayList = new ArrayList(this.suf);
                        this.suf.clear();
                        kq((List<com.bytedance.sdk.component.rhi.kq.fou.kq>) arrayList, false, "timeout_dispatch");
                        nn();
                    }
                    return true;
                }
                bob();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.wki = new Handler(getLooper(), this);
        com.bytedance.sdk.component.rhi.kq.oq.fou.kq.kq(this.wki);
        this.wki.sendEmptyMessage(1);
    }

    public static void oq(int i) {
        gm = i;
    }

    private void oq() {
        long jSns = syt.rjo().sns();
        if (jSns <= 0) {
            return;
        }
        this.kq.kq(Integer.MAX_VALUE, jSns);
    }

    public static void kq(int i) {
        sns = i;
    }

    public void bob(int i) {
        try {
            boolean zKq = kq(i, com.bytedance.sdk.component.rhi.kq.oq.fou.kq.oq);
            if (i == 6 || zKq) {
                com.bytedance.sdk.component.rhi.kq.fou.oq oqVar = new com.bytedance.sdk.component.rhi.kq.fou.oq();
                oqVar.oq(i);
                this.csi.add(oqVar);
                csi(3);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean fou(int i) {
        if (i < 4 || this.vvw.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.rhi.kq.oq.fou fouVar = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
        return (fouVar.oq || fouVar.bob) ? false : true;
    }

    private void oq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar) {
        List<com.bytedance.sdk.component.rhi.kq.fou.kq> listKq;
        if (com.bytedance.sdk.component.rhi.kq.bob.kq.oq() && syt.rjo().kq()) {
            return;
        }
        int i = 0;
        if (syt()) {
            com.bytedance.sdk.component.rhi.kq.bob.kq.kq(this.rhi);
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.vvw(), 1);
            if (this.csi.size() != 0) {
                return;
            }
            if (!this.wki.hasMessages(2)) {
                com.bytedance.sdk.component.rhi.kq.oq.fou.kq.oq = false;
                this.syt = 0L;
                this.rjo = 0L;
                this.nze.set(0);
                this.mxq.set(0);
            } else {
                kq(false);
                return;
            }
        }
        do {
            boolean zKq = kq(this.rhi, com.bytedance.sdk.component.rhi.kq.oq.fou.kq.oq);
            com.bytedance.sdk.component.rhi.kq.bob.kq.kq(zKq, this.rhi, kqVar);
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.wki(), 1);
            if (zKq && (listKq = this.kq.kq(this.rhi, -1, null)) != null) {
                listKq.size();
                kq(listKq);
            } else {
                dgq();
            }
            i++;
            if (!zKq) {
                return;
            }
        } while (i <= 6);
    }

    public void kq(boolean z2) {
        this.oq = z2;
    }

    public boolean kq() {
        return this.oq;
    }

    public boolean kq(int i, boolean z2) {
        csi csiVarMxq = syt.rjo().mxq();
        if (csiVarMxq == null || !csiVarMxq.kq(syt.rjo().rhi())) {
            return false;
        }
        return this.kq.kq(i, z2);
    }

    public void kq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar, boolean z2) {
        if (kqVar == null) {
            return;
        }
        kqVar.fou();
        if (z2) {
            if (this.wki != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(kqVar);
                kq((List<com.bytedance.sdk.component.rhi.kq.fou.kq>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.csi.add(kqVar);
        csi(2);
    }

    private void csi(int i) {
        if (!kq()) {
            if (this.wki == null) {
                return;
            }
            com.bytedance.sdk.component.rhi.kq.oq.kq.kq kqVar = com.bytedance.sdk.component.rhi.kq.oq.fou.fou;
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.bob(), 1);
            if (this.wki.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.rhi(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.fou(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(kqVar.csi(), 1);
            }
            this.wki.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.kq(), 1);
    }

    private void kq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar, int i) {
        this.dgq.set(0);
        if (i == 0) {
            this.rhi = ((com.bytedance.sdk.component.rhi.kq.fou.oq) kqVar).ubx();
            if (this.rhi != 6) {
                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.tvh(), 1);
                oq(kqVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.rhi.kq.fou.oq oqVar = (com.bytedance.sdk.component.rhi.kq.fou.oq) kqVar;
        if (oqVar.ubx() == 1) {
            this.rhi = 1;
            oq(kqVar);
        } else if (oqVar.ubx() == 2) {
            rjo();
            this.rhi = 2;
            oq(kqVar);
        }
    }

    private void oq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
        this.suf.addAll(list);
        this.suf.size();
        csi csiVarMxq = syt.rjo().mxq();
        if (csiVarMxq != null && csiVarMxq.vvw() != null) {
            sns = csiVarMxq.vvw().oq();
        }
        if (this.suf.size() >= sns) {
            if (this.wki.hasMessages(11)) {
                this.wki.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.suf);
            this.suf.clear();
            kq((List<com.bytedance.sdk.component.rhi.kq.fou.kq>) arrayList, false, "max_size_dispatch");
            nn();
            return;
        }
        if (this.csi.size() == 0) {
            kq(false);
            if (this.wki.hasMessages(11)) {
                this.wki.removeMessages(11);
            }
            if (this.wki.hasMessages(1)) {
                this.wki.removeMessages(1);
            }
            long jKq = gm;
            if (csiVarMxq != null && csiVarMxq.vvw() != null) {
                jKq = csiVarMxq.vvw().kq();
            }
            this.wki.sendEmptyMessageDelayed(11, jKq);
            return;
        }
        this.suf.size();
    }

    private void kq(com.bytedance.sdk.component.rhi.kq.fou.kq kqVar) {
        this.dgq.set(0);
        com.bytedance.sdk.component.rhi.kq.oq.fou fouVar = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
        if (fouVar.oq) {
            this.rhi = 5;
        } else if (fouVar.bob) {
            this.rhi = 7;
        } else {
            this.rhi = 4;
        }
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.ye(), 1);
        this.kq.kq(kqVar, this.rhi);
        com.bytedance.sdk.component.rhi.kq.bob.kq.rjo(kqVar);
    }

    private void kq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, String str) {
        kq(str);
        kq(list, false, str);
        nn();
    }

    private void kq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.rhi.kq.bob.kq.kq(list, this.csi.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.rhi.kq.bob.kq.bob()) {
                com.bytedance.sdk.component.rhi.kq.fou.kq kqVar = list.get(0);
                if (kqVar != null) {
                    if (kqVar.csi() == 1) {
                        kq(list, "highPriority");
                        return;
                    }
                    if (kqVar.fou() == 0 && kqVar.csi() == 2) {
                        if (kqVar.oq() == 3) {
                            kq(list, "version_v3");
                            return;
                        } else {
                            oq(list);
                            return;
                        }
                    }
                    if (kqVar.fou() == 1) {
                        kq(list, "stats");
                        return;
                    } else if (kqVar.fou() == 3) {
                        kq(list, "adType_v3");
                        return;
                    } else {
                        if (kqVar.fou() == 2) {
                            kq(list, "other");
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            kq(list, "batchRead");
            return;
        }
        dgq();
    }

    private void oq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, final boolean z2, final long j) {
        this.vvw.incrementAndGet();
        com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.uaj(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<com.bytedance.sdk.component.rhi.kq.fou.kq> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.rhi.kq.fou.kq next = it.next();
                int iNn = next == null ? 0 : next.nn();
                if (map.get(Integer.valueOf(iNn)) == null) {
                    map.put(Integer.valueOf(iNn), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iNn))).add(next);
            }
            for (Integer num : map.keySet()) {
                if (num.intValue() != 0 && syt.rjo().bob() != null && syt.rjo().bob().get(num) != null) {
                    syt.rjo().bob().get(num).kq(list, new com.bytedance.sdk.component.rhi.kq.oq.oq() { // from class: com.bytedance.sdk.component.rhi.kq.oq.bob.bob.3
                        @Override // com.bytedance.sdk.component.rhi.kq.oq.oq
                        public void kq(List<kq> list2) {
                            try {
                                bob.this.vvw.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    kq kqVar = list2.get(i);
                                    if (kqVar != null) {
                                        bob.this.kq(z2, kqVar.kq(), kqVar.oq(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    this.fou.kq(list, new com.bytedance.sdk.component.rhi.kq.oq.oq() { // from class: com.bytedance.sdk.component.rhi.kq.oq.bob.bob.2
                        @Override // com.bytedance.sdk.component.rhi.kq.oq.oq
                        public void kq(List<kq> list2) {
                            try {
                                bob.this.vvw.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    kq kqVar = list2.get(i);
                                    if (kqVar != null) {
                                        bob.this.kq(z2, kqVar.kq(), kqVar.oq(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            e.getMessage();
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.wol(), 1);
            this.vvw.decrementAndGet();
        }
    }

    private void kq(String str) {
        if (this.wki.hasMessages(11)) {
            this.wki.removeMessages(11);
        }
        if (this.suf.size() != 0) {
            ArrayList arrayList = new ArrayList(this.suf);
            this.suf.clear();
            kq((List<com.bytedance.sdk.component.rhi.kq.fou.kq>) arrayList, false, "before_".concat(String.valueOf(str)));
            nn();
            arrayList.size();
        }
    }

    private void kq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, boolean z2, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.rhi.kq.bob.kq.kq(list, this.rhi, str);
        com.bytedance.sdk.component.rhi.kq.oq.bob bobVarSyt = syt.rjo().syt();
        this.fou = bobVarSyt;
        if (bobVarSyt != null) {
            oq(list, z2, jCurrentTimeMillis);
        } else {
            kq(list, z2, jCurrentTimeMillis);
        }
    }

    private void kq(final List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, final boolean z2, final long j) {
        csi csiVarMxq = syt.rjo().mxq();
        if (csiVarMxq != null) {
            Executor executorCsi = csiVarMxq.csi();
            if (list.get(0).csi() == 1) {
                executorCsi = csiVarMxq.fou();
            }
            if (executorCsi == null) {
                return;
            }
            this.vvw.incrementAndGet();
            executorCsi.execute(new com.bytedance.sdk.component.rhi.kq.csi.csi("csj_log_upload") { // from class: com.bytedance.sdk.component.rhi.kq.oq.bob.bob.1
                @Override // java.lang.Runnable
                public void run() {
                    bob bobVar = bob.this;
                    bobVar.kq((List<com.bytedance.sdk.component.rhi.kq.fou.kq>) list, z2, j, bobVar.rhi);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, boolean z2, long j, int i) {
        oq oqVarKq;
        try {
            com.bytedance.sdk.component.rhi.kq.fou.kq kqVar = list.get(0);
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.uaj(), 1);
            if (kqVar.fou() == 0) {
                oqVarKq = syt.csi().kq(list);
                kq(oqVarKq, list);
                if (oqVarKq != null) {
                    com.bytedance.sdk.component.rhi.kq.bob.kq.kq(list, oqVarKq.fou);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<com.bytedance.sdk.component.rhi.kq.fou.kq> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().rjo());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    e.getMessage();
                }
                oqVarKq = syt.csi().kq(jSONObject);
            }
            oq oqVar = oqVarKq;
            this.vvw.decrementAndGet();
            kq(z2, oqVar, list, j);
        } catch (Throwable th) {
            th.getMessage();
            com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.wol(), 1);
            this.vvw.decrementAndGet();
        }
    }

    private void kq(oq oqVar, List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
        if (oqVar == null || !oqVar.kq) {
            return;
        }
        List<Object> listKq = com.bytedance.sdk.component.rhi.kq.oq.kq();
        if (list == null || listKq == null || listKq.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.rhi.kq.fou.kq kqVar : list) {
            if (kqVar.csi() == 1) {
                com.bytedance.sdk.component.rhi.kq.bob.kq.kq(kqVar);
                com.bytedance.sdk.component.rhi.kq.bob.kq.csi(kqVar);
                Iterator<Object> it = listKq.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2, oq oqVar, List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, long j) {
        if (z2 || oqVar == null) {
            return;
        }
        int i = oqVar.oq;
        int i2 = -2;
        if (oqVar.csi) {
            i = -1;
        } else if (i < 0) {
            i = -2;
        }
        if (i == 510 || i == 511) {
            i = -2;
        }
        if (oqVar.kq || ((i < 500 || i >= 509) && i <= 513)) {
            i2 = i;
        }
        if (list != null) {
            list.size();
            this.vvw.get();
        }
        kq(i2, list, j);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008d A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd A[Catch: all -> 0x0040, DONT_GENERATE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0040, DONT_GENERATE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    private void kq(int i, List<com.bytedance.sdk.component.rhi.kq.fou.kq> list, long j) {
        com.bytedance.sdk.component.rhi.kq.oq.fou fouVar;
        synchronized (this.bob) {
            if (list != null) {
                try {
                    if (this.wki != null) {
                        com.bytedance.sdk.component.rhi.kq.bob.kq.kq(i, list, j);
                        this.kq.kq(i, list);
                        syt.rjo().mxq();
                        if (i == -2) {
                            com.bytedance.sdk.component.rhi.kq.oq.fou fouVar2 = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
                            fouVar2.oq = false;
                            fouVar2.bob = true;
                            if (this.wki.hasMessages(3)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.syt < 15000) {
                                return;
                            }
                            this.syt = System.currentTimeMillis();
                            if (this.wki.hasMessages(2)) {
                                this.wki.removeMessages(2);
                            }
                            kq(3, 15000L);
                        } else if (i == -1) {
                            fouVar = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
                            if (!fouVar.oq || fouVar.bob) {
                                fouVar.oq = false;
                                fouVar.bob = false;
                                if (this.wki.hasMessages(2)) {
                                    this.wki.removeMessages(2);
                                }
                                if (this.wki.hasMessages(3)) {
                                    this.wki.removeMessages(3);
                                }
                                this.syt = 0L;
                                this.rjo = 0L;
                                this.nze.set(0);
                                this.mxq.set(0);
                                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.bss(), 1);
                                bob(2);
                            }
                        } else if (i == 0) {
                            com.bytedance.sdk.component.rhi.kq.oq.fou fouVar3 = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
                            fouVar3.oq = false;
                            fouVar3.bob = true;
                            if (this.wki.hasMessages(3)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.syt < 15000) {
                                return;
                            }
                            this.syt = System.currentTimeMillis();
                            if (this.wki.hasMessages(2)) {
                                this.wki.removeMessages(2);
                            }
                            kq(3, 15000L);
                        } else if (i == 200) {
                            fouVar = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
                            if (!fouVar.oq) {
                                fouVar.oq = false;
                                fouVar.bob = false;
                                if (this.wki.hasMessages(2)) {
                                    this.wki.removeMessages(2);
                                }
                                if (this.wki.hasMessages(3)) {
                                    this.wki.removeMessages(3);
                                }
                                this.syt = 0L;
                                this.rjo = 0L;
                                this.nze.set(0);
                                this.mxq.set(0);
                                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.bss(), 1);
                                bob(2);
                            } else {
                                fouVar.oq = false;
                                fouVar.bob = false;
                                if (this.wki.hasMessages(2)) {
                                    this.wki.removeMessages(2);
                                }
                                if (this.wki.hasMessages(3)) {
                                    this.wki.removeMessages(3);
                                }
                                this.syt = 0L;
                                this.rjo = 0L;
                                this.nze.set(0);
                                this.mxq.set(0);
                                com.bytedance.sdk.component.rhi.kq.bob.oq.kq(com.bytedance.sdk.component.rhi.kq.oq.fou.fou.bss(), 1);
                                bob(2);
                            }
                        } else if (i == 509) {
                            com.bytedance.sdk.component.rhi.kq.oq.fou fouVar4 = com.bytedance.sdk.component.rhi.kq.oq.fou.kq;
                            fouVar4.oq = true;
                            fouVar4.bob = false;
                            if (this.wki.hasMessages(2)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.rjo < 30000) {
                                return;
                            }
                            this.rjo = System.currentTimeMillis();
                            if (this.wki.hasMessages(3)) {
                                this.wki.removeMessages(3);
                            }
                            kq(2, 30000L);
                        }
                        if (this.rhi == 2) {
                            this.bob.notify();
                        }
                        this.csi.size();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void kq(int i, long j) {
        if (this.wki == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        if (i == 2) {
            this.wki.sendMessageDelayed(messageObtain, ((long) (((this.nze.incrementAndGet() - 1) % 4) + 1)) * j);
        } else if (i == 3) {
            this.wki.sendMessageDelayed(messageObtain, ((long) (((this.mxq.incrementAndGet() - 1) % 4) + 1)) * j);
        }
    }
}
