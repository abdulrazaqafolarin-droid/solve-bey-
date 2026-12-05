package com.bytedance.sdk.openadsdk.mq.kq;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.constant.TimeConstants;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.bytedance.sdk.openadsdk.wki.rhi;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private static volatile fou oq;
    private final Handler kq;
    private int bob = 0;
    private int fou = 2;
    private int csi = TimeConstants.HOUR;
    private final ArrayList<oq> rhi = new ArrayList<>();

    private fou() {
        nz.oq(new syt("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.mq.kq.fou.1
            @Override // java.lang.Runnable
            public void run() {
                fou.this.bob = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_pre_render_enable", 0);
                fou.this.fou = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_pre_render_max_count", 2);
                if (fou.this.fou <= 0 || fou.this.fou > 4) {
                    fou.this.fou = 2;
                }
                fou.this.csi = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_pre_render_alive_time", TimeConstants.HOUR);
                if (fou.this.csi <= 0 || fou.this.csi > 3600000) {
                    fou.this.csi = TimeConstants.HOUR;
                }
            }
        });
        this.kq = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.mq.kq.fou.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                if (!(message.obj instanceof oq)) {
                    return false;
                }
                fou.this.rhi.remove(message.obj);
                ((oq) message.obj).fou();
                return true;
            }
        });
    }

    public static fou kq() {
        if (oq == null) {
            synchronized (fou.class) {
                try {
                    if (oq == null) {
                        oq = new fou();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oq;
    }

    public boolean oq() {
        return this.bob == 1;
    }

    @MainThread
    public void kq(@Nullable final uml umlVar) {
        if (oq() && umlVar != null && ha.rhi(umlVar)) {
            final String strJp = umlVar.jp();
            if (TextUtils.isEmpty(strJp)) {
                return;
            }
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mq.kq.fou.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (fou.this.rhi.size() >= fou.this.fou) {
                            fou.this.rhi.size();
                            oq oqVar = (oq) fou.this.rhi.remove(0);
                            if (oqVar != null) {
                                fou.this.kq.removeMessages(oqVar.dgq().hashCode());
                                oqVar.fou();
                            }
                        }
                        umlVar.suf(true);
                        Context contextKq = sns.kq();
                        uml umlVar2 = umlVar;
                        final oq oqVar2 = new oq(contextKq, umlVar2, umlVar2.nvp(), true, new FrameLayout(sns.kq()), strJp);
                        fou.this.rhi.add(oqVar2);
                        oqVar2.syt();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = strJp.hashCode();
                        messageObtain.obj = oqVar2;
                        fou.this.kq.sendMessageDelayed(messageObtain, fou.this.csi);
                        oqVar2.kq(new kq.oq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.fou.3.1
                            @Override // com.bytedance.sdk.openadsdk.mq.kq.kq.oq
                            public void kq() {
                                fou.this.kq.removeMessages(strJp.hashCode());
                                fou.this.rhi.remove(oqVar2);
                                oqVar2.fou();
                            }
                        });
                        uml umlVar3 = umlVar;
                        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar3, wol.bob(umlVar3.clh().getDurationSlotType()), "PL_start_pre_render", 1);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            });
        }
    }

    @MainThread
    public oq kq(@NonNull uml umlVar, FrameLayout frameLayout, rhi rhiVar) {
        oq oqVar;
        if (oq() && umlVar.clh() != null && !TextUtils.isEmpty(umlVar.clh().getBidAdm()) && ha.rhi(umlVar) && frameLayout != null) {
            String strJp = umlVar.jp();
            if (TextUtils.isEmpty(strJp)) {
                return null;
            }
            int i = 0;
            while (true) {
                if (i >= this.rhi.size()) {
                    i = -1;
                    oqVar = null;
                    break;
                }
                oqVar = this.rhi.get(i);
                if (strJp.equals(oqVar.dgq())) {
                    break;
                }
                i++;
            }
            if (oqVar != null) {
                this.kq.removeMessages(strJp.hashCode());
                this.rhi.remove(i);
                this.rhi.size();
                umlVar.suf(true);
                oqVar.kq(frameLayout, rhiVar);
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, wol.bob(umlVar.clh().getDurationSlotType()), "PL_use_pre_render", 1);
                return oqVar;
            }
        }
        return null;
    }
}
