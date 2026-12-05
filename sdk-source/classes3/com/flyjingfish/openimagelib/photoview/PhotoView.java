package com.flyjingfish.openimagelib.photoview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.text.TextUtilsCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.flyjingfish.openimagelib.OpenImageConfig;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PhotoView extends AppCompatImageView {
    public PhotoViewAttacher a;
    public ImageView.ScaleType b;
    public OnMatrixChangedListener c;
    public Bitmap d;
    public PhotoViewSuperBigImageHelper e;
    public ShapeImageView.ShapeType f;
    public float g;
    public float h;
    public float i;
    public float j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f428o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f429p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f430q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Matrix f431r;

    public PhotoView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        this.a = new PhotoViewAttacher(this);
        this.e = new PhotoViewSuperBigImageHelper(this);
        this.a.setOnMatrixChangeListener(new OnMatrixChangedListener() { // from class: com.flyjingfish.openimagelib.photoview.c
            @Override // com.flyjingfish.openimagelib.photoview.OnMatrixChangedListener
            public final void onMatrixChanged(RectF rectF) {
                this.a.k(rectF);
            }
        });
        super/*android.widget.ImageView*/.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.b = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(Drawable drawable) {
        drawable.setVisible(true, false);
        Animatable animatable = (Animatable) drawable;
        if (animatable.isRunning()) {
            return;
        }
        animatable.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c() {
        Bitmap bitmap = this.d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.d.recycle();
        }
        this.d = null;
        this.f431r = null;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Canvas canvas) {
        int height = getHeight();
        Path path = new Path();
        int viewPaddingLeft = ViewUtils.getViewPaddingLeft(this);
        int viewPaddingRight = ViewUtils.getViewPaddingRight(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (this.f == ShapeImageView.ShapeType.OVAL) {
            int width = getWidth();
            float f = viewPaddingLeft;
            float f2 = ((height - paddingTop) - paddingBottom) / 2.0f;
            float f3 = paddingTop;
            path.moveTo(f, f2 + f3);
            float f4 = height - paddingBottom;
            path.lineTo(f, f4);
            path.lineTo((((width - viewPaddingLeft) - viewPaddingRight) / 2.0f) + f, f4);
            path.arcTo(new RectF(f, f3, width - viewPaddingRight, f4), 90.0f, 90.0f);
        } else {
            float rtlValue = ViewUtils.getRtlValue(this.k ? this.f430q : this.f428o, this.h);
            float f5 = viewPaddingLeft;
            float f6 = height - paddingBottom;
            path.moveTo(f5, f6 - rtlValue);
            path.lineTo(f5, f6);
            path.lineTo(f5 + rtlValue, f6);
            float f7 = rtlValue * 2.0f;
            path.arcTo(new RectF(f5, f6 - f7, f7 + f5, f6), 90.0f, 90.0f);
        }
        path.close();
        canvas.drawPath(path, this.f426m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        Path path = new Path();
        int viewPaddingLeft = ViewUtils.getViewPaddingLeft(this);
        int viewPaddingRight = ViewUtils.getViewPaddingRight(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (this.f == ShapeImageView.ShapeType.OVAL) {
            float f = ((width - viewPaddingLeft) - viewPaddingRight) / 2.0f;
            float f2 = viewPaddingLeft;
            float f3 = height - paddingBottom;
            path.moveTo(f + f2, f3);
            float f4 = width - viewPaddingRight;
            path.lineTo(f4, f3);
            float f5 = paddingTop;
            path.lineTo(f4, (((height - paddingTop) - paddingBottom) / 2.0f) + f5);
            path.arcTo(new RectF(f2, f5, f4, f3), 0.0f, 90.0f);
        } else {
            float rtlValue = ViewUtils.getRtlValue(this.k ? this.f428o : this.f430q, this.j);
            float f6 = width - viewPaddingRight;
            float f7 = height - paddingBottom;
            path.moveTo(f6 - rtlValue, f7);
            path.lineTo(f6, f7);
            path.lineTo(f6, f7 - rtlValue);
            float f8 = rtlValue * 2.0f;
            path.arcTo(new RectF(f6 - f8, f7 - f8, f6, f7), 0.0f, 90.0f);
        }
        path.close();
        canvas.drawPath(path, this.f426m);
    }

    public final void f(Canvas canvas) {
        i(canvas);
        j(canvas);
        d(canvas);
        e(canvas);
    }

    public final void g(Canvas canvas) {
        if (ViewUtils.getRtlValue(this.k ? this.f429p : this.f427n, this.g) > 0.0f) {
            i(canvas);
        }
        if (ViewUtils.getRtlValue(this.k ? this.f427n : this.f429p, this.i) > 0.0f) {
            j(canvas);
        }
        if (ViewUtils.getRtlValue(this.k ? this.f430q : this.f428o, this.h) > 0.0f) {
            d(canvas);
        }
        if (ViewUtils.getRtlValue(this.k ? this.f428o : this.f430q, this.j) > 0.0f) {
            e(canvas);
        }
    }

    public PhotoViewAttacher getAttacher() {
        return this.a;
    }

    public void getDisplayMatrix(Matrix matrix) {
        this.a.getDisplayMatrix(matrix);
    }

    public RectF getDisplayRect() {
        return this.a.getDisplayRect();
    }

    public Matrix getImageMatrix() {
        return this.a.getImageMatrix();
    }

    public float getMaximumScale() {
        return this.a.getMaximumScale();
    }

    public float getMediumScale() {
        return this.a.getMediumScale();
    }

    public float getMinimumScale() {
        return this.a.getMinimumScale();
    }

    public float getScale() {
        return this.a.getScale();
    }

    public ImageView.ScaleType getScaleType() {
        return this.a.getScaleType();
    }

    public ShapeImageView.ShapeScaleType getSrcScaleType() {
        return this.a.getSrcScaleType();
    }

    public Bitmap getSubsamplingScaleBitmap() {
        return this.d;
    }

    public void getSuppMatrix(Matrix matrix) {
        this.a.getSuppMatrix(matrix);
    }

    public final void h(Canvas canvas) {
        Bitmap bitmap = this.d;
        if (bitmap == null || this.f431r == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.d, this.f431r, this.f425l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(Canvas canvas) {
        Path path = new Path();
        int viewPaddingLeft = ViewUtils.getViewPaddingLeft(this);
        int viewPaddingRight = ViewUtils.getViewPaddingRight(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (this.f == ShapeImageView.ShapeType.OVAL) {
            int height = getHeight();
            int width = getWidth();
            float f = viewPaddingLeft;
            float f2 = ((height - paddingTop) - paddingBottom) / 2.0f;
            float f3 = paddingTop;
            path.moveTo(f, f2 + f3);
            path.lineTo(f, f3);
            path.lineTo((((width - viewPaddingLeft) - viewPaddingRight) / 2.0f) + f, f3);
            path.arcTo(new RectF(f, f3, width - viewPaddingRight, height - paddingBottom), -90.0f, -90.0f);
        } else {
            float rtlValue = ViewUtils.getRtlValue(this.k ? this.f429p : this.f427n, this.g);
            float f4 = viewPaddingLeft;
            float f5 = paddingTop;
            path.moveTo(f4, f5 + rtlValue);
            path.lineTo(f4, f5);
            path.lineTo(f4 + rtlValue, f5);
            float f6 = rtlValue * 2.0f;
            path.arcTo(new RectF(f4, f5, f4 + f6, f6 + f5), -90.0f, -90.0f);
        }
        path.close();
        canvas.drawPath(path, this.f426m);
    }

    public boolean isClickOpenImage() {
        return this.a.isClickOpenImage();
    }

    public boolean isZoomable() {
        return this.a.isZoomable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(Canvas canvas) {
        int width = getWidth();
        Path path = new Path();
        int viewPaddingLeft = ViewUtils.getViewPaddingLeft(this);
        int viewPaddingRight = ViewUtils.getViewPaddingRight(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (this.f == ShapeImageView.ShapeType.OVAL) {
            int height = getHeight();
            float f = ((width - viewPaddingLeft) - viewPaddingRight) / 2.0f;
            float f2 = viewPaddingLeft;
            float f3 = paddingTop;
            path.moveTo(f + f2, f3);
            float f4 = width - viewPaddingRight;
            path.lineTo(f4, f3);
            path.lineTo(f4, (((height - paddingTop) - paddingBottom) / 2.0f) + f3);
            path.arcTo(new RectF(f2, f3, f4, height - paddingBottom), 0.0f, -90.0f);
        } else {
            float rtlValue = ViewUtils.getRtlValue(this.k ? this.f427n : this.f429p, this.i);
            float f5 = paddingTop;
            path.moveTo((width - rtlValue) - viewPaddingRight, f5);
            float f6 = width - viewPaddingRight;
            path.lineTo(f6, f5);
            path.lineTo(f6, f5 + rtlValue);
            float f7 = rtlValue * 2.0f;
            path.arcTo(new RectF(f6 - f7, f5, f6, f7 + f5), 0.0f, -90.0f);
        }
        path.close();
        canvas.drawPath(path, this.f426m);
    }

    public final /* synthetic */ void k(RectF rectF) {
        OnMatrixChangedListener onMatrixChangedListener = this.c;
        if (onMatrixChangedListener != null) {
            onMatrixChangedListener.onMatrixChanged(rectF);
        }
        if (this.a.isExitMode()) {
            return;
        }
        this.e.C(rectF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m(Bitmap bitmap, Matrix matrix) {
        this.f431r = matrix;
        if (!this.a.isExitMode()) {
            this.d = bitmap;
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n() {
        final Drawable drawable = getDrawable();
        if (drawable instanceof Animatable) {
            post(new Runnable() { // from class: com.flyjingfish.openimagelib.photoview.d
                @Override // java.lang.Runnable
                public final void run() {
                    PhotoView.l(drawable);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null) {
            photoViewAttacher.registerDisplayListener();
        }
        Animatable2Compat drawable = getDrawable();
        if (drawable instanceof Animatable2Compat) {
            drawable.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null) {
            photoViewAttacher.unRegisterDisplayListener();
        }
        Animatable2Compat drawable = getDrawable();
        if (drawable instanceof Animatable2Compat) {
            drawable.stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null && photoViewAttacher.isExitMode() && this.f == ShapeImageView.ShapeType.OVAL) {
            canvas.saveLayer(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f425l, 31);
            super/*android.view.View*/.onDraw(canvas);
            h(canvas);
            f(canvas);
            canvas.restore();
            return;
        }
        PhotoViewAttacher photoViewAttacher2 = this.a;
        if (photoViewAttacher2 == null || !photoViewAttacher2.isExitMode() || this.f != ShapeImageView.ShapeType.RECTANGLE) {
            super/*android.view.View*/.onDraw(canvas);
            h(canvas);
            return;
        }
        canvas.saveLayer(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f425l, 31);
        super/*android.view.View*/.onDraw(canvas);
        h(canvas);
        g(canvas);
        canvas.restore();
    }

    public void setAllowParentInterceptOnEdge(boolean z2) {
        this.a.setAllowParentInterceptOnEdge(z2);
    }

    public void setAutoCropHeightWidthRatio(float f) {
        this.a.setAutoCropHeightWidthRatio(f);
    }

    public void setClickOpenImage(boolean z2) {
        this.a.setClickOpenImage(z2);
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        return this.a.setDisplayMatrix(matrix);
    }

    public void setExitDrawableWidthHeight(int i, int i2) {
        this.a.setExitDrawableWidthHeight(i, i2);
    }

    public void setExitFloat(float f) {
        this.a.setExitFloat(f);
    }

    public void setExitMode(boolean z2) {
        this.a.setExitMode(z2);
        if (z2) {
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super/*android.widget.ImageView*/.setFrame(i, i2, i3, i4);
        if (frame) {
            this.a.update();
        }
        return frame;
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null) {
            photoViewAttacher.update();
        }
        n();
    }

    public void setImageFilePath(String str) {
        if (this.e == null || !OpenImageConfig.getInstance().isSupportSuperBigImage()) {
            return;
        }
        this.e.E(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageMatrix(Matrix matrix) {
        if (this.f431r != null) {
            Matrix matrixM = getAttacher().M();
            this.f431r.set(this.e.w());
            this.f431r.postConcat(matrixM);
        }
        super/*android.widget.ImageView*/.setImageMatrix(matrix);
    }

    public void setImageResource(int i) {
        super.setImageResource(i);
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null) {
            photoViewAttacher.update();
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null) {
            photoViewAttacher.update();
        }
        n();
    }

    public void setMaximumScale(float f) {
        this.a.setMaximumScale(f);
    }

    public void setMediumScale(float f) {
        this.a.setMediumScale(f);
    }

    public void setMinimumScale(float f) {
        this.a.setMinimumScale(f);
    }

    public void setNoneClickView(boolean z2) {
        this.a.setNoneClickView(z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (this.a.isZoomable()) {
            this.a.setOnClickListener(onClickListener);
        } else {
            super/*android.view.View*/.setOnClickListener(onClickListener);
        }
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.a.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.a.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener onMatrixChangedListener) {
        this.c = onMatrixChangedListener;
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener onOutsidePhotoTapListener) {
        this.a.setOnOutsidePhotoTapListener(onOutsidePhotoTapListener);
    }

    public void setOnPhotoTapListener(OnPhotoTapListener onPhotoTapListener) {
        this.a.setOnPhotoTapListener(onPhotoTapListener);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener onScaleChangedListener) {
        this.a.setOnScaleChangeListener(onScaleChangedListener);
    }

    public void setOnSingleFlingListener(OnSingleFlingListener onSingleFlingListener) {
        this.a.setOnSingleFlingListener(onSingleFlingListener);
    }

    public void setOnViewDragListener(OnViewDragListener onViewDragListener) {
        this.a.setOnViewDragListener(onViewDragListener);
    }

    public void setOnViewTapListener(OnViewTapListener onViewTapListener) {
        this.a.setOnViewTapListener(onViewTapListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRadius(int i, int i2, int i3, int i4) {
        this.g = i;
        this.i = i2;
        this.j = i3;
        this.h = i4;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRelativeRadius(int i, int i2, int i3, int i4) {
        this.f427n = i;
        this.f429p = i2;
        this.f430q = i3;
        this.f428o = i4;
        invalidate();
    }

    public void setRotationBy(float f) {
        this.a.setRotationBy(f);
    }

    public void setRotationTo(float f) {
        this.a.setRotationTo(f);
    }

    public void setScale(float f) {
        this.a.setScale(f);
    }

    public void setScaleLevels(float f, float f2, float f3) {
        this.a.setScaleLevels(f, f2, f3);
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher == null) {
            this.b = scaleType;
        } else {
            photoViewAttacher.setScaleType(scaleType);
        }
    }

    public void setShapeType(ShapeImageView.ShapeType shapeType) {
        this.f = shapeType;
    }

    public void setSrcScaleType(ShapeImageView.ShapeScaleType shapeScaleType) {
        PhotoViewAttacher photoViewAttacher = this.a;
        if (photoViewAttacher != null) {
            photoViewAttacher.setSrcScaleType(shapeScaleType);
        }
    }

    public void setStartHeight(float f) {
        this.a.setStartHeight(f);
    }

    public void setStartWidth(float f) {
        this.a.setStartWidth(f);
    }

    public boolean setSuppMatrix(Matrix matrix) {
        return this.a.setDisplayMatrix(matrix);
    }

    public void setZoomTransitionDuration(int i) {
        this.a.setZoomTransitionDuration(i);
    }

    public void setZoomable(boolean z2) {
        this.a.setZoomable(z2);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setScale(float f, boolean z2) {
        this.a.setScale(f, z2);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
        this.k = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        Paint paint = new Paint();
        this.f425l = paint;
        paint.setXfermode(null);
        Paint paint2 = new Paint();
        this.f426m = paint2;
        paint2.setColor(-1);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public void setScale(float f, float f2, float f3, boolean z2) {
        this.a.setScale(f, f2, f3, z2);
    }
}
