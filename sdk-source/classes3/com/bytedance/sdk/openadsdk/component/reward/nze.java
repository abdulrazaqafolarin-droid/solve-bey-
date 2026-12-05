package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile nze kq;
    private final com.bytedance.sdk.openadsdk.common.oq.kq bob;
    private final Context oq;

    private nze(Context context) {
        this.oq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context.getApplicationContext();
        this.bob = new com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video");
    }

    public void kq(String str, uml umlVar) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video_new").kq(str, umlVar);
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

    public com.bytedance.sdk.openadsdk.core.model.kq oq(String str, boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
        long jFou = this.bob.fou(str);
        boolean zCsi = this.bob.csi(str);
        boolean zRjo = this.bob.rjo(str);
        if (System.currentTimeMillis() - jFou < 10500000 && !zCsi && (!z2 || !zRjo)) {
            try {
                String strOq = this.bob.oq(str);
                if (!TextUtils.isEmpty(strOq)) {
                    JSONObject jSONObject = new JSONObject(strOq);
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
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void kq() {
        File[] fileArrListFiles;
        String str;
        File[] fileArrListFiles2;
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video_new").kq();
            return;
        }
        try {
            boolean zRjo = com.bytedance.sdk.openadsdk.core.dgq.rjo("sp_reward_video");
            if (zRjo) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.oq.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.nze.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_reward_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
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
        try {
            File cacheDir = this.oq.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.nze.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("reward_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.rjo.bob(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        uml umlVarRhi;
        if (kqVar == null || kqVar.rhi() == null || !kqVar.rhi().fhf()) {
            if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
                com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video_new").kq(adSlot, kqVar);
                return;
            }
            if (kqVar == null || kqVar.syt() || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (umlVarRhi = kqVar.rhi()) == null || umlVarRhi.uxv() == 2) {
                return;
            }
            String strOq = kqVar.oq();
            synchronized (kqVar) {
                try {
                    if (!kqVar.syt()) {
                        try {
                            this.bob.kq(adSlot, kqVar.wki().toString(), strOq);
                        } catch (Throwable unused) {
                            kqVar.dgq();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static nze kq(Context context) {
        if (kq == null) {
            synchronized (nze.class) {
                try {
                    if (kq == null) {
                        kq = new nze(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public String kq(String str, boolean z2) {
        com.bytedance.sdk.openadsdk.common.oq oqVarKq = com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video_new");
        String strKq = oqVarKq.kq(str, 10500000L);
        if (z2 && !TextUtils.isEmpty(strKq) && oqVarKq.fou(str)) {
            return null;
        }
        return strKq;
    }

    public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        return com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video_new").kq(kqVar, true);
    }

    private boolean kq(uml umlVar) {
        if (umlVar != null) {
            return ha.bob(umlVar) || umlVar.job() != null;
        }
        return false;
    }

    public void kq(String str) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            com.bytedance.sdk.openadsdk.common.oq.kq("sp_reward_video_new").bob(str);
        } else {
            this.bob.rhi(str);
        }
    }
}
