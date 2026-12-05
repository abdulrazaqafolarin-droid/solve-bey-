package com.bytedance.sdk.component.dgq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.dgq;
import com.bytedance.sdk.component.utils.fgm;
import com.bytedance.sdk.component.utils.rs;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends bob implements rs.kq {
    private final int bob;
    private final int csi;
    private View.OnTouchListener fax;
    private final List<Integer> fou;
    private String gm;
    private boolean mxq;
    private final int oq;
    private final Context rhi;
    private volatile float rjo;
    private float sns;
    private volatile float syt;
    private long ubx;
    private long vvw;
    private float wcx;
    private int wki;
    private float dgq = -1.0f;
    private float nn = -1.0f;
    private final Handler nze = new rs(dgq.kq().getLooper(), this);
    InterfaceC0037kq kq = new InterfaceC0037kq() { // from class: com.bytedance.sdk.component.dgq.kq.1
        @Override // com.bytedance.sdk.component.dgq.kq.InterfaceC0037kq
        public void kq() {
            if (kq.this.dgq == -1.0f && kq.this.nn == -1.0f && kq.this.vvw == -1) {
                float unused = kq.this.dgq;
                float unused2 = kq.this.nn;
                kq kqVar = kq.this;
                kqVar.dgq = kqVar.rjo;
                kq kqVar2 = kq.this;
                kqVar2.nn = kqVar2.syt;
                kq kqVar3 = kq.this;
                kqVar3.vvw = kqVar3.ubx;
                kq.this.mxq = true;
            }
            float unused3 = kq.this.dgq;
            float unused4 = kq.this.nn;
        }

        @Override // com.bytedance.sdk.component.dgq.kq.InterfaceC0037kq
        public void kq(int i) {
            kq.this.wki = i;
            kq.this.oq();
        }
    };
    private int mq = -1;
    private final List<Integer> suf = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.dgq.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0037kq {
        void kq();

        void kq(int i);
    }

    public kq(Context context, int i, int i2, List<Integer> list, int i3) {
        this.rhi = context;
        if (i == -1) {
            this.oq = fgm.kq(context);
        } else {
            this.oq = fgm.kq(context, i);
        }
        this.bob = fgm.kq(context, i2);
        this.fou = list;
        this.csi = i3;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.ubx = SystemClock.elapsedRealtime();
        this.rjo = x2;
        this.syt = y2;
        if (action == 0) {
            this.sns = x2;
            this.wcx = y2;
        } else if (action == 1 && kq(x2, y2, this.sns, this.wcx, this.rhi)) {
            int iKq = kq(this.rjo, this.syt, this.ubx);
            boolean zContains = this.suf.contains(Integer.valueOf(this.wki));
            kq(view, motionEvent, iKq, !zContains);
            if (!zContains) {
                this.suf.add(Integer.valueOf(this.wki));
            }
            if (iKq == 0) {
                motionEvent.setAction(3);
            }
        }
        View.OnTouchListener onTouchListener = this.fax;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        this.dgq = -1.0f;
        this.nn = -1.0f;
        this.vvw = -1L;
    }

    @Override // com.bytedance.sdk.component.dgq.bob
    public void kq(View.OnTouchListener onTouchListener) {
        this.fax = onTouchListener;
    }

    public InterfaceC0037kq kq() {
        return this.kq;
    }

    private void kq(View view, MotionEvent motionEvent, int i, boolean z2) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z2 ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i);
        jSONObject.put("current_url_index", this.wki);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.nze.sendMessageDelayed(messageObtain, 200L);
    }

    public void kq(String str) {
        this.gm = str;
    }

    private int kq(float f, float f2, long j) {
        if (this.dgq == -1.0f && this.nn == -1.0f && this.vvw == -1) {
            return 1;
        }
        if (!this.fou.contains(Integer.valueOf(this.wki))) {
            return 2;
        }
        if (j - this.vvw > this.csi) {
            oq();
            return 3;
        }
        float fAbs = Math.abs(f - this.dgq);
        float fAbs2 = Math.abs(f2 - this.nn);
        if (fAbs <= this.oq / 2.0f && fAbs2 <= this.bob / 2.0f) {
            return 0;
        }
        oq();
        return 4;
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.mxq ? 1 : 0);
                    this.mxq = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.dgq.kq.kq.kq().oq() != null) {
                com.bytedance.sdk.component.dgq.kq.kq.kq().oq().kq(this.gm, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
