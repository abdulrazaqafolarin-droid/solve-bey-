package com.mathsolvenow.panda.ui.detail.v9.media;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.makeramen.roundedimageview.RoundedDrawable;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VisualAnnotationPhotoView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 r2\u00020\u0001:\u0001rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\r2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010%\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\r2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\r2\u0006\u00104\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\r2\u0006\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u00020/H\u0002¢\u0006\u0004\b\"\u00103J\u000f\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020/H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0012H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0002¢\u0006\u0004\bC\u0010>R\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010HR\u0014\u0010K\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010JR\u0014\u0010L\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010JR\u0014\u0010M\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010JR\u0016\u0010O\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010NR\u0016\u0010Q\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010PR\u0016\u0010R\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010PR\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010^R\u0014\u0010c\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010^R\u0014\u0010e\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010^R\u0014\u0010g\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010NR\u0014\u0010i\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010NR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006s"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationPhotoView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;", "items", "", "setAnnotations", "(Ljava/util/List;)V", "", "id", "", "notify", "scrollToVisible", "selectAnnotation", "(Ljava/lang/String;ZZ)V", "getSelectedAnnotationId", "()Ljava/lang/String;", "Lkotlin/Function1;", "listener", "setOnAnnotationClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "x", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FF)V", "item", "Landroid/graphics/RectF;", "outRect", "e", "(Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;Landroid/graphics/RectF;)V", "g", "(Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;)V", "focusX", "focusY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "f", "()F", "a", "()Z", "c", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "drawMatrix", "Landroid/graphics/PointF;", "Landroid/graphics/PointF;", "lastTouch", "Landroid/graphics/RectF;", "mappedImageRect", "boxRect", "bottomBorderRect", "F", "currentScale", "Z", "isDragging", "hasConfiguredBaseMatrix", "i", "Ljava/util/List;", "annotations", "j", "Ljava/lang/String;", VisualAnnotationFullscreenActivity.RESULT_SELECTED_ANNOTATION_ID, CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function1;", "annotationClickListener", "Landroid/graphics/Paint;", "l", "Landroid/graphics/Paint;", "overlayPaint", "m", "selectedFillPaint", "n", "selectedBottomBorderPaint", "o", "clearPaint", TtmlNode.TAG_P, "selectedBottomBorderHeight", CampaignEx.JSON_KEY_AD_Q, "topChromeHeightPx", "Landroid/view/ScaleGestureDetector;", CampaignEx.JSON_KEY_AD_R, "Landroid/view/ScaleGestureDetector;", "scaleDetector", "Landroid/view/GestureDetector;", "s", "Landroid/view/GestureDetector;", "gestureDetector", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisualAnnotationPhotoView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisualAnnotationPhotoView.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationPhotoView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,355:1\n295#2,2:356\n1563#2:358\n1634#2,3:359\n1869#2,2:362\n1869#2,2:364\n295#2,2:366\n*S KotlinDebug\n*F\n+ 1 VisualAnnotationPhotoView.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationPhotoView\n*L\n118#1:356,2\n119#1:358\n119#1:359,3\n177#1:362,2\n183#1:364,2\n231#1:366,2\n*E\n"})
public final class VisualAnnotationPhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Matrix drawMatrix;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PointF lastTouch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final RectF mappedImageRect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RectF boxRect;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RectF bottomBorderRect;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float currentScale;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isDragging;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean hasConfiguredBaseMatrix;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<VisualAnnotationItem> annotations;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String selectedAnnotationId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Function1<? super VisualAnnotationItem, Unit> annotationClickListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Paint overlayPaint;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Paint selectedFillPaint;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint selectedBottomBorderPaint;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint clearPaint;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final float selectedBottomBorderHeight;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final float topChromeHeightPx;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ScaleGestureDetector scaleDetector;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final GestureDetector gestureDetector;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VisualAnnotationPhotoView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void selectAnnotation$default(VisualAnnotationPhotoView visualAnnotationPhotoView, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        visualAnnotationPhotoView.selectAnnotation(str, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return false;
        }
        if (this.currentScale > 1.01f) {
            return true;
        }
        this.mappedImageRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.drawMatrix.mapRect(this.mappedImageRect);
        return this.mappedImageRect.width() > ((float) getWidth()) + 0.5f || this.mappedImageRect.height() > ((float) getHeight()) + 0.5f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        Drawable drawable = getDrawable();
        if (drawable != null && getWidth() > 0 && getHeight() > 0 && drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            float width = getWidth();
            float f = f();
            float fMin = Math.min(width / intrinsicWidth, f / intrinsicHeight);
            float f2 = intrinsicWidth * fMin;
            float f3 = intrinsicHeight * fMin;
            float width2 = (getWidth() - f2) / 2.0f;
            float height = f3 <= ((float) getHeight()) ? (getHeight() - f3) / 2.0f : 0.0f;
            this.currentScale = 1.0f;
            this.drawMatrix.reset();
            this.drawMatrix.setScale(fMin, fMin);
            this.drawMatrix.postTranslate(width2, height);
            setImageMatrix(this.drawMatrix);
            this.hasConfiguredBaseMatrix = true;
            LogUtils.INSTANCE.debugInfo("VisualAnnotationPhoto", "configureBaseMatrix scale=" + fMin + ", scaled=" + f2 + "x" + f3 + ", view=" + getWidth() + "x" + getHeight() + ", fullDisplayH=" + f);
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006c  */
    /* JADX WARN: Code duplicated, block: B:19:0x007b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        float f;
        float width;
        float fCenterX;
        RectF rectF;
        float f2;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float height = 0.0f;
        this.mappedImageRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.drawMatrix.mapRect(this.mappedImageRect);
        if (this.mappedImageRect.width() > getWidth()) {
            RectF rectF2 = this.mappedImageRect;
            float f3 = rectF2.left;
            if (f3 > 0.0f) {
                f = -f3;
            } else if (rectF2.right < getWidth()) {
                width = getWidth();
                fCenterX = this.mappedImageRect.right;
            } else {
                f = 0.0f;
            }
            if (this.mappedImageRect.height() <= getHeight()) {
                height = (getHeight() / 2.0f) - this.mappedImageRect.centerY();
            } else {
                rectF = this.mappedImageRect;
                f2 = rectF.top;
                if (f2 > 0.0f) {
                    height = -f2;
                } else if (rectF.bottom < getHeight()) {
                    height = getHeight() - this.mappedImageRect.bottom;
                }
            }
            this.drawMatrix.postTranslate(f, height);
        }
        width = getWidth() / 2.0f;
        fCenterX = this.mappedImageRect.centerX();
        f = width - fCenterX;
        if (this.mappedImageRect.height() <= getHeight()) {
            height = (getHeight() / 2.0f) - this.mappedImageRect.centerY();
        } else {
            rectF = this.mappedImageRect;
            f2 = rectF.top;
            if (f2 > 0.0f) {
                height = -f2;
            } else if (rectF.bottom < getHeight()) {
                height = getHeight() - this.mappedImageRect.bottom;
            }
        }
        this.drawMatrix.postTranslate(f, height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(float x, float y) {
        Object next;
        Iterator<T> it = this.annotations.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                e((VisualAnnotationItem) next, this.boxRect);
            }
        } while (!this.boxRect.contains(x, y));
        VisualAnnotationItem visualAnnotationItem = (VisualAnnotationItem) next;
        if (visualAnnotationItem == null) {
            return;
        }
        this.selectedAnnotationId = visualAnnotationItem.getId();
        invalidate();
        Function1<? super VisualAnnotationItem, Unit> function1 = this.annotationClickListener;
        if (function1 != null) {
            function1.invoke(visualAnnotationItem);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(VisualAnnotationItem item, RectF outRect) {
        VisualAnnotationBoundingBox boundingBox = item.getBoundingBox();
        outRect.set(boundingBox.getXMin(), boundingBox.getYMin(), boundingBox.getXMax(), boundingBox.getYMax());
        getImageMatrix().mapRect(outRect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float f() {
        float f = getResources().getDisplayMetrics().heightPixels;
        WindowInsets rootWindowInsets = getRootWindowInsets();
        return RangesKt.coerceAtLeast((f - this.topChromeHeightPx) - (rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetBottom() : 0.0f), RangesKt.coerceAtLeast(getHeight(), 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(VisualAnnotationItem item) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        e(item, this.boxRect);
        float f = getResources().getDisplayMetrics().density * 50.0f;
        if (new RectF(f, f, getWidth() - f, getHeight() - f).contains(this.boxRect)) {
            return;
        }
        this.drawMatrix.postTranslate((getWidth() / 2.0f) - this.boxRect.centerX(), (getHeight() / 2.0f) - this.boxRect.centerY());
        c();
        setImageMatrix(this.drawMatrix);
        LogUtils.INSTANCE.debugInfo("VisualAnnotationPhoto", "scrollAnnotationIntoView id=" + item.getId() + ", box=" + this.boxRect + ", view=" + getWidth() + "x" + getHeight());
    }

    @Nullable
    public final String getSelectedAnnotationId() {
        return this.selectedAnnotationId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(float focusX, float focusY) {
        float f = this.currentScale;
        if (f > 1.01f) {
            this.currentScale = 1.0f;
            b();
            return;
        }
        float f2 = 2.0f / f;
        this.currentScale = 2.0f;
        this.drawMatrix.postScale(f2, f2, focusX, focusY);
        c();
        setImageMatrix(this.drawMatrix);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        Drawable drawable = getDrawable();
        if (drawable == null || this.annotations.isEmpty()) {
            return;
        }
        this.mappedImageRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        getImageMatrix().mapRect(this.mappedImageRect);
        if (this.mappedImageRect.isEmpty()) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(this.mappedImageRect, null);
        canvas.drawRect(this.mappedImageRect, this.overlayPaint);
        Iterator<T> it = this.annotations.iterator();
        while (it.hasNext()) {
            e((VisualAnnotationItem) it.next(), this.boxRect);
            if (!this.boxRect.isEmpty()) {
                canvas.drawRect(this.boxRect, this.clearPaint);
            }
        }
        for (VisualAnnotationItem visualAnnotationItem : this.annotations) {
            if (Intrinsics.areEqual(visualAnnotationItem.getId(), this.selectedAnnotationId)) {
                e(visualAnnotationItem, this.boxRect);
                if (!this.boxRect.isEmpty()) {
                    canvas.drawRect(this.boxRect, this.selectedFillPaint);
                    float fCoerceAtMost = RangesKt.coerceAtMost(this.selectedBottomBorderHeight, this.boxRect.height());
                    RectF rectF = this.bottomBorderRect;
                    RectF rectF2 = this.boxRect;
                    float f = rectF2.left;
                    float f2 = rectF2.bottom;
                    rectF.set(f, f2 - fCoerceAtMost, rectF2.right, f2);
                    canvas.drawRect(this.bottomBorderRect, this.selectedBottomBorderPaint);
                }
            }
        }
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        if (!this.hasConfiguredBaseMatrix) {
            b();
            return;
        }
        c();
        setImageMatrix(this.drawMatrix);
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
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
                parent2.requestDisallowInterceptTouchEvent(a());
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
        } else if (this.isDragging && a() && !this.scaleDetector.isInProgress()) {
            this.drawMatrix.postTranslate(event.getX() - this.lastTouch.x, event.getY() - this.lastTouch.y);
            c();
            setImageMatrix(this.drawMatrix);
            invalidate();
            this.lastTouch.set(event.getX(), event.getY());
            ViewParent parent3 = getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(true);
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void selectAnnotation(@NotNull String id, boolean notify, boolean scrollToVisible) {
        Object next;
        Function1<? super VisualAnnotationItem, Unit> function1;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.annotations.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((VisualAnnotationItem) next).getId(), id));
        VisualAnnotationItem visualAnnotationItem = (VisualAnnotationItem) next;
        if (visualAnnotationItem != null) {
            this.selectedAnnotationId = visualAnnotationItem.getId();
            if (scrollToVisible) {
                g(visualAnnotationItem);
            }
            invalidate();
            if (!notify || (function1 = this.annotationClickListener) == null) {
                return;
            }
            function1.invoke(visualAnnotationItem);
            return;
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        List<VisualAnnotationItem> list = this.annotations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((VisualAnnotationItem) it2.next()).getId());
        }
        logUtils.debugInfo("VisualAnnotationPhoto", "selectAnnotation missing annotation id=" + id + ", known=" + arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setAnnotations(@NotNull List<VisualAnnotationItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.annotations = items;
        VisualAnnotationItem visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(items);
        this.selectedAnnotationId = visualAnnotationItem != null ? visualAnnotationItem.getId() : null;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        this.hasConfiguredBaseMatrix = false;
        if (drawable != null) {
            LogUtils.INSTANCE.debugInfo("VisualAnnotationPhoto", "image loaded intrinsic=" + drawable.getIntrinsicWidth() + "x" + drawable.getIntrinsicHeight() + ", view=" + getWidth() + "x" + getHeight());
        }
        b();
    }

    public final void setOnAnnotationClickListener(@Nullable Function1<? super VisualAnnotationItem, Unit> listener) {
        this.annotationClickListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VisualAnnotationPhotoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VisualAnnotationPhotoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public VisualAnnotationPhotoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.drawMatrix = new Matrix();
        this.lastTouch = new PointF();
        this.mappedImageRect = new RectF();
        this.boxRect = new RectF();
        this.bottomBorderRect = new RectF();
        this.currentScale = 1.0f;
        this.annotations = CollectionsKt.emptyList();
        Paint paint = new Paint(1);
        paint.setColor(Color.argb(128, 0, 0, 0));
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.overlayPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.argb(51, 0, 122, 255));
        paint2.setStyle(style);
        this.selectedFillPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.rgb(0, 122, 255));
        paint3.setStyle(style);
        this.selectedBottomBorderPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.clearPaint = paint4;
        this.selectedBottomBorderHeight = getResources().getDisplayMetrics().density * 2.0f;
        this.topChromeHeightPx = getResources().getDisplayMetrics().density * 88.0f;
        this.scaleDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationPhotoView$scaleDetector$1
            /* JADX WARN: Type inference failed for: r4v3, types: [android.widget.ImageView, com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationPhotoView] */
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                float fCoerceIn = RangesKt.coerceIn(this.a.currentScale * RangesKt.coerceIn(detector.getScaleFactor(), 0.7f, 1.3f), 1.0f, 3.0f);
                float f = fCoerceIn / this.a.currentScale;
                this.a.currentScale = fCoerceIn;
                this.a.drawMatrix.postScale(f, f, detector.getFocusX(), detector.getFocusY());
                this.a.c();
                ?? r4 = this.a;
                r4.setImageMatrix(r4.drawMatrix);
                this.a.invalidate();
                ViewParent parent = this.a.getParent();
                if (parent == null) {
                    return true;
                }
                parent.requestDisallowInterceptTouchEvent(this.a.a());
                return true;
            }
        });
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationPhotoView$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.h(e.getX(), e.getY());
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.d(e.getX(), e.getY());
                return true;
            }
        });
        setScaleType(ImageView.ScaleType.MATRIX);
        setBackgroundColor(RoundedDrawable.DEFAULT_BORDER_COLOR);
    }
}
