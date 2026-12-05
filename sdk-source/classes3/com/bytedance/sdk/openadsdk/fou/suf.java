package com.bytedance.sdk.openadsdk.fou;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf {
    private static volatile suf kq;
    private final Handler bob;
    private HandlerThread oq;
    private Map<String, Object> rhi;
    private final Executor fou = Executors.newCachedThreadPool();
    private oq csi = oq.kq();

    public static class kq implements Serializable, Runnable {
        public uml bob;
        public Map<String, Object> csi;
        public String fou;
        public final AtomicInteger kq = new AtomicInteger(0);
        public final AtomicBoolean oq = new AtomicBoolean(false);
        private final long rhi = SystemClock.elapsedRealtime();

        public kq(uml umlVar, String str, Map<String, Object> map) {
            this.bob = umlVar;
            this.fou = str;
            this.csi = map;
        }

        public static kq kq(uml umlVar, String str, Map<String, Object> map) {
            return new kq(umlVar, str, map);
        }

        public void oq() {
            this.kq.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.bob == null || TextUtils.isEmpty(this.fou)) {
                return;
            }
            String str = this.oq.get() ? "dpl_success" : "dpl_failed";
            if (this.csi == null) {
                this.csi = new HashMap();
            }
            uml umlVar = this.bob;
            if (umlVar != null && umlVar.ty() == 0) {
                Map<String, Object> map = this.csi;
                uml umlVar2 = this.bob;
                map.put("auto_click", Boolean.valueOf((umlVar2 == null || umlVar2.gm()) ? false : true));
            }
            this.csi.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.nze.kq().bob()));
            this.csi.put("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.rhi));
            bob.kq(this.bob, this.fou, str, this.csi);
        }

        public kq kq(boolean z2) {
            this.oq.set(z2);
            return this;
        }

        public int kq() {
            return this.kq.get();
        }
    }

    public static class oq {
        public int kq = 300;
        public int oq = 6000;

        private oq() {
        }

        public static oq kq() {
            return new oq();
        }
    }

    private suf() {
        if (this.oq == null) {
            this.oq = com.bytedance.sdk.component.utils.syt.kq("OpenAppSuccEvent_HandlerThread", 10);
        }
        this.bob = new Handler(this.oq.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.fou.suf.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                Object obj = message.obj;
                kq kqVar = (obj == null || !(obj instanceof kq)) ? null : (kq) obj;
                if (kqVar == null) {
                    return true;
                }
                suf.this.oq(kqVar);
                return true;
            }
        });
    }

    private void bob(kq kqVar) {
        if (kqVar == null) {
            return;
        }
        this.fou.execute(kqVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(kq kqVar) {
        if (kqVar == null) {
            return;
        }
        boolean zFou = com.bytedance.sdk.openadsdk.core.nze.kq().fou();
        boolean zKq = com.bytedance.sdk.openadsdk.core.nze.kq().kq(true);
        if (!zFou && zKq) {
            kq(kqVar);
            return;
        }
        if (kqVar.csi == null) {
            kqVar.csi = new HashMap();
        }
        kqVar.csi.put("is_background", Boolean.valueOf(zFou));
        kqVar.csi.put("has_focus", Boolean.valueOf(zKq));
        bob(kqVar.kq(true));
    }

    public static suf kq() {
        if (kq == null) {
            synchronized (suf.class) {
                try {
                    if (kq == null) {
                        kq = new suf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public suf kq(Map<String, Object> map) {
        this.rhi = map;
        return kq();
    }

    public void kq(uml umlVar, String str) {
        Message messageObtainMessage = this.bob.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = kq.kq(umlVar, str, this.rhi);
        messageObtainMessage.sendToTarget();
    }

    private void kq(kq kqVar) {
        if (kqVar == null) {
            return;
        }
        kqVar.oq();
        int iKq = kqVar.kq();
        oq oqVar = this.csi;
        if (iKq * oqVar.kq > oqVar.oq) {
            bob(kqVar.kq(false));
            return;
        }
        Message messageObtainMessage = this.bob.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = kqVar;
        this.bob.sendMessageDelayed(messageObtainMessage, this.csi.kq);
    }
}
