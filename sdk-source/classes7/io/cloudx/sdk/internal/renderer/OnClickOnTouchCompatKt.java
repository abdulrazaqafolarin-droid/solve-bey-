package io.cloudx.sdk.internal.renderer;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OnClickOnTouchCompat.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, d2 = {"createOnClickOnTouchCompatListener", "Landroid/view/View$OnTouchListener;", "onClick", "Lkotlin/Function0;", "", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OnClickOnTouchCompatKt {
    @NotNull
    public static final View.OnTouchListener createOnClickOnTouchCompatListener(@NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new OnClickOnTouchCompat(onClick);
    }
}
