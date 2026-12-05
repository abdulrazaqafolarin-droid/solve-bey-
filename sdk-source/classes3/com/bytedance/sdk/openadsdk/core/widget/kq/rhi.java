package com.bytedance.sdk.openadsdk.core.widget.kq;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi implements rs.kq {
    String dgq;
    private long fgm;
    WebView fou;
    long gm;
    private final boolean ibd;
    Context kq;
    long mxq;
    int nn;
    float nze;
    uml oq;
    boolean rjo;
    boolean sns;
    float suf;
    boolean syt;
    float ubx;
    float vvw;
    boolean wcx;
    float wki;
    private boolean zfx;
    private final Handler ebt = new rs(suf.oq().getLooper(), this);
    String bob = "landingpage";
    int rhi = 0;
    private final String rs = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String ha = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    kq nb = new kq() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.rhi.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq
        public void kq() {
            rhi rhiVar = rhi.this;
            rhiVar.syt = true;
            rhiVar.rhi();
            rhi rhiVar2 = rhi.this;
            rhiVar2.kq(2, rhiVar2.dgq, rhiVar2.nn);
        }
    };
    GestureDetector ou = new GestureDetector(sns.kq(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.rhi.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            rhi.this.sns = true;
            return false;
        }
    });
    int csi = sns.fou().jhe();
    Map<Integer, Long> fax = new HashMap();
    Map<Integer, Float> mq = new HashMap();
    Map<Integer, Long> jhe = new HashMap();
    List<Integer> uml = new ArrayList();

    public interface kq {
        void kq();
    }

    public rhi(WebView webView, uml umlVar, Context context, boolean z2) {
        this.oq = umlVar;
        this.fou = webView;
        this.kq = context;
        this.ibd = z2;
    }

    private boolean csi() {
        try {
            int i = this.nn;
            if (i == 2 || i == 3) {
                return Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.dgq) || Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.dgq);
            }
            return false;
        } catch (Throwable th) {
            fax.bob("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    private void fou(String str) {
        if (rjo()) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(this.oq, new com.bytedance.sdk.openadsdk.mxq.kq.kq.C0101kq().kq(this.dgq).oq(Uri.decode(str)).kq(), this.bob);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void rhi() {
        if (this.mq.get(Integer.valueOf(this.nn)) != null) {
            return;
        }
        float height = this.fou.getHeight() / bss.oq(this.kq, this.fou.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.mq.put(Integer.valueOf(this.nn), Float.valueOf(height));
    }

    private boolean rjo() {
        int i = this.rhi + 1;
        this.rhi = i;
        if (i > this.csi) {
            return true;
        }
        return ("landingpage".equals(this.bob) || "landingpage_endcard".equals(this.bob) || "landingpage_split_screen".equals(this.bob) || "landingpage_direct".equals(this.bob) || "landingpage_split_ceiling".equals(this.bob)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syt() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.fou.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
            this.nn = currentIndex + 1;
            if (this.ibd) {
                this.nn = currentIndex + 2;
            }
        }
    }

    public void bob(String str) {
        if (this.rjo) {
            this.wcx = true;
        }
        if (this.nn == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int iIndexOf = str.indexOf("query=") + 6;
            int iIndexOf2 = str.indexOf("&", iIndexOf);
            if (iIndexOf < 0 || iIndexOf2 >= str.length() || iIndexOf2 <= iIndexOf) {
                return;
            }
            fou(str.substring(iIndexOf, iIndexOf2));
        }
    }

    public void oq(String str) {
        this.dgq = str;
        syt();
        this.fax.put(Integer.valueOf(this.nn), Long.valueOf(SystemClock.elapsedRealtime()));
        this.jhe.put(Integer.valueOf(this.nn), Long.valueOf(SystemClock.elapsedRealtime()));
        this.zfx = csi();
    }

    public void kq(String str) {
        this.bob = str;
    }

    public void kq() {
        oq(this.nn);
    }

    public void kq(int i) {
        float height = (i + this.fou.getHeight()) / bss.oq(this.kq, this.fou.getContentHeight());
        Float f = this.mq.get(Integer.valueOf(this.nn));
        if (height > (f == null ? 0.0f : f.floatValue())) {
            this.mq.put(Integer.valueOf(this.nn), Float.valueOf(height));
        }
    }

    public void oq() {
        this.fou.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.rhi.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z2) {
                if (!z2) {
                    rhi rhiVar = rhi.this;
                    if (!rhiVar.syt) {
                        rhiVar.rhi();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - rhi.this.fgm >= 50) {
                            rhi rhiVar2 = rhi.this;
                            rhiVar2.kq(3, rhiVar2.dgq, rhiVar2.nn);
                            rhi.this.fgm = jElapsedRealtime;
                            return;
                        }
                        return;
                    }
                    rhiVar.syt = false;
                }
                if (z2) {
                    rhi.this.syt();
                    rhi rhiVar3 = rhi.this;
                    rhiVar3.fax.put(Integer.valueOf(rhiVar3.nn), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void fou() {
        if (rjo()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mxq.kq.kq kqVarKq = new com.bytedance.sdk.openadsdk.mxq.kq.kq.C0101kq().kq(this.dgq).kq(this.nn).fou(this.ubx).csi(this.vvw).rhi(this.nze).rjo(this.gm).kq();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = kqVarKq;
        this.ebt.sendMessageDelayed(messageObtain, 20L);
    }

    private void oq(int i) {
        if (rjo() || this.uml.contains(Integer.valueOf(i))) {
            return;
        }
        this.uml.add(Integer.valueOf(i));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = this.jhe.get(Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.fou.bob.oq(this.oq, new com.bytedance.sdk.openadsdk.mxq.kq.kq.C0101kq().kq(this.dgq).kq(this.nn).nn(jElapsedRealtime - (l2 != null ? l2.longValue() : jElapsedRealtime)).kq(), this.bob);
    }

    public kq bob() {
        return this.nb;
    }

    private void bob(int i) {
        if (rjo()) {
            return;
        }
        rhi();
        this.rjo = true;
        com.bytedance.sdk.openadsdk.mxq.kq.kq kqVarKq = new com.bytedance.sdk.openadsdk.mxq.kq.kq.C0101kq().kq(this.dgq).kq(this.nn).kq(this.ubx).oq(this.vvw).bob(this.gm).bob(i).kq();
        try {
            if (this.zfx) {
                WebView.HitTestResult hitTestResult = this.fou.getHitTestResult();
                kqVarKq.kq(hitTestResult.getExtra());
                kqVarKq.kq(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 200;
        messageObtain.obj = kqVarKq;
        this.ebt.sendMessageDelayed(messageObtain, 100L);
    }

    public void kq(MotionEvent motionEvent) {
        this.ou.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ubx = motionEvent.getX();
            this.vvw = motionEvent.getY();
            this.mxq = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            bob(2);
        } else {
            this.gm = SystemClock.elapsedRealtime() - this.mxq;
            if (oq(motionEvent)) {
                fou();
            } else {
                bob(1);
            }
        }
    }

    private boolean oq(MotionEvent motionEvent) {
        this.wki = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.suf = y2;
        float f = this.vvw;
        if (y2 - f == 0.0f) {
            return false;
        }
        this.nze = y2 - f;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, String str, int i2) {
        if (rjo()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = this.fax.get(Integer.valueOf(i2));
        long jLongValue = l2 != null ? l2.longValue() : jElapsedRealtime;
        Float f = this.mq.get(Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.fou.bob.bob(this.oq, new com.bytedance.sdk.openadsdk.mxq.kq.kq.C0101kq().kq(str).kq(i2).syt(jElapsedRealtime - jLongValue).dgq(f == null ? 0.0f : f.floatValue()).oq(i).kq(), this.bob);
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        int i = message.what;
        com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar = (com.bytedance.sdk.openadsdk.mxq.kq.kq) message.obj;
        if (i == 100) {
            kqVar.fou(this.sns ? 2 : 1);
            com.bytedance.sdk.openadsdk.fou.bob.fou(this.oq, kqVar, this.bob);
            this.sns = false;
        } else if (i == 200) {
            if (this.wcx) {
                kq(1, kqVar.bob(), kqVar.fou());
            }
            kqVar.bob(this.wcx ? 1 : 0);
            com.bytedance.sdk.openadsdk.fou.bob.csi(this.oq, kqVar, this.bob);
            this.rjo = false;
            this.wcx = false;
        }
    }
}
