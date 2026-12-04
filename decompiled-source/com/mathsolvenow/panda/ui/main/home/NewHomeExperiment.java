package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.app.util.RemoteABTest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NewHomeExperiment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeExperiment;", "", "<init>", "()V", "", "initialize", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewHomeExperiment {

    @NotNull
    public static final NewHomeExperiment INSTANCE = new NewHomeExperiment();

    public final boolean initialize() {
        return NewHomeNavigation.INSTANCE.isEnabled(RemoteABTest.INSTANCE.getCurrentGroup("androidNewHome"));
    }
}
