package com.mathsolvenow.panda.ui.multiphoto;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.DialogExitMultiPhotoBinding;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExitMultiPhotoDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/ExitMultiPhotoDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lkotlin/Function0;", "a", "Lkotlin/jvm/functions/Function0;", "getOnExitClick", "()Lkotlin/jvm/functions/Function0;", "setOnExitClick", "(Lkotlin/jvm/functions/Function0;)V", "onExitClick", "Lcom/mathsolvenow/panda/databinding/DialogExitMultiPhotoBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/databinding/DialogExitMultiPhotoBinding;", "_binding", "e", "()Lcom/mathsolvenow/panda/databinding/DialogExitMultiPhotoBinding;", "binding", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExitMultiPhotoDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onExitClick;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DialogExitMultiPhotoBinding _binding;

    public static final void f(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
    }

    public static final void g(ExitMultiPhotoDialog exitMultiPhotoDialog, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Exit_Dialog_Keep);
        exitMultiPhotoDialog.dismiss();
    }

    public static final void h(ExitMultiPhotoDialog exitMultiPhotoDialog, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Exit_Dialog_Exit);
        Function0<Unit> function0 = exitMultiPhotoDialog.onExitClick;
        if (function0 != null) {
            function0.invoke();
        }
        exitMultiPhotoDialog.dismiss();
    }

    public final DialogExitMultiPhotoBinding e() {
        DialogExitMultiPhotoBinding dialogExitMultiPhotoBinding = this._binding;
        Intrinsics.checkNotNull(dialogExitMultiPhotoBinding);
        return dialogExitMultiPhotoBinding;
    }

    @Nullable
    public final Function0<Unit> getOnExitClick() {
        return this.onExitClick;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ExitMultiPhotoDialog.f(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogExitMultiPhotoBinding.inflate(inflater, container, false);
        ShapeConstraintLayout root = e().getRoot();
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
        e().btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExitMultiPhotoDialog.g(this.a, view2);
            }
        });
        e().btnExit.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExitMultiPhotoDialog.h(this.a, view2);
            }
        });
    }

    public final void setOnExitClick(@Nullable Function0<Unit> function0) {
        this.onExitClick = function0;
    }
}
