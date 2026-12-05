package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.fou.ubx;
import com.bytedance.adsdk.ugeno.fou.wki;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements wki {
    @Override // com.bytedance.adsdk.ugeno.fou.wki
    public boolean kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, MotionEvent motionEvent, ubx ubxVar, com.bytedance.adsdk.ugeno.fou.fou.bob bobVar2) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            if (kq(bobVar.ubx(), motionEvent.getX(), motionEvent.getY()) && ubxVar != null) {
                ubxVar.kq(bobVar, bobVar2.fou(), bobVar2.rhi().oq());
            }
        }
        return true;
    }

    private boolean kq(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
