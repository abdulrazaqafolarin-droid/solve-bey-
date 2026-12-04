package com.mathsolvenow.panda.ui.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.databinding.DialogFreeUserWatchAdBinding;
import com.mathsolvenow.panda.ui.dialog.FreeUserWatchAdDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FreeUserWatchAdDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001e¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog;", "Lcom/mathsolvenow/panda/ui/dialog/BaseDialogFragment;", "Lcom/mathsolvenow/panda/databinding/DialogFreeUserWatchAdBinding;", "<init>", "()V", "", "f", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "initializeViewBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogFreeUserWatchAdBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getDialogMargin", "()F", "dismiss", "dismissAllowingStateLoss", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getOnContinueClick", "()Lkotlin/jvm/functions/Function0;", "setOnContinueClick", "(Lkotlin/jvm/functions/Function0;)V", "onContinueClick", "c", "getOnDismissListener", "setOnDismissListener", "onDismissListener", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FreeUserWatchAdDialog extends BaseDialogFragment<DialogFreeUserWatchAdBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onContinueClick;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onDismissListener;

    /* JADX INFO: compiled from: FreeUserWatchAdDialog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/mathsolvenow/panda/ui/dialog/FreeUserWatchAdDialog;", "onContinueClick", "Lkotlin/Function0;", "", "onDismiss", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FreeUserWatchAdDialog newInstance$default(Companion companion, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.newInstance(function0, function1);
        }

        @NotNull
        public final FreeUserWatchAdDialog newInstance(@Nullable Function0<Unit> onContinueClick, @Nullable Function0<Unit> onDismiss) {
            FreeUserWatchAdDialog freeUserWatchAdDialog = new FreeUserWatchAdDialog();
            freeUserWatchAdDialog.setOnContinueClick(onContinueClick);
            freeUserWatchAdDialog.setOnDismissListener(onDismiss);
            return freeUserWatchAdDialog;
        }

        public Companion() {
        }
    }

    private final void f() {
        AppCompatImageView appCompatImageView = getBinding().ivClose;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivClose");
        ViewExtKt.clickNoRepeat$default(appCompatImageView, 0L, new Function1() { // from class: g1.h
            public final Object invoke(Object obj) {
                return FreeUserWatchAdDialog.g(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView = getBinding().tvContinue;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvContinue");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: g1.i
            public final Object invoke(Object obj) {
                return FreeUserWatchAdDialog.h(this.a, (View) obj);
            }
        }, 1, null);
        View view = getBinding().layoutClose;
        Intrinsics.checkNotNullExpressionValue(view, "layoutClose");
        ViewExtKt.clickNoRepeat$default(view, 0L, new Function1() { // from class: g1.j
            public final Object invoke(Object obj) {
                return FreeUserWatchAdDialog.i(this.a, (View) obj);
            }
        }, 1, null);
    }

    public static final Unit g(FreeUserWatchAdDialog freeUserWatchAdDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        freeUserWatchAdDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final Unit h(FreeUserWatchAdDialog freeUserWatchAdDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Function0<Unit> function0 = freeUserWatchAdDialog.onContinueClick;
        if (function0 != null) {
            function0.invoke();
        }
        freeUserWatchAdDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final Unit i(FreeUserWatchAdDialog freeUserWatchAdDialog, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        freeUserWatchAdDialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    public float getDialogMargin() {
        return ConvertUtils.dp2px(24.0f);
    }

    @Nullable
    public final Function0<Unit> getOnContinueClick() {
        return this.onContinueClick;
    }

    @Nullable
    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        f();
    }

    public final void setOnContinueClick(@Nullable Function0<Unit> function0) {
        this.onContinueClick = function0;
    }

    public final void setOnDismissListener(@Nullable Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    @Override // com.mathsolvenow.panda.ui.dialog.BaseDialogFragment
    @NotNull
    public DialogFreeUserWatchAdBinding initializeViewBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogFreeUserWatchAdBinding dialogFreeUserWatchAdBindingInflate = DialogFreeUserWatchAdBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogFreeUserWatchAdBindingInflate, "inflate(...)");
        return dialogFreeUserWatchAdBindingInflate;
    }
}
