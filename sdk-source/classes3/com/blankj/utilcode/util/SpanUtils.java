package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MaskFilterSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.text.style.UpdateAppearance;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class SpanUtils {
    public static final int ALIGN_BASELINE = 1;
    public static final int ALIGN_BOTTOM = 0;
    public static final int ALIGN_CENTER = 2;
    public static final int ALIGN_TOP = 3;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f36a0 = System.getProperty("line.separator");
    public Typeface A;
    public Layout.Alignment B;
    public int C;
    public ClickableSpan D;
    public String E;
    public float F;
    public BlurMaskFilter.Blur G;
    public Shader H;
    public float I;
    public float J;
    public float K;
    public int L;
    public Object[] M;
    public Bitmap N;
    public Drawable O;
    public Uri P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public SerializableSpannableStringBuilder U;
    public boolean V;
    public int W;
    public final int X;
    public final int Y;
    public final int Z;
    public TextView a;
    public CharSequence b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f39n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f40o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f41p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f42q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f43r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f44s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f45t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f46u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f47v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f48w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f49x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f50y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f51z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Align {
    }

    public static class CustomBulletSpan implements LeadingMarginSpan {
        public final int a;
        public final int b;
        public final int c;
        public Path d;

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z2, Layout layout) {
            if (((Spanned) charSequence).getSpanStart(this) == i6) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setColor(this.a);
                paint.setStyle(Paint.Style.FILL);
                if (canvas.isHardwareAccelerated()) {
                    if (this.d == null) {
                        Path path = new Path();
                        this.d = path;
                        path.addCircle(0.0f, 0.0f, this.b, Path.Direction.CW);
                    }
                    canvas.save();
                    canvas.translate(i + (i2 * this.b), (i3 + i5) / 2.0f);
                    canvas.drawPath(this.d, paint);
                    canvas.restore();
                } else {
                    int i8 = this.b;
                    canvas.drawCircle(i + (i2 * i8), (i3 + i5) / 2.0f, i8, paint);
                }
                paint.setColor(color);
                paint.setStyle(style);
            }
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z2) {
            return (this.b * 2) + this.c;
        }

        public CustomBulletSpan(int i, int i2, int i3) {
            this.d = null;
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static abstract class CustomDynamicDrawableSpan extends ReplacementSpan {
        public final int a;
        public WeakReference<Drawable> b;

        public final Drawable a() {
            WeakReference<Drawable> weakReference = this.b;
            Drawable drawable = weakReference != null ? weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable drawableB = b();
            this.b = new WeakReference<>(drawableB);
            return drawableB;
        }

        public abstract Drawable b();

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            int iHeight;
            float fHeight;
            Drawable drawableA = a();
            Rect bounds = drawableA.getBounds();
            canvas.save();
            if (bounds.height() < i5 - i3) {
                int i6 = this.a;
                if (i6 == 3) {
                    fHeight = i3;
                } else {
                    if (i6 == 2) {
                        iHeight = ((i5 + i3) - bounds.height()) / 2;
                    } else if (i6 == 1) {
                        fHeight = i4 - bounds.height();
                    } else {
                        iHeight = i5 - bounds.height();
                    }
                    fHeight = iHeight;
                }
                canvas.translate(f, fHeight);
            } else {
                canvas.translate(f, i3);
            }
            drawableA.draw(canvas);
            canvas.restore();
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            int i3;
            Rect bounds = a().getBounds();
            if (fontMetricsInt != null && (i3 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                int i4 = this.a;
                if (i4 == 3) {
                    fontMetricsInt.top = fontMetricsInt.top;
                    fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                } else if (i4 == 2) {
                    int i5 = i3 / 4;
                    fontMetricsInt.top = ((-bounds.height()) / 2) - i5;
                    fontMetricsInt.bottom = (bounds.height() / 2) - i5;
                } else {
                    int i6 = -bounds.height();
                    int i7 = fontMetricsInt.bottom;
                    fontMetricsInt.top = i6 + i7;
                    fontMetricsInt.bottom = i7;
                }
                fontMetricsInt.ascent = fontMetricsInt.top;
                fontMetricsInt.descent = fontMetricsInt.bottom;
            }
            return bounds.right;
        }

        public CustomDynamicDrawableSpan() {
            this.a = 0;
        }

        public CustomDynamicDrawableSpan(int i) {
            this.a = i;
        }
    }

    public static class CustomLineHeightSpan implements LineHeightSpan {
        public static Paint.FontMetricsInt c;
        public final int a;
        public final int b;

        public CustomLineHeightSpan(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            Paint.FontMetricsInt fontMetricsInt2 = c;
            if (fontMetricsInt2 == null) {
                Paint.FontMetricsInt fontMetricsInt3 = new Paint.FontMetricsInt();
                c = fontMetricsInt3;
                fontMetricsInt3.top = fontMetricsInt.top;
                fontMetricsInt3.ascent = fontMetricsInt.ascent;
                fontMetricsInt3.descent = fontMetricsInt.descent;
                fontMetricsInt3.bottom = fontMetricsInt.bottom;
                fontMetricsInt3.leading = fontMetricsInt.leading;
            } else {
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.ascent = fontMetricsInt2.ascent;
                fontMetricsInt.descent = fontMetricsInt2.descent;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
                fontMetricsInt.leading = fontMetricsInt2.leading;
            }
            int i5 = this.a;
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i5 - (((i4 + i6) - i7) - i3);
            if (i8 > 0) {
                int i9 = this.b;
                if (i9 == 3) {
                    fontMetricsInt.descent = i6 + i8;
                } else if (i9 == 2) {
                    int i10 = i8 / 2;
                    fontMetricsInt.descent = i6 + i10;
                    fontMetricsInt.ascent = i7 - i10;
                } else {
                    fontMetricsInt.ascent = i7 - i8;
                }
            }
            int i11 = fontMetricsInt.bottom;
            int i12 = fontMetricsInt.top;
            int i13 = i5 - (((i4 + i11) - i12) - i3);
            if (i13 > 0) {
                int i14 = this.b;
                if (i14 == 3) {
                    fontMetricsInt.bottom = i11 + i13;
                } else if (i14 == 2) {
                    int i15 = i13 / 2;
                    fontMetricsInt.bottom = i11 + i15;
                    fontMetricsInt.top = i12 - i15;
                } else {
                    fontMetricsInt.top = i12 - i13;
                }
            }
            if (i2 == ((Spanned) charSequence).getSpanEnd(this)) {
                c = null;
            }
        }
    }

    public static class CustomQuoteSpan implements LeadingMarginSpan {
        public final int a;
        public final int b;
        public final int c;

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z2, Layout layout) {
            Paint.Style style = paint.getStyle();
            int color = paint.getColor();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.a);
            canvas.drawRect(i, i3, i + (this.b * i2), i5, paint);
            paint.setStyle(style);
            paint.setColor(color);
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z2) {
            return this.b + this.c;
        }

        public CustomQuoteSpan(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    @SuppressLint({"ParcelCreator"})
    public static class CustomTypefaceSpan extends TypefaceSpan {
        private final Typeface newType;

        public final void b(Paint paint, Typeface typeface) {
            Typeface typeface2 = paint.getTypeface();
            int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
            if ((style & 1) != 0) {
                paint.setFakeBoldText(true);
            }
            if ((style & 2) != 0) {
                paint.setTextSkewX(-0.25f);
            }
            paint.getShader();
            paint.setTypeface(typeface);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            b(textPaint, this.newType);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            b(textPaint, this.newType);
        }

        public CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.newType = typeface;
        }
    }

    public static class SerializableSpannableStringBuilder extends SpannableStringBuilder implements Serializable {
        private static final long serialVersionUID = 4909567650765875771L;

        private SerializableSpannableStringBuilder() {
        }
    }

    public static class ShaderSpan extends CharacterStyle implements UpdateAppearance {
        public Shader a;

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.a);
        }

        public ShaderSpan(Shader shader) {
            this.a = shader;
        }
    }

    public static class ShadowSpan extends CharacterStyle implements UpdateAppearance {
        public float a;
        public float b;
        public float c;
        public int d;

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShadowLayer(this.a, this.b, this.c, this.d);
        }

        public ShadowSpan(float f, float f2, float f3, int i) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = i;
        }
    }

    public static class SpaceSpan extends ReplacementSpan {
        public final int a;
        public final Paint b;

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            canvas.drawRect(f, i3, f + this.a, i5, this.b);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            return this.a;
        }

        public SpaceSpan(int i, int i2) {
            Paint paint = new Paint();
            this.b = paint;
            this.a = i;
            paint.setColor(i2);
            paint.setStyle(Paint.Style.FILL);
        }
    }

    public static class VerticalAlignSpan extends ReplacementSpan {
        public final int a;

        public VerticalAlignSpan(int i) {
            this.a = i;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            canvas.drawText(charSequenceSubSequence.toString(), f, i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)), paint);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            return (int) paint.measureText(charSequence.subSequence(i, i2).toString());
        }
    }

    public SpanUtils(TextView textView) {
        this();
        this.a = textView;
    }

    public static SpanUtils with(TextView textView) {
        return new SpanUtils(textView);
    }

    public final void a(int i) {
        b();
        this.W = i;
    }

    public SpanUtils append(@NonNull CharSequence charSequence) {
        a(0);
        this.b = charSequence;
        return this;
    }

    public SpanUtils appendImage(@NonNull Bitmap bitmap) {
        return appendImage(bitmap, 0);
    }

    public SpanUtils appendLine() {
        a(0);
        this.b = f36a0;
        return this;
    }

    public SpanUtils appendSpace(@IntRange(from = 0) int i) {
        return appendSpace(i, 0);
    }

    public final void b() {
        if (this.V) {
            return;
        }
        int i = this.W;
        if (i == 0) {
            e();
        } else if (i == 1) {
            f();
        } else if (i == 2) {
            g();
        }
        c();
    }

    public final void c() {
        this.c = 33;
        this.d = -16777217;
        this.e = -16777217;
        this.f = -1;
        this.h = -16777217;
        this.k = -1;
        this.f38m = -16777217;
        this.f41p = -1;
        this.f42q = -1.0f;
        this.f43r = -1.0f;
        this.f44s = false;
        this.f45t = false;
        this.f46u = false;
        this.f47v = false;
        this.f48w = false;
        this.f49x = false;
        this.f50y = false;
        this.f51z = null;
        this.A = null;
        this.B = null;
        this.C = -1;
        this.D = null;
        this.E = null;
        this.F = -1.0f;
        this.H = null;
        this.I = -1.0f;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = -1;
        this.S = -1;
    }

    public SpannableStringBuilder create() {
        b();
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(this.U);
        }
        this.V = true;
        return this.U;
    }

    public final void d() {
        TextView textView = this.a;
        if (textView == null || textView.getMovementMethod() != null) {
            return;
        }
        this.a.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void e() {
        if (this.b.length() == 0) {
            return;
        }
        int length = this.U.length();
        if (length == 0 && this.f != -1) {
            this.U.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
            length = 2;
        }
        this.U.append(this.b);
        int length2 = this.U.length();
        if (this.C != -1) {
            this.U.setSpan(new VerticalAlignSpan(this.C), length, length2, this.c);
        }
        if (this.d != -16777217) {
            this.U.setSpan(new ForegroundColorSpan(this.d), length, length2, this.c);
        }
        if (this.e != -16777217) {
            this.U.setSpan(new BackgroundColorSpan(this.e), length, length2, this.c);
        }
        if (this.k != -1) {
            this.U.setSpan(new LeadingMarginSpan.Standard(this.k, this.f37l), length, length2, this.c);
        }
        int i = this.h;
        if (i != -16777217) {
            this.U.setSpan(new CustomQuoteSpan(i, this.i, this.j), length, length2, this.c);
        }
        int i2 = this.f38m;
        if (i2 != -16777217) {
            this.U.setSpan(new CustomBulletSpan(i2, this.f39n, this.f40o), length, length2, this.c);
        }
        if (this.f41p != -1) {
            this.U.setSpan(new AbsoluteSizeSpan(this.f41p, false), length, length2, this.c);
        }
        if (this.f42q != -1.0f) {
            this.U.setSpan(new RelativeSizeSpan(this.f42q), length, length2, this.c);
        }
        if (this.f43r != -1.0f) {
            this.U.setSpan(new ScaleXSpan(this.f43r), length, length2, this.c);
        }
        int i3 = this.f;
        if (i3 != -1) {
            this.U.setSpan(new CustomLineHeightSpan(i3, this.g), length, length2, this.c);
        }
        if (this.f44s) {
            this.U.setSpan(new StrikethroughSpan(), length, length2, this.c);
        }
        if (this.f45t) {
            this.U.setSpan(new UnderlineSpan(), length, length2, this.c);
        }
        if (this.f46u) {
            this.U.setSpan(new SuperscriptSpan(), length, length2, this.c);
        }
        if (this.f47v) {
            this.U.setSpan(new SubscriptSpan(), length, length2, this.c);
        }
        if (this.f48w) {
            this.U.setSpan(new StyleSpan(1), length, length2, this.c);
        }
        if (this.f49x) {
            this.U.setSpan(new StyleSpan(2), length, length2, this.c);
        }
        if (this.f50y) {
            this.U.setSpan(new StyleSpan(3), length, length2, this.c);
        }
        if (this.f51z != null) {
            this.U.setSpan(new TypefaceSpan(this.f51z), length, length2, this.c);
        }
        if (this.A != null) {
            this.U.setSpan(new CustomTypefaceSpan(this.A), length, length2, this.c);
        }
        if (this.B != null) {
            this.U.setSpan(new AlignmentSpan.Standard(this.B), length, length2, this.c);
        }
        ClickableSpan clickableSpan = this.D;
        if (clickableSpan != null) {
            this.U.setSpan(clickableSpan, length, length2, this.c);
        }
        if (this.E != null) {
            this.U.setSpan(new URLSpan(this.E), length, length2, this.c);
        }
        if (this.F != -1.0f) {
            this.U.setSpan(new MaskFilterSpan(new BlurMaskFilter(this.F, this.G)), length, length2, this.c);
        }
        if (this.H != null) {
            this.U.setSpan(new ShaderSpan(this.H), length, length2, this.c);
        }
        if (this.I != -1.0f) {
            this.U.setSpan(new ShadowSpan(this.I, this.J, this.K, this.L), length, length2, this.c);
        }
        Object[] objArr = this.M;
        if (objArr != null) {
            for (Object obj : objArr) {
                this.U.setSpan(obj, length, length2, this.c);
            }
        }
    }

    public final void f() {
        int length = this.U.length();
        this.b = "<img>";
        e();
        int length2 = this.U.length();
        if (this.N != null) {
            this.U.setSpan(new CustomImageSpan(this.N, this.R), length, length2, this.c);
            return;
        }
        if (this.O != null) {
            this.U.setSpan(new CustomImageSpan(this.O, this.R), length, length2, this.c);
        } else if (this.P != null) {
            this.U.setSpan(new CustomImageSpan(this.P, this.R), length, length2, this.c);
        } else if (this.Q != -1) {
            this.U.setSpan(new CustomImageSpan(this.Q, this.R), length, length2, this.c);
        }
    }

    public final void g() {
        int length = this.U.length();
        this.b = "< >";
        e();
        this.U.setSpan(new SpaceSpan(this.S, this.T), length, this.U.length(), this.c);
    }

    public SpannableStringBuilder get() {
        return this.U;
    }

    public SpanUtils setBackgroundColor(@ColorInt int i) {
        this.e = i;
        return this;
    }

    public SpanUtils setBlur(@FloatRange(from = 0.0d, fromInclusive = false) float f, BlurMaskFilter.Blur blur) {
        this.F = f;
        this.G = blur;
        return this;
    }

    public SpanUtils setBold() {
        this.f48w = true;
        return this;
    }

    public SpanUtils setBoldItalic() {
        this.f50y = true;
        return this;
    }

    public SpanUtils setBullet(@IntRange(from = 0) int i) {
        return setBullet(0, 3, i);
    }

    public SpanUtils setClickSpan(@NonNull ClickableSpan clickableSpan) {
        d();
        this.D = clickableSpan;
        return this;
    }

    public SpanUtils setFlag(int i) {
        this.c = i;
        return this;
    }

    public SpanUtils setFontFamily(@NonNull String str) {
        this.f51z = str;
        return this;
    }

    public SpanUtils setFontProportion(float f) {
        this.f42q = f;
        return this;
    }

    public SpanUtils setFontSize(@IntRange(from = 0) int i) {
        return setFontSize(i, false);
    }

    public SpanUtils setFontXProportion(float f) {
        this.f43r = f;
        return this;
    }

    public SpanUtils setForegroundColor(@ColorInt int i) {
        this.d = i;
        return this;
    }

    public SpanUtils setHorizontalAlign(@NonNull Layout.Alignment alignment) {
        this.B = alignment;
        return this;
    }

    public SpanUtils setItalic() {
        this.f49x = true;
        return this;
    }

    public SpanUtils setLeadingMargin(@IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        this.k = i;
        this.f37l = i2;
        return this;
    }

    public SpanUtils setLineHeight(@IntRange(from = 0) int i) {
        return setLineHeight(i, 2);
    }

    public SpanUtils setQuoteColor(@ColorInt int i) {
        return setQuoteColor(i, 2, 2);
    }

    public SpanUtils setShader(@NonNull Shader shader) {
        this.H = shader;
        return this;
    }

    public SpanUtils setShadow(@FloatRange(from = 0.0d, fromInclusive = false) float f, float f2, float f3, int i) {
        this.I = f;
        this.J = f2;
        this.K = f3;
        this.L = i;
        return this;
    }

    public SpanUtils setSpans(@NonNull Object... objArr) {
        if (objArr.length > 0) {
            this.M = objArr;
        }
        return this;
    }

    public SpanUtils setStrikethrough() {
        this.f44s = true;
        return this;
    }

    public SpanUtils setSubscript() {
        this.f47v = true;
        return this;
    }

    public SpanUtils setSuperscript() {
        this.f46u = true;
        return this;
    }

    public SpanUtils setTypeface(@NonNull Typeface typeface) {
        this.A = typeface;
        return this;
    }

    public SpanUtils setUnderline() {
        this.f45t = true;
        return this;
    }

    public SpanUtils setUrl(@NonNull String str) {
        d();
        this.E = str;
        return this;
    }

    public SpanUtils setVerticalAlign(int i) {
        this.C = i;
        return this;
    }

    public SpanUtils appendImage(@NonNull Bitmap bitmap, int i) {
        a(1);
        this.N = bitmap;
        this.R = i;
        return this;
    }

    public SpanUtils appendSpace(@IntRange(from = 0) int i, @ColorInt int i2) {
        a(2);
        this.S = i;
        this.T = i2;
        return this;
    }

    public SpanUtils setBullet(@ColorInt int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        this.f38m = i;
        this.f39n = i2;
        this.f40o = i3;
        return this;
    }

    public SpanUtils setFontSize(@IntRange(from = 0) int i, boolean z2) {
        if (z2) {
            this.f41p = (int) ((i * Resources.getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
        } else {
            this.f41p = i;
        }
        return this;
    }

    public SpanUtils setLineHeight(@IntRange(from = 0) int i, int i2) {
        this.f = i;
        this.g = i2;
        return this;
    }

    public SpanUtils setQuoteColor(@ColorInt int i, @IntRange(from = 1) int i2, @IntRange(from = 0) int i3) {
        this.h = i;
        this.i = i2;
        this.j = i3;
        return this;
    }

    public SpanUtils() {
        this.X = 0;
        this.Y = 1;
        this.Z = 2;
        this.U = new SerializableSpannableStringBuilder();
        this.b = "";
        this.W = -1;
        c();
    }

    public SpanUtils appendLine(@NonNull CharSequence charSequence) {
        a(0);
        this.b = ((Object) charSequence) + f36a0;
        return this;
    }

    public SpanUtils setClickSpan(@ColorInt final int i, final boolean z2, final View.OnClickListener onClickListener) {
        d();
        this.D = new ClickableSpan() { // from class: com.blankj.utilcode.util.SpanUtils.1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NonNull TextPaint textPaint) {
                textPaint.setColor(i);
                textPaint.setUnderlineText(z2);
            }
        };
        return this;
    }

    public static class CustomImageSpan extends CustomDynamicDrawableSpan {
        public Drawable c;
        public Uri d;
        public int e;

        @Override // com.blankj.utilcode.util.SpanUtils.CustomDynamicDrawableSpan
        public Drawable b() {
            Drawable drawable;
            Drawable drawable2 = this.c;
            if (drawable2 != null) {
                return drawable2;
            }
            BitmapDrawable bitmapDrawable = null;
            if (this.d != null) {
                try {
                    InputStream inputStreamOpenInputStream = Utils.getApp().getContentResolver().openInputStream(this.d);
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(Utils.getApp().getResources(), BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    try {
                        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), bitmapDrawable2.getIntrinsicHeight());
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        return bitmapDrawable2;
                    } catch (Exception e) {
                        e = e;
                        bitmapDrawable = bitmapDrawable2;
                        Log.e("sms", "Failed to loaded content " + this.d, e);
                        return bitmapDrawable;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                try {
                    drawable = ContextCompat.getDrawable(Utils.getApp(), this.e);
                    try {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        return drawable;
                    } catch (Exception unused) {
                        Log.e("sms", "Unable to find resource: " + this.e);
                        return drawable;
                    }
                } catch (Exception unused2) {
                    drawable = null;
                }
            }
        }

        public CustomImageSpan(Bitmap bitmap, int i) {
            super(i);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(Utils.getApp().getResources(), bitmap);
            this.c = bitmapDrawable;
            bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), this.c.getIntrinsicHeight());
        }

        public CustomImageSpan(Drawable drawable, int i) {
            super(i);
            this.c = drawable;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.c.getIntrinsicHeight());
        }

        public CustomImageSpan(Uri uri, int i) {
            super(i);
            this.d = uri;
        }

        public CustomImageSpan(@DrawableRes int i, int i2) {
            super(i2);
            this.e = i;
        }
    }

    public SpanUtils appendImage(@NonNull Drawable drawable) {
        return appendImage(drawable, 0);
    }

    public SpanUtils appendImage(@NonNull Drawable drawable, int i) {
        a(1);
        this.O = drawable;
        this.R = i;
        return this;
    }

    public SpanUtils appendImage(@NonNull Uri uri) {
        return appendImage(uri, 0);
    }

    public SpanUtils appendImage(@NonNull Uri uri, int i) {
        a(1);
        this.P = uri;
        this.R = i;
        return this;
    }

    public SpanUtils appendImage(@DrawableRes int i) {
        return appendImage(i, 0);
    }

    public SpanUtils appendImage(@DrawableRes int i, int i2) {
        a(1);
        this.Q = i;
        this.R = i2;
        return this;
    }
}
