package com.bytedance.adsdk.ugeno.fou.fou;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends bob {
    private AtomicBoolean mxq;
    private int nze;
    private int sns;
    private int suf;
    private float ubx;
    private float vvw;
    private String wcx;
    private int wki;

    public csi(Context context) {
        super(context);
        this.wki = 0;
        this.suf = Integer.MAX_VALUE;
        this.nze = Integer.MAX_VALUE;
        this.mxq = new AtomicBoolean(true);
        this.sns = 0;
        this.wcx = "up";
    }

    @Override // com.bytedance.adsdk.ugeno.fou.fou.bob
    public boolean kq(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.csi;
        if (map != null) {
            this.wcx = TextUtils.isEmpty(map.get("direction")) ? "all" : this.csi.get("direction");
            this.wki = com.bytedance.adsdk.ugeno.rjo.bob.kq(this.csi.get("distance"), 0);
            if (this.suf == Integer.MAX_VALUE) {
                this.suf = com.bytedance.adsdk.ugeno.rjo.bob.kq(this.csi.get("frequency"), Integer.MAX_VALUE);
            }
            if (this.nze == Integer.MAX_VALUE) {
                this.nze = com.bytedance.adsdk.ugeno.rjo.bob.kq(this.csi.get("effectiveDuration"), Integer.MAX_VALUE);
            }
            this.sns = com.bytedance.adsdk.ugeno.rjo.bob.kq(this.csi.get("inView"), 0);
            Log.d("GesThrough_UGSlideEvent", "mFrequency: " + this.suf + ", mEffectiveDuration: " + this.nze + ", inEffectiveDuation: " + this.mxq.get());
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        kq();
        return kq(this.oq, motionEvent);
    }

    private void kq() {
        if (this.nze == Integer.MAX_VALUE || this.oq == null || System.currentTimeMillis() - this.oq.ou() < this.nze) {
            return;
        }
        this.mxq.set(false);
        Log.d("GesThrough_UGSlideEvent", "inEffectiveDuation -> false");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    private boolean kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, MotionEvent motionEvent) {
        byte b;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ubx = motionEvent.getX();
            this.vvw = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (this.wki == 0 && this.kq != null) {
                Log.d("GesThrough_UGSlideEvent", "Slide event, check limit");
                return kq(bobVar, x2, y2);
            }
            int iOq = com.bytedance.adsdk.ugeno.rjo.syt.oq(this.nn, x2 - this.ubx);
            int iOq2 = com.bytedance.adsdk.ugeno.rjo.syt.oq(this.nn, y2 - this.vvw);
            switch (this.wcx) {
                case "up":
                    b = 0;
                    break;
                case "all":
                    b = 4;
                    break;
                case "down":
                    b = 1;
                    break;
                case "left":
                    b = 2;
                    break;
                case "right":
                    b = 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                iOq = -iOq2;
            } else if (b == 1) {
                iOq = iOq2;
            } else if (b == 2) {
                iOq = -iOq;
            } else if (b != 3) {
                iOq = (int) Math.abs(Math.sqrt(Math.pow(iOq, 2.0d) + Math.pow(iOq2, 2.0d)));
            }
            if (iOq >= this.wki) {
                Log.d("GesThrough_UGSlideEvent", "Slide event, check limit");
                if (this.kq != null) {
                    this.ubx = 0.0f;
                    this.vvw = 0.0f;
                    return kq(bobVar, x2, y2);
                }
            } else {
                Log.d("GesThrough_UGSlideEvent", "Non-slide event");
                return false;
            }
        }
        return true;
    }

    private boolean kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, float f, float f2) {
        if (this.suf <= 0) {
            Log.d("GesThrough_UGSlideEvent", "frequency <= 0, no trigger slide");
            return false;
        }
        if (!this.mxq.get()) {
            Log.d("GesThrough_UGSlideEvent", "not in effective duration, no trigger slide");
            return false;
        }
        if (this.sns == 1 && !kq(bobVar.ubx(), f, f2)) {
            Log.d("GesThrough_UGSlideEvent", "not in view, no trigger slide");
            return false;
        }
        Log.d("GesThrough_UGSlideEvent", "Slide event, direct handling");
        this.kq.kq(bobVar, this.rhi, this.bob.oq());
        int i = this.suf;
        if (i != Integer.MAX_VALUE) {
            this.suf = i - 1;
        }
        return true;
    }

    private boolean kq(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
