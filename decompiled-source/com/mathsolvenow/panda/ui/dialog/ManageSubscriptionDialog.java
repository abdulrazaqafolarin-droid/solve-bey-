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
import com.mathsolvenow.panda.databinding.DialogManageSubscriptionBinding;
import com.mathsolvenow.panda.ui.dialog.ManageSubscriptionDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManageSubscriptionDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ManageSubscriptionDialog;", "Lcom/mathsolvenow/panda/ui/dialog/StatelessDialogFragment;", "<init>", "()V", "", "i", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "m", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "onCancelClick", "Lcom/mathsolvenow/panda/databinding/DialogManageSubscriptionBinding;", "e", "Lcom/mathsolvenow/panda/databinding/DialogManageSubscriptionBinding;", "_binding", "", "g", "()J", "expiresTimestamp", "f", "()Lcom/mathsolvenow/panda/databinding/DialogManageSubscriptionBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManageSubscriptionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManageSubscriptionDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ManageSubscriptionDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,123:1\n28#2:124\n*S KotlinDebug\n*F\n+ 1 ManageSubscriptionDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ManageSubscriptionDialog\n*L\n42#1:124\n*E\n"})
public final class ManageSubscriptionDialog extends StatelessDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onCancelClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public DialogManageSubscriptionBinding _binding;

    /* JADX INFO: compiled from: ManageSubscriptionDialog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ManageSubscriptionDialog$Companion;", "", "<init>", "()V", "", "expiresTimestamp", "Lkotlin/Function0;", "", "onCancelClick", "onDismiss", "Lcom/mathsolvenow/panda/ui/dialog/ManageSubscriptionDialog;", "newInstance", "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/ui/dialog/ManageSubscriptionDialog;", "timestamp", "", "a", "(J)Ljava/lang/String;", "ARG_EXPIRES_TIMESTAMP", "Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ManageSubscriptionDialog newInstance$default(Companion companion, long j, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            return companion.newInstance(j, function0, function1);
        }

        public final String a(long timestamp) {
            if (timestamp <= 0) {
                return "";
            }
            String str = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH).format(new Date(timestamp));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @NotNull
        public final ManageSubscriptionDialog newInstance(long expiresTimestamp, @NotNull Function0<Unit> onCancelClick, @Nullable Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
            ManageSubscriptionDialog manageSubscriptionDialog = new ManageSubscriptionDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("arg_expires_timestamp", expiresTimestamp);
            manageSubscriptionDialog.setArguments(bundle);
            manageSubscriptionDialog.onCancelClick = onCancelClick;
            manageSubscriptionDialog.setSafeOnDismissListener(onDismiss);
            return manageSubscriptionDialog;
        }

        public Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(DialogInterface dialogInterface) {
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

    private final void i() {
        f().ivClose.setOnClickListener(new View.OnClickListener() { // from class: g1.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageSubscriptionDialog.j(this.a, view);
            }
        });
        f().btnPrimary.setOnClickListener(new View.OnClickListener() { // from class: g1.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageSubscriptionDialog.k(this.a, view);
            }
        });
        f().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: g1.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageSubscriptionDialog.l(this.a, view);
            }
        });
    }

    public static final void j(ManageSubscriptionDialog manageSubscriptionDialog, View view) {
        manageSubscriptionDialog.dismiss();
    }

    public static final void k(ManageSubscriptionDialog manageSubscriptionDialog, View view) {
        manageSubscriptionDialog.dismiss();
    }

    public static final void l(ManageSubscriptionDialog manageSubscriptionDialog, View view) {
        Function0<Unit> function0 = manageSubscriptionDialog.onCancelClick;
        if (function0 != null) {
            function0.invoke();
        }
        manageSubscriptionDialog.dismiss();
    }

    public final DialogManageSubscriptionBinding f() {
        DialogManageSubscriptionBinding dialogManageSubscriptionBinding = this._binding;
        Intrinsics.checkNotNull(dialogManageSubscriptionBinding);
        return dialogManageSubscriptionBinding;
    }

    public final long g() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getLong("arg_expires_timestamp");
        }
        return 0L;
    }

    public final void m() {
        f().tvDateValue.setText(INSTANCE.a(g()));
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g1.k
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ManageSubscriptionDialog.h(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogManageSubscriptionBinding.inflate(inflater, container, false);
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
        m();
        i();
    }
}
