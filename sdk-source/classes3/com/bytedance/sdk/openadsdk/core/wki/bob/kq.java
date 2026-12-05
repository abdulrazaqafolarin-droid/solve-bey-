package com.bytedance.sdk.openadsdk.core.wki.bob;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.csi;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rjo;
import com.bytedance.sdk.component.utils.zfx;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.mq.kq.fou;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static volatile kq kq;
    private String oq;
    private final Map<uml, oq> bob = new ConcurrentHashMap();
    private final Map<String, JSONObject> fou = new ConcurrentHashMap();
    private final AtomicBoolean csi = new AtomicBoolean(false);
    private final Set<String> rhi = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.rjo.oq.kq> rjo = new ConcurrentHashMap<>();
    private final Map<String, String> syt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wki.bob.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0083kq {
        void kq(boolean z2);
    }

    public static class oq {
        long bob;
        long fou;
        long kq;
        long oq;

        private oq() {
        }

        public oq bob(long j) {
            this.bob = j;
            return this;
        }

        public oq fou(long j) {
            this.fou = j;
            return this;
        }

        public long kq() {
            return this.oq - this.kq;
        }

        public long oq() {
            return this.fou - this.bob;
        }

        public oq kq(long j) {
            this.kq = j;
            return this;
        }

        public oq oq(long j) {
            this.oq = j;
            return this;
        }
    }

    private kq() {
    }

    public static void bob(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    private boolean csi(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File fou(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return csi(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    public void oq() {
        if (this.csi.get()) {
            return;
        }
        nz.kq(new syt("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.wki.bob.kq.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strFou = kq.this.fou();
                    if (!TextUtils.isEmpty(strFou)) {
                        File file = new File(strFou);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    try {
                                        File fileKq = kq.kq(file2);
                                        if (fileKq != null && fileKq.exists()) {
                                            kq.this.syt.put(file2.getName(), fileKq.getAbsolutePath());
                                        }
                                        kq.this.kq(kq.this.fou(fileKq), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                com.bytedance.sdk.openadsdk.mq.kq.bob.kq().kq(kq.this.syt);
                kq.this.csi.set(true);
            }
        });
    }

    private String csi() {
        if (TextUtils.isEmpty(this.oq)) {
            try {
                File file = new File(sns.kq().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.oq = file.getAbsolutePath();
            } catch (Throwable th) {
                fax.bob("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.oq;
    }

    public static void oq(File file) {
        bob(file);
        try {
            dgq.oq().suf().kq(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String fou() {
        File file = new File(csi(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static kq kq() {
        if (kq == null) {
            synchronized (kq.class) {
                try {
                    if (kq == null) {
                        kq = new kq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public void oq(uml umlVar) {
        if (umlVar == null || umlVar.job() == null || TextUtils.isEmpty(umlVar.job().wki()) || !com.bytedance.sdk.openadsdk.jhe.kq.kq("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.rjo.oq.kq kqVar = this.rjo.get(umlVar.job().wki());
        if (kqVar != null) {
            kqVar.oq();
        }
    }

    public Map<String, String> bob() {
        return this.syt;
    }

    public boolean kq(uml umlVar) {
        if (this.csi.get() && umlVar != null && umlVar.job() != null && umlVar.job().wki() != null) {
            try {
                if (!TextUtils.isEmpty(this.syt.get(csi.kq(umlVar.job().wki())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject kq(File file, boolean z2) {
        byte[] bArrFou;
        String strOq;
        try {
            if (!csi(file) || (bArrFou = rjo.fou(file)) == null || bArrFou.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                strOq = com.bytedance.sdk.component.utils.kq.bob(new String(bArrFou));
            } else {
                strOq = com.bytedance.sdk.component.fou.kq.oq(new String(bArrFou), com.bytedance.sdk.openadsdk.core.kq.oq());
            }
            if (TextUtils.isEmpty(strOq)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strOq);
            if (z2 && jSONObject.length() > 0) {
                this.fou.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse kq(String str, String str2, String str3) {
        String mimeTypeFromExtension;
        File fileKq;
        try {
            WebResourceResponse webResourceResponseKq = com.bytedance.sdk.openadsdk.mq.kq.bob.kq().kq(str3);
            if (webResourceResponseKq != null) {
                return webResourceResponseKq;
            }
            if (this.csi.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                try {
                    if ((str3.startsWith("http://") || str3.startsWith("https://")) && str3.contains("?")) {
                        str3 = str3.split("\\?")[0];
                        if (str3.endsWith("/")) {
                            str3 = str3.substring(0, str3.length() - 1);
                        }
                    }
                    mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str3));
                } catch (Throwable unused) {
                    mimeTypeFromExtension = null;
                }
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    return null;
                }
                String strKq = csi.kq(str);
                if (TextUtils.isEmpty(strKq)) {
                    return null;
                }
                String str4 = this.syt.get(strKq);
                if (!TextUtils.isEmpty(str4)) {
                    fileKq = new File(str4);
                } else {
                    fileKq = kq(new File(fou(), strKq));
                    if (fileKq != null && fileKq.exists()) {
                        this.syt.put(strKq, fileKq.getAbsolutePath());
                    }
                }
                if (fileKq != null && fileKq.exists()) {
                    String strKq2 = kq(str2);
                    if (TextUtils.isEmpty(strKq2)) {
                        return null;
                    }
                    String strReplace = str3.replace(strKq2, "");
                    if (!TextUtils.isEmpty(strReplace) && !strReplace.startsWith("https://") && !strReplace.startsWith("http://")) {
                        File file = new File(fileKq, strReplace);
                        if (file.exists() && kq(strKq, strReplace, file) && file.getCanonicalPath().startsWith(fileKq.getCanonicalPath())) {
                            return new WebResourceResponse(mimeTypeFromExtension, "utf-8", new FileInputStream(file));
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            fax.kq("PlayableCache", "playable intercept error: ", th);
        }
        return null;
    }

    public static File kq(File file) {
        File[] fileArrListFiles;
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile() && "index.html".equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : fileArrListFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return kq(file3);
                }
            }
        }
        return null;
    }

    private String kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            String str3 = strArrSplit[0];
            if (str3 != null && str3.endsWith("index.html")) {
                str = strArrSplit[0];
            }
        }
        return str.replace("index.html", "");
    }

    private boolean kq(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.fou.get(str);
            if (jSONObject == null) {
                return true;
            }
            String strOptString = jSONObject.optString(str2);
            if (strOptString != null && strOptString.equalsIgnoreCase(csi.kq(file))) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"[ByDesign4.2]BadDomainNameVerifier"})
    public void kq(final uml umlVar, final InterfaceC0083kq interfaceC0083kq) {
        File file;
        if (fou.kq().oq() && umlVar != null && ha.rhi(umlVar) && umlVar.clh() != null && !TextUtils.isEmpty(umlVar.clh().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, -705, "server bidding pre render");
            kq(interfaceC0083kq, false);
            return;
        }
        if (umlVar != null && umlVar.job() != null && !TextUtils.isEmpty(umlVar.job().wki())) {
            final String strWki = umlVar.job().wki();
            if (this.rhi.contains(strWki)) {
                return;
            }
            this.bob.put(umlVar, new oq().kq(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar);
            String strKq = csi.kq(strWki);
            final File file2 = new File(fou(), strKq);
            String str = this.syt.get(strKq);
            if (TextUtils.isEmpty(str)) {
                file = kq(file2);
                if (file != null && file.exists()) {
                    this.syt.put(strKq, file.getAbsolutePath());
                }
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, -702, (String) null);
                bob(file2);
                this.bob.remove(umlVar);
                kq(interfaceC0083kq, true);
                return;
            }
            try {
                rjo.bob(file2);
            } catch (Throwable unused) {
            }
            this.rhi.add(strWki);
            File file3 = new File(csi(), strKq + ".zip");
            com.bytedance.sdk.component.rjo.oq.kq kqVarFou = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().fou();
            this.rjo.put(strWki, kqVarFou);
            kqVarFou.oq(strWki);
            kqVarFou.kq(file3.getParent(), file3.getName());
            kqVarFou.kq(7);
            kqVarFou.kq("playable_download");
            kqVarFou.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.bob.kq.2
                @Override // com.bytedance.sdk.component.rjo.kq.kq
                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, final com.bytedance.sdk.component.rjo.oq oqVar) {
                    kq.this.rhi.remove(strWki);
                    kq.this.rjo.remove(strWki);
                    final oq oqVar2 = (oq) kq.this.bob.remove(umlVar);
                    if (oqVar2 != null) {
                        oqVar2.oq(System.currentTimeMillis());
                    }
                    if (oqVar.rhi() && oqVar.csi() != null && oqVar.csi().exists()) {
                        nz.oq(new syt("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.wki.bob.kq.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean z2;
                                long jKq;
                                long jOq;
                                try {
                                    oq oqVar3 = oqVar2;
                                    if (oqVar3 != null) {
                                        oqVar3.bob(System.currentTimeMillis());
                                    }
                                    zfx.kq(oqVar.csi().getAbsolutePath(), file2.getAbsolutePath());
                                    oq oqVar4 = oqVar2;
                                    if (oqVar4 != null) {
                                        oqVar4.fou(System.currentTimeMillis());
                                    }
                                    oq oqVar5 = oqVar2;
                                    if (oqVar5 != null) {
                                        jKq = oqVar5.kq();
                                        jOq = oqVar2.oq();
                                    } else {
                                        jKq = 0;
                                        jOq = 0;
                                    }
                                    com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, jKq, jOq);
                                    kq.oq(file2);
                                    z2 = true;
                                    try {
                                        File fileKq = kq.kq(file2);
                                        if (fileKq != null && fileKq.exists()) {
                                            kq.this.syt.put(file2.getName(), fileKq.getAbsolutePath());
                                        }
                                        kq.this.kq(kq.this.fou(fileKq), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th) {
                                    fax.kq("PlayableCache", "unzip error: ", th);
                                    com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, -704, th.getMessage());
                                    z2 = false;
                                }
                                try {
                                    oqVar.csi().delete();
                                } catch (Throwable unused3) {
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                kq.this.kq(interfaceC0083kq, z2);
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, oqVar.kq() != 0 ? oqVar.kq() : -700, (String) null);
                        kq.this.kq(interfaceC0083kq, false);
                    }
                }

                @Override // com.bytedance.sdk.component.rjo.kq.kq
                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                    kq.this.rhi.remove(strWki);
                    kq.this.rjo.remove(strWki);
                    kq.this.bob.remove(umlVar);
                    com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, -700, iOException.getMessage());
                    kq.this.kq(interfaceC0083kq, false);
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.core.wki.bob.oq.kq(umlVar, -701, (String) null);
        kq(interfaceC0083kq, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final InterfaceC0083kq interfaceC0083kq, final boolean z2) {
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.bob.kq.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0083kq interfaceC0083kq2 = interfaceC0083kq;
                if (interfaceC0083kq2 != null) {
                    interfaceC0083kq2.kq(z2);
                }
            }
        });
    }
}
