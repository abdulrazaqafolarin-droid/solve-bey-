package com.mathsolvenow.panda.ui.login.qr;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.databinding.DialogQrGuideBinding;
import com.mathsolvenow.panda.ui.main.home.HomeBottomSheet;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrGuideSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0014X\u0094D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrGuideSheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogQrGuideBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogQrGuideBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "state", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "getHeightFraction", "()F", "heightFraction", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QrGuideSheet extends HomeBottomSheet<DialogQrGuideBinding> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float heightFraction = 1.0f;

    public static final void g(QrGuideSheet qrGuideSheet, View view) {
        qrGuideSheet.dismiss();
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    public float getHeightFraction() {
        return this.heightFraction;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle state) {
        Insets insets;
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(requireActivity().getWindow().getDecorView());
        int i = (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.statusBars())) == null) ? 0 : insets.top;
        ShapeLinearLayout root = getBinding().getRoot();
        ViewGroup.LayoutParams layoutParams = getBinding().getRoot().getLayoutParams();
        layoutParams.height = (getResources().getDisplayMetrics().heightPixels - i) - ((int) (59 * getResources().getDisplayMetrics().density));
        root.setLayoutParams(layoutParams);
        getBinding().close.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.login.qr.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QrGuideSheet.g(this.a, view2);
            }
        });
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogQrGuideBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogQrGuideBinding dialogQrGuideBindingInflate = DialogQrGuideBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogQrGuideBindingInflate, "inflate(...)");
        return dialogQrGuideBindingInflate;
    }
}
