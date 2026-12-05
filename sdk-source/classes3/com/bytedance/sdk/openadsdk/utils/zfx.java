package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class zfx implements Handler.Callback, com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq {
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq csi;
    private boolean dgq;
    private final com.bytedance.sdk.openadsdk.core.model.uml fou;
    private int nn;
    private boolean rhi;
    private boolean rjo;
    private boolean syt;
    private int vvw;
    private float kq = 1.0f;
    private int oq = 1000;
    private final Handler bob = new Handler(Looper.getMainLooper(), this);
    private int ubx = 0;

    public zfx(@NonNull com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, @NonNull com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        this.nn = 0;
        this.vvw = 0;
        this.csi = kqVar;
        this.fou = umlVar;
        if (umlVar.aa()) {
            if (umlVar.hxh() >= 0) {
                this.vvw = umlVar.hxh();
            } else {
                this.vvw = com.bytedance.sdk.openadsdk.core.sns.fou().nn(String.valueOf(umlVar.tt()));
            }
        } else if (umlVar.bxi()) {
            if (umlVar.fxn() >= 0) {
                this.vvw = umlVar.fxn();
            } else {
                this.vvw = com.bytedance.sdk.openadsdk.core.sns.fou().gm(String.valueOf(umlVar.tt()));
            }
        }
        this.nn = (int) kqVar.mq.nz();
        com.bytedance.sdk.component.utils.fax.kq("TTAD.TopLayoutHelper", "totalTime: " + this.nn + ", skipTime=" + this.vvw);
    }

    public void bob() {
        if (this.rhi) {
            this.bob.removeMessages(MemoryConstants.KB);
            this.bob.sendEmptyMessage(MemoryConstants.KB);
            this.rjo = false;
        }
    }

    public void csi() {
        this.bob.removeMessages(MemoryConstants.KB);
        this.rhi = false;
        this.syt = true;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.csi;
        if (kqVar != null) {
            kqVar.mq.fgm();
        }
    }

    public void fou() {
        if (!this.rhi || this.rjo) {
            return;
        }
        this.bob.removeMessages(MemoryConstants.KB);
        this.rjo = true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1024) {
            int i = this.nn;
            int i2 = this.ubx;
            int i3 = i - i2;
            this.csi.mq.kq(((long) i2) * 1000);
            com.bytedance.sdk.component.utils.fax.kq("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.ubx + ", mRemainTimeInSeconds=" + i3);
            if (i3 > 0) {
                Activity activity = this.csi.yyl;
                if (activity instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) activity).bob(((long) this.ubx) * 1000, this.nn);
                }
                com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.csi.nb;
                boolean z2 = false;
                if (dgqVar != null && dgqVar.kq() != null) {
                    this.csi.nb.kq().setTime(String.valueOf(i3), this.ubx, 0, false);
                }
                if (this.fou.aa()) {
                    com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar2 = this.csi.nb;
                    if (dgqVar2 != null) {
                        if (dgqVar2.dgq() && this.vvw > 0) {
                            z2 = true;
                        }
                        this.dgq = z2;
                    }
                    if (!this.dgq || this.ubx < this.vvw || this.csi.oq.ui() == 5 || this.csi.oq.ui() == 33) {
                        this.csi.ktb.kq(String.valueOf(i3), null);
                    } else {
                        this.csi.kq(true);
                        this.csi.ktb.kq(String.valueOf(i3), TTAdDislikeToast.getSkipText());
                        this.csi.ktb.csi(true);
                    }
                } else if (this.fou.bxi() && (this.csi.nb.dgq() || this.csi.oq.wk())) {
                    Activity activity2 = this.csi.yyl;
                    if (activity2 instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) activity2).bob(this.ubx);
                    }
                    this.csi.ktb.fou(true);
                    this.csi.ktb.kq(String.valueOf(i3), null);
                }
                this.ubx++;
                if (this.csi.mq.bob()) {
                    com.bytedance.sdk.openadsdk.core.model.fgm fgmVarYgi = this.csi.oq.ygi();
                    if (fgmVarYgi != null) {
                        float fKq = fgmVarYgi.kq();
                        this.kq = fKq;
                        if (fKq <= 0.0f) {
                            this.kq = 1.0f;
                        }
                    }
                } else {
                    this.kq = 1.0f;
                }
                int i4 = (int) (1000.0f / this.kq);
                com.bytedance.sdk.component.utils.fax.kq("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i4)));
                this.bob.sendEmptyMessageDelayed(message.what, i4);
            }
        }
        return true;
    }

    public boolean kq() {
        return this.rhi;
    }

    public void oq() {
        this.bob.sendEmptyMessage(MemoryConstants.KB);
        this.rjo = false;
    }

    public void kq(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0d);
        if (this.rjo && !this.syt) {
            this.ubx = iCeil;
            bob();
        } else {
            if (this.rhi || this.syt) {
                return;
            }
            this.ubx = iCeil;
            this.rhi = true;
            oq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq
    public void kq(int i) {
        com.bytedance.sdk.component.utils.fax.kq("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i)));
        if (i == 1) {
            bob();
            return;
        }
        if (i == 2) {
            fou();
        } else if (i == 3 || i == 4) {
            csi();
        }
    }
}
