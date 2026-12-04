package com.mathsolvenow.panda.ui.detail;

import androidx.annotation.Keep;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u00020\n2\b\u0010\u0002\u001a\u0004\u0018\u00010\bJ\r\u0010\u001b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J?\u0010 \u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/StepItemV2;", "", "content", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sectionType", "Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "id", "", "hasReceivedNewline", "", "haveLineBreak", "<init>", "(Ljava/lang/StringBuilder;Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;Ljava/lang/String;ZZ)V", "getContent", "()Ljava/lang/StringBuilder;", "getSectionType", "()Lcom/mathsolvenow/panda/ui/detail/SectionTypeV2;", "getId", "()Ljava/lang/String;", "getHasReceivedNewline", "()Z", "setHasReceivedNewline", "(Z)V", "getHaveLineBreak", "setHaveLineBreak", "shouldAppendContent", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepItemV2 {

    @NotNull
    private final StringBuilder content;
    private boolean hasReceivedNewline;
    private boolean haveLineBreak;

    @NotNull
    private final String id;

    @NotNull
    private final SectionTypeV2 sectionType;

    public StepItemV2(@NotNull StringBuilder sb, @NotNull SectionTypeV2 sectionTypeV2, @NotNull String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(sb, "content");
        Intrinsics.checkNotNullParameter(sectionTypeV2, "sectionType");
        Intrinsics.checkNotNullParameter(str, "id");
        this.content = sb;
        this.sectionType = sectionTypeV2;
        this.id = str;
        this.hasReceivedNewline = z;
        this.haveLineBreak = z2;
    }

    public static /* synthetic */ StepItemV2 copy$default(StepItemV2 stepItemV2, StringBuilder sb, SectionTypeV2 sectionTypeV2, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            sb = stepItemV2.content;
        }
        if ((i & 2) != 0) {
            sectionTypeV2 = stepItemV2.sectionType;
        }
        SectionTypeV2 sectionTypeV3 = sectionTypeV2;
        if ((i & 4) != 0) {
            str = stepItemV2.id;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z = stepItemV2.hasReceivedNewline;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = stepItemV2.haveLineBreak;
        }
        return stepItemV2.copy(sb, sectionTypeV3, str2, z3, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringBuilder getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SectionTypeV2 getSectionType() {
        return this.sectionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasReceivedNewline() {
        return this.hasReceivedNewline;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHaveLineBreak() {
        return this.haveLineBreak;
    }

    @NotNull
    public final StepItemV2 copy(@NotNull StringBuilder content, @NotNull SectionTypeV2 sectionType, @NotNull String id, boolean hasReceivedNewline, boolean haveLineBreak) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        Intrinsics.checkNotNullParameter(id, "id");
        return new StepItemV2(content, sectionType, id, hasReceivedNewline, haveLineBreak);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepItemV2)) {
            return false;
        }
        StepItemV2 stepItemV2 = (StepItemV2) other;
        return Intrinsics.areEqual(this.content, stepItemV2.content) && this.sectionType == stepItemV2.sectionType && Intrinsics.areEqual(this.id, stepItemV2.id) && this.hasReceivedNewline == stepItemV2.hasReceivedNewline && this.haveLineBreak == stepItemV2.haveLineBreak;
    }

    @NotNull
    public final StringBuilder getContent() {
        return this.content;
    }

    public final boolean getHasReceivedNewline() {
        return this.hasReceivedNewline;
    }

    public final boolean getHaveLineBreak() {
        return this.haveLineBreak;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final SectionTypeV2 getSectionType() {
        return this.sectionType;
    }

    public int hashCode() {
        return (((((((this.content.hashCode() * 31) + this.sectionType.hashCode()) * 31) + this.id.hashCode()) * 31) + Boolean.hashCode(this.hasReceivedNewline)) * 31) + Boolean.hashCode(this.haveLineBreak);
    }

    public final void setHasReceivedNewline(boolean z) {
        this.hasReceivedNewline = z;
    }

    public final void setHaveLineBreak(boolean z) {
        this.haveLineBreak = z;
    }

    public final boolean shouldAppendContent(@Nullable String content) {
        if (content == null) {
            return false;
        }
        if (!StringsKt.contains$default(content, "\n", false, 2, (Object) null)) {
            return this.hasReceivedNewline;
        }
        this.hasReceivedNewline = true;
        return true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = this.content;
        return "StepItemV2(content=" + ((Object) sb) + ", sectionType=" + this.sectionType + ", id=" + this.id + ", hasReceivedNewline=" + this.hasReceivedNewline + ", haveLineBreak=" + this.haveLineBreak + ")";
    }

    public /* synthetic */ StepItemV2(StringBuilder sb, SectionTypeV2 sectionTypeV2, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new StringBuilder() : sb, sectionTypeV2, (i & 4) != 0 ? UUID.randomUUID().toString() : str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }
}
