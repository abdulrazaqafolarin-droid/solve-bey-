package com.mathsolvenow.panda.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.StringRes;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager;
import com.mathsolvenow.panda.databinding.DialogActionConfirmationBinding;
import com.mathsolvenow.panda.ui.dialog.ActionConfirmationSheet;
import com.mathsolvenow.panda.ui.main.home.HomeBottomSheet;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActionConfirmationSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\u001a\u0010\u0018\u001a\u00020\u00138\u0014X\u0094D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ActionConfirmationSheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogActionConfirmationBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogActionConfirmationBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "getHeightFraction", "()F", "heightFraction", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionConfirmationSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionConfirmationSheet.kt\ncom/mathsolvenow/panda/ui/dialog/ActionConfirmationSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class ActionConfirmationSheet extends HomeBottomSheet<DialogActionConfirmationBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float heightFraction = 0.9f;

    /* JADX INFO: compiled from: ActionConfirmationSheet.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ActionConfirmationSheet$Companion;", "", "<init>", "()V", "show", "", "manager", "Landroidx/fragment/app/FragmentManager;", "requestKey", "", CampaignEx.JSON_KEY_TITLE, "", "message", "continueLabel", "exitLabel", "darkBackground", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull String requestKey, @StringRes int title, @StringRes int message, @StringRes int continueLabel, @StringRes int exitLabel, boolean darkBackground) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(requestKey, "requestKey");
            String str = "actionConfirmation:" + requestKey;
            if (manager.isStateSaved() || manager.findFragmentByTag(str) != null) {
                return;
            }
            ActionConfirmationSheet actionConfirmationSheet = new ActionConfirmationSheet();
            Bundle bundle = new Bundle();
            bundle.putString("requestKey", requestKey);
            bundle.putInt(CampaignEx.JSON_KEY_TITLE, title);
            bundle.putInt("message", message);
            bundle.putInt("continueLabel", continueLabel);
            bundle.putInt("exitLabel", exitLabel);
            bundle.putBoolean("darkBackground", darkBackground);
            actionConfirmationSheet.setArguments(bundle);
            actionConfirmationSheet.showNow(manager, str);
        }

        public Companion() {
        }
    }

    public static final void h(ActionConfirmationSheet actionConfirmationSheet, View view) {
        actionConfirmationSheet.dismiss();
    }

    public static final void i(ActionConfirmationSheet actionConfirmationSheet, Bundle bundle, View view) {
        FragmentManager parentFragmentManager = actionConfirmationSheet.getParentFragmentManager();
        String string = bundle.getString("requestKey");
        if (string == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("confirmed", true);
        Unit unit = Unit.INSTANCE;
        parentFragmentManager.setFragmentResult(string, bundle2);
        actionConfirmationSheet.dismiss();
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public float getHeightFraction() {
        return this.heightFraction;
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (!requireArguments().getBoolean("darkBackground") || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightStatusBars(false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        final Bundle bundleRequireArguments = requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "requireArguments(...)");
        getBinding().title.setText(bundleRequireArguments.getInt(CampaignEx.JSON_KEY_TITLE));
        getBinding().message.setText(bundleRequireArguments.getInt("message"));
        getBinding().continueButton.setText(bundleRequireArguments.getInt("continueLabel"));
        getBinding().exitButton.setText(bundleRequireArguments.getInt("exitLabel"));
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: g1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ActionConfirmationSheet.h(this.a, view2);
            }
        });
        getBinding().exitButton.setOnClickListener(new View.OnClickListener() { // from class: g1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ActionConfirmationSheet.i(this.a, bundleRequireArguments, view2);
            }
        });
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogActionConfirmationBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogActionConfirmationBinding dialogActionConfirmationBindingInflate = DialogActionConfirmationBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogActionConfirmationBindingInflate, "inflate(...)");
        return dialogActionConfirmationBindingInflate;
    }
}
