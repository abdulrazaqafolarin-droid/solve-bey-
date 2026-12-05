package com.bytedance.sdk.openadsdk.mq.kq;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.blankj.utilcode.constant.TimeConstants;
import com.bumptech.glide.load.Key;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.mxq;
import com.bytedance.sdk.component.utils.zfx;
import com.bytedance.sdk.openadsdk.core.settings.rjo;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private static volatile bob kq;
    private String bob;
    private final Set<String> csi = Collections.synchronizedSet(new HashSet());
    private String fou;
    private String oq;

    /* JADX INFO: Access modifiers changed from: private */
    public void bob() {
        nz.kq(new syt("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.mq.kq.bob.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mq.oq.kq kqVarOq = com.bytedance.sdk.openadsdk.mq.oq.kq.oq(com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("pag_plb_config", DeviceRequestsHelper.DEVICE_INFO_MODEL, ""));
                if (kqVarOq != null) {
                    bob.this.kq(kqVarOq, null, 0);
                }
            }
        });
    }

    private String csi() {
        if (TextUtils.isEmpty(this.bob)) {
            String str = fou() + File.separator + "common";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.bob = str;
        }
        return this.bob;
    }

    private String fou() {
        if (TextUtils.isEmpty(this.oq)) {
            try {
                File file = new File(sns.kq().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.oq = file.getAbsolutePath();
            } catch (Throwable th) {
                fax.bob("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.oq;
    }

    private String rhi() {
        if (TextUtils.isEmpty(this.fou)) {
            String str = fou() + File.separator + "pregames";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.fou = str;
        }
        return this.fou;
    }

    public void oq() {
        if (rjo.kq()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("pag_plb_config", "last_update_time", 0L);
            final String strKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_res", "");
            long jKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_res_fetch_interval", TimeConstants.HOUR);
            if (jKq <= 0 || jKq > 259200000) {
                jKq = 3600000;
            }
            if (jCurrentTimeMillis < jKq || TextUtils.isEmpty(strKq)) {
                return;
            }
            int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_res_delay_fetch_time", 0);
            if (iKq <= 0) {
                oq(strKq);
            } else {
                suf.oq().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mq.kq.bob.3
                    @Override // java.lang.Runnable
                    public void run() {
                        bob.this.oq(strKq);
                    }
                }, iKq);
            }
        }
    }

    private static String bob(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return "";
        }
        return "." + str.substring(iLastIndexOf + 1);
    }

    public static bob kq() {
        if (kq == null) {
            synchronized (bob.class) {
                try {
                    if (kq == null) {
                        kq = new bob();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(final String str) {
        nz.kq(new syt("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.mq.kq.bob.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.rjo.oq.oq oqVarBob = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().bob();
                try {
                    oqVarBob.oq(com.bytedance.sdk.openadsdk.dgq.fou.kq(oqVarBob, str));
                    com.bytedance.sdk.component.rjo.oq oqVarKq = oqVarBob.kq();
                    if (oqVarKq == null || !oqVarKq.rhi()) {
                        return;
                    }
                    String strFou = oqVarKq.fou();
                    com.bytedance.sdk.openadsdk.mq.oq.kq kqVarOq = com.bytedance.sdk.openadsdk.mq.oq.kq.oq(strFou);
                    com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                    if (kqVarOq != null) {
                        com.bytedance.sdk.openadsdk.mq.oq.kq kqVarOq2 = com.bytedance.sdk.openadsdk.mq.oq.kq.oq(com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("pag_plb_config", DeviceRequestsHelper.DEVICE_INFO_MODEL, ""));
                        if (kqVarOq2 != null && kqVarOq.kq().equals(kqVarOq2.kq())) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("pag_plb_config", DeviceRequestsHelper.DEVICE_INFO_MODEL, strFou);
                        bob.this.kq(kqVarOq, kqVarOq2, 1);
                    }
                } catch (Exception e) {
                    fax.bob("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    public void kq(Map<String, String> map) {
        File[] fileArrListFiles;
        if (rjo.kq()) {
            String strRhi = rhi();
            if (!TextUtils.isEmpty(strRhi)) {
                File file = new File(strRhi);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            try {
                                File fileKq = com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq(file2);
                                if (fileKq != null && fileKq.exists()) {
                                    map.put(file2.getName(), fileKq.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("plb_res_delay_fetch_time", 0);
            if (iKq <= 0) {
                bob();
            } else {
                suf.oq().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mq.kq.bob.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bob.this.bob();
                    }
                }, iKq);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void kq(com.bytedance.sdk.openadsdk.mq.oq.kq kqVar, @Nullable com.bytedance.sdk.openadsdk.mq.oq.kq kqVar2, int i) {
        List<com.bytedance.sdk.openadsdk.mq.oq.kq.C0099kq> listBob = null;
        kq(kqVar.oq(), kqVar2 == null ? null : kqVar2.oq(), 1, i);
        List<com.bytedance.sdk.openadsdk.mq.oq.kq.C0099kq> listBob2 = kqVar.bob();
        if (kqVar2 != null) {
            listBob = kqVar2.bob();
        }
        kq(listBob2, listBob, 2, i);
    }

    private void kq(@Nullable List<com.bytedance.sdk.openadsdk.mq.oq.kq.C0099kq> list, @Nullable List<com.bytedance.sdk.openadsdk.mq.oq.kq.C0099kq> list2, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strCsi = i == 1 ? csi() : rhi();
        for (com.bytedance.sdk.openadsdk.mq.oq.kq.C0099kq c0099kq : list) {
            String strKq = c0099kq.kq();
            String strKq2 = mxq.kq(strKq);
            if (!TextUtils.isEmpty(strKq2)) {
                if (i == 1) {
                    strKq2 = strKq2 + bob(strKq);
                }
                String str = strKq2;
                File file = new File(strCsi, str);
                boolean zExists = file.exists();
                if (i2 == 1) {
                    if (zExists && list2 != null && list2.contains(c0099kq)) {
                        com.bytedance.sdk.openadsdk.core.wki.bob.kq.bob(file);
                    } else {
                        kq(strKq, strCsi, str, i, file, zExists);
                    }
                } else if (!zExists) {
                    kq(strKq, strCsi, str, i, file, zExists);
                }
            }
        }
    }

    private void kq(final String str, final String str2, final String str3, final int i, final File file, final boolean z2) {
        String strConcat;
        if (this.csi.contains(str)) {
            return;
        }
        if (i == 2) {
            strConcat = str3 + ".zip";
        } else {
            strConcat = z2 ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.csi.add(str);
        com.bytedance.sdk.component.rjo.oq.kq kqVarFou = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().fou();
        kqVarFou.oq(str);
        kqVarFou.kq(str2, strConcat);
        final com.bytedance.sdk.component.rjo.oq oqVarKq = kqVarFou.kq();
        this.csi.remove(str);
        if (oqVarKq != null && oqVarKq.rhi() && oqVarKq.csi() != null && oqVarKq.csi().exists()) {
            if (i == 2) {
                nz.oq(new syt("downloadZip") { // from class: com.bytedance.sdk.openadsdk.mq.kq.bob.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (z2) {
                                file.delete();
                            }
                            String str4 = str2 + File.separator + str3;
                            zfx.kq(oqVarKq.csi().getAbsolutePath(), str4);
                            File file2 = new File(str4);
                            File fileKq = com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq(file2);
                            if (fileKq != null && fileKq.exists()) {
                                com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().bob().put(file2.getName(), fileKq.getAbsolutePath());
                            }
                            com.bytedance.sdk.openadsdk.core.wki.bob.kq.oq(file2);
                        } catch (Throwable th) {
                            fax.bob("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i), ", url=", str);
                        }
                        try {
                            oqVarKq.csi().delete();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return;
            } else {
                if (z2) {
                    file.delete();
                    oqVarKq.csi().renameTo(file);
                    return;
                }
                return;
            }
        }
        File file2 = new File(str2 + File.separator + str3 + ".tmp");
        if (file2.exists()) {
            try {
                file2.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public WebResourceResponse kq(String str) {
        if (!rjo.kq()) {
            return null;
        }
        String strKq = mxq.kq(str);
        if (TextUtils.isEmpty(strKq)) {
            return null;
        }
        File file = new File(csi(), strKq + bob(str));
        if (file.exists()) {
            try {
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    return null;
                }
                return new WebResourceResponse(mimeTypeFromExtension, Key.STRING_CHARSET_NAME, new FileInputStream(file));
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
