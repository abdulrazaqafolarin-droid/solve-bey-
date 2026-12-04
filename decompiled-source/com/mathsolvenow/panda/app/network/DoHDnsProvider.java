package com.mathsolvenow.panda.app.network;

import android.app.Application;
import androidx.collection.LruCache;
import com.blankj.utilcode.util.Utils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DoHDnsProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cRT\u0010\"\u001aB\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00120\u0012 \u001f* \u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00120\u0012\u0018\u00010\u001e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/app/network/DoHDnsProvider;", "", "<init>", "()V", "Lokhttp3/Dns;", "getDns", "()Lokhttp3/Dns;", "", "ip", "getProviderForIp", "(Ljava/lang/String;)Ljava/lang/String;", "hostname", "failedIp", "", "removeFailedIp", "(Ljava/lang/String;Ljava/lang/String;)V", "clearCacheForHost", "(Ljava/lang/String;)V", "", "e", "()Z", "", "c", "()J", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "getIpProviderMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "ipProviderMap", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "reportedHostnames", "Landroidx/collection/LruCache;", "Lcom/mathsolvenow/panda/app/network/CachedDnsResult;", "Landroidx/collection/LruCache;", "dnsCache", "Lokhttp3/OkHttpClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "()Lokhttp3/OkHttpClient;", "dohClient", "DoHDns", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoHDnsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoHDnsProvider.kt\ncom/mathsolvenow/panda/app/network/DoHDnsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,403:1\n774#2:404\n865#2,2:405\n*S KotlinDebug\n*F\n+ 1 DoHDnsProvider.kt\ncom/mathsolvenow/panda/app/network/DoHDnsProvider\n*L\n156#1:404\n156#1:405,2\n*E\n"})
public final class DoHDnsProvider {

    @NotNull
    public static final DoHDnsProvider INSTANCE = new DoHDnsProvider();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, String> ipProviderMap = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ConcurrentHashMap.KeySetView<String, Boolean> reportedHostnames = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LruCache<String, CachedDnsResult> dnsCache = new LruCache<>(16);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy dohClient = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.j
        public final Object invoke() {
            return DoHDnsProvider.b();
        }
    });

    /* JADX INFO: compiled from: DoHDnsProvider.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ_\u0010\u0016\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\u00042\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\rj\b\u0012\u0004\u0012\u00020\u0004`\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\tJ%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\tR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/app/network/DoHDnsProvider$DoHDns;", "Lokhttp3/Dns;", "<init>", "()V", "", "hostname", "", "Ljava/net/InetAddress;", "lookup", "(Ljava/lang/String;)Ljava/util/List;", "m", "addresses", "provider", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "mergedIps", "", "result", "", "", "providerStats", "", "h", "(Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/List;Ljava/util/Map;)V", "baseUrl", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", CampaignEx.JSON_KEY_AD_Q, "j", "json", "o", "", "a", "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_K, "()J", "cacheTtl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDoHDnsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoHDnsProvider.kt\ncom/mathsolvenow/panda/app/network/DoHDnsProvider$DoHDns\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,403:1\n1617#2,9:404\n1869#2:413\n1870#2:415\n1626#2:416\n1617#2,9:417\n1869#2:426\n1870#2:428\n1626#2:429\n1#3:414\n1#3:427\n*S KotlinDebug\n*F\n+ 1 DoHDnsProvider.kt\ncom/mathsolvenow/panda/app/network/DoHDnsProvider$DoHDns\n*L\n330#1:404,9\n330#1:413\n330#1:415\n330#1:416\n345#1:417,9\n345#1:426\n345#1:428\n345#1:429\n330#1:414\n345#1:427\n*E\n"})
    public static final class DoHDns implements Dns {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        public static final ConcurrentHashMap<String, FutureTask<List<InetAddress>>> c = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Lazy cacheTtl = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.l
            public final Object invoke() {
                return Long.valueOf(DoHDnsProvider.DoHDns.i());
            }
        });

        /* JADX INFO: compiled from: DoHDnsProvider.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/network/DoHDnsProvider$DoHDns$Companion;", "", "<init>", "()V", "futureCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/FutureTask;", "", "Ljava/net/InetAddress;", "getFutureCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ConcurrentHashMap<String, FutureTask<List<InetAddress>>> getFutureCache() {
                return DoHDns.c;
            }

            public Companion() {
            }
        }

        public static final long i() {
            return DoHDnsProvider.INSTANCE.c();
        }

        public static final List l(DoHDns doHDns, String str) {
            return doHDns.m(str);
        }

        public static final CharSequence n(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return entry.getKey() + "(" + entry.getValue() + ")";
        }

        public final void h(List<? extends InetAddress> addresses, String provider, LinkedHashSet<String> mergedIps, List<InetAddress> result, Map<String, Integer> providerStats) {
            int i = 0;
            for (InetAddress inetAddress : addresses) {
                String hostAddress = inetAddress.getHostAddress();
                if (hostAddress != null) {
                    if (mergedIps.add(hostAddress)) {
                        result.add(inetAddress);
                        DoHDnsProvider.INSTANCE.getIpProviderMap().put(hostAddress, provider);
                        i++;
                    } else {
                        DoHDnsProvider doHDnsProvider = DoHDnsProvider.INSTANCE;
                        String str = doHDnsProvider.getIpProviderMap().get(hostAddress);
                        if (str != null && !StringsKt.contains$default(str, provider, false, 2, (Object) null)) {
                            doHDnsProvider.getIpProviderMap().put(hostAddress, str + "+" + provider);
                        }
                    }
                }
            }
            if (i > 0) {
                providerStats.put(provider, Integer.valueOf(i));
            }
        }

        public final List<InetAddress> j(String baseUrl, String hostname) {
            String strString;
            Response responseExecute = FirebasePerfOkHttpClient.execute(DoHDnsProvider.INSTANCE.d().newCall(new Request.Builder().url(baseUrl + "?name=" + hostname + "&type=A").header("Accept", "application/dns-json").build()));
            try {
                if (responseExecute.isSuccessful()) {
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                        List<InetAddress> listO = o(strString);
                        CloseableKt.closeFinally(responseExecute, (Throwable) null);
                        return listO;
                    }
                    List<InetAddress> listEmptyList = CollectionsKt.emptyList();
                    CloseableKt.closeFinally(responseExecute, (Throwable) null);
                    return listEmptyList;
                }
                LogUtils.INSTANCE.debugInfo("DoHDns", "DoH HTTP error: " + responseExecute.code() + " from " + baseUrl + " for " + hostname);
                List<InetAddress> listEmptyList2 = CollectionsKt.emptyList();
                CloseableKt.closeFinally(responseExecute, (Throwable) null);
                return listEmptyList2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        }

        public final long k() {
            return ((Number) this.cacheTtl.getValue()).longValue();
        }

        @NotNull
        public List<InetAddress> lookup(@NotNull final String hostname) {
            FutureTask<List<InetAddress>> futureTaskPutIfAbsent;
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            synchronized (DoHDnsProvider.dnsCache) {
                CachedDnsResult cachedDnsResult = (CachedDnsResult) DoHDnsProvider.dnsCache.get(hostname);
                if (cachedDnsResult != null) {
                    if (System.currentTimeMillis() - cachedDnsResult.getTimestamp() < k()) {
                        LogUtils.INSTANCE.debugInfo("DoHDns", "DNS cache hit for " + hostname + ", age: " + ((System.currentTimeMillis() - cachedDnsResult.getTimestamp()) / ((long) 1000)) + "s");
                        return cachedDnsResult.a();
                    }
                    DoHDnsProvider.dnsCache.remove(hostname);
                    LogUtils.INSTANCE.debugInfo("DoHDns", "DNS cache expired for " + hostname);
                }
                Unit unit = Unit.INSTANCE;
                ConcurrentHashMap<String, FutureTask<List<InetAddress>>> concurrentHashMap = c;
                FutureTask<List<InetAddress>> futureTask = concurrentHashMap.get(hostname);
                if (futureTask == null && (futureTaskPutIfAbsent = concurrentHashMap.putIfAbsent(hostname, (futureTask = new FutureTask<>(new Callable() { // from class: com.mathsolvenow.panda.app.network.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return DoHDnsProvider.DoHDns.l(this.a, hostname);
                    }
                })))) != null) {
                    futureTask = futureTaskPutIfAbsent;
                }
                try {
                    futureTask.run();
                    List<InetAddress> list = futureTask.get();
                    if (list.isEmpty()) {
                        throw new UnknownHostException("DoH lookup failed for " + hostname);
                    }
                    synchronized (DoHDnsProvider.dnsCache) {
                        LruCache lruCache = DoHDnsProvider.dnsCache;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Intrinsics.checkNotNull(list);
                    }
                    concurrentHashMap.remove(hostname);
                    return list;
                } catch (Throwable th) {
                    try {
                        c.remove(hostname);
                        if (th instanceof UnknownHostException) {
                            throw th;
                        }
                        throw new UnknownHostException("DoH lookup failed for " + hostname + ": " + th.getMessage());
                    } catch (Throwable th2) {
                        c.remove(hostname);
                        throw th2;
                    }
                }
            }
        }

        public final List<InetAddress> m(String hostname) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BuildersKt.runBlocking(Dispatchers.getIO(), new DoHDnsProvider$DoHDns$parallelLookup$1(this, linkedHashSet, arrayList, linkedHashMap, hostname, null));
            String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap.entrySet(), "+", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.network.m
                public final Object invoke(Object obj) {
                    return DoHDnsProvider.DoHDns.n((Map.Entry) obj);
                }
            }, 30, (Object) null);
            LogUtils.INSTANCE.debugInfo("DoHDns", "parallelLookup " + hostname + ": " + arrayList.size() + " IPs from [" + strJoinToString$default + "]");
            if (arrayList.isEmpty()) {
                FirebaseLogger.INSTANCE.logEvent("doh_resolve_all_failed", MapsKt.mapOf(TuplesKt.to("hostname", hostname)));
            } else if (DoHDnsProvider.reportedHostnames.add(hostname)) {
                FirebaseLogger.INSTANCE.logEvent("doh_resolve_success", MapsKt.mapOf(new Pair[]{TuplesKt.to("provider", strJoinToString$default), TuplesKt.to("hostname", hostname), TuplesKt.to("ip_count", String.valueOf(arrayList.size()))}));
            }
            return arrayList;
        }

        public final List<InetAddress> o(String json) throws JSONException {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(json);
            int iOptInt = jSONObject.optInt("Status", -1);
            if (iOptInt != 0) {
                LogUtils.INSTANCE.debugInfo("DoHDns", "DoH DNS response status: " + iOptInt + " (non-zero means error)");
                return CollectionsKt.emptyList();
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Answer");
            if (jSONArrayOptJSONArray == null) {
                return CollectionsKt.emptyList();
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                int iOptInt2 = jSONObject2.optInt("type");
                if (iOptInt2 == 1 || iOptInt2 == 28) {
                    String strOptString = jSONObject2.optString(DataSchemeDataSource.SCHEME_DATA, "");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        try {
                            InetAddress byName = InetAddress.getByName(strOptString);
                            Intrinsics.checkNotNullExpressionValue(byName, "getByName(...)");
                            arrayList.add(byName);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            return arrayList;
        }

        public final List<InetAddress> p(String baseUrl, String hostname) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                List<InetAddress> listJ = j(baseUrl, hostname);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listJ.iterator();
                while (it.hasNext()) {
                    String hostAddress = ((InetAddress) it.next()).getHostAddress();
                    if (hostAddress != null) {
                        arrayList.add(hostAddress);
                    }
                }
                LogUtils.INSTANCE.debugInfo("DoHDns", "DoH [" + baseUrl + "] resolved " + hostname + " in " + jCurrentTimeMillis2 + "ms → IPs: " + arrayList);
                return listJ;
            } catch (Exception e) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                LogUtils.INSTANCE.debugInfo("DoHDns", "DoH [" + baseUrl + "] failed for " + hostname + " in " + jCurrentTimeMillis3 + "ms, error: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                return CollectionsKt.emptyList();
            }
        }

        public final List<InetAddress> q(String hostname) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                List<InetAddress> listLookup = Dns.SYSTEM.lookup(hostname);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listLookup.iterator();
                while (it.hasNext()) {
                    String hostAddress = ((InetAddress) it.next()).getHostAddress();
                    if (hostAddress != null) {
                        arrayList.add(hostAddress);
                    }
                }
                LogUtils.INSTANCE.debugInfo("DoHDns", "SystemDNS resolved " + hostname + " in " + jCurrentTimeMillis2 + "ms → IPs: " + arrayList);
                return listLookup;
            } catch (Exception e) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                LogUtils.INSTANCE.debugInfo("DoHDns", "SystemDNS failed for " + hostname + " in " + jCurrentTimeMillis3 + "ms, error: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                return CollectionsKt.emptyList();
            }
        }
    }

    public static final OkHttpClient b() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(5L, timeUnit).readTimeout(5L, timeUnit).build();
    }

    public final long c() {
        return ((long) (DoHConfig.INSTANCE.fromRemoteConfig().getCacheTtlMinutes() * 60)) * 1000;
    }

    public final void clearCacheForHost(@NotNull String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        LruCache<String, CachedDnsResult> lruCache = dnsCache;
        synchronized (lruCache) {
        }
        DoHDns.INSTANCE.getFutureCache().remove(hostname);
        LogUtils.INSTANCE.debugInfo("DoHDns", "Cache cleared for " + hostname);
    }

    public final OkHttpClient d() {
        return (OkHttpClient) dohClient.getValue();
    }

    public final boolean e() {
        DoHConfig doHConfigFromRemoteConfig = DoHConfig.INSTANCE.fromRemoteConfig();
        if (doHConfigFromRemoteConfig.getSkipCountryFilter()) {
            return true;
        }
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        String countryCode = userInfo != null ? userInfo.getCountryCode() : null;
        if (countryCode == null) {
            countryCode = "";
        }
        Locale locale = Locale.ROOT;
        String upperCase = countryCode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 0) {
            DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
            Application app = Utils.getApp();
            Intrinsics.checkNotNullExpressionValue(app, "getApp(...)");
            upperCase = deviceUtil.getCountryFromLocation(app).toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        return doHConfigFromRemoteConfig.d().contains(upperCase);
    }

    @Nullable
    public final Dns getDns() {
        if (e()) {
            return new DoHDns();
        }
        return null;
    }

    @NotNull
    public final ConcurrentHashMap<String, String> getIpProviderMap() {
        return ipProviderMap;
    }

    @NotNull
    public final String getProviderForIp(@Nullable String ip) {
        String str;
        return (ip == null || ip.length() == 0 || (str = ipProviderMap.get(ip)) == null) ? "unknown" : str;
    }

    public final void removeFailedIp(@NotNull String hostname, @NotNull String failedIp) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(failedIp, "failedIp");
        LruCache<String, CachedDnsResult> lruCache = dnsCache;
        synchronized (lruCache) {
            try {
                CachedDnsResult cachedDnsResult = (CachedDnsResult) lruCache.get(hostname);
                if (cachedDnsResult == null) {
                    return;
                }
                List<InetAddress> listA = cachedDnsResult.a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    if (!Intrinsics.areEqual(((InetAddress) obj).getHostAddress(), failedIp)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    dnsCache.remove(hostname);
                    LogUtils.INSTANCE.debugInfo("DoHDns", "All IPs failed for " + hostname + ", cache cleared");
                } else {
                    dnsCache.put(hostname, new CachedDnsResult(cachedDnsResult.getTimestamp(), arrayList));
                    LogUtils.INSTANCE.debugInfo("DoHDns", "Removed failed IP " + failedIp + " for " + hostname + ", " + arrayList.size() + " IPs remaining");
                }
                Unit unit = Unit.INSTANCE;
                ipProviderMap.remove(failedIp);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
