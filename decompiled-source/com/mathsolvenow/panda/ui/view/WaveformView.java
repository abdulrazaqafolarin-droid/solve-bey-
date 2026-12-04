package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WaveformView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0014\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0001U\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0013R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010\u001fR\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u001fR\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u001fR\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\"R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\"R\u0016\u0010=\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\"R\u0014\u0010?\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00102R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010T\u001a\n Q*\u0004\u0018\u00010P0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/WaveformView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "newVolume", "", "handleVolume", "(I)V", "", "decibel", "update", "(F)V", "startAnimation", "()V", "stopAnimation", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "a", "I", "barCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "density", "c", "barWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "barSpacing", "e", "barCornerRadius", "f", "minBarHeight", "g", "maxBarHeight", "h", "windowSize", "", "i", "[F", "recentDecibels", "j", "recentIndex", CampaignEx.JSON_KEY_AD_K, "recentCount", "l", "dynamicMax", "m", "prevNormalized", "n", "currentDecibel", "o", "heights", "Landroid/graphics/Paint;", TtmlNode.TAG_P, "Landroid/graphics/Paint;", "paint", "Landroid/graphics/RectF;", CampaignEx.JSON_KEY_AD_Q, "Landroid/graphics/RectF;", "rectF", "Lkotlin/random/Random;", CampaignEx.JSON_KEY_AD_R, "Lkotlin/random/Random;", "random", "", "s", "Z", "isAnimating", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "t", "Landroid/view/Choreographer;", "choreographer", "com/mathsolvenow/panda/ui/view/WaveformView$frameCallback$1", "u", "Lcom/mathsolvenow/panda/ui/view/WaveformView$frameCallback$1;", "frameCallback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WaveformView extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int barCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float density;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float barWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float barSpacing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float barCornerRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final float minBarHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final float maxBarHeight;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int windowSize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final float[] recentDecibels;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int recentIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int recentCount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float dynamicMax;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public float prevNormalized;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public float currentDecibel;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final float[] heights;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final RectF rectF;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Random random;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean isAnimating;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Choreographer choreographer;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final WaveformView$frameCallback$1 frameCallback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WaveformView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        float[] fArr = this.recentDecibels;
        int i = this.recentIndex;
        int i2 = this.windowSize;
        fArr[i % i2] = this.currentDecibel;
        this.recentIndex = i + 1;
        int i3 = this.recentCount;
        if (i3 < i2) {
            this.recentCount = i3 + 1;
        }
        int i4 = this.recentCount;
        float f = 0.001f;
        for (int i5 = 0; i5 < i4; i5++) {
            float f2 = this.recentDecibels[i5];
            if (f2 > f) {
                f = f2;
            }
        }
        float fCoerceIn = RangesKt.coerceIn(RangesKt.coerceAtLeast(this.dynamicMax * 0.95f, f), 0.01f, 1.0f);
        this.dynamicMax = fCoerceIn;
        float fCoerceIn2 = (this.prevNormalized * 0.85f) + (RangesKt.coerceIn((float) Math.sqrt(this.currentDecibel / fCoerceIn), 0.0f, 1.0f) * 0.15f);
        this.prevNormalized = fCoerceIn2;
        float f3 = (this.barCount - 1) / 2.0f;
        float f4 = this.density;
        float f5 = (fCoerceIn2 * 24.0f * f4) + (f4 * 6.0f);
        double dNanoTime = System.nanoTime() / 1.0E9d;
        int i6 = this.barCount;
        for (int i7 = 0; i7 < i6; i7++) {
            float fCoerceIn3 = RangesKt.coerceIn((float) Math.pow(1.0f - (Math.abs(i7 - f3) / f3), 0.5d), 0.15f, 1.0f);
            float fSin = (float) (Math.sin((((double) i7) + dNanoTime) * 1.5d) * ((double) 4.0f) * ((double) this.density));
            float fNextFloat = this.random.nextFloat() * 2.0f;
            float f6 = this.density;
            this.heights[i7] = RangesKt.coerceIn((fCoerceIn3 * f5) + fSin + ((fNextFloat * f6) - (f6 * 1.0f)), this.minBarHeight, this.maxBarHeight);
        }
    }

    public final void handleVolume(int newVolume) {
        if (this.isAnimating) {
            this.currentDecibel = RangesKt.coerceIn(newVolume / 100.0f, 0.0f, 1.0f);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.barCount;
        float measuredWidth = (getMeasuredWidth() - ((i * this.barWidth) + ((i - 1) * this.barSpacing))) / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        int i2 = this.barCount;
        for (int i3 = 0; i3 < i2; i3++) {
            float f = this.barWidth;
            float f2 = (i3 * (this.barSpacing + f)) + measuredWidth;
            float f3 = this.heights[i3];
            float f4 = measuredHeight - (f3 / 2.0f);
            this.rectF.set(f2, f4, f + f2, f3 + f4);
            RectF rectF = this.rectF;
            float f5 = this.barCornerRadius;
            canvas.drawRoundRect(rectF, f5, f5, this.paint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        float paddingStart = getPaddingStart() + getPaddingEnd();
        int i = this.barCount;
        int i2 = (int) (paddingStart + (i * this.barWidth) + ((i - 1) * this.barSpacing));
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(i2, size);
        } else if (mode != 1073741824) {
            size = i2;
        }
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int paddingTop = ((int) this.maxBarHeight) + getPaddingTop() + getPaddingBottom();
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingTop, size2);
        } else if (mode2 != 1073741824) {
            size2 = paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    public final void startAnimation() {
        if (this.isAnimating) {
            return;
        }
        this.isAnimating = true;
        ArraysKt.fill$default(this.recentDecibels, 0.001f, 0, 0, 6, (Object) null);
        this.recentIndex = 0;
        this.recentCount = 0;
        this.dynamicMax = 0.01f;
        this.prevNormalized = 0.0f;
        this.currentDecibel = 0.01f;
        ArraysKt.fill$default(this.heights, this.density * 6.0f, 0, 0, 6, (Object) null);
        this.choreographer.postFrameCallback(this.frameCallback);
    }

    public final void stopAnimation() {
        this.isAnimating = false;
        this.choreographer.removeFrameCallback(this.frameCallback);
        invalidate();
    }

    public final void update(float decibel) {
        if (this.isAnimating) {
            this.currentDecibel = RangesKt.coerceIn(decibel, 0.0f, 1.0f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WaveformView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ WaveformView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.mathsolvenow.panda.ui.view.WaveformView$frameCallback$1] */
    @JvmOverloads
    public WaveformView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.barCount = 32;
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        this.barWidth = f * 4.0f;
        this.barSpacing = f * 4.0f;
        this.barCornerRadius = 2.0f * f;
        this.minBarHeight = 4.0f * f;
        this.maxBarHeight = f * 36.0f;
        this.windowSize = 20;
        float[] fArr = new float[20];
        for (int i2 = 0; i2 < 20; i2++) {
            fArr[i2] = 0.001f;
        }
        this.recentDecibels = fArr;
        this.dynamicMax = 0.01f;
        this.currentDecibel = 0.01f;
        int i3 = this.barCount;
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr2[i4] = this.density * 6.0f;
        }
        this.heights = fArr2;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#007AFF"));
        paint.setStyle(Paint.Style.FILL);
        this.paint = paint;
        this.rectF = new RectF();
        this.random = RandomKt.Random(System.currentTimeMillis());
        this.choreographer = Choreographer.getInstance();
        this.frameCallback = new Choreographer.FrameCallback() { // from class: com.mathsolvenow.panda.ui.view.WaveformView$frameCallback$1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long frameTimeNanos) {
                if (this.a.isAnimating) {
                    this.a.a();
                    this.a.invalidate();
                    this.a.choreographer.postFrameCallback(this);
                }
            }
        };
    }
}
