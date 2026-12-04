package com.mathsolvenow.panda.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.blankj.utilcode.util.ResourceUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.databinding.DialogChangeAppearanceBinding;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChangeAppearanceDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010.\u001a\n )*\u0004\u0018\u00010(0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010&R\u0014\u00103\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onStart", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "mode", "i", "(I)V", "Lcom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog$OnAppearanceChangeListener;", "a", "Lcom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog$OnAppearanceChangeListener;", "getOnAppearanceChangeListener", "()Lcom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog$OnAppearanceChangeListener;", "setOnAppearanceChangeListener", "(Lcom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog$OnAppearanceChangeListener;)V", "onAppearanceChangeListener", "Lcom/mathsolvenow/panda/databinding/DialogChangeAppearanceBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/databinding/DialogChangeAppearanceBinding;", "_binding", "c", "I", "contentBottom", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "l", "()Landroid/graphics/drawable/Drawable;", "endDrawable", "e", "current", CampaignEx.JSON_KEY_AD_K, "()Lcom/mathsolvenow/panda/databinding/DialogChangeAppearanceBinding;", "binding", "OnAppearanceChangeListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangeAppearanceDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeAppearanceDialog.kt\ncom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,123:1\n157#2,8:124\n*S KotlinDebug\n*F\n+ 1 ChangeAppearanceDialog.kt\ncom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog\n*L\n78#1:124,8\n*E\n"})
public final class ChangeAppearanceDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public OnAppearanceChangeListener onAppearanceChangeListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DialogChangeAppearanceBinding _binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int contentBottom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy endDrawable = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.view.f
        public final Object invoke() {
            return ChangeAppearanceDialog.j();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int current = AppearanceManager.INSTANCE.getSavedMode();

    /* JADX INFO: compiled from: ChangeAppearanceDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/ChangeAppearanceDialog$OnAppearanceChangeListener;", "", "onAppearanceChanged", "", "mode", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnAppearanceChangeListener {
        void onAppearanceChanged(int mode);
    }

    public static final Drawable j() {
        return ResourceUtils.getDrawable(R.mipmap.ic_selected);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(2131362220);
        if (frameLayout != null) {
            frameLayout.setBackground(new ColorDrawable(0));
        }
    }

    public static final WindowInsetsCompat n(ChangeAppearanceDialog changeAppearanceDialog, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, view.getPaddingTop(), insets.right, changeAppearanceDialog.contentBottom + insets.bottom);
        return windowInsetsCompat;
    }

    public static final void o(ChangeAppearanceDialog changeAppearanceDialog, View view) {
        changeAppearanceDialog.i(2);
    }

    public static final void p(ChangeAppearanceDialog changeAppearanceDialog, View view) {
        changeAppearanceDialog.dismiss();
    }

    public static final void q(ChangeAppearanceDialog changeAppearanceDialog, View view) {
        changeAppearanceDialog.i(-1);
    }

    public static final void r(ChangeAppearanceDialog changeAppearanceDialog, View view) {
        changeAppearanceDialog.i(1);
    }

    @Nullable
    public final OnAppearanceChangeListener getOnAppearanceChangeListener() {
        return this.onAppearanceChangeListener;
    }

    public final void i(int mode) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Setting_ColorMode_Change, MapsKt.mapOf(new Pair[]{TuplesKt.to("ChangeFrom", appearanceManager.getCurModeType(this.current)), TuplesKt.to("ColorMode", appearanceManager.getCurModeType(mode))}));
        appearanceManager.applyMode(mode);
        OnAppearanceChangeListener onAppearanceChangeListener = this.onAppearanceChangeListener;
        if (onAppearanceChangeListener != null) {
            onAppearanceChangeListener.onAppearanceChanged(mode);
        }
        dismiss();
    }

    public final DialogChangeAppearanceBinding k() {
        DialogChangeAppearanceBinding dialogChangeAppearanceBinding = this._binding;
        Intrinsics.checkNotNull(dialogChangeAppearanceBinding);
        return dialogChangeAppearanceBinding;
    }

    public final Drawable l() {
        return (Drawable) this.endDrawable.getValue();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.view.d
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ChangeAppearanceDialog.m(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogChangeAppearanceBinding.inflate(inflater, container, false);
        this.contentBottom = k().getRoot().getPaddingBottom();
        ShapeConstraintLayout root = k().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setNavigationBarColor(0);
            if (Build.VERSION.SDK_INT >= 29) {
                androidx.activity.p.a(window, false);
            }
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            insetsController.setAppearanceLightNavigationBars(!appearanceManager.isDarkMode(contextRequireContext));
        }
        ViewCompat.setOnApplyWindowInsetsListener(k().getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.view.e
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ChangeAppearanceDialog.n(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(k().getRoot());
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        ShapeTextView shapeTextView = k().txtAuto;
        if (this.current == -1) {
            shapeTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, l(), (Drawable) null);
        }
        shapeTextView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChangeAppearanceDialog.q(this.a, view2);
            }
        });
        ShapeTextView shapeTextView2 = k().txtLight;
        if (this.current == 1) {
            shapeTextView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, l(), (Drawable) null);
        }
        shapeTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChangeAppearanceDialog.r(this.a, view2);
            }
        });
        ShapeTextView shapeTextView3 = k().txtDark;
        if (this.current == 2) {
            shapeTextView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, l(), (Drawable) null);
        }
        shapeTextView3.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChangeAppearanceDialog.o(this.a, view2);
            }
        });
        k().viewClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChangeAppearanceDialog.p(this.a, view2);
            }
        });
    }

    public final void setOnAppearanceChangeListener(@Nullable OnAppearanceChangeListener onAppearanceChangeListener) {
        this.onAppearanceChangeListener = onAppearanceChangeListener;
    }
}
