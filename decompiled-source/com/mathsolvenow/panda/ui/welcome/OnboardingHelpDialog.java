package com.mathsolvenow.panda.ui.welcome;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingHelpDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/OnboardingHelpDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function0;", "a", "Lkotlin/jvm/functions/Function0;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "onDismissListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardingHelpDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    public static final void d(OnboardingHelpDialog onboardingHelpDialog, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_how_to_use_getstared);
        onboardingHelpDialog.dismiss();
    }

    public static final void e(OnboardingHelpDialog onboardingHelpDialog, View view) {
        onboardingHelpDialog.dismiss();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_how_to_use_close);
    }

    @Nullable
    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    @SuppressLint({"SetTextI18n"})
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_onboarding_help, container, false);
        ShapeTextView shapeTextViewFindViewById = viewInflate.findViewById(R.id.btnStart);
        View viewFindViewById = viewInflate.findViewById(R.id.viewClose);
        ((TextView) viewInflate.findViewById(2131363600)).setText(getString(R.string.how_to_use) + "?");
        shapeTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnboardingHelpDialog.d(this.a, view);
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnboardingHelpDialog.e(this.a, view);
            }
        });
        return viewInflate;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout((int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.84d), -2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.onboarding_how_to_use);
        firebaseLogger.logEvent(FirebaseEvent.onboarding_how_to_use_video_play);
        setCancelable(false);
    }

    public final void setOnDismissListener(@Nullable Function0<Unit> function0) {
        this.onDismissListener = function0;
    }
}
