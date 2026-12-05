package com.bytedance.adsdk.ugeno.fou.fou;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends bob implements com.bytedance.adsdk.ugeno.rjo.dgq.kq {
    private int suf;
    private int ubx;
    private int vvw;
    private Handler wki;

    public nn(Context context) {
        super(context);
        this.vvw = 0;
        this.wki = new com.bytedance.adsdk.ugeno.rjo.dgq(Looper.getMainLooper(), this);
        this.suf = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.fou.fou.bob
    public boolean kq(Object... objArr) {
        Map<String, String> map = this.csi;
        if (map != null) {
            int iKq = com.bytedance.adsdk.ugeno.rjo.bob.kq(map.get("loop"), 0);
            this.ubx = iKq;
            if (iKq <= 0) {
                this.suf = -1;
            } else {
                this.suf = iKq;
            }
            this.vvw = com.bytedance.adsdk.ugeno.rjo.bob.kq(this.csi.get("duration"), 0);
        }
        this.wki.sendEmptyMessageDelayed(1001, this.vvw);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.rjo.dgq.kq
    public void kq(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.suf);
        this.kq.kq(this.oq, this.rhi, this.bob.oq());
        int i3 = this.suf + (-1);
        this.suf = i3;
        if (i3 < 0 && (i2 = this.vvw) != 0) {
            this.wki.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.vvw) != 0) {
            this.wki.sendEmptyMessageDelayed(1001, i);
        } else {
            this.wki.removeMessages(1001);
        }
    }
}
