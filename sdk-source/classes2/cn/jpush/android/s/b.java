package cn.jpush.android.s;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b implements View.OnTouchListener {
    private int a;
    private int b;
    private int c;
    private long d;
    private View e;
    private a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f374g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f375h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f378k;
    private int l;
    private Object m;
    private VelocityTracker n;
    private float o;
    private float p;
    private int q;

    public interface a {
        void a(View view, Object obj);

        boolean a(Object obj);
    }

    public b(cn.jpush.android.u.b bVar, Object obj, int i2, a aVar) {
        View viewE = bVar.e();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(viewE.getContext());
        this.a = viewConfiguration.getScaledTouchSlop();
        this.b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.d = 500L;
        this.e = viewE;
        this.q = i2;
        this.m = obj;
        this.f = aVar;
    }

    public float a() {
        return this.e.getTranslationY();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0083 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000c, B:8:0x0018, B:16:0x0029, B:19:0x002f, B:20:0x003c, B:21:0x0040, B:24:0x0046, B:26:0x0064, B:28:0x0071, B:37:0x0083, B:39:0x0089, B:41:0x008f, B:40:0x008c, B:42:0x00b0, B:44:0x00b4, B:46:0x00d7, B:49:0x00dd, B:51:0x00fc, B:59:0x010c, B:63:0x0117, B:65:0x011b, B:66:0x011e, B:60:0x0110, B:62:0x0114, B:67:0x012a, B:69:0x013a, B:71:0x0142), top: B:75:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0089 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000c, B:8:0x0018, B:16:0x0029, B:19:0x002f, B:20:0x003c, B:21:0x0040, B:24:0x0046, B:26:0x0064, B:28:0x0071, B:37:0x0083, B:39:0x0089, B:41:0x008f, B:40:0x008c, B:42:0x00b0, B:44:0x00b4, B:46:0x00d7, B:49:0x00dd, B:51:0x00fc, B:59:0x010c, B:63:0x0117, B:65:0x011b, B:66:0x011e, B:60:0x0110, B:62:0x0114, B:67:0x012a, B:69:0x013a, B:71:0x0142), top: B:75:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000c, B:8:0x0018, B:16:0x0029, B:19:0x002f, B:20:0x003c, B:21:0x0040, B:24:0x0046, B:26:0x0064, B:28:0x0071, B:37:0x0083, B:39:0x0089, B:41:0x008f, B:40:0x008c, B:42:0x00b0, B:44:0x00b4, B:46:0x00d7, B:49:0x00dd, B:51:0x00fc, B:59:0x010c, B:63:0x0117, B:65:0x011b, B:66:0x011e, B:60:0x0110, B:62:0x0114, B:67:0x012a, B:69:0x013a, B:71:0x0142), top: B:75:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000c, B:8:0x0018, B:16:0x0029, B:19:0x002f, B:20:0x003c, B:21:0x0040, B:24:0x0046, B:26:0x0064, B:28:0x0071, B:37:0x0083, B:39:0x0089, B:41:0x008f, B:40:0x008c, B:42:0x00b0, B:44:0x00b4, B:46:0x00d7, B:49:0x00dd, B:51:0x00fc, B:59:0x010c, B:63:0x0117, B:65:0x011b, B:66:0x011e, B:60:0x0110, B:62:0x0114, B:67:0x012a, B:69:0x013a, B:71:0x0142), top: B:75:0x0001 }] */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int i2;
        VelocityTracker velocityTracker;
        try {
            motionEvent.offsetLocation(0.0f, this.p);
            if (this.f375h < 2) {
                this.f375h = this.e.getHeight();
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f376i = motionEvent.getRawX();
                this.f377j = motionEvent.getRawY();
                a aVar = this.f;
                if (aVar != null && aVar.a(this.m)) {
                    VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                    this.n = velocityTrackerObtain;
                    velocityTrackerObtain.addMovement(motionEvent);
                }
                return false;
            }
            boolean z2 = true;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    VelocityTracker velocityTracker2 = this.n;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                        float rawX = motionEvent.getRawX() - this.f376i;
                        float rawY = motionEvent.getRawY() - this.f377j;
                        if (Math.abs(rawY) > this.a && Math.abs(rawX) < Math.abs(rawY) / 2.0f) {
                            int i3 = this.q;
                            if (i3 == 0) {
                                if (rawY <= 0.0f) {
                                    this.f378k = true;
                                    if (rawY > 0.0f) {
                                        i2 = this.a;
                                    } else {
                                        i2 = -this.a;
                                    }
                                    this.l = i2;
                                    this.e.getParent().requestDisallowInterceptTouchEvent(true);
                                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                                    motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                                    this.e.onTouchEvent(motionEventObtain);
                                    motionEventObtain.recycle();
                                    if (this.f378k) {
                                        this.p = rawY;
                                        a(rawY - this.l);
                                        b(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 2.0f) / this.f375h))));
                                        return true;
                                    }
                                }
                            } else if (i3 != 1 || rawY >= 0.0f) {
                                this.f378k = true;
                                if (rawY > 0.0f) {
                                    i2 = this.a;
                                } else {
                                    i2 = -this.a;
                                }
                                this.l = i2;
                                this.e.getParent().requestDisallowInterceptTouchEvent(true);
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                                motionEventObtain2.setAction((motionEvent.getActionIndex() << 8) | 3);
                                this.e.onTouchEvent(motionEventObtain2);
                                motionEventObtain2.recycle();
                                if (this.f378k) {
                                    this.p = rawY;
                                    a(rawY - this.l);
                                    b(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 2.0f) / this.f375h))));
                                    return true;
                                }
                            }
                        } else if (this.f378k) {
                            this.p = rawY;
                            a(rawY - this.l);
                            b(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 2.0f) / this.f375h))));
                            return true;
                        }
                    }
                } else if (actionMasked == 3 && (velocityTracker = this.n) != null) {
                    velocityTracker.recycle();
                    this.n = null;
                    this.o = 0.0f;
                    this.p = 0.0f;
                    this.f376i = 0.0f;
                    this.f377j = 0.0f;
                    this.f378k = false;
                }
            } else if (this.n != null) {
                float rawY2 = motionEvent.getRawY() - this.f376i;
                this.n.addMovement(motionEvent);
                this.n.computeCurrentVelocity(1000);
                if (Math.abs(rawY2) <= this.f375h / 2 || !this.f378k) {
                    z = false;
                    z2 = false;
                } else {
                    z = rawY2 < 0.0f;
                }
                if (z2) {
                    a(z);
                } else if (this.f378k) {
                    b();
                }
                VelocityTracker velocityTracker3 = this.n;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                }
                this.n = null;
                this.o = 0.0f;
                this.p = 0.0f;
                this.f376i = 0.0f;
                this.f377j = 0.0f;
                this.f378k = false;
            }
            return false;
        } catch (Throwable th) {
            Logger.w("InAppSWTouchListener", "onTouch error." + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            View view = this.e;
            if (view != null) {
                final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                this.e.getHeight();
                final int width = this.e.getWidth();
                ValueAnimator duration = ValueAnimator.ofInt(width, 1).setDuration(this.d);
                duration.addListener(new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.b.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Logger.d("InAppSWTouchListener", "[onAnimationEnd] ...");
                        if (b.this.f != null) {
                            b.this.f.a(b.this.e, b.this.m);
                        }
                        b.this.e.setAlpha(1.0f);
                        b.this.e.setTranslationY(0.0f);
                        layoutParams.width = width;
                        b.this.e.setLayoutParams(layoutParams);
                    }
                });
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.jpush.android.s.b.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        b.this.e.setLayoutParams(layoutParams);
                    }
                });
                duration.start();
            }
        } catch (Throwable th) {
            Logger.w("InAppSWTouchListener", "[performDismiss] failed." + th.getMessage());
        }
    }

    public void a(float f) {
        this.e.setTranslationY(f);
    }

    public void b() {
        a(0.0f, 1.0f, null);
    }

    private void a(float f, float f2, AnimatorListenerAdapter animatorListenerAdapter) {
        try {
            final float fA = a();
            final float f3 = f - fA;
            final float alpha = this.e.getAlpha();
            final float f4 = f2 - alpha;
            Logger.i("InAppSWTouchListener", "animateTo, beginTranslation: " + fA + ", translationDiff: " + f3 + ", beginAlpha: , alphaDiff: " + f4);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(this.d);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.jpush.android.s.b.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float animatedFraction = fA + (valueAnimator.getAnimatedFraction() * f3);
                        float animatedFraction2 = alpha + (valueAnimator.getAnimatedFraction() * f4);
                        b.this.a(animatedFraction);
                        b.this.b(animatedFraction2);
                    }
                });
                if (animatorListenerAdapter != null) {
                    valueAnimatorOfFloat.addListener(animatorListenerAdapter);
                }
                valueAnimatorOfFloat.start();
            }
        } catch (Throwable th) {
            Logger.w("InAppSWTouchListener", "[animateTo] failed" + th.getMessage());
        }
    }

    public void b(float f) {
        this.e.setAlpha(f);
    }

    public void a(boolean z) {
        int i2 = this.f375h;
        if (z) {
            i2 = -i2;
        }
        Logger.d("InAppSWTouchListener", "[startDismissAnimationY] dismissTop: " + z + ", viewHeight: " + this.f375h);
        a((float) i2, 0.0f, new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.b.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b.this.c();
            }
        });
    }
}
