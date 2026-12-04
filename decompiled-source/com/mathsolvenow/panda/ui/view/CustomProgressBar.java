package com.mathsolvenow.panda.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomProgressBar.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0016R*\u00106\u001a\u00020(2\u0006\u00100\u001a\u00020(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010*\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/CustomProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "c", "I", "viewWidth", "viewHeight", "progressColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "bgColor", "e", "textColor", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "mPaint", "Landroid/graphics/RectF;", "g", "Landroid/graphics/RectF;", "mBgRectF", "h", "progressRectF", "", "i", "F", "mStrokeWidth", "j", "offset", CampaignEx.JSON_KEY_AD_K, "innerMargin", "value", "l", "getProgress", "()F", "setProgress", "(F)V", "progress", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
public final class CustomProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int viewWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int viewHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int progressColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int bgColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Paint mPaint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public RectF mBgRectF;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public RectF progressRectF;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float mStrokeWidth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float offset;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int innerMargin;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float progress;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(Canvas canvas) {
        if (this.progress == 0.0f) {
            return;
        }
        this.mPaint.setColor(this.progressColor);
        this.mPaint.setStyle(Paint.Style.FILL);
        RectF rectF = this.progressRectF;
        if (rectF == null) {
            float f = this.mStrokeWidth;
            int i = this.innerMargin;
            float f2 = this.offset;
            this.progressRectF = new RectF(i + f + f2, i + f + f2, (this.viewWidth - ((i + f) + f2)) * this.progress, this.viewHeight - ((f + i) + f2));
        } else if (rectF != null) {
            rectF.right = (this.viewWidth - ((this.mStrokeWidth + this.innerMargin) + this.offset)) * this.progress;
        }
        float f3 = this.viewHeight - ((this.innerMargin + this.offset) * 2);
        RectF rectF2 = this.progressRectF;
        Intrinsics.checkNotNull(rectF2);
        float f4 = f3 / 2.0f;
        canvas.drawRoundRect(rectF2, f4, f4, this.mPaint);
    }

    public final void b(Canvas canvas) {
        this.mPaint.setColor(this.bgColor);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        if (this.mBgRectF == null) {
            float f = this.offset;
            this.mBgRectF = new RectF(f, f, this.viewWidth - f, this.viewHeight - f);
        }
        RectF rectF = this.mBgRectF;
        Intrinsics.checkNotNull(rectF);
        int i = this.viewHeight;
        canvas.drawRoundRect(rectF, i / 2.0f, i / 2.0f, this.mPaint);
    }

    public final void c(Canvas canvas) {
        String str = ((int) (this.progress * 100)) + "%";
        this.mPaint.setColor(this.textColor);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setTextSize(ConvertUtils.sp2px(16.0f));
        float fMeasureText = (this.viewWidth - this.mPaint.measureText(str)) - UIUtil.dip2px(getContext(), 10.0d);
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
        float f = fontMetrics.bottom;
        canvas.drawText(str, fMeasureText, (this.viewHeight / 2.0f) + (((f - fontMetrics.top) / 2) - f), this.mPaint);
    }

    public final float getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        b(canvas);
        a(canvas);
        c(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        this.viewWidth = mode == Integer.MIN_VALUE ? UIUtil.dip2px(getContext(), 255.0d) : View.MeasureSpec.getSize(widthMeasureSpec);
        int iDip2px = mode2 == Integer.MIN_VALUE ? UIUtil.dip2px(getContext(), 28.0d) : View.MeasureSpec.getSize(heightMeasureSpec);
        this.viewHeight = iDip2px;
        setMeasuredDimension(this.viewWidth, iDip2px);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005 A[PHI: r0
  0x0005: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void setProgress(float f) {
        float f2 = 0.0f;
        if (f < 0.0f) {
            f = f2;
        } else {
            f2 = 1.0f;
            if (f > 1.0f) {
                f = f2;
            }
        }
        this.progress = f;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.progressColor = ColorUtils.getColor(R.color.c_007aff);
        int color = ColorUtils.getColor(2131100715);
        this.bgColor = color;
        this.textColor = color;
        Paint paint = new Paint();
        this.mPaint = paint;
        float fDip2px = UIUtil.dip2px(context, 2.0d);
        this.mStrokeWidth = fDip2px;
        this.offset = fDip2px / 2.0f;
        this.innerMargin = UIUtil.dip2px(context, 2.0d);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.customProgress);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.progressColor = typedArrayObtainStyledAttributes.getColor(2, this.progressColor);
        this.bgColor = typedArrayObtainStyledAttributes.getColor(1, this.bgColor);
        this.textColor = typedArrayObtainStyledAttributes.getColor(4, this.textColor);
        this.mStrokeWidth = typedArrayObtainStyledAttributes.getDimension(0, this.mStrokeWidth);
        setProgress(typedArrayObtainStyledAttributes.getFloat(3, 0.0f));
        this.offset = this.mStrokeWidth / 2.0f;
        typedArrayObtainStyledAttributes.recycle();
    }
}
