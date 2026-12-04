package com.mathsolvenow.panda.ui.manager;

import android.app.Activity;
import android.content.Context;
import android.widget.ProgressBar;
import androidx.appcompat.app.AlertDialog;
import com.mathsolvenow.panda.app.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J!\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/manager/DialogManager;", "", "<init>", "()V", "", "showDialog", "", "message", "showDialogWithMessage", "(Ljava/lang/String;)V", "hideDialog", "Landroid/content/Context;", "context", "Landroidx/appcompat/app/AlertDialog;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/app/AlertDialog;", "Landroidx/appcompat/app/AlertDialog;", "dialog", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogManager {

    @NotNull
    public static final DialogManager INSTANCE = new DialogManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static AlertDialog dialog;

    public final AlertDialog a(Context context, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setIndeterminate(true);
        progressBar.setPadding(30, 30, 30, 30);
        builder.setView(progressBar);
        if (message != null && message.length() != 0) {
            builder.setMessage(message);
        }
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        return alertDialogCreate;
    }

    public final void hideDialog() {
        AlertDialog alertDialog = dialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        AlertDialog alertDialog2 = dialog;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        dialog = null;
    }

    public final void showDialog() {
        Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        if (mCurrentActivity == null || mCurrentActivity.isFinishing()) {
            return;
        }
        AlertDialog alertDialog = dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialogA = a(mCurrentActivity, null);
        alertDialogA.show();
        dialog = alertDialogA;
    }

    public final void showDialogWithMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        if (mCurrentActivity == null || mCurrentActivity.isFinishing()) {
            return;
        }
        AlertDialog alertDialog = dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialogA = a(mCurrentActivity, message);
        alertDialogA.show();
        dialog = alertDialogA;
    }
}
