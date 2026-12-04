package com.mathsolvenow.panda.ui.coins;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CoinsViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/coins/CoinsScene;", "", "number", "", "scene", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getNumber", "()I", "getScene", "()Ljava/lang/String;", "REWARDED", "REWARDED_DOUBLE", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CoinsScene {
    REWARDED(10, "rewardedAds"),
    REWARDED_DOUBLE(20, "rewardedAdsDouble");

    private final int number;

    @NotNull
    private final String scene;
    public static final /* synthetic */ EnumEntries c = EnumEntriesKt.enumEntries(d());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final CoinsScene[] a = values();

    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/coins/CoinsScene$Companion;", "", "<init>", "()V", "values", "", "Lcom/mathsolvenow/panda/ui/coins/CoinsScene;", "[Lcom/mathsolvenow/panda/ui/coins/CoinsScene;", "fromValue", "", "number", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String fromValue(int number) {
            for (CoinsScene coinsScene : CoinsScene.a) {
                if (coinsScene.getNumber() == number) {
                    return coinsScene.getScene();
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    CoinsScene(int i, String str) {
        this.number = i;
        this.scene = str;
    }

    @NotNull
    public static EnumEntries<CoinsScene> getEntries() {
        return c;
    }

    public final int getNumber() {
        return this.number;
    }

    @NotNull
    public final String getScene() {
        return this.scene;
    }
}
