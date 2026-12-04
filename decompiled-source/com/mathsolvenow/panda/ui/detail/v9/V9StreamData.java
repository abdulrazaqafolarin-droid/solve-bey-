package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0086\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000eHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9StreamData;", "", "command", "", "type", "renderStyle", "content", "contentSection", "contentSectionType", "contentSubSection", "contentType", "hasFinalAnswer", "", "errorCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getCommand", "()Ljava/lang/String;", "getType", "getRenderStyle", "getContent", "getContentSection", "getContentSectionType", "getContentSubSection", "getContentType", "getHasFinalAnswer", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/mathsolvenow/panda/ui/detail/v9/V9StreamData;", "equals", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9StreamData {

    @Nullable
    private final String command;

    @Nullable
    private final String content;

    @Nullable
    private final String contentSection;

    @Nullable
    private final String contentSectionType;

    @Nullable
    private final String contentSubSection;

    @Nullable
    private final String contentType;

    @Nullable
    private final Integer errorCode;

    @Nullable
    private final Boolean hasFinalAnswer;

    @Nullable
    private final String renderStyle;

    @Nullable
    private final String type;

    public V9StreamData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Boolean bool, @Nullable Integer num) {
        this.command = str;
        this.type = str2;
        this.renderStyle = str3;
        this.content = str4;
        this.contentSection = str5;
        this.contentSectionType = str6;
        this.contentSubSection = str7;
        this.contentType = str8;
        this.hasFinalAnswer = bool;
        this.errorCode = num;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRenderStyle() {
        return this.renderStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentSection() {
        return this.contentSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContentSectionType() {
        return this.contentSectionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getContentSubSection() {
        return this.contentSubSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getHasFinalAnswer() {
        return this.hasFinalAnswer;
    }

    @NotNull
    public final V9StreamData copy(@Nullable String command, @Nullable String type, @Nullable String renderStyle, @Nullable String content, @Nullable String contentSection, @Nullable String contentSectionType, @Nullable String contentSubSection, @Nullable String contentType, @Nullable Boolean hasFinalAnswer, @Nullable Integer errorCode) {
        return new V9StreamData(command, type, renderStyle, content, contentSection, contentSectionType, contentSubSection, contentType, hasFinalAnswer, errorCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9StreamData)) {
            return false;
        }
        V9StreamData v9StreamData = (V9StreamData) other;
        return Intrinsics.areEqual(this.command, v9StreamData.command) && Intrinsics.areEqual(this.type, v9StreamData.type) && Intrinsics.areEqual(this.renderStyle, v9StreamData.renderStyle) && Intrinsics.areEqual(this.content, v9StreamData.content) && Intrinsics.areEqual(this.contentSection, v9StreamData.contentSection) && Intrinsics.areEqual(this.contentSectionType, v9StreamData.contentSectionType) && Intrinsics.areEqual(this.contentSubSection, v9StreamData.contentSubSection) && Intrinsics.areEqual(this.contentType, v9StreamData.contentType) && Intrinsics.areEqual(this.hasFinalAnswer, v9StreamData.hasFinalAnswer) && Intrinsics.areEqual(this.errorCode, v9StreamData.errorCode);
    }

    @Nullable
    public final String getCommand() {
        return this.command;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getContentSection() {
        return this.contentSection;
    }

    @Nullable
    public final String getContentSectionType() {
        return this.contentSectionType;
    }

    @Nullable
    public final String getContentSubSection() {
        return this.contentSubSection;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final Boolean getHasFinalAnswer() {
        return this.hasFinalAnswer;
    }

    @Nullable
    public final String getRenderStyle() {
        return this.renderStyle;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.command;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.renderStyle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentSection;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contentSectionType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.contentSubSection;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.contentType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.hasFinalAnswer;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.errorCode;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9StreamData(command=" + this.command + ", type=" + this.type + ", renderStyle=" + this.renderStyle + ", content=" + this.content + ", contentSection=" + this.contentSection + ", contentSectionType=" + this.contentSectionType + ", contentSubSection=" + this.contentSubSection + ", contentType=" + this.contentType + ", hasFinalAnswer=" + this.hasFinalAnswer + ", errorCode=" + this.errorCode + ")";
    }

    public /* synthetic */ V9StreamData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (i & 256) != 0 ? Boolean.FALSE : bool, (i & 512) != 0 ? null : num);
    }
}
