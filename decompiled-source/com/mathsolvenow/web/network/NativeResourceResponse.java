package com.mathsolvenow.web.network;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeResourceProxy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJZ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0015J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001a¨\u00064"}, d2 = {"Lcom/mathsolvenow/web/network/NativeResourceResponse;", "Ljava/io/Closeable;", "", "mimeType", "encoding", "", "statusCode", "reasonPhrase", "", "headers", "Ljava/io/InputStream;", TtmlNode.TAG_BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "()Ljava/util/Map;", "component6", "()Ljava/io/InputStream;", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)Lcom/mathsolvenow/web/network/NativeResourceResponse;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMimeType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getEncoding", "c", "I", "getStatusCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getReasonPhrase", "e", "Ljava/util/Map;", "getHeaders", "f", "Ljava/io/InputStream;", "getBody", "web-network_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeResourceResponse implements Closeable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mimeType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String encoding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int statusCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reasonPhrase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> headers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final InputStream body;

    public NativeResourceResponse(@NotNull String str, @Nullable String str2, int i, @NotNull String str3, @NotNull Map<String, String> map, @NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(str3, "reasonPhrase");
        Intrinsics.checkNotNullParameter(map, "headers");
        Intrinsics.checkNotNullParameter(inputStream, TtmlNode.TAG_BODY);
        this.mimeType = str;
        this.encoding = str2;
        this.statusCode = i;
        this.reasonPhrase = str3;
        this.headers = map;
        this.body = inputStream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeResourceResponse copy$default(NativeResourceResponse nativeResourceResponse, String str, String str2, int i, String str3, Map map, InputStream inputStream, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nativeResourceResponse.mimeType;
        }
        if ((i2 & 2) != 0) {
            str2 = nativeResourceResponse.encoding;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            i = nativeResourceResponse.statusCode;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str3 = nativeResourceResponse.reasonPhrase;
        }
        String str5 = str3;
        if ((i2 & 16) != 0) {
            map = nativeResourceResponse.headers;
        }
        Map map2 = map;
        if ((i2 & 32) != 0) {
            inputStream = nativeResourceResponse.body;
        }
        return nativeResourceResponse.copy(str, str4, i3, str5, map2, inputStream);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.body.close();
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncoding() {
        return this.encoding;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReasonPhrase() {
        return this.reasonPhrase;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.headers;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InputStream getBody() {
        return this.body;
    }

    @NotNull
    public final NativeResourceResponse copy(@NotNull String mimeType, @Nullable String encoding, int statusCode, @NotNull String reasonPhrase, @NotNull Map<String, String> headers, @NotNull InputStream body) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(reasonPhrase, "reasonPhrase");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, TtmlNode.TAG_BODY);
        return new NativeResourceResponse(mimeType, encoding, statusCode, reasonPhrase, headers, body);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeResourceResponse)) {
            return false;
        }
        NativeResourceResponse nativeResourceResponse = (NativeResourceResponse) other;
        return Intrinsics.areEqual(this.mimeType, nativeResourceResponse.mimeType) && Intrinsics.areEqual(this.encoding, nativeResourceResponse.encoding) && this.statusCode == nativeResourceResponse.statusCode && Intrinsics.areEqual(this.reasonPhrase, nativeResourceResponse.reasonPhrase) && Intrinsics.areEqual(this.headers, nativeResourceResponse.headers) && Intrinsics.areEqual(this.body, nativeResourceResponse.body);
    }

    @NotNull
    public final InputStream getBody() {
        return this.body;
    }

    @Nullable
    public final String getEncoding() {
        return this.encoding;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final String getReasonPhrase() {
        return this.reasonPhrase;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = this.mimeType.hashCode() * 31;
        String str = this.encoding;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.statusCode)) * 31) + this.reasonPhrase.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.body.hashCode();
    }

    @NotNull
    public String toString() {
        return "NativeResourceResponse(mimeType=" + this.mimeType + ", encoding=" + this.encoding + ", statusCode=" + this.statusCode + ", reasonPhrase=" + this.reasonPhrase + ", headers=" + this.headers + ", body=" + this.body + ")";
    }
}
