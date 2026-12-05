package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.csi.mxq;
import com.bytedance.sdk.component.csi.nn;
import com.bytedance.sdk.component.csi.syt;
import com.bytedance.sdk.component.csi.ubx;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.wcx;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.ibd;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.zfx;
import com.bytedance.sdk.openadsdk.core.mq;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.yyl;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {
    private static volatile rhi bob = null;
    private static String kq = "/openad_image_cache";
    private static String oq = "openad_image_cache";
    private final jhe<com.bytedance.sdk.openadsdk.fou.kq> csi;
    private final com.bytedance.sdk.openadsdk.oq.oq fou;
    private final Context rhi;
    private final Map<String, AtomicInteger> rjo = new ConcurrentHashMap();
    private final Map<String, String> syt = new ConcurrentHashMap();

    public interface bob {
        void kq(Object obj);
    }

    public interface kq {
        void kq();

        void kq(@Nullable com.bytedance.sdk.openadsdk.gm.kq.oq oqVar);
    }

    public interface oq {
        void kq();

        void kq(int i, String str);
    }

    private rhi(Context context) {
        if (context != null) {
            this.rhi = context.getApplicationContext();
        } else {
            this.rhi = sns.kq();
        }
        this.fou = new com.bytedance.sdk.openadsdk.oq.oq(10, 8, true);
        this.csi = sns.bob();
        if (com.bytedance.sdk.openadsdk.nn.fou.oq()) {
            kq += "_p";
            oq += "_p";
        }
        com.bytedance.sdk.openadsdk.common.oq.kq("tt_openad_materialMeta_new", new com.bytedance.sdk.openadsdk.common.oq.kq("tt_openad_materialMeta_new") { // from class: com.bytedance.sdk.openadsdk.component.rhi.1
            @Override // com.bytedance.sdk.openadsdk.common.oq.kq
            public String kq(String str) {
                return "tt_openad_materialMeta_new";
            }

            @Override // com.bytedance.sdk.openadsdk.common.oq.kq
            public String oq(String str) {
                return com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.oq.kq
            public void kq(AdSlot adSlot, String str, String str2) {
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_materialMeta_new", "material".concat(String.valueOf(adSlot.getCodeId())), str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void csi(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.rjo.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.rjo.put(adSlot.getCodeId(), atomicInteger);
    }

    private void oq(@NonNull final uml umlVar, final AdSlot adSlot, final zfx zfxVar, final com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            kq(umlVar, adSlot, zfxVar, kqVar);
        }
        kq(umlVar, adSlot, zfxVar, new oq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.9
            @Override // com.bytedance.sdk.openadsdk.component.rhi.oq
            public void kq() {
                if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
                    return;
                }
                rhi.this.kq(umlVar, adSlot, zfxVar, kqVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.rhi.oq
            public void kq(int i, String str) {
                rhi.this.csi(adSlot);
            }
        });
    }

    private int rhi(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", sb.toString(), -1L) == -1 ? 0 : 1;
    }

    public boolean fou(AdSlot adSlot) {
        if (!com.bytedance.sdk.openadsdk.component.rjo.kq.csi() && adSlot != null) {
            String codeId = adSlot.getCodeId();
            if (com.bytedance.sdk.openadsdk.component.rjo.kq.kq(adSlot) && !TextUtils.isEmpty(codeId)) {
                return this.syt.containsKey(codeId);
            }
        }
        return false;
    }

    private void bob(@NonNull final uml umlVar, final AdSlot adSlot, final zfx zfxVar, final com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            kq(umlVar, adSlot, zfxVar, kqVar);
        }
        kq(umlVar, zfxVar, new kq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.10
            @Override // com.bytedance.sdk.openadsdk.component.rhi.kq
            public void kq(com.bytedance.sdk.openadsdk.gm.kq.oq oqVar) {
                if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
                    return;
                }
                rhi.this.kq(umlVar, adSlot, zfxVar, kqVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.rhi.kq
            public void kq() {
                rhi.this.csi(adSlot);
            }
        });
    }

    public static rhi kq(Context context) {
        if (bob == null) {
            synchronized (rhi.class) {
                try {
                    if (bob == null) {
                        bob = new rhi(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bob;
    }

    public void oq(int i) {
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "image_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public String bob(int i) {
        String strOq = com.bytedance.sdk.openadsdk.common.oq.kq("tt_openad_materialMeta_new").oq(String.valueOf(i));
        long jKq = com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < jKq) {
            return strOq;
        }
        if (jKq != -1) {
            kq(i, (String) null);
            kq(strOq);
        }
        return null;
    }

    @Nullable
    public uml oq(AdSlot adSlot) {
        if (adSlot == null) {
            return null;
        }
        uml umlVarBob = bob(adSlot);
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            return umlVarBob;
        }
        if (umlVarBob != null && fou(adSlot)) {
            return null;
        }
        long jKq = com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "material_expiration_time" + adSlot.getCodeId(), -1L);
        if (System.currentTimeMillis() / 1000 < jKq && umlVarBob != null) {
            kq(adSlot, umlVarBob.jp());
            return umlVarBob;
        }
        if (umlVarBob != null || jKq != -1) {
            kq(Integer.parseInt(adSlot.getCodeId()), (String) null);
            if (umlVarBob != null) {
                com.bytedance.sdk.openadsdk.component.fou.kq.kq(umlVarBob);
            }
        }
        return null;
    }

    public static void kq(uml umlVar, bob bobVar) {
        kq(umlVar, bobVar, 0);
    }

    public static void kq(uml umlVar, final bob bobVar, final int i) {
        String strNn = umlVar.job().nn();
        if (TextUtils.isEmpty(strNn)) {
            return;
        }
        nn nnVarFou = com.bytedance.sdk.openadsdk.nn.fou.kq(strNn).kq(umlVar.job().bob()).oq(umlVar.job().oq()).csi(bss.csi(sns.kq())).fou(bss.bob(sns.kq()));
        if (i > 0) {
            nnVarFou.bob(2).kq(new syt() { // from class: com.bytedance.sdk.openadsdk.component.rhi.5
                @Override // com.bytedance.sdk.component.csi.syt
                public Bitmap kq(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.fou.kq.kq(sns.kq(), bitmap, i);
                }
            });
        } else {
            nnVarFou.bob(1);
        }
        nnVarFou.kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, strNn, new mxq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.6
            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(int i2, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(ubx ubxVar) {
                bob bobVar2;
                if (ubxVar == null || ubxVar.oq() == null || ubxVar.bob() == null || (bobVar2 = bobVar) == null) {
                    return;
                }
                bobVar2.kq(ubxVar.oq());
            }
        }));
    }

    @Nullable
    public uml bob(AdSlot adSlot) {
        String strOq;
        com.bytedance.sdk.openadsdk.component.csi.oq oqVarKq;
        if (adSlot == null) {
            return null;
        }
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            oqVarKq = wcx.kq().kq(adSlot);
            strOq = oqVarKq != null ? oqVarKq.oq() : null;
        } else {
            strOq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tt_openad_materialMeta", "material" + adSlot.getCodeId(), null);
            oqVarKq = null;
        }
        if (!TextUtils.isEmpty(strOq)) {
            try {
                JSONObject jSONObjectKq = sns.bob().kq(new JSONObject(strOq));
                if (jSONObjectKq != null && jSONObjectKq.has("creatives")) {
                    return null;
                }
                uml umlVarKq = com.bytedance.sdk.openadsdk.core.oq.kq(jSONObjectKq);
                if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi() && oqVarKq != null && umlVarKq != null && umlVarKq.clh() != null) {
                    umlVarKq.clh().setCacheTime(oqVarKq.fou());
                }
                return umlVarKq;
            } catch (Exception e) {
                fax.bob("TTAppOpenAdCacheManager", e.getMessage());
            }
        }
        return null;
    }

    private void oq(String str) {
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_materialMeta", "material".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "material_expiration_time".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "video_has_cached".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "image_has_cached".concat(String.valueOf(str)));
    }

    public String oq() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            return name + "/" + oq + "/";
        }
        return name + "/" + kq + "/";
    }

    public void kq(final AdSlot adSlot) {
        Objects.toString(adSlot);
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            wcx.kq().oq(adSlot);
        }
        AtomicInteger atomicInteger = this.rjo.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (!wcx.kq().kq(adSlot.getCodeId(), atomicInteger.get(), atomicInteger.get() + rhi(adSlot))) {
            com.bytedance.sdk.openadsdk.component.rjo.kq.syt();
            return;
        }
        atomicInteger.incrementAndGet();
        this.rjo.put(adSlot.getCodeId(), atomicInteger);
        final zfx zfxVar = new zfx();
        zfxVar.kq(yyl.oq());
        zfxVar.oq(com.bytedance.sdk.openadsdk.component.rjo.kq.oq());
        zfxVar.oq(com.bytedance.sdk.openadsdk.component.rjo.kq.bob());
        ibd ibdVar = new ibd();
        ibdVar.ubx = zfxVar;
        ibdVar.fou = 2;
        ibdVar.dgq = 2;
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            this.csi.kq(adSlot, ibdVar, 3, (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.7
                @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(int i, String str) {
                    rhi.this.csi(adSlot);
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(zfxVar, 100, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                    rhi.this.kq(kqVar, bobVar, adSlot, zfxVar);
                }
            });
        } else {
            this.csi.kq(adSlot, ibdVar, 3, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.8
                @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(int i, String str) {
                    rhi.this.csi(adSlot);
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(zfxVar, 100, 2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                    rhi.this.kq(kqVar, bobVar, adSlot, zfxVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar, AdSlot adSlot, zfx zfxVar) {
        com.bytedance.sdk.openadsdk.component.fou.kq.kq(zfxVar, 100, 1);
        if (kqVar != null && kqVar.fou() != null && !kqVar.fou().isEmpty()) {
            uml umlVar = kqVar.fou().get(0);
            if (umlVar == null) {
                return;
            }
            if (umlVar.fgm()) {
                kq(umlVar, adSlot, zfxVar, kqVar);
                return;
            } else if (uml.csi(umlVar)) {
                oq(umlVar, adSlot, zfxVar, kqVar);
                return;
            } else {
                bob(umlVar, adSlot, zfxVar, kqVar);
                return;
            }
        }
        bobVar.kq(-3);
        bobVar.bob(2);
        com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
    }

    public void kq(@NonNull uml umlVar, AdSlot adSlot, zfx zfxVar, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        if (zfxVar != null) {
            umlVar.bob(zfxVar.nn());
        }
        kq(new com.bytedance.sdk.openadsdk.component.csi.kq(umlVar.tt(), umlVar, kqVar));
        com.bytedance.sdk.openadsdk.component.fou.kq.kq(umlVar, 1, zfxVar);
        csi(adSlot);
    }

    public void kq(@NonNull final uml umlVar, AdSlot adSlot, final zfx zfxVar, final oq oqVar) {
        final yyl yylVarOq = yyl.oq();
        final int iTt = umlVar.tt();
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = umlVar.job();
        String strUbx = oqVarJob.ubx();
        String strSuf = oqVarJob.suf();
        if (TextUtils.isEmpty(strSuf)) {
            strSuf = com.bytedance.sdk.component.utils.csi.kq(strUbx);
        }
        final File fileKq = com.bytedance.sdk.openadsdk.component.rjo.kq.kq(strSuf);
        if (fileKq.exists()) {
            com.bytedance.sdk.openadsdk.component.rjo.kq.kq(fileKq);
            kq(iTt);
            long jFou = yylVarOq.fou();
            if (zfxVar != null) {
                zfxVar.kq(jFou);
                zfxVar.kq(1);
            }
            oqVar.kq();
            kq(umlVar, (bob) null);
            return;
        }
        if (sns.fou().ou(String.valueOf(iTt)) && !com.bytedance.sdk.component.utils.wcx.fou(sns.kq())) {
            oqVar.kq(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(fileKq.getParent(), umlVar);
        oqVarKq.kq("material_meta", umlVar);
        oqVarKq.kq("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.11
            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                rhi.this.kq(iTt);
                long jFou2 = yylVarOq.fou();
                com.bytedance.sdk.openadsdk.component.fou.kq.oq(umlVar, jFou2, true);
                zfx zfxVar2 = zfxVar;
                if (zfxVar2 != null) {
                    zfxVar2.kq(jFou2);
                    zfxVar.kq(2);
                }
                oqVar.kq();
                rhi.kq(umlVar, (bob) null);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                long jFou2 = yylVarOq.fou();
                com.bytedance.sdk.openadsdk.component.fou.kq.oq(umlVar, jFou2, false);
                zfx zfxVar2 = zfxVar;
                if (zfxVar2 != null) {
                    zfxVar2.kq(jFou2);
                }
                oqVar.kq(i, str);
                try {
                    if (fileKq.exists() && fileKq.isFile()) {
                        com.bytedance.sdk.component.utils.rjo.bob(fileKq);
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void oq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
            }
        });
    }

    public void kq(final uml umlVar, final zfx zfxVar, final kq kqVar) {
        final yyl yylVarOq = yyl.oq();
        final int iTt = umlVar.tt();
        com.bytedance.sdk.openadsdk.core.model.wcx wcxVar = umlVar.kiq().get(0);
        String strRjo = wcxVar.rjo();
        String strKq = wcxVar.kq();
        int iOq = wcxVar.oq();
        int iBob = wcxVar.bob();
        String strKq2 = TextUtils.isEmpty(strRjo) ? com.bytedance.sdk.component.utils.csi.kq(strKq) : strRjo;
        if (TextUtils.isEmpty(strKq2)) {
            if (kqVar != null) {
                kqVar.kq();
                return;
            }
            return;
        }
        File fileOq = com.bytedance.sdk.openadsdk.component.rjo.kq.oq(strKq2);
        if (kq(strKq, strRjo)) {
            oq(iTt);
            long jFou = yylVarOq.fou();
            if (zfxVar != null) {
                zfxVar.kq(jFou);
                zfxVar.kq(1);
            }
            kqVar.kq(null);
            return;
        }
        com.bytedance.sdk.openadsdk.utils.sns.kq(new com.bytedance.sdk.openadsdk.gm.kq(strKq, wcxVar.rjo()), iOq, iBob, new com.bytedance.sdk.openadsdk.utils.sns.kq() { // from class: com.bytedance.sdk.openadsdk.component.rhi.12
            @Override // com.bytedance.sdk.openadsdk.utils.sns.kq
            @MainThread
            public void kq(@NonNull com.bytedance.sdk.openadsdk.gm.kq.oq oqVar) {
                if (!oqVar.csi()) {
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(umlVar, yylVarOq.fou(), false);
                    kqVar.kq();
                    return;
                }
                rhi.this.oq(iTt);
                long jFou2 = yylVarOq.fou();
                com.bytedance.sdk.openadsdk.component.fou.kq.kq(umlVar, jFou2, true);
                zfx zfxVar2 = zfxVar;
                if (zfxVar2 != null) {
                    zfxVar2.kq(jFou2);
                    zfxVar.kq(2);
                }
                kqVar.kq(oqVar);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sns.kq
            @MainThread
            public void kq() {
                com.bytedance.sdk.openadsdk.component.fou.kq.kq(umlVar, yylVarOq.fou(), false);
                kqVar.kq();
            }
        }, fileOq.getParent());
    }

    public void kq(int i) {
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "video_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public void kq(final com.bytedance.sdk.openadsdk.component.csi.kq kqVar) {
        suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.rhi.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    uml umlVarOq = kqVar.oq();
                    if (umlVarOq == null || uml.rjo(umlVarOq) || umlVarOq.fhf()) {
                        return;
                    }
                    if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
                        wcx.kq().kq(umlVarOq, kqVar.bob());
                        return;
                    }
                    if (rhi.this.fou(umlVarOq.clh())) {
                        return;
                    }
                    rhi.this.kq(umlVarOq.clh(), umlVarOq.jp());
                    com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad", "material_expiration_time" + kqVar.kq(), Long.valueOf(umlVarOq.flb()));
                    if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
                        com.bytedance.sdk.openadsdk.common.oq.kq("tt_openad_materialMeta_new").kq(kqVar.oq().clh(), kqVar.bob());
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_materialMeta", "material" + kqVar.kq(), com.bytedance.sdk.component.utils.kq.kq(kqVar.oq().ezl()).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void kq(final String str) {
        nz.kq(new com.bytedance.sdk.component.syt.syt("opencache") { // from class: com.bytedance.sdk.openadsdk.component.rhi.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("cypher")) {
                        jSONObject = sns.bob().kq(jSONObject);
                    }
                    if (jSONObject == null || !jSONObject.has("creatives") || (kqVarOq = com.bytedance.sdk.openadsdk.core.model.kq.oq(jSONObject)) == null || !kqVarOq.csi()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(kqVarOq.rhi());
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Nullable
    public String kq(uml umlVar) {
        if (umlVar != null && umlVar.job() != null && !TextUtils.isEmpty(umlVar.job().ubx())) {
            String strUbx = umlVar.job().ubx();
            String strSuf = umlVar.job().suf();
            if (TextUtils.isEmpty(strSuf)) {
                strSuf = com.bytedance.sdk.component.utils.csi.kq(strUbx);
            }
            File fileKq = com.bytedance.sdk.openadsdk.component.rjo.kq.kq(strSuf);
            if (fileKq.exists() && fileKq.isFile()) {
                return fileKq.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean kq(String str, String str2) {
        boolean z2;
        File file;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.csi.kq(str);
            }
            File fileOq = com.bytedance.sdk.openadsdk.component.rjo.kq.oq(str2);
            InputStream inputStreamKq = com.bytedance.sdk.openadsdk.nn.fou.kq(str, str2);
            if (inputStreamKq != null) {
                try {
                    inputStreamKq.close();
                } catch (IOException e) {
                    fax.bob("TTAppOpenAdCacheManager", e.getMessage());
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (com.bytedance.sdk.openadsdk.nn.fou.kq(str, str2, fileOq.getParent())) {
                    return true;
                }
                if (com.bytedance.sdk.openadsdk.nn.fou.oq()) {
                    file = new File(fileOq.getPath());
                } else {
                    file = new File(fileOq.getPath() + ".0");
                }
                if (file.exists()) {
                    return true;
                }
            }
            return z2;
        } catch (Exception e2) {
            fax.bob("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    public void kq(AdSlot adSlot, String str) {
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi() || adSlot == null || TextUtils.isEmpty(str)) {
            return;
        }
        String codeId = adSlot.getCodeId();
        boolean z2 = adSlot.getCacheScene() != 0;
        if (!com.bytedance.sdk.openadsdk.component.rjo.kq.kq(adSlot) || z2 || TextUtils.isEmpty(codeId)) {
            return;
        }
        this.syt.put(codeId, str);
    }

    public void kq(int i, String str) {
        String strValueOf = String.valueOf(i);
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            wcx.kq().kq(strValueOf, str);
            return;
        }
        if (this.syt.size() != 0 && !TextUtils.isEmpty(str) && this.syt.containsKey(strValueOf)) {
            if (this.syt.containsValue(str)) {
                this.syt.remove(strValueOf);
                oq(strValueOf);
                return;
            }
            return;
        }
        oq(strValueOf);
    }

    public void kq() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad_materialMeta_new");
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.rhi.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.rhi.4
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains(rhi.oq) || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.rjo.bob(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
