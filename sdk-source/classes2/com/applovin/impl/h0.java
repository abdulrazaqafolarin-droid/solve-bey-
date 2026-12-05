package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h0 {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;
    private final long c;
    private final long d;
    private final int e;
    private final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f832i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f834k;
    private int l;
    private Integer m;
    private volatile boolean n;
    private volatile boolean o;
    private Handler p;
    private HandlerThread q;
    private c s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private WeakReference f833j = new WeakReference(null);
    private final Runnable r = new Runnable() { // from class: com.applovin.impl.xa
        @Override // java.lang.Runnable
        public final void run() {
            this.a.a();
        }
    };

    public class b implements PixelCopy.OnPixelCopyFinishedListener {
        final /* synthetic */ d a;
        final /* synthetic */ Bitmap b;

        public b(d dVar, Bitmap bitmap) {
            this.a = dVar;
            this.b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i2) {
            if (i2 == 0) {
                this.a.a(this.b);
                return;
            }
            com.applovin.impl.sdk.o unused = h0.this.b;
            if (com.applovin.impl.sdk.o.a()) {
                h0.this.b.b("BlackViewDetector", "Failed to capture screenshot with error code: " + i2);
            }
            this.a.a(true);
        }
    }

    public interface c {
        void a(int i2, int i3);

        void a(int i2, int i3, int i4);
    }

    public interface d {
        void a(Bitmap bitmap);

        void a(boolean z);
    }

    public h0(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        this.c = ((Long) kVar.a(x4.j6)).longValue();
        this.d = ((Long) kVar.a(x4.i6)).longValue();
        this.f830g = ((Integer) kVar.a(x4.k6)).intValue();
        this.f831h = ((Integer) kVar.a(x4.l6)).intValue();
        this.f832i = ((Integer) kVar.a(x4.m6)).intValue();
        this.e = ((Integer) kVar.a(x4.s6)).intValue();
        this.f = ((Integer) kVar.a(x4.t6)).intValue();
    }

    public static /* synthetic */ int a(h0 h0Var) {
        int i2 = h0Var.l;
        h0Var.l = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int f(h0 h0Var) {
        int i2 = h0Var.f834k;
        h0Var.f834k = i2 + 1;
        return i2;
    }

    private void c() {
        if (this.f834k >= this.f && !this.o) {
            this.o = true;
            h();
        }
        if (this.f834k < this.e || this.n) {
            return;
        }
        this.n = true;
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        c cVar = this.s;
        if (cVar != null) {
            cVar.a(this.e, this.f834k, this.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        c cVar = this.s;
        if (cVar != null) {
            cVar.a(this.f834k, this.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        this.s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.c <= 0) {
            if (this.f834k == 1) {
                if (!this.o) {
                    this.o = true;
                    h();
                }
                if (!this.n) {
                    this.n = true;
                    i();
                }
            }
            k();
            return;
        }
        c();
        if (this.p == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.k("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            k();
        } else if (this.n && this.o) {
            k();
        } else {
            this.p.postDelayed(this.r, this.c);
        }
    }

    private void h() {
        View view = (View) this.f833j.get();
        if (com.applovin.impl.sdk.o.a()) {
            this.b.k("BlackViewDetector", "Notifying black view confirmed: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ya
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d();
            }
        });
    }

    private void i() {
        View view = (View) this.f833j.get();
        if (com.applovin.impl.sdk.o.a()) {
            this.b.k("BlackViewDetector", "Notifying black view detected: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.va
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f834k = 0;
        this.m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.f833j.get() != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.a("BlackViewDetector", "Stopped monitoring view: " + this.f833j.get());
            }
            this.f833j.clear();
        }
        Handler handler = this.p;
        if (handler != null) {
            handler.removeCallbacks(this.r);
            this.p = null;
        }
        if (this.s != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.wa
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f();
                }
            });
        }
    }

    public void b() {
        k();
        HandlerThread handlerThread = this.q;
        if (handlerThread != null) {
            handlerThread.quit();
            this.q = null;
        }
    }

    public void a(View view, c cVar) {
        if (((Boolean) this.a.a(x4.h6)).booleanValue()) {
            View view2 = (View) this.f833j.get();
            if (view2 != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.k("BlackViewDetector", "Monitoring is already in progress for a view: " + view2);
                    return;
                }
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.b.a("BlackViewDetector", "Started monitoring view: " + view);
            }
            try {
                if (this.q == null) {
                    HandlerThread handlerThread = new HandlerThread("AppLovinSdk:black_view_detector");
                    this.q = handlerThread;
                    handlerThread.start();
                } else {
                    this.a.D().a(d2.L0, "BlackViewDetector:maybeStartMonitoring() unexpectedly called multiple times");
                    k();
                }
                this.s = cVar;
                this.f833j = new WeakReference(view);
                j();
                this.n = false;
                this.o = false;
                Handler handler = new Handler(this.q.getLooper());
                this.p = handler;
                handler.postDelayed(this.r, this.d);
            } catch (Throwable th) {
                k();
                this.a.D().a("BlackViewDetector", "maybeStartMonitoring", th);
            }
        }
    }

    public class a implements d {
        public a() {
        }

        @Override // com.applovin.impl.h0.d
        public void a(Bitmap bitmap) {
            try {
                h0.a(h0.this);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i2 = width / h0.this.f830g;
                int i3 = height / h0.this.f830g;
                int i4 = i2 / 2;
                for (int i5 = i3 / 2; i5 < height; i5 += i3) {
                    for (int i6 = i4; i6 < width; i6 += i2) {
                        int pixel = bitmap.getPixel(i6, i5);
                        if (h0.this.a(pixel)) {
                            bitmap.recycle();
                            h0.this.j();
                            h0.this.g();
                            return;
                        }
                        if (h0.this.m == null) {
                            h0.this.m = Integer.valueOf(pixel);
                        }
                    }
                }
                h0.f(h0.this);
                bitmap.recycle();
                h0.this.g();
            } catch (Exception e) {
                h0.this.a.D().a("BlackViewDetector", "onScreenshotCaptured", e);
                h0.this.k();
            }
        }

        @Override // com.applovin.impl.h0.d
        public void a(boolean z) {
            if (z) {
                h0.this.k();
            } else {
                h0.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        ActivityManager.MemoryInfo memoryInfoA;
        View view = (View) this.f833j.get();
        if (view == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.k("BlackViewDetector", "Monitored view no longer exists.");
            }
            k();
            return;
        }
        Long l = (Long) this.a.a(x4.q6);
        if (l.longValue() > 0 && (memoryInfoA = n7.a((ActivityManager) com.applovin.impl.sdk.k.o().getSystemService("activity"))) != null && memoryInfoA.availMem < l.longValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.k("BlackViewDetector", "Cancelling black view detection due to low memory");
                return;
            }
            return;
        }
        if (this.a.m0().isApplicationPaused()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.a("BlackViewDetector", "App is backgrounded - skipping black view detection");
            }
            j();
            g();
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("BlackViewDetector", "Checking for black view: " + view);
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth != 0 && measuredHeight != 0) {
            a(view, new a());
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.k("BlackViewDetector", "Monitored view is not visible due to dimensions (width = " + measuredWidth + ", height = " + measuredHeight + ")");
        }
        j();
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    public boolean a(int i2) {
        boolean z;
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        Integer num = this.m;
        if (num != null) {
            int iRed2 = Color.red(num.intValue());
            int iGreen2 = Color.green(this.m.intValue());
            int iBlue2 = Color.blue(this.m.intValue());
            if (Math.abs(iRed - iRed2) > this.f832i || Math.abs(iGreen - iGreen2) > this.f832i || Math.abs(iBlue - iBlue2) > this.f832i) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        int i3 = this.f831h;
        return iRed > i3 || iGreen > i3 || iBlue > i3 || z;
    }

    private void a(View view, d dVar) {
        if (o0.g()) {
            Activity activityA = this.a.e().a();
            if (activityA == null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.b("BlackViewDetector", "Failed to capture screenshot due to no active activity");
                }
                dVar.a(false);
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            Rect rect = new Rect(i2, i3, i2 + measuredWidth, i3 + measuredHeight);
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                PixelCopy.request(activityA.getWindow(), rect, bitmapCreateBitmap, new b(dVar, bitmapCreateBitmap), new Handler());
                return;
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.b("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
                }
                dVar.a(true);
                return;
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.k("BlackViewDetector", "Unable to capture screenshots on views below API 26");
        }
        dVar.a(true);
    }
}
