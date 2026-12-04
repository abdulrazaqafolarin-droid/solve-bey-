package com.mathsolvenow.panda.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GridOverlayView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0017\u0018\u0000 >2\u00020\u0001:\u0002?>B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u00101\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010+R\u0016\u00106\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010+R\u0016\u0010:\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0018\u0010=\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/GridOverlayView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "rows", "cols", "setGridSize", "(II)V", "Lcom/mathsolvenow/panda/ui/view/GridOverlayView$OnModeSwitchListener;", "listener", "setOnModeSwitchListener", "(Lcom/mathsolvenow/panda/ui/view/GridOverlayView$OnModeSwitchListener;)V", "Landroid/view/ScaleGestureDetector;", "detector", "setCameraScaleGestureDetector", "(Landroid/view/ScaleGestureDetector;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "gridPaint", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "gridRows", "c", "gridCols", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "topMargin", "e", "bottomMargin", "f", "Lcom/mathsolvenow/panda/ui/view/GridOverlayView$OnModeSwitchListener;", "onModeSwitchListener", "g", "swipeStartX", "h", "Z", "swipeConsumed", "i", "swipeThreshold", "j", "isMultiPointerActive", CampaignEx.JSON_KEY_AD_K, "Landroid/view/ScaleGestureDetector;", "cameraScaleGestureDetector", "Companion", "OnModeSwitchListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GridOverlayView extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Paint gridPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int gridRows;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int gridCols;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float topMargin;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float bottomMargin;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public OnModeSwitchListener onModeSwitchListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float swipeStartX;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean swipeConsumed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final float swipeThreshold;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isMultiPointerActive;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public ScaleGestureDetector cameraScaleGestureDetector;

    /* JADX INFO: compiled from: GridOverlayView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/GridOverlayView$OnModeSwitchListener;", "", "onModeSwitch", "", "toMultiple", "", "source", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnModeSwitchListener {
        void onModeSwitch(boolean toMultiple, @NotNull String source);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GridOverlayView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float f = this.topMargin;
        float f2 = height - this.bottomMargin;
        int i = this.gridRows;
        float f3 = (f2 - f) / i;
        for (int i2 = 1; i2 < i; i2++) {
            float f4 = f + (i2 * f3);
            canvas.drawLine(0.0f, f4, width, f4, this.gridPaint);
        }
        int i3 = this.gridCols;
        float f5 = width / i3;
        for (int i4 = 1; i4 < i3; i4++) {
            float f6 = i4 * f5;
            canvas.drawLine(f6, f, f6, f2, this.gridPaint);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        OnModeSwitchListener onModeSwitchListener;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 5) {
            LogUtils.INSTANCE.debugInfo("GridOverlayView", "检测到第二个手指按下，取消当前操作，切换到缩放模式");
            this.isMultiPointerActive = true;
            this.swipeConsumed = false;
            this.swipeStartX = 0.0f;
            ScaleGestureDetector scaleGestureDetector = this.cameraScaleGestureDetector;
            if (scaleGestureDetector != null) {
                scaleGestureDetector.onTouchEvent(event);
            }
            return true;
        }
        if (event.getPointerCount() > 1) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("GridOverlayView", "多指操作中，传递给相机缩放: " + event.getPointerCount());
            this.isMultiPointerActive = true;
            ScaleGestureDetector scaleGestureDetector2 = this.cameraScaleGestureDetector;
            boolean zOnTouchEvent = scaleGestureDetector2 != null ? scaleGestureDetector2.onTouchEvent(event) : false;
            if (actionMasked == 6) {
                logUtils.debugInfo("GridOverlayView", "多指操作中一个手指抬起，pointerCount: " + event.getPointerCount());
            }
            return zOnTouchEvent;
        }
        if (actionMasked == 1 || actionMasked == 3) {
            if (this.isMultiPointerActive) {
                LogUtils.INSTANCE.debugInfo("GridOverlayView", "多指操作完全结束，恢复单指模式");
                this.isMultiPointerActive = false;
                this.swipeConsumed = false;
                this.swipeStartX = 0.0f;
            }
            ScaleGestureDetector scaleGestureDetector3 = this.cameraScaleGestureDetector;
            if (scaleGestureDetector3 != null) {
                scaleGestureDetector3.onTouchEvent(event);
            }
            return true;
        }
        if (this.onModeSwitchListener != null && event.getPointerCount() == 1 && !this.isMultiPointerActive) {
            if (actionMasked == 0) {
                ScaleGestureDetector scaleGestureDetector4 = this.cameraScaleGestureDetector;
                if (scaleGestureDetector4 != null) {
                    scaleGestureDetector4.onTouchEvent(event);
                }
                this.swipeConsumed = false;
                this.swipeStartX = event.getX();
                return true;
            }
            if (actionMasked == 2) {
                ScaleGestureDetector scaleGestureDetector5 = this.cameraScaleGestureDetector;
                if (scaleGestureDetector5 != null) {
                    scaleGestureDetector5.onTouchEvent(event);
                }
                if (!this.isMultiPointerActive && !this.swipeConsumed) {
                    float x = event.getX() - this.swipeStartX;
                    if (Math.abs(x) > this.swipeThreshold) {
                        this.swipeConsumed = true;
                        if (x < 0.0f && (onModeSwitchListener = this.onModeSwitchListener) != null) {
                            onModeSwitchListener.onModeSwitch(false, "swipe");
                        }
                    }
                }
                return true;
            }
        }
        if (event.getPointerCount() != 1 || actionMasked != 2 || !this.isMultiPointerActive) {
            return super.onTouchEvent(event);
        }
        ScaleGestureDetector scaleGestureDetector6 = this.cameraScaleGestureDetector;
        if (scaleGestureDetector6 != null) {
            scaleGestureDetector6.onTouchEvent(event);
        }
        return true;
    }

    public final void setCameraScaleGestureDetector(@Nullable ScaleGestureDetector detector) {
        this.cameraScaleGestureDetector = detector;
        LogUtils.INSTANCE.debugInfo("GridOverlayView", "设置相机缩放检测器: " + (detector != null));
    }

    public final void setGridSize(int rows, int cols) {
        this.gridRows = rows;
        this.gridCols = cols;
        invalidate();
    }

    public final void setOnModeSwitchListener(@Nullable OnModeSwitchListener listener) {
        this.onModeSwitchListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GridOverlayView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GridOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GridOverlayView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#4DFFFFFF"));
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.gridPaint = paint;
        this.gridRows = 4;
        this.gridCols = 3;
        this.bottomMargin = TypedValue.applyDimension(1, 56.0f, getResources().getDisplayMetrics());
        this.swipeThreshold = TypedValue.applyDimension(1, 60.0f, getResources().getDisplayMetrics());
    }
}
