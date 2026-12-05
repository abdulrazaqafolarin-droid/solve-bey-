package com.bytedance.sdk.openadsdk.core.bob;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.mxq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.vvw;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends bob {
    private static int wf = Integer.MIN_VALUE;
    private boolean bob;
    public mxq csi;
    protected WeakReference<View> dgq;
    protected Context fou;
    protected int gm;
    private String kq;
    protected Map<String, Object> mxq;
    protected vvw nn;
    protected com.bytedance.sdk.openadsdk.fax.kq.kq.bob nze;
    private WeakReference<Activity> oq;
    protected final uml rhi;
    protected final String rjo;
    protected com.bytedance.sdk.openadsdk.core.fou.kq sns;
    protected boolean suf;
    protected final int syt;
    protected kq ubx;
    protected PAGNativeAd vvw;
    protected com.bytedance.sdk.openadsdk.core.dgq.oq wcx;
    protected com.bykv.vk.openvk.kq.kq.kq.fou.bob wki;

    public interface kq {
        void kq(View view, int i);
    }

    public oq(@NonNull Context context, @NonNull uml umlVar, @NonNull String str, int i) {
        this.suf = false;
        this.gm = 0;
        this.bob = false;
        this.fou = context;
        this.rhi = umlVar;
        this.rjo = str;
        this.syt = i;
    }

    public void bob(int i) {
        this.ebt = i;
    }

    public void csi(boolean z2) {
        this.suf = z2;
    }

    public View fou() {
        WeakReference<Activity> weakReference = this.oq;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.oq.get().findViewById(R.id.content);
    }

    public boolean kq(vvw vvwVar, Map<String, Object> map) {
        return false;
    }

    public void oq(int i) {
        this.ibd = i;
    }

    public static boolean oq(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || kq(view.getContext()) == view.getId() || com.bytedance.sdk.openadsdk.utils.mxq.aqe == view.getId() || com.bytedance.sdk.openadsdk.utils.mxq.wt == view.getId();
    }

    public String csi() {
        return this.kq;
    }

    public void kq(com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar) {
        this.nze = bobVar;
    }

    public void fou(int i) {
        this.gm = i;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.dgq.oq oqVar) {
        this.wcx = oqVar;
    }

    public void kq(PAGNativeAd pAGNativeAd) {
        this.vvw = pAGNativeAd;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.fou.kq kqVar) {
        this.sns = kqVar;
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar) {
        this.wki = bobVar;
    }

    public void kq(kq kqVar) {
        this.ubx = kqVar;
    }

    public void kq(Activity activity) {
        if (activity == null) {
            return;
        }
        this.oq = new WeakReference<>(activity);
    }

    public oq(@NonNull Context context, @NonNull uml umlVar, @NonNull String str, int i, boolean z2) {
        this(context, umlVar, str, i);
        this.bob = z2;
    }

    public void kq(View view) {
        if (view == null) {
            return;
        }
        this.dgq = new WeakReference<>(view);
    }

    public void kq(Map<String, Object> map) {
        Map<String, Object> map2 = this.mxq;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.mxq);
        }
        this.mxq = map;
    }

    public void kq(int i) {
        this.rs = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.bob
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        int i;
        boolean z3;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        if (this.fou == null) {
            this.fou = sns.kq();
        }
        if ((this.bob || !kq(view, 1, f, f2, f3, f4, sparseArray, z2)) && this.fou != null) {
            mxq mxqVar = this.csi;
            if (mxqVar != null) {
                int i2 = mxqVar.syt;
                JSONObject jSONObject3 = mxqVar.dgq;
                JSONObject jSONObject4 = mxqVar.wki;
                z3 = mxqVar.suf;
                i = i2;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i = -1;
                z3 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j = this.nb;
            long j2 = this.ou;
            WeakReference<View> weakReference = this.dgq;
            vvw vvwVarKq = kq(f, f2, f3, f4, sparseArray, j, j2, weakReference == null ? null : weakReference.get(), csi(), bss.syt(this.fou), bss.nn(this.fou), bss.dgq(this.fou), i, jSONObject, jSONObject2);
            this.nn = vvwVarKq;
            if (kq(vvwVarKq, this.mxq)) {
                return;
            }
            if (this.wki != null) {
                if (this.mxq == null) {
                    this.mxq = new HashMap();
                }
                this.mxq.put("duration", Long.valueOf(this.wki.rhi()));
            }
            uml umlVar = this.rhi;
            if (!this.bob && !z3) {
                kq kqVar = this.ubx;
                if (kqVar != null) {
                    kqVar.kq(view, -1);
                }
                if (kq(view, z2)) {
                    boolean zOq = ha.oq(umlVar);
                    String strKq = zOq ? this.rjo : wol.kq(this.syt);
                    if (view != null) {
                        try {
                            if (Boolean.TRUE.equals(view.getTag(520093762))) {
                                nz.kq(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity activityKq = view != null ? com.bytedance.sdk.component.utils.oq.kq(view) : null;
                    boolean zKq = nz.kq(activityKq == null ? this.fou : activityKq, umlVar, this.syt, this.vvw, this.sns, strKq, this.nze, zOq, 0);
                    nz.kq(false);
                    if (zKq || umlVar == null || umlVar.ne() == null || umlVar.ne().bob() != 2) {
                        if (umlVar != null && !zKq && TextUtils.isEmpty(umlVar.ze()) && com.bytedance.sdk.openadsdk.fou.oq.kq(this.rjo)) {
                            com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.fou, this.rjo).kq(umlVar);
                        }
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, this.nn, this.rjo, zKq, this.mxq, z2 ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, this.nn, this.rjo, true, this.mxq, z2 ? 1 : 2);
            com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = umlVar.ovs();
            if (fouVarOvs == null || umlVar.bns() || (fouVarKq = fouVarOvs.kq()) == null) {
                return;
            }
            com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.wki;
            fouVarKq.rjo(bobVar != null ? bobVar.rhi() : 0L);
        }
    }

    public boolean kq(View view, boolean z2) {
        return kq(view, this.rhi, z2);
    }

    public static boolean kq(View view, uml umlVar, boolean z2) {
        if (view != null && umlVar != null) {
            try {
                int i = com.bytedance.sdk.component.adexpress.dynamic.kq.fax;
                String strValueOf = String.valueOf(view.getTag(i));
                if (view.getTag(i) != null && !TextUtils.isEmpty(strValueOf)) {
                    if ("click".equals(strValueOf)) {
                        return z2;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (oq(view)) {
                return umlVar.wj() != 1 || z2;
            }
            if (umlVar.qdf() == 1 && !z2) {
                return false;
            }
        }
        return true;
    }

    public vvw kq(float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, long j, long j2, View view, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        return new vvw.kq().rhi(f).csi(f2).fou(f3).bob(f4).oq(j).kq(j2).kq(bss.kq(view)).oq(bss.bob(view)).fou(this.ebt).csi(this.ibd).rhi(this.rs).kq(sparseArray).oq(dgq.oq().kq() ? 1 : 2).kq(str).kq(f5).bob(i).oq(f6).kq(i2).kq(jSONObject).oq(jSONObject2).kq();
    }

    public boolean kq(View view, int i, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        if (this.wcx == null) {
            return false;
        }
        this.wcx.kq(view, i, new mxq.kq().fou(f).bob(f2).oq(f3).kq(f4).oq(this.nb).kq(this.ou).kq(sparseArray).kq(z2).kq());
        return true;
    }

    private static int kq(Context context) {
        if (wf == Integer.MIN_VALUE) {
            wf = com.bytedance.sdk.component.utils.uml.csi(context, "btn_native_creative");
        }
        return wf;
    }

    public void kq(String str) {
        this.kq = str;
    }
}
