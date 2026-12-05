package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.kq.ubx;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.core.fax;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.ebt;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.ibd;
import com.bytedance.sdk.openadsdk.core.model.ktb;
import com.bytedance.sdk.openadsdk.core.model.ou;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.mq;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends com.bytedance.sdk.openadsdk.activity.bob implements Handler.Callback {
    private int bss;
    private final TopLayoutDislike2 dgq;
    private rhi ea;
    private boolean ebt;
    private final boolean fax;
    private int fgm;
    private final ArrayList<Message> gm;
    private boolean ha;
    private int ibd;
    private int jhe;
    private boolean jq;
    private com.bytedance.sdk.openadsdk.activity.oq.csi ktb;
    private JSONObject ls;
    private boolean mq;
    private final boolean mxq;
    private boolean nb;
    private final Handler nn;
    private com.bytedance.sdk.openadsdk.activity.csi nz;
    private final boolean nze;
    private int ou;
    private long oxe;
    private long pfu;
    private boolean pms;
    private boolean qip;
    private final RecyclerView rhi;
    private final kq rjo;
    private boolean rs;
    private JSONObject rz;
    private final HashSet<Integer> sns;
    private final HashSet<String> suf;
    private final LinearLayoutManager syt;
    private boolean syw;
    private boolean tvh;
    private boolean uaj;
    private final FrameLayout ubx;
    private long ui;
    private int uml;
    private final boolean vvw;
    private FrameLayout wbn;
    private final PAGLogoView wcx;
    private JSONObject wee;
    private int wf;
    private final AtomicBoolean wki;
    private ou.kq wol;
    private boolean xk;
    private int xn;
    private Message xp;
    private boolean ye;
    private View ysx;
    private boolean yyl;
    private syt zfx;

    public static class bob extends csi {
        private final TextView kq;

        public bob(@NonNull View view) {
            super(view);
            com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(view.getContext());
            this.kq = sytVar;
            sytVar.setTextColor(Color.parseColor("#99FFFFFF"));
            sytVar.setTextSize(14.0f);
            sytVar.setGravity(17);
            sytVar.setPadding(0, 24, 0, 24);
            ((FrameLayout) view).addView(sytVar, new FrameLayout.LayoutParams(-1, -2));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.fou.csi
        public void kq(fou fouVar, C0051fou c0051fou, int i) {
            this.kq.setText(c0051fou.bob);
        }
    }

    public static abstract class csi extends RecyclerView.ViewHolder {
        public csi(@NonNull View view) {
            super(view);
        }

        public abstract void kq(fou fouVar, C0051fou c0051fou, int i);
    }

    public static class oq extends csi {
        private com.bytedance.sdk.openadsdk.activity.kq bob;
        private final kq kq;
        private final com.bytedance.sdk.openadsdk.component.reward.view.oq oq;

        public oq(kq kqVar, @NonNull View view) {
            super(view);
            this.kq = kqVar;
            this.oq = (com.bytedance.sdk.openadsdk.component.reward.view.oq) view;
        }

        public syt kq() {
            return this.bob;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.fou.csi
        public void kq(fou fouVar, C0051fou c0051fou, int i) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            Activity activity = fouVar.kq;
            if (com.bytedance.sdk.component.utils.oq.kq(activity)) {
                return;
            }
            uml umlVar = c0051fou.oq;
            com.bytedance.sdk.openadsdk.activity.kq kqVar = this.bob;
            if (kqVar != null) {
                if (kq(kqVar, umlVar)) {
                    this.bob.kq(umlVar, bindingAdapterPosition, i);
                } else {
                    this.kq.kq(this, false);
                }
            }
            com.bytedance.sdk.openadsdk.activity.oq oqVar = fouVar.fou;
            if (this.bob == null) {
                this.bob = umlVar.aa() ? new rjo(oqVar, umlVar, bindingAdapterPosition, i, false) : new com.bytedance.sdk.openadsdk.activity.rhi(oqVar, umlVar, bindingAdapterPosition, i, false);
            }
            com.bytedance.sdk.openadsdk.activity.oq.csi csiVar = new com.bytedance.sdk.openadsdk.activity.oq.csi(1, null);
            csiVar.fou = fouVar.ha;
            this.bob.oq(activity, csiVar);
            this.kq.kq(this.bob);
            com.bytedance.sdk.openadsdk.component.reward.view.syt sytVarKq = this.bob.kq();
            if (sytVarKq == null) {
                return;
            }
            ViewParent parent = sytVarKq.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(sytVarKq);
            }
            if (!fouVar.nze) {
                float fByj = umlVar.byj();
                if (fByj > 0.0f) {
                    this.oq.setWidthAndHeightRatio(fByj);
                } else {
                    this.oq.setWidthOrHeightInParentRatio(0.8f);
                }
            }
            this.oq.kq(sytVarKq, new FrameLayout.LayoutParams(-1, -1));
            this.oq.setScene(this.bob);
        }

        private boolean kq(syt sytVar, uml umlVar) {
            ktb ktbVarYo;
            if (sytVar.ktb() && (ktbVarYo = sytVar.rhi.yo()) != null) {
                ktb ktbVarYo2 = umlVar.yo();
                if (TextUtils.equals(ktbVarYo.kq(), ktbVarYo2.kq()) && TextUtils.equals(ktbVarYo.oq(), ktbVarYo2.oq()) && sytVar.wf()) {
                    return true;
                }
            }
            return false;
        }

        public void kq(boolean z2) {
            com.bytedance.sdk.openadsdk.activity.kq kqVar = this.bob;
            if (kqVar == null) {
                return;
            }
            kqVar.rhi(z2);
            this.bob.gm();
            if (!z2) {
                this.bob = null;
            }
            this.oq.kq();
        }
    }

    public static abstract class rhi implements Runnable {
        private long bob;
        private long csi;
        private long fou;
        private final Handler kq = new Handler(Looper.getMainLooper());
        private final long oq;

        public rhi(long j) {
            this.oq = j;
        }

        public void bob() {
            long j = this.oq - this.fou;
            if (j < 0) {
                return;
            }
            this.kq.removeCallbacks(this);
            this.kq.postDelayed(this, j);
            this.bob = SystemClock.elapsedRealtime();
        }

        public void csi() {
            this.kq.postDelayed(this, this.oq);
            this.bob = SystemClock.elapsedRealtime();
        }

        public void fou() {
            this.kq.removeCallbacks(this);
        }

        public abstract void kq();

        public void oq() {
            this.kq.removeCallbacks(this);
            if (this.csi > this.bob) {
                return;
            }
            this.fou += SystemClock.elapsedRealtime() - this.bob;
            this.csi = SystemClock.elapsedRealtime();
        }

        public long rhi() {
            long jElapsedRealtime;
            long j;
            if (this.bob > this.csi) {
                jElapsedRealtime = this.oq - (SystemClock.elapsedRealtime() - this.bob);
                j = this.fou;
            } else {
                jElapsedRealtime = this.oq;
                j = this.fou;
            }
            long j2 = jElapsedRealtime - j;
            if (j2 < 0) {
                return 0L;
            }
            return j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            kq();
        }
    }

    public fou(final Activity activity, final uml umlVar, final com.bytedance.sdk.openadsdk.activity.oq oqVar) {
        ou ouVarVvw;
        super(activity, umlVar, oqVar);
        this.nn = new Handler(Looper.getMainLooper(), this);
        boolean z2 = false;
        this.wki = new AtomicBoolean(false);
        this.suf = new HashSet<>();
        this.sns = new HashSet<>();
        this.gm = new ArrayList<>();
        this.jhe = 5;
        this.uml = 3;
        this.fgm = -1;
        int i = 1;
        this.ktb = new com.bytedance.sdk.openadsdk.activity.oq.csi(1, null);
        boolean z3 = umlVar.ui() == 44;
        this.nze = z3;
        boolean zAa = umlVar.aa();
        this.vvw = zAa;
        this.mxq = ubx.kq(activity, umlVar) == 1;
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(activity) { // from class: com.bytedance.sdk.openadsdk.activity.fou.1
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                fou.this.ls = null;
                try {
                    return super.dispatchTouchEvent(motionEvent);
                } catch (Exception unused) {
                    return false;
                }
            }
        };
        this.ubx = bobVar;
        if (Build.VERSION.SDK_INT >= 35) {
            bobVar.setFitsSystemWindows(true);
        }
        activity.setContentView(bobVar);
        this.csi = String.valueOf(activity.hashCode());
        com.bytedance.sdk.openadsdk.core.model.kq kqVarFou = umlVar.fou();
        if (kqVarFou != null && (ouVarVvw = kqVarFou.vvw()) != null) {
            this.yyl = ouVarVvw.nze();
            this.wol = ouVarVvw.rhi();
            int iMax = Math.max(0, ouVarVvw.dgq());
            this.wf = iMax;
            this.xn = iMax;
            this.rs = ouVarVvw.suf();
            this.ebt = ouVarVvw.ubx();
            this.ou = ouVarVvw.syt();
            this.wee = ouVarVvw.vvw();
            this.nb = ouVarVvw.nn();
            this.mq = ouVarVvw.kq();
            this.tvh = this.ou > 0;
            this.jhe = ouVarVvw.fou();
            this.uml = ouVarVvw.csi();
            this.ls = ouVarVvw.oq();
            this.rz = ouVarVvw.bob();
            if (!this.ebt) {
                this.yyl = false;
            }
        }
        if (zAa) {
            int iRhg = umlVar.rhg();
            this.ibd = (int) ((1.0f - (Math.max(0, Math.min(100, iRhg < 0 ? sns.fou().ebt(String.valueOf(umlVar.tt())).rhi : iRhg)) / 100.0f)) * this.wf);
        }
        View recyclerView = new RecyclerView(activity);
        this.rhi = recyclerView;
        ou.kq kqVar = this.wol;
        if (kqVar != null) {
            int iBob = kqVar.bob();
            int iFou = this.wol.fou();
            if (iBob > 0 || iFou > 0) {
                recyclerView.setPadding(bss.oq(activity, iBob), 0, bss.oq(activity, iFou), 0);
            }
            int iOq = this.wol.oq();
            int iKq = this.wol.kq();
            int iCsi = this.wol.csi();
            if (iOq > 0 || iCsi > 0 || iKq > 0) {
                final int iOq2 = bss.oq(activity, iOq);
                final int iOq3 = bss.oq(activity, iKq);
                final int iOq4 = bss.oq(activity, iCsi);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.sdk.openadsdk.activity.fou.12
                    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView2, @NonNull RecyclerView.State state) {
                        int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                        int itemCount = recyclerView2.getAdapter().getItemCount();
                        if (childAdapterPosition == 0) {
                            rect.top = iOq2;
                        } else {
                            rect.top = iOq4 / 2;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom = iOq3;
                        } else {
                            rect.bottom = iOq4 / 2;
                        }
                    }
                });
            }
        }
        bobVar.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(activity);
        this.dgq = topLayoutDislike2;
        bobVar.addView(topLayoutDislike2, new FrameLayout.LayoutParams(-1, -2));
        topLayoutDislike2.load(umlVar);
        topLayoutDislike2.setShowDislike(true);
        topLayoutDislike2.setShowSound(true);
        boolean zSns = sns.fou().sns(String.valueOf(umlVar.tt()));
        this.ha = zSns;
        topLayoutDislike2.setSoundMute(zSns);
        topLayoutDislike2.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.activity.fou.13
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                oqVar.rjo();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                uml umlVar2 = umlVar;
                com.bytedance.sdk.openadsdk.fou.bob.kq("skip", umlVar2, umlVar2.csi(), (Map<String, Object>) null);
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = umlVar.ovs();
                if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                    fouVarKq.rhi(0L);
                    fouVarKq.csi(0L);
                }
                fou.this.ou();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                if (fou.this.zfx != null) {
                    fou.this.zfx.e_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                if (fou.this.zfx != null) {
                    fou.this.zfx.kq(str);
                    fou fouVar = fou.this;
                    fouVar.ha = !fouVar.ha;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity, i, z2) { // from class: com.bytedance.sdk.openadsdk.activity.fou.14
            public void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
                super.calculateExtraLayoutSpace(state, iArr);
                int height = fou.this.rhi.getHeight();
                iArr[0] = height;
                iArr[1] = height;
            }
        };
        this.syt = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        kq kqVar2 = new kq(this, umlVar.pcz());
        this.rjo = kqVar2;
        recyclerView.setAdapter(kqVar2);
        if (!this.tvh && !this.nb) {
            kqVar2.kq(com.bytedance.sdk.component.utils.uml.kq(activity, "tt_list_end_tip"));
        }
        if (z3) {
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
        } else if (this.ebt) {
            new com.bytedance.sdk.openadsdk.component.reward.view.kq().attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.sdk.openadsdk.activity.fou.15
            private int csi;
            private final Rect bob = new Rect();
            private int fou = -1;

            /* JADX WARN: Code duplicated, block: B:22:0x006b  */
            /* JADX WARN: Code duplicated, block: B:24:0x0079  */
            /* JADX WARN: Code duplicated, block: B:26:0x0081  */
            /* JADX WARN: Code duplicated, block: B:29:0x008c  */
            /* JADX WARN: Code duplicated, block: B:37:0x008e A[SYNTHETIC] */
            private void kq() {
                int iFou2;
                View viewFindViewByPosition;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                oq oqVar2;
                if (fou.this.mq && (iFou2 = fou.this.rjo.fou()) != 0) {
                    int iFindFirstVisibleItemPosition = fou.this.syt.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = fou.this.syt.findLastVisibleItemPosition();
                    if (iFindLastVisibleItemPosition % iFou2 > this.fou) {
                        for (int i2 = iFindFirstVisibleItemPosition; i2 <= iFindLastVisibleItemPosition; i2++) {
                            int i3 = i2 % iFou2;
                            if (i3 > this.fou) {
                                if ((i2 == iFindFirstVisibleItemPosition || i2 == iFindLastVisibleItemPosition) && (viewFindViewByPosition = fou.this.syt.findViewByPosition(i2)) != null) {
                                    this.bob.setEmpty();
                                    viewFindViewByPosition.getGlobalVisibleRect(this.bob);
                                    int height = viewFindViewByPosition.getHeight();
                                    if (height > 0 && (this.bob.height() * 1.0f) / height >= 0.5f) {
                                        viewHolderFindViewHolderForAdapterPosition = fou.this.rhi.findViewHolderForAdapterPosition(i2);
                                        if (viewHolderFindViewHolderForAdapterPosition instanceof oq) {
                                            oqVar2 = (oq) viewHolderFindViewHolderForAdapterPosition;
                                            if (oqVar2.bob != null) {
                                                oqVar2.bob.ui();
                                            }
                                        }
                                        if (i3 > this.fou) {
                                            this.fou = i3;
                                        }
                                    }
                                } else {
                                    viewHolderFindViewHolderForAdapterPosition = fou.this.rhi.findViewHolderForAdapterPosition(i2);
                                    if (viewHolderFindViewHolderForAdapterPosition instanceof oq) {
                                        oqVar2 = (oq) viewHolderFindViewHolderForAdapterPosition;
                                        if (oqVar2.bob != null) {
                                            oqVar2.bob.ui();
                                        }
                                    }
                                    if (i3 > this.fou) {
                                        this.fou = i3;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            public void onScrollStateChanged(@NonNull RecyclerView recyclerView2, int i2) {
                super.onScrollStateChanged(recyclerView2, i2);
                if (com.bytedance.sdk.component.utils.oq.kq(activity)) {
                    return;
                }
                int iFindFirstCompletelyVisibleItemPosition = fou.this.syt.findFirstCompletelyVisibleItemPosition();
                fou.this.syt.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = fou.this.syt.findLastVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition < 0) {
                    return;
                }
                if (i2 == 0 && iFindFirstCompletelyVisibleItemPosition != fou.this.fgm) {
                    boolean z4 = iFindFirstCompletelyVisibleItemPosition == fou.this.bss;
                    fou fouVar = fou.this;
                    fouVar.kq(iFindFirstCompletelyVisibleItemPosition, fouVar.yyl && z4);
                    if (fou.this.yyl && !z4 && fou.this.rs) {
                        fou.this.yyl = false;
                    }
                    if (fou.this.ea != null) {
                        fou.this.ea.fou();
                        fou.this.ea = null;
                    }
                }
                if (i2 == 0) {
                    fou.this.bss = -1;
                }
                if (!fou.this.tvh || fou.this.ou <= 0 || iFindLastVisibleItemPosition < fou.this.rjo.kq() - fou.this.ou) {
                    return;
                }
                fou.this.jhe();
            }

            public void onScrolled(@NonNull RecyclerView recyclerView2, int i2, int i3) {
                super.onScrolled(recyclerView2, i2, i3);
                if (i3 == 0 || com.bytedance.sdk.component.utils.oq.kq(activity)) {
                    return;
                }
                kq();
                int iFindLastVisibleItemPosition = fou.this.syt.findLastVisibleItemPosition();
                if (i3 > 0 && fou.this.tvh && fou.this.ou > 0 && iFindLastVisibleItemPosition >= fou.this.rjo.kq() - fou.this.ou) {
                    fou.this.jhe();
                }
                if (this.csi != iFindLastVisibleItemPosition) {
                    this.csi = iFindLastVisibleItemPosition;
                    if (!fou.this.sns.isEmpty() && fou.this.sns.contains(Integer.valueOf(iFindLastVisibleItemPosition))) {
                        fou.this.sns.remove(Integer.valueOf(iFindLastVisibleItemPosition));
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition instanceof oq) {
                            oq oqVar2 = (oq) viewHolderFindViewHolderForAdapterPosition;
                            oqVar2.bob.csi(true);
                            oqVar2.bob.rs();
                            return;
                        }
                        return;
                    }
                    if (fou.this.jq) {
                        fou.this.jq = false;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition2 instanceof oq) {
                            oq oqVar3 = (oq) viewHolderFindViewHolderForAdapterPosition2;
                            if (oqVar3.bob != null) {
                                oqVar3.bob.csi(true);
                                oqVar3.bob.ibd();
                            }
                        }
                    }
                }
            }
        });
        zfx();
        final int iMq = mq();
        recyclerView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.fou.16
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.oq.kq(activity)) {
                    return;
                }
                fou.this.kq(iMq, true);
            }
        });
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(activity, umlVar);
        this.wcx = pAGLogoViewCreatePAGLogoViewByMaterial;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = bss.oq(activity, 16.0f);
        bobVar.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams);
        pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.fou.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = view.getContext();
                uml umlVar2 = umlVar;
                TTWebsiteActivity.kq(context, umlVar2, umlVar2.csi());
            }
        });
        this.fax = com.bytedance.sdk.openadsdk.jhe.kq.kq("draw_feed_item_reuse", 0) == 1;
    }

    private void ebt() {
        FrameLayout frameLayout = this.wbn;
        if (frameLayout == null) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.wbn);
        }
        this.wbn = null;
        syt sytVar = this.zfx;
        if (sytVar instanceof com.bytedance.sdk.openadsdk.activity.kq) {
            ((com.bytedance.sdk.openadsdk.activity.kq) sytVar).fgm();
        }
        wf();
        Message message = this.xp;
        if (message != null) {
            handleMessage(message);
            this.xp = null;
        }
    }

    private void fgm() {
        if (this.wbn != null || this.ls == null || this.xk) {
            return;
        }
        this.syw = true;
        this.wbn = new com.bytedance.sdk.openadsdk.core.rhi.bob(this.kq) { // from class: com.bytedance.sdk.openadsdk.activity.fou.10
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                fou.this.nn.removeMessages(4);
                fou.this.nn.sendEmptyMessage(4);
                try {
                    return super.dispatchTouchEvent(motionEvent);
                } catch (Exception unused) {
                    return false;
                }
            }
        };
        View view = this.ysx;
        if (view != null && view.getParent() == null) {
            this.wbn.addView(this.ysx, new FrameLayout.LayoutParams(-1, -1));
        }
        this.ubx.addView(this.wbn, new FrameLayout.LayoutParams(-1, -1));
        this.nn.sendEmptyMessageDelayed(4, ((long) this.uml) * 1000);
        syt sytVar = this.zfx;
        if (sytVar instanceof com.bytedance.sdk.openadsdk.activity.kq) {
            ((com.bytedance.sdk.openadsdk.activity.kq) sytVar).ha();
        }
        xn();
    }

    private void ha() {
        if (this.ls == null) {
            return;
        }
        new com.bytedance.sdk.openadsdk.core.ubx.dgq.kq(this.kq).kq(this.ls, com.bytedance.sdk.openadsdk.core.dgq.kq.oq.oq(), this.rz, new com.bytedance.sdk.openadsdk.core.ubx.rjo.fou() { // from class: com.bytedance.sdk.openadsdk.activity.fou.9
            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.fou
            public void kq(int i, String str) {
                fou.this.xk = true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.fou
            public void kq(com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
                View viewUbx = bobVar.ubx();
                ViewGroup viewGroup = (ViewGroup) viewUbx.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewUbx);
                }
                fou.this.ysx = viewUbx;
                if (fou.this.wbn != null) {
                    fou.this.wbn.addView(viewUbx, new FrameLayout.LayoutParams(-1, -1));
                }
            }
        });
    }

    private void ibd() {
        syt sytVar;
        if (!this.vvw || this.fou.mxq() || (sytVar = this.zfx) == null) {
            return;
        }
        sytVar.oxe();
    }

    private boolean ktb() {
        FrameLayout frameLayout = this.wbn;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    private void rs() {
        if (this.syw || this.ls == null) {
            return;
        }
        this.nn.removeMessages(3);
        this.nn.sendEmptyMessageDelayed(3, ((long) this.jhe) * 1000);
    }

    private void wf() {
        if (this.ui != 0) {
            syt sytVar = this.zfx;
            if (sytVar != null && ha.oq(sytVar.rhi)) {
                int iCurrentTimeMillis = this.wf - ((int) ((System.currentTimeMillis() - this.ui) / 1000));
                this.wf = iCurrentTimeMillis;
                if (iCurrentTimeMillis < 0) {
                    this.wf = 0;
                }
            }
            this.ui = 0L;
        }
        if (this.wf >= 0) {
            this.nn.removeMessages(1);
            this.nn.sendEmptyMessage(1);
        }
        rhi rhiVar = this.ea;
        if (rhiVar != null) {
            rhiVar.bob();
        }
    }

    private void xn() {
        if (this.uaj) {
            this.ui = System.currentTimeMillis();
        }
        this.nn.removeMessages(1);
        rhi rhiVar = this.ea;
        if (rhiVar != null) {
            rhiVar.oq();
        }
    }

    private void zfx() {
        ou ouVarVvw;
        com.bytedance.sdk.openadsdk.core.model.kq kqVarFou = this.oq.fou();
        if (kqVarFou == null || (ouVarVvw = kqVarFou.vvw()) == null || TextUtils.isEmpty(ouVarVvw.rjo())) {
            return;
        }
        this.nz = new com.bytedance.sdk.openadsdk.activity.csi(this.fou, this.oq, -1, 1, false, false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void gm() {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (this.pms) {
            this.gm.add(this.nn.obtainMessage(message.what, message.arg1, message.arg2, message.obj));
            return false;
        }
        int i = message.what;
        if (i == 1) {
            int i2 = this.wf;
            if (i2 > 0) {
                if (i2 <= this.ibd) {
                    ibd();
                }
                int i3 = this.xn;
                int i4 = (int) ((((double) (i3 - this.wf)) * 100.0d) / ((double) i3));
                TopLayoutDislike2 topLayoutDislike2 = this.dgq;
                StringBuilder sb = new StringBuilder();
                int i5 = this.wf;
                this.wf = i5 - 1;
                sb.append(i5);
                sb.append("s");
                topLayoutDislike2.setCountDownFor1InN(sb.toString(), i4);
                if (this.wf >= 0) {
                    this.nn.removeMessages(message.what);
                    this.nn.sendEmptyMessageDelayed(message.what, 1000L);
                }
            } else {
                ibd();
                if (fou()) {
                    this.dgq.showSkipButton();
                } else {
                    this.dgq.showCloseButton();
                }
            }
        } else if (i == 3) {
            fgm();
        } else if (i == 4) {
            ebt();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public com.bytedance.sdk.openadsdk.component.reward.top.bob vvw() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void wcx() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jhe() {
        if (this.wki.compareAndSet(false, true)) {
            AdSlot adSlotClh = this.oq.clh();
            ibd ibdVar = new ibd();
            ibdVar.rhi = true;
            if (this.oq.zp() != null || this.oq.yo() != null) {
                ibdVar.dgq = 2;
            }
            ibdVar.rjo = this.wee;
            this.rjo.kq(com.bytedance.sdk.component.utils.uml.kq(this.kq, "tt_loading_more"));
            if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
                sns.bob().kq(adSlotClh, ibdVar, this.oq.uc(), (fax) new mq() { // from class: com.bytedance.sdk.openadsdk.activity.fou.18
                    @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                    public void kq(int i, String str) {
                        fou.this.kq(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                        fou.this.kq(kqVar, bobVar);
                    }
                });
            } else {
                sns.bob().kq(adSlotClh, ibdVar, this.oq.uc(), new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.activity.fou.19
                    @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                    public void kq(int i, String str) {
                        fou.this.kq(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                        fou.this.kq(kqVar, bobVar);
                    }
                });
            }
        }
    }

    private int mq() {
        if (!this.nb || this.rjo.bob() || this.wki.get() || this.tvh) {
            return 0;
        }
        int iKq = kq(this.fgm, this.rjo.fou(), 1073741823);
        this.rjo.kq(this.fgm, iKq);
        if (this.fgm < 0) {
            this.rhi.scrollToPosition(iKq);
        } else {
            this.fgm = iKq;
        }
        return iKq;
    }

    private void nb() {
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.fou.5
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.oq.kq(fou.this.kq)) {
                    return;
                }
                fou.this.wki.set(false);
                if (!fou.this.nb) {
                    fou.this.rjo.kq(com.bytedance.sdk.component.utils.uml.kq(sns.kq(), "tt_list_end_tip"));
                } else {
                    fou.this.rjo.kq("");
                    fou.this.uml();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ou() {
        com.bytedance.sdk.openadsdk.activity.csi csiVar = this.nz;
        if (csiVar == null || !csiVar.nb()) {
            this.fou.rjo();
            return;
        }
        oq(this.nz);
        this.ubx.removeView(this.rhi);
        this.dgq.setVisibility(8);
        this.wcx.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uml() {
        if (this.tvh) {
            return;
        }
        if (this.nb) {
            mq();
        } else {
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.fou.2
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.component.utils.oq.kq(fou.this.kq)) {
                        return;
                    }
                    fou.this.rjo.kq(com.bytedance.sdk.component.utils.uml.kq(sns.kq(), "tt_list_end_tip"));
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public boolean csi() {
        return this.ha;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    /* JADX INFO: renamed from: fax, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.openadsdk.activity.kq wki() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.rhi.findViewHolderForAdapterPosition(this.fgm + 1);
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof oq)) {
            return null;
        }
        syt sytVarKq = ((oq) viewHolderFindViewHolderForAdapterPosition).kq();
        if (sytVarKq instanceof com.bytedance.sdk.openadsdk.activity.kq) {
            return (com.bytedance.sdk.openadsdk.activity.kq) sytVarKq;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void mxq() {
        if (this.ye) {
            return;
        }
        this.ye = true;
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.oxe;
        long jCurrentTimeMillis = System.currentTimeMillis();
        uml umlVar = this.oq;
        com.bytedance.sdk.openadsdk.fou.bob.kq(jCurrentTimeMillis, umlVar, umlVar.csi(), "first_ad_loaded", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.fou.11
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", jElapsedRealtime);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public int nn() {
        return this.suf.size();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public List<uml> nze() {
        return this.rjo.csi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void sns() {
        super.sns();
        this.uaj = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public int syt() {
        return this.wf;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public syt ubx() {
        return this.zfx;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.fou$fou, reason: collision with other inner class name */
    public static class C0051fou {
        public String bob;
        public int kq = 0;
        public uml oq;

        public C0051fou(uml umlVar) {
            this.oq = umlVar;
        }

        public C0051fou(String str) {
            this.bob = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(syt sytVar) {
        syt sytVar2 = this.zfx;
        if (sytVar != sytVar2) {
            return;
        }
        if (this.yyl) {
            if (this.fgm < this.rjo.kq() - 1) {
                int i = this.fgm + 1;
                this.bss = i;
                if (this.nze) {
                    this.rhi.smoothScrollToPosition(i);
                } else {
                    oq(i);
                }
            } else {
                this.bss = 0;
                this.rhi.scrollToPosition(0);
                this.rhi.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.fou.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.bytedance.sdk.component.utils.oq.kq(fou.this.kq)) {
                            return;
                        }
                        fou fouVar = fou.this;
                        fouVar.kq(fouVar.bss, true);
                    }
                });
            }
        } else if (this.qip) {
            sytVar2.bob();
        } else {
            sytVar2.yyl();
        }
        this.ea = null;
        this.qip = false;
    }

    private void oq(syt sytVar) {
        for (syt sytVar2 : this.rjo.oq()) {
            if (sytVar2 != sytVar) {
                sytVar2.kq(this.zfx, sytVar, this.ktb);
            }
        }
        com.bytedance.sdk.openadsdk.activity.csi csiVar = this.nz;
        if (csiVar != null && csiVar != sytVar) {
            csiVar.kq(this.zfx, sytVar, this.ktb);
        }
        syt sytVar3 = this.zfx;
        this.zfx = sytVar;
        if (sytVar3 != null) {
            sytVar3.vvw = false;
            sytVar3.suf();
            sytVar3.fou();
        }
        sytVar.vvw = true;
        sytVar.oq(this.kq, new com.bytedance.sdk.openadsdk.activity.oq.csi(1, null));
        com.bytedance.sdk.openadsdk.component.reward.view.syt sytVarKq = sytVar.kq();
        if (sytVarKq.getVisibility() != 0) {
            sytVarKq.setVisibility(0);
        }
        if (sytVarKq.getParent() == null) {
            this.ubx.addView(sytVarKq, new FrameLayout.LayoutParams(-1, -1));
        }
        this.fou.oq(sytVar);
        if (sytVar.f_() != this.ha) {
            sytVar.kq("card_sync");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public boolean fou() {
        return this.nz != null;
    }

    public static class kq extends RecyclerView.Adapter<csi> {
        private final fou bob;
        private boolean csi;
        private boolean fou;
        private final ArrayList<C0051fou> kq = new ArrayList<>();
        private final ArrayList<syt> oq = new ArrayList<>();

        public kq(fou fouVar, List<uml> list) {
            this.bob = fouVar;
            for (int i = 0; i < list.size(); i++) {
                uml umlVar = list.get(i);
                if (umlVar != null && fouVar != null) {
                    umlVar.nz(fouVar.csi);
                }
                this.kq.add(new C0051fou(umlVar));
            }
        }

        /* JADX INFO: renamed from: bob, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(@NonNull csi csiVar) {
            super.onViewRecycled(csiVar);
            if (csiVar instanceof oq) {
                oq oqVar = (oq) csiVar;
                com.bytedance.sdk.openadsdk.activity.kq kqVar = oqVar.bob;
                if (!this.bob.fax) {
                    kq(oqVar, false);
                    return;
                }
                boolean zOq = oq(kqVar);
                if (kqVar != null) {
                    kq(oqVar, zOq);
                }
            }
        }

        public List<uml> csi() {
            ArrayList arrayList = new ArrayList();
            for (C0051fou c0051fou : this.kq) {
                if (c0051fou.kq == 0) {
                    arrayList.add(c0051fou.oq);
                }
            }
            return arrayList;
        }

        public int fou() {
            return this.fou ? this.kq.size() - 1 : this.kq.size();
        }

        public int getItemCount() {
            if (this.csi) {
                return Integer.MAX_VALUE;
            }
            return this.kq.size();
        }

        public int getItemViewType(int i) {
            C0051fou c0051fou = this.kq.get(i % this.kq.size());
            if (c0051fou.kq != 0) {
                return -1;
            }
            ktb ktbVarYo = c0051fou.oq.yo();
            if (ktbVarYo == null) {
                return 1;
            }
            return (ktbVarYo.kq() + ktbVarYo.oq()).hashCode();
        }

        @NonNull
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public csi onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            if (i == -1) {
                com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(viewGroup.getContext());
                bobVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                return new bob(bobVar);
            }
            com.bytedance.sdk.openadsdk.component.reward.view.oq oqVar = new com.bytedance.sdk.openadsdk.component.reward.view.oq(viewGroup.getContext(), this.bob.mxq, this.bob.nze, bss.oq(viewGroup.getContext(), 10.0f));
            oqVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return new oq(this, oqVar);
        }

        /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(@NonNull csi csiVar) {
            com.bytedance.sdk.openadsdk.activity.kq kqVar;
            super.onViewDetachedFromWindow(csiVar);
            if (!(csiVar instanceof oq) || (kqVar = ((oq) csiVar).bob) == null) {
                return;
            }
            kqVar.ou().mq.wbn();
        }

        private boolean oq(syt sytVar) {
            return sytVar != null && sytVar.ktb();
        }

        public ArrayList<syt> oq() {
            return this.oq;
        }

        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull csi csiVar, int i) {
            if (i >= this.kq.size()) {
                i %= this.kq.size();
            }
            csiVar.kq(this.bob, this.kq.get(i), i);
        }

        public boolean bob() {
            return this.csi;
        }

        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onViewAttachedToWindow(@NonNull csi csiVar) {
            super.onViewAttachedToWindow(csiVar);
        }

        public int kq() {
            int itemCount = getItemCount();
            return this.fou ? itemCount - 1 : itemCount;
        }

        public void kq(String str) {
            int size = this.kq.size();
            C0051fou c0051fou = size > 0 ? this.kq.get(size - 1) : null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (c0051fou == null || c0051fou.kq != 1) {
                if (zIsEmpty) {
                    return;
                }
                this.kq.add(new C0051fou(str));
                notifyItemInserted(size);
                this.fou = true;
                return;
            }
            if (!zIsEmpty) {
                c0051fou.bob = str;
                notifyItemChanged(size - 1);
            } else {
                this.kq.remove(c0051fou);
                notifyItemRemoved(size - 1);
                this.fou = false;
            }
        }

        public void kq(syt sytVar) {
            this.oq.add(sytVar);
        }

        public void kq(List<uml> list) {
            fou fouVar;
            int size = this.kq.size();
            if (this.fou) {
                size--;
            }
            for (int i = 0; i < list.size(); i++) {
                uml umlVar = list.get(i);
                if (umlVar != null && (fouVar = this.bob) != null) {
                    umlVar.nz(fouVar.csi);
                }
                this.kq.add(size + i, new C0051fou(umlVar));
                umlVar.kmo();
            }
            notifyItemRangeInserted(size, list.size());
        }

        public void kq(int i, int i2) {
            if (this.csi) {
                return;
            }
            this.csi = true;
            if (i < 0) {
                i = 0;
            }
            int size = this.kq.size();
            notifyItemRangeInserted(size, (Integer.MAX_VALUE - i2) - (size - i));
            notifyItemRangeInserted(0, i2 - i);
        }

        public void kq(oq oqVar, boolean z2) {
            if (oqVar.bob == null) {
                return;
            }
            this.oq.remove(oqVar.bob);
            oqVar.kq(z2);
        }
    }

    private static int kq(int i, int i2, int i3) {
        if (i < 0) {
            i = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + i4;
            if (i5 % i2 != i) {
                i5 = i3 - i4;
                if (i5 % i2 != i) {
                }
            }
            return i5;
        }
        return i3;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(Bundle bundle) {
        super.kq(bundle);
        ha();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, String str) {
        this.tvh = false;
        nb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
        this.tvh = false;
        if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
            kq(kqVar);
            return;
        }
        bobVar.kq(-3);
        bobVar.bob(1);
        com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
        nb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void bob() {
        super.bob();
        this.pms = true;
        syt sytVar = this.zfx;
        if (sytVar != null) {
            sytVar.suf();
        }
        xn();
        this.qip = this.ea != null;
        this.nn.removeMessages(3);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void oq(Activity activity) {
        super.oq(activity);
        bss.kq(activity);
    }

    private void kq(final com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        ou ouVarVvw = kqVar.vvw();
        if (ouVarVvw != null) {
            this.wee = ouVarVvw.vvw();
            this.tvh = ouVarVvw.wki();
        }
        if (!this.nze) {
            for (uml umlVar : kqVar.fou()) {
                if (umlVar.job() != null && uml.csi(umlVar)) {
                    com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
                    oqVarKq.kq("material_meta", umlVar);
                    oqVarKq.kq("ad_slot", umlVar.clh());
                    com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.activity.fou.3
                        @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                        public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                        }

                        @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                        public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                        }
                    });
                }
            }
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.fou.4
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.oq.kq(fou.this.kq)) {
                    return;
                }
                fou.this.wki.set(false);
                fou.this.rjo.kq("");
                fou.this.rjo.kq(kqVar.fou());
                fou.this.uml();
            }
        });
    }

    private void oq(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int iFindFirstVisibleItemPosition = this.syt.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.syt.findLastVisibleItemPosition();
        if (i < iFindFirstVisibleItemPosition) {
            this.rhi.smoothScrollToPosition(i);
            return;
        }
        if (i <= iFindLastVisibleItemPosition) {
            int i2 = i - iFindFirstVisibleItemPosition;
            int childCount = this.rhi.getChildCount();
            if (i2 <= 0 || i2 >= childCount || (viewHolderFindViewHolderForAdapterPosition = this.rhi.findViewHolderForAdapterPosition(i - 1)) == null) {
                return;
            }
            this.rhi.smoothScrollBy(0, viewHolderFindViewHolderForAdapterPosition.itemView.getBottom());
            return;
        }
        this.rhi.smoothScrollToPosition(this.bss);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void oq() {
        super.oq();
        this.pms = false;
        this.uaj = false;
        syt sytVar = this.zfx;
        if (sytVar != null && !this.qip) {
            sytVar.bob();
        }
        if (this.oxe == 0) {
            this.oxe = SystemClock.elapsedRealtime();
        }
        wf();
        rs();
        Iterator<Message> it = this.gm.iterator();
        while (it.hasNext()) {
            handleMessage(it.next());
        }
        this.gm.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, boolean z2) {
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.rhi.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof oq) || (i2 = this.fgm) == i) {
            return;
        }
        kq(i2, i, z2);
        this.fgm = i;
        this.pfu = SystemClock.elapsedRealtime();
        syt sytVarKq = ((oq) viewHolderFindViewHolderForAdapterPosition).kq();
        if (sytVarKq == null) {
            return;
        }
        oq(sytVarKq);
        this.suf.add(sytVarKq.rhi.pfu());
        if (this.tvh && this.ou > 0 && this.fgm >= this.rjo.kq() - this.ou) {
            jhe();
        }
        com.bytedance.sdk.openadsdk.activity.kq kqVarWki = wki();
        if (kqVarWki != null) {
            if (!this.nze && this.syt.findLastVisibleItemPosition() >= this.fgm + 1) {
                kqVarWki.csi(true);
            }
            this.sns.add(Integer.valueOf(this.fgm + 1));
            kqVarWki.ibd();
            this.jq = false;
            return;
        }
        this.jq = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void oq(syt sytVar, int i) {
        syt sytVar2 = this.zfx;
        if (sytVar != sytVar2) {
            return;
        }
        if (i == 2) {
            xn();
            return;
        }
        if (i == 1) {
            if (ktb()) {
                syt sytVar3 = this.zfx;
                if (sytVar3 instanceof com.bytedance.sdk.openadsdk.activity.kq) {
                    ((com.bytedance.sdk.openadsdk.activity.kq) sytVar3).ha();
                    return;
                }
                return;
            }
            wf();
            return;
        }
        if (i == 3 || i == 4) {
            try {
                sytVar2.ou().mq.fgm();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.bob("CardsLayoutManager", th);
            }
        }
    }

    private void kq(int i, int i2, boolean z2) {
        String str;
        if (i < 0 || i2 < 0 || i == i2) {
            return;
        }
        if (z2) {
            str = "auto_down";
        } else {
            str = i2 > i ? "down" : "up";
        }
        final String str2 = str;
        final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.pfu) / 1000;
        List<uml> listCsi = this.rjo.csi();
        final int size = i % listCsi.size();
        final int size2 = i2 % listCsi.size();
        uml umlVar = listCsi.get(size);
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, umlVar.csi(), "slide", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.fou.6
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("from", size + 1);
                    jSONObject.put("to", size2 + 1);
                    jSONObject.put("direction", str2);
                    jSONObject.put("click_user_remaining", jElapsedRealtime);
                    return jSONObject;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(final syt sytVar, syt sytVar2, com.bytedance.sdk.openadsdk.activity.oq.csi csiVar) {
        long jFou;
        if (sytVar != this.zfx) {
            return;
        }
        if (sytVar.ebt() || ha.oq(sytVar.rhi)) {
            jFou = 500;
        } else {
            ebt ebtVarOqf = sytVar.rhi.oqf();
            jFou = ebtVarOqf != null ? ((long) ebtVarOqf.fou()) * 1000 : 0L;
        }
        rhi rhiVar = this.ea;
        if (rhiVar != null) {
            rhiVar.fou();
        }
        rhi rhiVar2 = new rhi(Math.max(500L, jFou)) { // from class: com.bytedance.sdk.openadsdk.activity.fou.7
            @Override // com.bytedance.sdk.openadsdk.activity.fou.rhi
            public void kq() {
                if (com.bytedance.sdk.component.utils.oq.kq(fou.this.kq)) {
                    return;
                }
                fou.this.bob(sytVar);
            }
        };
        this.ea = rhiVar2;
        rhiVar2.csi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(boolean z2) {
        super.kq(z2);
        syt sytVar = this.zfx;
        if (sytVar != null) {
            sytVar.bob(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public boolean kq(syt sytVar, int i) {
        com.bytedance.sdk.openadsdk.activity.csi csiVar = this.nz;
        return csiVar != null && csiVar == sytVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(View view) {
        super.kq(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.ubx.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(Activity activity) {
        super.kq(activity);
        syt sytVar = this.zfx;
        if (sytVar != null) {
            sytVar.oq(activity);
        }
        com.bytedance.sdk.openadsdk.activity.csi csiVar = this.nz;
        if (csiVar != null) {
            csiVar.gm();
        }
        Iterator<syt> it = this.rjo.oq().iterator();
        while (it.hasNext()) {
            it.next().gm();
        }
        this.nn.removeCallbacksAndMessages(null);
        rhi rhiVar = this.ea;
        if (rhiVar != null) {
            rhiVar.fou();
            this.ea = null;
        }
        syt sytVar2 = this.zfx;
        if (sytVar2 == null || sytVar2.jhe() || this.oq.fhf()) {
            return;
        }
        suf.oq().post(new com.bytedance.sdk.openadsdk.activity.oq.bob(this.oq));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(Map<String, Object> map, syt sytVar, float f, float f2) {
        Object jSONObject = map.get("pag_json_data");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject instanceof JSONObject) {
            try {
                com.bytedance.sdk.openadsdk.component.reward.view.syt sytVarKq = sytVar.kq();
                ((JSONObject) jSONObject).put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, sytVarKq.getWidth());
                ((JSONObject) jSONObject).put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, sytVarKq.getHeight());
                int i = sytVar.nn;
                ((JSONObject) jSONObject).put("click_feed_top", i == this.syt.findFirstVisibleItemPosition() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_on_final", i == this.rjo.fou() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_countdown_remaining", this.wf);
                ((JSONObject) jSONObject).put("click_user_remaining", i == this.fgm ? (SystemClock.elapsedRealtime() - this.pfu) / 1000 : 0L);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }
}
