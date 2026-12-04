package com.mathsolvenow.panda.ui.detail;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/StreamDataInfoV2;", "", "content", "", "command", "renderType", "renderStyle", "contentSection", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getCommand", "getRenderType", "getRenderStyle", "getContentSection", "getMessage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StreamDataInfoV2 {

    @Nullable
    private final String command;

    @Nullable
    private final String content;

    @Nullable
    private final String contentSection;

    @Nullable
    private final String message;

    @Nullable
    private final String renderStyle;

    @Nullable
    private final String renderType;

    public StreamDataInfoV2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.content = str;
        this.command = str2;
        this.renderType = str3;
        this.renderStyle = str4;
        this.contentSection = str5;
        this.message = str6;
    }

    public static /* synthetic */ StreamDataInfoV2 copy$default(StreamDataInfoV2 streamDataInfoV2, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = streamDataInfoV2.content;
        }
        if ((i & 2) != 0) {
            str2 = streamDataInfoV2.command;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = streamDataInfoV2.renderType;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = streamDataInfoV2.renderStyle;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = streamDataInfoV2.contentSection;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = streamDataInfoV2.message;
        }
        return streamDataInfoV2.copy(str, str7, str8, str9, str10, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRenderType() {
        return this.renderType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRenderStyle() {
        return this.renderStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentSection() {
        return this.contentSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final StreamDataInfoV2 copy(@Nullable String content, @Nullable String command, @Nullable String renderType, @Nullable String renderStyle, @Nullable String contentSection, @Nullable String message) {
        return new StreamDataInfoV2(content, command, renderType, renderStyle, contentSection, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreamDataInfoV2)) {
            return false;
        }
        StreamDataInfoV2 streamDataInfoV2 = (StreamDataInfoV2) other;
        return Intrinsics.areEqual(this.content, streamDataInfoV2.content) && Intrinsics.areEqual(this.command, streamDataInfoV2.command) && Intrinsics.areEqual(this.renderType, streamDataInfoV2.renderType) && Intrinsics.areEqual(this.renderStyle, streamDataInfoV2.renderStyle) && Intrinsics.areEqual(this.contentSection, streamDataInfoV2.contentSection) && Intrinsics.areEqual(this.message, streamDataInfoV2.message);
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
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getRenderStyle() {
        return this.renderStyle;
    }

    @Nullable
    public final String getRenderType() {
        return this.renderType;
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.command;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.renderType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.renderStyle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentSection;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.message;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StreamDataInfoV2(content=" + this.content + ", command=" + this.command + ", renderType=" + this.renderType + ", renderStyle=" + this.renderStyle + ", contentSection=" + this.contentSection + ", message=" + this.message + ")";
    }
}
