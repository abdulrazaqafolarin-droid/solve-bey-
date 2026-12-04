package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NetworkEventListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\bJ!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\bJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\bJ\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\bJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b(\u0010!J9\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\bJ\u001f\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010:\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00103R\u0016\u0010<\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010>\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010@\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00103R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/mathsolvenow/panda/app/network/NetworkEventListener;", "Lokhttp3/EventListener;", "<init>", "()V", "Lokhttp3/Call;", "call", "", "callStart", "(Lokhttp3/Call;)V", "", "domainName", "dnsStart", "(Lokhttp3/Call;Ljava/lang/String;)V", "", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Lokhttp3/Call;Ljava/lang/String;Ljava/util/List;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "Ljava/net/Proxy;", "proxy", "connectStart", "(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "secureConnectStart", "Lokhttp3/Handshake;", "handshake", "secureConnectEnd", "(Lokhttp3/Call;Lokhttp3/Handshake;)V", "requestBodyStart", "", "byteCount", "requestBodyEnd", "(Lokhttp3/Call;J)V", "responseHeadersStart", "Lokhttp3/Response;", "response", "responseHeadersEnd", "(Lokhttp3/Call;Lokhttp3/Response;)V", "responseBodyStart", "responseBodyEnd", "Lokhttp3/Protocol;", "protocol", "Ljava/io/IOException;", "ioe", "connectFailed", "(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;Ljava/io/IOException;)V", "callEnd", "callFailed", "(Lokhttp3/Call;Ljava/io/IOException;)V", "a", "J", "callStartTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "dnsStartTime", "c", "connectStartTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "secureConnectStartTime", "e", "requestStartTime", "f", "responseStartTime", "g", "responseEndTime", "h", "Ljava/util/List;", "resolvedAddresses", "i", "Ljava/lang/String;", "connectedIp", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkEventListener extends EventListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long callStartTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long dnsStartTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long connectStartTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long secureConnectStartTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long requestStartTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long responseStartTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long responseEndTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<? extends InetAddress> resolvedAddresses = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String connectedIp = "";

    public void callEnd(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.callStartTime;
            Request request = call.request();
            if (StringsKt.contains$default(request.url().toString(), "/solveNowServer/v9", false, 2, (Object) null)) {
                long j = this.dnsStartTime - this.callStartTime;
                if (j < 0) {
                    j = 0;
                }
                FirebaseLogger.INSTANCE.logEvent("solve_stream_detailed_timing", MapsKt.mapOf(new Pair[]{TuplesKt.to("total_time", Long.valueOf(jCurrentTimeMillis)), TuplesKt.to("dns_time", Long.valueOf(j)), TuplesKt.to("connect_time", Long.valueOf(this.connectStartTime - this.dnsStartTime)), TuplesKt.to("tls_time", Long.valueOf(this.secureConnectStartTime - this.connectStartTime)), TuplesKt.to("request_time", Long.valueOf(this.requestStartTime - this.secureConnectStartTime)), TuplesKt.to("ttfb", Long.valueOf(this.responseStartTime - this.requestStartTime)), TuplesKt.to("firstResponse", Long.valueOf(this.responseStartTime - this.callStartTime)), TuplesKt.to("response_time", Long.valueOf(this.responseEndTime - this.responseStartTime)), TuplesKt.to("url", request.url().toString()), TuplesKt.to("method", request.method()), TuplesKt.to("connected_ip", this.connectedIp), TuplesKt.to("dns_provider", DoHDnsProvider.INSTANCE.getProviderForIp(this.connectedIp)), TuplesKt.to("ip_count", String.valueOf(this.resolvedAddresses.size()))}));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void callFailed(@NotNull Call call, @NotNull IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.callStartTime;
        Request request = call.request();
        String strHost = request.url().host();
        DoHDnsProvider doHDnsProvider = DoHDnsProvider.INSTANCE;
        String providerForIp = doHDnsProvider.getProviderForIp(this.connectedIp);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("total_time", Long.valueOf(jCurrentTimeMillis));
        String message = ioe.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        firebaseLogger.logEvent("solve_request_failed_timing", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error", message), TuplesKt.to("url", request.url().toString()), TuplesKt.to("method", request.method()), TuplesKt.to("connected_ip", this.connectedIp), TuplesKt.to("dns_provider", providerForIp), TuplesKt.to("ip_count", String.valueOf(this.resolvedAddresses.size()))}));
        if (call.isCanceled()) {
            return;
        }
        doHDnsProvider.clearCacheForHost(strHost);
    }

    public void callStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.callStartTime = System.currentTimeMillis();
    }

    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException ioe) {
        String hostAddress;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        String strHost = call.request().url().host();
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null || (hostAddress = address.getHostAddress()) == null) {
            return;
        }
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "connectFailed for " + strHost + ", IP: " + hostAddress + ", error: " + ioe.getMessage());
        DoHDnsProvider.INSTANCE.removeFailedIp(strHost, hostAddress);
    }

    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        String hostAddress;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.connectStartTime = System.currentTimeMillis();
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null || (hostAddress = address.getHostAddress()) == null) {
            hostAddress = "";
        }
        this.connectedIp = hostAddress;
    }

    public void dnsEnd(@NotNull Call call, @NotNull String domainName, @NotNull List<? extends InetAddress> inetAddressList) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.dnsStartTime;
        this.resolvedAddresses = inetAddressList;
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "DNS lookup took " + jCurrentTimeMillis + "ms for " + domainName + ", IPs: " + inetAddressList.size());
    }

    public void dnsStart(@NotNull Call call, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        this.dnsStartTime = System.currentTimeMillis();
    }

    public void requestBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.requestStartTime;
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "Request body sent in " + jCurrentTimeMillis + "ms, size: " + byteCount + " bytes");
    }

    public void requestBodyStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.requestStartTime = System.currentTimeMillis();
    }

    public void responseBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.responseEndTime = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.responseStartTime;
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "responseBodyEnd ,endTime:" + jCurrentTimeMillis + " received in " + j + "ms, size: " + byteCount + " bytes");
    }

    public void responseBodyStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.responseStartTime = jCurrentTimeMillis;
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "responseBodyStart ，curTime:" + jCurrentTimeMillis);
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.responseStartTime;
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "Time to first byte: " + jCurrentTimeMillis + "ms");
    }

    public void responseHeadersStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.responseStartTime = System.currentTimeMillis();
    }

    public void secureConnectEnd(@NotNull Call call, @Nullable Handshake handshake) {
        Intrinsics.checkNotNullParameter(call, "call");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.secureConnectStartTime;
        LogUtils.INSTANCE.debugInfo("NetworkTiming", "TLS handshake took " + jCurrentTimeMillis + "ms");
    }

    public void secureConnectStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.secureConnectStartTime = System.currentTimeMillis();
    }
}
