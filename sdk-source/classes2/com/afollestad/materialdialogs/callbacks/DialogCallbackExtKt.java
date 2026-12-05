package com.afollestad.materialdialogs.callbacks;

import android.content.DialogInterface;
import com.afollestad.materialdialogs.MaterialDialog;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DialogCallbackExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a*\u0010\u0000\u001a\u00020\u0001*\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u00050\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u001a\"\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005\u001a\"\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005\u001a\"\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005\u001a\"\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0005¨\u0006\f"}, d2 = {"invokeAll", "", "", "Lkotlin/Function1;", "Lcom/afollestad/materialdialogs/MaterialDialog;", "Lcom/afollestad/materialdialogs/DialogCallback;", "dialog", "onCancel", "callback", "onDismiss", "onPreShow", "onShow", "core"}, k = 2, mv = {1, 1, 16})
public final class DialogCallbackExtKt {
    public static final void invokeAll(@NotNull List<Function1<MaterialDialog, Unit>> list, @NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(list, "$this$invokeAll");
        Intrinsics.checkParameterIsNotNull(materialDialog, "dialog");
        Iterator<Function1<MaterialDialog, Unit>> it = list.iterator();
        while (it.hasNext()) {
            it.next().invoke(materialDialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final MaterialDialog onCancel(@NotNull final MaterialDialog materialDialog, @NotNull Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$onCancel");
        Intrinsics.checkParameterIsNotNull(function1, "callback");
        materialDialog.getCancelListeners$core().add(function1);
        materialDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt.onCancel.1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DialogCallbackExtKt.invokeAll(materialDialog.getCancelListeners$core(), materialDialog);
            }
        });
        return materialDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final MaterialDialog onDismiss(@NotNull final MaterialDialog materialDialog, @NotNull Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$onDismiss");
        Intrinsics.checkParameterIsNotNull(function1, "callback");
        materialDialog.getDismissListeners$core().add(function1);
        materialDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt.onDismiss.1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DialogCallbackExtKt.invokeAll(materialDialog.getDismissListeners$core(), materialDialog);
            }
        });
        return materialDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final MaterialDialog onPreShow(@NotNull MaterialDialog materialDialog, @NotNull Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$onPreShow");
        Intrinsics.checkParameterIsNotNull(function1, "callback");
        materialDialog.getPreShowListeners$core().add(function1);
        return materialDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final MaterialDialog onShow(@NotNull final MaterialDialog materialDialog, @NotNull Function1<? super MaterialDialog, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$onShow");
        Intrinsics.checkParameterIsNotNull(function1, "callback");
        materialDialog.getShowListeners$core().add(function1);
        if (materialDialog.isShowing()) {
            invokeAll(materialDialog.getShowListeners$core(), materialDialog);
        }
        materialDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt.onShow.1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DialogCallbackExtKt.invokeAll(materialDialog.getShowListeners$core(), materialDialog);
            }
        });
        return materialDialog;
    }
}
