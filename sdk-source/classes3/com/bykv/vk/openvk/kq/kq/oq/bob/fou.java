package com.bykv.vk.openvk.kq.kq.oq.bob;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rs;
import com.facebook.appevents.AppEventsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou implements com.bykv.vk.openvk.kq.kq.kq.kq, bob.InterfaceC0007bob, bob.csi, bob.fou, bob.kq, bob.oq, bob.rhi, bob.rjo, rs.kq {
    private static final SparseIntArray kq = new SparseIntArray();
    private SurfaceTexture csi;
    private boolean ibd;
    private rs mxq;
    private ArrayList<Runnable> nb;
    private SurfaceHolder rhi;
    private volatile boolean tvh;
    private boolean uml;
    private boolean vvw;
    private boolean wee;
    private boolean wki;
    private volatile boolean xn;
    private final boolean oq = false;
    private final List<WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq>> bob = new CopyOnWriteArrayList();
    private final kq fou = new kq();
    private int rjo = 0;
    private int syt = 3;
    private boolean dgq = false;
    private volatile bob nn = null;
    private boolean ubx = false;
    private volatile int suf = 201;
    private long nze = -1;
    private boolean sns = false;
    private long wcx = 0;
    private long gm = Long.MIN_VALUE;
    private long fax = 0;
    private long mq = 0;
    private long jhe = 0;
    private int ou = 0;
    private String ebt = AppEventsConstants.EVENT_PARAM_VALUE_NO;
    private com.bykv.vk.openvk.kq.kq.kq.bob.bob rs = null;
    private boolean ha = false;
    private CountDownLatch fgm = new CountDownLatch(1);
    private volatile int zfx = 200;
    private AtomicBoolean ktb = new AtomicBoolean(false);
    private Surface wf = null;
    private long nz = 0;
    private long yyl = 0;
    private boolean wol = false;
    private final Runnable bss = new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.1
        @Override // java.lang.Runnable
        public void run() {
            if (fou.this.nn == null) {
                return;
            }
            long jWcx = fou.this.wcx();
            if (jWcx > 0 && fou.this.rhi() && fou.this.gm != Long.MIN_VALUE) {
                try {
                    if (fou.this.gm == jWcx) {
                        if (!fou.this.sns && fou.this.fax >= 400) {
                            fou.this.oq(701, 800);
                            fou.this.sns = true;
                        }
                        fou.this.fax += (long) fou.this.zfx;
                    } else {
                        if (fou.this.sns) {
                            fou.this.wcx += fou.this.fax;
                            fou.this.oq(702, 800);
                            long unused = fou.this.wcx;
                            int unused2 = fou.this.rjo;
                        }
                        fou.this.fax = 0L;
                        fou.this.sns = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (fou.this.sns() > 0) {
                if (fou.this.gm != jWcx) {
                    if (com.bykv.vk.openvk.kq.kq.kq.bob.csi()) {
                        long unused3 = fou.this.gm;
                    }
                    fou fouVar = fou.this;
                    fouVar.kq(jWcx, fouVar.sns());
                }
                fou.this.gm = jWcx;
            }
            if (fou.this.oq()) {
                fou fouVar2 = fou.this;
                fouVar2.kq(fouVar2.sns(), fou.this.sns());
            } else if (fou.this.mxq != null) {
                fou.this.mxq.postDelayed(this, fou.this.zfx);
            }
        }
    };

    public class kq implements Runnable {
        public long a;
        public boolean b;

        public kq() {
        }

        public void a(long j) {
            this.a = j;
        }

        public void b(boolean z2) {
            this.b = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fou.this.nn != null) {
                try {
                    if (!this.b) {
                        long jNn = fou.this.nn.nn();
                        fou.this.nze = Math.max(this.a, jNn);
                    }
                    long unused = fou.this.nze;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (fou.this.mxq != null) {
                fou.this.mxq.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    public fou() {
        kq("SSMediaPlayerWrapper");
    }

    private void ebt() {
        SparseIntArray sparseIntArray = kq;
        sparseIntArray.put(this.ou, sparseIntArray.get(this.ou) + 1);
    }

    private void fgm() {
        ArrayList<Runnable> arrayList = this.nb;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ha();
    }

    private void ha() {
        if (this.vvw) {
            return;
        }
        this.vvw = true;
        Iterator it = new ArrayList(this.nb).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.nb.clear();
        this.vvw = false;
    }

    private void ibd() {
        this.tvh = true;
        this.dgq = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.jhe;
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().kq(this, jElapsedRealtime);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jhe() {
        rs rsVar = this.mxq;
        if (rsVar != null) {
            rsVar.post(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.10
                @Override // java.lang.Runnable
                public void run() {
                    if (fou.this.nn == null) {
                        try {
                            fou.this.nn = new oq();
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        if (fou.this.nn == null) {
                            return;
                        }
                        bob unused = fou.this.nn;
                        fou.this.ebt = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                        fou.this.nn.kq((bob.csi) fou.this);
                        fou.this.nn.kq((bob.oq) fou.this);
                        fou.this.nn.kq((bob.InterfaceC0007bob) fou.this);
                        fou.this.nn.kq((bob.kq) fou.this);
                        fou.this.nn.kq((bob.rhi) fou.this);
                        fou.this.nn.kq((bob.fou) fou.this);
                        fou.this.nn.kq((bob.rjo) fou.this);
                        try {
                            fou.this.nn.bob(false);
                        } catch (Throwable unused2) {
                        }
                        fou.this.ubx = false;
                    }
                }
            });
        }
    }

    private boolean kq(int i, int i2) {
        boolean z2 = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z2;
    }

    private void mq() {
        this.wcx = 0L;
        this.rjo = 0;
        this.fax = 0L;
        this.sns = false;
        this.gm = Long.MIN_VALUE;
    }

    private void nb() {
        if (this.nn == null) {
            return;
        }
        try {
            this.nn.wki();
        } catch (Throwable unused) {
        }
        this.nn.kq((bob.oq) null);
        this.nn.kq((bob.rjo) null);
        this.nn.kq((bob.kq) null);
        this.nn.kq((bob.fou) null);
        this.nn.kq((bob.InterfaceC0007bob) null);
        this.nn.kq((bob.csi) null);
        this.nn.kq((bob.rhi) null);
        try {
            this.nn.vvw();
        } catch (Throwable unused2) {
        }
    }

    private void ou() {
        rs rsVar = this.mxq;
        if (rsVar == null || rsVar.getLooper() == null) {
            return;
        }
        try {
            this.mxq.post(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.6
                @Override // java.lang.Runnable
                public void run() {
                    if (fou.this.mxq == null || fou.this.mxq.getLooper() == null) {
                        return;
                    }
                    try {
                        com.bytedance.sdk.component.syt.kq.kq.kq().kq(fou.this.mxq);
                        fou.this.mxq = null;
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void rs() {
        rs rsVar = this.mxq;
        if (rsVar != null) {
            rsVar.post(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        fou.this.nn.syt();
                        fou.this.suf = 207;
                        fou.this.xn = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void uml() {
        oq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.14
            @Override // java.lang.Runnable
            public void run() {
                if (fou.this.mxq != null) {
                    fou.this.mxq.sendEmptyMessage(104);
                }
            }
        });
    }

    private void zfx() {
        ArrayList<Runnable> arrayList = this.nb;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.nb.clear();
    }

    public SurfaceTexture fax() {
        return this.csi;
    }

    public SurfaceHolder gm() {
        return this.rhi;
    }

    public int mxq() {
        return this.rjo;
    }

    public long nze() {
        if (this.sns) {
            long j = this.fax;
            if (j > 0) {
                return this.wcx + j;
            }
        }
        return this.wcx;
    }

    public long sns() {
        long j = this.mq;
        if (j != 0) {
            return j;
        }
        if (this.suf == 206 || this.suf == 207) {
            try {
                this.mq = this.nn.ubx();
            } catch (Throwable unused) {
            }
        }
        return this.mq;
    }

    public boolean suf() {
        return this.wee;
    }

    public void vvw() {
        if (syt()) {
            return;
        }
        this.wki = true;
        zfx();
        rs rsVar = this.mxq;
        if (rsVar != null) {
            try {
                rsVar.removeCallbacksAndMessages(null);
                if (this.nn != null) {
                    this.mxq.sendEmptyMessage(103);
                }
                ou();
            } catch (Throwable unused) {
                ou();
            }
        }
    }

    public long wcx() {
        if (syt()) {
            return 0L;
        }
        if (this.suf == 206 || this.suf == 207) {
            try {
                return this.nn.nn();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public boolean wki() {
        return this.suf == 205;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public int csi() {
        if (this.nn == null || syt()) {
            return 0;
        }
        return this.nn.nze();
    }

    public void dgq() {
        if (syt() || this.nn == null) {
            return;
        }
        this.ktb.set(true);
        if (this.suf != 206) {
            mq();
            this.xn = false;
            this.fou.b(true);
            oq(0L);
            rs rsVar = this.mxq;
            if (rsVar != null) {
                rsVar.removeCallbacks(this.bss);
                this.mxq.postDelayed(this.bss, this.zfx);
            }
        }
        this.fgm.countDown();
    }

    public void nn() {
        if (syt() || this.mxq == null) {
            return;
        }
        this.ktb.set(true);
        this.mxq.post(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.11
            @Override // java.lang.Runnable
            public void run() {
                if (!fou.this.rjo() || fou.this.nn == null) {
                    return;
                }
                try {
                    fou.this.nn.rhi();
                    for (WeakReference weakReference : fou.this.bob) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq) weakReference.get()).csi(fou.this);
                        }
                    }
                    fou.this.suf = 206;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public boolean rhi() {
        rs rsVar;
        return (this.suf == 206 || ((rsVar = this.mxq) != null && rsVar.hasMessages(100))) && !this.xn;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public boolean rjo() {
        rs rsVar;
        return ((this.suf != 207 && !this.xn) || (rsVar = this.mxq) == null || rsVar.hasMessages(100)) ? false : true;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public boolean syt() {
        return this.wki;
    }

    public void ubx() {
        rs rsVar;
        if (syt() || (rsVar = this.mxq) == null) {
            return;
        }
        rsVar.removeMessages(100);
        this.xn = true;
        if (this.wol) {
            if (!this.dgq && !oq(this.rs)) {
                kq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (fou.this.mxq != null) {
                            fou.this.mxq.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            }
            rs rsVar2 = this.mxq;
            if (rsVar2 != null) {
                rsVar2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.uml && !oq(this.rs)) {
            kq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.12
                @Override // java.lang.Runnable
                public void run() {
                    if (fou.this.mxq != null) {
                        fou.this.mxq.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        rs rsVar3 = this.mxq;
        if (rsVar3 != null) {
            rsVar3.sendEmptyMessage(101);
        }
    }

    private void oq(long j) {
        this.fou.a(j);
        if (this.ibd) {
            oq(this.fou);
        } else if (oq(this.rs)) {
            oq(this.fou);
        } else {
            kq(this.fou);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public boolean bob() {
        return wki() || rhi() || rjo();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public int fou() {
        if (this.nn == null || syt()) {
            return 0;
        }
        return this.nn.suf();
    }

    private void bob(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) throws Throwable {
        bobVar.mxq();
        this.nn.kq(bobVar);
        bobVar.mxq();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.rhi
    public void bob(bob bobVar) {
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().kq((com.bykv.vk.openvk.kq.kq.kq.kq) this, true);
            }
        }
    }

    private boolean oq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        return bobVar != null && bobVar.rjo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(long j, long j2) {
        if (!this.tvh) {
            ibd();
        }
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().kq(this, j, j2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public boolean oq() {
        return this.suf == 209;
    }

    private void oq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, File file) {
        try {
            String strKq = com.bykv.vk.openvk.kq.kq.kq.rjo.kq.kq(file);
            if (bobVar.sns().equals(strKq)) {
                kq(file);
                return;
            }
            JSONObject jSONObjectBob = bobVar.bob();
            boolean zOq = bobVar.oq();
            if (jSONObjectBob != null) {
                jSONObjectBob.put("file_hash", bobVar.sns());
                jSONObjectBob.put("file_real_hash", strKq);
                jSONObjectBob.put("is_change_play_type", zOq ? 1 : 0);
                jSONObjectBob.put("error_real_code", 309);
                jSONObjectBob.put("error_real_msg", "md5_not_match");
            }
            if (zOq) {
                boolean zDelete = file.delete();
                if (jSONObjectBob != null) {
                    jSONObjectBob.put("delete_cache_file", zDelete ? 1 : 0);
                }
                if (zDelete) {
                    bob(bobVar);
                    return;
                }
            }
            kq(file);
        } catch (Throwable unused) {
        }
    }

    private void kq(String str) {
        this.ou = 0;
        this.mxq = com.bytedance.sdk.component.syt.kq.kq.kq().kq(this, "csj_".concat(String.valueOf(str)));
        this.wol = true;
        jhe();
    }

    public void kq(final boolean z2) {
        if (syt()) {
            return;
        }
        this.ibd = z2;
        if (this.nn != null) {
            this.nn.kq(z2);
            return;
        }
        rs rsVar = this.mxq;
        if (rsVar != null) {
            rsVar.post(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.9
                @Override // java.lang.Runnable
                public void run() {
                    if (fou.this.nn != null) {
                        fou.this.nn.kq(z2);
                    }
                }
            });
        }
    }

    private void oq(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.nn.kq(fileInputStream.getFD());
        fileInputStream.close();
    }

    public void kq(boolean z2, long j, boolean z3) {
        if (syt()) {
            return;
        }
        jhe();
        this.ha = z3;
        this.ktb.set(true);
        this.xn = false;
        oq(z3);
        if (z2) {
            this.nze = j;
            uml();
        } else {
            oq(j);
        }
        rs rsVar = this.mxq;
        if (rsVar != null) {
            rsVar.removeCallbacks(this.bss);
            this.mxq.postDelayed(this.bss, this.zfx);
        }
        this.fgm.countDown();
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.fou
    public boolean oq(bob bobVar, int i, int i2) {
        if (this.nn != bobVar) {
            return false;
        }
        if (i2 == -1004) {
            com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar = new com.bykv.vk.openvk.kq.kq.kq.bob.kq(i, i2);
            for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().kq(this, kqVar);
                }
            }
        }
        oq(i, i2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(int i, int i2) {
        if (i == 701) {
            this.nz = SystemClock.elapsedRealtime();
            this.rjo++;
            for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().kq(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i == 702) {
            if (this.nz > 0) {
                this.yyl += SystemClock.elapsedRealtime() - this.nz;
                this.nz = 0L;
            }
            for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference2 : this.bob) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().kq((com.bykv.vk.openvk.kq.kq.kq.kq) this, Integer.MAX_VALUE);
                }
            }
            return;
        }
        if (this.wol && i == 3) {
            fgm();
            ibd();
            oq(this.ha);
        } else if (i == 805) {
            this.wee = true;
        }
    }

    public void kq(final long j) {
        if (syt()) {
            return;
        }
        if (this.suf == 207 || this.suf == 206 || this.suf == 209) {
            oq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.2
                @Override // java.lang.Runnable
                public void run() {
                    if (fou.this.mxq != null) {
                        fou.this.mxq.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.kq
    public boolean kq() {
        return this.dgq;
    }

    public void kq(final SurfaceTexture surfaceTexture) {
        if (syt()) {
            return;
        }
        this.csi = surfaceTexture;
        kq(true);
        oq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.3
            @Override // java.lang.Runnable
            public void run() {
                fou.this.jhe();
                if (fou.this.mxq != null) {
                    fou.this.mxq.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void kq(final SurfaceHolder surfaceHolder) {
        if (syt()) {
            return;
        }
        this.rhi = surfaceHolder;
        kq(true);
        oq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.4
            @Override // java.lang.Runnable
            public void run() {
                fou.this.jhe();
                if (fou.this.mxq != null) {
                    fou.this.mxq.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void kq(final com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        if (syt()) {
            return;
        }
        this.rs = bobVar;
        if (bobVar != null) {
            this.wol = this.wol && !bobVar.rjo();
        }
        oq(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.5
            @Override // java.lang.Runnable
            public void run() {
                fou.this.jhe();
                if (fou.this.mxq != null) {
                    fou.this.mxq.obtainMessage(107, bobVar).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.csi
    public void oq(bob bobVar) {
        if (syt()) {
            return;
        }
        this.suf = 205;
        try {
            com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2 = this.rs;
            if (bobVar2 != null) {
                float fNze = bobVar2.nze();
                if (fNze > 0.0f) {
                    com.bykv.vk.openvk.kq.kq.kq.oq oqVar = new com.bykv.vk.openvk.kq.kq.kq.oq();
                    oqVar.kq(fNze);
                    this.nn.kq(oqVar);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.mxq != null) {
            if (this.xn) {
                rs();
            } else {
                rs rsVar = this.mxq;
                rsVar.sendMessage(rsVar.obtainMessage(100, -1, -1));
            }
        }
        kq.delete(this.ou);
        boolean z2 = this.wol;
        boolean z3 = this.uml;
        if (!z2 && !z3) {
            ibd();
            this.uml = true;
        }
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().oq(this);
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        int i = this.suf;
        int i2 = message.what;
        if (this.nn != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.suf == 205 || this.suf == 207 || this.suf == 209) {
                            this.nn.rhi();
                            this.jhe = SystemClock.elapsedRealtime();
                            this.suf = 206;
                            if (this.nze > 0) {
                                this.nn.kq(this.nze, this.syt);
                                this.nze = -1L;
                            }
                            if (this.rs != null) {
                                oq(this.ha);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.sns) {
                            this.wcx += this.fax;
                        }
                        this.sns = false;
                        this.fax = 0L;
                        this.gm = Long.MIN_VALUE;
                        if (this.suf == 206 || this.suf == 207 || this.suf == 209) {
                            this.nn.syt();
                            this.suf = 207;
                            this.xn = false;
                            for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().fou(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.nn.wki();
                        this.suf = 201;
                        return;
                    case 103:
                        try {
                            nb();
                            break;
                        } catch (Throwable unused) {
                        }
                        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference2 : this.bob) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().bob(this);
                            }
                        }
                        this.suf = 203;
                        return;
                    case 104:
                        if (this.suf == 202 || this.suf == 208) {
                            this.nn.dgq();
                            return;
                        }
                        break;
                    case 105:
                        if (this.suf == 205 || this.suf == 206 || this.suf == 208 || this.suf == 207 || this.suf == 209) {
                            this.nn.rjo();
                            this.suf = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.suf == 206 || this.suf == 207 || this.suf == 209) {
                            this.nn.kq(((Long) message.obj).longValue(), this.syt);
                            return;
                        }
                        break;
                    case 107:
                        mq();
                        if (this.suf == 201 || this.suf == 203) {
                            com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar = (com.bykv.vk.openvk.kq.kq.kq.bob.bob) message.obj;
                            if (TextUtils.isEmpty(bobVar.csi())) {
                                bobVar.kq(com.bykv.vk.openvk.kq.kq.kq.bob.oq());
                            }
                            if (bobVar.ou()) {
                                this.nn.kq(bobVar.mxq());
                                bobVar.mxq();
                            } else {
                                File file = new File(bobVar.csi(), bobVar.sns());
                                if (file.exists()) {
                                    kq(bobVar, file);
                                } else {
                                    bob(bobVar);
                                }
                            }
                            this.suf = 202;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.nn.kq((SurfaceHolder) message.obj);
                        this.nn.oq(true);
                        this.fgm.await(1L, TimeUnit.SECONDS);
                        fgm();
                        return;
                    case 111:
                        this.wf = new Surface((SurfaceTexture) message.obj);
                        this.nn.kq(this.wf);
                        this.nn.oq(true);
                        this.fgm.await(1L, TimeUnit.SECONDS);
                        fgm();
                        return;
                }
                this.suf = 200;
                if (this.ubx) {
                    return;
                }
                com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar = new com.bykv.vk.openvk.kq.kq.kq.bob.kq(308, i2);
                kqVar.kq(i + "," + i2);
                for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference3 : this.bob) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().kq(this, kqVar);
                    }
                }
                this.ubx = true;
            } catch (Throwable unused2) {
            }
        }
    }

    private void oq(Runnable runnable) {
        if (runnable == null || syt()) {
            return;
        }
        if (!this.wki) {
            runnable.run();
        } else {
            kq(runnable);
        }
    }

    public void oq(final boolean z2) {
        rs rsVar;
        if (syt() || (rsVar = this.mxq) == null) {
            return;
        }
        rsVar.post(new Runnable() { // from class: com.bykv.vk.openvk.kq.kq.oq.bob.fou.8
            @Override // java.lang.Runnable
            public void run() {
                if (fou.this.syt() || fou.this.nn == null) {
                    return;
                }
                try {
                    fou.this.ha = z2;
                    fou.this.nn.fou(z2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void oq(int i) {
        this.syt = i;
    }

    private void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, File file) {
        if (bobVar.kq()) {
            oq(bobVar, file);
        } else {
            kq(file);
        }
    }

    private void kq(File file) {
        file.getAbsolutePath();
        try {
            if (com.bykv.vk.openvk.kq.kq.kq.bob.bob()) {
                oq(file.getAbsolutePath());
            } else {
                this.nn.kq(file.getAbsolutePath());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.kq
    public void kq(bob bobVar, int i) {
        if (this.nn != bobVar) {
            return;
        }
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().oq(this, i);
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.oq
    public void kq(bob bobVar) {
        this.suf = 209;
        kq.delete(this.ou);
        rs rsVar = this.mxq;
        if (rsVar != null) {
            rsVar.removeCallbacks(this.bss);
        }
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().kq(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.InterfaceC0007bob
    public boolean kq(bob bobVar, int i, int i2) {
        ebt();
        this.suf = 200;
        rs rsVar = this.mxq;
        if (rsVar != null) {
            rsVar.removeCallbacks(this.bss);
        }
        if (kq(i, i2)) {
            ou();
        }
        if (!this.ktb.get()) {
            return true;
        }
        this.ktb.set(false);
        com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar = new com.bykv.vk.openvk.kq.kq.kq.bob.kq(i, i2);
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().kq(this, kqVar);
            }
        }
        return true;
    }

    private void kq(Runnable runnable) {
        try {
            if (this.nb == null) {
                this.nb = new ArrayList<>();
            }
            this.nb.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.oq.bob.bob.rjo
    public void kq(bob bobVar, int i, int i2, int i3, int i4) {
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().kq((com.bykv.vk.openvk.kq.kq.kq.kq) this, i, i2);
            }
        }
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq interfaceC0006kq) {
        if (interfaceC0006kq == null) {
            return;
        }
        for (WeakReference<com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq> weakReference : this.bob) {
            if (weakReference != null && weakReference.get() == interfaceC0006kq) {
                return;
            }
        }
        this.bob.add(new WeakReference<>(interfaceC0006kq));
    }

    public void kq(int i) {
        if (syt()) {
            return;
        }
        this.zfx = i;
    }

    public boolean kq(float f) {
        PlaybackParams playbackParamsCsi;
        if (f <= 0.0f) {
            return false;
        }
        try {
            if (this.nn == null || !bob()) {
                return false;
            }
            try {
                playbackParamsCsi = this.nn.csi();
            } catch (Throwable th) {
                fax.bob("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());
                playbackParamsCsi = null;
            }
            if ((playbackParamsCsi != null ? playbackParamsCsi.getSpeed() : 0.0f) == f) {
                return true;
            }
            com.bykv.vk.openvk.kq.kq.kq.oq oqVar = new com.bykv.vk.openvk.kq.kq.kq.oq();
            oqVar.kq(f);
            this.nn.kq(oqVar);
            return true;
        } catch (Throwable th2) {
            fax.kq("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th2);
            return false;
        }
    }
}
