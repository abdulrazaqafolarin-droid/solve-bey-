package com.bytedance.sdk.openadsdk.core.wki.oq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.dgq.nb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.xn;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import com.bytedance.sdk.openadsdk.fou.rjo;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@SuppressLint({"ViewConstructor"})
public class rhi extends com.bytedance.sdk.openadsdk.core.rhi.bob implements com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq, rs.kq, bob.kq {
    private static final Integer jhe = 0;
    private static final Integer uml = 1;
    protected FrameLayout bob;
    private ViewTreeObserver.OnGlobalLayoutListener bss;
    public boolean csi;
    protected ImageView dgq;
    private boolean ebt;
    private boolean fax;
    private final boolean fgm;
    protected boolean fou;
    private boolean gm;
    private long ha;
    private boolean ibd;
    protected final uml kq;
    private boolean ktb;
    private String mq;
    public oq mxq;
    private String nb;
    protected ImageView nn;
    private final String nz;
    protected boolean nze;
    protected bob oq;
    private boolean ou;
    public rjo rhi;
    protected RelativeLayout rjo;
    private boolean rs;
    private final Context sns;
    boolean suf;
    protected ImageView syt;
    private final ViewTreeObserver.OnScrollChangedListener syw;
    private final Runnable tvh;
    protected boolean ubx;
    protected String vvw;
    private final AtomicBoolean wbn;
    private ViewGroup wcx;
    private final AtomicBoolean wee;
    private long wf;
    protected int wki;
    private com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob wol;
    private boolean xn;
    private View yyl;
    private final Handler zfx;

    public interface kq {
        void kq(View view, int i);
    }

    public interface oq {
        void kq(boolean z2, long j, long j2, long j3, boolean z3);
    }

    public rhi(@NonNull Context context, @NonNull uml umlVar, boolean z2, rjo rjoVar) {
        this(context, umlVar, z2, "embeded_ad", false, false, rjoVar);
    }

    private void csi() {
        addView(kq(this.sns));
        gm();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.rhi.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                rhi.this.wcx();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                rhi.this.wcx();
            }
        });
    }

    private boolean ebt() {
        if (ktb() || !ou()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    private void fax() {
        bob bobVar = this.oq;
        if (bobVar == null) {
            return;
        }
        bobVar.fou(this.gm);
        this.oq.kq((bob.kq) this);
        this.oq.kq((com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq) this);
    }

    private boolean fgm() {
        return 2 == sns.fou().oq(this.kq.tt());
    }

    private void fou() {
        kq(0L, 0);
        this.wol = null;
    }

    private void gm() {
        this.oq = new bob(this.sns, this.bob, this.kq, this.vvw, !ktb(), this.ebt, this.ibd, this.rhi);
        fax();
        if (this.bss == null) {
            this.bss = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.rhi.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    rhi rhiVar;
                    bob bobVar;
                    if (rhi.this.wcx == null || rhi.this.wcx.getViewTreeObserver() == null || (bobVar = (rhiVar = rhi.this).oq) == null) {
                        return;
                    }
                    bobVar.kq(rhiVar.wcx.getWidth(), rhi.this.wcx.getHeight());
                    rhi.this.wcx.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    rhi.this.bss = null;
                }
            };
            this.wcx.getViewTreeObserver().addOnGlobalLayoutListener(this.bss);
        }
    }

    private void ha() {
        if (this.oq == null || ktb()) {
            return;
        }
        if ((!ou() || com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_is_update_flag", false)) && ou()) {
            long jDgq = this.oq.dgq();
            long jRjo = this.oq.rjo() + jDgq;
            boolean zKq = com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_native_video_complete", false);
            long jKq = com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long jKq2 = com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_total_play_duration", jRjo);
            long jKq3 = com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_duration", jDgq);
            com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.oq.oq(zKq);
            this.oq.oq(jKq);
            this.oq.bob(jKq2);
            this.oq.fou(jKq3);
        }
    }

    private void ibd() {
        if (ktb() || !ou()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
    }

    private void jhe() {
        this.mxq = null;
        if (this.oq != null && !ktb()) {
            this.oq.nz();
        }
        ubx();
        kq(false);
        uml();
    }

    private boolean ktb() {
        return this.fax;
    }

    private void mq() {
        bob bobVar = this.oq;
        if (bobVar == null) {
            gm();
        } else if (bobVar != null && !ktb()) {
            this.oq.mxq();
        }
        if (this.oq == null || !this.wee.get()) {
            return;
        }
        this.wee.set(false);
        oq();
        if (!syt()) {
            if (this.oq.wki()) {
                this.oq.wki();
                oq(true);
                return;
            } else {
                rjo();
                bss.kq((View) this.rjo, 0);
                return;
            }
        }
        bss.kq((View) this.rjo, 8);
        ImageView imageView = this.dgq;
        if (imageView != null) {
            bss.kq((View) imageView, 8);
        }
        uml umlVar = this.kq;
        if (umlVar == null || umlVar.job() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.kq.mku()).bob(), this.kq);
        oqVarKq.oq(this.kq.dra());
        oqVarKq.oq(this.wcx.getWidth());
        oqVarKq.bob(this.wcx.getHeight());
        oqVarKq.bob(this.kq.jnr());
        oqVarKq.kq(0L);
        oqVarKq.kq(dgq());
        kq(oqVarKq);
        this.oq.kq(oqVarKq);
        this.oq.oq(false);
    }

    private void nb() {
        this.ktb = vvw();
        nz.kq(this.tvh);
    }

    private boolean ou() {
        uml umlVar = this.kq;
        if (umlVar == null) {
            return false;
        }
        return umlVar.fq();
    }

    private void rs() {
        this.zfx.removeMessages(1);
        suf.bob().removeCallbacks(this.tvh);
    }

    private void uml() {
        if (!this.wee.get()) {
            this.wee.set(true);
            bob bobVar = this.oq;
            if (bobVar != null) {
                bobVar.kq(true, 3);
            }
        }
        this.wbn.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wcx() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.zfx;
        if (handler == null || jElapsedRealtime - this.wf <= 500) {
            return;
        }
        this.wf = jElapsedRealtime;
        handler.sendEmptyMessageDelayed(1, 500L);
    }

    private void wf() {
        bss.csi(this.dgq);
        bss.csi(this.rjo);
    }

    private boolean zfx() {
        return 5 == sns.fou().oq(this.kq.tt());
    }

    public boolean dgq() {
        return this.fou;
    }

    public double getCurrentPlayTime() {
        bob bobVar = this.oq;
        if (bobVar != null) {
            return (bobVar.rhi() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public bob getNativeVideoController() {
        return this.oq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
    public void kq() {
    }

    public void mxq() {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        uml umlVar = this.kq;
        if (umlVar == null || (fouVarOvs = umlVar.ovs()) == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.csi(this.ha);
    }

    public void nn() {
        bob bobVar = this.oq;
        if (bobVar != null) {
            csi csiVarVvw = bobVar.vvw();
            if (csiVarVvw != null) {
                csiVarVvw.kq();
            }
            wf();
        }
    }

    public void nze() {
        if (wcx.bob(sns.kq()) != 0 && vvw()) {
            if (this.oq.ubx() != null) {
                if (this.oq.ubx().rjo()) {
                    kq(true, uml.intValue());
                    oq();
                    Handler handler = this.zfx;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 500L);
                        return;
                    }
                    return;
                }
                if (this.oq.ubx().oq() && !this.nze) {
                    nn();
                    if (this.oq != null) {
                        this.oq.wol();
                        return;
                    }
                    return;
                }
            }
            if (syt() || this.wbn.get()) {
                return;
            }
            this.wbn.set(true);
            wf();
            uml umlVar = this.kq;
            if (umlVar != null && umlVar.job() != null) {
                wf();
                this.kq.job();
                com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.kq.mku()).bob(), this.kq);
                oqVarKq.oq(this.kq.dra());
                oqVarKq.oq(this.wcx.getWidth());
                oqVarKq.bob(this.wcx.getHeight());
                oqVarKq.bob(this.kq.jnr());
                oqVarKq.kq(this.ha);
                oqVarKq.kq(dgq());
                oqVarKq.kq(CacheDirFactory.getICacheDir(this.kq.mku()).bob());
                kq(oqVarKq);
                this.oq.kq(oqVarKq);
            }
            Handler handler2 = this.zfx;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            kq(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        mq();
        if (this.nze) {
            getViewTreeObserver().addOnScrollChangedListener(this.syw);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jhe();
        if (this.nze) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.syw);
            }
            ViewGroup viewGroup = this.wcx;
            if (viewGroup == null || this.bss == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.bss);
                this.bss = null;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        mq();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        oq oqVar;
        bob bobVar;
        if (!this.fax && (oqVar = this.mxq) != null && (bobVar = this.oq) != null) {
            oqVar.kq(bobVar.wki(), this.oq.dgq(), this.oq.wf(), this.oq.rhi(), this.gm);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        jhe();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        bob bobVar;
        bob bobVar2;
        bob bobVar3;
        bob bobVar4;
        if ("open_ad".equals(this.vvw)) {
            rs();
            return;
        }
        this.ou = z2;
        super.onWindowFocusChanged(z2);
        com.bytedance.sdk.openadsdk.ou.kq.bob.kq(this.kq, z2);
        ha();
        if (this.nze) {
            if (ebt() && (bobVar4 = this.oq) != null && bobVar4.wki()) {
                ibd();
                bss.kq((View) this.rjo, 8);
                oq(true);
                fou();
                return;
            }
            oq();
            if (!ktb() && syt() && (bobVar2 = this.oq) != null && !bobVar2.uml()) {
                if (this.zfx != null) {
                    if (z2 && (bobVar3 = this.oq) != null && !bobVar3.wki()) {
                        this.zfx.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        rs();
                        kq(false, jhe.intValue());
                        return;
                    }
                }
                return;
            }
            if (syt()) {
                return;
            }
            if (!z2 && (bobVar = this.oq) != null && bobVar.ubx() != null && this.oq.ubx().rhi()) {
                rs();
                kq(false, jhe.intValue());
            } else if (z2) {
                this.zfx.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        bob bobVar;
        uml umlVar;
        bob bobVar2;
        bob bobVar3;
        super.onWindowVisibilityChanged(i);
        ha();
        if (ebt() && (bobVar3 = this.oq) != null && bobVar3.wki()) {
            ibd();
            bss.kq((View) this.rjo, 8);
            oq(true);
            fou();
            return;
        }
        oq();
        if (ktb() || !syt() || (bobVar = this.oq) == null || bobVar.uml() || (umlVar = this.kq) == null) {
            return;
        }
        if (this.rs && umlVar.job() != null) {
            this.kq.job();
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.kq.mku()).bob(), this.kq);
            oqVarKq.oq(this.kq.dra());
            oqVarKq.oq(this.wcx.getWidth());
            oqVarKq.bob(this.wcx.getHeight());
            oqVarKq.bob(this.kq.jnr());
            oqVarKq.kq(this.ha);
            oqVarKq.kq(dgq());
            kq(oqVarKq);
            this.oq.kq(oqVarKq);
            this.rs = false;
            bss.kq((View) this.rjo, 8);
        }
        if (i != 0 || !this.nze || this.zfx == null || (bobVar2 = this.oq) == null || bobVar2.wki()) {
            return;
        }
        this.zfx.obtainMessage(1).sendToTarget();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
    public void oq(long j, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.bob.kq
    public void rhi() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob interfaceC0005bob = this.wol;
        if (interfaceC0005bob != null) {
            interfaceC0005bob.g_();
        }
    }

    public void rjo() {
        View view;
        if (this.sns == null || (view = this.yyl) == null || view.getParent() == null || this.kq == null || this.rjo != null) {
            return;
        }
        ViewParent parent = this.yyl.getParent();
        RelativeLayout relativeLayoutOq = oq(this.sns);
        if (parent != null && (parent instanceof ViewGroup)) {
            kq(relativeLayoutOq, (ViewGroup) parent, this.yyl);
        }
        this.rjo = relativeLayoutOq;
        if (this.ubx) {
            bss.kq((View) this.nn, 0);
        }
        if (this.kq.job() != null && this.kq.job().nn() != null) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.kq.job().nn(), this.kq.job().bob(), this.kq.job().oq(), this.syt, this.kq);
        }
        ImageView imageView = this.nn;
        if (imageView != null) {
            imageView.setClickable(true);
            this.nn.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.rhi.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    rhi.this.bob();
                }
            });
        }
    }

    public void setAdCreativeClickListener(kq kqVar) {
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.kq(kqVar);
        }
    }

    public void setControllerStatusCallBack(oq oqVar) {
        this.mxq = oqVar;
    }

    public void setIsAutoPlay(boolean z2) {
        if (this.xn) {
            return;
        }
        int iOq = sns.fou().oq(this.kq.tt());
        if (z2 && iOq != 4 && (!wcx.csi(this.sns) ? !(!wcx.rhi(this.sns) ? wcx.fou(this.sns) : fgm() || zfx()) : !fgm())) {
            z2 = false;
        }
        this.gm = z2;
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.fou(z2);
        }
        if (this.gm) {
            bss.kq((View) this.rjo, 8);
        } else {
            rjo();
            RelativeLayout relativeLayout = this.rjo;
            if (relativeLayout != null) {
                bss.kq((View) relativeLayout, 0);
                uml umlVar = this.kq;
                if (umlVar != null && umlVar.job() != null) {
                    com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.kq.job().nn(), this.kq.job().bob(), this.kq.job().oq(), this.syt, this.kq);
                }
            }
        }
        this.xn = true;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z2) {
        this.ubx = z2;
    }

    public void setNeedSelfManagerVideo(boolean z2) {
        this.nze = z2;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.kq(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob interfaceC0005bob) {
        this.wol = interfaceC0005bob;
    }

    public void setVideoAdLoadListener(com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou fouVar) {
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.kq(fouVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.mq = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.wki.oq.oq oqVar) {
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.kq(oqVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            uml();
        }
    }

    public void suf() {
        if (getNativeVideoController() == null || getNativeVideoController() == null) {
            return;
        }
        bob nativeVideoController = getNativeVideoController();
        nativeVideoController.kq(nativeVideoController.vvw(), this);
    }

    public boolean syt() {
        return this.gm;
    }

    public void ubx() {
        csi csiVarVvw;
        bob bobVar = this.oq;
        if (bobVar == null || (csiVarVvw = bobVar.vvw()) == null) {
            return;
        }
        csiVarVvw.kq();
        View viewBob = csiVarVvw.bob();
        if (viewBob != null) {
            viewBob.setVisibility(8);
            if (viewBob.getParent() != null) {
                ((ViewGroup) viewBob.getParent()).removeView(viewBob);
            }
        }
    }

    public boolean vvw() {
        return xn.kq(this, 50, nb.oq(this.vvw) ? 1 : 5, false);
    }

    public boolean wki() {
        boolean z2 = false;
        if (wcx.bob(sns.kq()) == 0) {
            return false;
        }
        if (this.oq.ubx() != null && this.oq.ubx().rhi()) {
            kq(false, jhe.intValue());
            Handler handler = this.zfx;
            z2 = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z2;
    }

    public rhi(@NonNull Context context, @NonNull uml umlVar, String str, boolean z2, boolean z3, rjo rjoVar) {
        this(context, umlVar, false, str, z2, z3, rjoVar);
    }

    public void bob() {
        if (wki()) {
            return;
        }
        nze();
    }

    public rhi(@NonNull Context context, @NonNull uml umlVar, rjo rjoVar) {
        this(context, umlVar, false, rjoVar);
    }

    public void oq() {
        uml umlVar = this.kq;
        if (umlVar == null) {
            return;
        }
        int iTt = umlVar.tt();
        int iOq = sns.fou().oq(iTt);
        int iBob = wcx.bob(sns.kq());
        if (iOq == 1) {
            this.gm = wol.fou(iBob);
        } else if (iOq == 2) {
            this.gm = wol.csi(iBob) || wol.fou(iBob) || wol.rhi(iBob);
        } else if (iOq == 3) {
            this.gm = false;
        } else if (iOq == 4) {
            this.suf = true;
        } else if (iOq == 5) {
            this.gm = wol.fou(iBob) || wol.rhi(iBob);
        }
        if (!this.fax) {
            if (!this.csi || !nb.oq(this.vvw)) {
                this.fou = sns.fou().bob(String.valueOf(iTt));
            }
        } else {
            this.fou = false;
        }
        if ("open_ad".equals(this.vvw)) {
            this.gm = true;
            this.fou = true;
        }
        if (nb.oq(this.vvw)) {
            this.fou = true;
        }
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.fou(this.gm);
        }
        this.csi = true;
    }

    public rhi(@NonNull Context context, @NonNull uml umlVar, boolean z2, String str, boolean z3, boolean z4, rjo rjoVar) {
        super(context);
        this.gm = true;
        this.fou = true;
        this.fax = false;
        this.csi = false;
        this.ou = true;
        this.ebt = false;
        this.ibd = true;
        this.ubx = true;
        this.vvw = "embeded_ad";
        this.wki = 50;
        this.rs = true;
        this.fgm = false;
        this.zfx = new rs(suf.oq().getLooper(), this);
        this.xn = false;
        this.nz = Build.MODEL;
        this.suf = false;
        this.nze = true;
        this.wee = new AtomicBoolean(false);
        this.tvh = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.rhi.4
            @Override // java.lang.Runnable
            public void run() {
                rhi rhiVar = rhi.this;
                rhiVar.kq(rhiVar.ktb, rhi.jhe.intValue());
            }
        };
        this.wbn = new AtomicBoolean(false);
        this.syw = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.rhi.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                rhi.this.wcx();
            }
        };
        try {
            if (umlVar.ns()) {
                this.nb = CacheDirFactory.getICacheDir(0).oq();
            }
        } catch (Throwable unused) {
        }
        if (rjoVar != null) {
            this.rhi = rjoVar;
        }
        this.vvw = str;
        this.sns = context;
        this.kq = umlVar;
        this.fax = z2;
        setContentDescription("NativeVideoTsView");
        this.ebt = z3;
        this.ibd = z4;
        oq();
        csi();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
    public void kq(long j, int i) {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob interfaceC0005bob = this.wol;
        if (interfaceC0005bob != null) {
            interfaceC0005bob.j_();
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
    public void kq(long j, long j2) {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob interfaceC0005bob = this.wol;
        if (interfaceC0005bob != null) {
            interfaceC0005bob.kq(j, j2);
        }
    }

    private View kq(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.wcx = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.bob = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.yyl = view;
        return frameLayout;
    }

    private RelativeLayout oq(Context context) {
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(context);
        rjoVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        rjoVar.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        fouVar.setLayoutParams(layoutParams);
        fouVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.syt = fouVar;
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar2 = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        fouVar2.setLayoutParams(layoutParams2);
        fouVar2.setVisibility(8);
        fouVar2.setBackground(com.bytedance.sdk.component.utils.uml.bob(context, "tt_new_play_video"));
        this.nn = fouVar2;
        rjoVar.addView(fouVar);
        rjoVar.addView(fouVar2);
        return rjoVar;
    }

    private void kq(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public boolean kq(long j, boolean z2, boolean z3) {
        boolean zKq = false;
        this.wcx.setVisibility(0);
        this.ha = j;
        if (!ktb()) {
            return true;
        }
        this.oq.kq(false);
        uml umlVar = this.kq;
        if (umlVar != null && umlVar.job() != null) {
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.kq.mku()).bob(), this.kq);
            oqVarKq.oq(this.kq.dra());
            oqVarKq.oq(this.wcx.getWidth());
            oqVarKq.bob(this.wcx.getHeight());
            oqVarKq.bob(this.kq.jnr());
            oqVarKq.kq(j);
            oqVarKq.kq(dgq());
            kq(oqVarKq);
            if (z3) {
                this.oq.oq(oqVarKq);
                return true;
            }
            zKq = this.oq.kq(oqVarKq);
        }
        if (((j > 0 && !z2 && !z3) || (j > 0 && z2)) && this.oq != null) {
            nze.kq kqVar = new nze.kq();
            kqVar.oq(this.oq.rhi());
            kqVar.fou(this.oq.dgq());
            kqVar.bob(this.oq.rjo());
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.oq(this.oq.vvw(), kqVar);
        }
        return zKq;
    }

    public void oq(boolean z2) {
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.oq(z2);
            csi csiVarVvw = this.oq.vvw();
            if (csiVarVvw != null) {
                csiVarVvw.oq();
                View viewBob = csiVarVvw.bob();
                if (viewBob != null) {
                    if (viewBob.getParent() != null) {
                        ((ViewGroup) viewBob.getParent()).removeView(viewBob);
                    }
                    viewBob.setVisibility(0);
                    addView(viewBob);
                    csiVarVvw.kq(this.kq, new WeakReference<>(this.sns), false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        if (message.what == 1) {
            nb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2, int i) {
        if (this.kq == null || this.oq == null) {
            return;
        }
        boolean zEbt = ebt();
        ibd();
        if (zEbt && this.oq.wki()) {
            this.oq.wki();
            oq(true);
            fou();
            return;
        }
        if (z2 && this.ou && !this.oq.wki() && !this.oq.uml()) {
            if (this.oq.ubx() != null && this.oq.ubx().rjo()) {
                if (this.gm || i == 1) {
                    bob bobVar = this.oq;
                    if (bobVar != null) {
                        kq(bobVar.nb(), "changeVideoStatus");
                    }
                    if ("ALP-AL00".equals(this.nz)) {
                        this.oq.bob();
                    } else {
                        if (!dgq.oq().nze()) {
                            zEbt = true;
                        }
                        this.oq.rjo(zEbt);
                    }
                    kq(false);
                    com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob interfaceC0005bob = this.wol;
                    if (interfaceC0005bob != null) {
                        interfaceC0005bob.i_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.gm && this.oq.ubx() == null) {
                if (!this.wee.get()) {
                    this.wee.set(true);
                }
                this.wbn.set(false);
                mq();
                return;
            }
            return;
        }
        if (this.oq.ubx() == null || !this.oq.ubx().rhi()) {
            return;
        }
        this.oq.oq();
        kq(true);
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob interfaceC0005bob2 = this.wol;
        if (interfaceC0005bob2 != null) {
            interfaceC0005bob2.h_();
        }
    }

    public void kq(boolean z2, String str) {
        if (nb.oq(this.vvw)) {
            z2 = true;
        }
        this.fou = z2;
        bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.kq(z2, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.bob.kq
    public void kq(int i) {
        oq();
    }

    public void kq(boolean z2) {
        if (this.dgq == null) {
            this.dgq = new ImageView(getContext());
            if (dgq.oq().mxq() != null) {
                this.dgq.setImageBitmap(dgq.oq().mxq());
            } else {
                this.dgq.setImageResource(com.bytedance.sdk.component.utils.uml.fou(sns.kq(), "tt_new_play_video"));
            }
            this.dgq.setScaleType(ImageView.ScaleType.FIT_XY);
            int iOq = bss.oq(getContext(), this.wki);
            int iOq2 = bss.oq(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iOq, iOq);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iOq2;
            layoutParams.bottomMargin = iOq2;
            this.wcx.addView(this.dgq, layoutParams);
            this.dgq.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.rhi.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    rhi.this.nze();
                }
            });
        }
        if (z2) {
            this.dgq.setVisibility(0);
        } else {
            this.dgq.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.vvw.rhi kq(List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.oq != null) {
            return this.oq.kq(this, list);
        }
        return null;
    }

    private void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        try {
            if (this.kq.ns()) {
                bobVar.kq(this.nb);
            }
        } catch (Throwable unused) {
        }
    }
}
