package com.mathsolvenow.panda.ui.main.home;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.DoubleSelectConfig;
import com.mathsolvenow.panda.ui.view.DoubleSelectDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RecentDeleteDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0000¨\u0006\t"}, d2 = {"showRecentDeleteDialog", "", "Landroidx/fragment/app/Fragment;", "record", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "analytics", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "onConfirm", "Lkotlin/Function0;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RecentDeleteDialogKt {
    public static final Unit c(RecentDeleteAnalytics recentDeleteAnalytics, RecentLearning recentLearning, Ref.ObjectRef objectRef) {
        DoubleSelectDialog doubleSelectDialog;
        recentDeleteAnalytics.cancelled(recentLearning);
        Object obj = objectRef.element;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmation");
            doubleSelectDialog = null;
        } else {
            doubleSelectDialog = (DoubleSelectDialog) obj;
        }
        doubleSelectDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit d(Ref.ObjectRef objectRef, Function0 function0) {
        DoubleSelectDialog doubleSelectDialog;
        Object obj = objectRef.element;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmation");
            doubleSelectDialog = null;
        } else {
            doubleSelectDialog = (DoubleSelectDialog) obj;
        }
        doubleSelectDialog.dismiss();
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void showRecentDeleteDialog(@NotNull Fragment fragment, @NotNull final RecentLearning recentLearning, @NotNull final RecentDeleteAnalytics recentDeleteAnalytics, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(recentLearning, "record");
        Intrinsics.checkNotNullParameter(recentDeleteAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (childFragmentManager.isStateSaved() || childFragmentManager.findFragmentByTag("recentDeleteConfirm") != null) {
            return;
        }
        boolean z = recentLearning.getKind() == RecentLearning.Kind.EXAM_PREP;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DoubleSelectDialog.Companion companion = DoubleSelectDialog.INSTANCE;
        String string = fragment.getString(z ? R.string.ep_home_delete_title : R.string.recent_delete_title);
        String string2 = fragment.getString(z ? R.string.ep_home_delete_message : R.string.recent_delete_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = fragment.getString(R.string.Cancel);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = fragment.getString(R.string.ep_home_delete);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        DoubleSelectDialog doubleSelectDialogNewInstance$default = DoubleSelectDialog.Companion.newInstance$default(companion, new DoubleSelectConfig(string, string2, string3, string4, Integer.valueOf(R.color.c_007aff), Integer.valueOf(R.color.recent_failed_text), true), new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.i0
            public final Object invoke() {
                return RecentDeleteDialogKt.c(recentDeleteAnalytics, recentLearning, objectRef);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.j0
            public final Object invoke() {
                return RecentDeleteDialogKt.d(objectRef, function0);
            }
        }, null, 8, null);
        objectRef.element = doubleSelectDialogNewInstance$default;
        if (doubleSelectDialogNewInstance$default == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmation");
            doubleSelectDialogNewInstance$default = null;
        }
        doubleSelectDialogNewInstance$default.show(childFragmentManager, "recentDeleteConfirm");
        recentDeleteAnalytics.confirmShown(recentLearning);
    }

    public static /* synthetic */ void showRecentDeleteDialog$default(Fragment fragment, RecentLearning recentLearning, RecentDeleteAnalytics recentDeleteAnalytics, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            recentDeleteAnalytics = new RecentDeleteAnalytics(null, 1, null);
        }
        showRecentDeleteDialog(fragment, recentLearning, recentDeleteAnalytics, function0);
    }
}
