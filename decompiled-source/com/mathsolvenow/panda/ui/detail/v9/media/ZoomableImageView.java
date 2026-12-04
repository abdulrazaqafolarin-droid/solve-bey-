package com.mathsolvenow.panda.ui.detail.v9.media;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.makeramen.roundedimageview.RoundedDrawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ZoomableImageView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\u00020\u0001:\u0001:B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010*R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ZoomableImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "focusX", "focusY", "", "c", "(FF)V", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "resetZoom", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "drawMatrix", "Landroid/graphics/PointF;", "Landroid/graphics/PointF;", "lastTouch", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "imageRect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "currentScale", "e", "Z", "isDragging", "Landroid/view/ScaleGestureDetector;", "f", "Landroid/view/ScaleGestureDetector;", "scaleDetector", "Landroid/view/GestureDetector;", "g", "Landroid/view/GestureDetector;", "gestureDetector", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZoomableImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Matrix drawMatrix;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PointF lastTouch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final RectF imageRect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float currentScale;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isDragging;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ScaleGestureDetector scaleDetector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final GestureDetector gestureDetector;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ZoomableImageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        if (getDrawable() != null && getWidth() > 0 && getHeight() > 0 && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0) {
            float fMin = Math.min(getWidth() / getDrawable().getIntrinsicWidth(), getHeight() / getDrawable().getIntrinsicHeight());
            float width = (getWidth() - (getDrawable().getIntrinsicWidth() * fMin)) / 2.0f;
            float height = (getHeight() - (getDrawable().getIntrinsicHeight() * fMin)) / 2.0f;
            this.drawMatrix.reset();
            this.drawMatrix.setScale(fMin, fMin);
            this.drawMatrix.postTranslate(width, height);
            setImageMatrix(this.drawMatrix);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float f;
        float width;
        float fCenterX;
        RectF rectF;
        float f2;
        if (getDrawable() == null) {
            return;
        }
        float height = 0.0f;
        this.imageRect.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        this.drawMatrix.mapRect(this.imageRect);
        if (this.imageRect.width() > getWidth()) {
            RectF rectF2 = this.imageRect;
            float f3 = rectF2.left;
            if (f3 > 0.0f) {
                f = -f3;
            } else if (rectF2.right < getWidth()) {
                width = getWidth();
                fCenterX = this.imageRect.right;
            } else {
                f = 0.0f;
            }
            if (this.imageRect.height() <= getHeight()) {
                height = (getHeight() / 2.0f) - this.imageRect.centerY();
            } else {
                rectF = this.imageRect;
                f2 = rectF.top;
                if (f2 > 0.0f) {
                    height = -f2;
                } else if (rectF.bottom < getHeight()) {
                    height = getHeight() - this.imageRect.bottom;
                }
            }
            this.drawMatrix.postTranslate(f, height);
        }
        width = getWidth() / 2.0f;
        fCenterX = this.imageRect.centerX();
        f = width - fCenterX;
        if (this.imageRect.height() <= getHeight()) {
            height = (getHeight() / 2.0f) - this.imageRect.centerY();
        } else {
            rectF = this.imageRect;
            f2 = rectF.top;
            if (f2 > 0.0f) {
                height = -f2;
            } else if (rectF.bottom < getHeight()) {
                height = getHeight() - this.imageRect.bottom;
            }
        }
        this.drawMatrix.postTranslate(f, height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(float focusX, float focusY) {
        float f = this.currentScale;
        if (f > 1.01f) {
            this.currentScale = 1.0f;
            a();
            return;
        }
        float f2 = 2.0f / f;
        this.currentScale = 2.0f;
        this.drawMatrix.postScale(f2, f2, focusX, focusY);
        b();
        setImageMatrix(this.drawMatrix);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(event, "event");
        this.gestureDetector.onTouchEvent(event);
        this.scaleDetector.onTouchEvent(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.lastTouch.set(event.getX(), event.getY());
            this.isDragging = true;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(this.currentScale > 1.0f);
            }
        } else if (actionMasked == 1) {
            this.isDragging = false;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.isDragging = false;
                parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else if (this.isDragging && this.currentScale > 1.0f && !this.scaleDetector.isInProgress()) {
            this.drawMatrix.postTranslate(event.getX() - this.lastTouch.x, event.getY() - this.lastTouch.y);
            b();
            setImageMatrix(this.drawMatrix);
            this.lastTouch.set(event.getX(), event.getY());
            ViewParent parent3 = getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(true);
            }
        }
        return true;
    }

    public final void resetZoom() {
        this.currentScale = 1.0f;
        a();
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ZoomableImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ZoomableImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ZoomableImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.drawMatrix = new Matrix();
        this.lastTouch = new PointF();
        this.imageRect = new RectF();
        this.currentScale = 1.0f;
        this.scaleDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.ZoomableImageView$scaleDetector$1
            /* JADX WARN: Type inference failed for: r5v3, types: [android.widget.ImageView, com.mathsolvenow.panda.ui.detail.v9.media.ZoomableImageView] */
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                float fCoerceIn = RangesKt.coerceIn(this.a.currentScale * RangesKt.coerceIn(detector.getScaleFactor(), 0.7f, 1.3f), 1.0f, 3.0f);
                float f = fCoerceIn / this.a.currentScale;
                this.a.currentScale = fCoerceIn;
                this.a.drawMatrix.postScale(f, f, detector.getFocusX(), detector.getFocusY());
                this.a.b();
                ?? r5 = this.a;
                r5.setImageMatrix(r5.drawMatrix);
                ViewParent parent = this.a.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(this.a.currentScale > 1.0f);
                }
                return true;
            }
        });
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.ZoomableImageView$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.c(e.getX(), e.getY());
                return true;
            }
        });
        setScaleType(ImageView.ScaleType.MATRIX);
        setBackgroundColor(RoundedDrawable.DEFAULT_BORDER_COLOR);
    }
}
