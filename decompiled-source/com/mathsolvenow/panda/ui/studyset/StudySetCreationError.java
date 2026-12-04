package com.mathsolvenow.panda.ui.studyset;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StudySetCreationRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "reason", "", "notSent", "", "<init>", "(Ljava/lang/String;Z)V", "getReason", "()Ljava/lang/String;", "getNotSent", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudySetCreationError extends Exception {
    private final boolean notSent;

    @NotNull
    private final String reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationError(@NotNull String str, boolean z) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "reason");
        this.reason = str;
        this.notSent = z;
    }

    public final boolean getNotSent() {
        return this.notSent;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public /* synthetic */ StudySetCreationError(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
