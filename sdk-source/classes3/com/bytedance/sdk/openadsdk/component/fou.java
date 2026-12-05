package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdTransActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.fgm;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends PAGAppOpenAd {
    private final AdSlot bob;
    private boolean dgq;
    private com.bytedance.sdk.openadsdk.kq.fou.oq fou;
    private final Context kq;
    private final uml oq;
    private final boolean rjo;
    private boolean syt;
    private final AtomicBoolean csi = new AtomicBoolean(false);
    private final String rhi = ebt.kq();

    public fou(Context context, @NonNull uml umlVar, boolean z2, AdSlot adSlot) {
        this.kq = context;
        this.oq = umlVar;
        this.rjo = z2;
        this.bob = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        uml umlVar = this.oq;
        if (umlVar == null || umlVar.ll() == null) {
            return null;
        }
        try {
            return this.oq.ll().get(str);
        } catch (Throwable th) {
            fax.bob("TTAppOpenAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        uml umlVar = this.oq;
        if (umlVar != null) {
            return umlVar.ll();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public boolean isReady() {
        return this.oq != null && System.currentTimeMillis() / 1000 <= this.oq.flb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.dgq) {
            return;
        }
        fgm.kq(this.oq, d, str, str2);
        this.dgq = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.fou = new csi(pAGAppOpenAdInteractionCallback);
        kq();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.fou = new csi(pAGAppOpenAdInteractionListener);
        kq();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int rotation;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.csi.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        IPBroadcastReceiver.oq(this.kq, this.oq);
        Context contextKq = activity != null ? activity : this.kq;
        if (contextKq == null) {
            contextKq = sns.kq();
        }
        try {
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            rotation = 0;
        }
        Intent intent = this.oq.zfx() ? new Intent(contextKq, (Class<?>) TTAppOpenAdTransActivity.class) : new Intent(contextKq, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("ad_source", this.rjo ? 1 : 2);
        boolean zDgq = com.bytedance.sdk.openadsdk.jhe.kq.dgq();
        intent.putExtra("enable_new_arch", zDgq);
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.oq.ezl().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.rhi);
        } else {
            rs.kq().csi();
            intent.putExtra("meta_index", rs.kq().kq(this.oq));
            if (zDgq) {
                intent.putExtra("single_process_listener_key", this.rhi);
                rs.kq().kq(this.rhi, this.fou);
            } else {
                rs.kq().kq(this.fou);
            }
            this.fou = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        AdSlot adSlot = this.bob;
        if (adSlot != null) {
            long cacheTime = adSlot.getCacheTime();
            if (cacheTime == 0 && this.oq.clh() != null) {
                cacheTime = this.oq.clh().getCacheTime();
            }
            intent.putExtra("cache_time", cacheTime);
        }
        com.bytedance.sdk.component.utils.oq.kq(contextKq, intent, new com.bytedance.sdk.component.utils.oq.InterfaceC0049oq() { // from class: com.bytedance.sdk.openadsdk.component.fou.2
            @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
            public void kq() {
            }

            @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
            public void kq(Throwable th) {
            }
        });
        suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.fou.3
            @Override // java.lang.Runnable
            public void run() {
                if (fou.this.bob != null) {
                    try {
                        if (fou.this.oq == null || uml.rjo(fou.this.oq) || fou.this.oq.fhf()) {
                            return;
                        }
                        rhi.kq(fou.this.kq).kq(Integer.parseInt(fou.this.bob.getCodeId()), fou.this.oq.jp());
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.syt) {
            return;
        }
        fgm.kq(this.oq, d);
        this.syt = true;
    }

    private void kq() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            nz.bob(new syt("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.fou.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager iListenerManagerAsInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.kq kqVarKq = com.bytedance.sdk.openadsdk.multipro.aidl.kq.kq();
                    if (fou.this.fou == null || (iListenerManagerAsInterface = IListenerManager.Stub.asInterface(kqVarKq.kq(7))) == null) {
                        return;
                    }
                    try {
                        iListenerManagerAsInterface.registerAppOpenAdListener(fou.this.rhi, new com.bytedance.sdk.openadsdk.multipro.aidl.oq.kq(fou.this.fou));
                        fou.this.fou = null;
                    } catch (RemoteException e) {
                        fax.bob("TTAppOpenAdImpl", e.getMessage());
                    }
                }
            }, 5);
        }
    }
}
