package com.bytedance.sdk.openadsdk.gm.kq;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.csi.mxq;
import com.bytedance.sdk.component.csi.nn;
import com.bytedance.sdk.component.csi.syt;
import com.bytedance.sdk.component.csi.ubx;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.nn.fou;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.gm.kq.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0094kq {
        void kq(int i, String str, Throwable th);

        void kq(String str, oq oqVar);
    }

    public void kq(com.bytedance.sdk.openadsdk.gm.kq kqVar, final InterfaceC0094kq interfaceC0094kq, int i, int i2, ImageView.ScaleType scaleType, String str, final int i3, uml umlVar) {
        nn nnVarKq = fou.kq(kqVar.kq).kq(kqVar.oq).kq(i).oq(i2).csi(bss.csi(sns.kq())).fou(bss.bob(sns.kq())).oq(str).kq(scaleType).kq(!TextUtils.isEmpty(str));
        if (i3 > 0) {
            nnVarKq.bob(2).kq(new syt() { // from class: com.bytedance.sdk.openadsdk.gm.kq.kq.1
                @Override // com.bytedance.sdk.component.csi.syt
                public Bitmap kq(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.fou.kq.kq(sns.kq(), bitmap, i3);
                }
            });
        } else {
            nnVarKq.bob(1);
        }
        nnVarKq.kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, kqVar.kq, new mxq() { // from class: com.bytedance.sdk.openadsdk.gm.kq.kq.2
            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(ubx ubxVar) {
                kq.this.kq(ubxVar, interfaceC0094kq);
            }

            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(int i4, String str2, Throwable th) {
                kq.this.kq(i4, str2, th, interfaceC0094kq);
            }
        }));
    }

    public void kq(ubx ubxVar, InterfaceC0094kq interfaceC0094kq) {
        if (interfaceC0094kq != null) {
            Object objOq = ubxVar.oq();
            int iKq = kq(ubxVar);
            if (objOq instanceof Drawable) {
                interfaceC0094kq.kq(ubxVar.kq(), new oq((Drawable) objOq, iKq));
                return;
            }
            if (objOq instanceof byte[]) {
                interfaceC0094kq.kq(ubxVar.kq(), new oq((byte[]) objOq, iKq));
                return;
            }
            if (objOq instanceof Bitmap) {
                interfaceC0094kq.kq(ubxVar.kq(), new oq((Bitmap) objOq, ubxVar.bob() instanceof Bitmap ? (Bitmap) ubxVar.bob() : null, iKq));
            } else {
                interfaceC0094kq.kq(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int kq(ubx ubxVar) {
        Object obj;
        Map<String, String> mapFou = ubxVar.fou();
        if (mapFou == null || (obj = mapFou.get("image_size")) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public void kq(int i, String str, Throwable th, InterfaceC0094kq interfaceC0094kq) {
        if (interfaceC0094kq != null) {
            interfaceC0094kq.kq(i, str, th);
        }
    }
}
