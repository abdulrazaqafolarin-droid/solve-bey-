package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.dokit.H5DevServerConfig;
import com.mathsolvenow.panda.ui.main.aitutor.AITutorAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXViewV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0003\u007f\u0080\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\fJ#\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\fJ\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010\fJ\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\fJ\r\u0010.\u001a\u00020\n¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\nH\u0014¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\nH\u0014¢\u0006\u0004\b0\u0010\fJ\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010\fJ\u0015\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u000e¢\u0006\u0004\b3\u0010\u0011J\u0015\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0017¢\u0006\u0004\b5\u0010%J\u001d\u00106\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b6\u00107J\u001d\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b9\u00107J\u001d\u0010:\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b:\u00107J\u0015\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u0017¢\u0006\u0004\b<\u0010%J\u001d\u0010=\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b=\u00107J'\u0010?\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010>\u001a\u00020\u000e¢\u0006\u0004\b?\u0010@J\u001f\u0010B\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010A\u001a\u00020\u000e¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u000e¢\u0006\u0004\bE\u0010\u0011J\r\u0010F\u001a\u00020\n¢\u0006\u0004\bF\u0010\fJ\r\u0010G\u001a\u00020\u000e¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\n2\b\b\u0002\u0010I\u001a\u00020\u000e¢\u0006\u0004\bJ\u0010\u0011J\r\u0010K\u001a\u00020\n¢\u0006\u0004\bK\u0010\fJ\u0015\u0010M\u001a\u00020\n2\u0006\u0010L\u001a\u00020\u0006¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u000e¢\u0006\u0004\bP\u0010\u0011J\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010\u0011R$\u0010Z\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010]\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010H\"\u0004\b^\u0010\u0011R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010aR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00170d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010eR\u0014\u0010i\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010hR\u0016\u0010j\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\\R\u0016\u0010k\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\\R\u0016\u0010l\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\\R\u0016\u0010o\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010nR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010nR\u0016\u0010q\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\\R\u0014\u0010t\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010\\R\u0016\u0010w\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\\R\u0014\u0010{\u001a\u00020x8\u0002X\u0082D¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010}¨\u0006\u0081\u0001"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewV3;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "o", "()V", "i", "", "disallow", "u", "(Z)V", CampaignEx.JSON_KEY_AD_Q, CampaignEx.JSON_KEY_AD_R, "t", "s", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "url", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "content", "isInit", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Z)Lorg/json/JSONObject;", "f", "j", "e", "script", "h", "(Ljava/lang/String;)V", "g", CampaignEx.JSON_KEY_AD_K, "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onFragmentResume", "onFragmentPause", "onFragmentDestroyView", "onAttachedToWindow", "onDetachedFromWindow", "clear", "isDark", "updateDarkMode", "messageId", "createSimpleMessage", "appendSimpleMessageContent", "(Ljava/lang/String;Ljava/lang/String;)V", "baseId", "appendContentWithAutoSegment", "renderHistoryWithSegments", "segmentId", "createSegment", "appendSegmentContent", "forceRecreate", "renderSimpleMessage", "(Ljava/lang/String;Ljava/lang/String;Z)V", "forceInit", "renderMarkdownThinking", "(Ljava/lang/String;Z)V", "enabled", "setAutoScrollEnabled", "resetAutoScroll", "isAutoScrollEnabled", "()Z", "force", "scrollToBottom", "scrollToTop", "deltaY", "scrollBy", "(I)V", "selfTouch", "setSelfTouchEvent", "disallowIntercept", "requestDisallowInterceptTouchEvent", "Lcom/mathsolvenow/panda/app/util/TeXViewV3$Callback;", "a", "Lcom/mathsolvenow/panda/app/util/TeXViewV3$Callback;", "getCallback", "()Lcom/mathsolvenow/panda/app/util/TeXViewV3$Callback;", "setCallback", "(Lcom/mathsolvenow/panda/app/util/TeXViewV3$Callback;)V", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isTypingRendering", "setTypingRendering", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageLoaded", "isReady", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queue", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "renderNonce", "isWebViewPaused", "autoScrollEnabled", "markdownInitialized", "", "F", "touchStartX", "touchStartY", "shouldInterceptVertical", "m", "I", "minScrollDistance", "n", "isSelfTouch", "hasNotifyUserScroll", "", TtmlNode.TAG_P, "J", "scrollNotifyDebounceMs", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "scrollNotifyRunnable", "Companion", "Callback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
@SourceDebugExtension({"SMAP\nTeXViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeXViewV3.kt\ncom/mathsolvenow/panda/app/util/TeXViewV3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,771:1\n1#2:772\n*E\n"})
public final class TeXViewV3 extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Callback callback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isTypingRendering;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pageLoaded;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isReady;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<String> queue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong renderNonce;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isWebViewPaused;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean autoScrollEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean markdownInitialized;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float touchStartX;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float touchStartY;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean shouldInterceptVertical;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int minScrollDistance;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isSelfTouch;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean hasNotifyUserScroll;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final long scrollNotifyDebounceMs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Runnable scrollNotifyRunnable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV3(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void m(TeXViewV3 teXViewV3) {
        teXViewV3.e();
    }

    public static final void n(TeXViewV3 teXViewV3) {
        teXViewV3.isTypingRendering = false;
    }

    public static final void p(TeXViewV3 teXViewV3) {
        teXViewV3.hasNotifyUserScroll = false;
    }

    public static /* synthetic */ void renderMarkdownThinking$default(TeXViewV3 teXViewV3, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        teXViewV3.renderMarkdownThinking(str, z);
    }

    public static /* synthetic */ void renderSimpleMessage$default(TeXViewV3 teXViewV3, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        teXViewV3.renderSimpleMessage(str, str2, z);
    }

    public static /* synthetic */ void scrollToBottom$default(TeXViewV3 teXViewV3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        teXViewV3.scrollToBottom(z);
    }

    public final void appendContentWithAutoSegment(@NotNull String baseId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(baseId, "baseId");
        Intrinsics.checkNotNullParameter(content, "content");
        renderMarkdownThinking$default(this, content, false, 2, null);
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "appendContentWithAutoSegment: baseId=" + baseId + ", contentLength=" + content.length());
    }

    public final void appendSegmentContent(@NotNull String segmentId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(segmentId, "segmentId");
        Intrinsics.checkNotNullParameter(content, "content");
        renderMarkdownThinking$default(this, content, false, 2, null);
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "appendSegmentContent: segmentId=" + segmentId + ", contentLength=" + content.length());
    }

    public final void appendSimpleMessageContent(@NotNull String messageId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(content, "content");
        renderMarkdownThinking$default(this, content, false, 2, null);
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "appendSimpleMessageContent: messageId=" + messageId + ", contentLength=" + content.length());
    }

    public final void clear() {
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "🧹 [clear] 清空H5内容");
        this.isTypingRendering = false;
        this.markdownInitialized = false;
        renderMarkdownThinking("", true);
    }

    public final void createSegment(@NotNull String segmentId) {
        Intrinsics.checkNotNullParameter(segmentId, "segmentId");
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "createSegment: segmentId=" + segmentId);
    }

    public final void createSimpleMessage(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "createSimpleMessage: messageId=" + messageId);
    }

    public final JSONObject d(String content, boolean isInit) throws JSONException {
        long jIncrementAndGet = isInit ? this.renderNonce.incrementAndGet() : RangesKt.coerceAtLeast(this.renderNonce.get(), 1L);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("markdown", content);
        JSONObject jSONObject2 = new JSONObject();
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        jSONObject2.put("darkMode", appearanceManager.isDarkMode(context));
        jSONObject2.put("renderNonce", jIncrementAndGet);
        LanguageUtil languageUtil = LanguageUtil.INSTANCE;
        jSONObject2.put("uiLanguage", languageUtil.getLanguage());
        jSONObject2.put("language", languageUtil.getLanguage());
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        jSONObject2.put("containerWidth", numValueOf != null ? numValueOf.intValue() : getResources().getDisplayMetrics().widthPixels);
        jSONObject2.put("isFullscreen", false);
        jSONObject2.put("fixedHeightScroll", true);
        Unit unit = Unit.INSTANCE;
        jSONObject.put("meta", jSONObject2);
        return jSONObject;
    }

    public final void e() {
        if (canScrollVertically(1)) {
            return;
        }
        Callback callback = this.callback;
        if (callback != null) {
            callback.onScrollBoundaryChanged(!canScrollVertically(-1), true);
        }
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "📜 [Scroll] 检测到在底部，通知回调");
    }

    public final void f() {
        if (this.autoScrollEnabled) {
            this.autoScrollEnabled = false;
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "autoScrollEnabled -> false (user scroll detected)");
        }
    }

    public final void g() {
        while (true) {
            String strPoll = this.queue.poll();
            if (strPoll == null) {
                return;
            } else {
                evaluateJavascript(strPoll, null);
            }
        }
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    public final void h(String script) {
        if (this.isReady.get()) {
            evaluateJavascript(script, null);
        } else {
            this.queue.add(script);
        }
    }

    public final void i() {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = "platform=android&isDark=" + appearanceManager.isDarkMode(context) + "&debug=" + AppConstantInfo.INSTANCE.isDebug();
        String strDevUrlOrNull = H5DevServerConfig.INSTANCE.devUrlOrNull("markdown-renderer.html", str);
        if (strDevUrlOrNull == null) {
            strDevUrlOrNull = "file:///android_asset/flutter_tex/js/markdown/markdown-renderer.html?" + str;
        }
        loadUrl(strDevUrlOrNull);
    }

    /* JADX INFO: renamed from: isAutoScrollEnabled, reason: from getter */
    public final boolean getAutoScrollEnabled() {
        return this.autoScrollEnabled;
    }

    /* JADX INFO: renamed from: isTypingRendering, reason: from getter */
    public final boolean getIsTypingRendering() {
        return this.isTypingRendering;
    }

    public final void j() {
        if (this.hasNotifyUserScroll) {
            return;
        }
        this.hasNotifyUserScroll = true;
        postDelayed(this.scrollNotifyRunnable, this.scrollNotifyDebounceMs);
        Callback callback = this.callback;
        if (callback != null) {
            callback.onUserScrollContent();
        }
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "📜 [Scroll] 用户滑动内容，触发回调");
    }

    public final void k() {
        try {
            TeXViewMonitor.INSTANCE.onWebViewDestroy(this);
            this.queue.clear();
            getSettings().setJavaScriptEnabled(false);
            stopLoading();
            clearFormData();
            clearHistory();
            destroy();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "removeView error: " + e.getMessage());
        }
    }

    public final void l(WebView view, String url) {
        if (this.pageLoaded.get()) {
            return;
        }
        this.pageLoaded.set(true);
        if (view == null || url == null) {
            return;
        }
        TeXViewMonitor.INSTANCE.onPageFinished(view, url);
    }

    public final void o() {
        this.pageLoaded.set(false);
        this.isReady.set(false);
        this.markdownInitialized = false;
        s();
        t();
        r();
        q();
        i();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "onAttachedToWindow - isPaused=" + this.isWebViewPaused);
        if (this.isWebViewPaused) {
            return;
        }
        try {
            onResume();
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "onAttachedToWindow - WebView onResume called（同步状态）");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "onAttachedToWindow onResume error: " + e.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "onDetachedFromWindow - isPaused=" + this.isWebViewPaused);
    }

    public final void onFragmentDestroyView() {
        if (isAttachedToWindow()) {
            k();
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "onFragmentDestroyView - WebView onDestroy called");
        }
    }

    public final void onFragmentPause() {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "onFragmentPause - isAttached=" + isAttachedToWindow());
        this.isWebViewPaused = true;
        if (!isAttachedToWindow()) {
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "onFragmentPause - 跳过（未 attach）");
            return;
        }
        try {
            onPause();
            logUtils.debugInfo("TeXViewV3", "onFragmentPause - WebView onPause called");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "onFragmentPause error: " + e.getMessage());
        }
    }

    public final void onFragmentResume() {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "onFragmentResume - isAttached=" + isAttachedToWindow() + ", isPaused=" + this.isWebViewPaused);
        this.isWebViewPaused = false;
        if (!isAttachedToWindow()) {
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "onFragmentResume - 跳过（未 attach），将在 onAttachedToWindow 时恢复");
            return;
        }
        try {
            onResume();
            logUtils.debugInfo("TeXViewV3", "onFragmentResume - WebView onResume called");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "onFragmentResume error: " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.touchStartX = event.getX();
            this.touchStartY = event.getY();
            this.shouldInterceptVertical = false;
            requestDisallowInterceptTouchEvent(this.isSelfTouch);
        } else if (action == 1) {
            this.shouldInterceptVertical = false;
            u(this.isSelfTouch);
            removeCallbacks(this.scrollNotifyRunnable);
            this.hasNotifyUserScroll = false;
            post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.h1
                @Override // java.lang.Runnable
                public final void run() {
                    TeXViewV3.m(this.a);
                }
            });
        } else if (action == 2) {
            float fAbs = Math.abs(event.getX() - this.touchStartX);
            float fAbs2 = Math.abs(event.getY() - this.touchStartY);
            if (fAbs2 > fAbs && fAbs2 > this.minScrollDistance) {
                boolean z = event.getY() - this.touchStartY > 0.0f;
                boolean z2 = (!z || canScrollVertically(-1)) && (z || canScrollVertically(1));
                this.shouldInterceptVertical = z2;
                u(z2 || this.isSelfTouch);
                if (this.shouldInterceptVertical) {
                    f();
                    j();
                }
            } else if (fAbs > this.minScrollDistance) {
                f();
                this.shouldInterceptVertical = true;
                u(true);
            }
        } else if (action == 3) {
            this.shouldInterceptVertical = false;
            u(this.isSelfTouch);
            removeCallbacks(this.scrollNotifyRunnable);
            this.hasNotifyUserScroll = false;
            post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.h1
                @Override // java.lang.Runnable
                public final void run() {
                    TeXViewV3.m(this.a);
                }
            });
        }
        return super.onTouchEvent(event);
    }

    public final void q() {
        addJavascriptInterface(new TeXViewV3$setupJavascriptInterface$1(this), "TeXViewH5Bridge");
    }

    public final void r() {
        setWebChromeClient(new WebChromeClient() { // from class: com.mathsolvenow.panda.app.util.TeXViewV3$setupWebChromeClient$1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                String strMessage = consoleMessage.message();
                LogUtils.INSTANCE.debugInfo("TeXViewV3", "[Console][" + messageLevel + "] " + strMessage);
                if (messageLevel != ConsoleMessage.MessageLevel.ERROR) {
                    return true;
                }
                FirebaseLogger.INSTANCE.logEvent("texView_console_error", MapsKt.mapOf(TuplesKt.to("error", strMessage)));
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "[onProgressChanged] newProgress:[" + newProgress + "]");
                if (newProgress == 100) {
                    TeXViewV3 teXViewV3 = this.a;
                    teXViewV3.l(view, teXViewV3.getUrl());
                }
            }
        });
    }

    public final void renderHistoryWithSegments(@NotNull String baseId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(baseId, "baseId");
        Intrinsics.checkNotNullParameter(content, "content");
        renderMarkdownThinking(content, true);
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "renderHistoryWithSegments: baseId=" + baseId + ", contentLength=" + content.length());
    }

    public final void renderMarkdownThinking(@NotNull String content, boolean forceInit) {
        Intrinsics.checkNotNullParameter(content, "content");
        boolean z = forceInit || !this.markdownInitialized;
        if (z) {
            this.markdownInitialized = true;
        }
        this.isTypingRendering = true;
        String string = d(content, z).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strQuote = JSONObject.quote(string);
        String str = z ? "initMarkdownRenderer" : "updateMarkdownRenderer";
        h("(function(){try{if(typeof window." + str + "==='function'){window." + str + "(JSON.parse(" + strQuote + "));}}catch(e){console.error('" + str + " error', e);}})();");
        postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.i1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3.n(this.a);
            }
        }, 120L);
    }

    public final void renderSimpleMessage(@NotNull String messageId, @NotNull String content, boolean forceRecreate) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(content, "content");
        renderMarkdownThinking(content, forceRecreate);
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "renderSimpleMessage: messageId=" + messageId + ", contentLength=" + content.length() + ", forceRecreate=" + forceRecreate);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        if (this.isSelfTouch) {
            super.requestDisallowInterceptTouchEvent(true);
        } else {
            super.requestDisallowInterceptTouchEvent(disallowIntercept);
        }
    }

    public final void resetAutoScroll() {
        if (this.autoScrollEnabled) {
            return;
        }
        this.autoScrollEnabled = true;
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "resetAutoScroll -> true");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void s() {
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
        canScrollVertically(-1);
    }

    public final void scrollBy(int deltaY) {
        h(StringsKt.trimIndent("\n            (function(){\n              var host = document.scrollingElement || document.documentElement || document.body;\n              if (!host) return;\n              host.scrollTop = host.scrollTop + " + deltaY + ";\n              window.scrollTo(0, host.scrollTop);\n            })();\n        "));
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "scrollBy: 调用JS滚动距离=" + deltaY);
    }

    public final void scrollToBottom(boolean force) {
        if (!force && !this.autoScrollEnabled) {
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "scrollToBottom skipped, autoScrollEnabled=false");
        } else {
            h("(function(){\n  var host = document.scrollingElement || document.documentElement || document.body;\n  if (!host) return;\n  window.requestAnimationFrame(function(){\n    host.scrollTop = host.scrollHeight;\n    window.scrollTo(0, host.scrollTop);\n  });\n})();");
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "scrollToBottom: 调用JS滚动到底部");
        }
    }

    public final void scrollToTop() {
        h("(function(){\n  var host = document.scrollingElement || document.documentElement || document.body;\n  if (!host) return;\n  host.scrollTop = 0;\n  window.scrollTo(0, 0);\n})();");
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "scrollToTop: 调用JS滚动到顶部");
    }

    public final void setAutoScrollEnabled(boolean enabled) {
        this.autoScrollEnabled = enabled;
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "autoScrollEnabled -> " + enabled);
    }

    public final void setCallback(@Nullable Callback callback) {
        this.callback = callback;
    }

    public final void setSelfTouchEvent(boolean selfTouch) {
        this.isSelfTouch = selfTouch;
    }

    public final void setTypingRendering(boolean z) {
        this.isTypingRendering = z;
    }

    public final void t() {
        setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.app.util.TeXViewV3$setupWebViewClient$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                this.a.l(view, url);
                LogUtils.INSTANCE.debugInfo("TeXViewV3", "onPageFinish 页面加载完成: " + url);
                TeXViewV3.Callback callback = this.a.getCallback();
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
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                String string;
                super.onReceivedError(view, request, error);
                Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
                CharSequence description = error != null ? error.getDescription() : null;
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "Error loading page: code=" + numValueOf + ", desc=" + ((Object) description) + ", url=" + (request != null ? request.getUrl() : null) + ", isForMainFrame=" + (request != null ? Boolean.valueOf(request.isForMainFrame()) : null));
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                if (request == null || (string = Boolean.valueOf(request.isForMainFrame()).toString()) == null) {
                    string = "unknown";
                }
                firebaseLogger.logEvent("texview_received_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.TRUE)}));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                String string;
                super.onReceivedHttpError(view, request, errorResponse);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "onReceivedHttpError - url: " + (request != null ? request.getUrl() : null) + ", statusCode: " + (errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null));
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
                this.a.k();
                this.a.o();
                return true;
            }
        });
    }

    public final void u(boolean disallow) {
        requestDisallowInterceptTouchEvent(disallow);
    }

    public final void updateDarkMode(boolean isDark) {
        h("window.setMarkdownDarkMode && window.setMarkdownDarkMode(" + isDark + ");");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TeXViewV3(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isTypingRendering = true;
        this.pageLoaded = new AtomicBoolean(false);
        this.isReady = new AtomicBoolean(false);
        this.queue = new ConcurrentLinkedQueue<>();
        this.renderNonce = new AtomicLong(0L);
        this.autoScrollEnabled = true;
        this.minScrollDistance = 3;
        this.scrollNotifyDebounceMs = 200L;
        this.scrollNotifyRunnable = new Runnable() { // from class: com.mathsolvenow.panda.app.util.g1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3.p(this.a);
            }
        };
        o();
    }

    /* JADX INFO: compiled from: TeXViewV3.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J8\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewV3$Callback;", "", "onReady", "", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "onUserScrollContent", "onScrollBoundaryChanged", "isAtTop", "", "isAtBottom", "onPageFinished", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onHeightChange(int height);

        void onPageFinished();

        void onReAnswerClick();

        void onReady();

        void onScrollBoundaryChanged(boolean isAtTop, boolean isAtBottom);

        void onStepAsk(@Nullable String qid, @Nullable String stepId, @Nullable String title, @Nullable String content, int stepHeight);

        void onStepAskClick(@Nullable String titleStepId, @Nullable String titleContent, @Nullable String contentStepId);

        void onStepComplete();

        void onTypingComplete();

        void onUserScrollContent();

        /* JADX INFO: compiled from: TeXViewV3.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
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

            public static void onUserScrollContent(@NotNull Callback callback) {
            }

            public static void onHeightChange(@NotNull Callback callback, int i) {
            }

            public static void onScrollBoundaryChanged(@NotNull Callback callback, boolean z, boolean z2) {
            }

            public static void onStepAskClick(@NotNull Callback callback, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            }

            public static void onStepAsk(@NotNull Callback callback, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i) {
            }
        }
    }
}
