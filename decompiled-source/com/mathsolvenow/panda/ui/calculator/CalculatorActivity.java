package com.mathsolvenow.panda.ui.calculator;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.ViewModelProvider;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.ActivityCalculatorBinding;
import com.mathsolvenow.panda.ui.calculator.backend.CalculationMode;
import com.mathsolvenow.panda.ui.calculator.backend.MathModel;
import com.mathsolvenow.panda.ui.calculator.backend.MatrixModel;
import com.mathsolvenow.panda.ui.calculator.backend.Mode;
import com.mathsolvenow.panda.ui.calculator.widgets.CalResult;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBox;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBoxController;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CalculatorActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/CalculatorActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/calculator/CalculatorViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityCalculatorBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "createObserver", "Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBoxController;", "getMathBoxController", "()Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBoxController;", "w", "x", "Lcom/mathsolvenow/panda/ui/calculator/backend/Mode;", "mode", "y", "(Lcom/mathsolvenow/panda/ui/calculator/backend/Mode;)V", "Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "a", "Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "mathModel", "Lcom/mathsolvenow/panda/ui/calculator/backend/MatrixModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/calculator/backend/MatrixModel;", "matrixModel", "Lcom/mathsolvenow/panda/ui/calculator/backend/CalculationMode;", "c", "Lcom/mathsolvenow/panda/ui/calculator/backend/CalculationMode;", "calculationMode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBoxController;", "mathBoxController", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalculatorActivity extends BaseActivity<CalculatorViewModel, ActivityCalculatorBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MathModel mathModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public MatrixModel matrixModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CalculationMode calculationMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MathBoxController mathBoxController;

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t(CalculatorActivity calculatorActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        calculatorActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Unit u(CalculatorActivity calculatorActivity, int i) {
        if (i == 0) {
            calculatorActivity.y(Mode.Basic);
            FirebaseLogger.INSTANCE.logEvent("calculator_basic_show");
        } else if (i == 1) {
            calculatorActivity.y(Mode.Functions);
            FirebaseLogger.INSTANCE.logEvent("calculator_functions_show");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v(CalculatorActivity calculatorActivity, Boolean bool) {
        if (bool.booleanValue()) {
            return Unit.INSTANCE;
        }
        ((ActivityCalculatorBinding) calculatorActivity.getMDatabind()).result.resetTextSize();
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        super.createObserver();
    }

    @Nullable
    public final MathBoxController getMathBoxController() {
        return this.mathBoxController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        MathBoxController mathBoxController;
        ViewExtKt.clickNoRepeat$default(((ActivityCalculatorBinding) getMDatabind()).titleView.getBackButton(), 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.calculator.a
            public final Object invoke(Object obj) {
                return CalculatorActivity.t(this.a, (View) obj);
            }
        }, 1, null);
        ((ActivityCalculatorBinding) getMDatabind()).viewToggles.setOnToggleListener(new Function1() { // from class: com.mathsolvenow.panda.ui.calculator.b
            public final Object invoke(Object obj) {
                return CalculatorActivity.u(this.a, ((Integer) obj).intValue());
            }
        });
        w();
        this.mathBoxController = new MathBoxController();
        WebView webView = ((ActivityCalculatorBinding) getMDatabind()).mathbox.getWebView();
        if (webView != null && (mathBoxController = this.mathBoxController) != null) {
            mathBoxController.setWebViewController(webView);
        }
        CalResult calResult = ((ActivityCalculatorBinding) getMDatabind()).result;
        MathModel mathModel = this.mathModel;
        MathModel mathModel2 = null;
        if (mathModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mathModel");
            mathModel = null;
        }
        calResult.setupResult(mathModel, this);
        MathBox mathBox = ((ActivityCalculatorBinding) getMDatabind()).mathbox;
        MathModel mathModel3 = this.mathModel;
        if (mathModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mathModel");
            mathModel3 = null;
        }
        mathBox.setMathModel(mathModel3);
        MathModel mathModel4 = this.mathModel;
        if (mathModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mathModel");
        } else {
            mathModel2 = mathModel4;
        }
        mathModel2.isClearable().observe(this, new CalculatorActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.calculator.c
            public final Object invoke(Object obj) {
                return CalculatorActivity.v(this.a, (Boolean) obj);
            }
        }));
        x();
    }

    public final void w() {
        this.mathModel = (MathModel) new ViewModelProvider(this).get(MathModel.class);
        this.matrixModel = (MatrixModel) new ViewModelProvider(this).get(MatrixModel.class);
        this.calculationMode = new CalculationMode(Mode.Basic);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x() {
        ((ActivityCalculatorBinding) getMDatabind()).keyboard.init(this);
        CalculationMode calculationMode = this.calculationMode;
        if (calculationMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calculationMode");
            calculationMode = null;
        }
        y(calculationMode.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(Mode mode) {
        ((ActivityCalculatorBinding) getMDatabind()).keyboard.setMode(mode);
    }
}
