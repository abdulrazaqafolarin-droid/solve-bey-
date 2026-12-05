package com.bytedance.sdk.openadsdk.core.csi;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.csi;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rjo;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.wki.bob.bob;
import com.bytedance.sdk.openadsdk.multipro.oq;
import com.bytedance.sdk.openadsdk.mxq.kq.fou;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private final List<String> kq = new CopyOnWriteArrayList();
    private final bob oq = new bob(5, 5, true);
    private final ConcurrentHashMap<String, Long> bob = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.csi.kq$kq, reason: collision with other inner class name */
    public static class C0056kq {
        private static final kq kq = new kq();
    }

    private boolean bob(String str) {
        return !this.kq.contains(str);
    }

    public File oq(String str) {
        String str2;
        String strKq = csi.kq(str);
        if (strKq == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (oq.bob()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        return rjo.kq(sns.kq(), oq.bob(), str2, strKq);
    }

    public void bob() {
        com.bytedance.sdk.openadsdk.mxq.bob.kq("music_preload_start", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.core.csi.kq.2
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                fou fouVarKq = fou.oq().kq("music_preload_start");
                fouVarKq.kq();
                return fouVarKq;
            }
        });
    }

    public static kq kq() {
        return C0056kq.kq;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        List<uml> listFou = kqVar.fou();
        if (listFou == null || listFou.size() == 0) {
            return;
        }
        for (int i = 0; i < listFou.size(); i++) {
            uml umlVar = listFou.get(i);
            if (umlVar != null) {
                kq(umlVar);
            }
        }
    }

    public InputStream kq(String str) {
        File fileOq = oq(str);
        if (fileOq != null && kq(fileOq)) {
            try {
                return new FileInputStream(fileOq);
            } catch (Exception e) {
                fax.bob("MusicCacheManager", e.getMessage());
            }
        }
        return null;
    }

    public void oq() {
        File fileKq = kq(sns.kq(), oq.bob());
        fileKq.getAbsolutePath();
        try {
            this.oq.kq(fileKq);
        } catch (IOException e) {
            fax.kq("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    private void kq(uml umlVar) {
        uml.kq kqVarZp;
        String strDgq;
        if (umlVar == null || (kqVarZp = umlVar.zp()) == null || (strDgq = kqVarZp.dgq()) == null || !strDgq.contains("music_url")) {
            return;
        }
        bob();
        String strOq = kqVarZp.oq();
        if (TextUtils.isEmpty(strOq)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e) {
                fax.bob("MusicCacheManager", e.getMessage());
            }
            kq(0, -1L, 10001, "music url string is null");
            return;
        }
        File fileOq = oq(strOq);
        if (fileOq == null) {
            return;
        }
        fileOq.getPath();
        if (kq(fileOq)) {
            kq(2, -1L, -1, null);
        } else {
            kq(umlVar, strOq, fileOq);
        }
    }

    private boolean kq(File file) {
        return file.exists() && file.length() != 0;
    }

    private void kq(uml umlVar, String str, File file) {
        if (bob(str)) {
            this.bob.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.rjo.oq.kq kqVarFou = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().fou();
            kqVarFou.oq(str);
            kqVarFou.kq(file.getParent(), file.getName());
            kqVarFou.bob(str);
            this.kq.add(str);
            kqVarFou.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.csi.kq.1
                @Override // com.bytedance.sdk.component.rjo.kq.kq
                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                    oqVar.bob();
                    oqVar.kq();
                    String strBob = bobVar.bob();
                    Long l2 = (Long) kq.this.bob.get(strBob);
                    if (oqVar.rhi() && oqVar.csi() != null && oqVar.csi().exists()) {
                        oqVar.csi();
                        if (l2 != null) {
                            kq.this.bob.remove(strBob);
                            kq.this.kq(1, SystemClock.elapsedRealtime() - l2.longValue(), -1, null);
                        }
                        try {
                            rjo.oq(oqVar.csi());
                        } catch (IOException e) {
                            fax.bob("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (oqVar.rhi() || l2 == null) {
                        return;
                    }
                    kq.this.kq(0, SystemClock.elapsedRealtime() - l2.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.rjo.kq.kq
                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                    Long l2 = (Long) kq.this.bob.get(bobVar.bob());
                    if (l2 != null) {
                        kq.this.kq(0, SystemClock.elapsedRealtime() - l2.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File kq(Context context, boolean z2) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (oq.bob()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        return rjo.kq(context, z2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final int i, final long j, final int i2, final String str) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq("music_preload_finish", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.core.csi.kq.3
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i);
                long j2 = j;
                if (j2 != -1) {
                    jSONObject.put("load_duration", j2);
                }
                fou fouVarOq = fou.oq().kq("music_preload_finish").oq(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    fouVarOq.oq(i2);
                    fouVarOq.rhi(str);
                }
                fouVarOq.kq();
                return fouVarOq;
            }
        });
    }

    public void kq(final boolean z2) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq("music_cache", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.core.csi.kq.4
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z2);
                fou fouVarOq = fou.oq().kq("music_cache").oq(jSONObject.toString());
                fouVarOq.kq();
                return fouVarOq;
            }
        });
    }
}
