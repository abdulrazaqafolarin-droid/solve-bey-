package com.mathsolvenow.panda.ui.calculator.widgets;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewCalResultBinding;
import com.mathsolvenow.panda.ui.calculator.backend.MathModel;
import com.mathsolvenow.panda.ui.calculator.widgets.CalResult;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CalResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00100¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/widgets/CalResult;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "mathModel", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", "setupResult", "(Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;Landroidx/lifecycle/LifecycleOwner;)V", "resetTextSize", "()V", "j", "h", "", "value", "l", "(F)V", "animationValue", "o", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "result", "n", "(Ljava/lang/String;)V", "e", "(Ljava/lang/String;)Ljava/lang/String;", "f", "(Ljava/lang/String;)I", "Landroid/animation/ValueAnimator;", "a", "Landroid/animation/ValueAnimator;", "animationController", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "c", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/mathsolvenow/panda/databinding/ViewCalResultBinding;", "Lcom/mathsolvenow/panda/databinding/ViewCalResultBinding;", "binding", "", "Z", "isAnimDismissed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalResult extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator animationController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public MathModel mathModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ViewCalResultBinding binding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isAnimDismissed;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CalResult(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ int g(CalResult calResult, String str, int i, Object obj) {
        MathModel mathModel;
        LiveData<String> result;
        if ((i & 1) != 0 && ((mathModel = calResult.mathModel) == null || (result = mathModel.getResult()) == null || (str = (String) result.getValue()) == null)) {
            str = "";
        }
        return calResult.f(str);
    }

    public static final void i(CalResult calResult, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        calResult.l(((Float) animatedValue).floatValue());
    }

    public static final void k(CalResult calResult, String str) {
        Intrinsics.checkNotNull(str);
        calResult.n(str);
    }

    public static final void m(CalResult calResult, float f) {
        calResult.o(f);
    }

    public final void d() {
        String str;
        LiveData<String> result;
        this.binding.tvResult.setTextColor(g(this, null, 1, null));
        MathModel mathModel = this.mathModel;
        if (mathModel == null || (result = mathModel.getResult()) == null || (str = (String) result.getValue()) == null) {
            str = "";
        }
        n(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String e(String result) {
        if (Intrinsics.areEqual(result, "Error") || Intrinsics.areEqual(result, "Infinity")) {
            String string = getContext().getResources().getString(R.string.common_copy_error);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (result.length() <= 0 || !this.isAnimDismissed) {
            return result;
        }
        return "= " + result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int f(String result) {
        return (Intrinsics.areEqual(result, "Error") || Intrinsics.areEqual(result, "Infinity")) ? getContext().getResources().getColor(R.color.error_color, null) : getContext().getResources().getColor(2131099844, null);
    }

    public final void h() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(70.0f, 108.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f1.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CalResult.i(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new CalResult$setupAnimation$1$2(this));
        this.animationController = valueAnimatorOfFloat;
        MathModel mathModel = this.mathModel;
        if (mathModel != null) {
            mathModel.setEqualAnimation(valueAnimatorOfFloat);
        }
    }

    public final void j() {
        MathModel mathModel;
        LiveData<String> result;
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null || (mathModel = this.mathModel) == null || (result = mathModel.getResult()) == null) {
            return;
        }
        result.observe(lifecycleOwner, new Observer() { // from class: f1.a
            public final void onChanged(Object obj) {
                CalResult.k(this.a, (String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(final float value) {
        post(new Runnable() { // from class: f1.c
            @Override // java.lang.Runnable
            public final void run() {
                CalResult.m(this.a, value);
            }
        });
    }

    public final void n(String result) {
        this.binding.tvResult.setText(e(result));
        this.binding.tvResult.setTextColor(f(result));
    }

    public final void o(float animationValue) {
        this.binding.tvResult.setTextSize(2, (animationValue - 10) - 32);
    }

    public final void resetTextSize() {
        this.isAnimDismissed = true;
        this.binding.tvResult.setTextSize(2, 28.0f);
        requestLayout();
    }

    public final void setupResult(@NotNull MathModel mathModel, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mathModel, "mathModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.mathModel = mathModel;
        this.lifecycleOwner = lifecycleOwner;
        h();
        j();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CalResult(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CalResult(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CalResult(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewCalResultBinding viewCalResultBindingInflate = ViewCalResultBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewCalResultBindingInflate, "inflate(...)");
        this.binding = viewCalResultBindingInflate;
        this.isAnimDismissed = true;
    }
}
