package com.mathsolvenow.web.page;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.mathsolvenow.web.bridge.BridgeReadiness;
import com.mathsolvenow.web.bridge.BridgeRuntime;
import com.mathsolvenow.web.network.NativeResourceProxy;
import com.mathsolvenow.web.network.NativeResourceRequest;
import com.mathsolvenow.web.network.NativeResourceResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemotePageProtocol.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/mathsolvenow/web/page/RemotePageProtocol;", "", "Lcom/mathsolvenow/web/page/BridgeMounter;", "bridge", "Lcom/mathsolvenow/web/network/NativeResourceProxy;", "network", "<init>", "(Lcom/mathsolvenow/web/page/BridgeMounter;Lcom/mathsolvenow/web/network/NativeResourceProxy;)V", "", "beginDocument", "()V", "", "documentStartScript", "", "configureDocument", "(Ljava/lang/String;)Z", "script", "Lcom/mathsolvenow/web/bridge/BridgeReadiness;", "readiness", "coalesceKey", "send", "(Ljava/lang/String;Lcom/mathsolvenow/web/bridge/BridgeReadiness;Ljava/lang/String;)Z", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "intercept", "(Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "dispose", "a", "Lcom/mathsolvenow/web/page/BridgeMounter;", "getBridge", "()Lcom/mathsolvenow/web/page/BridgeMounter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/web/network/NativeResourceProxy;", "c", "Z", "disposed", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemotePageProtocol {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BridgeMounter bridge;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final NativeResourceProxy network;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean disposed;

    public RemotePageProtocol(@NotNull BridgeMounter bridgeMounter, @NotNull NativeResourceProxy nativeResourceProxy) {
        Intrinsics.checkNotNullParameter(bridgeMounter, "bridge");
        Intrinsics.checkNotNullParameter(nativeResourceProxy, "network");
        this.bridge = bridgeMounter;
        this.network = nativeResourceProxy;
    }

    public static /* synthetic */ boolean send$default(RemotePageProtocol remotePageProtocol, String str, BridgeReadiness bridgeReadiness, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            bridgeReadiness = BridgeReadiness.PAGE;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return remotePageProtocol.send(str, bridgeReadiness, str2);
    }

    public final void beginDocument() {
        if (this.disposed) {
            return;
        }
        this.bridge.getRuntime().beginDocument();
        this.network.cancelForNavigation();
    }

    public final boolean configureDocument(@Nullable String documentStartScript) {
        return !this.disposed && this.bridge.replaceDocumentScript(documentStartScript);
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        try {
            this.bridge.dispose();
        } finally {
            this.network.close();
        }
    }

    @NotNull
    public final BridgeMounter getBridge() {
        return this.bridge;
    }

    @Nullable
    public final WebResourceResponse intercept(@NotNull WebResourceRequest request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        NativeResourceProxy nativeResourceProxy = this.network;
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String method = request.getMethod();
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        boolean zIsForMainFrame = request.isForMainFrame();
        Map<String, String> requestHeaders = request.getRequestHeaders();
        Intrinsics.checkNotNullExpressionValue(requestHeaders, "getRequestHeaders(...)");
        NativeResourceResponse nativeResourceResponseIntercept = nativeResourceProxy.intercept(new NativeResourceRequest(string, method, zIsForMainFrame, requestHeaders));
        if (nativeResourceResponseIntercept == null) {
            return null;
        }
        try {
            return new WebResourceResponse(nativeResourceResponseIntercept.getMimeType(), nativeResourceResponseIntercept.getEncoding(), nativeResourceResponseIntercept.getStatusCode(), nativeResourceResponseIntercept.getReasonPhrase(), nativeResourceResponseIntercept.getHeaders(), nativeResourceResponseIntercept.getBody());
        } catch (Exception unused) {
            nativeResourceResponseIntercept.getBody().close();
            return null;
        }
    }

    public final boolean send(@NotNull String script, @NotNull BridgeReadiness readiness, @Nullable String coalesceKey) {
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(readiness, "readiness");
        if (!this.disposed) {
            BridgeRuntime runtime = this.bridge.getRuntime();
            if (runtime.send(script, (24 & 2) != 0 ? BridgeReadiness.PAGE : readiness, (24 & 4) != 0 ? null : coalesceKey, (24 & 8) != 0 ? 10000L : 0L, (24 & 16) != 0 ? runtime.generation : 0L)) {
                return true;
            }
        }
        return false;
    }
}
