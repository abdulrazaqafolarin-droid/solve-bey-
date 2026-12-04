package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.mathsolvenow.libbase.ext.util.CommonExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewVipPriceContrastBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PriceContrastView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001NB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001a¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0004\b&\u0010\u001dJ\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010(J\u001f\u0010/\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010(J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u000bJ\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\u000bJ\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010DR\u0016\u0010G\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010DR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010IR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010IR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010I¨\u0006O"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/PriceContrastView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getLeftAreaAvailableWidth", "()I", "getRightAreaAvailableWidth", "", BidResponsed.KEY_PRICE, "", "setLeftPrice", "(Ljava/lang/String;)V", "setRightPrice", "", "logoResIds", "setLeftLogos", "(Ljava/util/List;)V", "logoResId", "setRightLogo", "(I)V", "", "angle", "setDiagonalAngle", "(F)V", "fillColor", "strokeColor", "setLeftColors", "(II)V", "setRightColors", "radiusDp", "setCornerRadius", "widthDp", "setStrokeWidth", "checkLayout", "()V", "Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;", "listener", "setOnLayoutOrientationChangedListener", "(Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;)V", CampaignEx.JSON_KEY_AD_K, "dp", "g", "(Landroid/content/Context;F)F", "Landroid/widget/TextView;", "textView", "j", "(Landroid/widget/TextView;)I", "e", "h", "i", "", "useVerticalLayout", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "Lcom/mathsolvenow/panda/databinding/ViewVipPriceContrastBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewVipPriceContrastBinding;", "binding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;", "layoutOrientationListener", "c", "F", "cornerRadiusPx", "strokeWidthPx", "diagonalAngle", "f", "I", "leftColor", "rightColor", "leftStrokeColor", "rightStrokeColor", "DiagonalCapsuleDrawable", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPriceContrastView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PriceContrastView.kt\ncom/mathsolvenow/panda/ui/view/PriceContrastView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,579:1\n254#2:580\n1878#3,3:581\n*S KotlinDebug\n*F\n+ 1 PriceContrastView.kt\ncom/mathsolvenow/panda/ui/view/PriceContrastView\n*L\n362#1:580\n497#1:581,3\n*E\n"})
public final class PriceContrastView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewVipPriceContrastBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public OnLayoutOrientationChangedListener layoutOrientationListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float cornerRadiusPx;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float strokeWidthPx;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float diagonalAngle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int leftColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int rightColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int leftStrokeColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int rightStrokeColor;

    /* JADX INFO: compiled from: PriceContrastView.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010!J'\u0010#\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00104\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/PriceContrastView$DiagonalCapsuleDrawable;", "Landroid/graphics/drawable/Drawable;", "", "leftColor", "rightColor", "leftStrokeColor", "rightStrokeColor", "", "cornerRadius", "strokeWidth", "diagonalAngle", "<init>", "(IIIIFFF)V", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "width", "height", "topX", "bottomX", "Landroid/graphics/Path;", "a", "(FFFF)Landroid/graphics/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "(Landroid/graphics/Canvas;FF)V", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "F", "f", "g", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "leftFillPaint", "i", "rightFillPaint", "j", "leftStrokePaint", CampaignEx.JSON_KEY_AD_K, "rightStrokePaint", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DiagonalCapsuleDrawable extends Drawable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int leftColor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int rightColor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int leftStrokeColor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int rightStrokeColor;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final float cornerRadius;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final float strokeWidth;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final float diagonalAngle;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final Paint leftFillPaint;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Paint rightFillPaint;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Paint leftStrokePaint;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Paint rightStrokePaint;

        public DiagonalCapsuleDrawable(int i, int i2, int i3, int i4, float f, float f2, float f3) {
            this.leftColor = i;
            this.rightColor = i2;
            this.leftStrokeColor = i3;
            this.rightStrokeColor = i4;
            this.cornerRadius = f;
            this.strokeWidth = f2;
            this.diagonalAngle = f3;
            Paint paint = new Paint(1);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            paint.setColor(i);
            this.leftFillPaint = paint;
            Paint paint2 = new Paint(1);
            paint2.setStyle(style);
            paint2.setColor(i2);
            this.rightFillPaint = paint2;
            Paint paint3 = new Paint(1);
            Paint.Style style2 = Paint.Style.STROKE;
            paint3.setStyle(style2);
            paint3.setStrokeWidth(paint3.getStrokeWidth());
            paint3.setColor(i3);
            Paint.Join join = Paint.Join.ROUND;
            paint3.setStrokeJoin(join);
            Paint.Cap cap = Paint.Cap.ROUND;
            paint3.setStrokeCap(cap);
            this.leftStrokePaint = paint3;
            Paint paint4 = new Paint(1);
            paint4.setStyle(style2);
            paint4.setStrokeWidth(paint4.getStrokeWidth());
            paint4.setColor(i4);
            paint4.setStrokeJoin(join);
            paint4.setStrokeCap(cap);
            this.rightStrokePaint = paint4;
        }

        public final Path a(float width, float height, float topX, float bottomX) {
            Path path = new Path();
            float f = this.cornerRadius;
            path.addRoundRect(0.0f, 0.0f, width, height, f, f, Path.Direction.CW);
            Path path2 = new Path();
            path2.moveTo(topX, 0.0f);
            path2.lineTo(bottomX, height);
            path2.lineTo(0.0f, height);
            path2.lineTo(0.0f, 0.0f);
            path2.close();
            path.op(path2, Path.Op.INTERSECT);
            return path;
        }

        public final Path b(float width, float height, float topX, float bottomX) {
            Path path = new Path();
            float f = this.cornerRadius;
            path.addRoundRect(0.0f, 0.0f, width, height, f, f, Path.Direction.CW);
            Path path2 = new Path();
            path2.moveTo(topX, 0.0f);
            path2.lineTo(width, 0.0f);
            path2.lineTo(width, height);
            path2.lineTo(bottomX, height);
            path2.lineTo(topX, 0.0f);
            path2.close();
            path.op(path2, Path.Op.INTERSECT);
            return path;
        }

        public final void c(Canvas canvas, float width, float height) {
            float f = width / 2.0f;
            float fTan = (((float) Math.tan(Math.toRadians(this.diagonalAngle))) * height) / 2.0f;
            float f2 = f + fTan;
            float f3 = f - fTan;
            float f4 = this.cornerRadius;
            float fCoerceIn = RangesKt.coerceIn(f2, f4, width - f4);
            float f5 = this.cornerRadius;
            float fCoerceIn2 = RangesKt.coerceIn(f3, f5, width - f5);
            Paint paint = new Paint(1);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(paint.getStrokeWidth());
            paint.setColor(this.leftStrokeColor);
            Paint.Join join = Paint.Join.ROUND;
            paint.setStrokeJoin(join);
            Paint.Cap cap = Paint.Cap.ROUND;
            paint.setStrokeCap(cap);
            Paint paint2 = new Paint(1);
            paint2.setStyle(style);
            paint2.setStrokeWidth(paint2.getStrokeWidth());
            paint2.setColor(this.rightStrokeColor);
            paint2.setStrokeJoin(join);
            paint2.setStrokeCap(cap);
            Path path = new Path();
            float f6 = this.cornerRadius;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(0.0f, 0.0f, width, height, f6, f6, direction);
            Path path2 = new Path();
            path2.moveTo(fCoerceIn, 0.0f);
            path2.lineTo(fCoerceIn2, height);
            path2.lineTo(0.0f, height);
            path2.lineTo(0.0f, 0.0f);
            path2.close();
            Path.Op op = Path.Op.INTERSECT;
            path.op(path2, op);
            Path path3 = new Path();
            float f7 = this.cornerRadius;
            path3.addRoundRect(0.0f, 0.0f, width, height, f7, f7, direction);
            Path path4 = new Path();
            path4.moveTo(fCoerceIn, 0.0f);
            path4.lineTo(width, 0.0f);
            path4.lineTo(width, height);
            path4.lineTo(fCoerceIn2, height);
            path4.lineTo(fCoerceIn, 0.0f);
            path4.close();
            path3.op(path4, op);
            canvas.drawPath(path, paint);
            canvas.drawPath(path3, paint2);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NotNull Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float fWidth = getBounds().width();
            float fHeight = getBounds().height();
            if (fWidth <= 0.0f || fHeight <= 0.0f) {
                return;
            }
            float f = fWidth / 2.0f;
            float fTan = (((float) Math.tan(Math.toRadians(this.diagonalAngle))) * fHeight) / 2.0f;
            float f2 = f + fTan;
            float f3 = f - fTan;
            float f4 = this.cornerRadius;
            float fCoerceIn = RangesKt.coerceIn(f2, f4, fWidth - f4);
            float f5 = this.cornerRadius;
            float fCoerceIn2 = RangesKt.coerceIn(f3, f5, fWidth - f5);
            canvas.drawPath(a(fWidth, fHeight, fCoerceIn, fCoerceIn2), this.leftFillPaint);
            canvas.drawPath(b(fWidth, fHeight, fCoerceIn, fCoerceIn2), this.rightFillPaint);
            c(canvas, fWidth, fHeight);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
            this.leftFillPaint.setAlpha(alpha);
            this.rightFillPaint.setAlpha(alpha);
            this.leftStrokePaint.setAlpha(alpha);
            this.rightStrokePaint.setAlpha(alpha);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            this.leftFillPaint.setColorFilter(colorFilter);
            this.rightFillPaint.setColorFilter(colorFilter);
            this.leftStrokePaint.setColorFilter(colorFilter);
            this.rightStrokePaint.setColorFilter(colorFilter);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceContrastView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void f(PriceContrastView priceContrastView) {
        priceContrastView.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getLeftAreaAvailableWidth() {
        Number numberValueOf;
        if (this.binding.leftArea.getMeasuredWidth() > 0) {
            numberValueOf = Integer.valueOf(this.binding.leftArea.getMeasuredWidth());
        } else {
            float width = getWidth();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            numberValueOf = Float.valueOf((width - g(context, 30.0f)) / 2);
        }
        return RangesKt.coerceAtLeast(numberValueOf.intValue() - (this.binding.leftArea.getPaddingLeft() + this.binding.leftArea.getPaddingRight()), 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getRightAreaAvailableWidth() {
        Number numberValueOf;
        if (this.binding.rightArea.getMeasuredWidth() > 0) {
            numberValueOf = Integer.valueOf(this.binding.rightArea.getMeasuredWidth());
        } else {
            float width = getWidth();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            numberValueOf = Float.valueOf((width - g(context, 30.0f)) / 2);
        }
        return RangesKt.coerceAtLeast(numberValueOf.intValue() - (this.binding.rightArea.getPaddingLeft() + this.binding.rightArea.getPaddingRight()), 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkLayout() {
        post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.q1
            @Override // java.lang.Runnable
            public final void run() {
                PriceContrastView.f(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(boolean useVerticalLayout) {
        if (useVerticalLayout) {
            this.binding.leftArea.setOrientation(1);
            this.binding.rightArea.setOrientation(1);
            this.binding.leftArea.setGravity(8388611);
            this.binding.rightAreaParent.setGravity(8388613);
            AppCompatTextView appCompatTextView = this.binding.rightPrice;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appCompatTextView.setMinWidth((int) g(context, 100.0f));
            LinearLayout linearLayout = this.binding.leftLogos;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.bottomMargin = (int) g(context2, 4.0f);
            linearLayout.setLayoutParams(layoutParams);
            AppCompatImageView appCompatImageView = this.binding.rightLogoLayout;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.logo_size), getResources().getDimensionPixelSize(R.dimen.logo_size));
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams2.bottomMargin = (int) g(context3, 4.0f);
            appCompatImageView.setLayoutParams(layoutParams2);
        } else {
            this.binding.leftArea.setOrientation(0);
            this.binding.rightArea.setOrientation(0);
            this.binding.leftArea.setGravity(16);
            this.binding.rightArea.setGravity(16);
            LinearLayout linearLayout2 = this.binding.leftLogos;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.bottomMargin = 0;
            linearLayout2.setLayoutParams(layoutParams3);
            AppCompatImageView appCompatImageView2 = this.binding.rightLogoLayout;
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.logo_size), getResources().getDimensionPixelSize(R.dimen.logo_size));
            layoutParams4.bottomMargin = 0;
            appCompatImageView2.setLayoutParams(layoutParams4);
        }
        requestLayout();
        OnLayoutOrientationChangedListener onLayoutOrientationChangedListener = this.layoutOrientationListener;
        if (onLayoutOrientationChangedListener != null) {
            onLayoutOrientationChangedListener.onLayoutOrientationChanged(useVerticalLayout);
        }
    }

    public final void e() {
        d(h() > getLeftAreaAvailableWidth() || i() > getRightAreaAvailableWidth());
    }

    public final float g(Context context, float dp) {
        return dp * context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int h() {
        this.binding.leftLogos.measure(0, 0);
        int measuredWidth = this.binding.leftLogos.getMeasuredWidth();
        AppCompatTextView appCompatTextView = this.binding.leftPrice;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "leftPrice");
        return measuredWidth + j(appCompatTextView) + CommonExtKt.dp2px((View) this, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int i() {
        AppCompatImageView appCompatImageView = this.binding.rightLogoLayout;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "rightLogoLayout");
        int iG = 0;
        if (appCompatImageView.getVisibility() == 0) {
            this.binding.rightLogoLayout.measure(0, 0);
            int measuredWidth = this.binding.rightLogoLayout.getMeasuredWidth();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iG = ((int) g(context, 8.0f)) + measuredWidth;
        }
        AppCompatTextView appCompatTextView = this.binding.rightPrice;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "rightPrice");
        return iG + j(appCompatTextView) + CommonExtKt.dp2px((View) this, 8);
    }

    public final int j(TextView textView) {
        String string;
        CharSequence text = textView.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            return 0;
        }
        Paint paint = new Paint();
        paint.setTextSize(textView.getTextSize());
        paint.setTypeface(textView.getTypeface());
        paint.setAntiAlias(true);
        return (int) (paint.measureText(string) + textView.getPaddingLeft() + textView.getPaddingRight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        setBackground(new DiagonalCapsuleDrawable(this.leftColor, this.rightColor, this.leftStrokeColor, this.rightStrokeColor, this.cornerRadiusPx, this.strokeWidthPx, this.diagonalAngle));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCornerRadius(float radiusDp) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.cornerRadiusPx = g(context, radiusDp);
        k();
    }

    public final void setDiagonalAngle(float angle) {
        this.diagonalAngle = angle;
        k();
    }

    public final void setLeftColors(int fillColor, int strokeColor) {
        this.leftColor = fillColor;
        this.leftStrokeColor = strokeColor;
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLeftLogos(@NotNull List<Integer> logoResIds) {
        Intrinsics.checkNotNullParameter(logoResIds, "logoResIds");
        this.binding.leftLogos.removeAllViews();
        int i = 0;
        for (Object obj : logoResIds) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            View appCompatImageView = new AppCompatImageView(getContext());
            appCompatImageView.setImageResource(iIntValue);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.logo_size), getResources().getDimensionPixelSize(R.dimen.logo_size));
            if (i > 0) {
                layoutParams.setMarginStart(-getResources().getDimensionPixelSize(R.dimen.logo_margin));
            }
            appCompatImageView.setLayoutParams(layoutParams);
            this.binding.leftLogos.addView(appCompatImageView);
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLeftPrice(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, BidResponsed.KEY_PRICE);
        this.binding.leftPrice.setText(price);
        post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.o1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        });
    }

    public final void setOnLayoutOrientationChangedListener(@NotNull OnLayoutOrientationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.layoutOrientationListener = listener;
    }

    public final void setRightColors(int fillColor, int strokeColor) {
        this.rightColor = fillColor;
        this.rightStrokeColor = strokeColor;
        k();
    }

    public final void setRightLogo(int logoResId) {
        this.binding.rightLogoLayout.setImageResource(logoResId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRightPrice(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, BidResponsed.KEY_PRICE);
        this.binding.rightPrice.setText(price);
        post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.p1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setStrokeWidth(float widthDp) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.strokeWidthPx = g(context, widthDp);
        k();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceContrastView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PriceContrastView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PriceContrastView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewVipPriceContrastBinding viewVipPriceContrastBindingInflate = ViewVipPriceContrastBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVipPriceContrastBindingInflate, "inflate(...)");
        this.binding = viewVipPriceContrastBindingInflate;
        this.cornerRadiusPx = g(context, 30.0f);
        this.strokeWidthPx = g(context, 2.0f);
        this.diagonalAngle = 15.0f;
        this.leftColor = ContextCompat.getColor(context, R.color.color_price_contrast_left);
        this.rightColor = ContextCompat.getColor(context, R.color.color_price_contrast_right);
        this.leftStrokeColor = ContextCompat.getColor(context, R.color.color_price_contrast_left_stroke);
        this.rightStrokeColor = ContextCompat.getColor(context, R.color.color_price_contrast_right_stroke);
        k();
    }
}
