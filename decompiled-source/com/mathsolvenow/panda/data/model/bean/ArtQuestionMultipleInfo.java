package com.mathsolvenow.panda.data.model.bean;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtQuestionMultipleInfo;", "Ljava/io/Serializable;", "componentType", "", "componentId", "sortId", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;)V", "getComponentType", "()Ljava/lang/String;", "getComponentId", "getSortId", "getData", "()Lcom/mathsolvenow/panda/data/model/bean/ArtMoreSelectAnswerInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtQuestionMultipleInfo implements Serializable {

    @NotNull
    private final String componentId;

    @NotNull
    private final String componentType;

    @NotNull
    private final ArtMoreSelectAnswerInfo data;

    @NotNull
    private final String sortId;

    public ArtQuestionMultipleInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo) {
        Intrinsics.checkNotNullParameter(str, "componentType");
        Intrinsics.checkNotNullParameter(str2, "componentId");
        Intrinsics.checkNotNullParameter(str3, "sortId");
        Intrinsics.checkNotNullParameter(artMoreSelectAnswerInfo, DataSchemeDataSource.SCHEME_DATA);
        this.componentType = str;
        this.componentId = str2;
        this.sortId = str3;
        this.data = artMoreSelectAnswerInfo;
    }

    public static /* synthetic */ ArtQuestionMultipleInfo copy$default(ArtQuestionMultipleInfo artQuestionMultipleInfo, String str, String str2, String str3, ArtMoreSelectAnswerInfo artMoreSelectAnswerInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = artQuestionMultipleInfo.componentType;
        }
        if ((i & 2) != 0) {
            str2 = artQuestionMultipleInfo.componentId;
        }
        if ((i & 4) != 0) {
            str3 = artQuestionMultipleInfo.sortId;
        }
        if ((i & 8) != 0) {
            artMoreSelectAnswerInfo = artQuestionMultipleInfo.data;
        }
        return artQuestionMultipleInfo.copy(str, str2, str3, artMoreSelectAnswerInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSortId() {
        return this.sortId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ArtMoreSelectAnswerInfo getData() {
        return this.data;
    }

    @NotNull
    public final ArtQuestionMultipleInfo copy(@NotNull String componentType, @NotNull String componentId, @NotNull String sortId, @NotNull ArtMoreSelectAnswerInfo data) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sortId, "sortId");
        Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
        return new ArtQuestionMultipleInfo(componentType, componentId, sortId, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtQuestionMultipleInfo)) {
            return false;
        }
        ArtQuestionMultipleInfo artQuestionMultipleInfo = (ArtQuestionMultipleInfo) other;
        return Intrinsics.areEqual(this.componentType, artQuestionMultipleInfo.componentType) && Intrinsics.areEqual(this.componentId, artQuestionMultipleInfo.componentId) && Intrinsics.areEqual(this.sortId, artQuestionMultipleInfo.sortId) && Intrinsics.areEqual(this.data, artQuestionMultipleInfo.data);
    }

    @NotNull
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final String getComponentType() {
        return this.componentType;
    }

    @NotNull
    public final ArtMoreSelectAnswerInfo getData() {
        return this.data;
    }

    @NotNull
    public final String getSortId() {
        return this.sortId;
    }

    public int hashCode() {
        return (((((this.componentType.hashCode() * 31) + this.componentId.hashCode()) * 31) + this.sortId.hashCode()) * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "ArtQuestionMultipleInfo(componentType=" + this.componentType + ", componentId=" + this.componentId + ", sortId=" + this.sortId + ", data=" + this.data + ")";
    }
}
