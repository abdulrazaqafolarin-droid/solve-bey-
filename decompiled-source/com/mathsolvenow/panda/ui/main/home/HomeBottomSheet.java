package com.mathsolvenow.panda.ui.main.home;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomeBottomSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H$¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u0005R\u0018\u0010\u001d\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0014X\u0094D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Landroidx/viewbinding/ViewBinding;", "T", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "getTheme", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "onCreateDialog", "(Landroid/os/Bundle;)Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/viewbinding/ViewBinding;", "state", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onStart", "onDestroyView", "a", "Landroidx/viewbinding/ViewBinding;", "currentBinding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "contentBottom", "", "c", "F", "getHeightFraction", "()F", "heightFraction", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "binding", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeBottomSheet.kt\ncom/mathsolvenow/panda/ui/main/home/HomeBottomSheet\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,84:1\n157#2,8:85\n*S KotlinDebug\n*F\n+ 1 HomeBottomSheet.kt\ncom/mathsolvenow/panda/ui/main/home/HomeBottomSheet\n*L\n75#1:85,8\n*E\n"})
public abstract class HomeBottomSheet<T extends ViewBinding> extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public T currentBinding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int contentBottom;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float heightFraction = 0.82f;

    public static final void d(HomeBottomSheet homeBottomSheet, DialogInterface dialogInterface) {
        View root;
        T t = homeBottomSheet.currentBinding;
        Object parent = (t == null || (root = t.getRoot()) == null) ? null : root.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setBackgroundTintList(null);
            view.setBackground(new ColorDrawable(0));
        }
    }

    public static final WindowInsetsCompat e(HomeBottomSheet homeBottomSheet, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, view.getPaddingTop(), insets.right, homeBottomSheet.contentBottom + insets.bottom);
        return windowInsetsCompat;
    }

    @NotNull
    public final T getBinding() {
        T t = this.currentBinding;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public float getHeightFraction() {
        return this.heightFraction;
    }

    public int getTheme() {
        return R.style.HomeBottomSheetDialog;
    }

    @NotNull
    public abstract T inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container);

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle state) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        T t = (T) inflateBinding(inflater, container);
        this.currentBinding = t;
        this.contentBottom = t.getRoot().getPaddingBottom();
        View root = t.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        this.currentBinding = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        BottomSheetDialog dialog = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? dialog : null;
        if (bottomSheetDialog == null) {
            return;
        }
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            window.setDimAmount(0.32f);
            if (Build.VERSION.SDK_INT >= 29) {
                androidx.activity.o.a(window, false);
                androidx.activity.p.a(window, false);
            }
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            insetsController.setAppearanceLightStatusBars(!appearanceManager.isDarkMode(contextRequireContext));
        }
        BottomSheetBehavior behavior = bottomSheetDialog.getBehavior();
        behavior.setMaxHeight((int) (getResources().getDisplayMetrics().heightPixels * getHeightFraction()));
        behavior.setSkipCollapsed(true);
        behavior.setState(3);
        ViewCompat.setOnApplyWindowInsetsListener(getBinding().getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.home.a
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return HomeBottomSheet.e(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(getBinding().getRoot());
    }

    @NotNull
    public BottomSheetDialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.main.home.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                HomeBottomSheet.d(this.a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }
}
