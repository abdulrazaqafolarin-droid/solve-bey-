package com.mathsolvenow.libbaseimpl.ext;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoadingDialogExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\n\u0010\n\u001a\u00020\u0003*\u00020\u000b\u001a\n\u0010\n\u001a\u00020\u0003*\u00020\t\u001a\f\u0010\f\u001a\u00020\u0003*\u0004\u0018\u00010\u0001\"\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"loadingDialog", "Lcom/mathsolvenow/libbaseimpl/ext/LoadingDialog;", "showLoadingExt", "", "Landroidx/appcompat/app/AppCompatActivity;", "message", "", "isCancel", "", "Landroidx/fragment/app/Fragment;", "dismissLoadingExt", "Landroid/app/Activity;", "safeDismiss", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoadingDialogExtKt {

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static LoadingDialog loadingDialog;

    public static final void dismissLoadingExt(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (activity.isFinishing()) {
            return;
        }
        LoadingDialog loadingDialog2 = loadingDialog;
        if (loadingDialog2 != null) {
            safeDismiss(loadingDialog2);
        }
        loadingDialog = null;
    }

    public static final void safeDismiss(@Nullable LoadingDialog loadingDialog2) {
        if (loadingDialog2 != null) {
            try {
                if (!loadingDialog2.isAdded() || loadingDialog2.isRemoving()) {
                    return;
                }
                loadingDialog2.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static final void showLoadingExt(@NotNull AppCompatActivity appCompatActivity, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        try {
            if (appCompatActivity.isFinishing()) {
                return;
            }
            if (loadingDialog == null) {
                loadingDialog = new LoadingDialog();
            }
            LoadingDialog loadingDialog2 = loadingDialog;
            if (loadingDialog2 != null) {
                loadingDialog2.setCancelable(z);
            }
            LoadingDialog loadingDialog3 = loadingDialog;
            if (loadingDialog3 != null) {
                loadingDialog3.setMessage(str);
            }
            LoadingDialog loadingDialog4 = loadingDialog;
            if (loadingDialog4 == null || !loadingDialog4.isAdded()) {
                LoadingDialog loadingDialog5 = loadingDialog;
                if (loadingDialog5 == null || !loadingDialog5.isVisible()) {
                    appCompatActivity.getSupportFragmentManager().executePendingTransactions();
                    LoadingDialog loadingDialog6 = loadingDialog;
                    if (loadingDialog6 != null) {
                        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        loadingDialog6.show(supportFragmentManager);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void showLoadingExt$default(AppCompatActivity appCompatActivity, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        showLoadingExt(appCompatActivity, str, z);
    }

    public static /* synthetic */ void showLoadingExt$default(Fragment fragment, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        showLoadingExt(fragment, str, z);
    }

    public static final void dismissLoadingExt(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        LoadingDialog loadingDialog2 = loadingDialog;
        if (loadingDialog2 != null) {
            safeDismiss(loadingDialog2);
        }
        loadingDialog = null;
    }

    public static final void showLoadingExt(@NotNull Fragment fragment, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (loadingDialog == null) {
                    loadingDialog = new LoadingDialog();
                }
                LoadingDialog loadingDialog2 = loadingDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.setCancelable(z);
                }
                LoadingDialog loadingDialog3 = loadingDialog;
                if (loadingDialog3 != null) {
                    loadingDialog3.setMessage(str);
                }
                LoadingDialog loadingDialog4 = loadingDialog;
                if (loadingDialog4 == null || !loadingDialog4.isAdded()) {
                    LoadingDialog loadingDialog5 = loadingDialog;
                    if (loadingDialog5 == null || !loadingDialog5.isVisible()) {
                        activity.getSupportFragmentManager().executePendingTransactions();
                        LoadingDialog loadingDialog6 = loadingDialog;
                        if (loadingDialog6 != null) {
                            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            loadingDialog6.show(supportFragmentManager);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
