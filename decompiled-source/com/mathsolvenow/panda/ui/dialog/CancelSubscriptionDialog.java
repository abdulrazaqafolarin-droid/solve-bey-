package com.mathsolvenow.panda.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.databinding.DialogCancelSubscriptionBinding;
import com.mathsolvenow.panda.ui.dialog.CancelSubscriptionDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CancelSubscriptionDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/CancelSubscriptionDialog;", "Lcom/mathsolvenow/panda/ui/dialog/StatelessDialogFragment;", "<init>", "()V", "", "h", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "onConfirmCancel", "Lcom/mathsolvenow/panda/databinding/DialogCancelSubscriptionBinding;", "e", "Lcom/mathsolvenow/panda/databinding/DialogCancelSubscriptionBinding;", "_binding", "f", "()Lcom/mathsolvenow/panda/databinding/DialogCancelSubscriptionBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancelSubscriptionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelSubscriptionDialog.kt\ncom/mathsolvenow/panda/ui/dialog/CancelSubscriptionDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,92:1\n28#2:93\n*S KotlinDebug\n*F\n+ 1 CancelSubscriptionDialog.kt\ncom/mathsolvenow/panda/ui/dialog/CancelSubscriptionDialog\n*L\n35#1:93\n*E\n"})
public final class CancelSubscriptionDialog extends StatelessDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onConfirmCancel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public DialogCancelSubscriptionBinding _binding;

    /* JADX INFO: compiled from: CancelSubscriptionDialog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/CancelSubscriptionDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/mathsolvenow/panda/ui/dialog/CancelSubscriptionDialog;", "onConfirmCancel", "Lkotlin/Function0;", "", "onDismiss", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CancelSubscriptionDialog newInstance$default(Companion companion, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.newInstance(function0, function1);
        }

        @NotNull
        public final CancelSubscriptionDialog newInstance(@NotNull Function0<Unit> onConfirmCancel, @Nullable Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(onConfirmCancel, "onConfirmCancel");
            CancelSubscriptionDialog cancelSubscriptionDialog = new CancelSubscriptionDialog();
            cancelSubscriptionDialog.onConfirmCancel = onConfirmCancel;
            cancelSubscriptionDialog.setSafeOnDismissListener(onDismiss);
            return cancelSubscriptionDialog;
        }

        public Companion() {
        }
    }

    public static final void g(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    private final void h() {
        f().ivClose.setOnClickListener(new View.OnClickListener() { // from class: g1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionDialog.i(this.a, view);
            }
        });
        f().btnKeep.setOnClickListener(new View.OnClickListener() { // from class: g1.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionDialog.j(this.a, view);
            }
        });
        f().btnConfirmCancel.setOnClickListener(new View.OnClickListener() { // from class: g1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionDialog.k(this.a, view);
            }
        });
    }

    public static final void i(CancelSubscriptionDialog cancelSubscriptionDialog, View view) {
        cancelSubscriptionDialog.dismiss();
    }

    public static final void j(CancelSubscriptionDialog cancelSubscriptionDialog, View view) {
        cancelSubscriptionDialog.dismiss();
    }

    public static final void k(CancelSubscriptionDialog cancelSubscriptionDialog, View view) {
        Function0<Unit> function0 = cancelSubscriptionDialog.onConfirmCancel;
        if (function0 != null) {
            function0.invoke();
        }
        cancelSubscriptionDialog.dismiss();
    }

    public final DialogCancelSubscriptionBinding f() {
        DialogCancelSubscriptionBinding dialogCancelSubscriptionBinding = this._binding;
        Intrinsics.checkNotNull(dialogCancelSubscriptionBinding);
        return dialogCancelSubscriptionBinding;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g1.g
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                CancelSubscriptionDialog.g(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogCancelSubscriptionBinding.inflate(inflater, container, false);
        ShapeConstraintLayout root = f().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        h();
    }
}
