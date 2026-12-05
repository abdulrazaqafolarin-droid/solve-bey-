package com.bytedance.sdk.openadsdk.core.ubx.oq.kq;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.blankj.utilcode.constant.CacheConstants;
import com.blankj.utilcode.constant.MemoryConstants;
import com.facebook.internal.security.CertificateUtil;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class kq extends View {
    private int bob;
    private int bss;
    private int csi;
    private com.bytedance.adsdk.ugeno.dgq.rhi.kq dgq;
    private final RectF ebt;
    private ValueAnimator[] fax;
    private final Path fgm;
    private int fou;
    private ValueAnimator[] gm;
    private final Path ha;
    private final RectF ibd;
    private float[] jhe;
    private final Runnable jq;
    private int kq;
    private final float[] ktb;
    private float ls;
    private float[] mq;
    private float[] mxq;
    private final RectF nb;
    private Handler nn;
    private long nz;
    private float[] nze;
    private int oq;
    private final RectF ou;
    private oq[] oxe;
    private float pfu;
    private float rhi;
    private com.bytedance.sdk.openadsdk.core.ubx.oq.kq.oq rjo;
    private final Path rs;
    private float rz;
    private boolean[] sns;
    private String[] suf;
    private Paint syt;
    private float syw;
    private float tvh;
    private String[] ubx;
    private final AccelerateDecelerateInterpolator uml;
    private Camera vvw;
    private float wbn;
    private boolean[] wcx;
    private int wee;
    private final float[] wf;
    private Matrix wki;
    private int wol;
    private Paint xn;
    private C0074kq[] ye;
    private int yyl;
    private final Path zfx;

    public kq(Context context) {
        super(context);
        this.nn = new Handler(Looper.getMainLooper());
        this.ubx = new String[3];
        this.vvw = new Camera();
        this.wki = new Matrix();
        this.suf = new String[3];
        this.nze = new float[3];
        this.mxq = new float[3];
        this.sns = new boolean[3];
        this.wcx = new boolean[3];
        this.gm = new ValueAnimator[3];
        this.fax = new ValueAnimator[3];
        this.mq = new float[3];
        this.jhe = new float[3];
        this.uml = new AccelerateDecelerateInterpolator();
        this.nb = new RectF();
        this.ou = new RectF();
        this.ebt = new RectF();
        this.ibd = new RectF();
        this.rs = new Path();
        this.ha = new Path();
        this.fgm = new Path();
        this.zfx = new Path();
        this.ktb = new float[8];
        this.wf = new float[8];
        this.nz = 0L;
        this.jq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ubx.oq.kq.kq.1
            @Override // java.lang.Runnable
            public void run() {
                kq.kq(kq.this);
                kq.this.invalidate();
                if (kq.this.kq > 0) {
                    kq.this.nn.postDelayed(this, 1000L);
                } else {
                    kq.this.nn.removeCallbacks(this);
                    kq.this.oq();
                }
            }
        };
        fou();
        csi();
        bob();
    }

    public static /* synthetic */ int kq(kq kqVar) {
        int i = kqVar.kq;
        kqVar.kq = i - 1;
        return i;
    }

    @Override // android.view.View
    @SuppressLint({"DefaultLocale"})
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.fou <= 0 || this.csi <= 0) {
            return;
        }
        this.nb.set((getWidth() - this.fou) / 2.0f, (getHeight() - this.csi) / 2.0f, (getWidth() + this.fou) / 2.0f, (getHeight() + this.csi) / 2.0f);
        RectF rectF = this.nb;
        float f = this.rhi;
        canvas.drawRoundRect(rectF, f, f, this.syt);
        int i = this.kq;
        this.yyl = i / CacheConstants.HOUR;
        int i2 = i % CacheConstants.HOUR;
        this.wol = i2;
        this.bss = i2 / 60;
        this.wee = i2 % 60;
        this.tvh = this.fou;
        this.wbn = this.csi;
        float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.syw = width;
        float f2 = this.tvh * 3.0f;
        this.ls = f2;
        float f3 = width - f2;
        this.rz = f3;
        this.pfu = f3 > 0.0f ? f3 / 2.0f : 10.0f;
        kq(this.yyl, this.bss, this.wee);
        float paddingLeft = getPaddingLeft();
        float fCenterY = this.nb.centerY();
        float f4 = this.wbn;
        kq(canvas, paddingLeft, fCenterY - (f4 / 2.0f), this.tvh, f4, String.format("%02d", Integer.valueOf(this.yyl)), 0);
        float paddingLeft2 = getPaddingLeft() + this.tvh + this.pfu;
        float fCenterY2 = this.nb.centerY();
        float f5 = this.wbn;
        kq(canvas, paddingLeft2, fCenterY2 - (f5 / 2.0f), this.tvh, f5, String.format("%02d", Integer.valueOf(this.bss)), 1);
        float paddingLeft3 = getPaddingLeft() + ((this.tvh + this.pfu) * 2.0f);
        float fCenterY3 = this.nb.centerY();
        float f6 = this.wbn;
        kq(canvas, paddingLeft3, fCenterY3 - (f6 / 2.0f), this.tvh, f6, String.format("%02d", Integer.valueOf(this.wee)), 2);
        kq(canvas, getPaddingLeft() + this.tvh + (this.pfu / 2.0f), this.nb.centerY());
        kq(canvas, getPaddingLeft() + (this.tvh * 2.0f) + ((this.pfu * 3.0f) / 2.0f), this.nb.centerY());
        com.bytedance.sdk.openadsdk.core.ubx.oq.kq.oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.ubx.oq.kq.oq oqVar = this.rjo;
        if (oqVar == null) {
            super.onMeasure(i, i2);
            return;
        }
        int[] iArrKq = oqVar.kq(i, i2);
        if (this.csi > 0) {
            int mode = View.MeasureSpec.getMode(iArrKq[1]);
            int size = View.MeasureSpec.getSize(iArrKq[1]);
            if (mode == 0 || size > this.csi) {
                iArrKq[1] = View.MeasureSpec.makeMeasureSpec(this.csi, MemoryConstants.GB);
            }
        }
        super.onMeasure(iArrKq[0], iArrKq[1]);
    }

    private void bob() {
        this.oxe = new oq[3];
        this.ye = new C0074kq[3];
        for (int i = 0; i < 3; i++) {
            this.oxe[i] = new oq(this, i);
            this.ye[i] = new C0074kq(this, i);
        }
    }

    private void csi() {
        if (this.dgq == null) {
            com.bytedance.adsdk.ugeno.dgq.rhi.kq kqVar = new com.bytedance.adsdk.ugeno.dgq.rhi.kq(getContext());
            this.dgq = kqVar;
            this.xn = kqVar.getPaint();
        }
    }

    private void fou() {
        Paint paint = new Paint();
        this.syt = paint;
        paint.setColor(this.oq);
        this.syt.setAntiAlias(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oq(int i, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.nze[i] = fFloatValue;
        this.mq[i] = 1.0f - (fFloatValue / (-90.0f));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.nz >= 16) {
            invalidate();
            this.nz = jCurrentTimeMillis;
        }
    }

    public void kq(int i, int i2, int i3, int i4, int i5, float f) {
        int iMin = Math.min(i, 360060);
        this.oq = i2;
        this.bob = i3;
        this.fou = i4;
        this.csi = i5;
        this.rhi = f;
        this.kq = iMin;
        this.nn.post(this.jq);
        Paint paint = this.syt;
        if (paint != null) {
            paint.setColor(this.oq);
        }
        float[] fArr = this.ktb;
        float f2 = this.rhi;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[1] = f2;
        fArr[0] = f2;
        fArr[7] = 0.0f;
        fArr[6] = 0.0f;
        fArr[5] = 0.0f;
        fArr[4] = 0.0f;
        float[] fArr2 = this.wf;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[0] = 0.0f;
        fArr2[7] = f2;
        fArr2[6] = f2;
        fArr2[5] = f2;
        fArr2[4] = f2;
        invalidate();
    }

    public void oq() {
        for (int i = 0; i < 3; i++) {
            ValueAnimator valueAnimator = this.gm[i];
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.gm[i].cancel();
            }
            ValueAnimator valueAnimator2 = this.fax[i];
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.fax[i].cancel();
            }
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.ubx.oq.kq.oq oqVar) {
        this.rjo = oqVar;
    }

    private void kq(Canvas canvas, float f, float f2, float f3, float f4, String str, int i) {
        this.ou.set(f, f2, f3 + f, f4 + f2);
        float fCenterY = this.ou.centerY();
        float fCenterY2 = this.ou.centerY() - ((this.dgq.getPaint().descent() + this.dgq.getPaint().ascent()) / 2.0f);
        RectF rectF = this.ebt;
        RectF rectF2 = this.ou;
        rectF.set(rectF2.left, rectF2.top, rectF2.right, fCenterY);
        this.rs.reset();
        Path path = this.rs;
        RectF rectF3 = this.ebt;
        float[] fArr = this.ktb;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, fArr, direction);
        this.syt.setColor(this.oq);
        canvas.drawPath(this.rs, this.syt);
        this.xn.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, this.ou.centerX(), fCenterY2, this.xn);
        RectF rectF4 = this.ibd;
        RectF rectF5 = this.ou;
        rectF4.set(rectF5.left, fCenterY, rectF5.right, rectF5.bottom);
        this.ha.reset();
        this.ha.addRoundRect(this.ibd, this.wf, direction);
        this.syt.setColor(this.bob);
        canvas.drawPath(this.ha, this.syt);
        canvas.drawText(str, this.ou.centerX(), fCenterY2, this.dgq.getPaint());
        boolean z2 = this.sns[i];
        if (z2 || this.wcx[i]) {
            if (z2) {
                canvas.save();
                this.wki.reset();
                this.vvw.save();
                this.vvw.rotateX(this.nze[i]);
                this.vvw.getMatrix(this.wki);
                this.wki.preTranslate(-this.ou.centerX(), -fCenterY);
                this.wki.postTranslate(this.ou.centerX(), fCenterY);
                canvas.concat(this.wki);
                this.fgm.reset();
                this.fgm.addRoundRect(this.ebt, this.ktb, direction);
                this.syt.setColor(this.oq);
                canvas.drawPath(this.fgm, this.syt);
                int alpha = this.xn.getAlpha();
                this.xn.setAlpha((int) (this.mq[i] * 255.0f));
                canvas.drawText(this.ubx[i], this.ou.centerX(), fCenterY2, this.xn);
                this.xn.setAlpha(alpha);
                this.vvw.restore();
                canvas.restore();
            }
            if (this.wcx[i]) {
                canvas.save();
                this.wki.reset();
                this.vvw.save();
                this.vvw.rotateX(this.mxq[i]);
                this.vvw.getMatrix(this.wki);
                this.wki.preTranslate(-this.ou.centerX(), -fCenterY);
                this.wki.postTranslate(this.ou.centerX(), fCenterY);
                canvas.concat(this.wki);
                this.zfx.reset();
                this.zfx.addRoundRect(this.ibd, this.wf, direction);
                this.syt.setColor(this.bob);
                canvas.drawPath(this.zfx, this.syt);
                int alpha2 = this.xn.getAlpha();
                this.xn.setAlpha((int) (this.jhe[i] * 255.0f));
                canvas.drawText(this.suf[i], this.ou.centerX(), fCenterY2, this.xn);
                this.xn.setAlpha(alpha2);
                this.vvw.restore();
                canvas.restore();
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ubx.oq.kq.kq$kq, reason: collision with other inner class name */
    public static class C0074kq implements Animator.AnimatorListener {
        private final int kq;
        private final kq oq;

        public C0074kq(kq kqVar, int i) {
            this.oq = kqVar;
            this.kq = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.oq.wcx[this.kq] = false;
            this.oq.ubx[this.kq] = this.oq.suf[this.kq];
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class oq implements Animator.AnimatorListener {
        private final int kq;
        private final kq oq;

        public oq(kq kqVar, int i) {
            this.oq = kqVar;
            this.kq = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.oq.sns[this.kq] = false;
            this.oq.fax[this.kq].start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    private void kq(Canvas canvas, float f, float f2) {
        canvas.drawText(CertificateUtil.DELIMITER, f, f2 - ((this.xn.descent() + this.xn.ascent()) / 2.0f), this.xn);
    }

    @SuppressLint({"DefaultLocale"})
    private void kq(int i, int i2, int i3) {
        String str = this.ubx[0];
        String str2 = String.format("%02d", Integer.valueOf(i));
        if (!str2.equals(str) && !this.sns[0] && !this.wcx[0] && str != null) {
            kq(0, str, str2);
        }
        String str3 = this.ubx[1];
        String str4 = String.format("%02d", Integer.valueOf(i2));
        if (!str4.equals(str3) && !this.sns[1] && !this.wcx[1] && str3 != null) {
            kq(1, str3, str4);
        }
        String str5 = this.ubx[2];
        String str6 = String.format("%02d", Integer.valueOf(i3));
        if (!str6.equals(str5) && !this.sns[2] && !this.wcx[2] && str5 != null) {
            kq(2, str5, str6);
        }
        String[] strArr = this.ubx;
        if (strArr[0] == null) {
            strArr[0] = str2;
        }
        if (strArr[1] == null) {
            strArr[1] = str4;
        }
        if (strArr[2] == null) {
            strArr[2] = str6;
        }
    }

    private void kq(final int i, String str, String str2) {
        this.ubx[i] = str;
        this.suf[i] = str2;
        this.sns[i] = true;
        this.wcx[i] = true;
        this.nze[i] = 0.0f;
        this.mxq[i] = 90.0f;
        this.mq[i] = 1.0f;
        this.jhe[i] = 0.0f;
        ValueAnimator[] valueAnimatorArr = this.gm;
        ValueAnimator valueAnimator = valueAnimatorArr[i];
        if (valueAnimator == null) {
            valueAnimatorArr[i] = ValueAnimator.ofFloat(0.0f, -90.0f);
            this.gm[i].setDuration(250L);
            this.gm[i].setInterpolator(this.uml);
            this.gm[i].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.ubx.oq.kq.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.a.oq(i, valueAnimator2);
                }
            });
            this.gm[i].addListener(this.oxe[i]);
        } else {
            valueAnimator.setFloatValues(0.0f, -90.0f);
        }
        ValueAnimator[] valueAnimatorArr2 = this.fax;
        ValueAnimator valueAnimator2 = valueAnimatorArr2[i];
        if (valueAnimator2 == null) {
            valueAnimatorArr2[i] = ValueAnimator.ofFloat(-90.0f, 0.0f);
            this.fax[i].setDuration(250L);
            this.fax[i].setInterpolator(this.uml);
            this.fax[i].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.ubx.oq.kq.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    this.a.kq(i, valueAnimator3);
                }
            });
            this.fax[i].addListener(this.ye[i]);
        } else {
            valueAnimator2.setFloatValues(-90.0f, 0.0f);
        }
        if (this.gm[i].isRunning()) {
            this.gm[i].cancel();
        }
        if (this.fax[i].isRunning()) {
            this.fax[i].cancel();
        }
        this.gm[i].start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kq(int i, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.mxq[i] = fFloatValue;
        this.jhe[i] = (fFloatValue + 90.0f) / 90.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.nz >= 16) {
            invalidate();
            this.nz = jCurrentTimeMillis;
        }
    }

    public com.bytedance.adsdk.ugeno.dgq.rhi.kq kq() {
        return this.dgq;
    }

    public void kq(com.bytedance.adsdk.ugeno.dgq.rhi.kq kqVar) {
        this.dgq = kqVar;
    }
}
