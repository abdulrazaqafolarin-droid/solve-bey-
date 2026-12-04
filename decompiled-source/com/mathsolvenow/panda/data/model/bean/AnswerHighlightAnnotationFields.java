package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionStatusFieldMapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "", "hasHighlightAnnotation", "", "visualAnnotationsStatus", "", "visualAnnotationsJson", "answerJsonWithReferences", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHasHighlightAnnotation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVisualAnnotationsStatus", "()Ljava/lang/String;", "getVisualAnnotationsJson", "getAnswerJsonWithReferences", "hasData", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/data/model/bean/AnswerHighlightAnnotationFields;", "equals", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnswerHighlightAnnotationFields {

    @Nullable
    private final String answerJsonWithReferences;

    @Nullable
    private final Boolean hasHighlightAnnotation;

    @Nullable
    private final String visualAnnotationsJson;

    @Nullable
    private final String visualAnnotationsStatus;

    public AnswerHighlightAnnotationFields() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AnswerHighlightAnnotationFields copy$default(AnswerHighlightAnnotationFields answerHighlightAnnotationFields, Boolean bool, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = answerHighlightAnnotationFields.hasHighlightAnnotation;
        }
        if ((i & 2) != 0) {
            str = answerHighlightAnnotationFields.visualAnnotationsStatus;
        }
        if ((i & 4) != 0) {
            str2 = answerHighlightAnnotationFields.visualAnnotationsJson;
        }
        if ((i & 8) != 0) {
            str3 = answerHighlightAnnotationFields.answerJsonWithReferences;
        }
        return answerHighlightAnnotationFields.copy(bool, str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getHasHighlightAnnotation() {
        return this.hasHighlightAnnotation;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVisualAnnotationsStatus() {
        return this.visualAnnotationsStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVisualAnnotationsJson() {
        return this.visualAnnotationsJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswerJsonWithReferences() {
        return this.answerJsonWithReferences;
    }

    @NotNull
    public final AnswerHighlightAnnotationFields copy(@Nullable Boolean hasHighlightAnnotation, @Nullable String visualAnnotationsStatus, @Nullable String visualAnnotationsJson, @Nullable String answerJsonWithReferences) {
        return new AnswerHighlightAnnotationFields(hasHighlightAnnotation, visualAnnotationsStatus, visualAnnotationsJson, answerJsonWithReferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnswerHighlightAnnotationFields)) {
            return false;
        }
        AnswerHighlightAnnotationFields answerHighlightAnnotationFields = (AnswerHighlightAnnotationFields) other;
        return Intrinsics.areEqual(this.hasHighlightAnnotation, answerHighlightAnnotationFields.hasHighlightAnnotation) && Intrinsics.areEqual(this.visualAnnotationsStatus, answerHighlightAnnotationFields.visualAnnotationsStatus) && Intrinsics.areEqual(this.visualAnnotationsJson, answerHighlightAnnotationFields.visualAnnotationsJson) && Intrinsics.areEqual(this.answerJsonWithReferences, answerHighlightAnnotationFields.answerJsonWithReferences);
    }

    @Nullable
    public final String getAnswerJsonWithReferences() {
        return this.answerJsonWithReferences;
    }

    @Nullable
    public final Boolean getHasHighlightAnnotation() {
        return this.hasHighlightAnnotation;
    }

    @Nullable
    public final String getVisualAnnotationsJson() {
        return this.visualAnnotationsJson;
    }

    @Nullable
    public final String getVisualAnnotationsStatus() {
        return this.visualAnnotationsStatus;
    }

    public final boolean hasData() {
        String str;
        String str2;
        String str3;
        return (this.hasHighlightAnnotation == null && ((str = this.visualAnnotationsStatus) == null || StringsKt.isBlank(str)) && (((str2 = this.visualAnnotationsJson) == null || StringsKt.isBlank(str2)) && ((str3 = this.answerJsonWithReferences) == null || StringsKt.isBlank(str3)))) ? false : true;
    }

    public int hashCode() {
        Boolean bool = this.hasHighlightAnnotation;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.visualAnnotationsStatus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.visualAnnotationsJson;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.answerJsonWithReferences;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnswerHighlightAnnotationFields(hasHighlightAnnotation=" + this.hasHighlightAnnotation + ", visualAnnotationsStatus=" + this.visualAnnotationsStatus + ", visualAnnotationsJson=" + this.visualAnnotationsJson + ", answerJsonWithReferences=" + this.answerJsonWithReferences + ")";
    }

    public AnswerHighlightAnnotationFields(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.hasHighlightAnnotation = bool;
        this.visualAnnotationsStatus = str;
        this.visualAnnotationsJson = str2;
        this.answerJsonWithReferences = str3;
    }

    public /* synthetic */ AnswerHighlightAnnotationFields(Boolean bool, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
