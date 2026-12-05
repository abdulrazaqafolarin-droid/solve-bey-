package com.flyjingfish.openimagelib.photoview;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.OpenImageActivity;
import com.flyjingfish.openimagelib.OpenImageConfig;
import com.flyjingfish.openimagelib.PhotosViewModel;
import com.flyjingfish.openimagelib.R;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PhotoViewAttacher implements View.OnTouchListener, View.OnLayoutChangeListener {
    public static HashSet<String> h0 = new HashSet<>();
    public OnViewDragListener A;
    public FlingRunnable B;
    public float C;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ScreenOrientationEvent M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public int T;
    public int U;
    public ViewPager2 V;
    public boolean W;
    public final OnGestureListener X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f432a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public OnChangedListener f433b0;
    public RectF c0;
    public boolean d0;
    public boolean e0;
    public final ScreenOrientationEvent.OnOrientationListener f0;
    public float g0;
    public final ImageView i;
    public boolean isCanLayout;
    public GestureDetectorCompat j;
    public CustomGestureDetector k;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OnMatrixChangedListener f440r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public OnPhotoTapListener f442t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public OnOutsidePhotoTapListener f443u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OnViewTapListener f444v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View.OnClickListener f445w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View.OnLongClickListener f446x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public OnScaleChangedListener f447y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public OnSingleFlingListener f448z;
    public Interpolator a = new AccelerateDecelerateInterpolator();
    public int b = 200;
    public boolean c = false;
    public float d = 1.0f;
    public float e = 1.75f;
    public float f = 3.0f;
    public boolean g = true;
    public boolean h = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f434l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f435m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f436n = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f437o = new Matrix();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final RectF f438p = new RectF();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f439q = new float[9];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List<OnMatrixChangedListener> f441s = new ArrayList();
    public boolean D = true;
    public boolean E = false;
    public ImageView.ScaleType F = ImageView.ScaleType.FIT_CENTER;
    public ShapeImageView.ShapeScaleType G = ShapeImageView.ShapeScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher$10, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass10 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class AnimatedZoomRunnable implements Runnable {
        public final float a;
        public final float b;
        public final long c = System.currentTimeMillis();
        public final float d;
        public final float e;

        public AnimatedZoomRunnable(float f, float f2, float f3, float f4) {
            this.a = f3;
            this.b = f4;
            this.d = f;
            this.e = f2;
        }

        public final float a() {
            return PhotoViewAttacher.this.a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / PhotoViewAttacher.this.b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = a();
            float f = this.d;
            PhotoViewAttacher.this.X.onScale(false, (f + ((this.e - f) * fA)) / PhotoViewAttacher.this.getScale(), this.a, this.b);
            if (fA < 1.0f) {
                ViewCompat.postOnAnimation(PhotoViewAttacher.this.i, this);
            }
        }
    }

    public class FlingRunnable implements Runnable {
        public final OverScroller a;
        public int b;
        public int c;

        public FlingRunnable(Context context) {
            this.a = new OverScroller(context);
        }

        public void a() {
            this.a.forceFinished(true);
        }

        public void b(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF displayRect = PhotoViewAttacher.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f = i;
            if (f < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f2 = i2;
            if (f2 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.b = iRound3;
            this.c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a.isFinished() && this.a.computeScrollOffset()) {
                int currX = this.a.getCurrX();
                int currY = this.a.getCurrY();
                PhotoViewAttacher.this.f436n.postTranslate(this.b - currX, this.c - currY);
                PhotoViewAttacher.this.f437o.postTranslate(this.b - currX, this.c - currY);
                PhotoViewAttacher.this.I();
                this.b = currX;
                this.c = currY;
                ViewCompat.postOnAnimation(PhotoViewAttacher.this.i, this);
            }
        }
    }

    public static class MyOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
        public WeakReference<ViewPager2> a;

        public MyOnPageChangeCallback(ViewPager2 viewPager2) {
            this.a = new WeakReference<>(viewPager2);
        }

        public final void a() {
            ViewPager2 viewPager2 = this.a.get();
            if (viewPager2 == null || viewPager2.isUserInputEnabled()) {
                return;
            }
            viewPager2.setUserInputEnabled(true);
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            a();
        }
    }

    public static class MyTransitionListener implements Transition.TransitionListener {
        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        public MyTransitionListener() {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    public PhotoViewAttacher(ImageView imageView) {
        OnGestureListener onGestureListener = new OnGestureListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.1
            /* JADX WARN: Code duplicated, block: B:56:0x010e  */
            @Override // com.flyjingfish.openimagelib.photoview.OnGestureListener
            public void onDrag(float f, float f2, float f3, float f4) {
                ViewParent parent = PhotoViewAttacher.this.i.getParent();
                boolean z2 = true;
                if (PhotoViewAttacher.this.k.isScaling()) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
                if (PhotoViewAttacher.this.A != null) {
                    PhotoViewAttacher.this.A.onDrag(f, f2);
                }
                PhotoViewAttacher.this.f436n.postTranslate(f, f2);
                PhotoViewAttacher.this.f437o.postTranslate(f, f2);
                PhotoViewAttacher.this.I();
                PhotoViewAttacher photoViewAttacher = PhotoViewAttacher.this;
                RectF rectFN = photoViewAttacher.N(photoViewAttacher.O());
                if (!PhotoViewAttacher.this.g || PhotoViewAttacher.this.k.isScaling() || PhotoViewAttacher.this.h || rectFN == null) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
                PhotoViewAttacher photoViewAttacher2 = PhotoViewAttacher.this;
                int iQ = photoViewAttacher2.Q(photoViewAttacher2.i);
                PhotoViewAttacher photoViewAttacher3 = PhotoViewAttacher.this;
                int iP = photoViewAttacher3.P(photoViewAttacher3.i);
                if (parent != null) {
                    boolean z3 = Math.abs(f3) > Math.abs(f4);
                    boolean z4 = Math.abs(f4) > Math.abs(f3);
                    float f5 = iQ;
                    if (((Math.abs(rectFN.right - f5) < 0.1d || rectFN.right < f5) && z3 && f3 < 0.0f) || ((Math.abs(rectFN.left) < 0.1d || rectFN.left > 0.0f) && z3 && f3 > 0.0f)) {
                        z2 = false;
                    } else {
                        float f6 = iP;
                        if (((Math.abs(rectFN.bottom - f6) < 0.1d || rectFN.bottom < f6) && z4 && f4 < 0.0f) || ((Math.abs(rectFN.top) < 0.1d || rectFN.top > 0.0f) && z4 && f4 > 0.0f)) {
                            z2 = false;
                        }
                    }
                    parent.requestDisallowInterceptTouchEvent(z2);
                }
            }

            @Override // com.flyjingfish.openimagelib.photoview.OnGestureListener
            public void onFling(float f, float f2, float f3, float f4) {
                PhotoViewAttacher photoViewAttacher = PhotoViewAttacher.this;
                photoViewAttacher.B = photoViewAttacher.new FlingRunnable(photoViewAttacher.i.getContext());
                FlingRunnable flingRunnable = PhotoViewAttacher.this.B;
                PhotoViewAttacher photoViewAttacher2 = PhotoViewAttacher.this;
                int iQ = photoViewAttacher2.Q(photoViewAttacher2.i);
                PhotoViewAttacher photoViewAttacher3 = PhotoViewAttacher.this;
                flingRunnable.b(iQ, photoViewAttacher3.P(photoViewAttacher3.i), (int) f3, (int) f4);
                PhotoViewAttacher.this.i.post(PhotoViewAttacher.this.B);
            }

            @Override // com.flyjingfish.openimagelib.photoview.OnGestureListener
            public void onScale(boolean z2, float f, float f2, float f3) {
                if (PhotoViewAttacher.this.getScale() < PhotoViewAttacher.this.f || f < 1.0f) {
                    if (PhotoViewAttacher.this.f447y != null) {
                        PhotoViewAttacher.this.f447y.onScaleChange(f, f2, f3);
                    }
                    PhotoViewAttacher.this.f436n.postScale(f, f, f2, f3);
                    PhotoViewAttacher.this.f437o.postScale(f, f, f2, f3);
                    PhotoViewAttacher.this.I();
                }
            }
        };
        this.X = onGestureListener;
        this.Y = false;
        this.Z = false;
        this.f432a0 = 1.0f;
        this.f0 = new ScreenOrientationEvent.OnOrientationListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.9
            @Override // com.flyjingfish.openimagelib.photoview.ScreenOrientationEvent.OnOrientationListener
            public void onOrientationChanged() {
                PhotoViewAttacher.this.E = true;
            }
        };
        this.i = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        imageView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (PhotoViewAttacher.this.V == null || !PhotoViewAttacher.this.V.isAttachedToWindow()) {
                    PhotoViewAttacher photoViewAttacher = PhotoViewAttacher.this;
                    photoViewAttacher.V = photoViewAttacher.L(view);
                    PhotoViewAttacher.this.U();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        });
        if (imageView.isInEditMode()) {
            return;
        }
        K();
        this.C = 0.0f;
        this.k = new CustomGestureDetector(imageView.getContext(), onGestureListener);
        this.j = new GestureDetectorCompat(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                try {
                    float scale = PhotoViewAttacher.this.getScale();
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    if (scale < PhotoViewAttacher.this.getMediumScale()) {
                        PhotoViewAttacher photoViewAttacher = PhotoViewAttacher.this;
                        photoViewAttacher.setScale(photoViewAttacher.getMediumScale(), x2, y2, true);
                    } else if (scale < PhotoViewAttacher.this.getMediumScale() || scale >= PhotoViewAttacher.this.getMaximumScale()) {
                        PhotoViewAttacher photoViewAttacher2 = PhotoViewAttacher.this;
                        photoViewAttacher2.setScale(photoViewAttacher2.getMinimumScale(), x2, y2, true);
                    } else {
                        PhotoViewAttacher photoViewAttacher3 = PhotoViewAttacher.this;
                        photoViewAttacher3.setScale(photoViewAttacher3.getMaximumScale(), x2, y2, true);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (PhotoViewAttacher.this.f448z == null || PhotoViewAttacher.this.getScale() > 1.0f || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1) {
                    return false;
                }
                return PhotoViewAttacher.this.f448z.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (PhotoViewAttacher.this.f446x != null) {
                    PhotoViewAttacher.this.f446x.onLongClick(PhotoViewAttacher.this.i);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (PhotoViewAttacher.this.f445w != null) {
                    PhotoViewAttacher.this.f445w.onClick(PhotoViewAttacher.this.i);
                }
                RectF displayRect = PhotoViewAttacher.this.getDisplayRect();
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (PhotoViewAttacher.this.f444v != null) {
                    PhotoViewAttacher.this.f444v.onViewTap(PhotoViewAttacher.this.i, x2, y2);
                }
                if (displayRect == null) {
                    return false;
                }
                if (!displayRect.contains(x2, y2)) {
                    if (PhotoViewAttacher.this.f443u == null) {
                        return false;
                    }
                    PhotoViewAttacher.this.f443u.onOutsidePhotoTap(PhotoViewAttacher.this.i);
                    return false;
                }
                float fWidth = (x2 - displayRect.left) / displayRect.width();
                float fHeight = (y2 - displayRect.top) / displayRect.height();
                if (PhotoViewAttacher.this.f442t == null) {
                    return true;
                }
                PhotoViewAttacher.this.f442t.onPhotoTap(PhotoViewAttacher.this.i, fWidth, fHeight);
                return true;
            }
        });
        this.M = new ScreenOrientationEvent(imageView.getContext());
        registerDisplayListener();
    }

    public final void H() {
        FlingRunnable flingRunnable = this.B;
        if (flingRunnable != null) {
            flingRunnable.a();
            this.B = null;
        }
    }

    public final void I() {
        if (J()) {
            Y(O());
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x011e A[PHI: r0 r1 r2
  0x011e: PHI (r0v6 float) = (r0v2 float), (r0v4 float), (r0v5 float), (r0v10 float), (r0v11 float) binds: [B:84:0x0135, B:78:0x0121, B:76:0x011a, B:53:0x00d0, B:48:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x011e: PHI (r1v6 float) = (r1v2 float), (r1v3 float), (r1v5 float), (r1v7 float), (r1v9 float) binds: [B:84:0x0135, B:78:0x0121, B:76:0x011a, B:53:0x00d0, B:48:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x011e: PHI (r2v14 float) = (r2v5 float), (r2v5 float), (r2v5 float), (r2v21 float), (r2v21 float) binds: [B:84:0x0135, B:78:0x0121, B:76:0x011a, B:53:0x00d0, B:48:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x012f A[PHI: r2 r3
  0x012f: PHI (r2v13 float) = (r2v5 float), (r2v21 float) binds: [B:81:0x012d, B:50:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r3v11 float) = (r3v4 float), (r3v16 float) binds: [B:81:0x012d, B:50:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean J() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        RectF rectFN = N(O());
        if (rectFN == null) {
            return false;
        }
        int iQ = Q(this.i);
        int iP = P(this.i);
        float fHeight = rectFN.height();
        float fWidth = rectFN.width();
        float f9 = 0.0f;
        if (this.Y || this.e0 || this.F != ImageView.ScaleType.FIT_CENTER) {
            float f10 = iP;
            if (fHeight <= f10) {
                int i = AnonymousClass10.a[this.F.ordinal()];
                if (i != 2) {
                    if (i != 3) {
                        f10 = (f10 - fHeight) / 2.0f;
                        f = rectFN.top;
                    } else {
                        f10 -= fHeight;
                        f = rectFN.top;
                    }
                } else {
                    f2 = -rectFN.top;
                }
            } else {
                float f11 = rectFN.top;
                if (f11 > 0.0f) {
                    f2 = -f11;
                } else {
                    f = rectFN.bottom;
                    f2 = f < f10 ? f10 - f : 0.0f;
                }
            }
            f3 = iQ;
            if (fWidth <= f3) {
                int i2 = AnonymousClass10.a[this.F.ordinal()];
                if (i2 != 2) {
                    if (i2 != 3) {
                        f3 = (f3 - fWidth) / 2.0f;
                        f5 = rectFN.left;
                    } else {
                        f3 -= fWidth;
                        f5 = rectFN.left;
                    }
                    f9 = f3 - f5;
                } else {
                    f9 = -rectFN.left;
                }
            } else {
                f4 = rectFN.left;
                if (f4 > 0.0f) {
                    f9 = -f4;
                } else {
                    f5 = rectFN.right;
                    if (f5 < f3) {
                        f9 = f3 - f5;
                    }
                }
            }
        } else {
            float f12 = this.K;
            float f13 = this.H;
            float f14 = f12 / f13;
            float f15 = this.L;
            float f16 = this.J;
            float f17 = (f14 < f15 / f16 || this.d0) ? (iQ - f12) / (f13 - f12) : (iP - f15) / (f16 - f15);
            float f18 = fHeight / fWidth;
            float f19 = this.I;
            if (f19 / f13 > f18) {
                f7 = f18 * f13;
                f6 = f13;
            } else {
                f6 = f19 / f18;
                f7 = f19;
            }
            float f20 = iP;
            if (fHeight <= f20) {
                ShapeImageView.ShapeScaleType shapeScaleType = ShapeImageView.ShapeScaleType.FIT_START;
                ShapeImageView.ShapeScaleType shapeScaleType2 = this.G;
                if (shapeScaleType == shapeScaleType2) {
                    f2 = (-rectFN.top) + (((f19 - f7) / 2.0f) * f17);
                } else if (ShapeImageView.ShapeScaleType.FIT_END == shapeScaleType2) {
                    f2 = (((((-f17) * (f19 - f7)) / 2.0f) + f20) - fHeight) - rectFN.top;
                } else {
                    f20 = (f20 - fHeight) / 2.0f;
                    f8 = rectFN.top;
                }
            } else {
                float f21 = rectFN.top;
                if (f21 > 0.0f) {
                    f2 = -f21;
                } else {
                    f8 = rectFN.bottom;
                    f2 = f8 < f20 ? f20 - f8 : 0.0f;
                }
            }
            f3 = iQ;
            if (fWidth <= f3) {
                ShapeImageView.ShapeScaleType shapeScaleType3 = ShapeImageView.ShapeScaleType.FIT_START;
                ShapeImageView.ShapeScaleType shapeScaleType4 = this.G;
                if (shapeScaleType3 == shapeScaleType4) {
                    f9 = (-rectFN.left) + (f17 * ((f13 - f6) / 2.0f));
                } else if (ShapeImageView.ShapeScaleType.FIT_END == shapeScaleType4) {
                    f9 = (((((-f17) * (f13 - f6)) / 2.0f) + f3) - fWidth) - rectFN.left;
                } else {
                    f3 = (f3 - fWidth) / 2.0f;
                    f5 = rectFN.left;
                    f9 = f3 - f5;
                }
            } else {
                f4 = rectFN.left;
                if (f4 > 0.0f) {
                    f9 = -f4;
                } else {
                    f5 = rectFN.right;
                    if (f5 < f3) {
                        f9 = f3 - f5;
                    }
                }
            }
        }
        this.f436n.postTranslate(f9, f2);
        this.f437o.postTranslate(f9, f2);
        return true;
    }

    public final void K() {
        FragmentActivity fragmentActivity = (Activity) this.i.getContext();
        if (fragmentActivity instanceof OpenImageActivity) {
            final OpenImageActivity openImageActivity = (OpenImageActivity) fragmentActivity;
            final PhotosViewModel photosViewModel = new ViewModelProvider(openImageActivity).get(PhotosViewModel.class);
            final Observer observer = new Observer() { // from class: com.flyjingfish.openimagelib.photoview.e
                public final void onChanged(Object obj) {
                    this.a.S((Boolean) obj);
                }
            };
            final Observer observer2 = new Observer() { // from class: com.flyjingfish.openimagelib.photoview.f
                public final void onChanged(Object obj) {
                    this.a.T((Boolean) obj);
                }
            };
            this.i.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.4
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    photosViewModel.onCanLayoutLiveData.observe(openImageActivity, observer);
                    photosViewModel.transitionEndLiveData.observe(openImageActivity, observer2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    photosViewModel.onCanLayoutLiveData.removeObserver(observer);
                    photosViewModel.transitionEndLiveData.removeObserver(observer2);
                }
            });
            return;
        }
        if (!(fragmentActivity instanceof FragmentActivity)) {
            final String string = fragmentActivity.toString();
            Transition sharedElementEnterTransition = fragmentActivity.getWindow().getSharedElementEnterTransition();
            if (sharedElementEnterTransition == null) {
                this.isCanLayout = true;
                return;
            } else if (h0.contains(string)) {
                this.isCanLayout = true;
                return;
            } else {
                sharedElementEnterTransition.addListener(new MyTransitionListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.MyTransitionListener, android.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition) {
                        PhotoViewAttacher.h0.add(string);
                        PhotoViewAttacher.this.isCanLayout = true;
                    }
                });
                return;
            }
        }
        final String string2 = fragmentActivity.toString();
        Transition sharedElementEnterTransition2 = fragmentActivity.getWindow().getSharedElementEnterTransition();
        fragmentActivity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.5
            public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    PhotoViewAttacher.h0.remove(string2);
                    lifecycleOwner.getLifecycle().removeObserver(this);
                }
            }
        });
        if (sharedElementEnterTransition2 == null) {
            X();
        } else if (h0.contains(string2)) {
            X();
        } else {
            sharedElementEnterTransition2.addListener(new MyTransitionListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.MyTransitionListener, android.transition.Transition.TransitionListener
                public void onTransitionEnd(Transition transition) {
                    PhotoViewAttacher.h0.add(string2);
                    PhotoViewAttacher.this.X();
                }
            });
        }
    }

    public final ViewPager2 L(View view) {
        if (view == null) {
            return null;
        }
        ViewPager2 parent = view.getParent();
        if (parent instanceof ViewPager2) {
            return parent;
        }
        if (parent instanceof View) {
            return L((View) parent);
        }
        return null;
    }

    public Matrix M() {
        return this.f437o;
    }

    public final RectF N(Matrix matrix) {
        Drawable drawable = this.i.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f438p.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f438p);
        return this.f438p;
    }

    public final Matrix O() {
        this.f435m.set(this.f434l);
        this.f435m.postConcat(this.f436n);
        return this.f435m;
    }

    public final int P(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int Q(ImageView imageView) {
        return (imageView.getWidth() - ViewUtils.getViewPaddingLeft(imageView)) - ViewUtils.getViewPaddingRight(imageView);
    }

    public final float R(Matrix matrix, int i) {
        matrix.getValues(this.f439q);
        return this.f439q[i];
    }

    public final /* synthetic */ void S(Boolean bool) {
        this.isCanLayout = bool.booleanValue();
    }

    public final /* synthetic */ void T(Boolean bool) {
        X();
    }

    public final void U() {
        ViewPager2 viewPager2 = this.V;
        if (viewPager2 == null) {
            return;
        }
        int i = R.id.open_image_viewPager2_userInput;
        Boolean bool = (Boolean) viewPager2.getTag(i);
        if (bool == null || !bool.booleanValue()) {
            ViewPager2 viewPager3 = this.V;
            viewPager3.registerOnPageChangeCallback(new MyOnPageChangeCallback(viewPager3));
            this.V.setTag(i, Boolean.TRUE);
        }
    }

    public void V() {
        this.f437o.reset();
    }

    public final void W() {
        ShapeImageView.ShapeScaleType shapeScaleType;
        ShapeImageView.ShapeScaleType shapeScaleType2;
        ShapeImageView.ShapeScaleType shapeScaleType3;
        ShapeImageView.ShapeScaleType shapeScaleType4;
        Drawable drawable = this.i.getDrawable();
        if (drawable == null || !((shapeScaleType3 = this.G) == (shapeScaleType4 = ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP) || shapeScaleType3 == ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP)) {
            shapeScaleType = null;
        } else if (((drawable.getIntrinsicHeight() * 1.0f) / drawable.getIntrinsicWidth()) / (this.L / this.K) >= this.g0) {
            shapeScaleType = this.G == shapeScaleType4 ? ShapeImageView.ShapeScaleType.START_CROP : ShapeImageView.ShapeScaleType.END_CROP;
        } else {
            shapeScaleType = ShapeImageView.ShapeScaleType.CENTER_CROP;
        }
        if (this.Y && ((shapeScaleType2 = this.G) == ShapeImageView.ShapeScaleType.START_CROP || shapeScaleType2 == ShapeImageView.ShapeScaleType.END_CROP || shapeScaleType != null)) {
            float fQ = Q(this.i);
            float fP = P(this.i);
            float f = this.R;
            float f2 = this.H;
            float f3 = f / f2;
            float f4 = this.S;
            float f5 = this.J;
            float f6 = (f3 < f4 / f5 || this.d0) ? (fQ - f) / (f2 - f) : (fP - f4) / (f5 - f4);
            float fMax = Math.max(0.0f, f6);
            float fMax2 = Math.max(0.0f, f6);
            this.f436n.reset();
            this.f436n.postScale(((this.N - 1.0f) * fMax) + 1.0f, ((this.O - 1.0f) * fMax2) + 1.0f);
            this.f436n.postTranslate(this.P * fMax, this.Q * fMax2);
        } else {
            this.f436n.reset();
        }
        setRotationBy(this.C);
        Y(O());
        J();
    }

    public final void X() {
        if (this.i.isAttachedToWindow()) {
            this.isCanLayout = true;
        } else {
            this.i.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.flyjingfish.openimagelib.photoview.PhotoViewAttacher.8
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    PhotoViewAttacher.this.i.removeOnAttachStateChangeListener(this);
                    PhotoViewAttacher.this.isCanLayout = true;
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    PhotoViewAttacher.this.i.removeOnAttachStateChangeListener(this);
                }
            });
        }
    }

    public final void Y(Matrix matrix) {
        RectF rectFN;
        this.i.setImageMatrix(matrix);
        ArrayList arrayList = new ArrayList();
        OnMatrixChangedListener onMatrixChangedListener = this.f440r;
        if (onMatrixChangedListener != null) {
            arrayList.add(onMatrixChangedListener);
        }
        if (!this.f441s.isEmpty()) {
            arrayList.addAll(this.f441s);
        }
        if (arrayList.isEmpty() || (rectFN = N(matrix)) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((OnMatrixChangedListener) it.next()).onMatrixChanged(rectFN);
        }
    }

    public final void Z(boolean z2) {
        ViewPager2 viewPager2 = this.V;
        if (viewPager2 == null || viewPager2.isUserInputEnabled() == z2) {
            return;
        }
        this.V.setUserInputEnabled(z2);
    }

    /* JADX WARN: Code duplicated, block: B:188:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc  */
    public final void a0(Drawable drawable) {
        ShapeImageView.ShapeScaleType shapeScaleType;
        RectF rectF;
        float f;
        RectF rectF2;
        boolean z2;
        float f2;
        float f3;
        ShapeImageView.ShapeScaleType shapeScaleType2;
        RectF rectF3;
        ShapeImageView.ShapeScaleType shapeScaleType3;
        float f4;
        float f5;
        ShapeImageView.ShapeScaleType shapeScaleType4;
        ShapeImageView.ShapeScaleType shapeScaleType5;
        ShapeImageView.ShapeScaleType shapeScaleType6;
        int i;
        int i2;
        if (drawable == null) {
            return;
        }
        float fQ = Q(this.i);
        float fP = P(this.i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f434l.reset();
        float f6 = intrinsicWidth;
        float f7 = fQ / f6;
        float f8 = intrinsicHeight;
        float f9 = fP / f8;
        float f10 = (f8 * 1.0f) / f6;
        float f11 = this.L;
        float f12 = this.K;
        float f13 = f10 / (f11 / f12);
        ShapeImageView.ShapeScaleType shapeScaleType7 = this.G;
        ShapeImageView.ShapeScaleType shapeScaleType8 = ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP;
        if (shapeScaleType7 != shapeScaleType8 && shapeScaleType7 != ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP) {
            shapeScaleType = null;
        } else if (f13 >= this.g0) {
            shapeScaleType = shapeScaleType7 == shapeScaleType8 ? ShapeImageView.ShapeScaleType.START_CROP : ShapeImageView.ShapeScaleType.END_CROP;
        } else {
            shapeScaleType = ShapeImageView.ShapeScaleType.CENTER_CROP;
        }
        ImageView.ScaleType scaleType = this.F;
        if (scaleType == ImageView.ScaleType.CENTER) {
            if (this.Y) {
                int i3 = this.T;
                float f14 = (1.0f / this.f432a0) * ((i3 == 0 || this.U == 0) ? 1.0f : (i3 * 1.0f) / f6);
                this.f434l.postScale(f14, f14);
                this.f434l.postTranslate((fQ - (f6 * f14)) / 2.0f, (fP - (f8 * f14)) / 2.0f);
            } else {
                this.f434l.postTranslate((fQ - f6) / 2.0f, (fP - f8) / 2.0f);
            }
        } else if (scaleType == ImageView.ScaleType.MATRIX && this.Y) {
            float fMax = Math.max(f7, f9);
            this.f434l.postScale(fMax, fMax);
            ShapeImageView.ShapeScaleType shapeScaleType9 = this.G;
            ShapeImageView.ShapeScaleType shapeScaleType10 = ShapeImageView.ShapeScaleType.START_CROP;
            if (shapeScaleType9 == shapeScaleType10 || shapeScaleType == shapeScaleType10) {
                this.f434l.postTranslate(0.0f, 0.0f);
            } else {
                ShapeImageView.ShapeScaleType shapeScaleType11 = ShapeImageView.ShapeScaleType.END_CROP;
                if (shapeScaleType9 == shapeScaleType11 || shapeScaleType == shapeScaleType11) {
                    this.f434l.postTranslate(fQ - (f6 * fMax), fP - (f8 * fMax));
                } else if (shapeScaleType == ShapeImageView.ShapeScaleType.CENTER_CROP) {
                    this.f434l.postTranslate((fQ - (f6 * fMax)) / 2.0f, (fP - (f8 * fMax)) / 2.0f);
                }
            }
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax2 = Math.max(f7, f9);
            this.f434l.postScale(fMax2, fMax2);
            this.f434l.postTranslate((fQ - (f6 * fMax2)) / 2.0f, (fP - (f8 * fMax2)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = (!this.Y || (i = this.T) == 0 || (i2 = this.U) == 0) ? 1.0f : (this.T * Math.min(1.0f, Math.min(f12 / i, f11 / i2))) / (Math.min(1.0f, Math.min(this.K / f6, this.L / f8)) * f6);
            float fMin2 = Math.min(1.0f, Math.min(f7 * fMin, f9 * fMin));
            this.f434l.postScale(fMin2, fMin2);
            this.f434l.postTranslate((fQ - (f6 * fMin2)) / 2.0f, (fP - (f8 * fMin2)) / 2.0f);
        } else {
            float fMax3 = Math.max(f7, f9);
            RectF rectF4 = new RectF(0.0f, 0.0f, f6, f8);
            if (this.Z || !((z2 = this.Y) || this.W)) {
                rectF = rectF4;
                if (OpenImageConfig.getInstance().isReadMode()) {
                    float f15 = fMax3 * f8;
                    if (f15 > OpenImageConfig.getInstance().getReadModeRule() * Math.max(fQ, fP)) {
                        rectF2 = new RectF(0.0f, 0.0f, fQ, fQ * f10);
                        this.d0 = true;
                        f = 0.0f;
                    } else {
                        if (f10 > 1.0f) {
                            if (f15 > fP * 1.75f) {
                                this.d = 1.0f;
                                float f16 = f7 / f9;
                                this.e = f16;
                                if (!this.c) {
                                    this.f = f16 * 1.7142857f;
                                }
                            }
                        } else if (fMax3 * f6 > fQ * 1.75f) {
                            this.d = 1.0f;
                            float f17 = f9 / f7;
                            this.e = f17;
                            if (!this.c) {
                                this.f = f17 * 1.7142857f;
                            }
                        }
                        f = 0.0f;
                        rectF2 = new RectF(0.0f, 0.0f, fQ, fP);
                    }
                } else {
                    f = 0.0f;
                    rectF2 = new RectF(0.0f, 0.0f, fQ, fP);
                }
                rectF4 = ((int) this.C) % 180 != 0 ? new RectF(f, f, f8, f6) : rectF;
            } else if (z2) {
                rectF2 = (this.d0 && ((shapeScaleType4 = this.G) == (shapeScaleType5 = ShapeImageView.ShapeScaleType.START_CROP) || shapeScaleType4 == (shapeScaleType6 = ShapeImageView.ShapeScaleType.END_CROP) || shapeScaleType == shapeScaleType5 || shapeScaleType == shapeScaleType6 || shapeScaleType == ShapeImageView.ShapeScaleType.CENTER_CROP)) ? new RectF(0.0f, 0.0f, fQ, f10 * fQ) : new RectF(0.0f, 0.0f, fQ, fP);
                this.N = R(this.f436n, 0);
                this.O = R(this.f436n, 4);
                this.P = R(this.f436n, 2);
                this.Q = R(this.f436n, 5);
                float f18 = this.K;
                float f19 = this.f432a0;
                this.R = f18 / f19;
                this.S = f18 / f19;
                f = 0.0f;
            } else {
                ImageView.ScaleType scaleType2 = this.F;
                ImageView.ScaleType scaleType3 = ImageView.ScaleType.FIT_CENTER;
                if (scaleType2 == scaleType3) {
                    float f20 = this.H;
                    if (f20 > 0.0f || this.c0 == null) {
                        float fMax4 = Math.max(f20, fQ);
                        float fMax5 = Math.max(this.J, fP);
                        float f21 = this.L;
                        float f22 = this.K;
                        float f23 = f21 / f22;
                        rectF = rectF4;
                        ShapeImageView.ShapeScaleType shapeScaleType12 = this.G;
                        f2 = fQ;
                        ShapeImageView.ShapeScaleType shapeScaleType13 = ShapeImageView.ShapeScaleType.CENTER_CROP;
                        if (shapeScaleType12 == shapeScaleType13 || shapeScaleType == shapeScaleType13) {
                            f3 = fP;
                            shapeScaleType2 = shapeScaleType;
                            if (f10 > f23) {
                                float f24 = f22 * f10;
                                float f25 = (f24 - f21) / 2.0f;
                                this.c0 = new RectF(0.0f, -f25, this.K, f24 - f25);
                            } else {
                                float f26 = f21 / f10;
                                float f27 = (f26 - f22) / 2.0f;
                                this.c0 = new RectF(-f27, 0.0f, f26 - f27, this.L);
                            }
                        } else {
                            ShapeImageView.ShapeScaleType shapeScaleType14 = ShapeImageView.ShapeScaleType.START_CROP;
                            if (shapeScaleType12 == shapeScaleType14 || shapeScaleType == shapeScaleType14) {
                                f3 = fP;
                                shapeScaleType2 = shapeScaleType;
                                if (f10 > f23) {
                                    this.c0 = new RectF(0.0f, 0.0f, this.K, f22 * f10);
                                } else {
                                    this.c0 = new RectF(0.0f, 0.0f, f21 / f10, this.L);
                                }
                            } else {
                                ShapeImageView.ShapeScaleType shapeScaleType15 = ShapeImageView.ShapeScaleType.END_CROP;
                                if (shapeScaleType12 == shapeScaleType15 || shapeScaleType == shapeScaleType15) {
                                    shapeScaleType2 = shapeScaleType;
                                    if (f10 > f23) {
                                        float f28 = f22 * f10;
                                        float f29 = (f28 - f21) / 2.0f;
                                        f3 = fP;
                                        this.c0 = new RectF(0.0f, (-f29) * 2.0f, this.K, f28 - (f29 * 2.0f));
                                    } else {
                                        f3 = fP;
                                        float f30 = f21 / f10;
                                        float f31 = (f30 - f22) / 2.0f;
                                        this.c0 = new RectF((-f31) * 2.0f, 0.0f, f30 - (f31 * 2.0f), this.L);
                                    }
                                } else {
                                    if (shapeScaleType12 != ShapeImageView.ShapeScaleType.CENTER_INSIDE) {
                                        shapeScaleType2 = shapeScaleType;
                                        if (shapeScaleType12 == ShapeImageView.ShapeScaleType.CENTER) {
                                            this.c0 = new RectF(0.0f, 0.0f, f6, f8);
                                        } else {
                                            this.c0 = new RectF(0.0f, 0.0f, this.K, this.L);
                                        }
                                    } else if (f6 >= f22 || f8 >= f21) {
                                        shapeScaleType2 = shapeScaleType;
                                        this.c0 = new RectF(0.0f, 0.0f, this.K, this.L);
                                    } else {
                                        float f32 = (f22 - f6) / 2.0f;
                                        float f33 = (f21 - f8) / 2.0f;
                                        shapeScaleType2 = shapeScaleType;
                                        this.c0 = new RectF(f32, f33, f6 + f32, f8 + f33);
                                    }
                                    f3 = fP;
                                }
                            }
                        }
                        float fMax6 = Math.max(fMax4 / f6, fMax5 / f8);
                        if (!OpenImageConfig.getInstance().isReadMode()) {
                            this.H = fMax4;
                            this.I = fMax5;
                        } else if (fMax6 * f8 > OpenImageConfig.getInstance().getReadModeRule() * Math.max(fMax4, fMax5)) {
                            this.H = fMax4;
                            this.I = fMax4 * f10;
                            this.d0 = true;
                        } else {
                            if (f10 > 1.0f) {
                                if (fMax3 * f8 > 1.75f * fMax5) {
                                    this.d = 1.0f;
                                    float f34 = f7 / f9;
                                    this.e = f34;
                                    if (!this.c) {
                                        this.f = f34 * 1.7142857f;
                                    }
                                }
                            } else if (fMax3 * f6 > 1.75f * fMax4) {
                                this.d = 1.0f;
                                float f35 = f9 / f7;
                                this.e = f35;
                                if (!this.c) {
                                    this.f = f35 * 1.7142857f;
                                }
                            }
                            this.H = fMax4;
                            this.I = fMax5;
                        }
                    } else {
                        f2 = fQ;
                        f3 = fP;
                        rectF = rectF4;
                        shapeScaleType2 = shapeScaleType;
                    }
                } else {
                    f2 = fQ;
                    f3 = fP;
                    rectF = rectF4;
                    shapeScaleType2 = shapeScaleType;
                }
                if (this.F != scaleType3 || (rectF3 = this.c0) == null) {
                    f = 0.0f;
                    fQ = f2;
                    fP = f3;
                    rectF2 = new RectF(f, f, fQ, fP);
                } else {
                    float f36 = this.K;
                    if (f36 != 0.0f) {
                        float f37 = this.L;
                        if (f37 != 0.0f) {
                            float f38 = this.H;
                            float f39 = f36 / f38;
                            float f40 = this.J;
                            float f41 = (f39 < f37 / f40 || this.d0) ? (f2 - f36) / (f38 - f36) : (f3 - f37) / (f40 - f37);
                            float fWidth = rectF3.width();
                            float fHeight = this.c0.height();
                            float f42 = this.H;
                            float f43 = fWidth + ((f42 - fWidth) * f41);
                            float f44 = this.I;
                            float f45 = fHeight + ((f44 - fHeight) * f41);
                            float f46 = (f43 - f2) / 2.0f;
                            float f47 = (f45 - f3) / 2.0f;
                            boolean z3 = this.d0;
                            if (z3) {
                                f47 -= f41 * f47;
                            }
                            ShapeImageView.ShapeScaleType shapeScaleType16 = this.G;
                            if (shapeScaleType16 == ShapeImageView.ShapeScaleType.FIT_XY) {
                                if (f44 / f42 > f10) {
                                    f5 = f10 * f42;
                                    f4 = f42;
                                } else {
                                    f4 = f44 / f10;
                                    f5 = f44;
                                }
                                float f48 = f2 - ((f42 * f41) * (1.0f - (f4 / f42)));
                                f = 0.0f;
                                rectF2 = new RectF(0.0f, 0.0f, f48, z3 ? f3 + (f41 * (f44 - f3)) : f3 - ((f41 * f44) * (1.0f - (f5 / f44))));
                            } else {
                                ShapeImageView.ShapeScaleType shapeScaleType17 = ShapeImageView.ShapeScaleType.START_CROP;
                                if (shapeScaleType16 == shapeScaleType17 || (shapeScaleType3 = shapeScaleType2) == shapeScaleType17) {
                                    f = 0.0f;
                                    rectF2 = new RectF(0.0f, 0.0f, f43, f45);
                                } else {
                                    ShapeImageView.ShapeScaleType shapeScaleType18 = ShapeImageView.ShapeScaleType.END_CROP;
                                    rectF2 = (shapeScaleType16 == shapeScaleType18 || shapeScaleType3 == shapeScaleType18) ? new RectF((-f46) * 2.0f, (-f47) * 2.0f, f43 - (f46 * 2.0f), f45 - (f47 * 2.0f)) : new RectF(-f46, -f47, f43 - f46, f45 - f47);
                                    f = 0.0f;
                                }
                            }
                            rectF4 = rectF;
                            fQ = f2;
                            fP = f3;
                        } else {
                            f = 0.0f;
                            fQ = f2;
                            fP = f3;
                            rectF2 = new RectF(f, f, fQ, fP);
                        }
                    } else {
                        f = 0.0f;
                        fQ = f2;
                        fP = f3;
                        rectF2 = new RectF(f, f, fQ, fP);
                    }
                }
            }
            if (((int) this.C) % 180 != 0) {
                rectF4 = new RectF(f, f, f8, f6);
            }
            int i4 = AnonymousClass10.a[this.F.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    this.f434l.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.START);
                } else if (i4 == 3) {
                    this.f434l.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.END);
                } else if (i4 == 4) {
                    this.f434l.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.FILL);
                }
            } else if (this.G != ShapeImageView.ShapeScaleType.FIT_XY || this.K == 0.0f || this.L == 0.0f) {
                this.f434l.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (fQ < this.H || fP < this.I) {
                this.f434l.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.FILL);
            } else {
                this.f434l.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.CENTER);
            }
        }
        W();
        OnChangedListener onChangedListener = this.f433b0;
        if (onChangedListener == null || this.Y) {
            return;
        }
        onChangedListener.onChanged();
    }

    public void addOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.f441s.add(onMatrixChangedListener);
    }

    public void getDisplayMatrix(Matrix matrix) {
        matrix.set(O());
    }

    public RectF getDisplayRect() {
        J();
        return N(O());
    }

    public Matrix getImageMatrix() {
        return this.f435m;
    }

    public float[] getMatrixValues() {
        this.f436n.getValues(this.f439q);
        return this.f439q;
    }

    public float getMaximumScale() {
        return this.f;
    }

    public float getMediumScale() {
        return this.e;
    }

    public float getMinimumScale() {
        return this.d;
    }

    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(R(this.f436n, 0), 2.0d)) + ((float) Math.pow(R(this.f436n, 3), 2.0d)));
    }

    public ImageView.ScaleType getScaleType() {
        return this.F;
    }

    public ShapeImageView.ShapeScaleType getSrcScaleType() {
        return this.G;
    }

    public float getStartHeight() {
        return this.L;
    }

    public float getStartWidth() {
        return this.K;
    }

    public void getSuppMatrix(Matrix matrix) {
        matrix.set(this.f436n);
    }

    public boolean isClickOpenImage() {
        return this.W;
    }

    public boolean isExitMode() {
        return this.Y;
    }

    public boolean isNoneClickView() {
        return this.Z;
    }

    public boolean isScreenOrientationChange() {
        return this.E;
    }

    @Deprecated
    public boolean isZoomEnabled() {
        return this.D;
    }

    public boolean isZoomable() {
        return this.D;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            if (this.E) {
                this.H = 0.0f;
            }
            if (i3 > i && (this.H == 0.0f || this.isCanLayout)) {
                this.H = i3 - i;
                float f = i4 - i2;
                this.I = f;
                this.J = f;
            }
            a0(this.i.getDrawable());
        }
        this.E = false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        CustomGestureDetector customGestureDetector;
        GestureDetectorCompat gestureDetectorCompat;
        boolean zIsScaling;
        boolean zIsDragging;
        boolean z3;
        boolean z4;
        RectF displayRect;
        this.e0 = true;
        boolean z5 = false;
        if (!this.D || !Util.c((ImageView) view)) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Z(true);
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            H();
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                Z(true);
                if (getScale() < this.d) {
                    RectF displayRect2 = getDisplayRect();
                    if (displayRect2 != null) {
                        view.post(new AnimatedZoomRunnable(getScale(), this.d, displayRect2.centerX(), displayRect2.centerY()));
                        z2 = true;
                    }
                } else if (getScale() > this.f && (displayRect = getDisplayRect()) != null) {
                    view.post(new AnimatedZoomRunnable(getScale(), this.f, displayRect.centerX(), displayRect.centerY()));
                    z2 = true;
                }
                customGestureDetector = this.k;
                if (customGestureDetector != null) {
                    zIsScaling = customGestureDetector.isScaling();
                    zIsDragging = this.k.isDragging();
                    boolean zOnTouchEvent = this.k.onTouchEvent(motionEvent);
                    if (!zIsScaling || this.k.isScaling()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!zIsDragging || this.k.isDragging()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z3 && z4) {
                        z5 = true;
                    }
                    this.h = z5;
                    z2 = zOnTouchEvent;
                }
                gestureDetectorCompat = this.j;
                if (gestureDetectorCompat == null && gestureDetectorCompat.onTouchEvent(motionEvent)) {
                    return true;
                }
                return z2;
            }
            if (actionMasked == 5) {
                Z(false);
            }
        }
        z2 = false;
        customGestureDetector = this.k;
        if (customGestureDetector != null) {
            zIsScaling = customGestureDetector.isScaling();
            zIsDragging = this.k.isDragging();
            boolean zOnTouchEvent2 = this.k.onTouchEvent(motionEvent);
            if (zIsScaling) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (zIsDragging) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = true;
            }
            this.h = z5;
            z2 = zOnTouchEvent2;
        }
        gestureDetectorCompat = this.j;
        if (gestureDetectorCompat == null) {
        }
        return z2;
    }

    public void registerDisplayListener() {
        ScreenOrientationEvent screenOrientationEvent = this.M;
        if (screenOrientationEvent != null) {
            screenOrientationEvent.unRegisterDisplayListener();
            this.M.registerDisplayListener(this.f0);
        }
    }

    public void removeOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.f441s.remove(onMatrixChangedListener);
    }

    public void setAllowParentInterceptOnEdge(boolean z2) {
        this.g = z2;
    }

    public void setAutoCropHeightWidthRatio(float f) {
        this.g0 = f;
    }

    public void setBaseRotation(float f) {
        this.C = f % 360.0f;
        update();
        setRotationBy(this.C);
        I();
    }

    public void setClickOpenImage(boolean z2) {
        this.W = z2;
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (this.i.getDrawable() == null) {
            return false;
        }
        this.f436n.set(matrix);
        I();
        return true;
    }

    public void setExitDrawableWidthHeight(int i, int i2) {
        this.T = i;
        this.U = i2;
    }

    public void setExitFloat(float f) {
        this.f432a0 = f;
    }

    public void setExitMode(boolean z2) {
        this.Y = z2;
    }

    public void setMaximumScale(float f) {
        Util.a(this.d, this.e, f);
        this.f = f;
        this.c = true;
    }

    public void setMediumScale(float f) {
        Util.a(this.d, f, this.f);
        this.e = f;
    }

    public void setMinimumScale(float f) {
        Util.a(f, this.e, this.f);
        this.d = f;
    }

    public void setNoneClickView(boolean z2) {
        this.Z = z2;
    }

    public void setOnChangedListener(OnChangedListener onChangedListener) {
        this.f433b0 = onChangedListener;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f445w = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.j.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f446x = onLongClickListener;
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.f440r = onMatrixChangedListener;
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener onOutsidePhotoTapListener) {
        this.f443u = onOutsidePhotoTapListener;
    }

    public void setOnPhotoTapListener(OnPhotoTapListener onPhotoTapListener) {
        this.f442t = onPhotoTapListener;
    }

    public void setOnScaleChangeListener(OnScaleChangedListener onScaleChangedListener) {
        this.f447y = onScaleChangedListener;
    }

    public void setOnSingleFlingListener(OnSingleFlingListener onSingleFlingListener) {
        this.f448z = onSingleFlingListener;
    }

    public void setOnViewDragListener(OnViewDragListener onViewDragListener) {
        this.A = onViewDragListener;
    }

    public void setOnViewTapListener(OnViewTapListener onViewTapListener) {
        this.f444v = onViewTapListener;
    }

    public void setRotationBy(float f) {
        this.f436n.postRotate(f % 360.0f);
        I();
    }

    public void setRotationTo(float f) {
        this.f436n.setRotate(f % 360.0f);
        I();
    }

    public void setScale(float f) {
        setScale(f, false);
    }

    public void setScaleLevels(float f, float f2, float f3) {
        Util.a(f, f2, f3);
        this.d = f;
        this.e = f2;
        this.f = f3;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != this.F) {
            this.F = scaleType;
            update();
        }
    }

    public void setScreenOrientationChange(boolean z2) {
        this.E = z2;
    }

    public void setSrcScaleType(ShapeImageView.ShapeScaleType shapeScaleType) {
        this.G = shapeScaleType;
        if (!this.Y) {
            update();
        } else if (shapeScaleType == ShapeImageView.ShapeScaleType.START_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.END_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP) {
            update();
        }
    }

    public void setStartHeight(float f) {
        if (f <= 0.0f) {
            f = 1.0f;
        }
        this.L = f;
    }

    public void setStartWidth(float f) {
        if (f <= 0.0f) {
            f = 1.0f;
        }
        this.K = f;
    }

    public void setZoomInterpolator(Interpolator interpolator) {
        this.a = interpolator;
    }

    public void setZoomTransitionDuration(int i) {
        this.b = i;
    }

    public void setZoomable(boolean z2) {
        this.D = z2;
        update();
    }

    public void syncMatrixValue(float[] fArr) {
        this.f436n.setValues(fArr);
        this.f437o.setValues(fArr);
        I();
    }

    public void unRegisterDisplayListener() {
        ScreenOrientationEvent screenOrientationEvent = this.M;
        if (screenOrientationEvent != null) {
            screenOrientationEvent.unRegisterDisplayListener();
        }
    }

    public void update() {
        a0(this.i.getDrawable());
    }

    public void setScale(float f, boolean z2) {
        setScale(f, this.i.getRight() / 2, this.i.getBottom() / 2, z2);
    }

    public void setScale(float f, float f2, float f3, boolean z2) {
        if (f < this.d || f > this.f) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z2) {
            this.i.post(new AnimatedZoomRunnable(getScale(), f, f2, f3));
            return;
        }
        this.f436n.setScale(f, f, f2, f3);
        this.f437o.setScale(f, f, f2, f3);
        I();
    }
}
