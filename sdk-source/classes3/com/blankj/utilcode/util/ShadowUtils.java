package com.blankj.utilcode.util;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import android.view.View;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.FlexItem;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ShadowUtils {

    public static class Config {
        public static final int i = UtilsBridge.w(8.0f);
        public float a = -1.0f;
        public float b = -1.0f;
        public float c = -1.0f;
        public float d = -1.0f;
        public float e = -1.0f;
        public int f = 1140850688;
        public int g = 1140850688;
        public boolean h = false;

        public Drawable a(Drawable drawable) {
            if (drawable == null) {
                drawable = new ColorDrawable(0);
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = drawable;
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ShadowDrawable(drawable2, d(), e(), b(), this.g, this.h));
            stateListDrawable.addState(StateSet.WILD_CARD, new ShadowDrawable(drawable2, d(), f(), c(), this.f, this.h));
            return stateListDrawable;
        }

        public final float b() {
            if (this.d == -1.0f) {
                this.d = e();
            }
            return this.d;
        }

        public final float c() {
            if (this.e == -1.0f) {
                this.e = f();
            }
            return this.e;
        }

        public final float d() {
            if (this.a < 0.0f) {
                this.a = 0.0f;
            }
            return this.a;
        }

        public final float e() {
            if (this.b == -1.0f) {
                this.b = i;
            }
            return this.b;
        }

        public final float f() {
            if (this.c == -1.0f) {
                this.c = e();
            }
            return this.c;
        }

        public Config setCircle() {
            this.h = true;
            if (this.a == -1.0f) {
                return this;
            }
            throw new IllegalArgumentException("Set circle needn't set radius.");
        }

        public Config setShadowColor(int i2) {
            return setShadowColor(i2, i2);
        }

        public Config setShadowMaxSize(int i2) {
            return setShadowMaxSize(i2, i2);
        }

        public Config setShadowRadius(float f) {
            this.a = f;
            if (this.h) {
                throw new IllegalArgumentException("Set circle needn't set radius.");
            }
            return this;
        }

        public Config setShadowSize(int i2) {
            return setShadowSize(i2, i2);
        }

        public Config setShadowColor(int i2, int i3) {
            this.f = i2;
            this.g = i3;
            return this;
        }

        public Config setShadowMaxSize(int i2, int i3) {
            this.d = i2;
            this.e = i3;
            return this;
        }

        public Config setShadowSize(int i2, int i3) {
            this.b = i2;
            this.c = i3;
            return this;
        }
    }

    public static class DrawableWrapper extends Drawable implements Drawable.Callback {
        public Drawable a;

        public DrawableWrapper(Drawable drawable) {
            setWrappedDrawable(drawable);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            this.a.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable getCurrent() {
            return this.a.getCurrent();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.a.getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.a.getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return this.a.getMinimumHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return this.a.getMinimumWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return this.a.getOpacity();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return this.a.getPadding(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public int[] getState() {
            return this.a.getState();
        }

        @Override // android.graphics.drawable.Drawable
        public Region getTransparentRegion() {
            return this.a.getTransparentRegion();
        }

        public Drawable getWrappedDrawable() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isAutoMirrored() {
            return DrawableCompat.isAutoMirrored(this.a);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return this.a.isStateful();
        }

        @Override // android.graphics.drawable.Drawable
        public void jumpToCurrentState() {
            DrawableCompat.jumpToCurrentState(this.a);
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            this.a.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean onLevelChange(int i) {
            return this.a.setLevel(i);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.a.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAutoMirrored(boolean z2) {
            DrawableCompat.setAutoMirrored(this.a, z2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setChangingConfigurations(int i) {
            this.a.setChangingConfigurations(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.a.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z2) {
            this.a.setDither(z2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z2) {
            this.a.setFilterBitmap(z2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            DrawableCompat.setHotspot(this.a, f, f2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            DrawableCompat.setHotspotBounds(this.a, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            return this.a.setState(iArr);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTint(int i) {
            DrawableCompat.setTint(this.a, i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintList(ColorStateList colorStateList) {
            DrawableCompat.setTintList(this.a, colorStateList);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintMode(PorterDuff.Mode mode) {
            DrawableCompat.setTintMode(this.a, mode);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setVisible(boolean z2, boolean z3) {
            return super.setVisible(z2, z3) || this.a.setVisible(z2, z3);
        }

        public void setWrappedDrawable(Drawable drawable) {
            Drawable drawable2 = this.a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.a = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            unscheduleSelf(runnable);
        }
    }

    public static class ShadowDrawable extends DrawableWrapper {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final double f26u = Math.cos(Math.toRadians(45.0d));
        public float b;
        public float c;
        public float d;
        public float e;
        public Paint f;
        public Paint g;
        public RectF h;
        public float i;
        public Path j;
        public float k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f27l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f28m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f29n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f30o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f31p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f32q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f33r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f34s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f35t;

        public ShadowDrawable(Drawable drawable, float f, float f2, float f3, int i, boolean z2) {
            super(drawable);
            this.b = 1.0f;
            this.c = 1.0f;
            this.d = 1.0f;
            this.e = 1.0f;
            this.f30o = true;
            this.f33r = false;
            this.f31p = i;
            this.f32q = i & FlexItem.MAX_SIZE;
            this.f35t = z2;
            if (z2) {
                this.b = 1.0f;
                this.c = 1.0f;
                this.d = 1.0f;
                this.e = 1.0f;
            }
            Paint paint = new Paint(5);
            this.f = paint;
            paint.setStyle(Paint.Style.FILL);
            this.i = Math.round(f);
            this.h = new RectF();
            Paint paint2 = new Paint(this.f);
            this.g = paint2;
            paint2.setAntiAlias(false);
            f(f2, f3);
        }

        public static float c(float f, float f2, boolean z2) {
            return z2 ? (float) (((double) f) + ((1.0d - f26u) * ((double) f2))) : f;
        }

        public static int g(float f) {
            int iRound = Math.round(f);
            return iRound % 2 == 1 ? iRound - 1 : iRound;
        }

        public final void a(Rect rect) {
            if (this.f35t) {
                this.i = rect.width() / 2;
            }
            float f = this.f27l;
            float f2 = this.b * f;
            this.h.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
            Drawable wrappedDrawable = getWrappedDrawable();
            RectF rectF = this.h;
            wrappedDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            b();
        }

        public final void b() {
            if (!this.f35t) {
                float f = this.i;
                RectF rectF = new RectF(-f, -f, f, f);
                RectF rectF2 = new RectF(rectF);
                float f2 = this.f28m;
                rectF2.inset(-f2, -f2);
                Path path = this.j;
                if (path == null) {
                    this.j = new Path();
                } else {
                    path.reset();
                }
                this.j.setFillType(Path.FillType.EVEN_ODD);
                this.j.moveTo(-this.i, 0.0f);
                this.j.rLineTo(-this.f28m, 0.0f);
                this.j.arcTo(rectF2, 180.0f, 90.0f, false);
                this.j.arcTo(rectF, 270.0f, -90.0f, false);
                this.j.close();
                float f3 = -rectF2.top;
                if (f3 > 0.0f) {
                    this.f.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f31p, this.f32q}, new float[]{0.0f, this.i / f3, 1.0f}, Shader.TileMode.CLAMP));
                }
                this.g.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, this.f31p, this.f32q, Shader.TileMode.CLAMP));
                this.g.setAntiAlias(false);
                return;
            }
            float fWidth = (this.h.width() / 2.0f) - 1.0f;
            float f4 = -fWidth;
            RectF rectF3 = new RectF(f4, f4, fWidth, fWidth);
            RectF rectF4 = new RectF(rectF3);
            float f5 = this.f28m;
            rectF4.inset(-f5, -f5);
            Path path2 = this.j;
            if (path2 == null) {
                this.j = new Path();
            } else {
                path2.reset();
            }
            this.j.setFillType(Path.FillType.EVEN_ODD);
            this.j.moveTo(f4, 0.0f);
            this.j.rLineTo(-this.f28m, 0.0f);
            this.j.arcTo(rectF4, 180.0f, 180.0f, false);
            this.j.arcTo(rectF4, 0.0f, 180.0f, false);
            this.j.arcTo(rectF3, 180.0f, 180.0f, false);
            this.j.arcTo(rectF3, 0.0f, 180.0f, false);
            this.j.close();
            float f6 = -rectF4.top;
            if (f6 > 0.0f) {
                this.f.setShader(new RadialGradient(0.0f, 0.0f, f6, new int[]{0, this.f31p, this.f32q}, new float[]{0.0f, fWidth / f6, 1.0f}, Shader.TileMode.CLAMP));
            }
        }

        public final float d(float f, float f2, boolean z2) {
            return z2 ? (float) (((double) (f * this.b)) + ((1.0d - f26u) * ((double) f2))) : f * this.b;
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f30o) {
                a(getBounds());
                this.f30o = false;
            }
            e(canvas);
            super.draw(canvas);
        }

        public final void e(Canvas canvas) {
            if (this.f35t) {
                int iSave = canvas.save();
                canvas.translate(this.h.centerX(), this.h.centerY());
                canvas.drawPath(this.j, this.f);
                canvas.restoreToCount(iSave);
                return;
            }
            int iSave2 = canvas.save();
            canvas.rotate(this.f34s, this.h.centerX(), this.h.centerY());
            float f = this.i;
            float f2 = (-f) - this.f28m;
            float f3 = f * 2.0f;
            boolean z2 = this.h.width() - f3 > 0.0f;
            boolean z3 = this.h.height() - f3 > 0.0f;
            float f4 = this.f29n;
            float f5 = f4 - (this.c * f4);
            float f6 = f4 - (this.d * f4);
            float f7 = f4 - (this.e * f4);
            float f8 = f == 0.0f ? 1.0f : f / (f6 + f);
            float f9 = f == 0.0f ? 1.0f : f / (f5 + f);
            float f10 = f == 0.0f ? 1.0f : f / (f7 + f);
            int iSave3 = canvas.save();
            RectF rectF = this.h;
            canvas.translate(rectF.left + f, rectF.top + f);
            canvas.scale(f8, f9);
            canvas.drawPath(this.j, this.f);
            if (z2) {
                canvas.scale(1.0f / f8, 1.0f);
                canvas.drawRect(0.0f, f2, this.h.width() - f3, -this.i, this.g);
            }
            canvas.restoreToCount(iSave3);
            int iSave4 = canvas.save();
            RectF rectF2 = this.h;
            canvas.translate(rectF2.right - f, rectF2.bottom - f);
            float f11 = f10;
            canvas.scale(f8, f11);
            canvas.rotate(180.0f);
            canvas.drawPath(this.j, this.f);
            if (z2) {
                canvas.scale(1.0f / f8, 1.0f);
                canvas.drawRect(0.0f, f2, this.h.width() - f3, -this.i, this.g);
            }
            canvas.restoreToCount(iSave4);
            int iSave5 = canvas.save();
            RectF rectF3 = this.h;
            canvas.translate(rectF3.left + f, rectF3.bottom - f);
            canvas.scale(f8, f11);
            canvas.rotate(270.0f);
            canvas.drawPath(this.j, this.f);
            if (z3) {
                canvas.scale(1.0f / f11, 1.0f);
                canvas.drawRect(0.0f, f2, this.h.height() - f3, -this.i, this.g);
            }
            canvas.restoreToCount(iSave5);
            int iSave6 = canvas.save();
            RectF rectF4 = this.h;
            canvas.translate(rectF4.right - f, rectF4.top + f);
            float f12 = f9;
            canvas.scale(f8, f12);
            canvas.rotate(90.0f);
            canvas.drawPath(this.j, this.f);
            if (z3) {
                canvas.scale(1.0f / f12, 1.0f);
                canvas.drawRect(0.0f, f2, this.h.height() - f3, -this.i, this.g);
            }
            canvas.restoreToCount(iSave6);
            canvas.restoreToCount(iSave2);
        }

        public void f(float f, float f2) {
            if (f < 0.0f || f2 < 0.0f) {
                throw new IllegalArgumentException("invalid shadow size");
            }
            float fG = g(f);
            float fG2 = g(f2);
            if (fG > fG2) {
                fG = fG2;
            }
            if (this.f29n == fG && this.f27l == fG2) {
                return;
            }
            this.f29n = fG;
            this.f27l = fG2;
            this.f28m = Math.round(fG * this.b);
            this.k = fG2;
            this.f30o = true;
            invalidateSelf();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getChangingConfigurations() {
            return super.getChangingConfigurations();
        }

        public float getCornerRadius() {
            return this.i;
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Drawable getCurrent() {
            return super.getCurrent();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
            return super.getIntrinsicHeight();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
            return super.getIntrinsicWidth();
        }

        public float getMaxShadowSize() {
            return this.f27l;
        }

        public float getMinHeight() {
            float f = this.f27l;
            return (Math.max(f, this.i + ((this.b * f) / 2.0f)) * 2.0f) + (this.f27l * this.b * 2.0f);
        }

        public float getMinWidth() {
            float f = this.f27l;
            return (Math.max(f, this.i + (f / 2.0f)) * 2.0f) + (this.f27l * 2.0f);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumHeight() {
            return super.getMinimumHeight();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumWidth() {
            return super.getMinimumWidth();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            int iCeil = (int) Math.ceil(d(this.f27l, this.i, this.f33r));
            int iCeil2 = (int) Math.ceil(c(this.f27l, this.i, this.f33r));
            rect.set(iCeil2, iCeil, iCeil2, iCeil);
            return true;
        }

        public float getShadowSize() {
            return this.f29n;
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int[] getState() {
            return super.getState();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Region getTransparentRegion() {
            return super.getTransparentRegion();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper
        public /* bridge */ /* synthetic */ Drawable getWrappedDrawable() {
            return super.getWrappedDrawable();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
            super.invalidateDrawable(drawable);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
            return super.isAutoMirrored();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isStateful() {
            return super.isStateful();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void jumpToCurrentState() {
            super.jumpToCurrentState();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            this.f30o = true;
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            super.scheduleDrawable(drawable, runnable, j);
        }

        public void setAddPaddingForCorners(boolean z2) {
            this.f33r = z2;
            invalidateSelf();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            super.setAlpha(i);
            this.f.setAlpha(i);
            this.g.setAlpha(i);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z2) {
            super.setAutoMirrored(z2);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
            super.setChangingConfigurations(i);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
        }

        public void setCornerRadius(float f) {
            float fRound = Math.round(f);
            if (this.i == fRound) {
                return;
            }
            this.i = fRound;
            this.f30o = true;
            invalidateSelf();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setDither(boolean z2) {
            super.setDither(z2);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z2) {
            super.setFilterBitmap(z2);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
            super.setHotspot(f, f2);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
            super.setHotspotBounds(i, i2, i3, i4);
        }

        public void setMaxShadowSize(float f) {
            f(this.f29n, f);
        }

        public void setShadowSize(float f) {
            f(f, this.f27l);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
            return super.setState(iArr);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTint(int i) {
            super.setTint(i);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
            super.setTintList(colorStateList);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
            super.setTintMode(mode);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setVisible(boolean z2, boolean z3) {
            return super.setVisible(z2, z3);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper
        public /* bridge */ /* synthetic */ void setWrappedDrawable(Drawable drawable) {
            super.setWrappedDrawable(drawable);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.DrawableWrapper, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            super.unscheduleDrawable(drawable, runnable);
        }
    }

    public static void apply(View... viewArr) {
        if (viewArr == null) {
            return;
        }
        for (View view : viewArr) {
            apply(view, new Config());
        }
    }

    public static void apply(View view, Config config) {
        if (view == null || config == null) {
            return;
        }
        Drawable background = view.getBackground();
        Object tag = view.getTag(-16);
        if (tag instanceof Drawable) {
            ViewCompat.setBackground(view, (Drawable) tag);
            return;
        }
        Drawable drawableA = config.a(background);
        ViewCompat.setBackground(view, drawableA);
        view.setTag(-16, drawableA);
    }
}
