package com.mathsolvenow.panda.app.manager;

import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlutterMethodChannelManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/IAPEntrance;", "", "entrance", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getEntrance", "()Ljava/lang/String;", "ME", "HOME", "STEP", "INSUFFICIENT", "WELCOMEPACK", "PUSH", "RETAIN", "PROMO", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum IAPEntrance {
    ME("me"),
    HOME(VipBuyMoreAIActivity.FROM_HOME),
    STEP("step"),
    INSUFFICIENT("insufficient"),
    WELCOMEPACK("welcomepack"),
    PUSH("push"),
    RETAIN("retain"),
    PROMO("promo");


    @NotNull
    private final String entrance;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FlutterMethodChannelManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/IAPEntrance$Companion;", "", "<init>", "()V", "fromString", "Lcom/mathsolvenow/panda/app/manager/IAPEntrance;", "value", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFlutterMethodChannelManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterMethodChannelManager.kt\ncom/mathsolvenow/panda/app/manager/IAPEntrance$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,459:1\n1#2:460\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final IAPEntrance fromString(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (IAPEntrance iAPEntrance : IAPEntrance.values()) {
                if (Intrinsics.areEqual(iAPEntrance.getEntrance(), value)) {
                    return iAPEntrance;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    IAPEntrance(String str) {
        this.entrance = str;
    }

    @NotNull
    public static EnumEntries<IAPEntrance> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getEntrance() {
        return this.entrance;
    }
}
