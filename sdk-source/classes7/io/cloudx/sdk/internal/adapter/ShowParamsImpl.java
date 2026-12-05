package io.cloudx.sdk.internal.adapter;

import android.app.Activity;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterParamsFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/adapter/ShowParamsImpl;", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "a", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ShowParamsImpl implements CloudXAdapterShowParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    public ShowParamsImpl(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterShowParams
    @NotNull
    public Activity getActivity() {
        return this.activity;
    }
}
