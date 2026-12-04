package com.mathsolvenow.panda.ui.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StatelessDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u001a\u0010\u0019\u001a\u00020\u00148\u0014X\u0094D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R*\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0016¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/StatelessDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "dismiss", "", "a", "Z", "getRetainOnConfigChange", "()Z", "retainOnConfigChange", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getSafeOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "setSafeOnDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "safeOnDismissListener", "c", "isRestoredInstance", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class StatelessDialogFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean retainOnConfigChange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> safeOnDismissListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isRestoredInstance;

    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public boolean getRetainOnConfigChange() {
        return this.retainOnConfigChange;
    }

    @Nullable
    public final Function0<Unit> getSafeOnDismissListener() {
        return this.safeOnDismissListener;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(savedInstanceState);
        boolean z = savedInstanceState != null;
        this.isRestoredInstance = z;
        if (z) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(getClass().getSimpleName(), "检测到从 savedInstanceState 恢复，isRestoredInstance=" + this.isRestoredInstance);
            if (getRetainOnConfigChange()) {
                return;
            }
            logUtils.debugInfo(getClass().getSimpleName(), "retainOnConfigChange=false，自动关闭以避免重复显示");
            dismissAllowingStateLoss();
        }
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
            FragmentActivity activity = getActivity();
            if (!this.isRestoredInstance && activity != null && !activity.isFinishing() && !activity.isChangingConfigurations() && !activity.isDestroyed()) {
                LogUtils.INSTANCE.debugInfo(getClass().getSimpleName(), "onDismiss 正常触发回调，activity=" + activity.hashCode());
                Function0<Unit> function0 = this.safeOnDismissListener;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            LogUtils.INSTANCE.debugInfo(getClass().getSimpleName(), "onDismiss 被安全拦截：isRestored=" + this.isRestoredInstance + ", activity=" + (activity != null ? Integer.valueOf(activity.hashCode()) : null) + ", isFinishing=" + (activity != null ? Boolean.valueOf(activity.isFinishing()) : null) + ", isChangingConfigurations=" + (activity != null ? Boolean.valueOf(activity.isChangingConfigurations()) : null) + ", isDestroyed=" + (activity != null ? Boolean.valueOf(activity.isDestroyed()) : null));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setSafeOnDismissListener(@Nullable Function0<Unit> function0) {
        this.safeOnDismissListener = function0;
    }

    public void show(@NotNull FragmentManager manager, @Nullable String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Fragment fragmentFindFragmentByTag = manager.findFragmentByTag(tag);
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag != this) {
            LogUtils.INSTANCE.debugInfo(getClass().getSimpleName(), "发现已存在的同名 Dialog (tag=" + tag + ")，先移除");
            manager.beginTransaction().remove(fragmentFindFragmentByTag).commitNowAllowingStateLoss();
        }
        try {
            super/*androidx.fragment.app.DialogFragment*/.show(manager, tag);
        } catch (IllegalStateException unused) {
            LogUtils.INSTANCE.debugInfo(getClass().getSimpleName(), "show() 遇到 IllegalStateException，尝试使用 commitAllowingStateLoss");
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(this, tag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(getClass().getSimpleName(), "显示失败: " + e.getMessage());
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
