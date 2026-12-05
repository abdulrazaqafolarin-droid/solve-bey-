package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.facebook.appevents.AppEventsConstants;
import java.io.File;
import java.io.FileFilter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private static final HashMap<String, oq> kq = new HashMap<>();
    private static final HashMap<String, kq> oq = new HashMap<>();

    @SuppressLint({"StaticFieldLeak"})
    private final Context bob;
    private final String csi;
    private final kq fou;
    private final Map<uml, Long> rhi = Collections.synchronizedMap(new HashMap());

    private oq(Context context, String str) {
        this.bob = context;
        kq kqVar = oq.get(str);
        this.fou = kqVar == null ? new kq(str) : kqVar;
        this.csi = str;
    }

    public void bob(String str) {
        this.fou.rhi(str);
    }

    public boolean fou(String str) {
        return this.fou.rjo(str);
    }

    public String oq(String str) {
        try {
            String strOq = this.fou.oq(str);
            if (TextUtils.isEmpty(strOq)) {
                return null;
            }
            return strOq;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static class kq {
        protected final String kq;
        private final HashSet<String> rjo = new HashSet<>();
        String oq = "material_data";
        String bob = "has_played";
        String fou = "create_time";
        String csi = "in_use_process";
        String rhi = "req_id";

        public kq(String str) {
            this.kq = TextUtils.isEmpty(str) ? "" : str;
        }

        public String bob(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.fou.fou.oq(kq(str), this.rhi, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public boolean csi(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(kq(str), this.bob, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public long fou(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(kq(str), this.fou, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public String kq(String str) {
            if (TextUtils.isEmpty(str)) {
                str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
            }
            return this.kq + "_cache_" + str;
        }

        public String oq(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.fou.fou.oq(kq(str), this.oq, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public void rhi(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(kq(str), this.csi, com.bytedance.sdk.component.utils.mq.oq(com.bytedance.sdk.openadsdk.core.sns.kq()));
                this.rjo.add(str);
            } catch (Throwable unused) {
            }
        }

        public boolean rjo(String str) {
            try {
                String strKq = kq(str);
                String strOq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq(strKq, this.csi, "");
                if (TextUtils.isEmpty(strOq)) {
                    return false;
                }
                if (strOq.equals(com.bytedance.sdk.component.utils.mq.oq(com.bytedance.sdk.openadsdk.core.sns.kq())) && !this.rjo.contains(str)) {
                    com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(strKq, this.csi, "");
                    return false;
                }
            } catch (Throwable unused) {
            }
            return true;
        }

        public void syt(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(kq(str));
                this.rjo.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void kq(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strKq = kq(codeId);
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(strKq, this.bob, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(strKq, this.fou, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(strKq, this.oq, str);
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(strKq, this.csi, "");
                com.bytedance.sdk.openadsdk.multipro.fou.fou.kq(strKq, this.rhi, str2);
                this.rjo.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public static oq kq(String str) {
        oq oqVar;
        HashMap<String, oq> map = kq;
        oq oqVar2 = map.get(str);
        if (oqVar2 != null) {
            return oqVar2;
        }
        synchronized (oq.class) {
            try {
                oqVar = map.get(str);
                if (oqVar == null) {
                    oqVar = new oq(com.bytedance.sdk.openadsdk.core.sns.kq(), str);
                    map.put(str, oqVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oqVar;
    }

    private String oq() {
        return CacheDirFactory.getICacheDir(0).kq();
    }

    public static void kq(String str, kq kqVar) {
        oq.put(str, kqVar);
    }

    public void kq(String str, uml umlVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strBob = this.fou.bob(str);
        String strJp = umlVar != null ? umlVar.jp() : "";
        if (TextUtils.isEmpty(strBob) || TextUtils.isEmpty(strJp) || strBob.equals(strJp)) {
            this.fou.syt(str);
        }
    }

    public void kq() {
        String str;
        File[] fileArrListFiles;
        try {
            boolean zRjo = com.bytedance.sdk.openadsdk.core.dgq.rjo(this.csi);
            if (zRjo) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.bob.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.oq.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(oq.this.csi);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zRjo) {
                        try {
                            com.bytedance.sdk.component.utils.rjo.bob(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.bob.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(oq());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.rjo.bob(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    public void kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        uml umlVarRhi;
        if ((kqVar != null && kqVar.rhi() != null && kqVar.rhi().fhf()) || kqVar == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (umlVarRhi = kqVar.rhi()) == null || umlVarRhi.uxv() == 2) {
            return;
        }
        try {
            this.fou.kq(adSlot, kqVar.suf(), kqVar.oq());
        } catch (Throwable unused) {
        }
    }

    public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, boolean z2) {
        if (kqVar == null || !kqVar.csi()) {
            return false;
        }
        if (z2) {
            Iterator<uml> it = kqVar.fou().iterator();
            while (it.hasNext()) {
                if (!kq(it.next())) {
                    it.remove();
                }
            }
        }
        return kqVar.csi();
    }

    public String kq(String str, long j) {
        long jFou = this.fou.fou(str);
        boolean zCsi = this.fou.csi(str);
        if (System.currentTimeMillis() - jFou >= j || zCsi) {
            return null;
        }
        return oq(str);
    }

    private boolean kq(uml umlVar) {
        if (umlVar != null) {
            return ha.bob(umlVar) || umlVar.job() != null;
        }
        return false;
    }
}
