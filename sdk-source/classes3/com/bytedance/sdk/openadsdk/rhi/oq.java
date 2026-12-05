package com.bytedance.sdk.openadsdk.rhi;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.syt;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.mxq.bob;
import com.bytedance.sdk.openadsdk.mxq.kq.fou;
import com.bytedance.sdk.openadsdk.utils.ktb;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private static volatile oq kq;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.sns.kq> oq = new ConcurrentHashMap<>();
    private com.bytedance.sdk.openadsdk.sns.kq bob = null;
    private volatile boolean fou = false;
    private volatile HandlerThread csi = null;
    private volatile Handler rhi = null;
    private String rjo = "";
    private int syt = 0;
    private volatile long dgq = 0;
    private final Runnable nn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.6
        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (kq.kq().csi()) {
                        Set<String> setKeySet = oq.this.oq.keySet();
                        if (setKeySet.size() > oq.this.syt) {
                            oq.this.syt = setKeySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(setKeySet.size());
                        arrayList.addAll(oq.this.oq.values());
                        Collections.sort(arrayList);
                        for (int i = 0; i < arrayList.size() && i < 5; i++) {
                            hashSet.add(((com.bytedance.sdk.openadsdk.sns.kq) arrayList.get(i)).oq());
                        }
                        try {
                            for (String str : setKeySet) {
                                com.bytedance.sdk.openadsdk.sns.kq kqVar = (com.bytedance.sdk.openadsdk.sns.kq) oq.this.oq.get(str);
                                if (kqVar != null) {
                                    JSONObject jSONObjectKq = kqVar.kq(jSONObject2);
                                    if (hashSet.contains(str)) {
                                        jSONObject.put(str, jSONObjectKq);
                                    }
                                }
                            }
                            jSONObject.put("common", jSONObject2);
                        } catch (JSONException e) {
                            fax.bob(e.getMessage(), new Object[0]);
                        }
                    } else {
                        try {
                            if (oq.this.bob != null) {
                                jSONObject.put("common", oq.this.bob.kq(jSONObject2));
                            }
                        } catch (JSONException e2) {
                            fax.bob(e2.getMessage(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    fax.bob(th.getMessage(), new Object[0]);
                }
                oq.this.rjo = jSONObject.toString();
                oq oqVar = oq.this;
                oqVar.kq(oqVar.nn, kq.kq().fou());
            } catch (OutOfMemoryError e3) {
                fax.bob(e3.getMessage(), new Object[0]);
            }
        }
    };

    private oq() {
    }

    private void csi() {
        if (this.fou) {
            return;
        }
        this.fou = true;
        kq(this.nn, kq.kq().fou());
    }

    private Handler bob() {
        if (this.csi == null || !this.csi.isAlive()) {
            synchronized (suf.class) {
                try {
                    if (this.csi == null || !this.csi.isAlive()) {
                        this.csi = syt.kq("csj_feature", -1);
                        this.rhi = new Handler(this.csi.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (this.rhi == null) {
            synchronized (suf.class) {
                try {
                    if (this.rhi == null) {
                        this.rhi = new Handler(this.csi.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.rhi;
    }

    private void fou() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.dgq > 10000) {
            bob.kq("track_feature_result", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.1
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                @Nullable
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    oq.this.dgq = jElapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(SDKConstants.PARAM_DEBUG_MESSAGE, String.valueOf(oq.this.syt));
                    return fou.oq().kq("track_feature_result").oq(jSONObject.toString());
                }
            });
        }
    }

    public void oq() {
        try {
            if (kq.kq().bob()) {
                kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!kq.kq().csi()) {
                            if (oq.this.bob != null) {
                                oq.this.bob.kq();
                            }
                        } else {
                            Iterator it = oq.this.oq.keySet().iterator();
                            while (it.hasNext()) {
                                com.bytedance.sdk.openadsdk.sns.kq kqVar = (com.bytedance.sdk.openadsdk.sns.kq) oq.this.oq.get((String) it.next());
                                if (kqVar != null) {
                                    kqVar.kq();
                                }
                            }
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e) {
            fax.bob(e.getMessage(), new Object[0]);
        }
    }

    private void kq(Runnable runnable) {
        if (ktb.kq || runnable == null) {
            return;
        }
        try {
            bob().post(runnable);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(Runnable runnable, long j) {
        if (ktb.kq || runnable == null) {
            return;
        }
        try {
            bob().postDelayed(runnable, j);
        } catch (Throwable unused) {
        }
    }

    public static oq kq() {
        if (kq == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.bob.class) {
                try {
                    if (kq == null) {
                        kq = new oq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public void kq(JSONObject jSONObject) {
        if (kq.kq().bob()) {
            try {
                jSONObject.put("feature_data", this.rjo);
                fou();
            } catch (JSONException e) {
                fax.bob(e.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(@NonNull String str, @NonNull String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && kq.kq().bob()) {
                csi();
                if (kq.kq().csi()) {
                    com.bytedance.sdk.openadsdk.sns.kq kqVar = this.oq.get(str2);
                    if (kqVar == null) {
                        kqVar = new com.bytedance.sdk.openadsdk.sns.kq(str2);
                    }
                    kqVar.kq(str, str3);
                    this.oq.put(str2, kqVar);
                    return;
                }
                if (this.bob == null) {
                    this.bob = new com.bytedance.sdk.openadsdk.sns.kq(str2);
                }
                this.bob.kq(str, str3);
            }
        } catch (OutOfMemoryError e) {
            fax.bob(e.getMessage(), new Object[0]);
        }
    }

    public void kq(@NonNull final String str, @NonNull final String str2, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !kq.kq().bob()) {
            return;
        }
        if (!"show".equals(str) && !"click".equals(str) && !"dislike".equals(str)) {
            if (kq.kq().wcx()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
                kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.3
                    @Override // java.lang.Runnable
                    public void run() {
                        oq.this.kq(str, str2, str3);
                    }
                });
                return;
            }
            return;
        }
        kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.2
            @Override // java.lang.Runnable
            public void run() {
                oq.this.kq(str, str2, str3);
            }
        });
    }

    public void kq(@NonNull final String str, final uml umlVar) {
        if (!TextUtils.isEmpty(str) && kq.kq().bob() && uml.csi(umlVar)) {
            if (!kq.kq().wcx() || umlVar.uc() == 8 || umlVar.uc() == 7 || umlVar.uc() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.4
                        @Override // java.lang.Runnable
                        public void run() {
                            String strPfu = umlVar.pfu();
                            String strJp = umlVar.jp();
                            if (TextUtils.isEmpty(strPfu)) {
                                return;
                            }
                            oq.this.kq(str, strPfu, strJp);
                        }
                    });
                }
            }
        }
    }

    public void kq(@NonNull final String str, final uml umlVar, final String str2) {
        if (TextUtils.isEmpty(str) || !kq.kq().bob()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rhi.oq.5
                @Override // java.lang.Runnable
                public void run() {
                    uml umlVar2 = umlVar;
                    if (umlVar2 == null || TextUtils.isEmpty(umlVar2.pfu())) {
                        return;
                    }
                    oq.this.kq(str, umlVar.pfu(), umlVar.jp() + str2);
                }
            });
        }
    }
}
