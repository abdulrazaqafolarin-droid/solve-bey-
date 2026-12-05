package io.cloudx.sdk.internal.common;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ViewabilityTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¨\u0006\b"}, d2 = {"createViewabilityTracker", "Lio/cloudx/sdk/internal/common/ViewabilityTracker;", "Landroid/view/View;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "isViewShown", "Lkotlinx/coroutines/flow/StateFlow;", "", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewabilityTrackerKt {
    @NotNull
    public static final ViewabilityTracker createViewabilityTracker(@NotNull View view, @NotNull CoroutineScope scope, @NotNull StateFlow<Boolean> isViewShown) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isViewShown, "isViewShown");
        return new ViewabilityTrackerImpl(view, scope, isViewShown);
    }
}
