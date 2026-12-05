package com.bytedance.sdk.component.dgq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.fax;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends bob {
    private final long bob;
    private final rhi csi;
    private float dgq;
    private final Context fou;
    private final View.OnTouchListener kq;
    private String nn;
    private final int oq;
    private View.OnTouchListener rhi;
    private long rjo = -1;
    private float syt;

    public fou(Context context, View.OnTouchListener onTouchListener, int i, long j, rhi rhiVar) {
        this.fou = context;
        this.kq = onTouchListener;
        this.oq = i;
        this.bob = j;
        this.csi = rhiVar;
    }

    private boolean kq(long j) {
        long j2 = this.rjo;
        if (j2 == -1) {
            this.rjo = j;
            return false;
        }
        int i = this.oq;
        if (i == 1) {
            if (j - j2 <= this.bob) {
                return true;
            }
            this.rjo = j;
            return false;
        }
        if (i == 2) {
            if (j - j2 <= this.bob) {
                this.rjo = j;
                return true;
            }
            this.rjo = j;
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        if (action == 0) {
            this.syt = x2;
            this.dgq = y2;
        } else if (action == 1 && kq(x2, y2, this.syt, this.dgq, this.fou)) {
            if (kq(SystemClock.elapsedRealtime())) {
                motionEvent.setAction(3);
                kq(1, x2, y2);
            } else {
                kq(0, x2, y2);
            }
        }
        View.OnTouchListener onTouchListener = this.kq;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener2 = this.rhi;
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void kq(int i, float f, float f2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_interceptor", i);
            jSONObject2.put("click_x", f);
            jSONObject2.put("click_y", f2);
            jSONObject.put("lp_click_type", this.oq);
            jSONObject.put("lp_click_interval", this.bob);
        } catch (Throwable th) {
            fax.kq("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        }
        if (com.bytedance.sdk.component.dgq.kq.kq.kq().oq() != null) {
            com.bytedance.sdk.component.dgq.kq.oq oqVarOq = com.bytedance.sdk.component.dgq.kq.kq.kq().oq();
            rhi rhiVar = this.csi;
            oqVarOq.kq(rhiVar != null ? rhiVar.getMaterialMeta() : null, this.nn, "click_interval_intercept", jSONObject, jSONObject2);
        }
    }

    public void kq(String str) {
        this.nn = str;
    }

    @Override // com.bytedance.sdk.component.dgq.bob
    public void kq(View.OnTouchListener onTouchListener) {
        this.rhi = onTouchListener;
    }
}
