package com.mathsolvenow.panda.dokit;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AlertDialog;
import com.didichuxing.doraemonkit.kit.AbstractKit;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.NetEnvironment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NetChangeKit.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/dokit/NetChangeKit;", "Lcom/didichuxing/doraemonkit/kit/AbstractKit;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAppInit", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "", "onClickWithReturn", "(Landroid/app/Activity;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "getName", "()I", RewardPlus.NAME, "getIcon", RewardPlus.ICON, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetChangeKit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetChangeKit.kt\ncom/mathsolvenow/panda/dokit/NetChangeKit\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,72:1\n37#2:73\n36#2,3:74\n*S KotlinDebug\n*F\n+ 1 NetChangeKit.kt\ncom/mathsolvenow/panda/dokit/NetChangeKit\n*L\n52#1:73\n52#1:74,3\n*E\n"})
public final class NetChangeKit extends AbstractKit {
    public static final void e(List list, DialogInterface dialogInterface, int i) {
        NetEnvironment netEnvironmentFromValue = NetEnvironment.INSTANCE.fromValue((String) list.get(i));
        if (netEnvironmentFromValue != null) {
            CacheUtil.INSTANCE.setNetEnvironment(netEnvironmentFromValue.ordinal());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.dokit.o
            @Override // java.lang.Runnable
            public final void run() {
                NetChangeKit.f();
            }
        }, 320L);
        dialogInterface.dismiss();
    }

    public static final void f() {
        Runtime.getRuntime().exit(0);
    }

    public static final void g(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public final void d(Context context) {
        final ArrayList arrayList = new ArrayList();
        for (NetEnvironment netEnvironment : NetEnvironment.values()) {
            arrayList.add(netEnvironment.getValue());
        }
        int netEnvironment2 = CacheUtil.INSTANCE.getNetEnvironment();
        if (netEnvironment2 <= -1) {
            netEnvironment2 = 0;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("选择环境,重启后生效");
        builder.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), netEnvironment2, new DialogInterface.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                NetChangeKit.e(arrayList, dialogInterface, i);
            }
        });
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.mathsolvenow.panda.dokit.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                NetChangeKit.g(dialogInterface, i);
            }
        });
        builder.create().show();
    }

    public int getIcon() {
        return R.mipmap.ic_alert_aitutor_success;
    }

    public int getName() {
        return R.string.dk_kit_net_change;
    }

    public boolean onClickWithReturn(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        d(activity);
        return true;
    }

    public void onAppInit(@Nullable Context context) {
    }
}
