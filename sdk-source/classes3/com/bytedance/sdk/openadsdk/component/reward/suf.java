package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf {
    private static final ConcurrentHashMap<kq, suf> kq = new ConcurrentHashMap<>();
    private final com.bytedance.sdk.openadsdk.common.oq.kq bob;
    private final kq fou;
    private final Context oq;

    public enum kq {
        REWARD_VIDEO("sp_reward_video", "sp_reward_video_new", "reward_video_cache"),
        FULL_SCREEN_VIDEO("sp_full_screen_video", "sp_full_screen_video_new", "full_screen_video_cache");

        final String bob;
        final String csi;
        final String fou;

        kq(String str, String str2, String str3) {
            this.bob = str;
            this.fou = str2;
            this.csi = str3;
        }
    }

    private suf(Context context, kq kqVar) {
        this.oq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context.getApplicationContext();
        this.fou = kqVar;
        this.bob = new com.bytedance.sdk.openadsdk.common.oq.kq(kqVar.bob);
    }

    private void bob() {
        File[] fileArrListFiles;
        try {
            File cacheDir = this.oq.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.suf.2
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return file != null && file.getName().contains(suf.this.fou.csi);
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.rjo.bob(file);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public com.bytedance.sdk.openadsdk.core.model.kq oq(String str, boolean z2) {
        long jFou = this.bob.fou(str);
        boolean zCsi = this.bob.csi(str);
        boolean zRjo = this.bob.rjo(str);
        if (System.currentTimeMillis() - jFou >= 10500000 || zCsi) {
            return null;
        }
        if (z2 && zRjo) {
            return null;
        }
        try {
            String strOq = this.bob.oq(str);
            if (TextUtils.isEmpty(strOq)) {
                return null;
            }
            return oq(strOq);
        } catch (Exception unused) {
            return null;
        }
    }

    public static suf kq(Context context, kq kqVar) {
        ConcurrentHashMap<kq, suf> concurrentHashMap = kq;
        if (!concurrentHashMap.containsKey(kqVar)) {
            synchronized (suf.class) {
                try {
                    if (!concurrentHashMap.containsKey(kqVar)) {
                        concurrentHashMap.put(kqVar, new suf(context, kqVar));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return concurrentHashMap.get(kqVar);
    }

    private com.bytedance.sdk.openadsdk.core.model.kq oq(String str) throws Exception {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("cypher")) {
            jSONObject = com.bytedance.sdk.openadsdk.core.sns.bob().kq(jSONObject);
        }
        if (jSONObject.has("creatives")) {
            kqVarOq = com.bytedance.sdk.openadsdk.core.model.kq.oq(jSONObject);
        } else {
            uml umlVarKq = com.bytedance.sdk.openadsdk.core.oq.kq(jSONObject);
            com.bytedance.sdk.openadsdk.core.model.kq kqVar = new com.bytedance.sdk.openadsdk.core.model.kq();
            kqVar.kq(umlVarKq);
            kqVarOq = kqVar;
        }
        if (kqVarOq != null && kqVarOq.csi()) {
            Iterator<uml> it = kqVarOq.fou().iterator();
            while (it.hasNext()) {
                if (!kq(it.next())) {
                    it.remove();
                }
            }
            if (kqVarOq.csi() && kqVarOq.rhi() != null && kqVarOq.rhi().clh() != null) {
                return kqVarOq;
            }
        }
        return null;
    }

    public void kq(String str, uml umlVar) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.common.oq.kq(this.fou.fou).kq(str, umlVar);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strBob = this.bob.bob(str);
        String strJp = umlVar != null ? umlVar.jp() : "";
        if (TextUtils.isEmpty(strBob) || TextUtils.isEmpty(strJp) || strBob.equals(strJp)) {
            this.bob.syt(str);
        }
    }

    public void kq() {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.common.oq.kq(this.fou.fou).kq();
        } else {
            oq();
            bob();
        }
    }

    public void kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        uml umlVarRhi;
        if (kqVar == null || kqVar.rhi() == null || !kqVar.rhi().fhf()) {
            if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
                com.bytedance.sdk.openadsdk.common.oq.kq(this.fou.fou).kq(adSlot, kqVar);
                return;
            }
            if (kqVar == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (umlVarRhi = kqVar.rhi()) == null || umlVarRhi.uxv() == 2) {
                return;
            }
            String strOq = kqVar.oq();
            if (this.fou == kq.REWARD_VIDEO && kqVar.syt()) {
                return;
            }
            try {
                this.bob.kq(adSlot, kqVar.wki().toString(), strOq);
            } catch (Throwable unused) {
                if (this.fou == kq.REWARD_VIDEO) {
                    kqVar.dgq();
                }
            }
        }
    }

    private void oq() {
        File[] fileArrListFiles;
        try {
            boolean zRjo = com.bytedance.sdk.openadsdk.core.dgq.rjo(this.fou.bob);
            File file = new File(this.oq.getDataDir(), zRjo ? "files" : "shared_prefs");
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.suf.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2 != null && file2.getName().contains(suf.this.fou.bob);
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zRjo) {
                        try {
                            com.bytedance.sdk.component.utils.rjo.bob(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.oq.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public String kq(String str, boolean z2) {
        com.bytedance.sdk.openadsdk.common.oq oqVarKq = com.bytedance.sdk.openadsdk.common.oq.kq(this.fou.fou);
        String strKq = oqVarKq.kq(str, 10500000L);
        if (z2 && !TextUtils.isEmpty(strKq) && oqVarKq.fou(str)) {
            return null;
        }
        return strKq;
    }

    public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        return com.bytedance.sdk.openadsdk.common.oq.kq(this.fou.fou).kq(kqVar, true);
    }

    public void kq(String str) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.common.oq.kq(this.fou.fou).bob(str);
        } else {
            this.bob.rhi(str);
        }
    }

    private boolean kq(uml umlVar) {
        if (umlVar == null) {
            return false;
        }
        return ha.bob(umlVar) || umlVar.job() != null;
    }
}
