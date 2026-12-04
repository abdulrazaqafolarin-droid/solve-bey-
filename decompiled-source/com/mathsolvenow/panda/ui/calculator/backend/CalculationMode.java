package com.mathsolvenow.panda.ui.calculator.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: mathmodel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/CalculationMode;", "", "Lcom/mathsolvenow/panda/ui/calculator/backend/Mode;", "value", "<init>", "(Lcom/mathsolvenow/panda/ui/calculator/backend/Mode;)V", "newMode", "", "changeMode", "a", "Lcom/mathsolvenow/panda/ui/calculator/backend/Mode;", "getValue", "()Lcom/mathsolvenow/panda/ui/calculator/backend/Mode;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalculationMode {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Mode value;

    public CalculationMode(@NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "value");
        this.value = mode;
    }

    public final void changeMode(@NotNull Mode newMode) {
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        if (newMode != this.value) {
            this.value = newMode;
        }
    }

    @NotNull
    public final Mode getValue() {
        return this.value;
    }
}
