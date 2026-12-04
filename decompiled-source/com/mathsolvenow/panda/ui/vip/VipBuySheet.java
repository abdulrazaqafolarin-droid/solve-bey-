package com.mathsolvenow.panda.ui.vip;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.mathsolvenow.panda.databinding.DialogVipBuyBinding;
import com.mathsolvenow.panda.ui.main.home.HomeBottomSheet;
import com.mathsolvenow.panda.ui.view.TopRoundedClipLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipBuySheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0014X\u0094D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuySheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogVipBuyBinding;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment$Host;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogVipBuyBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "", "purchased", "routeToHome", "onPaywallClosed", "(ZZ)V", "purchasing", "onPurchaseStateChanged", "(Z)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "getHeightFraction", "()F", "heightFraction", "e", "Z", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipBuySheet extends HomeBottomSheet<DialogVipBuyBinding> implements VipBuyFragment.Host {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DOCUMENT_KEY = "document";

    @NotNull
    public static final String RESULT_KEY = "studyPaywallClosed";

    @NotNull
    public static final String TAG = "studyPaywall";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float heightFraction = 0.94f;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean purchasing;

    /* JADX INFO: compiled from: VipBuySheet.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuySheet$Companion;", "", "<init>", "()V", "TAG", "", "RESULT_KEY", "DOCUMENT_KEY", "newInstance", "Lcom/mathsolvenow/panda/ui/vip/VipBuySheet;", "from", VipBuySheet.DOCUMENT_KEY, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VipBuySheet newInstance(@NotNull String from, @NotNull String document) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(document, VipBuySheet.DOCUMENT_KEY);
            VipBuySheet vipBuySheet = new VipBuySheet();
            vipBuySheet.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("from", from), TuplesKt.to(VipBuySheet.DOCUMENT_KEY, document)}));
            return vipBuySheet;
        }

        public Companion() {
        }
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public float getHeightFraction() {
        return this.heightFraction;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Bundle arguments = getArguments();
            parentFragmentManager.setFragmentResult(RESULT_KEY, BundleKt.bundleOf(new Pair[]{TuplesKt.to(DOCUMENT_KEY, arguments != null ? arguments.getString(DOCUMENT_KEY) : null)}));
        }
    }

    @Override // com.mathsolvenow.panda.ui.vip.VipBuyFragment.Host
    public void onPaymentResult(@NotNull String str) {
        VipBuyFragment.Host.DefaultImpls.onPaymentResult(this, str);
    }

    @Override // com.mathsolvenow.panda.ui.vip.VipBuyFragment.Host
    public void onPaywallClosed(boolean purchased, boolean routeToHome) {
        dismiss();
    }

    @Override // com.mathsolvenow.panda.ui.vip.VipBuyFragment.Host
    public void onPurchaseStateChanged(boolean purchasing) {
        BottomSheetBehavior behavior;
        this.purchasing = purchasing;
        setCancelable(!purchasing);
        BottomSheetDialog dialog = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? dialog : null;
        if (bottomSheetDialog == null || (behavior = bottomSheetDialog.getBehavior()) == null) {
            return;
        }
        behavior.setDraggable(!purchasing);
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public void onStart() {
        BottomSheetBehavior behavior;
        super.onStart();
        TopRoundedClipLayout root = getBinding().getRoot();
        ViewGroup.LayoutParams layoutParams = getBinding().getRoot().getLayoutParams();
        layoutParams.height = (int) (getResources().getDisplayMetrics().heightPixels * getHeightFraction());
        root.setLayoutParams(layoutParams);
        BottomSheetDialog dialog = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? dialog : null;
        if (bottomSheetDialog == null || (behavior = bottomSheetDialog.getBehavior()) == null) {
            return;
        }
        behavior.setDraggable(!this.purchasing);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        if (getChildFragmentManager().findFragmentById(getBinding().paywallContainer.getId()) == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            int id = getBinding().paywallContainer.getId();
            VipBuyFragment.Companion companion = VipBuyFragment.INSTANCE;
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("from") : null;
            if (string == null) {
                string = "";
            }
            fragmentTransactionBeginTransaction.replace(id, VipBuyFragment.Companion.newInstance$default(companion, string, false, true, 2, null)).commit();
        }
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogVipBuyBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogVipBuyBinding dialogVipBuyBindingInflate = DialogVipBuyBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogVipBuyBindingInflate, "inflate(...)");
        return dialogVipBuyBindingInflate;
    }
}
