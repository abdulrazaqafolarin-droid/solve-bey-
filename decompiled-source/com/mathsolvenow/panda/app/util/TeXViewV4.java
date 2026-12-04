package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.dokit.H5DevServerConfig;
import com.mathsolvenow.panda.ui.detail.v9.V9AnswerChemistryPic;
import com.mathsolvenow.panda.ui.detail.v9.V9AnswerChemistryPicData;
import com.mathsolvenow.panda.ui.detail.v9.V9FinalAnswer;
import com.mathsolvenow.panda.ui.detail.v9.V9FinalAnswerData;
import com.mathsolvenow.panda.ui.detail.v9.V9Question;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionsStepStyle;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionsStepStyleData;
import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mathsolvenow.panda.ui.detail.v9.V9Step;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXViewV4.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0080\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u0010J#\u0010\u001f\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0010J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001dH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0010J\u000f\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\u0010J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0010J\r\u00104\u001a\u00020\f¢\u0006\u0004\b4\u0010\u0010J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u0010J)\u00109\u001a\u00020\f2\u0006\u00106\u001a\u00020\u001d2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f07¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\f¢\u0006\u0004\b;\u0010\u0010J\r\u0010<\u001a\u00020\f¢\u0006\u0004\b<\u0010\u0010J\r\u0010=\u001a\u00020\f¢\u0006\u0004\b=\u0010\u0010J\u000f\u0010>\u001a\u00020\fH\u0014¢\u0006\u0004\b>\u0010\u0010J\u0015\u0010?\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u00122\b\b\u0002\u0010B\u001a\u00020\n¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u00122\b\b\u0002\u0010B\u001a\u00020\n¢\u0006\u0004\bE\u0010DJ\r\u0010F\u001a\u00020\f¢\u0006\u0004\bF\u0010\u0010J\r\u0010G\u001a\u00020\f¢\u0006\u0004\bG\u0010\u0010J\u0015\u0010I\u001a\u00020\f2\u0006\u0010H\u001a\u00020\u0012¢\u0006\u0004\bI\u0010\u0015J\r\u0010J\u001a\u00020\f¢\u0006\u0004\bJ\u0010\u0010J\u0015\u0010L\u001a\u00020\f2\u0006\u0010K\u001a\u00020\n¢\u0006\u0004\bL\u0010\u000eJ\u0017\u0010N\u001a\u00020\f2\b\b\u0002\u0010M\u001a\u00020\n¢\u0006\u0004\bN\u0010\u000eJ\r\u0010O\u001a\u00020\f¢\u0006\u0004\bO\u0010\u0010J\u0015\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u0006¢\u0006\u0004\bQ\u0010RJ\u001f\u0010U\u001a\u00020\f2\u0006\u0010S\u001a\u00020\u001d2\b\b\u0002\u0010T\u001a\u00020\n¢\u0006\u0004\bU\u0010VJ!\u0010Y\u001a\u00020\f2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0W¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\f2\b\b\u0002\u0010[\u001a\u00020\n¢\u0006\u0004\b\\\u0010\u000eJ\u0017\u0010^\u001a\u00020\f2\b\b\u0002\u0010]\u001a\u00020\u001d¢\u0006\u0004\b^\u00100J\u0015\u0010_\u001a\u00020\f2\u0006\u0010]\u001a\u00020\u001d¢\u0006\u0004\b_\u00100J\r\u0010`\u001a\u00020\n¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\f2\b\b\u0002\u0010[\u001a\u00020\n¢\u0006\u0004\bb\u0010\u000eJ\r\u0010c\u001a\u00020\f¢\u0006\u0004\bc\u0010\u0010J\r\u0010d\u001a\u00020\f¢\u0006\u0004\bd\u0010\u0010R$\u00108\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010m\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010a\"\u0004\bn\u0010\u000eR\u0014\u0010q\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010pR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010pR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001d0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010tR\u0014\u0010v\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010pR\u0014\u0010w\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010pR\u0014\u0010z\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010yR\u0016\u0010}\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010|R\u0016\u0010~\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010lR\u0016\u0010\u007f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010l¨\u0006\u0081\u0001"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewV4;", "Lcom/mathsolvenow/panda/app/util/NestedScrollWebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "loadCompatPage", "", "A", "(Z)V", "v", "()V", "C", "Lorg/json/JSONObject;", "payload", "s", "(Lorg/json/JSONObject;)V", "u", "t", "D", "F", "E", "Landroid/webkit/WebView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "url", "x", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "n", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "solvingData", "m", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)Lorg/json/JSONObject;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9Step;", "step", "Lkotlin/Pair;", "y", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9Step;)Lkotlin/Pair;", "finalAnswer", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)Ljava/lang/String;", "script", TtmlNode.TAG_P, "(Ljava/lang/String;)V", "o", "z", "w", "markUsageStart", "ensureCompatPageLoaded", "stepId", "Lkotlin/Function1;", "callback", "getStepContentText", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "onFragmentResume", "onFragmentPause", "onFragmentDestroyView", "onDetachedFromWindow", "renderV9SolvingData", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)V", "solveContent", "monitorDispatch", "renderCompatHistorySolveContent", "(Lorg/json/JSONObject;Z)V", "renderCompatStreamSolveContent", "notifyStreamDone", "reportCurrentRenderState", "event", "applyEvent", "clear", "isDark", "updateDarkMode", "force", "scrollToBottom", "scrollToTop", "deltaY", "scrollBy", "(I)V", "annoId", "shouldScroll", "selectAnnotation", "(Ljava/lang/String;Z)V", "", "i18nStrings", "setI18nStrings", "(Ljava/util/Map;)V", "visible", "createUpgradeVip", "feedback", "createHelpfulSolution", "updateHelpfulSolutionFeedback", "isCompatMode", "()Z", "createAskHistory", "showFinalAnswerBreathingLight", "stopFinalAnswerBreathingLight", "Lcom/mathsolvenow/panda/app/util/TeXViewV4$Callback;", "Lcom/mathsolvenow/panda/app/util/TeXViewV4$Callback;", "getCallback", "()Lcom/mathsolvenow/panda/app/util/TeXViewV4$Callback;", "setCallback", "(Lcom/mathsolvenow/panda/app/util/TeXViewV4$Callback;)V", CampaignEx.JSON_KEY_AD_R, "Z", "isTypingRendering", "setTypingRendering", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageLoaded", "isReady", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queue", "compatPageLoaded", "compatModeEnabled", "Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState;", "Lcom/mathsolvenow/panda/app/util/CompatRenderRecoveryState;", "compatRecoveryState", "Lcom/mathsolvenow/panda/app/util/TeXViewPerfTracker;", "Lcom/mathsolvenow/panda/app/util/TeXViewPerfTracker;", "perfTracker", "scrollIsAtTop", "scrollIsAtBottom", "Callback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
@SourceDebugExtension({"SMAP\nTeXViewV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeXViewV4.kt\ncom/mathsolvenow/panda/app/util/TeXViewV4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1093:1\n1#2:1094\n1878#3,2:1095\n1878#3,3:1097\n1880#3:1100\n1869#3,2:1101\n1761#3,3:1103\n*S KotlinDebug\n*F\n+ 1 TeXViewV4.kt\ncom/mathsolvenow/panda/app/util/TeXViewV4\n*L\n687#1:1095,2\n703#1:1097,3\n687#1:1100\n748#1:1101,2\n850#1:1103,3\n*E\n"})
public final class TeXViewV4 extends NestedScrollWebView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean scrollIsAtBottom;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Callback callback;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean isTypingRendering;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pageLoaded;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isReady;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<String> queue;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean compatPageLoaded;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean compatModeEnabled;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final CompatRenderRecoveryState compatRecoveryState;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public TeXViewPerfTracker perfTracker;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public boolean scrollIsAtTop;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV4(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void B(TeXViewV4 teXViewV4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        teXViewV4.A(z);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void E() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(false);
        WebView.setWebContentsDebuggingEnabled(AppConstantInfo.INSTANCE.isDebug());
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        setLayerType(2, null);
        setVerticalScrollBarEnabled(true);
        setScrollBarStyle(0);
        setOverScrollMode(1);
        setBackgroundColor(0);
    }

    public static /* synthetic */ void createAskHistory$default(TeXViewV4 teXViewV4, boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            z = true;
        }
        teXViewV4.createAskHistory(z);
    }

    public static /* synthetic */ void createHelpfulSolution$default(TeXViewV4 teXViewV4, String str, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            str = "";
        }
        teXViewV4.createHelpfulSolution(str);
    }

    public static /* synthetic */ void createUpgradeVip$default(TeXViewV4 teXViewV4, boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            z = true;
        }
        teXViewV4.createUpgradeVip(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        while (true) {
            String strPoll = this.queue.poll();
            if (strPoll == null) {
                return;
            } else {
                evaluateJavascript(strPoll, null);
            }
        }
    }

    public static final void r(Function1 function1, String str) {
        String strReplace$default;
        String string;
        String strRemoveSurrounding;
        if (str == null || (string = StringsKt.trim(str).toString()) == null || (strRemoveSurrounding = StringsKt.removeSurrounding(string, "\"")) == null || (strReplace$default = StringsKt.replace$default(strRemoveSurrounding, "\\n", "\n", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        function1.invoke(strReplace$default);
    }

    public static /* synthetic */ void renderCompatHistorySolveContent$default(TeXViewV4 teXViewV4, JSONObject jSONObject, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        teXViewV4.renderCompatHistorySolveContent(jSONObject, z);
    }

    public static /* synthetic */ void renderCompatStreamSolveContent$default(TeXViewV4 teXViewV4, JSONObject jSONObject, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        teXViewV4.renderCompatStreamSolveContent(jSONObject, z);
    }

    public static /* synthetic */ void scrollToBottom$default(TeXViewV4 teXViewV4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        teXViewV4.scrollToBottom(z);
    }

    public static /* synthetic */ void selectAnnotation$default(TeXViewV4 teXViewV4, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        teXViewV4.selectAnnotation(str, z);
    }

    public final void A(boolean loadCompatPage) {
        this.pageLoaded.set(false);
        this.isReady.set(false);
        this.queue.clear();
        this.compatPageLoaded.set(false);
        this.compatModeEnabled.set(false);
        E();
        F();
        D();
        C();
        if (loadCompatPage) {
            ensureCompatPageLoaded();
        } else {
            v();
        }
    }

    public final void C() {
        addJavascriptInterface(new TeXViewV4$setupJavascriptInterface$1(this), "NativeBridge");
        addJavascriptInterface(new TeXViewV4$setupJavascriptInterface$2(this), "TeXViewH5Bridge");
    }

    public final void D() {
        setWebChromeClient(new WebChromeClient() { // from class: com.mathsolvenow.panda.app.util.TeXViewV4$setupWebChromeClient$1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                String strMessage = consoleMessage.message();
                LogUtils.INSTANCE.debugInfo("teXView4", "[Console][" + messageLevel + "] " + strMessage);
                if (messageLevel != ConsoleMessage.MessageLevel.ERROR) {
                    return true;
                }
                FirebaseLogger.INSTANCE.logEvent("texView_console_error", MapsKt.mapOf(TuplesKt.to("error", strMessage)));
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (newProgress == 100) {
                    TeXViewV4 teXViewV4 = this.a;
                    teXViewV4.x(view, teXViewV4.getUrl());
                }
            }
        });
    }

    public final void F() {
        setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.app.util.TeXViewV4$setupWebViewClient$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                this.a.x(view, url);
                this.a.n();
                LogUtils.INSTANCE.debugInfo("teXView4", "onPageFinish 页面加载完成: " + url);
                TeXViewV4.Callback callback = this.a.getCallback();
                if (callback != null) {
                    callback.onPageFinished();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                if (view == null || url == null) {
                    return;
                }
                TeXViewMonitor.INSTANCE.onPageStarted(view, url, true);
                this.a.perfTracker.onPageStarted(view);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                String string;
                super.onReceivedError(view, request, error);
                Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
                CharSequence description = error != null ? error.getDescription() : null;
                LogUtils.INSTANCE.debugInfo("teXView4", "Error loading page: code=" + numValueOf + ", desc=" + ((Object) description) + ", url=" + (request != null ? request.getUrl() : null));
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                if (request == null || (string = Boolean.valueOf(request.isForMainFrame()).toString()) == null) {
                    string = "unknown";
                }
                firebaseLogger.logEvent("texview_received_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.TRUE)}));
                if (request == null || !request.isForMainFrame()) {
                    return;
                }
                this.a.perfTracker.onError("error_main_frame");
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                String string;
                super.onReceivedHttpError(view, request, errorResponse);
                LogUtils.INSTANCE.debugInfo("teXView4", "onReceivedHttpError - url: " + (request != null ? request.getUrl() : null) + ", statusCode: " + (errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null));
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                if (request == null || (string = Boolean.valueOf(request.isForMainFrame()).toString()) == null) {
                    string = "unknown";
                }
                firebaseLogger.logEvent("texview_received_http_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.TRUE)}));
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(detail, "detail");
                this.a.perfTracker.onError("render_process_gone");
                TeXViewV4.Callback callback = this.a.getCallback();
                if (callback != null) {
                    callback.onRenderProcessGone(detail.didCrash());
                }
                this.a.z();
                if (!this.a.compatRecoveryState.prepareReplayAfterRendererGone()) {
                    LogUtils.INSTANCE.debugInfo("teXView4", "renderer gone rebuild skipped after max retry");
                    return true;
                }
                TeXViewV4 teXViewV4 = this.a;
                teXViewV4.A(teXViewV4.compatRecoveryState.hasPendingReplayPayload());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                LogUtils.INSTANCE.debugInfo("teXView4", "shouldInterceptRequest - url: " + (request != null ? request.getUrl() : null) + ", method: " + (request != null ? request.getMethod() : null) + ", isForMainFrame: " + (request != null ? Boolean.valueOf(request.isForMainFrame()) : null));
                return super.shouldInterceptRequest(view, request);
            }
        });
    }

    public final void applyEvent(@NotNull JSONObject event) {
        Intrinsics.checkNotNullParameter(event, "event");
        p("window.TexV4 && window.TexV4.applyEvent(" + event + ");");
    }

    public final void clear() {
        LogUtils.INSTANCE.debugInfo("teXView4", "🧹 [clear] 清空H5内容");
        this.isTypingRendering = true;
        p("window.TexV4 && window.TexV4.clear();");
    }

    public final void createAskHistory(boolean visible) throws JSONException {
        if (!this.compatModeEnabled.get()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "ask_history_create");
            jSONObject.put("visible", visible);
            applyEvent(jSONObject);
            return;
        }
        p("(function(){var v=" + visible + ";if(typeof window.setFollowUpHistoryVisible==='function'){window.setFollowUpHistoryVisible(v);}else{window.__followUpHistoryVisible=v;}})()");
    }

    public final void createHelpfulSolution(@NotNull String feedback) throws JSONException {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "helpful_solution_create");
        jSONObject.put("feedback", feedback);
        applyEvent(jSONObject);
        LogUtils.INSTANCE.debugInfo("teXView4", "createHelpfulSolution: feedback=" + feedback);
    }

    public final void createUpgradeVip(boolean visible) throws JSONException {
        if (this.compatModeEnabled.get()) {
            p("(function(){var v=" + visible + ";if(typeof window.setUpgradeVipVisible==='function'){window.setUpgradeVipVisible(v);}else{window.__upgradeVipVisible=v;}})()");
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "upgrade_vip_create");
            jSONObject.put("visible", visible);
            applyEvent(jSONObject);
        }
        LogUtils.INSTANCE.debugInfo("teXView4", "createUpgradeVip: visible=" + visible + ", compat=" + this.compatModeEnabled.get());
    }

    public final void ensureCompatPageLoaded() {
        if (this.compatPageLoaded.get()) {
            this.compatModeEnabled.set(true);
            return;
        }
        this.perfTracker.cancel();
        this.perfTracker = new TeXViewPerfTracker(true);
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zIsDarkMode = appearanceManager.isDarkMode(context);
        this.pageLoaded.set(false);
        this.isReady.set(false);
        this.queue.clear();
        this.compatPageLoaded.set(true);
        this.compatModeEnabled.set(true);
        this.perfTracker.onLoadStart();
        this.perfTracker.markUsageStart();
        String str = "isDark=" + zIsDarkMode + "&debug=" + AppConstantInfo.INSTANCE.isDebug() + "&platform=android";
        String strDevUrlOrNull = H5DevServerConfig.INSTANCE.devUrlOrNull("texview.html", str);
        if (strDevUrlOrNull == null) {
            strDevUrlOrNull = "file:///android_asset/flutter_tex/js/texview/texview.html?" + str;
        }
        loadUrl(strDevUrlOrNull);
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    public final void getStepContentText(@NotNull String stepId, @NotNull final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(stepId, "stepId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        evaluateJavascript("window.TexV4 && window.TexV4.getStepContentText('" + stepId + "');", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.u1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TeXViewV4.r(callback, (String) obj);
            }
        });
    }

    public final boolean isCompatMode() {
        return this.compatModeEnabled.get();
    }

    /* JADX INFO: renamed from: isTypingRendering, reason: from getter */
    public final boolean getIsTypingRendering() {
        return this.isTypingRendering;
    }

    public final JSONObject m(V9SolvingData solvingData) throws JSONException {
        V9AnswerChemistryPicData data;
        V9FinalAnswerData data2;
        String content;
        V9QuestionsStepStyleData data3;
        List<V9Question> questions;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        V9QuestionsStepStyle questionsStepStyle = solvingData.getQuestionsStepStyle();
        if (questionsStepStyle != null && (data3 = questionsStepStyle.getData()) != null && (questions = data3.getQuestions()) != null) {
            Iterator it = questions.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                V9Question v9Question = (V9Question) next;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", v9Question.getNumber() != null ? "q_" + v9Question.getNumber() + "_" + i : CampaignEx.JSON_KEY_AD_Q + i);
                Object title = v9Question.getTitle();
                if (title == null && (title = v9Question.getNumber()) == null) {
                    title = "Question " + i2;
                }
                jSONObject2.put(CampaignEx.JSON_KEY_TITLE, title);
                jSONObject2.put(TtmlNode.TAG_BODY, title);
                JSONArray jSONArray2 = new JSONArray();
                List<V9Step> steps = v9Question.getSteps();
                if (steps != null) {
                    Iterator it2 = steps.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        V9Step v9Step = (V9Step) next2;
                        Pair<String, String> pairY = y(v9Step);
                        String str = (String) pairY.component1();
                        Iterator it3 = it;
                        String str2 = (String) pairY.component2();
                        Iterator it4 = it2;
                        String str3 = v9Step.getNumber() != null ? "step_" + v9Step.getNumber() + "_" + i + "_" + i3 : "step_" + i + "_" + i3;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("id", str3);
                        jSONObject3.put(CampaignEx.JSON_KEY_TITLE, str);
                        jSONObject3.put(TtmlNode.TAG_BODY, str2);
                        JSONArray jSONArray3 = new JSONArray();
                        jSONArray3.put(str2);
                        jSONObject3.put("contents", jSONArray3);
                        jSONArray2.put(jSONObject3);
                        i3 = i4;
                        i2 = i2;
                        it = it3;
                        it2 = it4;
                    }
                }
                jSONObject2.put("steps", jSONArray2);
                jSONArray.put(jSONObject2);
                i = i2;
                it = it;
            }
        }
        jSONObject.put("questions", jSONArray);
        V9FinalAnswer finalAnswer = solvingData.getFinalAnswer();
        String value = null;
        String string = (finalAnswer == null || (data2 = finalAnswer.getData()) == null || (content = data2.getContent()) == null) ? null : StringsKt.trim(content).toString();
        if (string == null) {
            string = "";
        }
        Regex regex = new Regex("<graph>(.*?)</graph>");
        MatchResult matchResultFind$default = Regex.find$default(regex, string, 0, 2, (Object) null);
        if (matchResultFind$default != null) {
            MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
            value = matchGroup != null ? matchGroup.getValue() : null;
            string = StringsKt.trim(regex.replace(string, "")).toString();
            LogUtils.INSTANCE.debugInfo("teXView4", "📚 [convertV9ToHistoryPayload] 检测到图表内容，长度=" + (value != null ? value.length() : 0));
        }
        jSONObject.put("finalAnswer", q(string));
        V9AnswerChemistryPic answerChemistryPic = solvingData.getAnswerChemistryPic();
        if (answerChemistryPic != null && (data = answerChemistryPic.getData()) != null) {
            JSONObject jSONObject4 = new JSONObject();
            Object placeholderImage = data.getPlaceholderImage();
            if (placeholderImage != null) {
                jSONObject4.put("placeholderImage", placeholderImage);
            }
            JSONArray jSONArray4 = new JSONArray();
            List<String> contentImages = data.getContentImages();
            if (contentImages != null) {
                for (String str4 : contentImages) {
                    if (!StringsKt.isBlank(str4)) {
                        jSONArray4.put(str4);
                    }
                }
            }
            jSONObject4.put("contentImages", jSONArray4);
            jSONObject.put("answerChemistryPic", jSONObject4);
        }
        if (value != null) {
            Context context = getContext();
            if (context != null) {
                int dp = context.getResources().getDisplayMetrics().widthPixels - NumberExtKt.getDp(48);
                String language = LanguageUtil.INSTANCE.getLanguage();
                String andBuildGraphData$default = AppResolveDetailViewModelV2.parseAndBuildGraphData$default(App.INSTANCE.getAppResolveDetailViewModelV2(), "<graph>" + value + "</graph>", dp, dp, language, false, 16, null);
                if (andBuildGraphData$default != null) {
                    jSONObject.put("graphContent", new JSONObject(andBuildGraphData$default));
                    LogUtils.INSTANCE.debugInfo("teXView4", "📚 [convertV9ToHistoryPayload] 已构建完整 GraphData，包含 width=" + dp + ", language=" + language);
                } else {
                    jSONObject.put("graphContent", value);
                    LogUtils.INSTANCE.debugInfo("teXView4", "⚠️ [convertV9ToHistoryPayload] parseAndBuildGraphData 返回 null，使用原始 graphContent");
                }
            } else {
                jSONObject.put("graphContent", value);
                LogUtils.INSTANCE.debugInfo("teXView4", "⚠️ [convertV9ToHistoryPayload] context 为空，使用原始 graphContent");
            }
        }
        jSONObject.put("renderType", "HISTORY");
        return jSONObject;
    }

    public final void markUsageStart() {
        this.perfTracker.markUsageStart();
    }

    public final void n() {
        Callback callback;
        Callback callback2;
        if (this.compatModeEnabled.get() && this.pageLoaded.get() && this.isReady.get()) {
            CompatRenderRecoveryState.Payload payloadConsumePendingInit = this.compatRecoveryState.consumePendingInit();
            if (payloadConsumePendingInit != null) {
                evaluateJavascript("(function(){try{if(typeof window.initTexView==='function'){window.initTexView(JSON.parse(" + JSONObject.quote(payloadConsumePendingInit.getContent()) + "));}else{console.error('initTexView is unavailable');}}catch(e){console.error('renderCompatHistorySolveContent error',e);}})();", null);
                if (payloadConsumePendingInit.getMonitorDispatch() && (callback2 = this.callback) != null) {
                    callback2.onCompatSolveContentDispatched();
                }
            }
            CompatRenderRecoveryState.Payload payloadConsumePendingUpdate = this.compatRecoveryState.consumePendingUpdate();
            if (payloadConsumePendingUpdate != null) {
                String strQuote = JSONObject.quote(payloadConsumePendingUpdate.getContent());
                evaluateJavascript("(function(){try{if(typeof window.updateTexView==='function'){window.updateTexView(JSON.parse(" + strQuote + "));}else if(typeof window.initTexView==='function'){window.initTexView(JSON.parse(" + strQuote + "));}else{console.error('updateTexView/initTexView are unavailable');}}catch(e){console.error('renderCompatStreamSolveContent error',e);}})();", null);
                if (!payloadConsumePendingUpdate.getMonitorDispatch() || (callback = this.callback) == null) {
                    return;
                }
                callback.onCompatSolveContentDispatched();
            }
        }
    }

    public final void notifyStreamDone() {
        p("(function(){try{if(typeof window.setStreamDone==='function'){window.setStreamDone();}else{console.error('setStreamDone is unavailable');}}catch(e){console.error('notifyStreamDone error',e);}})();");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            onPause();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("teXView4", "onDetachedFromWindow error: " + e.getMessage());
        }
    }

    public final void onFragmentDestroyView() {
        if (isAttachedToWindow()) {
            w();
            LogUtils.INSTANCE.debugInfo("teXView4", "onFragmentDestroyView - WebView onDestroy called");
        }
    }

    public final void onFragmentPause() {
        if (isAttachedToWindow()) {
            onPause();
            LogUtils.INSTANCE.debugInfo("teXView4", "onFragmentPause - WebView onPause called");
        }
    }

    public final void onFragmentResume() {
        if (isAttachedToWindow()) {
            onResume();
            LogUtils.INSTANCE.debugInfo("teXView4", "onFragmentResume - WebView onResume called");
        }
    }

    public final void p(String script) {
        if (this.isReady.get()) {
            evaluateJavascript(script, null);
        } else {
            this.queue.add(script);
        }
    }

    public final String q(String finalAnswer) {
        if (finalAnswer.length() == 0) {
            return finalAnswer;
        }
        String strReplaceFirst$default = StringsKt.startsWith$default(finalAnswer, "\n", false, 2, (Object) null) ? StringsKt.replaceFirst$default(finalAnswer, "\n", "", false, 4, (Object) null) : finalAnswer;
        if (!StringsKt.contains$default(strReplaceFirst$default, "\n", false, 2, (Object) null)) {
            return finalAnswer;
        }
        List listSplit$default = StringsKt.split$default(strReplaceFirst$default, new String[]{"\n"}, false, 2, 2, (Object) null);
        if (listSplit$default.size() < 2) {
            return finalAnswer;
        }
        String str = (String) listSplit$default.get(0);
        String str2 = (String) listSplit$default.get(1);
        List listListOf = CollectionsKt.listOf(new String[]{"Final Answer", "final answer", "FINAL ANSWER", "最终答案", "答案", "Answer", "answer"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return finalAnswer;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith(StringsKt.trim(str).toString(), (String) it.next(), true)) {
                return StringsKt.trim(str2).toString();
            }
        }
        return finalAnswer;
    }

    public final void renderCompatHistorySolveContent(@NotNull JSONObject solveContent, boolean monitorDispatch) {
        Intrinsics.checkNotNullParameter(solveContent, "solveContent");
        this.isTypingRendering = true;
        CompatRenderRecoveryState compatRenderRecoveryState = this.compatRecoveryState;
        String string = solveContent.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        compatRenderRecoveryState.setPendingInit(string, monitorDispatch);
        n();
    }

    public final void renderCompatStreamSolveContent(@NotNull JSONObject solveContent, boolean monitorDispatch) {
        Intrinsics.checkNotNullParameter(solveContent, "solveContent");
        this.isTypingRendering = true;
        CompatRenderRecoveryState compatRenderRecoveryState = this.compatRecoveryState;
        String string = solveContent.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        compatRenderRecoveryState.setPendingUpdate(string, monitorDispatch);
        n();
    }

    public final void renderV9SolvingData(@NotNull V9SolvingData solvingData) {
        Intrinsics.checkNotNullParameter(solvingData, "solvingData");
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("teXView4", "📚 [renderV9SolvingData] 开始渲染 V9 数据");
        boolean z = true;
        this.isTypingRendering = true;
        try {
            JSONObject jSONObjectM = m(solvingData);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "history");
            jSONObject.put("payload", jSONObjectM);
            JSONArray jSONArrayOptJSONArray = jSONObjectM.optJSONArray("questions");
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            String strOptString = jSONObjectM.optString("finalAnswer");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (strOptString.length() <= 0) {
                z = false;
            }
            logUtils.debugInfo("teXView4", "📚 [renderV9SolvingData] 发送历史数据: questionsCount=" + length + ", hasFinalAnswer=" + z);
            applyEvent(jSONObject);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("teXView4", "❌ [renderV9SolvingData] 渲染失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void reportCurrentRenderState() {
        p("(function(){try{if(typeof window.reportCurrentRenderState==='function'){window.reportCurrentRenderState();}}catch(e){console.error('reportCurrentRenderState error',e);}})();");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void s(JSONObject payload) {
        Callback callback;
        Callback callback2;
        Callback callback3;
        Callback callback4;
        String strOptString = payload.optString("clickType");
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1569257016:
                    if (strOptString.equals("onUpgradeVipClick") && (callback = this.callback) != null) {
                        callback.onUpgradeVipClick();
                        return;
                    }
                    return;
                case -1408460145:
                    if (!strOptString.equals("askWhy")) {
                        return;
                    }
                    break;
                case -712882834:
                    if (!strOptString.equals("askMore")) {
                        return;
                    }
                    break;
                case -208322472:
                    if (strOptString.equals("otherClick")) {
                        u(payload);
                        return;
                    }
                    return;
                case 328712004:
                    if (strOptString.equals("copyContent") && (callback2 = this.callback) != null) {
                        String strOptString2 = payload.optString("content");
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() <= 0) {
                            strOptString2 = null;
                        }
                        String strOptString3 = payload.optString("id");
                        Intrinsics.checkNotNull(strOptString3);
                        callback2.onCopyText(strOptString, strOptString2, strOptString3.length() > 0 ? strOptString3 : null);
                        return;
                    }
                    return;
                case 662915520:
                    if (strOptString.equals("jumpGraph") && (callback3 = this.callback) != null) {
                        String strOptString4 = payload.optString("card_status");
                        if (strOptString4.length() == 0) {
                            strOptString4 = payload.optString("status");
                        }
                        if (strOptString4.length() == 0) {
                            strOptString4 = "success";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "ifEmpty(...)");
                        callback3.onVideoEntryClick(strOptString4);
                        return;
                    }
                    return;
                case 1811982879:
                    if (strOptString.equals("copyFinalAnswer") && (callback4 = this.callback) != null) {
                        String strOptString5 = payload.optString("content");
                        Intrinsics.checkNotNull(strOptString5);
                        if (strOptString5.length() <= 0) {
                            strOptString5 = null;
                        }
                        callback4.onCopyText(strOptString, strOptString5, null);
                        return;
                    }
                    return;
                default:
                    return;
            }
            String strOptString6 = payload.optString("stepTitle");
            Intrinsics.checkNotNull(strOptString6);
            if (strOptString6.length() <= 0) {
                strOptString6 = null;
            }
            String strOptString7 = payload.optString("stepContent");
            Intrinsics.checkNotNull(strOptString7);
            String str = strOptString7.length() > 0 ? strOptString7 : null;
            Integer numValueOf = Integer.valueOf(payload.optInt("questionNumber", -1));
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            Integer numValueOf2 = Integer.valueOf(payload.optInt("stepNumber", -1));
            if (numValueOf2.intValue() < 0) {
                numValueOf2 = null;
            }
            Callback callback5 = this.callback;
            if (callback5 != null) {
                callback5.onH5StepAsk(strOptString, strOptString6, str, num, numValueOf2);
            }
        }
    }

    public final void scrollBy(int deltaY) {
        p("window.TexV4 && window.TexV4.scrollBy(" + deltaY + ");");
        LogUtils.INSTANCE.debugInfo("teXView4", "scrollBy: 调用JS滚动距离=" + deltaY);
    }

    public final void scrollToBottom(boolean force) {
        p("window.TexV4 && window.TexV4.scrollToBottom();");
        LogUtils.INSTANCE.debugInfo("teXView4", "scrollToBottom: 调用JS滚动到底部");
    }

    public final void scrollToTop() {
        p("window.TexV4 && window.TexV4.scrollToTop();");
        LogUtils.INSTANCE.debugInfo("teXView4", "scrollToTop: 调用JS滚动到顶部");
    }

    public final void selectAnnotation(@NotNull String annoId, boolean shouldScroll) {
        Intrinsics.checkNotNullParameter(annoId, "annoId");
        if (StringsKt.isBlank(annoId)) {
            return;
        }
        p("(function(){if(typeof window.selectAnnotation==='function'){window.selectAnnotation(" + JSONObject.quote(annoId) + "," + shouldScroll + ");}})();");
        LogUtils.INSTANCE.debugInfo("teXView4", "selectAnnotation: annoId=" + annoId + ", shouldScroll=" + shouldScroll);
    }

    public final void setCallback(@Nullable Callback callback) {
        this.callback = callback;
    }

    public final void setI18nStrings(@NotNull Map<String, String> i18nStrings) {
        Intrinsics.checkNotNullParameter(i18nStrings, "i18nStrings");
        String string = new JSONObject(i18nStrings).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        p("window.TexV4 && window.TexV4.setI18nStrings(" + string + ");");
        LogUtils.INSTANCE.debugInfo("teXView4", "setI18nStrings: " + string);
    }

    public final void setTypingRendering(boolean z) {
        this.isTypingRendering = z;
    }

    public final void showFinalAnswerBreathingLight() {
        p("window.TexV4 && window.TexV4.showFinalAnswerBreathingLight();");
        LogUtils.INSTANCE.debugInfo("teXView4", "showFinalAnswerBreathingLight: 调用 WebView 显示呼吸灯");
    }

    public final void stopFinalAnswerBreathingLight() {
        p("window.TexV4 && window.TexV4.stopFinalAnswerBreathingLight();");
        LogUtils.INSTANCE.debugInfo("teXView4", "stopFinalAnswerBreathingLight: 调用 WebView 停止呼吸灯");
    }

    public final void t(JSONObject payload) {
        Callback callback;
        Callback callback2;
        Callback callback3;
        String strOptString = payload.optString("action");
        String strOptString2 = payload.optString("containerId");
        String strOptString3 = payload.optString("scriptContent");
        LogUtils.INSTANCE.debugInfo("teXView4", "[TeXViewH5Bridge] onTap action=" + strOptString + " containerId=" + strOptString2);
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode == -1219044215) {
                if (strOptString.equals("plotlyFullscreen") && (callback = this.callback) != null) {
                    Intrinsics.checkNotNull(strOptString2);
                    Intrinsics.checkNotNull(strOptString3);
                    callback.onPlotlyFullscreen(strOptString2, strOptString3);
                    return;
                }
                return;
            }
            if (iHashCode == -792089734) {
                if (strOptString.equals("jsxgraphFullscreen") && (callback2 = this.callback) != null) {
                    Intrinsics.checkNotNull(strOptString2);
                    Intrinsics.checkNotNull(strOptString3);
                    callback2.onJsxGraphFullscreen(strOptString2, strOptString3);
                    return;
                }
                return;
            }
            if (iHashCode == 1374287046 && strOptString.equals("legacyGeogebraFullscreen") && (callback3 = this.callback) != null) {
                String strOptString4 = payload.optString("graphDataForFullScreen");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                callback3.onGraphFullScreenClick(strOptString4);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void u(JSONObject payload) {
        Callback callback;
        Callback callback2;
        Callback callback3;
        String strOptString;
        Callback callback4;
        Callback callback5;
        Callback callback6;
        Callback callback7;
        Callback callback8;
        Callback callback9;
        Callback callback10;
        Callback callback11;
        String strOptString2 = payload.optString("type");
        if (strOptString2 != null) {
            switch (strOptString2.hashCode()) {
                case -2012653269:
                    if (strOptString2.equals("illustrationFullscreen")) {
                        String strOptString3 = payload.optString("videoUrl");
                        if (strOptString3.length() == 0) {
                            strOptString3 = payload.optString("imageUrl");
                        }
                        Intrinsics.checkNotNull(strOptString3);
                        if (strOptString3.length() <= 0 || (callback = this.callback) == null) {
                            return;
                        }
                        callback.onIllustrationFullscreen(strOptString3);
                        return;
                    }
                    return;
                case -1642030921:
                    if (!strOptString2.equals("videoEntry")) {
                        return;
                    }
                    break;
                case -1328985826:
                    if (strOptString2.equals("openFollowUpHistory") && (callback2 = this.callback) != null) {
                        callback2.onAskHistoryClick();
                        return;
                    }
                    return;
                case -237220993:
                    if (strOptString2.equals("chemistryFullscreen")) {
                        String strOptString4 = payload.optString("imageUrl");
                        Intrinsics.checkNotNull(strOptString4);
                        if (strOptString4.length() <= 0 || (callback3 = this.callback) == null) {
                            return;
                        }
                        callback3.onChemistryFullscreen(strOptString4);
                        return;
                    }
                    return;
                case -191501435:
                    if (strOptString2.equals("feedback") && (strOptString = payload.optString("value")) != null) {
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode == -1127321188) {
                            if (strOptString.equals("fillSheet") && (callback4 = this.callback) != null) {
                                callback4.onHelpfulSolutionTellClick();
                                return;
                            }
                            return;
                        }
                        if (iHashCode == 747805177) {
                            if (!strOptString.equals("positive") || (callback5 = this.callback) == null) {
                                return;
                            }
                            callback5.onHelpfulSolutionYesClick();
                            return;
                        }
                        if (iHashCode == 921111605 && strOptString.equals("negative") && (callback6 = this.callback) != null) {
                            callback6.onHelpfulSolutionNoClick();
                            return;
                        }
                        return;
                    }
                    return;
                case 112202875:
                    if (!strOptString2.equals(MimeTypes.BASE_TYPE_VIDEO)) {
                        return;
                    }
                    break;
                case 355183145:
                    if (strOptString2.equals("tableFullscreen") && (callback7 = this.callback) != null) {
                        String strOptString5 = payload.optString("content");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        callback7.onTableFullscreen(strOptString5);
                        return;
                    }
                    return;
                case 401946999:
                    if (strOptString2.equals(QuestionStatusFieldMapper.MODULE_IMAGE_GALLERY) && payload.has("index") && (callback8 = this.callback) != null) {
                        int iOptInt = payload.optInt("index");
                        String strOptString6 = payload.optString("url");
                        Intrinsics.checkNotNull(strOptString6);
                        if (strOptString6.length() <= 0) {
                            strOptString6 = null;
                        }
                        callback8.onImageGalleryClick(iOptInt, strOptString6);
                        return;
                    }
                    return;
                case 424493560:
                    if (strOptString2.equals("illustrationDownload")) {
                        String strOptString7 = payload.optString("videoUrl");
                        if (strOptString7.length() == 0) {
                            strOptString7 = payload.optString("imageUrl");
                        }
                        Intrinsics.checkNotNull(strOptString7);
                        if (strOptString7.length() <= 0 || (callback9 = this.callback) == null) {
                            return;
                        }
                        callback9.onIllustrationDownload(strOptString7);
                        return;
                    }
                    return;
                case 662915520:
                    if (!strOptString2.equals("jumpGraph")) {
                        return;
                    }
                    break;
                case 1513333305:
                    if (strOptString2.equals("chemistryCopy")) {
                        String strOptString8 = payload.optString("imageUrl");
                        Intrinsics.checkNotNull(strOptString8);
                        if (strOptString8.length() <= 0 || (callback10 = this.callback) == null) {
                            return;
                        }
                        callback10.onChemistryCopy(strOptString8);
                        return;
                    }
                    return;
                case 1798613322:
                    if (strOptString2.equals("annoSelect")) {
                        String strOptString9 = payload.optString("annoId");
                        Intrinsics.checkNotNull(strOptString9);
                        if (strOptString9.length() <= 0 || (callback11 = this.callback) == null) {
                            return;
                        }
                        callback11.onAnnotationSelected(strOptString9);
                        return;
                    }
                    return;
                default:
                    return;
            }
            Callback callback12 = this.callback;
            if (callback12 != null) {
                String strOptString10 = payload.optString("card_status");
                if (strOptString10.length() == 0) {
                    strOptString10 = payload.optString("status");
                }
                if (strOptString10.length() == 0) {
                    strOptString10 = "success";
                }
                Intrinsics.checkNotNullExpressionValue(strOptString10, "ifEmpty(...)");
                callback12.onVideoEntryClick(strOptString10);
            }
        }
    }

    public final void updateDarkMode(boolean isDark) {
        p("window.TexV4 && window.TexV4.setDarkMode(" + isDark + ");");
    }

    public final void updateHelpfulSolutionFeedback(@NotNull String feedback) throws JSONException {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        if (this.compatModeEnabled.get()) {
            evaluateJavascript("(function(){if(typeof window.setFeedbackState==='function'){window.setFeedbackState(" + JSONObject.quote(feedback) + ");}})();", null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "helpful_solution_update");
            jSONObject.put("feedback", feedback);
            applyEvent(jSONObject);
        }
        LogUtils.INSTANCE.debugInfo("teXView4", "updateHelpfulSolutionFeedback: feedback=" + feedback + ", compatMode=" + this.compatModeEnabled.get());
    }

    public final void v() {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zIsDarkMode = appearanceManager.isDarkMode(context);
        this.perfTracker.onLoadStart();
        loadUrl("file:///android_asset/flutter_tex/js/texview_v4/TeXView.html?isDark=" + zIsDarkMode + "&debug=" + AppConstantInfo.INSTANCE.isDebug());
    }

    public final void w() {
        try {
            this.perfTracker.cancel();
            TeXViewMonitor.INSTANCE.onWebViewDestroy(this);
            try {
                clearFocus();
                evaluateJavascript("if(window.getSelection){window.getSelection().removeAllRanges();}", null);
            } catch (Throwable unused) {
            }
            this.queue.clear();
            getSettings().setJavaScriptEnabled(false);
            stopLoading();
            clearFormData();
            clearHistory();
            destroy();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("teXView4", "removeView error: " + e.getMessage());
        }
    }

    public final void x(WebView view, String url) {
        if (this.pageLoaded.get()) {
            return;
        }
        this.pageLoaded.set(true);
        if (view != null && url != null) {
            TeXViewMonitor.INSTANCE.onPageFinished(view, url);
        }
        this.perfTracker.onPageFinished();
    }

    public final Pair<String, String> y(V9Step step) {
        String title = step.getTitle();
        String string = title != null ? StringsKt.trim(title).toString() : null;
        if (string == null) {
            string = "";
        }
        String content = step.getContent();
        String string2 = content != null ? StringsKt.trim(content).toString() : null;
        String str = string2 == null ? "" : string2;
        if (string.length() > 0) {
            return new Pair<>(string, str);
        }
        if (str.length() <= 0 || !StringsKt.contains$default(str, "\n", false, 2, (Object) null)) {
            return new Pair<>("", str);
        }
        List listSplit$default = StringsKt.split$default(str, new String[]{"\n"}, false, 2, 2, (Object) null);
        return new Pair<>(StringsKt.trim((String) listSplit$default.get(0)).toString(), listSplit$default.size() > 1 ? StringsKt.trim((String) listSplit$default.get(1)).toString() : "");
    }

    public final void z() {
        try {
            this.perfTracker.cancel();
            TeXViewMonitor.INSTANCE.onWebViewDestroy(this);
            this.queue.clear();
            stopLoading();
            clearFormData();
            clearHistory();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("teXView4", "reset after renderer gone error: " + e.getMessage());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV4(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TeXViewV4(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV4(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isTypingRendering = true;
        this.pageLoaded = new AtomicBoolean(false);
        this.isReady = new AtomicBoolean(false);
        this.queue = new ConcurrentLinkedQueue<>();
        this.compatPageLoaded = new AtomicBoolean(false);
        this.compatModeEnabled = new AtomicBoolean(false);
        this.compatRecoveryState = new CompatRenderRecoveryState(0, 1, null);
        this.perfTracker = new TeXViewPerfTracker(false);
        B(this, false, 1, null);
        this.scrollIsAtTop = true;
    }

    /* JADX INFO: compiled from: TeXViewV4.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J8\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J=\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010&J$\u0010'\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000bH\u0016J\u0018\u0010/\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000bH\u0016J\u0010\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u000bH\u0016J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u000bH\u0016J\u0010\u00104\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u000bH\u0016J\u0010\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000bH\u0016J\u001a\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u000bH\u0016J\u0018\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020>H\u0016J\u001c\u0010?\u001a\u00020\u00032\b\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010A\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020>H\u0016J\b\u0010G\u001a\u00020\u0003H\u0016¨\u0006H"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewV4$Callback;", "", "onReady", "", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "onUpgradeVipClick", "onHelpfulSolutionYesClick", "onHelpfulSolutionNoClick", "onHelpfulSolutionTellClick", "onAskHistoryClick", "onGraphTypingComplete", "onGraphLoadError", "onGraphFullScreenClick", "graphDataJson", "onHelpfulSolutionVisible", "onPageFinished", "onH5StepAsk", "clickType", "stepTitle", "stepContent", "questionNumber", "stepNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "onCopyText", "id", "onChemistryCopy", "imageUrl", "onChemistryFullscreen", "onJsxGraphFullscreen", "containerId", "scriptContent", "onPlotlyFullscreen", "onTableFullscreen", "tableHtml", "onIllustrationDownload", "url", "onIllustrationFullscreen", "onVideoEntryClick", "cardStatus", "onImageGalleryClick", "index", "onAnnotationSelected", "annoId", "onScrollToOffset", "top", "animated", "", "onSectionTabClick", "tabKey", "tabTitle", "onH5Analytics", "payload", "Lorg/json/JSONObject;", "onRenderProcessGone", "didCrash", "onCompatSolveContentDispatched", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onAnnotationSelected(@NotNull String annoId);

        void onAskHistoryClick();

        void onChemistryCopy(@NotNull String imageUrl);

        void onChemistryFullscreen(@NotNull String imageUrl);

        void onCompatSolveContentDispatched();

        void onCopyText(@NotNull String clickType, @Nullable String content, @Nullable String id);

        void onGraphFullScreenClick(@NotNull String graphDataJson);

        void onGraphLoadError();

        void onGraphTypingComplete();

        void onH5Analytics(@NotNull JSONObject payload);

        void onH5StepAsk(@NotNull String clickType, @Nullable String stepTitle, @Nullable String stepContent, @Nullable Integer questionNumber, @Nullable Integer stepNumber);

        void onHeightChange(int height);

        void onHelpfulSolutionNoClick();

        void onHelpfulSolutionTellClick();

        void onHelpfulSolutionVisible();

        void onHelpfulSolutionYesClick();

        void onIllustrationDownload(@NotNull String url);

        void onIllustrationFullscreen(@NotNull String url);

        void onImageGalleryClick(int index, @Nullable String url);

        void onJsxGraphFullscreen(@NotNull String containerId, @NotNull String scriptContent);

        void onPageFinished();

        void onPlotlyFullscreen(@NotNull String containerId, @NotNull String scriptContent);

        void onReAnswerClick();

        void onReady();

        void onRenderProcessGone(boolean didCrash);

        void onScrollToOffset(int top, boolean animated);

        void onSectionTabClick(@Nullable String tabKey, @Nullable String tabTitle);

        void onStepAsk(@Nullable String qid, @Nullable String stepId, @Nullable String title, @Nullable String content, int stepHeight);

        void onStepAskClick(@Nullable String titleStepId, @Nullable String titleContent, @Nullable String contentStepId);

        void onStepComplete();

        void onTableFullscreen(@NotNull String tableHtml);

        void onTypingComplete();

        void onUpgradeVipClick();

        void onVideoEntryClick(@NotNull String cardStatus);

        /* JADX INFO: compiled from: TeXViewV4.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onAnnotationSelected(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "annoId");
            }

            public static void onChemistryCopy(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "imageUrl");
            }

            public static void onChemistryFullscreen(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "imageUrl");
            }

            public static void onCopyText(@NotNull Callback callback, @NotNull String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(str, "clickType");
            }

            public static void onGraphFullScreenClick(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "graphDataJson");
            }

            public static void onH5Analytics(@NotNull Callback callback, @NotNull JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(jSONObject, "payload");
            }

            public static void onH5StepAsk(@NotNull Callback callback, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2) {
                Intrinsics.checkNotNullParameter(str, "clickType");
            }

            public static void onIllustrationDownload(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "url");
            }

            public static void onIllustrationFullscreen(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "url");
            }

            public static void onJsxGraphFullscreen(@NotNull Callback callback, @NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "containerId");
                Intrinsics.checkNotNullParameter(str2, "scriptContent");
            }

            public static void onPlotlyFullscreen(@NotNull Callback callback, @NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "containerId");
                Intrinsics.checkNotNullParameter(str2, "scriptContent");
            }

            public static void onTableFullscreen(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "tableHtml");
            }

            public static void onVideoEntryClick(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "cardStatus");
            }

            public static void onAskHistoryClick(@NotNull Callback callback) {
            }

            public static void onCompatSolveContentDispatched(@NotNull Callback callback) {
            }

            public static void onGraphLoadError(@NotNull Callback callback) {
            }

            public static void onGraphTypingComplete(@NotNull Callback callback) {
            }

            public static void onHelpfulSolutionNoClick(@NotNull Callback callback) {
            }

            public static void onHelpfulSolutionTellClick(@NotNull Callback callback) {
            }

            public static void onHelpfulSolutionVisible(@NotNull Callback callback) {
            }

            public static void onHelpfulSolutionYesClick(@NotNull Callback callback) {
            }

            public static void onPageFinished(@NotNull Callback callback) {
            }

            public static void onReAnswerClick(@NotNull Callback callback) {
            }

            public static void onReady(@NotNull Callback callback) {
            }

            public static void onStepComplete(@NotNull Callback callback) {
            }

            public static void onTypingComplete(@NotNull Callback callback) {
            }

            public static void onUpgradeVipClick(@NotNull Callback callback) {
            }

            public static void onHeightChange(@NotNull Callback callback, int i) {
            }

            public static void onRenderProcessGone(@NotNull Callback callback, boolean z) {
            }

            public static void onImageGalleryClick(@NotNull Callback callback, int i, @Nullable String str) {
            }

            public static void onScrollToOffset(@NotNull Callback callback, int i, boolean z) {
            }

            public static void onSectionTabClick(@NotNull Callback callback, @Nullable String str, @Nullable String str2) {
            }

            public static void onStepAskClick(@NotNull Callback callback, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            }

            public static void onStepAsk(@NotNull Callback callback, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i) {
            }
        }
    }
}
