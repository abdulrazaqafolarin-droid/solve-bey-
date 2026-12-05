package com.bytedance.sdk.openadsdk.core.vvw.bob;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.rjo;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.csi;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.facebook.GraphResponse;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    public static final List<String> kq = Arrays.asList("video/mp4", "video/3gpp");
    private static final ConcurrentHashMap<String, Boolean> oq = new ConcurrentHashMap<>();

    private static double oq(String str) {
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1664118616) {
            return (iHashCode == 1331848029 && str.equals("video/mp4")) ? 1.5d : 1.0d;
        }
        str.equals("video/3gpp");
        return 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(uml umlVar, File file, csi.kq kqVar, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.vvw.kq.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.vvw.kq.kq.csi(sns.kq(), 0, 0);
        com.bytedance.sdk.openadsdk.core.vvw.kq kqVarKq = csiVar.kq((String) null, file, new ArrayList());
        if (kqVarKq != null) {
            kqVar.kq(kqVarKq.kq());
            kqVar.kq(kqVarKq.wki());
        }
        oq(umlVar, kqVar.bob(), true, j);
        kq(umlVar, "vast_url", kqVarKq, jElapsedRealtime, csiVar.rhi);
        oq();
    }

    public static double kq(int i, double d, int i2, int i3, int i4, @Nullable String str) {
        double dKq = kq(i, d, i2, i3);
        return oq(str) * (1.0d / ((dKq + 1.0d) + kq(i4)));
    }

    private static double kq(int i, double d, int i2, int i3) {
        return (d > 0.0d ? Math.abs(d - (i3 > 0 ? ((double) i2) / ((double) i3) : 0.0d)) : 0.0d) + (i > 0 ? Math.abs((i - i2) / i) : 0.0d);
    }

    private static double kq(int i) {
        int iMax = Math.max(i, 0);
        if (700 > iMax || iMax > 1500) {
            return Math.min(Math.abs(700 - iMax) / 700.0f, Math.abs(TTAdConstant.STYLE_SIZE_RADIO_3_2 - iMax) / 1500.0f);
        }
        return 0.0d;
    }

    private static void oq() {
        File[] fileArrListFiles;
        File fileKq = kq(sns.kq(), com.bytedance.sdk.openadsdk.multipro.oq.bob());
        if (fileKq == null || (fileArrListFiles = fileKq.listFiles()) == null || fileArrListFiles.length <= 5) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.fou.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public int compare(File file, File file2) {
                if (file.lastModified() < file2.lastModified()) {
                    return -1;
                }
                return file.lastModified() > file2.lastModified() ? 1 : 0;
            }
        });
        int length = fileArrListFiles.length - 5;
        for (int i = 0; i < fileArrListFiles.length && i < length; i++) {
            File file = fileArrListFiles[i];
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void kq(uml umlVar) {
        csi csiVarQns;
        ArrayList<csi.kq> arrayListKq;
        if (umlVar == null || !csi.kq(umlVar) || (csiVarQns = umlVar.qns()) == null || (arrayListKq = csiVarQns.kq()) == null || arrayListKq.isEmpty()) {
            return;
        }
        for (csi.kq kqVar : arrayListKq) {
            String strFou = kqVar.fou();
            if (!TextUtils.isEmpty(strFou)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.openadsdk.core.vvw.kq.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.vvw.kq.kq.csi(sns.kq(), 0, 0);
                com.bytedance.sdk.openadsdk.core.vvw.kq kqVarKq = csiVar.kq(strFou, (File) null, new ArrayList());
                if (kqVarKq != null) {
                    kqVar.kq(kqVarKq.kq());
                    kqVar.kq(kqVarKq.wki());
                }
                kq(umlVar, "vast_content", kqVarKq, jElapsedRealtime, csiVar.rhi);
            }
            kq(umlVar, kqVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(uml umlVar, final String str, final boolean z2, final long j) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, umlVar.csi(), "track_url_request_result", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.fou.3
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", str);
                    jSONObject.put("duration", j);
                    jSONObject.put(GraphResponse.SUCCESS_KEY, z2);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void oq(final uml umlVar, final String str, final com.bytedance.sdk.openadsdk.core.vvw.kq kqVar, final long j, final com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq kqVar2) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(new syt("vast_parser2") { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.fou.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    com.bytedance.sdk.openadsdk.core.vvw.kq kqVar3 = kqVar;
                    String str2 = "load_vast_fail";
                    if (kqVar3 == null) {
                        com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq kqVar4 = kqVar2;
                        if (kqVar4 != null) {
                            jSONObject.put("error_code", kqVar4.kq);
                        }
                    } else if (TextUtils.isEmpty(kqVar3.dgq()) || TextUtils.isEmpty(kqVar.rhi()) || kqVar.syt() <= 0.0d) {
                        jSONObject.put("error_code", -3);
                    } else {
                        str2 = "load_vast_success";
                    }
                    com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.vvw.kq kqVar5 = kqVar;
                    if (kqVar5 == null || kqVar5.oq() == null || !TextUtils.isEmpty(kqVar.oq().rhi())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", 1000);
                        jSONObject2.put("description", "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, str, "load_vast_icon_fail", jSONObject2);
                    kqVar.kq((com.bytedance.sdk.openadsdk.core.vvw.oq) null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        List<uml> listFou = kqVar.fou();
        if (listFou != null) {
            Iterator<uml> it = listFou.iterator();
            while (it.hasNext()) {
                kq(it.next());
            }
        }
    }

    private static void kq(final uml umlVar, final csi.kq kqVar) {
        File fileKq;
        String strBob = kqVar.bob();
        if (TextUtils.isEmpty(strBob)) {
            return;
        }
        final String str = strBob + umlVar.jp();
        ConcurrentHashMap<String, Boolean> concurrentHashMap = oq;
        if (concurrentHashMap.containsKey(str) || (fileKq = kq(str)) == null) {
            return;
        }
        if (fileKq.exists() && fileKq.length() > 0) {
            oq(umlVar, fileKq, kqVar, 0L);
            return;
        }
        concurrentHashMap.put(str, Boolean.TRUE);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.rjo.oq.kq kqVarFou = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().fou();
        kqVarFou.oq(strBob);
        kqVarFou.kq(fileKq.getParent(), fileKq.getName());
        kqVarFou.bob(strBob);
        kqVarFou.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.fou.1
            @Override // com.bytedance.sdk.component.rjo.kq.kq
            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                if (oqVar.rhi() && oqVar.csi() != null && oqVar.csi().exists()) {
                    fou.oq(umlVar, oqVar.csi(), kqVar, SystemClock.elapsedRealtime() - jElapsedRealtime);
                } else {
                    fou.oq(umlVar, kqVar.bob(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                fou.oq.remove(str);
            }

            @Override // com.bytedance.sdk.component.rjo.kq.kq
            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                fou.oq(umlVar, kqVar.bob(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                fou.oq.remove(str);
            }
        });
    }

    public static File kq(String str) {
        String strKq = com.bytedance.sdk.component.utils.csi.kq(str);
        if (strKq == null) {
            return null;
        }
        return rjo.kq(sns.kq(), com.bytedance.sdk.openadsdk.multipro.oq.bob(), new File(CacheDirFactory.getRootDir()).getName() + "/vast/", strKq);
    }

    private static File kq(Context context, boolean z2) {
        return rjo.kq(context, z2, new File(CacheDirFactory.getRootDir()).getName() + "/vast/");
    }

    public static void kq(final uml umlVar, final String str, final com.bytedance.sdk.openadsdk.core.vvw.kq kqVar, final long j, final com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq kqVar2) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(new syt("vast_parser1") { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.fou.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    jSONObject.put("from", str);
                    if (kqVar != null) {
                        uml umlVar2 = umlVar;
                        com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar2, umlVar2.csi(), "track_load_vast_success", jSONObject);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq kqVar3 = kqVar2;
                    if (kqVar3 != null) {
                        jSONObject.put("error_code", kqVar3.kq);
                    }
                    uml umlVar3 = umlVar;
                    com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar3, umlVar3.csi(), "track_load_vast_fail", jSONObject);
                } catch (Exception unused) {
                }
            }
        });
    }
}
