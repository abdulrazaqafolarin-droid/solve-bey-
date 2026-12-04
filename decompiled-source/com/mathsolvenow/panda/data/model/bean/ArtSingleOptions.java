package com.mathsolvenow.panda.data.model.bean;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArtSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ArtSingleOptions;", "Ljava/io/Serializable;", "label", "", "isCorrect", MimeTypes.BASE_TYPE_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArtSingleOptions implements Serializable {

    @Nullable
    private final String isCorrect;

    @Nullable
    private final String label;

    @Nullable
    private final String text;

    public ArtSingleOptions(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.label = str;
        this.isCorrect = str2;
        this.text = str3;
    }

    public static /* synthetic */ ArtSingleOptions copy$default(ArtSingleOptions artSingleOptions, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = artSingleOptions.label;
        }
        if ((i & 2) != 0) {
            str2 = artSingleOptions.isCorrect;
        }
        if ((i & 4) != 0) {
            str3 = artSingleOptions.text;
        }
        return artSingleOptions.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIsCorrect() {
        return this.isCorrect;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final ArtSingleOptions copy(@Nullable String label, @Nullable String isCorrect, @Nullable String text) {
        return new ArtSingleOptions(label, isCorrect, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtSingleOptions)) {
            return false;
        }
        ArtSingleOptions artSingleOptions = (ArtSingleOptions) other;
        return Intrinsics.areEqual(this.label, artSingleOptions.label) && Intrinsics.areEqual(this.isCorrect, artSingleOptions.isCorrect) && Intrinsics.areEqual(this.text, artSingleOptions.text);
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.isCorrect;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Nullable
    public final String isCorrect() {
        return this.isCorrect;
    }

    @NotNull
    public String toString() {
        return "ArtSingleOptions(label=" + this.label + ", isCorrect=" + this.isCorrect + ", text=" + this.text + ")";
    }
}
