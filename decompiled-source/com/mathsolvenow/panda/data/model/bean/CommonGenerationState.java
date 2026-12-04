package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommonGenerationState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "NOT_STARTED", "GENERATING", "FAILED", "SUCCESS", "NOT_SUPPORTED", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CommonGenerationState {
    NOT_STARTED(QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED),
    GENERATING("processing"),
    FAILED("failed"),
    SUCCESS("success"),
    NOT_SUPPORTED("notSupported");


    @NotNull
    private static final String LEGACY_GENERATING = "generating";

    @NotNull
    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CommonGenerationState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState$Companion;", "", "<init>", "()V", "LEGACY_GENERATING", "", "fromRaw", "Lcom/mathsolvenow/panda/data/model/bean/CommonGenerationState;", "raw", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CommonGenerationState fromRaw(@Nullable String raw) {
            if (raw == null) {
                raw = "";
            }
            CommonGenerationState commonGenerationState = CommonGenerationState.GENERATING;
            if (Intrinsics.areEqual(raw, commonGenerationState.getRawValue()) || Intrinsics.areEqual(raw, "generating")) {
                return commonGenerationState;
            }
            CommonGenerationState commonGenerationState2 = CommonGenerationState.SUCCESS;
            if (Intrinsics.areEqual(raw, commonGenerationState2.getRawValue())) {
                return commonGenerationState2;
            }
            CommonGenerationState commonGenerationState3 = CommonGenerationState.FAILED;
            if (Intrinsics.areEqual(raw, commonGenerationState3.getRawValue()) || Intrinsics.areEqual(raw, "failure")) {
                return commonGenerationState3;
            }
            CommonGenerationState commonGenerationState4 = CommonGenerationState.NOT_SUPPORTED;
            if (Intrinsics.areEqual(raw, commonGenerationState4.getRawValue())) {
                return commonGenerationState4;
            }
            CommonGenerationState commonGenerationState5 = CommonGenerationState.NOT_STARTED;
            Intrinsics.areEqual(raw, commonGenerationState5.getRawValue());
            return commonGenerationState5;
        }

        private Companion() {
        }
    }

    CommonGenerationState(String str) {
        this.rawValue = str;
    }

    @NotNull
    public static EnumEntries<CommonGenerationState> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
