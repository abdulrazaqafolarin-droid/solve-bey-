package com.mathsolvenow.web.page;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.web.engine.SystemWebEngine;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineClient;
import com.mathsolvenow.web.engine.WebEngineObserver;
import com.mathsolvenow.web.engine.WebEngineSettings;
import com.mathsolvenow.web.page.databinding.WebPageContainerBinding;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONTokener;

/* JADX INFO: compiled from: WebPageContainer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0003\u001f\u0097\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0097\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r\u0012 \b\u0002\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00140\u0010\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\r\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010\u001dJ\u0017\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u001dJ\r\u0010+\u001a\u00020\u0013¢\u0006\u0004\b+\u0010\u001dJ+\u0010.\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u000e2\u0014\b\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0013¢\u0006\u0004\b4\u0010\u001dJ\u0015\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u0014¢\u0006\u0004\b6\u0010'J\u001f\u00109\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0014H\u0016¢\u0006\u0004\b9\u0010:J'\u0010=\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00112\u0006\u0010;\u001a\u0002002\u0006\u0010<\u001a\u00020\u0014H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\b\b\u0002\u0010A\u001a\u00020\u0014¢\u0006\u0004\bB\u0010'J/\u0010F\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u000e2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010IJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\bK\u0010IJ\r\u0010L\u001a\u00020\u0013¢\u0006\u0004\bL\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR,\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00140\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010XR \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010XR\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R(\u00107\u001a\u0004\u0018\u00010\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR$\u0010i\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR$\u0010n\u001a\u00020j2\u0006\u0010%\u001a\u00020j8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010t\u001a\u00020o8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0016\u0010u\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010RR\u0018\u0010x\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010yR\u0016\u0010|\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010yR\u0018\u0010\u007f\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u0080\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010yR\u0018\u0010\u0082\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010yR\u0018\u0010\u0084\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010yR\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010\u0085\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u0085\u0001R\u0017\u0010\u0088\u0001\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010kR\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001f\u0010\u0096\u0001\u001a\u000b \u0094\u0001*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010NR\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0015\u0010\u009e\u0001\u001a\u00030\u009b\u00018F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/mathsolvenow/web/page/WebPageContainer;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/mathsolvenow/web/engine/WebEngineObserver;", "Landroid/content/Context;", "context", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/mathsolvenow/web/engine/WebEngineSettings;", "settings", "Lcom/mathsolvenow/web/page/WebPagePurpose;", "purpose", "Lcom/mathsolvenow/web/page/WebPageMonitoring;", "monitoring", "Lkotlin/Function1;", "", "restoreUrl", "Lkotlin/Function2;", "Lcom/mathsolvenow/web/engine/WebEngine;", "Lkotlin/Function0;", "", "", "prepare", "Lcom/mathsolvenow/web/page/WebPageExtension;", "extensions", "Lcom/mathsolvenow/web/page/WebPageState;", "stateChanged", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Lcom/mathsolvenow/web/engine/WebEngineSettings;Lcom/mathsolvenow/web/page/WebPagePurpose;Lcom/mathsolvenow/web/page/WebPageMonitoring;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "m", "()V", "current", "com/mathsolvenow/web/page/WebPageContainer$client$1", "o", "(Lcom/mathsolvenow/web/engine/WebEngine;)Lcom/mathsolvenow/web/page/WebPageContainer$client$1;", "y", "()Z", "w", "value", "x", "(Z)V", "t", "(Lcom/mathsolvenow/web/page/WebPageState;)V", CampaignEx.JSON_KEY_AD_Q, "start", "url", "configureDocument", "load", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(I)V", "retry", "visible", "setVisible", "engine", "didCrash", "onRendererGone", "(Lcom/mathsolvenow/web/engine/WebEngine;Z)Z", "code", "http", "onError", "(Lcom/mathsolvenow/web/engine/WebEngine;IZ)V", "onStarted", "(Lcom/mathsolvenow/web/engine/WebEngine;)V", "reportInitialization", VisualAnnotationAnalytics.RESULT_FAIL, "script", "Lcom/mathsolvenow/web/page/DocumentMessageGate$Signals;", "bound", "bindDocumentIdentity", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "onPause", "onDestroy", "dispose", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/lifecycle/LifecycleOwner;", "c", "Lcom/mathsolvenow/web/engine/WebEngineSettings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/web/page/WebPagePurpose;", "e", "Lcom/mathsolvenow/web/page/WebPageMonitoring;", "f", "Lkotlin/jvm/functions/Function1;", "g", "Lkotlin/jvm/functions/Function2;", "h", "i", "Lcom/mathsolvenow/web/page/databinding/WebPageContainerBinding;", "j", "Lcom/mathsolvenow/web/page/databinding/WebPageContainerBinding;", "binding", CampaignEx.JSON_KEY_AD_K, "Lcom/mathsolvenow/web/engine/WebEngine;", "getEngine", "()Lcom/mathsolvenow/web/engine/WebEngine;", "l", "Lcom/mathsolvenow/web/page/WebPageState;", "getState", "()Lcom/mathsolvenow/web/page/WebPageState;", "state", "", "J", "getDocumentGeneration", "()J", "documentGeneration", "Lcom/mathsolvenow/web/page/DocumentMessageGate;", "n", "Lcom/mathsolvenow/web/page/DocumentMessageGate;", "getDocumentMessages", "()Lcom/mathsolvenow/web/page/DocumentMessageGate;", "documentMessages", "engineSettings", TtmlNode.TAG_P, "Lcom/mathsolvenow/web/page/WebPageExtension;", "extension", "Z", "disposed", CampaignEx.JSON_KEY_AD_R, "prepared", "s", "Ljava/lang/Boolean;", "resumedEngine", "hostVisible", "u", "screenOff", "v", "explicitNavigation", "Ljava/lang/String;", "recoveryUrl", "currentUrl", "activeTotal", "z", "Ljava/lang/Long;", "activeSince", "Lcom/mathsolvenow/web/page/RenderHealthSession;", "A", "Lcom/mathsolvenow/web/page/RenderHealthSession;", "session", "Lcom/mathsolvenow/web/page/WebPageSupervisor;", "B", "Lcom/mathsolvenow/web/page/WebPageSupervisor;", "supervisor", "kotlin.jvm.PlatformType", "C", "screenContext", "com/mathsolvenow/web/page/WebPageContainer$screenReceiver$1", "D", "Lcom/mathsolvenow/web/page/WebPageContainer$screenReceiver$1;", "screenReceiver", "Landroid/widget/FrameLayout;", "getView", "()Landroid/widget/FrameLayout;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebPageContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebPageContainer.kt\ncom/mathsolvenow/web/page/WebPageContainer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
public final class WebPageContainer implements DefaultLifecycleObserver, WebEngineObserver {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final RenderHealthSession session;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final WebPageSupervisor supervisor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context screenContext;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final WebPageContainer$screenReceiver$1 screenReceiver;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WebEngineSettings settings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WebPagePurpose purpose;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WebPageMonitoring monitoring;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, String> restoreUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function2<WebEngine, Function0<Unit>, Boolean> prepare;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<WebEngine, WebPageExtension> extensions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<WebPageState, Unit> stateChanged;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final WebPageContainerBinding binding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public WebEngine engine;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public WebPageState state;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public long documentGeneration;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final DocumentMessageGate documentMessages;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public WebEngineSettings engineSettings;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public WebPageExtension extension;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean prepared;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Boolean resumedEngine;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean hostVisible;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean screenOff;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public boolean explicitNavigation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String recoveryUrl;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public String currentUrl;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public long activeTotal;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Long activeSince;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.content.BroadcastReceiver, com.mathsolvenow.web.page.WebPageContainer$screenReceiver$1] */
    public WebPageContainer(@NotNull Context context, @NotNull LifecycleOwner lifecycleOwner, @NotNull WebEngineSettings webEngineSettings, @NotNull WebPagePurpose webPagePurpose, @NotNull WebPageMonitoring webPageMonitoring, @NotNull Function1<? super String, String> function1, @NotNull Function2<? super WebEngine, ? super Function0<Unit>, Boolean> function2, @NotNull Function1<? super WebEngine, ? extends WebPageExtension> function3, @NotNull Function1<? super WebPageState, Unit> function4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(webEngineSettings, "settings");
        Intrinsics.checkNotNullParameter(webPagePurpose, "purpose");
        Intrinsics.checkNotNullParameter(webPageMonitoring, "monitoring");
        Intrinsics.checkNotNullParameter(function1, "restoreUrl");
        Intrinsics.checkNotNullParameter(function2, "prepare");
        Intrinsics.checkNotNullParameter(function3, "extensions");
        Intrinsics.checkNotNullParameter(function4, "stateChanged");
        this.context = context;
        this.owner = lifecycleOwner;
        this.settings = webEngineSettings;
        this.purpose = webPagePurpose;
        this.monitoring = webPageMonitoring;
        this.restoreUrl = function1;
        this.prepare = function2;
        this.extensions = function3;
        this.stateChanged = function4;
        WebPageContainerBinding webPageContainerBindingInflate = WebPageContainerBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(webPageContainerBindingInflate, "inflate(...)");
        this.binding = webPageContainerBindingInflate;
        this.state = WebPageState.INITIALIZING;
        this.documentMessages = new DocumentMessageGate();
        this.engineSettings = webEngineSettings;
        this.hostVisible = true;
        String initialScene = webPageMonitoring.getInitialScene();
        Function0<Long> activeMs = webPageMonitoring.getActiveMs();
        RenderHealthSession renderHealthSession = new RenderHealthSession(initialScene, activeMs == null ? new Function0() { // from class: com.mathsolvenow.web.page.l
            public final Object invoke() {
                return Long.valueOf(WebPageContainer.r(this.a));
            }
        } : activeMs, new Function2() { // from class: com.mathsolvenow.web.page.m
            public final Object invoke(Object obj, Object obj2) {
                return WebPageContainer.s(this.a, (String) obj, (Map) obj2);
            }
        });
        this.session = renderHealthSession;
        this.supervisor = new WebPageSupervisor(renderHealthSession, webPageMonitoring.getOrigin(), webPageMonitoring.getTrusted(), webPageMonitoring.getScene(), null, 16, null);
        Context applicationContext = context.getApplicationContext();
        this.screenContext = applicationContext;
        ?? r3 = new BroadcastReceiver() { // from class: com.mathsolvenow.web.page.WebPageContainer$screenReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                this.a.screenOff = Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_OFF");
                this.a.w();
            }
        };
        this.screenReceiver = r3;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        Unit unit = Unit.INSTANCE;
        applicationContext.registerReceiver(r3, intentFilter);
        lifecycleOwner.getLifecycle().addObserver(this);
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            dispose();
        }
    }

    public static /* synthetic */ void fail$default(WebPageContainer webPageContainer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        webPageContainer.fail(z);
    }

    public static final String j(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return str;
    }

    public static final boolean k(WebEngine webEngine, Function0 function0) {
        Intrinsics.checkNotNullParameter(webEngine, "<unused var>");
        Intrinsics.checkNotNullParameter(function0, V9EventType.Command.DONE);
        function0.invoke();
        return true;
    }

    public static final Unit l(WebPageState webPageState) {
        Intrinsics.checkNotNullParameter(webPageState, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean load$default(WebPageContainer webPageContainer, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.web.page.g
                public final Object invoke(Object obj2) {
                    return WebPageContainer.p((String) obj2);
                }
            };
        }
        return webPageContainer.load(str, function1);
    }

    public static final void n(WebPageContainer webPageContainer, WebEngine webEngine, long j, Function2 function2, String str) {
        Object obj;
        DocumentMessageGate.Signals signalsBind;
        if (!webPageContainer.disposed && webPageContainer.engine == webEngine && j == webPageContainer.documentGeneration && webPageContainer.state != WebPageState.FAILED && ((Boolean) webPageContainer.monitoring.getTrusted().invoke(webEngine.getUrl())).booleanValue()) {
            try {
                Result.Companion companion = Result.Companion;
                if (str == null) {
                    str = "null";
                }
                Object objNextValue = new JSONTokener(str).nextValue();
                obj = Result.constructor-impl(objNextValue instanceof String ? (String) objNextValue : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            String str2 = (String) (Result.isFailure-impl(obj) ? null : obj);
            if (str2 == null || (signalsBind = webPageContainer.documentMessages.bind(j, str2)) == null) {
                return;
            }
            function2.invoke(str2, signalsBind);
        }
    }

    public static final Unit p(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final long r(WebPageContainer webPageContainer) {
        long jElapsedRealtime;
        long j = webPageContainer.activeTotal;
        Long l = webPageContainer.activeSince;
        if (l != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
        } else {
            jElapsedRealtime = 0;
        }
        return j + jElapsedRealtime;
    }

    public static final Unit s(WebPageContainer webPageContainer, String str, Map map) {
        Intrinsics.checkNotNullParameter(str, "event");
        Intrinsics.checkNotNullParameter(map, "params");
        try {
            Result.Companion companion = Result.Companion;
            webPageContainer.monitoring.getReport().invoke(str, map);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static final Unit u(Ref.BooleanRef booleanRef, final WebPageContainer webPageContainer, final SystemWebEngine systemWebEngine) {
        Object obj;
        if (booleanRef.element || webPageContainer.disposed || webPageContainer.engine != systemWebEngine) {
            return Unit.INSTANCE;
        }
        booleanRef.element = true;
        try {
            Result.Companion companion = Result.Companion;
            systemWebEngine.configure(webPageContainer.engineSettings);
            systemWebEngine.setObserver(webPageContainer);
            webPageContainer.supervisor.bind(systemWebEngine);
            WebPageExtension webPageExtension = (WebPageExtension) webPageContainer.extensions.invoke(systemWebEngine);
            webPageContainer.extension = webPageExtension;
            systemWebEngine.setClient(webPageContainer.o(systemWebEngine));
            systemWebEngine.setChromeClient(webPageExtension.getChrome());
            systemWebEngine.setDownloadListener(webPageExtension.getDownloadListener());
            webPageContainer.prepared = true;
            if (!webPageExtension.mount(new Function0() { // from class: com.mathsolvenow.web.page.o
                public final Object invoke() {
                    return WebPageContainer.v(this.a, systemWebEngine);
                }
            })) {
                throw new IllegalStateException("Check failed.");
            }
            if (webPageContainer.engine == systemWebEngine && !webPageContainer.disposed) {
                webPageContainer.w();
                systemWebEngine.setChromeClient(webPageExtension.getChrome());
                systemWebEngine.setDownloadListener(webPageExtension.getDownloadListener());
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
            if (Result.exceptionOrNull-impl(obj) != null) {
                fail$default(webPageContainer, false, 1, null);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public static final Unit v(WebPageContainer webPageContainer, SystemWebEngine systemWebEngine) {
        if (webPageContainer.engine == systemWebEngine) {
            webPageContainer.w();
        }
        return Unit.INSTANCE;
    }

    public final void bindDocumentIdentity(@NotNull String script, @NotNull final Function2<? super String, ? super DocumentMessageGate.Signals, Unit> bound) {
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(bound, "bound");
        final WebEngine webEngine = this.engine;
        if (webEngine == null) {
            return;
        }
        final long j = this.documentGeneration;
        if (this.documentMessages.getIsCommitted() && ((Boolean) this.monitoring.getTrusted().invoke(webEngine.getUrl())).booleanValue()) {
            webEngine.evaluateJavascript(script, new ValueCallback() { // from class: com.mathsolvenow.web.page.n
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebPageContainer.n(this.a, webEngine, j, bound, (String) obj);
                }
            });
        }
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        q();
        try {
            Result.Companion companion = Result.Companion;
            this.supervisor.dispose();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        x(false);
        this.screenContext.unregisterReceiver(this.screenReceiver);
        this.owner.getLifecycle().removeObserver(this);
        t(WebPageState.DISPOSED);
    }

    public final void fail(boolean reportInitialization) {
        if (this.disposed) {
            return;
        }
        WebPageState webPageState = this.state;
        WebPageState webPageState2 = WebPageState.FAILED;
        if (webPageState == webPageState2) {
            return;
        }
        if (reportInitialization) {
            RenderHealthSession.error$default(this.session, "page_initialization_failed", null, null, 6, null);
        }
        q();
        if (this.disposed) {
            return;
        }
        t(webPageState2);
        w();
    }

    public final long getDocumentGeneration() {
        return this.documentGeneration;
    }

    @NotNull
    public final DocumentMessageGate getDocumentMessages() {
        return this.documentMessages;
    }

    @Nullable
    public final WebEngine getEngine() {
        return this.engine;
    }

    @NotNull
    public final WebPageState getState() {
        return this.state;
    }

    @NotNull
    public final FrameLayout getView() {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final boolean load(@NotNull String url, @NotNull Function1<? super String, Unit> configureDocument) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(configureDocument, "configureDocument");
        WebEngine webEngine = this.engine;
        if (webEngine == null || this.disposed || !this.prepared || this.state == WebPageState.FAILED) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            String str2 = this.recoveryUrl;
            if (str2 != null && (str = (String) this.restoreUrl.invoke(str2)) != null) {
                url = str;
            }
            this.recoveryUrl = null;
            m();
            configureDocument.invoke(url);
            if (this.engine == webEngine && !this.disposed) {
                this.currentUrl = url;
                this.explicitNavigation = true;
                t(WebPageState.LOADING);
                webEngine.loadUrl(url);
                obj = Result.constructor-impl(Boolean.TRUE);
                if (Result.exceptionOrNull-impl(obj) != null) {
                    fail$default(this, false, 1, null);
                    obj = Boolean.FALSE;
                }
                return ((Boolean) obj).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void m() {
        long j = this.documentGeneration + 1;
        this.documentGeneration = j;
        this.documentMessages.reset(j);
        WebPageExtension webPageExtension = this.extension;
        if (webPageExtension != null) {
            webPageExtension.onDocumentChanged();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mathsolvenow.web.page.WebPageContainer$client$1] */
    public final WebPageContainer$client$1 o(final WebEngine current) {
        return new WebEngineClient() { // from class: com.mathsolvenow.web.page.WebPageContainer$client$1
            public final WebEngineClient a() {
                WebPageExtension webPageExtension = this.a.extension;
                if (webPageExtension != null) {
                    return webPageExtension.getClient();
                }
                return null;
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void doUpdateVisitedHistory(WebEngine engine, String url, boolean isReload) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (this.a.getEngine() != current) {
                    return;
                }
                this.a.currentUrl = url;
                WebEngineClient webEngineClientA = a();
                if (webEngineClientA != null) {
                    webEngineClientA.doUpdateVisitedHistory(engine, url, isReload);
                }
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onMainFrameError(WebEngine engine, int code, boolean http) {
                WebEngineClient webEngineClientA;
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (this.a.getEngine() != current || (webEngineClientA = a()) == null) {
                    return;
                }
                webEngineClientA.onMainFrameError(engine, code, http);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageCommitVisible(WebEngine engine, String url) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (this.a.getEngine() != current || this.a.getState() == WebPageState.FAILED) {
                    return;
                }
                this.a.getDocumentMessages().markCommitted(this.a.getDocumentGeneration());
                WebPageExtension webPageExtension = this.a.extension;
                if (webPageExtension != null) {
                    webPageExtension.injectDocumentScript(url);
                }
                WebEngineClient webEngineClientA = a();
                if (webEngineClientA != null) {
                    webEngineClientA.onPageCommitVisible(engine, url);
                }
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageFinished(WebEngine engine, String url) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (this.a.getEngine() != current || this.a.getState() == WebPageState.FAILED) {
                    return;
                }
                WebPageExtension webPageExtension = this.a.extension;
                if (webPageExtension != null) {
                    webPageExtension.injectDocumentScript(url);
                }
                this.a.t(WebPageState.READY);
                WebEngineClient webEngineClientA = a();
                if (webEngineClientA != null) {
                    webEngineClientA.onPageFinished(engine, url);
                }
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageStarted(WebEngine engine, String url, Bitmap favicon) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (this.a.getEngine() != current) {
                    return;
                }
                if (this.a.explicitNavigation) {
                    this.a.explicitNavigation = false;
                } else {
                    this.a.m();
                    WebPageExtension webPageExtension = this.a.extension;
                    if (webPageExtension != null) {
                        webPageExtension.onBrowserNavigation(url);
                    }
                }
                if (this.a.getEngine() != current || this.a.disposed) {
                    return;
                }
                this.a.currentUrl = url;
                this.a.t(WebPageState.LOADING);
                WebPageExtension webPageExtension2 = this.a.extension;
                if (webPageExtension2 != null) {
                    webPageExtension2.injectDocumentScript(url);
                }
                WebEngineClient webEngineClientA = a();
                if (webEngineClientA != null) {
                    webEngineClientA.onPageStarted(engine, url, favicon);
                }
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onReceivedError(WebEngine engine, WebResourceRequest request, int errorCode, CharSequence description) {
                WebEngineClient webEngineClientA;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(description, "description");
                if (this.a.getEngine() != current || (webEngineClientA = a()) == null) {
                    return;
                }
                webEngineClientA.onReceivedError(engine, request, errorCode, description);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public WebResourceResponse shouldInterceptRequest(WebEngine engine, WebResourceRequest request) {
                WebEngineClient webEngineClientA;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(request, "request");
                if (this.a.getEngine() != current || (webEngineClientA = a()) == null) {
                    return null;
                }
                return webEngineClientA.shouldInterceptRequest(engine, request);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public boolean shouldOverrideUrlLoading(WebEngine engine, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(request, "request");
                if (this.a.getEngine() != current) {
                    return true;
                }
                WebEngineClient webEngineClientA = a();
                return webEngineClientA != null && webEngineClientA.shouldOverrideUrlLoading(engine, request);
            }
        };
    }

    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        dispose();
    }

    @Override // com.mathsolvenow.web.engine.WebEngineObserver
    public void onError(@NotNull WebEngine engine, int code, boolean http) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (this.engine != engine) {
            return;
        }
        this.supervisor.onError(engine, code, http);
        fail(false);
    }

    public void onPause(@NotNull LifecycleOwner owner) {
        WebEngine webEngine;
        Intrinsics.checkNotNullParameter(owner, "owner");
        x(false);
        WebPageSupervisor.setVisible$default(this.supervisor, false, null, 2, null);
        boolean z = this.prepared;
        this.resumedEngine = z ? Boolean.FALSE : null;
        if (!z || (webEngine = this.engine) == null) {
            return;
        }
        webEngine.onPause();
    }

    @Override // com.mathsolvenow.web.engine.WebEngineObserver
    public boolean onRendererGone(@NotNull WebEngine engine, boolean didCrash) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (this.engine == engine && !this.disposed) {
            boolean z = this.purpose == WebPagePurpose.PAGE && this.session.allowRecovery();
            RenderHealthSession.error$default(this.session, "render_process_gone", null, MapsKt.mapOf(new Pair[]{TuplesKt.to("did_crash", Boolean.valueOf(didCrash)), TuplesKt.to("auto_rebuild", Boolean.valueOf(z))}), 2, null);
            String str = this.currentUrl;
            if (str == null || !((Boolean) this.monitoring.getTrusted().invoke(str)).booleanValue()) {
                str = null;
            }
            this.recoveryUrl = str;
            q();
            if (this.disposed) {
                return true;
            }
            if (z) {
                start();
            } else {
                t(WebPageState.FAILED);
                w();
            }
        }
        return true;
    }

    public void onResume(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        w();
    }

    @Override // com.mathsolvenow.web.engine.WebEngineObserver
    public void onStarted(@NotNull WebEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.supervisor.onStarted(engine);
    }

    public final void q() {
        Unit unit;
        WebEngine webEngine = this.engine;
        Unit unit2 = null;
        this.engine = null;
        this.prepared = false;
        this.resumedEngine = null;
        this.explicitNavigation = false;
        x(false);
        try {
            Result.Companion companion = Result.Companion;
            this.supervisor.detach();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            m();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        WebPageExtension webPageExtension = this.extension;
        this.extension = null;
        if (webPageExtension != null) {
            try {
                webPageExtension.close();
                unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        } else {
            unit = null;
        }
        Result.constructor-impl(unit);
        if (webEngine != null) {
            try {
                webEngine.destroy();
                unit2 = Unit.INSTANCE;
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
                return;
            }
        }
        Result.constructor-impl(unit2);
    }

    public final void retry() {
        if (this.disposed) {
            return;
        }
        String str = this.currentUrl;
        if (str == null || !((Boolean) this.monitoring.getTrusted().invoke(str)).booleanValue()) {
            str = null;
        }
        this.recoveryUrl = str;
        q();
        start();
    }

    public final void setBackgroundColor(int color) {
        WebEngine webEngine;
        this.engineSettings = WebEngineSettings.copy$default(this.engineSettings, false, false, false, false, 0, false, Integer.valueOf(color), 63, null);
        if (!this.prepared || (webEngine = this.engine) == null) {
            return;
        }
        webEngine.setBackgroundColor(color);
    }

    public final void setVisible(boolean visible) {
        this.hostVisible = visible;
        w();
    }

    public final void start() {
        Object obj;
        Object obj2;
        Object obj3;
        if (this.disposed || this.engine != null) {
            return;
        }
        if (this.owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            dispose();
            return;
        }
        t(this.recoveryUrl == null ? WebPageState.INITIALIZING : WebPageState.RECOVERING);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(new SystemWebEngine(this.context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            fail$default(this, false, 1, null);
            return;
        }
        final SystemWebEngine systemWebEngine = (SystemWebEngine) obj;
        this.engine = systemWebEngine;
        try {
            this.binding.getRoot().addView(systemWebEngine.getView(), new ViewGroup.LayoutParams(-1, -1));
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(obj2) != null) {
            fail$default(this, false, 1, null);
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            Boolean bool = (Boolean) this.prepare.invoke(systemWebEngine, new Function0() { // from class: com.mathsolvenow.web.page.k
                public final Object invoke() {
                    return WebPageContainer.u(booleanRef, this, systemWebEngine);
                }
            });
            bool.booleanValue();
            obj3 = Result.constructor-impl(bool);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.isFailure-impl(obj3)) {
            obj3 = bool2;
        }
        if (((Boolean) obj3).booleanValue()) {
            return;
        }
        fail$default(this, false, 1, null);
    }

    public final void t(WebPageState value) {
        if (this.state == value) {
            return;
        }
        this.state = value;
        this.stateChanged.invoke(value);
    }

    public final void w() {
        boolean zY = y();
        boolean z = zY && this.purpose == WebPagePurpose.PAGE && (this.prepared || this.state == WebPageState.FAILED);
        x(z);
        this.supervisor.setVisible(z, this.currentUrl);
        WebEngine webEngine = this.engine;
        if (webEngine == null || !this.prepared || Intrinsics.areEqual(Boolean.valueOf(zY), this.resumedEngine)) {
            return;
        }
        this.resumedEngine = Boolean.valueOf(zY);
        if (zY) {
            webEngine.onResume();
        } else {
            webEngine.onPause();
        }
    }

    public final void x(boolean value) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (value && this.activeSince == null) {
            this.activeSince = Long.valueOf(jElapsedRealtime);
        }
        if (!value) {
            Long l = this.activeSince;
            if (l != null) {
                this.activeTotal += jElapsedRealtime - l.longValue();
            }
            this.activeSince = null;
        }
        this.monitoring.getVisibility().invoke(Boolean.valueOf(value));
    }

    public final boolean y() {
        if (!this.disposed && this.hostVisible && !this.screenOff && this.owner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            Object systemService = this.context.getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ WebPageContainer(Context context, LifecycleOwner lifecycleOwner, WebEngineSettings webEngineSettings, WebPagePurpose webPagePurpose, WebPageMonitoring webPageMonitoring, Function1 function1, Function2 function2, Function1 function3, Function1 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lifecycleOwner, (i & 4) != 0 ? new WebEngineSettings(false, false, false, false, 0, false, null, 127, null) : webEngineSettings, (i & 8) != 0 ? WebPagePurpose.PAGE : webPagePurpose, (i & 16) != 0 ? new WebPageMonitoring(null, null, null, null, null, null, null, 127, null) : webPageMonitoring, (i & 32) != 0 ? new Function1() { // from class: com.mathsolvenow.web.page.h
            public final Object invoke(Object obj) {
                return WebPageContainer.j((String) obj);
            }
        } : function1, (i & 64) != 0 ? new Function2() { // from class: com.mathsolvenow.web.page.i
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(WebPageContainer.k((WebEngine) obj, (Function0) obj2));
            }
        } : function2, function3, (i & 256) != 0 ? new Function1() { // from class: com.mathsolvenow.web.page.j
            public final Object invoke(Object obj) {
                return WebPageContainer.l((WebPageState) obj);
            }
        } : function4);
    }
}
