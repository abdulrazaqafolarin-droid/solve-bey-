package com.mathsolvenow.panda.dokit;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.blankj.utilcode.util.ToastUtils;
import com.didichuxing.doraemonkit.kit.AbstractKit;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.ui.appweb.AppWebActivity;
import com.mathsolvenow.panda.ui.appweb.AppWebDestination;
import com.mathsolvenow.panda.ui.appweb.AppWebUrls;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebContainerKit.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/dokit/AppWebContainerKit;", "Lcom/didichuxing/doraemonkit/kit/AbstractKit;", "<init>", "()V", RewardPlus.NAME, "", "getName", "()I", RewardPlus.ICON, "getIcon", "onAppInit", "", "context", "Landroid/content/Context;", "onClickWithReturn", "", "activity", "Landroid/app/Activity;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebContainerKit extends AbstractKit {
    public static final void b(Activity activity, String str, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (i == 0) {
            AppWebActivity.Companion.start$default(AppWebActivity.INSTANCE, activity, AppWebDestination.MINI_GAMES, null, null, 12, null);
            return;
        }
        if (i == 1) {
            AppWebActivity.Companion.start$default(AppWebActivity.INSTANCE, activity, AppWebDestination.WRITING_HUMANIZER, null, "debug", 4, null);
            return;
        }
        if (i == 2) {
            AppWebActivity.Companion.start$default(AppWebActivity.INSTANCE, activity, AppWebDestination.WRITING_DETECTOR, null, "debug", 4, null);
            return;
        }
        if (i == 3) {
            AppWebActivity.INSTANCE.start(activity, AppWebDestination.WRITING_HUMANIZER, str, "debug");
        } else if (i == 4) {
            AppWebActivity.Companion.start$default(AppWebActivity.INSTANCE, activity, AppWebDestination.MINI_GAMES, str, null, 8, null);
        } else {
            if (i != 5) {
                return;
            }
            AppWebActivity.Companion.start$default(AppWebActivity.INSTANCE, activity, AppWebDestination.TUTOR, null, null, 12, null);
        }
    }

    public int getIcon() {
        return R.mipmap.ic_alert_aitutor_success;
    }

    public int getName() {
        return R.string.dk_kit_app_web;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public boolean onClickWithReturn(@NotNull final Activity activity) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!UserManager.INSTANCE.isRealLoggedIn()) {
            ToastUtils.showShort("请先登录正式账号（匿名用户无法打开 Web 容器）", new Object[0]);
            return true;
        }
        String strH5Origin = AppWebUrls.INSTANCE.h5Origin(AppConstantInfo.INSTANCE.getNetEnvironment());
        final String str = strH5Origin + "/__app_web_test__/injection.html";
        new AlertDialog.Builder(activity).setTitle("Web 容器（" + strH5Origin + "）").setItems(new String[]{"小游戏 mini-games/home", "Writing home/ai-humanizer", "Writing home/ai-detector", "注入测试页（Writing）", "注入测试页（小游戏）", "Whiteboard Tutor home/app/whiteboard-tutor"}, new DialogInterface.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AppWebContainerKit.b(activity, str, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        return true;
    }

    public void onAppInit(@Nullable Context context) {
    }
}
