package com.mathsolvenow.panda.ui.studyset;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.util.Base64;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.core.text.HtmlCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.network.DoHDnsProvider;
import com.mathsolvenow.panda.ui.vip.VipBuySheet;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mathsolvenow.web.engine.WebEngineClient;
import com.mathsolvenow.web.engine.WebEngineDownloadListener;
import com.mathsolvenow.web.engine.WebEngineSettings;
import com.mathsolvenow.web.page.WebPageContainer;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mathsolvenow.web.page.WebPagePurpose;
import com.mathsolvenow.web.page.WebPageState;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetPrinter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000f\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010,\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103RT\u00109\u001aB\u0012\f\u0012\n 7*\u0004\u0018\u00010606\u0012\f\u0012\n 7*\u0004\u0018\u00010\f0\f 7* \u0012\f\u0012\n 7*\u0004\u0018\u00010606\u0012\f\u0012\n 7*\u0004\u0018\u00010\f0\f\u0018\u000105058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetPrinter;", "", "Landroidx/activity/ComponentActivity;", "activity", "<init>", "(Landroidx/activity/ComponentActivity;)V", "", "html", CampaignEx.JSON_KEY_TITLE, "Landroid/webkit/WebView;", "current", "Lkotlin/Function1;", "", "", "completed", "print", "(Ljava/lang/String;Ljava/lang/String;Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "bytes", "o", "([B)V", "Landroid/print/PrintManager;", "manager", "i", "(Ljava/lang/String;Ljava/lang/String;Landroid/print/PrintManager;Lkotlin/jvm/functions/Function1;)V", "stage", "", "code", "m", "(Ljava/lang/String;I)V", "a", "Landroidx/activity/ComponentActivity;", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "mainHandler", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "c", "Ljava/lang/Runnable;", "loadTimeout", "Lcom/mathsolvenow/web/page/WebPageContainer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/web/page/WebPageContainer;", VipBuySheet.DOCUMENT_KEY, "Lkotlinx/coroutines/Job;", "e", "Lkotlinx/coroutines/Job;", "preparing", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Lokhttp3/Call;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "calls", "Lokhttp3/OkHttpClient;", "g", "Lokhttp3/OkHttpClient;", "client", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetPrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetPrinter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPrinter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1#2:209\n375#3:210\n375#3:211\n1869#4,2:212\n*S KotlinDebug\n*F\n+ 1 StudySetPrinter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPrinter\n*L\n65#1:210\n94#1:211\n206#1:212,2\n*E\n"})
public final class StudySetPrinter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ComponentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Runnable loadTimeout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public WebPageContainer document;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Job preparing;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ConcurrentHashMap.KeySetView<Call, Boolean> calls;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient client;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetPrinter$print$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetPrinter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetPrinter$print$2", f = "StudySetPrinter.kt", i = {0}, l = {48}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $completed;
        final /* synthetic */ String $html;
        final /* synthetic */ PrintManager $manager;
        final /* synthetic */ String $title;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Boolean, Unit> function1, String str, PrintManager printManager, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$completed = function1;
            this.$title = str;
            this.$manager = printManager;
            this.$html = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = StudySetPrinter.this.new AnonymousClass2(this.$completed, this.$title, this.$manager, this.$html, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    CoroutineDispatcher io = Dispatchers.getIO();
                    StudySetPrinter$print$2$ready$1 studySetPrinter$print$2$ready$1 = new StudySetPrinter$print$2$ready$1(StudySetPrinter.this, this.$html, null);
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(io, studySetPrinter$print$2$ready$1, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                    obj = objWithContext;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                String str = (String) obj;
                CoroutineScopeKt.ensureActive(coroutineScope);
                if (!StudySetPrinter.this.activity.isFinishing() && !StudySetPrinter.this.activity.isDestroyed()) {
                    StudySetPrinter.this.i(str, this.$title, this.$manager, this.$completed);
                    return Unit.INSTANCE;
                }
                this.$completed.invoke(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                StudySetPrinter.n(StudySetPrinter.this, "prepare_failed", 0, 2, null);
                this.$completed.invoke(Boxing.boxBoolean(false));
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StudySetPrinter(@NotNull ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        this.activity = componentActivity;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.calls = ConcurrentHashMap.newKeySet();
        OkHttpClient.Builder builderCallTimeout = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).callTimeout(15L, TimeUnit.SECONDS);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderCallTimeout.dns(dns);
        }
        this.client = builderCallTimeout.build();
    }

    public static final CharSequence g(Regex regex, final Map map, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "tag");
        return regex.replace(matchResult.getValue(), new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.b2
            public final Object invoke(Object obj) {
                return StudySetPrinter.h(map, (MatchResult) obj);
            }
        });
    }

    public static final CharSequence h(Map map, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "match");
        String str = (String) map.get(matchResult.getGroupValues().get(2));
        if (str != null) {
            String str2 = "src=\"" + str + "\"";
            if (str2 != null) {
                return str2;
            }
        }
        return matchResult.getValue();
    }

    public static final WebPageExtension j(final StudySetPrinter$showDocument$listener$1 studySetPrinter$showDocument$listener$1, final StudySetPrinter studySetPrinter, WebEngine webEngine) {
        Intrinsics.checkNotNullParameter(webEngine, "it");
        return new WebPageExtension(studySetPrinter$showDocument$listener$1, studySetPrinter) { // from class: com.mathsolvenow.panda.ui.studyset.StudySetPrinter$showDocument$host$1$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final StudySetPrinter$showDocument$listener$1 client;
            public final /* synthetic */ StudySetPrinter b;

            {
                this.b = studySetPrinter;
                this.client = studySetPrinter$showDocument$listener$1;
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            /* JADX INFO: renamed from: getChromeClient */
            public WebEngineChromeClient getChrome() {
                return WebPageExtension.DefaultImpls.getChromeClient(this);
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public WebEngineDownloadListener getDownloadListener() {
                return WebPageExtension.DefaultImpls.getDownloadListener(this);
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public void injectDocumentScript(String str) {
                WebPageExtension.DefaultImpls.injectDocumentScript(this, str);
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public boolean mount(Function0<Unit> ready) {
                Intrinsics.checkNotNullParameter(ready, "ready");
                WebPageContainer webPageContainer = this.b.document;
                if (webPageContainer != null) {
                    WebPageContainer.load$default(webPageContainer, StudySetPrintPolicy.DOCUMENT_URL, null, 2, null);
                }
                ready.invoke();
                return true;
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public void onBrowserNavigation(String str) {
                WebPageExtension.DefaultImpls.onBrowserNavigation(this, str);
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public void onDocumentChanged() {
                WebPageExtension.DefaultImpls.onDocumentChanged(this);
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public StudySetPrinter$showDocument$listener$1 getClient() {
                return this.client;
            }

            @Override // com.mathsolvenow.web.page.WebPageExtension
            public void close() {
            }
        };
    }

    public static final Unit k(Ref.BooleanRef booleanRef, StudySetPrinter studySetPrinter, Function1 function1, WebPageState webPageState) {
        Intrinsics.checkNotNullParameter(webPageState, "state");
        if (webPageState == WebPageState.FAILED) {
            boolean z = booleanRef.element;
            booleanRef.element = true;
            n(studySetPrinter, "container_failed", 0, 2, null);
            studySetPrinter.close();
            if (!z) {
                function1.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void l(Ref.BooleanRef booleanRef, StudySetPrinter studySetPrinter, Function1 function1) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        n(studySetPrinter, "load_timeout", 0, 2, null);
        studySetPrinter.close();
        function1.invoke(Boolean.FALSE);
    }

    public static /* synthetic */ void n(StudySetPrinter studySetPrinter, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        studySetPrinter.m(str, i);
    }

    public final void close() {
        Runnable runnable = this.loadTimeout;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.loadTimeout = null;
        Job job = this.preparing;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ConcurrentHashMap.KeySetView<Call, Boolean> keySetView = this.calls;
        Intrinsics.checkNotNullExpressionValue(keySetView, "calls");
        Iterator<T> it = keySetView.iterator();
        while (it.hasNext()) {
            ((Call) it.next()).cancel();
        }
        this.calls.clear();
        WebPageContainer webPageContainer = this.document;
        if (webPageContainer != null) {
            webPageContainer.dispose();
        }
        this.document = null;
    }

    public final Object f(String str, Continuation<? super String> continuation) {
        int i;
        String str2;
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        Regex regex = new Regex("<img\\b[^>]*>", regexOption);
        final Regex regex2 = new Regex("\\bsrc\\s*=\\s*([\"'])(.*?)\\1", regexOption);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = false;
        int i2 = 2;
        String str3 = null;
        Iterator it = Regex.findAll$default(regex, str, 0, 2, (Object) null).iterator();
        int i3 = 0;
        int length = 0;
        while (it.hasNext()) {
            MatchResult matchResult = (MatchResult) it.next();
            JobKt.ensureActive(continuation.getContext());
            MatchResult matchResultFind$default = Regex.find$default(regex2, matchResult.getValue(), z ? 1 : 0, i2, str3);
            if (matchResultFind$default != null) {
                String str4 = (String) matchResultFind$default.getGroupValues().get(i2);
                i3++;
                if (i3 > 32) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!StringsKt.startsWith$default(str4, "data:image/", z, i2, str3)) {
                    if (!linkedHashMap.containsKey(str4)) {
                        if (linkedHashMap.size() >= 32) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        String string = HtmlCompat.fromHtml(str4, z ? 1 : 0).toString();
                        StudySetPrintPolicy studySetPrintPolicy = StudySetPrintPolicy.INSTANCE;
                        if (!studySetPrintPolicy.remoteImage(string)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        Call callNewCall = this.client.newCall(new Request.Builder().url(string).build());
                        this.calls.add(callNewCall);
                        try {
                            Response responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
                            try {
                                if (!responseExecute.isSuccessful()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                ResponseBody responseBodyBody = responseExecute.body();
                                if (responseBodyBody == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                Iterator it2 = it;
                                String strHeader$default = Response.header$default(responseExecute, "Content-Type", str3, i2, str3);
                                if (strHeader$default == null) {
                                    strHeader$default = "";
                                }
                                String lowerCase = StringsKt.substringBefore$default(strHeader$default, ';', str3, i2, str3).toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (!studySetPrintPolicy.getImageTypes().contains(lowerCase)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (responseBodyBody.contentLength() > 5242880) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                InputStream inputStreamByteStream = responseBodyBody.byteStream();
                                try {
                                    byte[] bArr = new byte[32768];
                                    while (true) {
                                        JobKt.ensureActive(continuation.getContext());
                                        int i4 = inputStreamByteStream.read(bArr);
                                        if (i4 < 0) {
                                            Unit unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(inputStreamByteStream, (Throwable) null);
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            Intrinsics.checkNotNull(byteArray);
                                            o(byteArray);
                                            i = 2;
                                            linkedHashMap.put(str4, "data:" + lowerCase + ";base64," + Base64.encodeToString(byteArray, 2));
                                            str2 = null;
                                            CloseableKt.closeFinally(responseExecute, (Throwable) null);
                                            this.calls.remove(callNewCall);
                                            z = false;
                                            it = it2;
                                            i3 = i3;
                                            break;
                                        }
                                        length += i4;
                                        if (byteArrayOutputStream.size() + i4 > 5242880 || length > 20971520) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i4);
                                        try {
                                            throw th;
                                        } catch (Throwable th) {
                                            CloseableKt.closeFinally(responseExecute, th);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(inputStreamByteStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            this.calls.remove(callNewCall);
                            throw th5;
                        }
                        this.calls.remove(callNewCall);
                        throw th5;
                    }
                    String str5 = str3;
                    i = i2;
                    str2 = str5;
                    int i5 = i;
                    str3 = str2;
                    i2 = i5;
                } else {
                    if (!new Regex("data:image/(png|jpeg|webp|gif);base64,[A-Za-z0-9+/=\\r\\n]+").matches(str4)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (str4.length() > 6990634) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byte[] bArrDecode = Base64.decode(StringsKt.substringAfter$default(str4, ',', str3, i2, str3), z ? 1 : 0);
                    length += bArrDecode.length;
                    if (bArrDecode.length > 5242880 || length > 20971520) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    Intrinsics.checkNotNull(bArrDecode);
                    o(bArrDecode);
                }
            }
        }
        return regex.replace(str, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.x1
            public final Object invoke(Object obj) {
                return StudySetPrinter.g(regex2, linkedHashMap, (MatchResult) obj);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [com.mathsolvenow.panda.ui.studyset.StudySetPrinter$showDocument$listener$1] */
    public final void i(final String html, final String title, final PrintManager manager, final Function1<? super Boolean, Unit> completed) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.studyset.y1
            @Override // java.lang.Runnable
            public final void run() {
                StudySetPrinter.l(booleanRef, this, completed);
            }
        };
        this.loadTimeout = runnable;
        this.mainHandler.postDelayed(runnable, MBInterstitialActivity.WEB_LOAD_TIME);
        n(this, "load", 0, 2, null);
        final ?? r12 = new WebEngineClient() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetPrinter$showDocument$listener$1
            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void doUpdateVisitedHistory(WebEngine webEngine, String str, boolean z) {
                WebEngineClient.DefaultImpls.doUpdateVisitedHistory(this, webEngine, str, z);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onMainFrameError(WebEngine webEngine, int i, boolean z) {
                WebEngineClient.DefaultImpls.onMainFrameError(this, webEngine, i, z);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageCommitVisible(WebEngine webEngine, String str) {
                WebEngineClient.DefaultImpls.onPageCommitVisible(this, webEngine, str);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageFinished(WebEngine view, String url) {
                Object obj;
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                if (booleanRef.element) {
                    return;
                }
                WebPageContainer webPageContainer = this.a.document;
                if ((webPageContainer != null ? webPageContainer.getEngine() : null) != view || this.a.activity.isFinishing()) {
                    return;
                }
                booleanRef.element = true;
                this.a.mainHandler.removeCallbacks(runnable);
                this.a.loadTimeout = null;
                StudySetPrinter.n(this.a, "loaded", 0, 2, null);
                if (atomicBoolean.get()) {
                    this.a.close();
                    completed.invoke(Boolean.FALSE);
                    return;
                }
                WebView androidWebView = view.getAndroidWebView();
                if (androidWebView == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                final PrintDocumentAdapter printDocumentAdapterCreatePrintDocumentAdapter = androidWebView.createPrintDocumentAdapter(title);
                Intrinsics.checkNotNullExpressionValue(printDocumentAdapterCreatePrintDocumentAdapter, "createPrintDocumentAdapter(...)");
                final StudySetPrinter studySetPrinter = this.a;
                PrintDocumentAdapter printDocumentAdapter = new PrintDocumentAdapter() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetPrinter$showDocument$listener$1$onPageFinished$adapter$1
                    @Override // android.print.PrintDocumentAdapter
                    public void onFinish() {
                        printDocumentAdapterCreatePrintDocumentAdapter.onFinish();
                        studySetPrinter.close();
                    }

                    @Override // android.print.PrintDocumentAdapter
                    public void onLayout(PrintAttributes old, PrintAttributes printAttributes, CancellationSignal signal, PrintDocumentAdapter.LayoutResultCallback callback, Bundle extras) {
                        Intrinsics.checkNotNullParameter(signal, "signal");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        printDocumentAdapterCreatePrintDocumentAdapter.onLayout(old, printAttributes, signal, callback, extras);
                    }

                    @Override // android.print.PrintDocumentAdapter
                    public void onStart() {
                        printDocumentAdapterCreatePrintDocumentAdapter.onStart();
                    }

                    @Override // android.print.PrintDocumentAdapter
                    public void onWrite(PageRange[] pages, ParcelFileDescriptor destination, CancellationSignal signal, PrintDocumentAdapter.WriteResultCallback callback) {
                        Intrinsics.checkNotNullParameter(pages, "pages");
                        Intrinsics.checkNotNullParameter(destination, "destination");
                        Intrinsics.checkNotNullParameter(signal, "signal");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        printDocumentAdapterCreatePrintDocumentAdapter.onWrite(pages, destination, signal, callback);
                    }
                };
                PrintManager printManager = manager;
                String str = title;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(printManager.print(str, printDocumentAdapter, new PrintAttributes.Builder().build()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                boolean z = Result.isSuccess-impl(obj);
                if (!z) {
                    this.a.close();
                }
                StudySetPrinter.n(this.a, z ? "preview_started" : "preview_failed", 0, 2, null);
                completed.invoke(Boolean.valueOf(z));
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageStarted(WebEngine webEngine, String str, Bitmap bitmap) {
                WebEngineClient.DefaultImpls.onPageStarted(this, webEngine, str, bitmap);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onReceivedError(WebEngine view, WebResourceRequest request, int errorCode, CharSequence description) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(description, "description");
                this.a.m("load_error", errorCode);
                atomicBoolean.set(true);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public WebResourceResponse shouldInterceptRequest(WebEngine view, WebResourceRequest request) {
                String str;
                Object obj;
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                String string = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                StudySetPrintPolicy studySetPrintPolicy = StudySetPrintPolicy.INSTANCE;
                String method = request.getMethod();
                Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
                if (studySetPrintPolicy.localDocument(method, request.isForMainFrame(), string)) {
                    StudySetPrinter.n(this.a, "local_document", 0, 2, null);
                    byte[] bytes = html.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    return new WebResourceResponse("text/html", C.UTF8_NAME, new ByteArrayInputStream(bytes));
                }
                if (Intrinsics.areEqual(request.getMethod(), "GET") && !request.isForMainFrame() && studySetPrintPolicy.inlineRaster(string)) {
                    StudySetPrinter.n(this.a, "inline_image", 0, 2, null);
                    return null;
                }
                if (Intrinsics.areEqual(request.getMethod(), "GET") && !request.isForMainFrame() && studySetPrintPolicy.optionalIcon(string)) {
                    StudySetPrinter.n(this.a, "optional_icon", 0, 2, null);
                    return new WebResourceResponse("image/x-icon", null, new ByteArrayInputStream(new byte[0]));
                }
                String strFontAsset = studySetPrintPolicy.fontAsset(string);
                if (Intrinsics.areEqual(request.getMethod(), "GET") && strFontAsset != null) {
                    StudySetPrinter studySetPrinter = this.a;
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(new WebResourceResponse(StringsKt.endsWith$default(strFontAsset, ".woff2", false, 2, (Object) null) ? "font/woff2" : "font/ttf", null, studySetPrinter.activity.getAssets().open(strFontAsset)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
                    if (webResourceResponse != null) {
                        return webResourceResponse;
                    }
                }
                StudySetPrinter studySetPrinter2 = this.a;
                if (strFontAsset != null) {
                    str = "font_missing";
                } else if (request.isForMainFrame()) {
                    str = "denied_main";
                } else if (Intrinsics.areEqual(request.getUrl().getScheme(), DataSchemeDataSource.SCHEME_DATA)) {
                    str = "denied_data";
                } else if (Intrinsics.areEqual(request.getUrl().getHost(), "appassets.androidplatform.net")) {
                    str = "denied_asset";
                } else {
                    str = Intrinsics.areEqual(request.getUrl().getScheme(), "https") ? "denied_https" : "denied_other";
                }
                StudySetPrinter.n(studySetPrinter2, str, 0, 2, null);
                atomicBoolean.set(true);
                Map mapEmptyMap = MapsKt.emptyMap();
                byte[] bytes2 = "".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                return new WebResourceResponse("text/plain", C.UTF8_NAME, 403, "Forbidden", mapEmptyMap, new ByteArrayInputStream(bytes2));
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public boolean shouldOverrideUrlLoading(WebEngine view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }
        };
        ComponentActivity componentActivity = this.activity;
        WebPageContainer webPageContainer = new WebPageContainer(componentActivity, componentActivity, new WebEngineSettings(false, false, false, false, 0, true, null, 89, null), WebPagePurpose.PRINT, null, null, null, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.z1
            public final Object invoke(Object obj) {
                return StudySetPrinter.j(r12, this, (WebEngine) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.a2
            public final Object invoke(Object obj) {
                return StudySetPrinter.k(booleanRef, this, completed, (WebPageState) obj);
            }
        }, 112, null);
        this.document = webPageContainer;
        webPageContainer.start();
    }

    public final void m(String stage, int code) {
        LogUtils.INSTANCE.debugInfo("StudySetPrint", "stage=" + stage + " code=" + code);
    }

    public final void o(byte[] bytes) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        int i2 = options.outWidth;
        if (i2 <= 0 || (i = options.outHeight) <= 0 || ((long) i2) * ((long) i) > 16000000) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void print(@Nullable String html, @NotNull String title, @NotNull WebView current, @NotNull Function1<? super Boolean, Unit> completed) {
        Job job;
        Object obj;
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(completed, "completed");
        if (this.document != null || ((job = this.preparing) != null && job.isActive())) {
            n(this, "busy", 0, 2, null);
            completed.invoke(Boolean.FALSE);
            return;
        }
        Object systemService = this.activity.getSystemService("print");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.print.PrintManager");
        PrintManager printManager = (PrintManager) systemService;
        if (html != null) {
            n(this, "prepare", 0, 2, null);
            this.preparing = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.activity), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(completed, title, printManager, html, null), 3, (Object) null);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(printManager.print(title, current.createPrintDocumentAdapter(title), new PrintAttributes.Builder().build()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        completed.invoke(Boolean.valueOf(Result.isSuccess-impl(obj)));
    }
}
