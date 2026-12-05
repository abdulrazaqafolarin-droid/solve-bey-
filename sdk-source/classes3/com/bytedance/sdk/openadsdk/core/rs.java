package com.bytedance.sdk.openadsdk.core;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rs {
    private static rs kq;
    private com.bytedance.sdk.openadsdk.kq.csi.kq csi;
    private com.bytedance.sdk.openadsdk.kq.bob.oq rhi;
    private com.bytedance.sdk.openadsdk.kq.fou.oq rjo;
    private final AtomicInteger oq = new AtomicInteger(0);
    private Map<Integer, com.bytedance.sdk.openadsdk.core.model.kq> bob = new ConcurrentHashMap();
    private final ConcurrentHashMap<String, kq<?>> fou = new ConcurrentHashMap<>();
    private final Map<String, oq> syt = new HashMap();

    public static class kq<T> {
        public final long bob = System.currentTimeMillis();
        public final T kq;
        public final String oq;

        public kq(T t2, String str) {
            this.kq = t2;
            this.oq = str;
        }
    }

    public interface oq {
        void kq();
    }

    private rs() {
    }

    public com.bytedance.sdk.openadsdk.kq.bob.oq bob() {
        return this.rhi;
    }

    public void csi() {
        this.csi = null;
        this.rhi = null;
        this.rjo = null;
    }

    public com.bytedance.sdk.openadsdk.kq.fou.oq fou() {
        return this.rjo;
    }

    public <T> void kq(String str, T t2) {
        if (TextUtils.isEmpty(str) || t2 == null) {
            return;
        }
        this.fou.put(str, new kq<>(t2, str));
    }

    public com.bytedance.sdk.openadsdk.kq.csi.kq oq() {
        return this.csi;
    }

    private static String fou(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (umlVar == null) {
            return null;
        }
        String strJp = umlVar.jp();
        return TextUtils.isEmpty(strJp) ? String.valueOf(umlVar.hashCode()) : strJp;
    }

    public void bob(int i) {
        this.bob.remove(Integer.valueOf(i));
    }

    public com.bytedance.sdk.openadsdk.core.model.kq oq(int i) {
        return this.bob.remove(Integer.valueOf(i));
    }

    public void bob(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        String strFou = fou(umlVar);
        if (TextUtils.isEmpty(strFou)) {
            return;
        }
        this.syt.remove(strFou);
    }

    public <T> T kq(String str, Class<T> cls) {
        kq<?> kqVar;
        if (TextUtils.isEmpty(str) || cls == null || (kqVar = this.fou.get(str)) == null || !cls.isInstance(kqVar.kq)) {
            return null;
        }
        return cls.cast(kqVar.kq);
    }

    public void oq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        oq oqVar;
        if (umlVar == null) {
            return;
        }
        String strFou = fou(umlVar);
        if (TextUtils.isEmpty(strFou) || (oqVar = this.syt.get(strFou)) == null) {
            return;
        }
        oqVar.kq();
    }

    public kq<?> kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.fou.remove(str);
    }

    @MainThread
    public static rs kq() {
        if (kq == null) {
            kq = new rs();
        }
        return kq;
    }

    public com.bytedance.sdk.openadsdk.core.model.uml kq(int i) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarRemove = this.bob.remove(Integer.valueOf(i));
        if (kqVarRemove != null) {
            return kqVarRemove.nze();
        }
        return null;
    }

    public int kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVar = new com.bytedance.sdk.openadsdk.core.model.kq();
        kqVar.oq(umlVar);
        return kq(kqVar);
    }

    public void kq(com.bytedance.sdk.openadsdk.kq.bob.oq oqVar) {
        this.rhi = oqVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.kq.csi.kq kqVar) {
        this.csi = kqVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.kq.fou.oq oqVar) {
        this.rjo = oqVar;
    }

    public int kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        int iIncrementAndGet = this.oq.incrementAndGet();
        this.bob.put(Integer.valueOf(iIncrementAndGet), kqVar);
        return iIncrementAndGet;
    }

    public static int kq(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("meta_index", -1);
        }
        return -1;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, oq oqVar) {
        if (umlVar == null || oqVar == null) {
            return;
        }
        String strFou = fou(umlVar);
        if (TextUtils.isEmpty(strFou)) {
            return;
        }
        this.syt.put(strFou, oqVar);
    }

    public void kq(String str, boolean z2, boolean z3) {
        boolean z4 = z2 || !z3;
        boolean zSns = dgq.oq().sns();
        if (zSns) {
            com.bytedance.sdk.component.utils.fax.kq("BVA", "cleanListener: isFinish = " + z2 + ",isConfigChange = " + z3);
        }
        if (z4) {
            kq(str, zSns);
        } else if (z2 || !z3) {
            kq(str, zSns);
        }
    }

    private void kq(String str, boolean z2) {
        kq<?> kqVarKq = kq(str);
        if (z2) {
            if (kqVarKq == null) {
                com.bytedance.sdk.component.utils.fax.kq("BVA", "cleanListener: removeCallback failed,listenerKey=".concat(String.valueOf(str)));
                return;
            }
            com.bytedance.sdk.component.utils.fax.kq("BVA", "cleanListener: removeCallback success,listenerKey=" + str + ",callback=" + kqVarKq.kq);
        }
    }
}
