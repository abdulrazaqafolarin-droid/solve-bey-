package com.mathsolvenow.panda.app.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.data.model.bean.QuestionScan;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TeXViewMonitor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u000201B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0003J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001c0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewMonitor;", "", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "", "url", "", "isSingleWeb", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Z)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "resourceUrl", "onLoadResource", "onWebViewDestroy", "(Landroid/webkit/WebView;)V", "resetLoadUrls", "", "hashCode", "", "startTime", "Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;", "deviceInfo", "e", "(IJLcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;)V", "Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$LoadingState;", "state", "elapsedTime", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$LoadingState;J)Ljava/util/Map;", "f", "(Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$LoadingState;J)V", "c", "(Landroid/webkit/WebView;)Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "loadingStatesByUrl", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "monitorScope", "LoadingState", "DeviceInfo", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTeXViewMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeXViewMonitor.kt\ncom/mathsolvenow/panda/app/util/TeXViewMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,267:1\n1#2:268\n*E\n"})
public final class TeXViewMonitor {

    @NotNull
    public static final TeXViewMonitor INSTANCE = new TeXViewMonitor();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<Integer, LoadingState> loadingStatesByUrl = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope monitorScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: compiled from: TeXViewMonitor.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u000fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\n\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b\u000b\u0010\u0016¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;", "", "", "androidVersion", "", "sdkInt", "manufacturer", "model", "webViewVersion", "", "isDebug", "isSingleWeb", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "()Z", "component7", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAndroidVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getSdkInt", "c", "getManufacturer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getModel", "e", "getWebViewVersion", "f", "Z", "g", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String androidVersion;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int sdkInt;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String manufacturer;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String model;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String webViewVersion;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isDebug;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean isSingleWeb;

        public DeviceInfo(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "androidVersion");
            Intrinsics.checkNotNullParameter(str2, "manufacturer");
            Intrinsics.checkNotNullParameter(str3, "model");
            Intrinsics.checkNotNullParameter(str4, "webViewVersion");
            this.androidVersion = str;
            this.sdkInt = i;
            this.manufacturer = str2;
            this.model = str3;
            this.webViewVersion = str4;
            this.isDebug = z;
            this.isSingleWeb = z2;
        }

        public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, int i, String str2, String str3, String str4, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = deviceInfo.androidVersion;
            }
            if ((i2 & 2) != 0) {
                i = deviceInfo.sdkInt;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                str2 = deviceInfo.manufacturer;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                str3 = deviceInfo.model;
            }
            String str6 = str3;
            if ((i2 & 16) != 0) {
                str4 = deviceInfo.webViewVersion;
            }
            String str7 = str4;
            if ((i2 & 32) != 0) {
                z = deviceInfo.isDebug;
            }
            boolean z3 = z;
            if ((i2 & 64) != 0) {
                z2 = deviceInfo.isSingleWeb;
            }
            return deviceInfo.copy(str, i3, str5, str6, str7, z3, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAndroidVersion() {
            return this.androidVersion;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSdkInt() {
            return this.sdkInt;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getManufacturer() {
            return this.manufacturer;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getWebViewVersion() {
            return this.webViewVersion;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsDebug() {
            return this.isDebug;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsSingleWeb() {
            return this.isSingleWeb;
        }

        @NotNull
        public final DeviceInfo copy(@NotNull String androidVersion, int sdkInt, @NotNull String manufacturer, @NotNull String model, @NotNull String webViewVersion, boolean isDebug, boolean isSingleWeb) {
            Intrinsics.checkNotNullParameter(androidVersion, "androidVersion");
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(webViewVersion, "webViewVersion");
            return new DeviceInfo(androidVersion, sdkInt, manufacturer, model, webViewVersion, isDebug, isSingleWeb);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceInfo)) {
                return false;
            }
            DeviceInfo deviceInfo = (DeviceInfo) other;
            return Intrinsics.areEqual(this.androidVersion, deviceInfo.androidVersion) && this.sdkInt == deviceInfo.sdkInt && Intrinsics.areEqual(this.manufacturer, deviceInfo.manufacturer) && Intrinsics.areEqual(this.model, deviceInfo.model) && Intrinsics.areEqual(this.webViewVersion, deviceInfo.webViewVersion) && this.isDebug == deviceInfo.isDebug && this.isSingleWeb == deviceInfo.isSingleWeb;
        }

        @NotNull
        public final String getAndroidVersion() {
            return this.androidVersion;
        }

        @NotNull
        public final String getManufacturer() {
            return this.manufacturer;
        }

        @NotNull
        public final String getModel() {
            return this.model;
        }

        public final int getSdkInt() {
            return this.sdkInt;
        }

        @NotNull
        public final String getWebViewVersion() {
            return this.webViewVersion;
        }

        public int hashCode() {
            return (((((((((((this.androidVersion.hashCode() * 31) + Integer.hashCode(this.sdkInt)) * 31) + this.manufacturer.hashCode()) * 31) + this.model.hashCode()) * 31) + this.webViewVersion.hashCode()) * 31) + Boolean.hashCode(this.isDebug)) * 31) + Boolean.hashCode(this.isSingleWeb);
        }

        public final boolean isDebug() {
            return this.isDebug;
        }

        public final boolean isSingleWeb() {
            return this.isSingleWeb;
        }

        @NotNull
        public String toString() {
            return "DeviceInfo(androidVersion=" + this.androidVersion + ", sdkInt=" + this.sdkInt + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ", webViewVersion=" + this.webViewVersion + ", isDebug=" + this.isDebug + ", isSingleWeb=" + this.isSingleWeb + ")";
        }
    }

    public static final void d(int i, long j, DeviceInfo deviceInfo) {
        INSTANCE.e(i, j, deviceInfo);
    }

    public static /* synthetic */ void onPageStarted$default(TeXViewMonitor teXViewMonitor, WebView webView, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        teXViewMonitor.onPageStarted(webView, str, z);
    }

    public final Map<String, String> b(LoadingState state, long elapsedTime) {
        String questionId;
        Pair<String, String> deviceMemoryInfo = DeviceUtil.INSTANCE.getDeviceMemoryInfo(KtxKt.getAppContext());
        Pair pair = TuplesKt.to("hashCode", String.valueOf(state.getWebViewHashCode()));
        Pair pair2 = TuplesKt.to("url", state.getUrl());
        Pair pair3 = TuplesKt.to("elapsedTime", elapsedTime + "ms");
        Pair pair4 = TuplesKt.to("androidVersion", state.getDeviceInfo().getAndroidVersion());
        Pair pair5 = TuplesKt.to("sdkInt", String.valueOf(state.getDeviceInfo().getSdkInt()));
        Pair pair6 = TuplesKt.to("manufacturer", state.getDeviceInfo().getManufacturer());
        Pair pair7 = TuplesKt.to("model", state.getDeviceInfo().getModel());
        Pair pair8 = TuplesKt.to("webViewVersion", state.getDeviceInfo().getWebViewVersion());
        Pair pair9 = TuplesKt.to("isDebug", String.valueOf(state.getDeviceInfo().isDebug()));
        Pair pair10 = TuplesKt.to("isSingleWeb", String.valueOf(state.getDeviceInfo().isSingleWeb()));
        Pair pair11 = TuplesKt.to("resourceCount", String.valueOf(state.getResourceCount()));
        Pair pair12 = TuplesKt.to("startTime", String.valueOf(state.getStartTime()));
        QuestionScan questionScan = App.INSTANCE.getAppResolveDetailViewModelV2().getQuestionScan();
        if (questionScan == null || (questionId = questionScan.getQuestionId()) == null) {
            questionId = "";
        }
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())), TuplesKt.to("totalMemory", deviceMemoryInfo.getFirst()), TuplesKt.to("availMemory", deviceMemoryInfo.getSecond())});
    }

    public final String c(WebView webView) {
        List groupValues;
        String str;
        try {
            String userAgentString = webView.getSettings().getUserAgentString();
            Regex regex = new Regex("Chrome/([\\d.]+)");
            Intrinsics.checkNotNull(userAgentString);
            MatchResult matchResultFind$default = Regex.find$default(regex, userAgentString, 0, 2, (Object) null);
            return (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) groupValues.get(1)) == null) ? "unknown" : str;
        } catch (Exception e) {
            return "error: " + e.getMessage();
        }
    }

    public final void e(int hashCode, long startTime, DeviceInfo deviceInfo) {
        LoadingState loadingState = loadingStatesByUrl.get(Integer.valueOf(hashCode));
        if (loadingState == null || loadingState.getHasFinished()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - startTime;
        LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "⚠️ PAGE LOAD TIMEOUT, elapsed: " + jCurrentTimeMillis + "ms");
        f(loadingState, jCurrentTimeMillis);
    }

    public final void f(LoadingState state, long elapsedTime) {
        try {
            Map<String, String> mapB = b(state, elapsedTime);
            FirebaseLogger.INSTANCE.logEvent("texview_page_load_timeout", mapB);
            if (AppConstantInfo.INSTANCE.isDebug()) {
                LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "Reporting timeout to Firebase: " + mapB);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "Failed to report timeout: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void onLoadResource(@NotNull WebView webView, @NotNull String resourceUrl) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        int iHashCode = webView.hashCode();
        LoadingState loadingState = loadingStatesByUrl.get(Integer.valueOf(iHashCode));
        if (loadingState != null) {
            loadingState.j(loadingState.getResourceCount() + 1);
            if (loadingState.getDeviceInfo().isDebug()) {
                loadingState.c().add(resourceUrl);
                LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "onLoadResource - hashCode: " + iHashCode + ", resource: " + resourceUrl);
            }
        }
    }

    public final void onPageFinished(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            int iHashCode = webView.hashCode();
            ConcurrentHashMap<Integer, LoadingState> concurrentHashMap = loadingStatesByUrl;
            LoadingState loadingState = concurrentHashMap.get(Integer.valueOf(iHashCode));
            if (loadingState == null) {
                LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "onPageFinished - hashCode: " + iHashCode + ", url: " + url + " (no monitoring state, may be secondary WebView)");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - loadingState.getStartTime();
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("TeXViewMonitor", "onPageFinished - hashCode: " + iHashCode + ", url: " + url + ", loadTime: " + jCurrentTimeMillis + "ms, resourceCount: " + loadingState.getResourceCount());
            Runnable timeoutRunnable = loadingState.getTimeoutRunnable();
            if (timeoutRunnable != null) {
                mainHandler.removeCallbacks(timeoutRunnable);
            }
            loadingState.i(true);
            if (loadingState.getDeviceInfo().isDebug()) {
                logUtils.debugInfo("TeXViewMonitor", "Page loaded successfully in " + jCurrentTimeMillis + "ms, resources: " + CollectionsKt.take(loadingState.c(), 10));
            }
            concurrentHashMap.remove(Integer.valueOf(iHashCode));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onPageStarted(@NotNull WebView webView, @NotNull String url, boolean isSingleWeb) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            final int iHashCode = webView.hashCode();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap<Integer, LoadingState> concurrentHashMap = loadingStatesByUrl;
            if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
                LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "onPageStarted - hashCode: " + iHashCode + " already monitored, skip");
                return;
            }
            String str = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(str, "RELEASE");
            int i = Build.VERSION.SDK_INT;
            String str2 = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(str2, "MANUFACTURER");
            String str3 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str3, "MODEL");
            final DeviceInfo deviceInfo = new DeviceInfo(str, i, str2, str3, c(webView), AppConstantInfo.INSTANCE.isDebug(), isSingleWeb);
            LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "onPageStarted - hashCode: " + iHashCode + ", url: " + url + ", time: " + jCurrentTimeMillis + " (MONITORING)");
            Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.app.util.r0
                @Override // java.lang.Runnable
                public final void run() {
                    TeXViewMonitor.d(iHashCode, jCurrentTimeMillis, deviceInfo);
                }
            };
            concurrentHashMap.put(Integer.valueOf(iHashCode), new LoadingState(iHashCode, url, jCurrentTimeMillis, deviceInfo, new WeakReference(webView), runnable, false, 0, null, 448, null));
            mainHandler.postDelayed(runnable, 5000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onWebViewDestroy(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        try {
            int iHashCode = webView.hashCode();
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("TeXViewMonitor", "onWebViewDestroy - hashCode: " + iHashCode);
            ConcurrentHashMap<Integer, LoadingState> concurrentHashMap = loadingStatesByUrl;
            LoadingState loadingState = concurrentHashMap.get(Integer.valueOf(iHashCode));
            if (loadingState == null || loadingState.getWebViewHashCode() != iHashCode) {
                return;
            }
            Runnable timeoutRunnable = loadingState.getTimeoutRunnable();
            if (timeoutRunnable != null) {
                mainHandler.removeCallbacks(timeoutRunnable);
            }
            if (!loadingState.getHasFinished()) {
                logUtils.debugInfo("TeXViewMonitor", "WebView destroyed before page finished - hashCode: " + iHashCode);
            }
            concurrentHashMap.remove(Integer.valueOf(iHashCode));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void resetLoadUrls() {
        loadingStatesByUrl.clear();
        LogUtils.INSTANCE.debugInfo("TeXViewMonitor", "Reported URLs cleared");
    }

    /* JADX INFO: compiled from: TeXViewMonitor.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b(\b\u0082\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b%\u0010*\u001a\u0004\b+\u0010,R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u00102\u001a\u0004\b \u00103\"\u0004\b4\u00105R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b'\u0010\u0019\"\u0004\b6\u00107R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0006¢\u0006\f\n\u0004\b4\u00108\u001a\u0004\b#\u00109¨\u0006:"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$LoadingState;", "", "", "webViewHashCode", "", "url", "", "startTime", "Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;", "deviceInfo", "Ljava/lang/ref/WeakReference;", "Landroid/webkit/WebView;", "webViewRef", "Ljava/lang/Runnable;", "timeoutRunnable", "", "hasFinished", "resourceCount", "", "loadedResources", "<init>", "(ILjava/lang/String;JLcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;Ljava/lang/ref/WeakReference;Ljava/lang/Runnable;ZILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "g", "c", "J", "e", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;", "()Lcom/mathsolvenow/panda/app/util/TeXViewMonitor$DeviceInfo;", "Ljava/lang/ref/WeakReference;", "getWebViewRef", "()Ljava/lang/ref/WeakReference;", "f", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "setTimeoutRunnable", "(Ljava/lang/Runnable;)V", "Z", "()Z", "i", "(Z)V", "j", "(I)V", "Ljava/util/List;", "()Ljava/util/List;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoadingState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int webViewHashCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long startTime;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DeviceInfo deviceInfo;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final WeakReference<WebView> webViewRef;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public Runnable timeoutRunnable;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public boolean hasFinished;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public int resourceCount;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> loadedResources;

        public LoadingState(int i, @NotNull String str, long j, @NotNull DeviceInfo deviceInfo, @NotNull WeakReference<WebView> weakReference, @Nullable Runnable runnable, boolean z, int i2, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            Intrinsics.checkNotNullParameter(weakReference, "webViewRef");
            Intrinsics.checkNotNullParameter(list, "loadedResources");
            this.webViewHashCode = i;
            this.url = str;
            this.startTime = j;
            this.deviceInfo = deviceInfo;
            this.webViewRef = weakReference;
            this.timeoutRunnable = runnable;
            this.hasFinished = z;
            this.resourceCount = i2;
            this.loadedResources = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeviceInfo getDeviceInfo() {
            return this.deviceInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getHasFinished() {
            return this.hasFinished;
        }

        @NotNull
        public final List<String> c() {
            return this.loadedResources;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getResourceCount() {
            return this.resourceCount;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadingState)) {
                return false;
            }
            LoadingState loadingState = (LoadingState) other;
            return this.webViewHashCode == loadingState.webViewHashCode && Intrinsics.areEqual(this.url, loadingState.url) && this.startTime == loadingState.startTime && Intrinsics.areEqual(this.deviceInfo, loadingState.deviceInfo) && Intrinsics.areEqual(this.webViewRef, loadingState.webViewRef) && Intrinsics.areEqual(this.timeoutRunnable, loadingState.timeoutRunnable) && this.hasFinished == loadingState.hasFinished && this.resourceCount == loadingState.resourceCount && Intrinsics.areEqual(this.loadedResources, loadingState.loadedResources);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Runnable getTimeoutRunnable() {
            return this.timeoutRunnable;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getWebViewHashCode() {
            return this.webViewHashCode;
        }

        public int hashCode() {
            int iHashCode = ((((((((Integer.hashCode(this.webViewHashCode) * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.startTime)) * 31) + this.deviceInfo.hashCode()) * 31) + this.webViewRef.hashCode()) * 31;
            Runnable runnable = this.timeoutRunnable;
            return ((((((iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31) + Boolean.hashCode(this.hasFinished)) * 31) + Integer.hashCode(this.resourceCount)) * 31) + this.loadedResources.hashCode();
        }

        public final void i(boolean z) {
            this.hasFinished = z;
        }

        public final void j(int i) {
            this.resourceCount = i;
        }

        @NotNull
        public String toString() {
            return "LoadingState(webViewHashCode=" + this.webViewHashCode + ", url=" + this.url + ", startTime=" + this.startTime + ", deviceInfo=" + this.deviceInfo + ", webViewRef=" + this.webViewRef + ", timeoutRunnable=" + this.timeoutRunnable + ", hasFinished=" + this.hasFinished + ", resourceCount=" + this.resourceCount + ", loadedResources=" + this.loadedResources + ")";
        }

        public /* synthetic */ LoadingState(int i, String str, long j, DeviceInfo deviceInfo, WeakReference weakReference, Runnable runnable, boolean z, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, j, deviceInfo, weakReference, (i3 & 32) != 0 ? null : runnable, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? new ArrayList() : list);
        }
    }
}
