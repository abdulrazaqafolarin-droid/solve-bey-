package com.mathsolvenow.panda.ui.studyset;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StudySetCreationRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetUploadStageError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "stage", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getStage", "()Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudySetUploadStageError extends Exception {

    @NotNull
    private final String stage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetUploadStageError(@NotNull String str, @NotNull Exception exc) {
        super(str, exc);
        Intrinsics.checkNotNullParameter(str, "stage");
        Intrinsics.checkNotNullParameter(exc, "cause");
        this.stage = str;
    }

    @NotNull
    public final String getStage() {
        return this.stage;
    }
}
