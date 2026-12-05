package com.bytedance.adsdk.ugeno.rhi;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.blankj.utilcode.constant.MemoryConstants;
import com.facebook.ads.AdError;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq<T> extends FrameLayout implements com.bytedance.adsdk.ugeno.syt.bob.fou {
    private static final Interpolator ibd = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.rhi.kq.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    protected Context bob;
    private int csi;
    private int dgq;
    private Scroller ebt;
    private int fax;
    private int fou;
    private int gm;
    private final Runnable ha;
    private FrameLayout jhe;
    protected List<T> kq;
    private int mq;
    private boolean mxq;
    private C0021kq nb;
    private String nn;
    private boolean nze;
    protected com.bytedance.adsdk.ugeno.syt.bob oq;
    private com.bytedance.adsdk.ugeno.rhi.bob ou;
    private int rhi;
    private int rjo;
    private final Runnable rs;
    private boolean sns;
    private boolean suf;
    private int syt;
    private float ubx;
    private com.bytedance.adsdk.ugeno.rhi.kq.kq uml;
    private boolean vvw;
    private int wcx;
    private boolean wki;

    public class bob extends com.bytedance.adsdk.ugeno.syt.bob {
        public bob(Context context) {
            super(context);
        }

        private MotionEvent kq(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.bytedance.adsdk.ugeno.syt.bob, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!kq.this.nze) {
                return false;
            }
            try {
                if (kq.this.mq != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(kq(motionEvent));
                kq(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.syt.bob, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!kq.this.nze) {
                return false;
            }
            try {
                return kq.this.mq == 1 ? super.onTouchEvent(kq(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.rhi.kq$kq, reason: collision with other inner class name */
    public class C0021kq extends com.bytedance.adsdk.ugeno.syt.oq {
        public C0021kq() {
        }

        @Override // com.bytedance.adsdk.ugeno.syt.oq
        public int kq(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.syt.oq
        public boolean kq(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.syt.oq
        public int kq() {
            return kq.this.suf ? MemoryConstants.KB : kq.this.kq.size();
        }

        @Override // com.bytedance.adsdk.ugeno.syt.oq
        public Object kq(ViewGroup viewGroup, int i) {
            View viewKq = kq.this.kq(i, fou.kq(kq.this.suf, i, kq.this.kq.size()));
            viewGroup.addView(viewKq);
            return viewKq;
        }

        @Override // com.bytedance.adsdk.ugeno.syt.oq
        public void kq(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.syt.oq
        public float kq(int i) {
            if (kq.this.ubx <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / kq.this.ubx;
        }
    }

    public class oq extends Scroller {
        public oq(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, kq.this.rhi);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, kq.this.rhi);
        }
    }

    public kq(Context context) {
        super(context);
        this.kq = new CopyOnWriteArrayList();
        this.fou = AdError.SERVER_ERROR_CODE;
        this.csi = 500;
        this.rhi = 500;
        this.rjo = 0;
        this.syt = -1;
        this.dgq = -1;
        this.nn = "normal";
        this.ubx = 1.0f;
        this.vvw = true;
        this.wki = true;
        this.suf = true;
        this.nze = true;
        this.wcx = 0;
        this.gm = 0;
        this.fax = 0;
        this.mq = 0;
        this.rs = new Runnable() { // from class: com.bytedance.adsdk.ugeno.rhi.kq.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = kq.this.oq.getCurrentItem() + 1;
                if (kq.this.suf) {
                    if (currentItem >= 1024) {
                        kq.this.oq.kq(512, false);
                        return;
                    } else {
                        kq.this.oq.kq(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.syt.oq adapter = kq.this.oq.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.kq()) {
                        kq.this.oq.kq(0, false);
                    } else {
                        kq.this.oq.kq(currentItem, true);
                    }
                }
            }
        };
        this.ha = new Runnable() { // from class: com.bytedance.adsdk.ugeno.rhi.kq.3
            @Override // java.lang.Runnable
            public void run() {
                if (kq.this.wki) {
                    int currentItem = kq.this.oq.getCurrentItem() + 1;
                    if (kq.this.suf) {
                        if (currentItem >= 1024) {
                            kq.this.oq.kq(512, false);
                        } else {
                            kq.this.oq.kq(currentItem, true);
                        }
                        kq kqVar = kq.this;
                        kqVar.postDelayed(kqVar.ha, kq.this.fou);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.syt.oq adapter = kq.this.oq.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.kq()) {
                            kq.this.oq.kq(0, false);
                            kq kqVar2 = kq.this;
                            kqVar2.postDelayed(kqVar2.ha, kq.this.fou);
                        } else {
                            kq.this.oq.kq(currentItem, true);
                            kq kqVar3 = kq.this;
                            kqVar3.postDelayed(kqVar3.ha, kq.this.fou);
                        }
                    }
                }
            }
        };
        this.bob = context;
        this.jhe = new FrameLayout(context);
        this.oq = kq();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.jhe.addView(this.oq, layoutParams);
        addView(this.jhe);
    }

    public kq dgq(int i) {
        this.dgq = i;
        kq(this.nn, this.rjo, this.syt, i, true);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.wki) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.mxq) {
                    csi();
                }
            } else if (action == 0) {
                rhi();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.bytedance.adsdk.ugeno.syt.oq getAdapter() {
        return this.oq.getAdapter();
    }

    public int getCurrentItem() {
        return this.oq.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.syt.bob getViewPager() {
        return this.oq;
    }

    public abstract View nn(int i);

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.rhi.bob bobVar) {
        this.ou = bobVar;
    }

    public void setTwoItems(boolean z2) {
        this.sns = z2;
    }

    @Override // com.bytedance.adsdk.ugeno.syt.bob.fou
    public void ubx(int i) {
        if (this.ou != null) {
            int iKq = fou.kq(this.suf, i, this.kq.size());
            this.ou.kq(this.suf, iKq, i, iKq == 0, iKq == this.kq.size() - 1);
        }
        if (this.vvw) {
            this.uml.kq(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.syt.bob.fou
    public void vvw(int i) {
        if (i == 1 && this.mxq) {
            rhi();
        }
        com.bytedance.adsdk.ugeno.rhi.bob bobVar = this.ou;
        if (bobVar != null) {
            bobVar.kq(this.suf, i);
        }
    }

    public void wki(int i) {
        kq(this.nn, this.rjo, this.syt, this.dgq, true);
        if (this.nb == null) {
            this.nb = new C0021kq();
            this.oq.kq((com.bytedance.adsdk.ugeno.syt.bob.fou) this);
            this.oq.setAdapter(this.nb);
        }
        if (this.suf) {
            if (i >= 1024) {
                this.oq.kq(512, false);
                return;
            } else {
                this.oq.kq(i, true);
                return;
            }
        }
        if (i < 0 || i >= this.kq.size()) {
            return;
        }
        this.oq.kq(i, true);
    }

    public kq bob(float f) {
        this.uml.setIndicatorX(f);
        return this;
    }

    public kq csi(int i) {
        this.uml.setSelectedColor(i);
        return this;
    }

    public kq fou(float f) {
        this.uml.setIndicatorY(f);
        return this;
    }

    public com.bytedance.adsdk.ugeno.syt.bob kq() {
        return new bob(getContext());
    }

    public kq oq(float f) {
        this.uml.setIndicatorHeight((int) f);
        return this;
    }

    public kq rhi(int i) {
        this.uml.setUnSelectedColor(i);
        return this;
    }

    public kq rjo(int i) {
        this.rjo = i;
        kq(this.nn, i, this.syt, this.dgq, true);
        return this;
    }

    public kq<T> syt(int i) {
        this.syt = i;
        kq(this.nn, this.rjo, i, this.dgq, true);
        return this;
    }

    public kq bob(int i) {
        this.rhi = i;
        if (this.ebt == null) {
            this.ebt = new oq(this.bob, ibd);
        }
        this.oq.setScroller(this.ebt);
        return this;
    }

    public kq csi(float f) {
        this.ubx = f;
        return this;
    }

    public kq fou(int i) {
        this.fou = i;
        csi();
        return this;
    }

    public kq kq(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.uml = new com.bytedance.adsdk.ugeno.rhi.kq.bob(this.bob);
        } else {
            this.uml = new com.bytedance.adsdk.ugeno.rhi.kq.oq(this.bob);
        }
        addView(this.uml, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public kq oq() {
        this.uml.kq();
        return this;
    }

    public void rhi() {
        removeCallbacks(this.ha);
    }

    private boolean rjo() {
        return this.kq.size() <= 2 && this.suf;
    }

    public kq csi(boolean z2) {
        this.mxq = z2;
        return this;
    }

    public kq oq(String str) {
        this.uml.setIndicatorDirection(str);
        return this;
    }

    public void csi() {
        removeCallbacks(this.ha);
        postDelayed(this.ha, this.fou);
    }

    public kq fou(boolean z2) {
        this.uml.setLoop(z2);
        if (this.suf != z2) {
            int iKq = fou.kq(z2, this.oq.getCurrentItem(), this.kq.size());
            this.suf = z2;
            C0021kq c0021kq = this.nb;
            if (c0021kq != null) {
                c0021kq.bob();
                this.oq.setCurrentItem(iKq);
            }
        }
        return this;
    }

    public kq oq(int i) {
        this.csi = i;
        return this;
    }

    public kq oq(boolean z2) {
        this.nze = z2;
        return this;
    }

    public kq bob(boolean z2) {
        this.vvw = z2;
        return this;
    }

    public kq kq(float f) {
        this.uml.setIndicatorWidth((int) f);
        return this;
    }

    public kq bob(String str) {
        this.nn = str;
        kq(str, this.rjo, this.syt, this.dgq, true);
        return this;
    }

    public kq kq(int i) {
        this.mq = i;
        return this;
    }

    public kq kq(boolean z2) {
        this.wki = z2;
        csi();
        return this;
    }

    public void bob() {
        int i;
        kq(this.nn, this.rjo, this.syt, this.dgq, true);
        if (this.nb == null) {
            this.nb = new C0021kq();
            this.oq.kq((com.bytedance.adsdk.ugeno.syt.bob.fou) this);
            this.oq.setAdapter(this.nb);
        }
        int i2 = this.wcx;
        if (i2 < 0 || i2 >= this.kq.size()) {
            this.wcx = 0;
        }
        if (this.suf) {
            i = this.wcx + 512;
        } else {
            i = this.wcx;
        }
        this.oq.kq(i, true);
        if (!this.suf) {
            ubx(i);
        }
        if (this.wki) {
            csi();
        }
    }

    public void kq(String str, int i, int i2, int i3, boolean z2) {
        C0021kq c0021kq = this.nb;
        if (c0021kq != null) {
            c0021kq.bob();
        }
        this.oq.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.mq == 1) {
                this.oq.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.oq.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.jhe.setClipChildren(false);
            this.oq.setClipChildren(false);
            this.oq.setClipToPadding(false);
        }
        if (this.mq == 1) {
            com.bytedance.adsdk.ugeno.rhi.oq.fou fouVar = new com.bytedance.adsdk.ugeno.rhi.oq.fou();
            fouVar.kq(str);
            this.oq.kq(true, (com.bytedance.adsdk.ugeno.syt.bob.csi) fouVar);
            this.oq.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.oq.kq(false, (com.bytedance.adsdk.ugeno.syt.bob.csi) new com.bytedance.adsdk.ugeno.rhi.oq.bob());
        } else if (TextUtils.equals(str, "cube")) {
            this.oq.kq(false, (com.bytedance.adsdk.ugeno.syt.bob.csi) new com.bytedance.adsdk.ugeno.rhi.oq.kq());
        } else if (TextUtils.equals(str, "fade")) {
            this.oq.kq(false, (com.bytedance.adsdk.ugeno.syt.bob.csi) new com.bytedance.adsdk.ugeno.rhi.oq.oq());
        } else {
            this.oq.kq(false, (com.bytedance.adsdk.ugeno.syt.bob.csi) null);
        }
        this.oq.setOffscreenPageLimit((int) this.ubx);
    }

    public void fou() {
        rhi();
        if (this.nb != null) {
            this.oq.oq((com.bytedance.adsdk.ugeno.syt.bob.fou) this);
            this.oq.setAdapter(null);
            this.nb = null;
            this.oq.removeAllViews();
            this.kq.clear();
            this.uml.bob();
        }
    }

    public View kq(int i, int i2) {
        if (this.kq.size() == 0) {
            return new View(getContext());
        }
        View viewNn = nn(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewNn instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (rjo()) {
            viewNn.setTag("two_items_tag");
        }
        if (viewNn.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewNn.getParent()).removeView(viewNn);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewNn, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (rjo()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public kq<T> kq(T t2) {
        if (t2 != null) {
            this.kq.add(t2);
            if (this.vvw) {
                this.uml.oq();
            }
        }
        C0021kq c0021kq = this.nb;
        if (c0021kq != null) {
            c0021kq.bob();
            this.uml.kq(this.wcx, this.oq.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.syt.bob.fou
    public void kq(int i, float f, int i2) {
        com.bytedance.adsdk.ugeno.rhi.bob bobVar = this.ou;
        if (bobVar != null) {
            boolean z2 = this.suf;
            bobVar.kq(z2, fou.kq(z2, i, this.kq.size()), f, i2);
        }
        if (rjo()) {
            kq(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                kq(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    private void kq(int i, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t2 = this.kq.get(fou.kq(true, i, this.kq.size()));
            if (t2 == null) {
                return;
            }
            if (t2 instanceof com.bytedance.adsdk.ugeno.oq.bob) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.oq.bob) t2).ubx();
            } else if (t2 instanceof View) {
                viewFindViewWithTag = (View) t2;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
