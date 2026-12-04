package com.mathsolvenow.panda.app.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppConstantInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LOCAL", "RELEASE_TEST", "RELEASE", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum NetEnvironment {
    LOCAL("Local"),
    RELEASE_TEST("gray"),
    RELEASE("release");


    @NotNull
    private final String value;
    public static final /* synthetic */ EnumEntries c = EnumEntriesKt.enumEntries(d());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final NetEnvironment[] a = values();

    /* JADX INFO: compiled from: AppConstantInfo.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/app/util/NetEnvironment$Companion;", "", "<init>", "()V", "values", "", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "[Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "fromValue", "value", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final NetEnvironment fromValue(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (NetEnvironment netEnvironment : NetEnvironment.a) {
                if (StringsKt.equals(netEnvironment.getValue(), value, true)) {
                    return netEnvironment;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    NetEnvironment(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries<NetEnvironment> getEntries() {
        return c;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
