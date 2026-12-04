package com.mathsolvenow.panda.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.ClickUtils;
import com.blankj.utilcode.util.StringUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.DialogUpgradePopupMoreVipBinding;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.UpgradePopupMoreVipDialog;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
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

/* JADX INFO: compiled from: UpgradePopupMoreVipDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR*\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010*¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/UpgradePopupMoreVipDialog;", "Lcom/mathsolvenow/panda/ui/dialog/StatelessDialogFragment;", "<init>", "()V", "", "h", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "dismiss", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getOnShowListener", "()Lkotlin/jvm/functions/Function0;", "setOnShowListener", "(Lkotlin/jvm/functions/Function0;)V", "OnShowListener", "e", "getOnUnlockClickListener", "setOnUnlockClickListener", "onUnlockClickListener", "f", "getOnWatchAdClickListener", "setOnWatchAdClickListener", "onWatchAdClickListener", "Lcom/mathsolvenow/panda/databinding/DialogUpgradePopupMoreVipBinding;", "g", "Lcom/mathsolvenow/panda/databinding/DialogUpgradePopupMoreVipBinding;", "_binding", "()Lcom/mathsolvenow/panda/databinding/DialogUpgradePopupMoreVipBinding;", "binding", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpgradePopupMoreVipDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpgradePopupMoreVipDialog.kt\ncom/mathsolvenow/panda/ui/dialog/UpgradePopupMoreVipDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,119:1\n28#2:120\n*S KotlinDebug\n*F\n+ 1 UpgradePopupMoreVipDialog.kt\ncom/mathsolvenow/panda/ui/dialog/UpgradePopupMoreVipDialog\n*L\n45#1:120\n*E\n"})
public final class UpgradePopupMoreVipDialog extends StatelessDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> OnShowListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onUnlockClickListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onWatchAdClickListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public DialogUpgradePopupMoreVipBinding _binding;

    /* JADX INFO: compiled from: UpgradePopupMoreVipDialog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/UpgradePopupMoreVipDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/mathsolvenow/panda/ui/dialog/UpgradePopupMoreVipDialog;", "onUnlockClick", "Lkotlin/Function0;", "", "onWatchAdClick", "onDismiss", "onShowListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpgradePopupMoreVipDialog newInstance$default(Companion companion, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            if ((i & 4) != 0) {
                function2 = null;
            }
            if ((i & 8) != 0) {
                function3 = null;
            }
            return companion.newInstance(function0, function1, function2, function3);
        }

        @NotNull
        public final UpgradePopupMoreVipDialog newInstance(@Nullable Function0<Unit> onUnlockClick, @Nullable Function0<Unit> onWatchAdClick, @Nullable Function0<Unit> onDismiss, @Nullable Function0<Unit> onShowListener) {
            UpgradePopupMoreVipDialog upgradePopupMoreVipDialog = new UpgradePopupMoreVipDialog();
            upgradePopupMoreVipDialog.setOnShowListener(onShowListener);
            upgradePopupMoreVipDialog.setOnUnlockClickListener(onUnlockClick);
            upgradePopupMoreVipDialog.setOnWatchAdClickListener(onWatchAdClick);
            upgradePopupMoreVipDialog.setSafeOnDismissListener(onDismiss);
            return upgradePopupMoreVipDialog;
        }

        public Companion() {
        }
    }

    public static final void g(UpgradePopupMoreVipDialog upgradePopupMoreVipDialog, DialogInterface dialogInterface) {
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
        Function0<Unit> function0 = upgradePopupMoreVipDialog.OnShowListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void h() {
        f().btnClose.setOnClickListener(new View.OnClickListener() { // from class: g1.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradePopupMoreVipDialog.i(this.a, view);
            }
        });
        if (((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).getBoolean(QSViewModel.KEY_IS_TRIAL_PERIOD, false)) {
            f().btnUnlock.setText(StringUtils.getString(R.string.unlock_with_free_trial));
        } else {
            f().btnUnlock.setText(StringUtils.getString(R.string.upgrade_now));
        }
        f().layoutUnlock.setOnClickListener(new View.OnClickListener() { // from class: g1.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradePopupMoreVipDialog.j(this.a, view);
            }
        });
        ClickUtils.expandClickArea(f().btnWatchAd, 100);
        f().btnWatchAd.setOnClickListener(new View.OnClickListener() { // from class: g1.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradePopupMoreVipDialog.k(this.a, view);
            }
        });
    }

    public static final void i(UpgradePopupMoreVipDialog upgradePopupMoreVipDialog, View view) {
        upgradePopupMoreVipDialog.dismiss();
    }

    public static final void j(UpgradePopupMoreVipDialog upgradePopupMoreVipDialog, View view) {
        Function0<Unit> function0 = upgradePopupMoreVipDialog.onUnlockClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void k(UpgradePopupMoreVipDialog upgradePopupMoreVipDialog, View view) {
        Function0<Unit> function0 = upgradePopupMoreVipDialog.onWatchAdClickListener;
        if (function0 != null) {
            function0.invoke();
        }
        upgradePopupMoreVipDialog.dismiss();
    }

    @Override // com.mathsolvenow.panda.ui.dialog.StatelessDialogFragment
    public void dismiss() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final DialogUpgradePopupMoreVipBinding f() {
        DialogUpgradePopupMoreVipBinding dialogUpgradePopupMoreVipBinding = this._binding;
        Intrinsics.checkNotNull(dialogUpgradePopupMoreVipBinding);
        return dialogUpgradePopupMoreVipBinding;
    }

    @Nullable
    public final Function0<Unit> getOnShowListener() {
        return this.OnShowListener;
    }

    @Nullable
    public final Function0<Unit> getOnUnlockClickListener() {
        return this.onUnlockClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnWatchAdClickListener() {
        return this.onWatchAdClickListener;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g1.d1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                UpgradePopupMoreVipDialog.g(this.a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogUpgradePopupMoreVipBinding.inflate(inflater, container, false);
        FrameLayout root = f().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        h();
    }

    public final void setOnShowListener(@Nullable Function0<Unit> function0) {
        this.OnShowListener = function0;
    }

    public final void setOnUnlockClickListener(@Nullable Function0<Unit> function0) {
        this.onUnlockClickListener = function0;
    }

    public final void setOnWatchAdClickListener(@Nullable Function0<Unit> function0) {
        this.onWatchAdClickListener = function0;
    }
}
