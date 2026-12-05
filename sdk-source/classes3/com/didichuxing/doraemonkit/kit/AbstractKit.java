package com.didichuxing.doraemonkit.kit;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.didichuxing.doraemonkit.kit.core.BaseFragment;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbstractKit.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/didichuxing/doraemonkit/kit/AbstractKit;", "Lcom/didichuxing/doraemonkit/kit/IKit;", "<init>", "()V", "Ljava/lang/Class;", "Lcom/didichuxing/doraemonkit/kit/core/BaseFragment;", "fragmentClass", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "bundle", "", "isSystemFragment", "", "startUniversalActivity", "(Ljava/lang/Class;Landroid/content/Context;Landroid/os/Bundle;Z)V", "", "innerKitId", "()Ljava/lang/String;", "Landroid/app/Activity;", "currentActivity", "()Landroid/app/Activity;", "a", "Z", "getCanShow", "()Z", "setCanShow", "(Z)V", "canShow", "isInnerKit", "", "getCategory", "()I", "category", "dokit-no-op_release"}, k = 1, mv = {1, 4, 2})
public abstract class AbstractKit implements IKit {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean canShow = true;

    public static /* synthetic */ void startUniversalActivity$default(AbstractKit abstractKit, Class cls, Context context, Bundle bundle, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startUniversalActivity");
        }
        if ((i & 4) != 0) {
            bundle = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        abstractKit.startUniversalActivity(cls, context, bundle, z2);
    }

    @Nullable
    public final Activity currentActivity() {
        return null;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    @Override // com.didichuxing.doraemonkit.kit.IKit
    public int getCategory() {
        return 9;
    }

    @NotNull
    public String innerKitId() {
        return "";
    }

    public boolean isInnerKit() {
        return false;
    }

    @Override // com.didichuxing.doraemonkit.kit.IKit
    @Deprecated(message = "请使用onClickWithReturn代替")
    public void onClick(@Nullable Context context) {
        IKit.DefaultImpls.onClick(this, context);
    }

    @Override // com.didichuxing.doraemonkit.kit.IKit
    public boolean onClickWithReturn(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return IKit.DefaultImpls.onClickWithReturn(this, activity);
    }

    public final void setCanShow(boolean z2) {
        this.canShow = z2;
    }

    public final void startUniversalActivity(@NotNull Class<? extends BaseFragment> fragmentClass, @Nullable Context context, @Nullable Bundle bundle, boolean isSystemFragment) {
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
    }
}
