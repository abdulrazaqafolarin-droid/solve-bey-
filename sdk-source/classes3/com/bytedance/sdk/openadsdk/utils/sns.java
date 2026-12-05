package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns {

    public interface kq {
        void kq();

        void kq(com.bytedance.sdk.openadsdk.gm.kq.oq oqVar);
    }

    public static void kq(com.bytedance.sdk.openadsdk.gm.kq kqVar, int i, int i2, kq kqVar2, String str) {
        kq(kqVar, i, i2, kqVar2, str, 0);
    }

    public static void kq(com.bytedance.sdk.openadsdk.gm.kq kqVar, int i, int i2, final kq kqVar2, String str, int i3) {
        Objects.toString(kqVar);
        com.bytedance.sdk.openadsdk.gm.oq.oq().fou().kq(kqVar, new com.bytedance.sdk.openadsdk.gm.kq.kq.InterfaceC0094kq() { // from class: com.bytedance.sdk.openadsdk.utils.sns.1
            @Override // com.bytedance.sdk.openadsdk.gm.kq.kq.InterfaceC0094kq
            public void kq(String str2, com.bytedance.sdk.openadsdk.gm.kq.oq oqVar) {
                kq kqVar3;
                if (oqVar.csi() && (kqVar3 = kqVar2) != null) {
                    kqVar3.kq(oqVar);
                    return;
                }
                kq kqVar4 = kqVar2;
                if (kqVar4 != null) {
                    kqVar4.kq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.gm.kq.kq.InterfaceC0094kq
            public void kq(int i4, String str2, Throwable th) {
                kq kqVar3 = kqVar2;
                if (kqVar3 != null) {
                    kqVar3.kq();
                }
            }
        }, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, null);
    }

    public static Drawable kq(byte[] bArr, int i) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
