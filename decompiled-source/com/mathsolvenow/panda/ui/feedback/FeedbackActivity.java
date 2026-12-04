package com.mathsolvenow.panda.ui.feedback;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.databinding.ActivityFeedbackBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FeedbackActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/feedback/FeedbackActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/feedback/FeedbackModel;", "Lcom/mathsolvenow/panda/databinding/ActivityFeedbackBinding;", "<init>", "()V", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeedbackActivity extends BaseActivity<FeedbackModel, ActivityFeedbackBinding> {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void t(FeedbackActivity feedbackActivity, View view) {
        feedbackActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u(final FeedbackActivity feedbackActivity, View view) {
        ((FeedbackModel) feedbackActivity.getMViewModel()).feedback(StringsKt.trim(String.valueOf(((ActivityFeedbackBinding) feedbackActivity.getMDatabind()).etContent.getText())).toString(), new Function0() { // from class: com.mathsolvenow.panda.ui.feedback.c
            public final Object invoke() {
                return FeedbackActivity.v(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v(FeedbackActivity feedbackActivity) {
        feedbackActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        View root = ((ActivityFeedbackBinding) getMDatabind()).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(root, false, true, false, true, false, true, false, 80, null);
        ((ActivityFeedbackBinding) getMDatabind()).etContent.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1000)});
        ((ActivityFeedbackBinding) getMDatabind()).etContent.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.feedback.FeedbackActivity.initView.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s != null) {
                    FeedbackActivity feedbackActivity = FeedbackActivity.this;
                    ((ActivityFeedbackBinding) feedbackActivity.getMDatabind()).btnSubmit.setEnabled(s.length() > 0);
                    ((ActivityFeedbackBinding) feedbackActivity.getMDatabind()).tvJishu.setText(s.length() + "/1000");
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        ((ActivityFeedbackBinding) getMDatabind()).btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.feedback.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackActivity.t(this.a, view);
            }
        });
        ((ActivityFeedbackBinding) getMDatabind()).btnSubmit.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.feedback.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackActivity.u(this.a, view);
            }
        });
    }
}
