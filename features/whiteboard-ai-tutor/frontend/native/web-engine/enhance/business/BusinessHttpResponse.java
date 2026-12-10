package com.mathsolvenow.web.enhance.business;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BusinessHttpTransport.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "", "", "status", "", "", "headers", TtmlNode.TAG_BODY, "<init>", "(ILjava/util/Map;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/util/Map;", "component3", "()Ljava/lang/String;", "copy", "(ILjava/util/Map;Ljava/lang/String;)Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStatus", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "getHeaders", "c", "Ljava/lang/String;", "getBody", "web-enhance-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BusinessHttpResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int status;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> headers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    public BusinessHttpResponse(int i, @NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "headers");
        Intrinsics.checkNotNullParameter(str, TtmlNode.TAG_BODY);
        this.status = i;
        this.headers = map;
        this.body = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BusinessHttpResponse copy$default(BusinessHttpResponse businessHttpResponse, int i, Map map, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = businessHttpResponse.status;
        }
        if ((i2 & 2) != 0) {
            map = businessHttpResponse.headers;
        }
        if ((i2 & 4) != 0) {
            str = businessHttpResponse.body;
        }
        return businessHttpResponse.copy(i, map, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.headers;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final BusinessHttpResponse copy(int status, @NotNull Map<String, String> headers, @NotNull String body) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, TtmlNode.TAG_BODY);
        return new BusinessHttpResponse(status, headers, body);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHttpResponse)) {
            return false;
        }
        BusinessHttpResponse businessHttpResponse = (BusinessHttpResponse) other;
        return this.status == businessHttpResponse.status && Intrinsics.areEqual(this.headers, businessHttpResponse.headers) && Intrinsics.areEqual(this.body, businessHttpResponse.body);
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.status) * 31) + this.headers.hashCode()) * 31) + this.body.hashCode();
    }

    @NotNull
    public String toString() {
        return "BusinessHttpResponse(status=" + this.status + ", headers=" + this.headers + ", body=" + this.body + ")";
    }
}
