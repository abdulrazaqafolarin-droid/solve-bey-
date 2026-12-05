package com.bytedance.sdk.openadsdk.component.kq;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.bob.bob;
import com.bytedance.sdk.openadsdk.core.dgq.dgq;
import com.bytedance.sdk.openadsdk.core.dgq.syt;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.fax.kq.kq.fou;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static kq kq(uml umlVar, Activity activity, com.bytedance.sdk.openadsdk.component.syt.kq kqVar) {
        kq kqVar2 = new kq(activity.getApplicationContext(), umlVar, "open_ad", 4, kqVar);
        kqVar2.kq(activity.findViewById(R.id.content));
        kq(activity.getApplicationContext(), umlVar, kqVar2);
        kq(kqVar2, umlVar);
        return kqVar2;
    }

    public static syt oq(uml umlVar, Activity activity, final com.bytedance.sdk.openadsdk.component.syt.kq kqVar, com.bytedance.sdk.openadsdk.component.dgq.oq oqVar) {
        syt sytVar = new syt(activity.getApplicationContext(), umlVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.kq.oq.2
            @Override // com.bytedance.sdk.openadsdk.core.bob.kq, com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(kqVar.bob()));
                kq(map);
                super.kq(view, f, f2, f3, f4, sparseArray, z2);
            }
        };
        sytVar.kq((View) oqVar);
        kq(activity.getApplicationContext(), umlVar, sytVar);
        kq(sytVar, umlVar);
        return sytVar;
    }

    public static dgq kq(uml umlVar, Activity activity, final com.bytedance.sdk.openadsdk.component.syt.kq kqVar, com.bytedance.sdk.openadsdk.component.dgq.oq oqVar) {
        dgq dgqVar = new dgq(activity, umlVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.kq.oq.1
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(kqVar.bob()));
                kq(map);
                super.kq(view, f, f2, f3, f4, sparseArray, z2);
            }
        };
        dgqVar.kq(oqVar);
        kq(activity.getApplicationContext(), umlVar, dgqVar);
        kq(dgqVar, umlVar);
        return dgqVar;
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.bob.oq oqVar, uml umlVar) {
        HashMap map = new HashMap();
        map.put("click_area", Integer.valueOf(umlVar.ea()));
        map.put("openad_creative_type", uml.csi(umlVar) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(ha.bob(umlVar) ? 3 : 1));
        oqVar.kq(map);
    }

    private static void kq(Context context, uml umlVar, com.bytedance.sdk.openadsdk.core.bob.oq oqVar) {
        if (umlVar == null || umlVar.wqw() != 4) {
            return;
        }
        oqVar.kq(fou.kq(context, "open_ad"));
    }
}
