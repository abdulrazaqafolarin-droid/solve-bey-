package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPicData;", "", "placeholderImage", "", "contentImages", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPlaceholderImage", "()Ljava/lang/String;", "getContentImages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9AnswerChemistryPicData {

    @Nullable
    private final List<String> contentImages;

    @Nullable
    private final String placeholderImage;

    public V9AnswerChemistryPicData(@Nullable String str, @Nullable List<String> list) {
        this.placeholderImage = str;
        this.contentImages = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V9AnswerChemistryPicData copy$default(V9AnswerChemistryPicData v9AnswerChemistryPicData, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9AnswerChemistryPicData.placeholderImage;
        }
        if ((i & 2) != 0) {
            list = v9AnswerChemistryPicData.contentImages;
        }
        return v9AnswerChemistryPicData.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceholderImage() {
        return this.placeholderImage;
    }

    @Nullable
    public final List<String> component2() {
        return this.contentImages;
    }

    @NotNull
    public final V9AnswerChemistryPicData copy(@Nullable String placeholderImage, @Nullable List<String> contentImages) {
        return new V9AnswerChemistryPicData(placeholderImage, contentImages);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9AnswerChemistryPicData)) {
            return false;
        }
        V9AnswerChemistryPicData v9AnswerChemistryPicData = (V9AnswerChemistryPicData) other;
        return Intrinsics.areEqual(this.placeholderImage, v9AnswerChemistryPicData.placeholderImage) && Intrinsics.areEqual(this.contentImages, v9AnswerChemistryPicData.contentImages);
    }

    @Nullable
    public final List<String> getContentImages() {
        return this.contentImages;
    }

    @Nullable
    public final String getPlaceholderImage() {
        return this.placeholderImage;
    }

    public int hashCode() {
        String str = this.placeholderImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.contentImages;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9AnswerChemistryPicData(placeholderImage=" + this.placeholderImage + ", contentImages=" + this.contentImages + ")";
    }
}
