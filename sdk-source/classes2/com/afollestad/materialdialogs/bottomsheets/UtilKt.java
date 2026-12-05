package com.afollestad.materialdialogs.bottomsheets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.CheckResult;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0001\u001aB\u0010\u000f\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0000\u001a4\u0010\u0015\u001a\u00020\f\"\b\b\u0000\u0010\u0016*\u00020\u0012*\u0002H\u00162\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0002\b\u0018H\u0000¢\u0006\u0002\u0010\u0019\u001aA\u0010\u001a\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u00102!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\f0\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0000¨\u0006\u001e"}, d2 = {"animateValues", "Landroid/animation/Animator;", "from", "", "to", "duration", "", "onUpdate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "currentValue", "", "onEnd", "Lkotlin/Function0;", "animatePeekHeight", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "view", "Landroid/view/View;", TtmlNode.START, "dest", "onDetach", "T", "onAttached", "Lkotlin/ExtensionFunctionType;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "setCallbacks", "onSlide", "currentHeight", "onHide", "bottomsheets"}, k = 2, mv = {1, 1, 16})
public final class UtilKt {
    public static final void animatePeekHeight(@NotNull BottomSheetBehavior<?> bottomSheetBehavior, @NotNull View view, int i2, int i3, long j2, @NotNull Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(bottomSheetBehavior, "$this$animatePeekHeight");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(function0, "onEnd");
        if (i3 == i2) {
            return;
        }
        if (j2 <= 0) {
            bottomSheetBehavior.setPeekHeight(i3);
            return;
        }
        final Animator animatorAnimateValues = animateValues(i2, i3, j2, new UtilKt$animatePeekHeight$animator$1(bottomSheetBehavior), function0);
        onDetach(view, new Function1<View, Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt.animatePeekHeight.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(@NotNull View view2) {
                Intrinsics.checkParameterIsNotNull(view2, "$receiver");
                animatorAnimateValues.cancel();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((View) obj);
                return Unit.INSTANCE;
            }
        });
        animatorAnimateValues.start();
    }

    public static /* synthetic */ void animatePeekHeight$default(BottomSheetBehavior bottomSheetBehavior, View view, int i2, int i3, long j2, Function0 function0, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = bottomSheetBehavior.getPeekHeight();
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            function0 = new Function0<Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt.animatePeekHeight.1
                public /* bridge */ /* synthetic */ Object invoke() {
                    m165invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m165invoke() {
                }
            };
        }
        animatePeekHeight(bottomSheetBehavior, view, i5, i3, j2, function0);
    }

    @CheckResult
    @NotNull
    public static final Animator animateValues(int i2, int i3, final long j2, @NotNull final Function1<? super Integer, Unit> function1, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(function1, "onUpdate");
        Intrinsics.checkParameterIsNotNull(function0, "onEnd");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        Intrinsics.checkExpressionValueIsNotNull(valueAnimatorOfInt, "this");
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt$animateValues$$inlined$apply$lambda$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) throws TypeCastException {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                function2.invoke((Integer) animatedValue);
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt$animateValues$$inlined$apply$lambda$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkParameterIsNotNull(animation, "animation");
                function0.invoke();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(valueAnimatorOfInt, "ValueAnimator.ofInt(from…nEnd()\n        })\n      }");
        return valueAnimatorOfInt;
    }

    public static /* synthetic */ Animator animateValues$default(int i2, int i3, long j2, Function1 function1, Function0 function0, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            function0 = new Function0<Unit>() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt.animateValues.1
                public /* bridge */ /* synthetic */ Object invoke() {
                    m166invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m166invoke() {
                }
            };
        }
        return animateValues(i2, i3, j2, function1, function0);
    }

    public static final <T extends View> void onDetach(@NotNull final T t, @NotNull final Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(t, "$this$onDetach");
        Intrinsics.checkParameterIsNotNull(function1, "onAttached");
        t.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt.onDetach.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View v) {
                Intrinsics.checkParameterIsNotNull(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View v) {
                Intrinsics.checkParameterIsNotNull(v, "v");
                t.removeOnAttachStateChangeListener(this);
                function1.invoke(v);
            }
        });
    }

    public static final void setCallbacks(@NotNull final BottomSheetBehavior<?> bottomSheetBehavior, @NotNull final Function1<? super Integer, Unit> function1, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(bottomSheetBehavior, "$this$setCallbacks");
        Intrinsics.checkParameterIsNotNull(function1, "onSlide");
        Intrinsics.checkParameterIsNotNull(function0, "onHide");
        bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.afollestad.materialdialogs.bottomsheets.UtilKt.setCallbacks.1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public int currentState = 4;

            public void onSlide(@NotNull View view, float dY) {
                Intrinsics.checkParameterIsNotNull(view, "view");
                if (bottomSheetBehavior.getState() == 5) {
                    return;
                }
                if (Float.isNaN(dY)) {
                    dY = 0.0f;
                }
                if (dY > 0.0f) {
                    function1.invoke(Integer.valueOf((int) (bottomSheetBehavior.getPeekHeight() + (bottomSheetBehavior.getPeekHeight() * Math.abs(dY)))));
                } else {
                    function1.invoke(Integer.valueOf((int) (bottomSheetBehavior.getPeekHeight() - (bottomSheetBehavior.getPeekHeight() * Math.abs(dY)))));
                }
            }

            public void onStateChanged(@NotNull View view, int state) {
                Intrinsics.checkParameterIsNotNull(view, "view");
                this.currentState = state;
                if (state == 5) {
                    function0.invoke();
                }
            }
        });
    }
}
