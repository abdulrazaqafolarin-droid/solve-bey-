package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends vvw {
    public fou(@NonNull Context context) {
        super(context);
        this.oq = false;
    }

    @Override // com.bytedance.sdk.openadsdk.common.vvw
    public void kq() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.fou.1
            @Override // java.lang.Runnable
            public void run() {
                fou fouVar = fou.this;
                if (fouVar.kq != null) {
                    fouVar.setVisibility(0);
                }
            }
        });
    }

    public void kq(uml umlVar, String str, int i, String str2, long j, boolean z2, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, i, str2, SystemClock.elapsedRealtime() - j, z2, i2, j2);
            super.oq();
        }
    }
}
