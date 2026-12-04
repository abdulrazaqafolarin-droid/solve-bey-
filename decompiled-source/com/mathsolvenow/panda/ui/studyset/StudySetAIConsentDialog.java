package com.mathsolvenow.panda.ui.studyset;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.DialogStudySetAiConsentBinding;
import com.mathsolvenow.panda.ui.dialog.BaseDialogFragment;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetAIConsentDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetAIConsentDialog;", "Lcom/mathsolvenow/panda/ui/dialog/BaseDialogFragment;", "Lcom/mathsolvenow/panda/databinding/DialogStudySetAiConsentBinding;", "<init>", "()V", "", "isFullScreen", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "initializeViewBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogStudySetAiConsentBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "allowed", "e", "(Z)V", "h", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetAIConsentDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetAIConsentDialog.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetAIConsentDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class StudySetAIConsentDialog extends BaseDialogFragment<DialogStudySetAiConsentBinding> {

    @NotNull
    public static final String RESULT = "studySetAIConsentResult";

    @NotNull
    public static final String TAG = "studySetAIConsent";

    public static final void f(StudySetAIConsentDialog studySetAIConsentDialog, View view) {
        studySetAIConsentDialog.e(true);
    }

    public static final void g(StudySetAIConsentDialog studySetAIConsentDialog, View view) {
        studySetAIConsentDialog.e(false);
    }

    public final void e(boolean allowed) {
        h(allowed);
        dismiss();
    }

    public final void h(boolean allowed) {
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Bundle bundle = new Bundle();
        bundle.putBoolean("allowed", allowed);
        Unit unit = Unit.INSTANCE;
        parentFragmentManager.setFragmentResult(RESULT, bundle);
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    public boolean isFullScreen() {
        return true;
    }

    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        h(false);
        super.onCancel(dialog);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        String string = getString(R.string.ss_create_privacy);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = getString(R.string.ss_create_consent_message) + "\n\n" + string;
        AppCompatTextView appCompatTextView = getBinding().message;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ClickableSpan() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetAIConsentDialog$onViewCreated$1$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Object obj;
                Intrinsics.checkNotNullParameter(widget, "widget");
                StudySetAIConsentDialog studySetAIConsentDialog = this.a;
                try {
                    Result.Companion companion = Result.Companion;
                    studySetAIConsentDialog.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://solvely.ai/privacy-policy")));
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    ToastUtils.showShort(R.string.ss_create_error);
                }
            }
        }, str.length() - string.length(), str.length(), 33);
        appCompatTextView.setText(spannableString);
        getBinding().message.setMovementMethod(LinkMovementMethod.getInstance());
        getBinding().allowButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StudySetAIConsentDialog.f(this.a, view2);
            }
        });
        getBinding().declineButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StudySetAIConsentDialog.g(this.a, view2);
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    @NotNull
    public DialogStudySetAiConsentBinding initializeViewBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogStudySetAiConsentBinding dialogStudySetAiConsentBindingInflate = DialogStudySetAiConsentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogStudySetAiConsentBindingInflate, "inflate(...)");
        return dialogStudySetAiConsentBindingInflate;
    }
}
