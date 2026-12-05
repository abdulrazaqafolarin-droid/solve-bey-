package com.bytedance.sdk.openadsdk.core.wki.kq;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bykv.vk.openvk.kq.kq.kq.fou.bob;
import com.bykv.vk.openvk.kq.kq.kq.rhi.fou;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.vvw.rhi;
import com.bytedance.sdk.openadsdk.core.widget.fax;
import com.bytedance.sdk.openadsdk.core.wki.oq.csi;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import com.bytedance.sdk.openadsdk.fou.rjo;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq implements bob, rs.kq, com.bytedance.sdk.openadsdk.core.wki.oq.kq {
    protected SurfaceTexture csi;
    protected final ViewGroup ebt;
    protected boolean fgm;
    protected SurfaceHolder fou;
    protected rhi ha;
    protected WeakReference<bob.oq> ibd;
    protected boolean jhe;
    protected boolean mxq;
    protected oq nb;
    private long nz;
    protected boolean ou;
    protected com.bytedance.sdk.openadsdk.core.wki.fou.bob rhi;
    protected csi rjo;
    protected bob.kq rs;

    @NonNull
    protected final uml syt;

    @NonNull
    protected final Context ubx;
    protected long wf;
    protected long zfx;
    protected String kq = "TTAD.VideoController";
    protected final int oq = 100;
    protected final rs bob = new rs(Looper.getMainLooper(), this);
    protected long dgq = 0;
    protected long nn = 0;
    protected final List<Runnable> vvw = new ArrayList();
    protected boolean wki = false;
    protected boolean suf = false;
    protected boolean nze = true;
    protected boolean sns = false;
    protected boolean wcx = false;
    protected boolean gm = false;
    protected AtomicBoolean fax = new AtomicBoolean(false);
    protected AtomicBoolean mq = new AtomicBoolean(false);
    protected boolean uml = true;
    protected boolean ktb = false;
    protected Runnable xn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.kq.kq.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = kq.this.wki;
            kq.this.fax();
        }
    };
    private long yyl = 0;
    private boolean wol = true;
    private int bss = 1;
    private final AtomicBoolean wee = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wki.kq.kq$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[fax.kq.values().length];
            kq = iArr;
            try {
                iArr[fax.kq.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[fax.kq.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                kq[fax.kq.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public kq(Context context, @NonNull uml umlVar, ViewGroup viewGroup) {
        this.syt = umlVar;
        this.ubx = context;
        this.ebt = viewGroup;
        this.kq += hashCode();
    }

    private boolean mxq() {
        csi csiVar = this.rjo;
        if (csiVar != null) {
            return csiVar.wki() instanceof fou;
        }
        return false;
    }

    private void nz() {
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.fou(0);
            this.rjo.kq(false, false);
            this.rjo.bob(false);
            this.rjo.csi();
            this.rjo.rjo();
        }
    }

    public void bob(long j) {
        this.yyl = j;
    }

    public void csi(boolean z2) {
        this.uml = z2;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final long dgq() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar == null) {
            return 0L;
        }
        return bobVar.sns();
    }

    public final boolean ebt() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        return bobVar == null || bobVar.oq();
    }

    public void fax() {
        this.bob.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.kq.kq.3
            @Override // java.lang.Runnable
            public void run() {
                kq kqVar = kq.this;
                if (kqVar.rhi != null) {
                    boolean z2 = kqVar.wki;
                    kq.this.rhi.nn();
                }
            }
        });
    }

    public final void fgm() {
        this.ktb = true;
        nze.kq kqVar = new nze.kq();
        kqVar.oq(rhi());
        kqVar.fou(dgq() / ((long) ktb()));
        kqVar.bob(rjo());
        kqVar.kq(sns());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.rjo, kqVar);
    }

    public void fou(long j) {
        this.wf = j;
    }

    public void gm() {
        if (this.vvw.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.vvw).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.vvw.clear();
    }

    public final void ha() {
        this.ktb = true;
        nze.kq kqVar = new nze.kq();
        kqVar.oq(rhi());
        kqVar.fou(dgq() / ((long) ktb()));
        kqVar.bob(rjo());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.oq(vvw(), kqVar);
    }

    public final boolean ibd() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        return bobVar != null && bobVar.rhi();
    }

    public boolean jhe() {
        return this.nze;
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
    }

    public int ktb() {
        return this.bss;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    /* JADX INFO: renamed from: mq, reason: merged with bridge method [inline-methods] */
    public final csi vvw() {
        return this.rjo;
    }

    public boolean nb() {
        return this.mxq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final int nn() {
        return com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(this.nn, this.wf);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean nze() {
        return true;
    }

    public void oq(long j) {
        this.dgq = j;
        this.nn = Math.max(this.nn, j);
    }

    public boolean ou() {
        return this.wol;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public long rhi() {
        return this.dgq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final long rjo() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar == null) {
            return 0L;
        }
        return bobVar.nze();
    }

    public final void rs() {
        if (uml.rhi(this.syt) && this.mq.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.wki.kq.kq.5
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    try {
                        kqVar.oq("video_player");
                        kqVar.fou(wol.kq(kq.this.syt));
                        kqVar.kq(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return kqVar;
                }
            });
        }
    }

    public long sns() {
        return this.zfx;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final boolean suf() {
        return this.ou;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final int syt() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar == null) {
            return 0;
        }
        return bobVar.mxq();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public com.bykv.vk.openvk.kq.kq.kq.kq ubx() {
        return this.rhi;
    }

    public boolean uml() {
        return this.sns;
    }

    public void wcx() {
        if (this.rhi == null) {
            return;
        }
        if (mxq()) {
            SurfaceTexture surfaceTexture = this.csi;
            if (surfaceTexture == null || surfaceTexture == this.rhi.fax()) {
                return;
            }
            this.rhi.kq(this.csi);
            return;
        }
        SurfaceHolder surfaceHolder = this.fou;
        if (surfaceHolder == null || surfaceHolder == this.rhi.gm()) {
            return;
        }
        this.rhi.kq(this.fou);
    }

    public final long wf() {
        return rhi() + rjo();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean wki() {
        return this.suf;
    }

    public final void xn() {
        com.bytedance.sdk.openadsdk.fou.kq.oq.kq(com.bytedance.sdk.openadsdk.ou.kq.kq(this.syt.tn(), true, this.syt), 5, this.syt.dra());
    }

    public final void zfx() {
        this.ktb = true;
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.syt, this.rjo, this.nb);
    }

    public void bob(boolean z2) {
        this.gm = z2;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void csi(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view) {
        kq(oqVar, view, false);
    }

    public final void fou(boolean z2) {
        this.wol = z2;
    }

    public void kq(bob.fou fouVar) {
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void bob(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view) {
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.dgq();
        }
        kq(true, 3);
    }

    public final void csi(long j) {
        this.dgq = j;
        this.nn = Math.max(this.nn, j);
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq();
        }
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq(true, this.dgq, this.mxq);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void fou(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view) {
        if (this.gm) {
            bob(false);
            csi csiVar = this.rjo;
            if (csiVar != null) {
                csiVar.oq(this.ebt);
            }
            kq(1);
            return;
        }
        kq(true, 3);
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view, boolean z2) {
    }

    public void oq(Runnable runnable) {
        this.vvw.add(runnable);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        if (!uml.rhi(this.syt)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.wki.kq.kq.2
            @Override // com.bytedance.sdk.openadsdk.wcx.fou
            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                try {
                    kqVar.oq("video_player");
                    kqVar.fou(wol.kq(kq.this.syt));
                    kqVar.kq(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return kqVar;
            }
        });
        return false;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public void oq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, SurfaceHolder surfaceHolder) {
        this.wki = false;
        this.fou = null;
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq(false);
        }
    }

    private boolean bob(int i) {
        return this.rjo.oq(i);
    }

    public void kq(Runnable runnable) {
        if (this.rjo.jhe() && this.wki) {
            runnable.run();
        } else {
            oq(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public void oq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, SurfaceTexture surfaceTexture) {
        this.wki = false;
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq(false);
        }
        this.csi = null;
        gm();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, SurfaceHolder surfaceHolder) {
        this.wki = true;
        this.fou = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar == null) {
            return;
        }
        bobVar.kq(surfaceHolder);
        gm();
    }

    public final void oq(boolean z2) {
        this.suf = z2;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, SurfaceTexture surfaceTexture) {
        this.wki = true;
        this.csi = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq(surfaceTexture);
            this.rhi.kq(this.wki);
        }
        gm();
    }

    public void oq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        oq oqVar = (oq) bobVar;
        this.nb = oqVar;
        this.mxq = oqVar.ubx();
        bobVar.fou(String.valueOf(this.syt.tt()));
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void oq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view) {
        oq(oqVar, view, false, false);
    }

    public final void oq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view, boolean z2, boolean z3) {
        bob(!this.gm);
        Context context = this.ubx;
        if (context != null && (context instanceof Activity)) {
            if (this.gm) {
                kq(z2 ? 8 : 0);
                csi csiVar = this.rjo;
                if (csiVar != null) {
                    csiVar.kq(this.ebt);
                    this.rjo.bob(false);
                }
            } else {
                kq(1);
                csi csiVar2 = this.rjo;
                if (csiVar2 != null) {
                    csiVar2.oq(this.ebt);
                    this.rjo.bob(false);
                }
            }
            WeakReference<bob.oq> weakReference = this.ibd;
            bob.oq oqVar2 = weakReference != null ? weakReference.get() : null;
            if (oqVar2 != null) {
                oqVar2.kq(this.gm);
            }
        }
    }

    public void kq(boolean z2) {
        this.nze = z2;
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.fou(z2);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final void kq(final boolean z2, String str) {
        this.mxq = z2;
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.oq(z2);
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.rjo, z2, str);
        }
        if (this.ha != null) {
            if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
                this.ha.kq(z2);
            } else {
                this.bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.kq.kq.4
                    @Override // java.lang.Runnable
                    public void run() {
                        kq.this.ha.kq(z2);
                    }
                });
            }
        }
    }

    public final void kq(bob.oq oqVar) {
        this.ibd = new WeakReference<>(oqVar);
    }

    public final void kq(int i) {
        Context context = this.ubx;
        if (context == null) {
            return;
        }
        boolean z2 = i == 0 || i == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
            if (!z2) {
                activity.getWindow().setFlags(MemoryConstants.KB, MemoryConstants.KB);
            } else {
                activity.getWindow().clearFlags(MemoryConstants.KB);
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void oq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, int i) {
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.rhi();
        }
    }

    public final void oq(rjo rjoVar) {
        this.ktb = true;
        nze.kq kqVar = new nze.kq();
        kqVar.oq(rhi());
        kqVar.fou(dgq() / ((long) ktb()));
        kqVar.bob(rjo());
        kqVar.fou(syt());
        kqVar.kq(sns());
        kqVar.bob(this.fgm);
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.oq(this.rjo, kqVar, rjoVar);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view, boolean z2, boolean z3) {
        if (this.nze) {
            oq();
        }
        if (z2 && !this.nze && !ebt()) {
            this.rjo.oq(!ibd(), false);
            this.rjo.kq(z3, true, false);
        }
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null && bobVar.rhi()) {
            this.rjo.rhi();
            this.rjo.csi();
        } else {
            this.rjo.rhi();
        }
    }

    public void oq(int i) {
        this.bss = i;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final void oq() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.ubx();
        }
        if (this.jhe || !this.fax.get()) {
            return;
        }
        fgm();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, int i, boolean z2) {
        if (this.ubx == null) {
            return;
        }
        long j = this.wf;
        long j2 = (long) (((((long) i) * j) * 1.0f) / 100.0f);
        if (j > 0) {
            this.nz = (int) j2;
        } else {
            this.nz = 0L;
        }
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq(this.nz);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public final void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, int i) {
        if (this.rhi == null) {
            return;
        }
        kq(this.nz, bob(i));
    }

    private void kq(long j, boolean z2) {
        if (this.rhi == null) {
            return;
        }
        if (z2) {
            nz();
        }
        this.rhi.kq(j);
    }

    public final void kq(rjo rjoVar) {
        boolean z2 = false;
        if (this.fax.compareAndSet(false, true)) {
            this.ktb = true;
            rhi rhiVar = this.ha;
            if (rhiVar != null) {
                rhiVar.kq(dgq(), nb());
            }
            nze.kq kqVar = new nze.kq();
            kqVar.kq(ou());
            kqVar.fou(dgq());
            com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
            if (bobVar != null && bobVar.suf()) {
                z2 = true;
            }
            kqVar.oq(z2);
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(sns.kq(), this.rjo, kqVar, rjoVar);
        }
    }

    public final void kq(com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar) {
        this.ktb = true;
        nze.kq kqVar2 = new nze.kq();
        kqVar2.bob(rjo());
        kqVar2.fou(dgq() / ((long) ktb()));
        kqVar2.oq(rhi());
        kqVar2.kq(kqVar);
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.bob(vvw(), kqVar2);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public final void kq(bob.kq kqVar) {
        this.rs = kqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.kq
    public final void kq(fax.kq kqVar, String str) {
        int i = AnonymousClass6.kq[kqVar.ordinal()];
        if (i == 1) {
            oq();
            return;
        }
        if (i == 2) {
            fou();
        } else {
            if (i != 3) {
                return;
            }
            bob();
            this.sns = false;
            this.wcx = true;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(long j) {
        this.zfx = j;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean kq(float f) {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.kq(f);
        }
        return false;
    }

    public void kq(long j, long j2) {
        if (!this.wee.get() && com.bytedance.sdk.openadsdk.rhi.kq.kq().bob() && (j * 1.0d) / j2 > 0.3d) {
            this.wee.set(true);
            if (this.syt != null) {
                com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("videoPercent30", this.syt);
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(SurfaceTexture surfaceTexture) {
        this.fgm = true;
    }
}
