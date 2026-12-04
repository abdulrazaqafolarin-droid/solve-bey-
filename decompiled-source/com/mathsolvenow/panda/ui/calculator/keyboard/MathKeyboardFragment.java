package com.mathsolvenow.panda.ui.calculator.keyboard;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.FragmentMathKeyboardBinding;
import com.mathsolvenow.panda.ui.calculator.CalculatorActivity;
import com.mathsolvenow.panda.ui.calculator.keyboard.MathKeyboardFragment;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBoxController;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MathKeyboardFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\bR\u001a\u0010\"\u001a\u00020\u001d8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/keyboard/MathKeyboardFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentMathKeyboardBinding;", "<init>", "()V", "", "N0", "()I", "O0", "M0", "", "Lcom/mathsolvenow/panda/ui/calculator/keyboard/MyButton;", "V", "()Ljava/util/List;", "r0", "k0", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBoxController;", "getMathBoxController", "()Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBoxController;", "a", "I", "getIconSize", "iconSize", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getNumberFontSize", "()F", "numberFontSize", "Companion", "KeyboardAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathKeyboardFragment extends BaseFragment<BaseViewModel, FragmentMathKeyboardBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String c = "position";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int iconSize = SizeUtils.dp2px(48.0f);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float numberFontSize = 30.0f;

    /* JADX INFO: compiled from: MathKeyboardFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/keyboard/MathKeyboardFragment$Companion;", "", "<init>", "()V", "EXTRA_MATH_POSITION", "", "getEXTRA_MATH_POSITION", "()Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getEXTRA_MATH_POSITION() {
            return MathKeyboardFragment.c;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: MathKeyboardFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/keyboard/MathKeyboardFragment$KeyboardAdapter;", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "Lcom/mathsolvenow/panda/ui/calculator/keyboard/MyButton;", "Lcom/chad/library/adapter4/viewholder/QuickViewHolder;", "<init>", "()V", "onCreateViewHolder", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "item", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class KeyboardAdapter extends BaseQuickAdapter<MyButton, QuickViewHolder> {
        public KeyboardAdapter() {
            super((List) null, 1, (DefaultConstructorMarker) null);
        }

        public void onBindViewHolder(@NotNull QuickViewHolder holder, int position, @Nullable MyButton item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            FrameLayout frameLayout = (FrameLayout) holder.getView(R.id.fl);
            frameLayout.removeAllViews();
            frameLayout.addView(item);
        }

        @NotNull
        public QuickViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new QuickViewHolder(R.layout.item_math_keyboard, parent);
        }
    }

    public static final Unit A0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\|", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit B0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addExpression("/", true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit C0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\sin", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit D0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\cos", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit E0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\tan", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit F0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\pi", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit G0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addString("e");
        }
        return Unit.INSTANCE;
    }

    public static final Unit H0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\arcsin", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit I0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\arccos", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit J0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\arctan", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit K0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\degree", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit L0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.equal();
        }
        FirebaseLogger.INSTANCE.logEvent("Calculator_Equal_Click");
        return Unit.INSTANCE;
    }

    public static final Unit W(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\pi", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit X(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addExpression("\\\\times", true);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            mathBoxController2.addString("10");
        }
        MathBoxController mathBoxController3 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController3 != null) {
            MathBoxController.addExpression$default(mathBoxController3, "^", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Y(MathKeyboardFragment mathKeyboardFragment, int i) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, String.valueOf(i), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addExpression("\\\\times", true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit a0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addExpression("\\div", true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit b0(MathKeyboardFragment mathKeyboardFragment, int i) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, String.valueOf(i), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit c0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addExpression("+", true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit d0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addExpression("-", true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit e0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "0", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit f0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, ".", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit g0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.equal();
        }
        FirebaseLogger.INSTANCE.logEvent("Calculator_Equal_Click");
        return Unit.INSTANCE;
    }

    public static final Unit h0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "^", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, MBridgeConstans.API_REUQEST_CATEGORY_APP, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit i0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\\\nthroot", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit j0(MathKeyboardFragment mathKeyboardFragment, int i) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, String.valueOf(i), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit l0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit m0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, ")", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addKey("Left");
        }
        return Unit.INSTANCE;
    }

    public static final Unit o0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.addKey("Right");
        }
        return Unit.INSTANCE;
    }

    public static final Unit p0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.deleteExpression();
        }
        return Unit.INSTANCE;
    }

    public static final Unit q0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            mathBoxController.deleteAllExpression();
        }
        return Unit.INSTANCE;
    }

    public static final Unit s0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "^", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "3", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit t0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\\\nthroot", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            mathBoxController2.addString("3");
        }
        MathBoxController mathBoxController3 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController3 != null) {
            mathBoxController3.addKey("Right");
        }
        return Unit.INSTANCE;
    }

    public static final Unit u0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, ")", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "^", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit v0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\\\nthroot", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit w0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "!", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit x0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\ln", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit y0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\lg", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "(", false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit z0(MathKeyboardFragment mathKeyboardFragment) {
        MathBoxController mathBoxController = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController != null) {
            MathBoxController.addExpression$default(mathBoxController, "\\\\log", false, 2, null);
        }
        MathBoxController mathBoxController2 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController2 != null) {
            MathBoxController.addExpression$default(mathBoxController2, "_", false, 2, null);
        }
        MathBoxController mathBoxController3 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController3 != null) {
            mathBoxController3.addKey("Right");
        }
        MathBoxController mathBoxController4 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController4 != null) {
            MathBoxController.addExpression$default(mathBoxController4, "(", false, 2, null);
        }
        MathBoxController mathBoxController5 = mathKeyboardFragment.getMathBoxController();
        if (mathBoxController5 != null) {
            mathBoxController5.addKey("Left Left");
        }
        return Unit.INSTANCE;
    }

    public final int M0() {
        FragmentActivity activity = getActivity();
        return activity != null ? ContextCompat.getColor(activity, 2131099824) : ColorUtils.getColor(R.color.c_dddddd);
    }

    public final int N0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return ContextCompat.getColor(activity, R.color.keyboard_first_bg);
        }
        return 0;
    }

    public final int O0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return ContextCompat.getColor(activity, R.color.keyboard_first_pressed_bg);
        }
        return 0;
    }

    public final List<MyButton> V() {
        List<MyButton> mutableList = CollectionsKt.toMutableList(k0());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MyButton myButton = new MyButton(contextRequireContext, null, 0, 6, null);
        myButton.setOnPressed(new Function0() { // from class: e1.m
            public final Object invoke() {
                return MathKeyboardFragment.h0(this.a);
            }
        });
        myButton.setChildImage(R.drawable.calculator_keyboard_pow2, this.iconSize);
        mutableList.add(myButton);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        MyButton myButton2 = new MyButton(contextRequireContext2, null, 0, 6, null);
        myButton2.setOnPressed(new Function0() { // from class: e1.r
            public final Object invoke() {
                return MathKeyboardFragment.i0(this.a);
            }
        });
        myButton2.setChildImage(R.drawable.calculator_keyboard_nthroot, this.iconSize);
        mutableList.add(myButton2);
        for (final int i = 7; i < 10; i++) {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            MyButton myButton3 = new MyButton(contextRequireContext3, null, 0, 6, null);
            myButton3.setSetBold(true);
            myButton3.setOnPressed(new Function0() { // from class: e1.s
                public final Object invoke() {
                    return MathKeyboardFragment.j0(this.a, i);
                }
            });
            myButton3.setFontSize(this.numberFontSize);
            myButton3.setChildText(String.valueOf(i));
            mutableList.add(myButton3);
        }
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        MyButton myButton4 = new MyButton(contextRequireContext4, null, 0, 6, null);
        myButton4.setOnPressed(new Function0() { // from class: e1.t
            public final Object invoke() {
                return MathKeyboardFragment.W(this.a);
            }
        });
        myButton4.setChildText("π");
        mutableList.add(myButton4);
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        MyButton myButton5 = new MyButton(contextRequireContext5, null, 0, 6, null);
        myButton5.setOnPressed(new Function0() { // from class: e1.u
            public final Object invoke() {
                return MathKeyboardFragment.X(this.a);
            }
        });
        myButton5.setChildText("E");
        mutableList.add(myButton5);
        for (final int i2 = 4; i2 < 7; i2++) {
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            MyButton myButton6 = new MyButton(contextRequireContext6, null, 0, 6, null);
            myButton6.setSetBold(true);
            myButton6.setOnPressed(new Function0() { // from class: e1.v
                public final Object invoke() {
                    return MathKeyboardFragment.Y(this.a, i2);
                }
            });
            myButton6.setFontSize(this.numberFontSize);
            myButton6.setChildText(String.valueOf(i2));
            mutableList.add(myButton6);
        }
        Context contextRequireContext7 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
        MyButton myButton7 = new MyButton(contextRequireContext7, null, 0, 6, null);
        myButton7.setChildText("×");
        myButton7.setOnPressed(new Function0() { // from class: e1.x
            public final Object invoke() {
                return MathKeyboardFragment.Z(this.a);
            }
        });
        mutableList.add(myButton7);
        Context contextRequireContext8 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
        MyButton myButton8 = new MyButton(contextRequireContext8, null, 0, 6, null);
        myButton8.setChildText("÷");
        myButton8.setOnPressed(new Function0() { // from class: e1.y
            public final Object invoke() {
                return MathKeyboardFragment.a0(this.a);
            }
        });
        mutableList.add(myButton8);
        for (final int i3 = 1; i3 < 4; i3++) {
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            MyButton myButton9 = new MyButton(contextRequireContext9, null, 0, 6, null);
            myButton9.setSetBold(true);
            myButton9.setOnPressed(new Function0() { // from class: e1.z
                public final Object invoke() {
                    return MathKeyboardFragment.b0(this.a, i3);
                }
            });
            myButton9.setFontSize(this.numberFontSize);
            myButton9.setChildText(String.valueOf(i3));
            mutableList.add(myButton9);
        }
        Context contextRequireContext10 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext10, "requireContext(...)");
        MyButton myButton10 = new MyButton(contextRequireContext10, null, 0, 6, null);
        myButton10.setChildText("+");
        myButton10.setOnPressed(new Function0() { // from class: e1.a0
            public final Object invoke() {
                return MathKeyboardFragment.c0(this.a);
            }
        });
        mutableList.add(myButton10);
        Context contextRequireContext11 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext11, "requireContext(...)");
        MyButton myButton11 = new MyButton(contextRequireContext11, null, 0, 6, null);
        myButton11.setChildText("-");
        myButton11.setOnPressed(new Function0() { // from class: e1.n
            public final Object invoke() {
                return MathKeyboardFragment.d0(this.a);
            }
        });
        mutableList.add(myButton11);
        Context contextRequireContext12 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext12, "requireContext(...)");
        MyButton myButton12 = new MyButton(contextRequireContext12, null, 0, 6, null);
        myButton12.setSetBold(true);
        myButton12.setOnPressed(new Function0() { // from class: e1.o
            public final Object invoke() {
                return MathKeyboardFragment.e0(this.a);
            }
        });
        myButton12.setFontSize(this.numberFontSize);
        myButton12.setChildText("0");
        mutableList.add(myButton12);
        Context contextRequireContext13 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext13, "requireContext(...)");
        MyButton myButton13 = new MyButton(contextRequireContext13, null, 0, 6, null);
        myButton13.setChildText(".");
        myButton13.setOnPressed(new Function0() { // from class: e1.p
            public final Object invoke() {
                return MathKeyboardFragment.f0(this.a);
            }
        });
        mutableList.add(myButton13);
        Context contextRequireContext14 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext14, "requireContext(...)");
        MyButton myButton14 = new MyButton(contextRequireContext14, null, 0, 6, null);
        myButton14.setChildText("=");
        myButton14.setOnPressed(new Function0() { // from class: e1.q
            public final Object invoke() {
                return MathKeyboardFragment.g0(this.a);
            }
        });
        mutableList.add(myButton14);
        return mutableList;
    }

    public final int getIconSize() {
        return this.iconSize;
    }

    @Nullable
    public final MathBoxController getMathBoxController() {
        if (!(requireActivity() instanceof CalculatorActivity)) {
            return null;
        }
        CalculatorActivity calculatorActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(calculatorActivityRequireActivity, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.calculator.CalculatorActivity");
        return calculatorActivityRequireActivity.getMathBoxController();
    }

    public final float getNumberFontSize() {
        return this.numberFontSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        List<MyButton> listV = (arguments != null ? arguments.getInt(c) : 0) == 0 ? V() : r0();
        KeyboardAdapter keyboardAdapter = new KeyboardAdapter();
        ((FragmentMathKeyboardBinding) getMDatabind()).recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 5));
        ((FragmentMathKeyboardBinding) getMDatabind()).recyclerView.setAdapter(keyboardAdapter);
        ((FragmentMathKeyboardBinding) getMDatabind()).recyclerView.addItemDecoration(new GridDividerDecoration(SizeUtils.dp2px(1.0f), M0()));
        keyboardAdapter.submitList(listV);
    }

    public final List<MyButton> k0() {
        ArrayList arrayList = new ArrayList();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MyButton myButton = new MyButton(contextRequireContext, null, 0, 6, null);
        myButton.setOriginalBackground(N0());
        myButton.setChildText("(");
        myButton.setOnPressed(new Function0() { // from class: e1.b0
            public final Object invoke() {
                return MathKeyboardFragment.l0(this.a);
            }
        });
        myButton.setPressedBackgroundColor(O0());
        arrayList.add(myButton);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        MyButton myButton2 = new MyButton(contextRequireContext2, null, 0, 6, null);
        myButton2.setOriginalBackground(N0());
        myButton2.setChildText(")");
        myButton2.setOnPressed(new Function0() { // from class: e1.c0
            public final Object invoke() {
                return MathKeyboardFragment.m0(this.a);
            }
        });
        myButton2.setPressedBackgroundColor(O0());
        arrayList.add(myButton2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        MyButton myButton3 = new MyButton(contextRequireContext3, null, 0, 6, null);
        myButton3.setOriginalBackground(N0());
        myButton3.setOnPressed(new Function0() { // from class: e1.d0
            public final Object invoke() {
                return MathKeyboardFragment.n0(this.a);
            }
        });
        myButton3.setPressedBackgroundColor(O0());
        myButton3.setChildImage(R.drawable.calculator_keyboard_left_arrow, this.iconSize);
        arrayList.add(myButton3);
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        MyButton myButton4 = new MyButton(contextRequireContext4, null, 0, 6, null);
        myButton4.setOriginalBackground(N0());
        myButton4.setOnPressed(new Function0() { // from class: e1.e0
            public final Object invoke() {
                return MathKeyboardFragment.o0(this.a);
            }
        });
        myButton4.setPressedBackgroundColor(O0());
        myButton4.setChildImage(R.drawable.calculator_keyboard_right_arrow, this.iconSize);
        arrayList.add(myButton4);
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        MyButton myButton5 = new MyButton(contextRequireContext5, null, 0, 6, null);
        myButton5.setOriginalBackground(N0());
        myButton5.setOnPressed(new Function0() { // from class: e1.f0
            public final Object invoke() {
                return MathKeyboardFragment.p0(this.a);
            }
        });
        myButton5.setOnLongPress(new Function0() { // from class: e1.g0
            public final Object invoke() {
                return MathKeyboardFragment.q0(this.a);
            }
        });
        myButton5.setPressedBackgroundColor(O0());
        myButton5.setChildImage(R.drawable.calculator_keyboard_delete, this.iconSize);
        arrayList.add(myButton5);
        return arrayList;
    }

    public final List<MyButton> r0() {
        List<MyButton> mutableList = CollectionsKt.toMutableList(k0());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MyButton myButton = new MyButton(contextRequireContext, null, 0, 6, null);
        myButton.setOnPressed(new Function0() { // from class: e1.a
            public final Object invoke() {
                return MathKeyboardFragment.s0(this.a);
            }
        });
        myButton.setChildImage(R.drawable.calculator_keyboard_pow3, this.iconSize);
        mutableList.add(myButton);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        MyButton myButton2 = new MyButton(contextRequireContext2, null, 0, 6, null);
        myButton2.setOnPressed(new Function0() { // from class: e1.c
            public final Object invoke() {
                return MathKeyboardFragment.t0(this.a);
            }
        });
        myButton2.setChildImage(R.drawable.calculator_keyboard_3throot, this.iconSize);
        mutableList.add(myButton2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        MyButton myButton3 = new MyButton(contextRequireContext3, null, 0, 6, null);
        myButton3.setOnPressed(new Function0() { // from class: e1.d
            public final Object invoke() {
                return MathKeyboardFragment.u0(this.a);
            }
        });
        myButton3.setChildImage(R.drawable.calculator_keyboard_pown, this.iconSize);
        mutableList.add(myButton3);
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        MyButton myButton4 = new MyButton(contextRequireContext4, null, 0, 6, null);
        myButton4.setOnPressed(new Function0() { // from class: e1.e
            public final Object invoke() {
                return MathKeyboardFragment.v0(this.a);
            }
        });
        myButton4.setChildImage(R.drawable.calculator_keyboard_nthroot, this.iconSize);
        mutableList.add(myButton4);
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        MyButton myButton5 = new MyButton(contextRequireContext5, null, 0, 6, null);
        myButton5.setChildText("!");
        myButton5.setOnPressed(new Function0() { // from class: e1.f
            public final Object invoke() {
                return MathKeyboardFragment.w0(this.a);
            }
        });
        mutableList.add(myButton5);
        Context contextRequireContext6 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
        MyButton myButton6 = new MyButton(contextRequireContext6, null, 0, 6, null);
        myButton6.setChildText(BidResponsed.KEY_LN);
        myButton6.setOnPressed(new Function0() { // from class: e1.g
            public final Object invoke() {
                return MathKeyboardFragment.x0(this.a);
            }
        });
        mutableList.add(myButton6);
        Context contextRequireContext7 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
        MyButton myButton7 = new MyButton(contextRequireContext7, null, 0, 6, null);
        myButton7.setChildText("lg");
        myButton7.setOnPressed(new Function0() { // from class: e1.h
            public final Object invoke() {
                return MathKeyboardFragment.y0(this.a);
            }
        });
        mutableList.add(myButton7);
        Context contextRequireContext8 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
        MyButton myButton8 = new MyButton(contextRequireContext8, null, 0, 6, null);
        myButton8.setChildText("log");
        myButton8.setOnPressed(new Function0() { // from class: e1.i
            public final Object invoke() {
                return MathKeyboardFragment.z0(this.a);
            }
        });
        mutableList.add(myButton8);
        Context contextRequireContext9 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
        MyButton myButton9 = new MyButton(contextRequireContext9, null, 0, 6, null);
        myButton9.setOnPressed(new Function0() { // from class: e1.j
            public final Object invoke() {
                return MathKeyboardFragment.A0(this.a);
            }
        });
        myButton9.setChildImage(R.drawable.calculator_keyboard_abs, this.iconSize);
        mutableList.add(myButton9);
        Context contextRequireContext10 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext10, "requireContext(...)");
        MyButton myButton10 = new MyButton(contextRequireContext10, null, 0, 6, null);
        myButton10.setOnPressed(new Function0() { // from class: e1.k
            public final Object invoke() {
                return MathKeyboardFragment.B0(this.a);
            }
        });
        myButton10.setChildImage(R.drawable.calculator_keyboard_frac, this.iconSize);
        mutableList.add(myButton10);
        Context contextRequireContext11 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext11, "requireContext(...)");
        MyButton myButton11 = new MyButton(contextRequireContext11, null, 0, 6, null);
        myButton11.setChildText("sin");
        myButton11.setOnPressed(new Function0() { // from class: e1.l
            public final Object invoke() {
                return MathKeyboardFragment.C0(this.a);
            }
        });
        mutableList.add(myButton11);
        Context contextRequireContext12 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext12, "requireContext(...)");
        MyButton myButton12 = new MyButton(contextRequireContext12, null, 0, 6, null);
        myButton12.setChildText("cos");
        myButton12.setOnPressed(new Function0() { // from class: e1.w
            public final Object invoke() {
                return MathKeyboardFragment.D0(this.a);
            }
        });
        mutableList.add(myButton12);
        Context contextRequireContext13 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext13, "requireContext(...)");
        MyButton myButton13 = new MyButton(contextRequireContext13, null, 0, 6, null);
        myButton13.setChildText("tan");
        myButton13.setOnPressed(new Function0() { // from class: e1.h0
            public final Object invoke() {
                return MathKeyboardFragment.E0(this.a);
            }
        });
        mutableList.add(myButton13);
        Context contextRequireContext14 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext14, "requireContext(...)");
        MyButton myButton14 = new MyButton(contextRequireContext14, null, 0, 6, null);
        myButton14.setChildText("π");
        myButton14.setOnPressed(new Function0() { // from class: e1.i0
            public final Object invoke() {
                return MathKeyboardFragment.F0(this.a);
            }
        });
        mutableList.add(myButton14);
        Context contextRequireContext15 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext15, "requireContext(...)");
        MyButton myButton15 = new MyButton(contextRequireContext15, null, 0, 6, null);
        myButton15.setChildText("e");
        myButton15.setOnPressed(new Function0() { // from class: e1.j0
            public final Object invoke() {
                return MathKeyboardFragment.G0(this.a);
            }
        });
        mutableList.add(myButton15);
        Context contextRequireContext16 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext16, "requireContext(...)");
        MyButton myButton16 = new MyButton(contextRequireContext16, null, 0, 6, null);
        myButton16.setOnPressed(new Function0() { // from class: e1.k0
            public final Object invoke() {
                return MathKeyboardFragment.H0(this.a);
            }
        });
        myButton16.setChildImage(R.drawable.calculator_keyboard_arcsin, this.iconSize);
        mutableList.add(myButton16);
        Context contextRequireContext17 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext17, "requireContext(...)");
        MyButton myButton17 = new MyButton(contextRequireContext17, null, 0, 6, null);
        myButton17.setOnPressed(new Function0() { // from class: e1.l0
            public final Object invoke() {
                return MathKeyboardFragment.I0(this.a);
            }
        });
        myButton17.setChildImage(R.drawable.calculator_keyboard_arccos, this.iconSize);
        mutableList.add(myButton17);
        Context contextRequireContext18 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext18, "requireContext(...)");
        MyButton myButton18 = new MyButton(contextRequireContext18, null, 0, 6, null);
        myButton18.setOnPressed(new Function0() { // from class: e1.m0
            public final Object invoke() {
                return MathKeyboardFragment.J0(this.a);
            }
        });
        myButton18.setChildImage(R.drawable.calculator_keyboard_arctan, this.iconSize);
        mutableList.add(myButton18);
        Context contextRequireContext19 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext19, "requireContext(...)");
        MyButton myButton19 = new MyButton(contextRequireContext19, null, 0, 6, null);
        myButton19.setOnPressed(new Function0() { // from class: e1.n0
            public final Object invoke() {
                return MathKeyboardFragment.K0(this.a);
            }
        });
        myButton19.setChildImage(R.drawable.calculator_keyboard_degree, this.iconSize);
        mutableList.add(myButton19);
        Context contextRequireContext20 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext20, "requireContext(...)");
        MyButton myButton20 = new MyButton(contextRequireContext20, null, 0, 6, null);
        myButton20.setChildText("=");
        myButton20.setOnPressed(new Function0() { // from class: e1.b
            public final Object invoke() {
                return MathKeyboardFragment.L0(this.a);
            }
        });
        mutableList.add(myButton20);
        return mutableList;
    }
}
