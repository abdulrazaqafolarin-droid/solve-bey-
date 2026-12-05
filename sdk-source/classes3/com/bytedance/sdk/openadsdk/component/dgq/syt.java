package com.bytedance.sdk.openadsdk.component.dgq;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt {
    private static boolean kq;
    private static Drawable oq;
    private sns bob;
    private TextView fou;

    public static Drawable bob() {
        return oq;
    }

    public void kq(bob bobVar, uml umlVar, float f, float f2, boolean z2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (bobVar != null) {
            this.bob = bobVar.getHostAppIcon();
            this.fou = bobVar.getHostAppName();
            View userInfo = bobVar.getUserInfo();
            if (bobVar instanceof fou) {
                sns snsVar = this.bob;
                if (snsVar != null && (layoutParams2 = snsVar.getLayoutParams()) != null) {
                    if (umlVar.nvp() == 1) {
                        int iOq = bss.oq(this.bob.getContext(), 40.0f);
                        layoutParams2.width = iOq;
                        layoutParams2.height = iOq;
                    } else {
                        int iOq2 = bss.oq(this.bob.getContext(), 30.0f);
                        layoutParams2.width = iOq2;
                        layoutParams2.height = iOq2;
                    }
                    this.bob.setLayoutParams(layoutParams2);
                }
                if (this.fou != null) {
                    if (umlVar.nvp() == 1) {
                        this.fou.setTextSize(30.0f);
                    } else {
                        this.fou.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (umlVar.nvp() == 1) {
                        layoutParams.height = bss.oq(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = bss.oq(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.dgq.syt.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void oq() {
        if (kq) {
            return;
        }
        try {
            int iDgq = dgq.oq().dgq();
            if (iDgq != 0) {
                oq = com.bytedance.sdk.openadsdk.core.sns.kq().getResources().getDrawable(iDgq);
            }
            kq = true;
        } catch (Throwable unused) {
            kq = true;
        }
    }

    public void kq() {
        String strSyt = dgq.oq().syt();
        if (TextUtils.isEmpty(strSyt)) {
            this.fou.setVisibility(8);
        } else {
            this.fou.setText(strSyt);
        }
        oq();
        try {
            Drawable drawable = oq;
            if (drawable == null) {
                this.bob.setVisibility(8);
                return;
            }
            this.bob.setImageDrawable(drawable);
            if (this.fou.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.bob.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.bob.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.bob.setVisibility(8);
        }
    }
}
