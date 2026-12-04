package com.mathsolvenow.panda.app.web;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.webkit.WebViewFeature;
import com.google.firebase.auth.FirebaseAuth;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mathsolvenow.web.engine.WebEngineSettings;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import com.mathsolvenow.web.page.WebPageContainer;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mathsolvenow.web.page.WebPageState;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PackagedH5Page.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001BÇ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000b\u0012&\b\u0002\u0010\u001c\u001a \b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018\u0012*\b\u0002\u0010\u001f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\b\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\b\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\b\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J=\u0010*\u001a\u00020\t2 \u0010(\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u001e0\u000b0\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\b¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001e¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u000f¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\t¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u001e¢\u0006\u0004\b8\u00101J\r\u00109\u001a\u00020\u001e¢\u0006\u0004\b9\u00101J\r\u0010:\u001a\u00020\u001e¢\u0006\u0004\b:\u00101J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u001eH\u0002¢\u0006\u0004\b?\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010GR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010GR2\u0010\u001c\u001a \b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR6\u0010\u001f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010ER\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010ER\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010ER\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010ER\u0016\u0010%\u001a\u0004\u0018\u00010$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR0\u0010(\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u001e0\u000b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010JR\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010ER\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010NR\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0011\u0010o\u001a\u00020l8F¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0013\u0010<\u001a\u0004\u0018\u00010;8F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0011\u0010u\u001a\u00020r8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0011\u0010x\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0011\u0010z\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\by\u0010w¨\u0006{"}, d2 = {"Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", "", "Landroid/content/Context;", "context", "", "uid", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lkotlin/Function0;", "", "current", "Lkotlin/Function1;", "trustedPage", "allowedAsset", "scene", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "headers", "cacheMode", "mediaRequiresGesture", "Landroid/webkit/WebResourceRequest;", "Landroid/webkit/WebResourceResponse;", "localResource", "Lkotlin/Function2;", "Lokhttp3/Request;", "Lkotlin/coroutines/Continuation;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "httpBefore", "Lkotlin/Function3;", "", "httpAfter", "onLoaded", "onError", "onInvalid", "onDocumentInvalidated", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "chromeClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/mathsolvenow/web/engine/WebEngineChromeClient;)V", "listeners", "onReady", "initialize", "(Ljava/util/Map;Lkotlin/jvm/functions/Function0;)Z", "url", "bootstrap", "load", "(Ljava/lang/String;Ljava/lang/String;)V", "beginLoad", "()V", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(I)V", "visible", "setVisible", "(Z)V", "retry", VisualAnnotationAnalytics.RESULT_FAIL, "dispose", "Lcom/mathsolvenow/web/engine/WebEngine;", "engine", CampaignEx.JSON_KEY_AD_R, "(Lcom/mathsolvenow/web/engine/WebEngine;)Z", "o", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/lifecycle/LifecycleOwner;", "c", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "e", "f", "Ljava/util/Map;", "g", "I", "h", "Z", "i", "j", "Lkotlin/jvm/functions/Function2;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function3;", "l", "m", "n", TtmlNode.TAG_P, "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", CampaignEx.JSON_KEY_AD_Q, "Lcom/mathsolvenow/panda/app/web/PackagedProtocol;", "s", "Lcom/mathsolvenow/panda/app/web/PackagedProtocol;", "protocol", "t", "disposed", "Lkotlinx/coroutines/Job;", "u", "Lkotlinx/coroutines/Job;", "accountJob", "Lcom/google/firebase/auth/FirebaseAuth$AuthStateListener;", "v", "Lcom/google/firebase/auth/FirebaseAuth$AuthStateListener;", "authListener", "Lcom/mathsolvenow/web/page/WebPageContainer;", "w", "Lcom/mathsolvenow/web/page/WebPageContainer;", "container", "Landroid/widget/FrameLayout;", "getView", "()Landroid/widget/FrameLayout;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getEngine", "()Lcom/mathsolvenow/web/engine/WebEngine;", "", "getDocumentGeneration", "()J", "documentGeneration", "getLoaded", "()Z", "loaded", "getFailed", "failed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPackagedH5Page.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagedH5Page.kt\ncom/mathsolvenow/panda/app/web/PackagedH5Page\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
public final class PackagedH5Page {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> current;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Boolean> trustedPage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Boolean> allowedAsset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> headers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int cacheMode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean mediaRequiresGesture;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<WebResourceRequest, WebResourceResponse> localResource;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function2<Request, Continuation<? super BusinessHttpResponse>, Object> httpBefore;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> httpAfter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onLoaded;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onError;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onInvalid;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDocumentInvalidated;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public final WebEngineChromeClient chromeClient;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Map<String, ? extends Function1<? super String, Unit>> listeners;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onReady;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public PackagedProtocol protocol;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Job accountJob;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final FirebaseAuth.AuthStateListener authListener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final WebPageContainer container;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.PackagedH5Page$2, reason: invalid class name */
    /* JADX INFO: compiled from: PackagedH5Page.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lokhttp3/Request;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedH5Page$2", f = "PackagedH5Page.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Request, Continuation, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, Continuation continuation) {
            return create(request, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.PackagedH5Page$3, reason: invalid class name */
    /* JADX INFO: compiled from: PackagedH5Page.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lokhttp3/Request;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedH5Page$3", f = "PackagedH5Page.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.PackagedH5Page$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: PackagedH5Page.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedH5Page$initialize$1", f = "PackagedH5Page.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagedH5Page.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
                final PackagedH5Page packagedH5Page = PackagedH5Page.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.app.web.PackagedH5Page.initialize.1.1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) {
                        if (!((Boolean) packagedH5Page.current.invoke()).booleanValue()) {
                            packagedH5Page.o();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (userEventFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackagedH5Page(@NotNull Context context, @NotNull String str, @NotNull LifecycleOwner lifecycleOwner, @NotNull Function0<Boolean> function0, @NotNull Function1<? super String, Boolean> function1, @NotNull Function1<? super String, Boolean> function2, @NotNull String str2, @Nullable Integer num, @NotNull Map<String, String> map, int i, boolean z, @NotNull Function1<? super WebResourceRequest, ? extends WebResourceResponse> function3, @NotNull Function2<? super Request, ? super Continuation<? super BusinessHttpResponse>, ? extends Object> function4, @NotNull Function3<? super Request, ? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function5, @NotNull Function0<Unit> function6, @NotNull Function0<Unit> function7, @NotNull Function0<Unit> function8, @NotNull Function0<Unit> function9, @Nullable WebEngineChromeClient webEngineChromeClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "uid");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(function0, "current");
        Intrinsics.checkNotNullParameter(function1, "trustedPage");
        Intrinsics.checkNotNullParameter(function2, "allowedAsset");
        Intrinsics.checkNotNullParameter(str2, "scene");
        Intrinsics.checkNotNullParameter(map, "headers");
        Intrinsics.checkNotNullParameter(function3, "localResource");
        Intrinsics.checkNotNullParameter(function4, "httpBefore");
        Intrinsics.checkNotNullParameter(function5, "httpAfter");
        Intrinsics.checkNotNullParameter(function6, "onLoaded");
        Intrinsics.checkNotNullParameter(function7, "onError");
        Intrinsics.checkNotNullParameter(function8, "onInvalid");
        Intrinsics.checkNotNullParameter(function9, "onDocumentInvalidated");
        this.uid = str;
        this.owner = lifecycleOwner;
        this.current = function0;
        this.trustedPage = function1;
        this.allowedAsset = function2;
        this.headers = map;
        this.cacheMode = i;
        this.mediaRequiresGesture = z;
        this.localResource = function3;
        this.httpBefore = function4;
        this.httpAfter = function5;
        this.onLoaded = function6;
        this.onError = function7;
        this.onInvalid = function8;
        this.onDocumentInvalidated = function9;
        this.chromeClient = webEngineChromeClient;
        this.listeners = MapsKt.emptyMap();
        this.onReady = new Function0() { // from class: com.mathsolvenow.panda.app.web.i
            public final Object invoke() {
                return PackagedH5Page.q();
            }
        };
        this.authListener = new FirebaseAuth.AuthStateListener() { // from class: com.mathsolvenow.panda.app.web.j
            public final void onAuthStateChanged(FirebaseAuth firebaseAuth) {
                PackagedH5Page.i(this.a, firebaseAuth);
            }
        };
        this.container = new WebPageContainer(context, lifecycleOwner, new WebEngineSettings(AppConstantInfo.INSTANCE.isDebug(), false, false, z, i, false, num, 38, null), null, AppWebRenderHealth.INSTANCE.monitoring(str2, LocalH5Assets.INSTANCE.getORIGIN(), function1), null, new Function2() { // from class: com.mathsolvenow.panda.app.web.k
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PackagedH5Page.j(this.a, (WebEngine) obj, (Function0) obj2));
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.web.l
            public final Object invoke(Object obj) {
                return PackagedH5Page.l(this.a, (WebEngine) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.web.m
            public final Object invoke(Object obj) {
                return PackagedH5Page.n(this.a, (WebPageState) obj);
            }
        }, 40, null);
    }

    public static final void i(PackagedH5Page packagedH5Page, FirebaseAuth firebaseAuth) {
        Intrinsics.checkNotNullParameter(firebaseAuth, "it");
        if (((Boolean) packagedH5Page.current.invoke()).booleanValue()) {
            return;
        }
        packagedH5Page.o();
    }

    public static final boolean j(final PackagedH5Page packagedH5Page, WebEngine webEngine, final Function0 function0) {
        WebView androidWebView;
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        Intrinsics.checkNotNullParameter(function0, "ready");
        return ((Boolean) packagedH5Page.current.invoke()).booleanValue() && (androidWebView = webEngine.getAndroidWebView()) != null && AppWebSessions.INSTANCE.prepare(androidWebView, packagedH5Page.uid, new Function0() { // from class: com.mathsolvenow.panda.app.web.o
            public final Object invoke() {
                return PackagedH5Page.k(this.a, function0);
            }
        });
    }

    public static final Unit k(PackagedH5Page packagedH5Page, Function0 function0) {
        if (((Boolean) packagedH5Page.current.invoke()).booleanValue()) {
            function0.invoke();
        } else {
            packagedH5Page.o();
        }
        return Unit.INSTANCE;
    }

    public static final WebPageExtension l(final PackagedH5Page packagedH5Page, final WebEngine webEngine) {
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        PackagedProtocol packagedProtocol = new PackagedProtocol(webEngine, packagedH5Page.uid, packagedH5Page.owner, new Function0() { // from class: com.mathsolvenow.panda.app.web.p
            public final Object invoke() {
                return Boolean.valueOf(PackagedH5Page.m(this.a, webEngine));
            }
        }, packagedH5Page.trustedPage, packagedH5Page.allowedAsset, packagedH5Page.headers, packagedH5Page.localResource, packagedH5Page.httpBefore, packagedH5Page.httpAfter, packagedH5Page.onLoaded, packagedH5Page.onInvalid, packagedH5Page.onDocumentInvalidated);
        packagedH5Page.protocol = packagedProtocol;
        packagedProtocol.t(packagedH5Page.listeners, packagedH5Page.onReady);
        packagedProtocol.B(packagedH5Page.chromeClient);
        return packagedProtocol;
    }

    public static final boolean m(PackagedH5Page packagedH5Page, WebEngine webEngine) {
        return packagedH5Page.r(webEngine);
    }

    public static final Unit n(PackagedH5Page packagedH5Page, WebPageState webPageState) {
        Intrinsics.checkNotNullParameter(webPageState, "it");
        if (webPageState == WebPageState.FAILED) {
            packagedH5Page.onError.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit p(PackagedProtocol packagedProtocol, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "target");
        packagedProtocol.x(str2, str);
        return Unit.INSTANCE;
    }

    public static final Unit q() {
        return Unit.INSTANCE;
    }

    public final void beginLoad() {
        PackagedProtocol packagedProtocol = this.protocol;
        if (packagedProtocol != null) {
            packagedProtocol.s();
        }
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        Job job = this.accountJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        FirebaseAuth.getInstance().removeAuthStateListener(this.authListener);
        this.container.dispose();
    }

    public final void fail() {
        WebPageContainer.fail$default(this.container, false, 1, null);
    }

    public final long getDocumentGeneration() {
        return this.container.getDocumentGeneration();
    }

    @Nullable
    public final WebEngine getEngine() {
        return this.container.getEngine();
    }

    public final boolean getFailed() {
        return this.container.getState() == WebPageState.FAILED;
    }

    public final boolean getLoaded() {
        PackagedProtocol packagedProtocol;
        return this.container.getState() == WebPageState.READY && (packagedProtocol = this.protocol) != null && packagedProtocol.getLoaded();
    }

    @NotNull
    public final FrameLayout getView() {
        return this.container.getView();
    }

    public final boolean initialize(@NotNull Map<String, ? extends Function1<? super String, Unit>> listeners, @NotNull Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        if (!((Boolean) this.current.invoke()).booleanValue() || !WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER")) {
            return false;
        }
        this.listeners = listeners;
        this.onReady = onReady;
        FirebaseAuth.getInstance().addAuthStateListener(this.authListener);
        if (this.disposed) {
            return false;
        }
        this.accountJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.owner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        this.container.start();
        return (this.disposed || getFailed()) ? false : true;
    }

    public final void load(@NotNull String url, @NotNull final String bootstrap) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bootstrap, "bootstrap");
        final PackagedProtocol packagedProtocol = this.protocol;
        if (packagedProtocol == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (!this.container.load(packagedProtocol.A(url), new Function1() { // from class: com.mathsolvenow.panda.app.web.n
            public final Object invoke(Object obj) {
                return PackagedH5Page.p(packagedProtocol, bootstrap, (String) obj);
            }
        })) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void o() {
        if (this.disposed) {
            return;
        }
        dispose();
        this.onInvalid.invoke();
    }

    public final boolean r(WebEngine engine) {
        return !this.disposed && ((Boolean) this.current.invoke()).booleanValue() && this.container.getEngine() == engine;
    }

    public final void retry() {
        this.container.retry();
    }

    public final void setBackgroundColor(int color) {
        this.container.setBackgroundColor(color);
    }

    public final void setVisible(boolean visible) {
        this.container.setVisible(visible);
    }

    public /* synthetic */ PackagedH5Page(Context context, String str, LifecycleOwner lifecycleOwner, Function0 function0, Function1 function1, Function1 function2, String str2, Integer num, Map map, int i, boolean z, Function1 function3, Function2 function4, Function3 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, WebEngineChromeClient webEngineChromeClient, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, lifecycleOwner, function0, function1, function2, str2, (i2 & 128) != 0 ? null : num, (i2 & 256) != 0 ? MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-store")) : map, (i2 & 512) != 0 ? -1 : i, (i2 & 1024) != 0 ? true : z, (i2 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? new Function1() { // from class: com.mathsolvenow.panda.app.web.PackagedH5Page.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(WebResourceRequest webResourceRequest) {
                Intrinsics.checkNotNullParameter(webResourceRequest, "it");
                return null;
            }
        } : function3, (i2 & 4096) != 0 ? new AnonymousClass2(null) : function4, (i2 & 8192) != 0 ? new AnonymousClass3(null) : function5, function6, function7, function8, function9, (i2 & 262144) != 0 ? null : webEngineChromeClient);
    }
}
