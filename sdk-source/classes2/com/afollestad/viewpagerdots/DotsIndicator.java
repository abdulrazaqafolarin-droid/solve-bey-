package com.afollestad.viewpagerdots;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DotsIndicator.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\b\u0007*\u0001D\u0018\u0000 H2\u00020\u0001:\u0002HIB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0018J)\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\b2\b\b\u0001\u0010\u001f\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\n $*\u0004\u0018\u00010 0 H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010*R\u0016\u0010,\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010+R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010+R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010+R\u0016\u00102\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00101R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0016\u00105\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00101R\u0016\u00107\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00101R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010+R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010+R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010+R\u0016\u0010?\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010+R\u0016\u0010A\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010+R\u0016\u0010C\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010+R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/afollestad/viewpagerdots/DotsIndicator;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "indicatorRes", "unselectedIndicatorRes", "", "setDotDrawable", "(II)V", "tint", "setDotTint", "(I)V", "tintRes", "setDotTintRes", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "attachViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", CmcdData.Factory.STREAMING_FORMAT_HLS, "()V", "count", "e", "position", "g", "d", "orientation", "drawableRes", "Landroid/animation/Animator;", "animator", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(IILandroid/animation/Animator;)V", "kotlin.jvm.PlatformType", "c", "()Landroid/animation/Animator;", "b", "f", "()I", "Landroidx/viewpager/widget/ViewPager;", "I", "indicatorMargin", "indicatorWidth", "indicatorHeight", "indicatorBackgroundResId", "indicatorUnselectedBackgroundResId", "Landroid/animation/Animator;", "animatorOut", "animatorIn", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "immediateAnimatorOut", "j", "immediateAnimatorIn", "k", "lastPosition", CmcdData.Factory.STREAM_TYPE_LIVE, "animatorResId", "m", "animatorReverseResId", "n", "backgroundResId", "o", "unselectedBackgroundId", TtmlNode.TAG_P, "dotTint", "com/afollestad/viewpagerdots/DotsIndicator$internalPageChangeListener$1", "q", "Lcom/afollestad/viewpagerdots/DotsIndicator$internalPageChangeListener$1;", "internalPageChangeListener", "Companion", "ReverseInterpolator", BuildConfig.APPLICATION_ID}, k = 1, mv = {1, 4, 0})
public final class DotsIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ViewPager viewPager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int indicatorMargin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int indicatorWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int indicatorHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int indicatorBackgroundResId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int indicatorUnselectedBackgroundResId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Animator animatorOut;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Animator animatorIn;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Animator immediateAnimatorOut;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Animator immediateAnimatorIn;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int lastPosition;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int animatorResId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int animatorReverseResId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int backgroundResId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int unselectedBackgroundId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int dotTint;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final DotsIndicator$internalPageChangeListener$1 internalPageChangeListener;

    /* JADX INFO: compiled from: DotsIndicator.kt */
    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/afollestad/viewpagerdots/DotsIndicator$ReverseInterpolator;", "Landroid/view/animation/Interpolator;", "(Lcom/afollestad/viewpagerdots/DotsIndicator;)V", "getInterpolation", "", "value", BuildConfig.APPLICATION_ID}, k = 1, mv = {1, 1, 11})
    public final class ReverseInterpolator implements Interpolator {
        public ReverseInterpolator() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float value) {
            return Math.abs(1.0f - value);
        }
    }

    public /* synthetic */ DotsIndicator(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public static /* bridge */ /* synthetic */ void setDotDrawable$default(DotsIndicator dotsIndicator, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = i2;
        }
        dotsIndicator.setDotDrawable(i2, i3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void a(int orientation, @DrawableRes int drawableRes, Animator animator) throws TypeCastException {
        if (animator.isRunning()) {
            animator.end();
            animator.cancel();
        }
        View view = new View(getContext());
        Drawable drawable = ContextCompat.getDrawable(getContext(), drawableRes);
        int i2 = this.dotTint;
        if (i2 != 0) {
            drawable = drawable != null ? UtilKt.tint(drawable, i2) : null;
        }
        view.setBackground(drawable);
        addView(view, this.indicatorWidth, this.indicatorHeight);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (orientation == 0) {
            int i3 = this.indicatorMargin;
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
        } else {
            int i4 = this.indicatorMargin;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        }
        view.setLayoutParams(layoutParams2);
        animator.setTarget(view);
        animator.start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void attachViewPager(@Nullable ViewPager viewPager) throws TypeCastException {
        this.viewPager = viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.lastPosition = -1;
        d();
        viewPager.removeOnPageChangeListener(this.internalPageChangeListener);
        viewPager.addOnPageChangeListener(this.internalPageChangeListener);
        this.internalPageChangeListener.onPageSelected(viewPager.getCurrentItem());
    }

    public final Animator b() {
        if (this.animatorReverseResId != 0) {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), this.animatorReverseResId);
            Intrinsics.checkExpressionValueIsNotNull(animatorLoadAnimator, "loadAnimator(context, this.animatorReverseResId)");
            return animatorLoadAnimator;
        }
        Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(getContext(), this.animatorResId);
        Intrinsics.checkExpressionValueIsNotNull(animatorLoadAnimator2, "loadAnimator(context, this.animatorResId)");
        animatorLoadAnimator2.setInterpolator(new ReverseInterpolator());
        return animatorLoadAnimator2;
    }

    public final Animator c() {
        return AnimatorInflater.loadAnimator(getContext(), this.animatorResId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void d() throws TypeCastException {
        removeAllViews();
        ViewPager viewPager = this.viewPager;
        if (viewPager == null) {
            Intrinsics.throwNpe();
        }
        PagerAdapter adapter = viewPager.getAdapter();
        int count = adapter != null ? adapter.getCount() : 0;
        if (count <= 0) {
            return;
        }
        e(count);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void e(int count) throws TypeCastException {
        int i2 = 0;
        while (i2 < count) {
            a(getOrientation(), f() == i2 ? this.indicatorBackgroundResId : this.indicatorUnselectedBackgroundResId, f() == i2 ? this.immediateAnimatorOut : this.immediateAnimatorIn);
            i2++;
        }
    }

    public final int f() {
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            return viewPager.getCurrentItem();
        }
        return -1;
    }

    public final void g(int position) {
        if (this.animatorIn.isRunning()) {
            this.animatorIn.end();
            this.animatorIn.cancel();
        }
        if (this.animatorOut.isRunning()) {
            this.animatorOut.end();
            this.animatorOut.cancel();
        }
        int i2 = this.lastPosition;
        View childAt = i2 >= 0 ? getChildAt(i2) : null;
        if (childAt != null) {
            childAt.setBackgroundResource(this.indicatorUnselectedBackgroundResId);
            this.animatorIn.setTarget(childAt);
            this.animatorIn.start();
        }
        View childAt2 = getChildAt(position);
        if (childAt2 != null) {
            childAt2.setBackgroundResource(this.indicatorBackgroundResId);
            this.animatorOut.setTarget(childAt2);
            this.animatorOut.start();
        }
    }

    public final void h() {
        int childCount = getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = getChildAt(i2);
            Drawable drawable = ContextCompat.getDrawable(getContext(), f() == i2 ? this.indicatorBackgroundResId : this.indicatorUnselectedBackgroundResId);
            int i3 = this.dotTint;
            if (i3 != 0) {
                drawable = drawable != null ? UtilKt.tint(drawable, i3) : null;
            }
            Intrinsics.checkExpressionValueIsNotNull(childAt, "indicator");
            childAt.setBackground(drawable);
            i2++;
        }
    }

    public final void setDotDrawable(@DrawableRes int indicatorRes, @DrawableRes int unselectedIndicatorRes) {
        this.backgroundResId = indicatorRes;
        this.unselectedBackgroundId = unselectedIndicatorRes;
        h();
    }

    public final void setDotTint(@ColorInt int tint) {
        this.dotTint = tint;
        h();
    }

    public final void setDotTintRes(@ColorRes int tintRes) {
        setDotTint(ContextCompat.getColor(getContext(), tintRes));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.indicatorMargin = -1;
        this.indicatorWidth = -1;
        this.indicatorHeight = -1;
        this.lastPosition = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DotsIndicator);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DotsIndicator_dot_width, -1);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DotsIndicator_dot_height, -1);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DotsIndicator_dot_margin, -1);
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.DotsIndicator_dots_orientation, -1);
            int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.DotsIndicator_dots_gravity, -1);
            this.animatorResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DotsIndicator_dots_animator, R.animator.scale_with_alpha);
            this.animatorReverseResId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DotsIndicator_dots_animator_reverse, 0);
            int i4 = R.styleable.DotsIndicator_dot_drawable;
            int i5 = R.drawable.black_dot;
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i4, i5);
            this.backgroundResId = resourceId;
            this.unselectedBackgroundId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DotsIndicator_dot_drawable_unselected, resourceId);
            this.dotTint = typedArrayObtainStyledAttributes.getColor(R.styleable.DotsIndicator_dot_tint, 0);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
            int iApplyDimension = (int) (TypedValue.applyDimension(1, 5, resources.getDisplayMetrics()) + 0.5f);
            this.indicatorWidth = dimensionPixelSize < 0 ? iApplyDimension : dimensionPixelSize;
            this.indicatorHeight = dimensionPixelSize2 < 0 ? iApplyDimension : dimensionPixelSize2;
            this.indicatorMargin = dimensionPixelSize3 < 0 ? iApplyDimension : dimensionPixelSize3;
            Animator animatorC = c();
            Intrinsics.checkExpressionValueIsNotNull(animatorC, "createAnimatorOut()");
            this.animatorOut = animatorC;
            Animator animatorC2 = c();
            Intrinsics.checkExpressionValueIsNotNull(animatorC2, "createAnimatorOut()");
            this.immediateAnimatorOut = animatorC2;
            animatorC2.setDuration(0L);
            this.animatorIn = b();
            Animator animatorB = b();
            this.immediateAnimatorIn = animatorB;
            animatorB.setDuration(0L);
            int i6 = this.backgroundResId;
            this.indicatorBackgroundResId = i6 != 0 ? i6 : i5;
            int i7 = this.unselectedBackgroundId;
            this.indicatorUnselectedBackgroundResId = i7 != 0 ? i7 : i6;
            setOrientation(i2 == 1 ? 1 : 0);
            setGravity(i3 < 0 ? 17 : i3);
            this.internalPageChangeListener = new DotsIndicator$internalPageChangeListener$1(this);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
