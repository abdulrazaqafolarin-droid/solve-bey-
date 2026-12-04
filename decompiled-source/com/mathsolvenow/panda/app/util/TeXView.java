package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbase.ext.util.CommonExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2Kt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001&\b\u0017\u0018\u0000 \u0084\u00012\u00020\u0001:\b\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020@J\u000e\u0010D\u001a\u00020B2\u0006\u0010C\u001a\u00020<J\u000e\u0010E\u001a\u00020B2\u0006\u0010C\u001a\u00020>J\b\u0010F\u001a\u00020BH\u0002J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020IH\u0017J(\u0010J\u001a\u00020B2\u0006\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000fH\u0014J\b\u0010O\u001a\u00020BH\u0002J\b\u0010P\u001a\u00020BH\u0002J\u000e\u0010Q\u001a\u00020B2\u0006\u0010R\u001a\u00020\u0007J\u000e\u0010S\u001a\u00020B2\u0006\u00103\u001a\u00020\u000fJ\u000e\u0010T\u001a\u00020B2\u0006\u00104\u001a\u00020\u000fJ\b\u0010U\u001a\u00020BH\u0003J\u0010\u0010V\u001a\u00020B2\u0006\u0010W\u001a\u00020\u000fH\u0002J\u0010\u0010X\u001a\u00020B2\u0006\u0010W\u001a\u00020\u000fH\u0002J\b\u0010Y\u001a\u00020BH\u0002J\u001c\u0010Z\u001a\u00020B2\b\u0010[\u001a\u0004\u0018\u00010\u00012\b\u0010\\\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010]\u001a\u00020BH\u0002J\b\u0010^\u001a\u00020BH\u0002J\b\u0010_\u001a\u00020BH\u0002J\b\u0010`\u001a\u00020BH\u0002J\u000e\u0010a\u001a\u00020B2\u0006\u0010b\u001a\u00020\u0012J\u000e\u0010c\u001a\u00020B2\u0006\u0010d\u001a\u00020\u0012J\u0010\u0010e\u001a\u00020\u00122\u0006\u0010b\u001a\u00020fH\u0002J\u0010\u0010g\u001a\u00020B2\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0018\u0010h\u001a\u00020B2\u0006\u0010i\u001a\u00020\u00122\u0006\u0010b\u001a\u00020\u0012H\u0002J\u001a\u0010j\u001a\u00020B2\u0006\u0010b\u001a\u00020\u00122\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0012J\b\u0010l\u001a\u00020BH\u0002J$\u0010m\u001a\u00020B2\u0006\u0010n\u001a\u00020\u00072\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020B0pH\u0002J\u0010\u0010q\u001a\u00020B2\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0010\u0010r\u001a\u00020\u00122\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0010\u0010s\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\u0012H\u0002J\u0010\u0010u\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\u0012H\u0002J\u0010\u0010v\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\u0012H\u0002J\u0010\u0010w\u001a\u00020\u00122\u0006\u0010b\u001a\u00020\u0012H\u0002J\b\u0010x\u001a\u00020BH\u0002J\u0006\u0010y\u001a\u00020BJ\u0006\u0010z\u001a\u00020\u0012J\b\u0010{\u001a\u00020BH\u0002J\u0018\u0010|\u001a\u00020\u00122\u0006\u0010}\u001a\u00020\u00072\u0006\u0010~\u001a\u00020\u0012H\u0002J\b\u0010\u007f\u001a\u00020BH\u0002J\t\u0010\u0080\u0001\u001a\u00020BH\u0002J\t\u0010\u0081\u0001\u001a\u00020BH\u0002J\u0014\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R#\u0010.\u001a\n /*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b0\u00101R\u000e\u00103\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u00106R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0088\u0001"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "pendingContent", "Ljava/lang/StringBuffer;", "pageLoaded", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasInit", "", "isRendering", "lastRenderedContent", "", "lastStepId", "handler", "Landroid/os/Handler;", "finalAnswerText", "horizontalScrollFlag", "verticalScrollFlag", "contentHeightCache", "viewportHeightCache", "isContentScrollableCache", "lastHeightCheckContentHash", "heightCheckInProgress", "touchStartX", "", "touchStartY", "hasDecidedVerticalIntercept", "shouldInterceptVertical", "minScrollDistance", "maxHeight", "mLifeListener", "com/mathsolvenow/panda/app/util/TeXView$mLifeListener$1", "Lcom/mathsolvenow/panda/app/util/TeXView$mLifeListener$1;", "finalAnswerArr", "", "getFinalAnswerArr", "()[Ljava/lang/String;", "finalAnswerArr$delegate", "Lkotlin/Lazy;", "answerText", "kotlin.jvm.PlatformType", "getAnswerText", "()Ljava/lang/String;", "answerText$delegate", "isReplaceFinalAnswer", "isNormalText", "isTypingRendering", "()Z", "setTypingRendering", "(Z)V", "value", "isTyping", "typingListener", "Lcom/mathsolvenow/panda/app/util/TeXView$TypingListener;", "loadGraphErrorListener", "Lcom/mathsolvenow/panda/app/util/TeXView$LoadGraphErrorListener;", "scrollToBottomListener", "Lcom/mathsolvenow/panda/app/util/TeXView$OnRequestScrollToBottomListener;", "setOnRequestScrollToBottomListener", "", "listener", "setTypingListener", "setOnLoadGraphErrorListener", "addLifeCycle", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "onOverScrolled", "scrollX", "scrollY", "clampedX", "clampedY", "updateContentHeightIfNeeded", "checkContentHeightOnce", "setMaxHeight", "height", "setIsReplaceFinalAnswer", "setIsNormalText", "setupWebView", "applyWebViewDarkSettings", "isDark", "setJSDarkMode", "setupWebViewClient", "onPageFinish", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "url", "restartWebView", "setupWebChromeClient", "setupJavascriptInterface", "loadInitialPage", "refreshAllContent", "content", "addGraphContent", "graphDataJson", "createGraphJsonData", "", "renderAllContent", "renderContent", "jsonData", "appendContent", "stepId", "tryRender", "checkJsReady", "type", "callback", "Lkotlin/Function1;", "updateTeXView", "processContent", "isSpecialLine", MimeTypes.BASE_TYPE_TEXT, "isStepLine", "isFinalAnswer", "createJsonData", "clearContent", "scrollParentToBottom", "getContentText", "notifyRequestScrollToBottom", "getStringByLocale", "resId", "languageCode", "onPageResume", "onPagePause", "onPageDestroy", "getActivityContext", "Landroidx/fragment/app/FragmentActivity;", "Companion", "TypingListener", "LoadGraphErrorListener", "OnRequestScrollToBottomListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"JavascriptInterface"})
@SourceDebugExtension({"SMAP\nTeXView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeXView.kt\ncom/mathsolvenow/panda/app/util/TeXView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1179:1\n13472#2,2:1180\n*S KotlinDebug\n*F\n+ 1 TeXView.kt\ncom/mathsolvenow/panda/app/util/TeXView\n*L\n1034#1:1180,2\n*E\n"})
public class TeXView extends WebView {
    private static final long RETRY_DELAY_MS = 300;
    private static final int SCROLL_THRESHOLD = 50;

    @NotNull
    public static final String TAG = "TeXView";

    /* JADX INFO: renamed from: answerText$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy answerText;
    private int contentHeightCache;

    /* JADX INFO: renamed from: finalAnswerArr$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy finalAnswerArr;

    @NotNull
    private final String finalAnswerText;

    @NotNull
    private Handler handler;
    private boolean hasDecidedVerticalIntercept;
    private boolean hasInit;
    private boolean heightCheckInProgress;
    private boolean horizontalScrollFlag;
    private boolean isContentScrollableCache;
    private boolean isNormalText;
    private boolean isRendering;
    private boolean isReplaceFinalAnswer;
    private boolean isTyping;
    private boolean isTypingRendering;
    private int lastHeightCheckContentHash;

    @NotNull
    private String lastRenderedContent;

    @NotNull
    private String lastStepId;

    @Nullable
    private LoadGraphErrorListener loadGraphErrorListener;

    @NotNull
    private TeXView$mLifeListener$1 mLifeListener;
    private int maxHeight;
    private final float minScrollDistance;

    @NotNull
    private final AtomicBoolean pageLoaded;

    @NotNull
    private StringBuffer pendingContent;

    @Nullable
    private OnRequestScrollToBottomListener scrollToBottomListener;
    private boolean shouldInterceptVertical;
    private float touchStartX;
    private float touchStartY;

    @Nullable
    private TypingListener typingListener;
    private boolean verticalScrollFlag;
    private int viewportHeightCache;

    /* JADX INFO: compiled from: TeXView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXView$LoadGraphErrorListener;", "", "onError", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface LoadGraphErrorListener {
        void onError();
    }

    /* JADX INFO: compiled from: TeXView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXView$OnRequestScrollToBottomListener;", "", "onRequestScrollToBottom", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnRequestScrollToBottomListener {
        void onRequestScrollToBottom();
    }

    /* JADX INFO: compiled from: TeXView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXView$TypingListener;", "", "onTypingComplete", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TypingListener {
        void onTypingComplete();
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.util.TeXView$setupJavascriptInterface$1, reason: invalid class name */
    /* JADX INFO: compiled from: TeXView.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\u0003H\u0007J\b\u0010\b\u001a\u00020\u0003H\u0007¨\u0006\t"}, d2 = {"com/mathsolvenow/panda/app/util/TeXView$setupJavascriptInterface$1", "", "log", "", "message", "", "postMessage", "onTypingComplete", "onLoadGraphError", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 {
        public AnonymousClass1() {
        }

        public static final void c(AnonymousClass1 anonymousClass1, TeXView teXView) {
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "收到graph初始化异常： onLoadGraphError,当前webview: " + anonymousClass1.hashCode());
            LoadGraphErrorListener loadGraphErrorListener = teXView.loadGraphErrorListener;
            if (loadGraphErrorListener != null) {
                loadGraphErrorListener.onError();
            }
        }

        public static final void d(TeXView teXView, AnonymousClass1 anonymousClass1) {
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "收到js 打印完成的逻辑：isAttachedToWindow:" + teXView.isAttachedToWindow() + " onTypingComplete,当前webview: " + anonymousClass1.hashCode() + ",content:" + ((Object) teXView.pendingContent));
            teXView.isTyping = false;
            teXView.setTypingRendering(false);
            if (teXView.isAttachedToWindow()) {
                TypingListener typingListener = teXView.typingListener;
                if (typingListener != null) {
                    typingListener.onTypingComplete();
                }
                teXView.notifyRequestScrollToBottom();
            }
        }

        @JavascriptInterface
        public final void log(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "[JS]: " + message);
        }

        @JavascriptInterface
        public final void onLoadGraphError() {
            final TeXView teXView = TeXView.this;
            teXView.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.p0
                @Override // java.lang.Runnable
                public final void run() {
                    TeXView.AnonymousClass1.c(this.a, teXView);
                }
            });
        }

        @JavascriptInterface
        public final void onTypingComplete() {
            final TeXView teXView = TeXView.this;
            teXView.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.q0
                @Override // java.lang.Runnable
                public final void run() {
                    TeXView.AnonymousClass1.d(teXView, this);
                }
            });
        }

        @JavascriptInterface
        public final void postMessage(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "TeXViewClient postMessage: " + message + " ,view Height=" + TeXView.this.getHeight());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addGraphContent$lambda$13(final TeXView teXView, String str, final String str2, boolean z) {
        if (z) {
            LogUtils.INSTANCE.debugInfo(TAG, "graph 图表方法初始化完成");
            teXView.evaluateJavascript(str, new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.b0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.addGraphContent$lambda$13$lambda$11(this.a, (String) obj);
                }
            });
        } else {
            LogUtils.INSTANCE.debugInfo(TAG, "graph 图表方法初始化没有完成");
            teXView.handler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addGraphContent(str2);
                }
            }, RETRY_DELAY_MS);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addGraphContent$lambda$13$lambda$11(TeXView teXView, String str) {
        LogUtils.INSTANCE.debugInfo(TAG, "Init result: " + str);
        teXView.hasInit = true;
    }

    private final void addLifeCycle() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final FragmentActivity activityContext = getActivityContext(context);
        if (activityContext != null) {
            activityContext.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.app.util.d0
                @Override // java.lang.Runnable
                public final void run() {
                    TeXView.addLifeCycle$lambda$3$lambda$2(activityContext, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLifeCycle$lambda$3$lambda$2(FragmentActivity fragmentActivity, TeXView teXView) {
        fragmentActivity.getLifecycle().addObserver(teXView.mLifeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String answerText_delegate$lambda$1() {
        return StringUtils.getString(R.string.answer);
    }

    public static /* synthetic */ void appendContent$default(TeXView teXView, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendContent");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        teXView.appendContent(str, str2);
    }

    private final void applyWebViewDarkSettings(boolean isDark) {
        if (!FirebaseConfigManager.INSTANCE.getBoolean("dark_mode_js_support")) {
            LogUtils.INSTANCE.debugInfo(TAG, "暗黑模式设置，使用 css 方式");
            setJSDarkMode(isDark);
            return;
        }
        LogUtils.INSTANCE.debugInfo(TAG, "暗黑模式设置，使用setting方式");
        if (WebViewFeature.isFeatureSupported("ALGORITHMIC_DARKENING")) {
            WebSettingsCompat.setAlgorithmicDarkeningAllowed(getSettings(), isDark);
        } else if (WebViewFeature.isFeatureSupported("FORCE_DARK")) {
            WebSettingsCompat.setForceDark(getSettings(), isDark ? 2 : 0);
        } else {
            setJSDarkMode(isDark);
        }
    }

    private final void checkContentHeightOnce() {
        try {
            if (this.heightCheckInProgress) {
                LogUtils.INSTANCE.debugInfo(TAG, "高度检测进行中，跳过");
                return;
            }
            this.heightCheckInProgress = true;
            LogUtils.INSTANCE.debugInfo(TAG, "开始检测内容高度...");
            evaluateJavascript("(function() {\n    var body = document.body;\n    var html = document.documentElement;\n    var contentHeight = Math.max(\n        body.scrollHeight, body.offsetHeight,\n        html.clientHeight, html.scrollHeight, html.offsetHeight\n    );\n    var viewportHeight = window.innerHeight;\n    var dpr = window.devicePixelRatio || 1;\n    \n    console.log('Height detection - contentHeight:', contentHeight, 'viewportHeight:', viewportHeight, 'dpr:', dpr);\n    \n    return JSON.stringify({\n        contentHeight: Math.round(contentHeight * dpr),\n        viewportHeight: Math.round(viewportHeight * dpr),\n        dpr: dpr\n    });\n})();", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.m
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.checkContentHeightOnce$lambda$4(this.a, (String) obj);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkContentHeightOnce$lambda$4(TeXView teXView, String str) {
        try {
            try {
                Intrinsics.checkNotNull(str);
                String strReplace$default = StringsKt.replace$default(StringsKt.removeSurrounding(StringsKt.trim(str).toString(), "\""), "\\\"", "\"", false, 4, (Object) null);
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.debugInfo(TAG, "原始结果: " + str);
                logUtils.debugInfo(TAG, "清理后结果: " + strReplace$default);
                JSONObject jSONObject = new JSONObject(strReplace$default);
                teXView.contentHeightCache = jSONObject.getInt("contentHeight");
                int i = jSONObject.getInt("viewportHeight");
                teXView.viewportHeightCache = i;
                int i2 = teXView.contentHeightCache;
                boolean z = i2 > i + 50;
                teXView.isContentScrollableCache = z;
                logUtils.debugInfo(TAG, "高度检测完成 - contentHeight: " + i2 + ", viewportHeight: " + i + ", scrollable: " + z);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(TAG, "高度检测失败: " + e.getMessage() + ", 原始结果: " + str + ", 使用默认值");
                teXView.isContentScrollableCache = true;
            }
        } finally {
            teXView.heightCheckInProgress = false;
        }
    }

    private final void checkJsReady(int type, final Function1<? super Boolean, Unit> callback) {
        if (type == 0) {
            evaluateJavascript("(typeof window.initViewForNative === 'function')", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.j0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.checkJsReady$lambda$21(callback, (String) obj);
                }
            });
        } else if (type != 2) {
            evaluateJavascript("(typeof window.render === 'function')", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.l0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.checkJsReady$lambda$23(callback, (String) obj);
                }
            });
        } else {
            evaluateJavascript("(typeof window.renderGraph === 'function')", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.k0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.checkJsReady$lambda$22(callback, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkJsReady$lambda$21(Function1 function1, String str) {
        function1.invoke(Boolean.valueOf(Intrinsics.areEqual(str, "true")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkJsReady$lambda$22(Function1 function1, String str) {
        function1.invoke(Boolean.valueOf(Intrinsics.areEqual(str, "true")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkJsReady$lambda$23(Function1 function1, String str) {
        function1.invoke(Boolean.valueOf(Intrinsics.areEqual(str, "true")));
    }

    private final void clearContent() {
        this.pendingContent.setLength(0);
        this.lastRenderedContent = "";
        this.lastStepId = "";
        this.hasInit = false;
        this.handler.removeCallbacksAndMessages(null);
    }

    private final String createGraphJsonData(Object content) {
        return "\n        (function() {\n         try {\n            let element = document.getElementById('TeXView');\n            if (element) {\n                renderGraph(element, " + ("\n        {\n          \"graphData\": " + content + ",\n          \"bottomWidget\": null\n        }\n        ") + ");\n                return true;\n            } else {\n                console.log('TeXView element not found');\n                return false;\n            }\n        } catch (error) {\n            console.error('Render error:', error);\n            return false;\n        }\n        })();\n        ";
    }

    private final String createJsonData(String content) {
        return StringsKt.trimIndent("\n            {\n                \"meta\": {\n                    \"node\": \"root\",\n                    \"tag\": \"div\",\n                    \"classList\": \"tex-view-document\"\n                },\n                \"data\": {\n                    \"meta\": {\n                        \"node\": \"leaf\",\n                        \"tag\": \"div\",\n                        \"classList\": \"tex-view-document\"\n                    },\n                    \"data\": \"" + StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(content, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null) + "\",\n                    \"renderType\": \"renderStyle\"\n                },\n                \"fonts\": []\n            }\n        ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] finalAnswerArr_delegate$lambda$0() {
        return new String[]{"Final answer", "Final Answer", "Réponse Final", "최종 답변", "Resposta Final", "Respuesta Final"};
    }

    private final FragmentActivity getActivityContext(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return getActivityContext(baseContext);
    }

    private final String getAnswerText() {
        return (String) this.answerText.getValue();
    }

    private final String[] getFinalAnswerArr() {
        return (String[]) this.finalAnswerArr.getValue();
    }

    private final String getStringByLocale(int resId, String languageCode) {
        Locale locale = new Locale(languageCode);
        Configuration configuration = new Configuration(getContext().getResources().getConfiguration());
        configuration.setLocale(locale);
        String string = getContext().createConfigurationContext(configuration).getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final boolean isFinalAnswer(String text) {
        String string = StringsKt.trimStart(text).toString();
        for (String str : getFinalAnswerArr()) {
            if (StringsKt.startsWith$default(string, str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isSpecialLine(String text) {
        if (this.isNormalText) {
            return false;
        }
        return isStepLine(text) || isFinalAnswer(text);
    }

    private final boolean isStepLine(String text) {
        String string = StringsKt.trimStart(text).toString();
        return StringsKt.startsWith$default(string, "Step", false, 2, (Object) null) || StringsKt.startsWith$default(string, "Paso", false, 2, (Object) null) || StringsKt.startsWith$default(string, "Passo", false, 2, (Object) null);
    }

    private final void loadInitialPage() {
        LogUtils.INSTANCE.debugInfo(TAG, "Loading index.html from assets, webview hashCode: " + hashCode() + ", thread: " + Thread.currentThread().getName());
        loadUrl("file:///android_asset/flutter_tex/js/mathpix/index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyRequestScrollToBottom() {
        OnRequestScrollToBottomListener onRequestScrollToBottomListener;
        if (!isAttachedToWindow() || (onRequestScrollToBottomListener = this.scrollToBottomListener) == null) {
            return;
        }
        onRequestScrollToBottomListener.onRequestScrollToBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPageDestroy() {
        try {
            TeXViewMonitor.INSTANCE.onWebViewDestroy(this);
            try {
                clearFocus();
                evaluateJavascript("if(window.getSelection){window.getSelection().removeAllRanges();}", null);
            } catch (Throwable unused) {
            }
            clearContent();
            getSettings().setJavaScriptEnabled(false);
            stopLoading();
            clearFormData();
            clearHistory();
            destroy();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final FragmentActivity activityContext = getActivityContext(context);
            if (activityContext != null) {
                activityContext.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.app.util.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        TeXView.onPageDestroy$lambda$32$lambda$31(activityContext, this);
                    }
                });
            }
            LogUtils.INSTANCE.debugInfo(TAG, "onPageDestroy completed, webview hashCode: " + hashCode());
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(TAG, "onPageDestroy error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageDestroy$lambda$32$lambda$31(FragmentActivity fragmentActivity, TeXView teXView) {
        fragmentActivity.getLifecycle().removeObserver(teXView.mLifeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPageFinish(WebView view, String url) {
        if (this.pageLoaded.get()) {
            return;
        }
        this.pageLoaded.set(true);
        LogUtils.INSTANCE.debugInfo(TAG, "onPageFinished - url: " + url + ", webview hashCode: " + hashCode());
        if (view != null && url != null) {
            TeXViewMonitor.INSTANCE.onPageFinished(view, url);
        }
        postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.t
            @Override // java.lang.Runnable
            public final void run() {
                TeXView.onPageFinish$lambda$8(this.a);
            }
        }, 50L);
        postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.u
            @Override // java.lang.Runnable
            public final void run() {
                this.a.tryRender();
            }
        }, 100L);
        postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.v
            @Override // java.lang.Runnable
            public final void run() {
                TeXView.onPageFinish$lambda$10(this.a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinish$lambda$10(TeXView teXView) {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = teXView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        teXView.applyWebViewDarkSettings(appearanceManager.isDarkMode(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinish$lambda$8(TeXView teXView) {
        teXView.setMaxHeight(teXView.maxHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPagePause() {
        if (isAttachedToWindow()) {
            onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPageResume() {
        if (isAttachedToWindow()) {
            onResume();
        }
    }

    private final String processContent(String content) {
        int i;
        String strReplace;
        String strReplace$default = "";
        try {
            String string = StringsKt.trimStart(content).toString();
            if (this.isNormalText) {
                return string;
            }
            int iIndexOf$default = StringsKt.indexOf$default(string, '\n', 0, false, 6, (Object) null);
            List listListOf = CollectionsKt.listOf(new Pair[]{new Pair("\\$\\$.*?\\$\\$", ""), new Pair("\\$.*?\\$", ""), new Pair("\\\\\\(.*?\\\\\\)", ""), new Pair("\\\\\\[.*?\\\\\\]", "")});
            if (iIndexOf$default == -1) {
                if (!isSpecialLine(string)) {
                    return string;
                }
                if (this.isReplaceFinalAnswer) {
                    i = 0;
                    if (StringsKt.startsWith$default(StringsKt.trimStart(string).toString(), this.finalAnswerText, false, 2, (Object) null)) {
                        strReplace = StringsKt.replaceFirst$default(string, this.finalAnswerText, "", false, 4, (Object) null);
                    } else {
                        String string2 = StringUtils.getString(R.string.final_answer);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String answerText = getAnswerText();
                        Intrinsics.checkNotNullExpressionValue(answerText, "<get-answerText>(...)");
                        strReplace = StringsKt.replaceFirst$default(string, string2, answerText, false, 4, (Object) null);
                    }
                } else {
                    i = 0;
                    strReplace = string;
                }
                final ArrayList arrayList = new ArrayList();
                final Ref.IntRef intRef = new Ref.IntRef();
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    strReplace = new Regex((String) ((Pair) it.next()).component1(), RegexOption.DOT_MATCHES_ALL).replace(strReplace, new Function1() { // from class: com.mathsolvenow.panda.app.util.y
                        public final Object invoke(Object obj) {
                            return TeXView.processContent$lambda$29(arrayList, intRef, (MatchResult) obj);
                        }
                    });
                }
                String str = "<span style=\"" + processContent$getSpecialLineStyle(this, string) + "\">" + strReplace + "</span>";
                int i2 = intRef.element;
                String strReplace$default2 = str;
                while (i < i2) {
                    strReplace$default2 = StringsKt.replace$default(strReplace$default2, "MATHPLACEHOLDER" + i, (String) arrayList.get(i), false, 4, (Object) null);
                    i++;
                }
                return strReplace$default2;
            }
            String strSubstring = string.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string3 = StringsKt.trim(strSubstring).toString();
            String strSubstring2 = string.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            LogUtils.INSTANCE.debugInfo(TAG, "当前是第一行，文本：" + string3 + ", isSpecialLine: " + isSpecialLine(string3));
            if (!isSpecialLine(string3)) {
                return string3 + "\n" + strSubstring2;
            }
            boolean zIsFinalAnswer = isFinalAnswer(string3);
            if (!this.isReplaceFinalAnswer || !zIsFinalAnswer) {
                strReplace$default = string3;
            }
            final ArrayList arrayList2 = new ArrayList();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            Iterator it2 = listListOf.iterator();
            while (it2.hasNext()) {
                strReplace$default = new Regex((String) ((Pair) it2.next()).component1(), RegexOption.DOT_MATCHES_ALL).replace(strReplace$default, new Function1() { // from class: com.mathsolvenow.panda.app.util.w
                    public final Object invoke(Object obj) {
                        return TeXView.processContent$lambda$28(arrayList2, intRef2, (MatchResult) obj);
                    }
                });
            }
            if (!TextUtils.isEmpty(strReplace$default)) {
                strReplace$default = "<span style=\"" + processContent$getSpecialLineStyle(this, string3) + "\">" + strReplace$default + "</span>";
            }
            int i3 = intRef2.element;
            for (int i4 = 0; i4 < i3; i4++) {
                strReplace$default = StringsKt.replace$default(strReplace$default, "MATHPLACEHOLDER" + i4, (String) arrayList2.get(i4), false, 4, (Object) null);
            }
            if (zIsFinalAnswer) {
                return strReplace$default + strSubstring2;
            }
            return strReplace$default + "\n" + strSubstring2;
        } catch (Exception e) {
            e.printStackTrace();
            return content;
        }
    }

    private static final String processContent$getSpecialLineStyle(TeXView teXView, String str) {
        if (teXView.isStepLine(str)) {
            return "color: #111111; font-size: 16px; font-weight: bold; padding-bottom: 9px; display: inline-block;";
        }
        return teXView.isFinalAnswer(str) ? "color: #007AFF; font-size: 16px; font-weight: bold; padding-bottom: 9px; display: inline-block;" : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence processContent$lambda$28(List list, Ref.IntRef intRef, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        list.add(matchResult.getValue());
        int i = intRef.element;
        intRef.element = i + 1;
        return "MATHPLACEHOLDER" + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence processContent$lambda$29(List list, Ref.IntRef intRef, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        list.add(matchResult.getValue());
        int i = intRef.element;
        intRef.element = i + 1;
        return "MATHPLACEHOLDER" + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderAllContent(final String content) {
        final String strCreateJsonData = createJsonData(processContent(content));
        checkJsReady(0, new Function1() { // from class: com.mathsolvenow.panda.app.util.e0
            public final Object invoke(Object obj) {
                return TeXView.renderAllContent$lambda$16(this.a, strCreateJsonData, content, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderAllContent$lambda$16(final TeXView teXView, String str, final String str2, boolean z) {
        if (!z) {
            LogUtils.INSTANCE.debugInfo(TAG, "JS not ready, retry after delay");
            teXView.handler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.renderAllContent(str2);
                }
            }, RETRY_DELAY_MS);
        } else if (teXView.hasInit) {
            teXView.renderContent(str, str2);
        } else {
            LogUtils.INSTANCE.debugInfo(TAG, "First render, call initViewForNative");
            teXView.evaluateJavascript("initViewForNative(" + str + ", true, true)", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.f0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.renderAllContent$lambda$16$lambda$14(this.a, (String) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderAllContent$lambda$16$lambda$14(TeXView teXView, String str) {
        LogUtils.INSTANCE.debugInfo(TAG, "Init result: " + str);
        teXView.hasInit = true;
    }

    private final void renderContent(String jsonData, final String content) {
        evaluateJavascript(StringsKt.trimIndent("\n    (function() {\n        try {\n            let element = document.getElementById('TeXView');\n            if (element) {\n                if (window.isCurrentlyRendering) {\n                    console.log('Previous render still in progress');\n                    return false;\n                }\n                window.isCurrentlyRendering = true;\n                renderMathpix(element, " + jsonData + ".data.data, 'original');\n                window.isCurrentlyRendering = false;\n                return true;\n            } else {\n                console.log('TeXView element not found');\n                return false;\n            }\n        } catch (error) {\n            console.error('Render error:', error);\n            return false;\n        }\n    })()\n    "), new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.h0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TeXView.renderContent$lambda$17(this.a, content, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderContent$lambda$17(TeXView teXView, String str, String str2) {
        LogUtils.INSTANCE.debugInfo(TAG, "Refresh all content result: " + str2);
        teXView.lastRenderedContent = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartWebView() {
        LogUtils logUtils = LogUtils.INSTANCE;
        int iHashCode = hashCode();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        logUtils.debugInfo(TAG, "restartWebView called, webview hashCode: " + iHashCode + ", stackTrace: " + CollectionsKt.joinToString$default(ArraysKt.take(stackTrace, 5), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        this.pageLoaded.set(false);
        this.hasInit = false;
        this.isRendering = false;
        this.heightCheckInProgress = false;
        this.handler.removeCallbacksAndMessages(null);
        addLifeCycle();
        setupWebView();
        setupWebViewClient();
        setupWebChromeClient();
        setupJavascriptInterface();
        loadInitialPage();
        if (this.pendingContent.length() > 0) {
            String string = this.pendingContent.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            renderAllContent(string);
        }
    }

    private final void setJSDarkMode(boolean isDark) {
        try {
            evaluateJavascript("typeof setDarkMode==='function'&&setDarkMode(" + isDark + ")", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.n
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.setJSDarkMode$lambda$7((String) obj);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMaxHeight$lambda$5(String str) {
        LogUtils.INSTANCE.debugInfo(TAG, "Set max height after load result: " + str);
    }

    private final void setupJavascriptInterface() {
        addJavascriptInterface(new AnonymousClass1(), "TeXViewRenderedCallback");
    }

    private final void setupWebChromeClient() {
        setWebChromeClient(new WebChromeClient() { // from class: com.mathsolvenow.panda.app.util.TeXView.setupWebChromeClient.1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "[Console] [" + consoleMessage.messageLevel() + "]: " + consoleMessage.message() + " (" + consoleMessage.sourceId() + ":" + consoleMessage.lineNumber() + ")");
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "[onProgressChanged] newProgress:[" + newProgress + "]");
                if (newProgress == 100) {
                    TeXView teXView = TeXView.this;
                    teXView.onPageFinish(view, teXView.getUrl());
                }
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void setupWebView() {
        setBackgroundColor(0);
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
    }

    private final void setupWebViewClient() {
        setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.app.util.TeXView.setupWebViewClient.1
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                if (!AppConstantInfo.INSTANCE.isDebug() || view == null || url == null) {
                    return;
                }
                TeXViewMonitor.INSTANCE.onLoadResource(view, url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "onPageFinished 回调: " + url + ", webview hashCode: " + TeXView.this.hashCode());
                TeXView.this.onPageFinish(view, url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "onPageStarted - url: " + url + ", webview hashCode: " + TeXView.this.hashCode());
                if (view == null || url == null) {
                    return;
                }
                TeXViewMonitor.onPageStarted$default(TeXViewMonitor.INSTANCE, view, url, false, 4, null);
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
                firebaseLogger.logEvent("texview_received_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.FALSE)}));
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
                firebaseLogger.logEvent("texview_received_http_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.FALSE)}));
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(detail, "detail");
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "onRenderProcessGone - didCrash: " + detail);
                TeXViewMonitor.INSTANCE.onWebViewDestroy(view);
                TeXView.this.onPageDestroy();
                TeXView.this.restartWebView();
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                if (AppConstantInfo.INSTANCE.isDebug() && request != null) {
                    LogUtils.INSTANCE.debugInfo(TeXView.TAG, "shouldInterceptRequest - url: " + request.getUrl() + ", method: " + request.getMethod() + ", isForMainFrame: " + request.isForMainFrame());
                }
                return super.shouldInterceptRequest(view, request);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                if (AppConstantInfo.INSTANCE.isDebug() && request != null) {
                    LogUtils.INSTANCE.debugInfo(TeXView.TAG, "shouldOverrideUrlLoading - url: " + request.getUrl());
                }
                return super.shouldOverrideUrlLoading(view, request);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryRender() {
        if (!this.pageLoaded.get()) {
            LogUtils.INSTANCE.debugInfo(TAG, "Page not loaded yet, wait for onPageFinished");
        } else if (this.isRendering) {
            LogUtils.INSTANCE.debugInfo(TAG, "Already rendering, skip");
        } else {
            this.isRendering = true;
            checkJsReady(0, new Function1() { // from class: com.mathsolvenow.panda.app.util.s
                public final Object invoke(Object obj) {
                    return TeXView.tryRender$lambda$20(this.a, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tryRender$lambda$20(final TeXView teXView, boolean z) {
        if (z) {
            String string = teXView.pendingContent.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (Intrinsics.areEqual(string, teXView.lastRenderedContent)) {
                LogUtils.INSTANCE.debugInfo(TAG, "Content already rendered, skipping");
                teXView.isRendering = false;
                return Unit.INSTANCE;
            }
            if (!teXView.isTyping) {
                LogUtils.INSTANCE.debugInfo(TAG, "Render without typing effect");
                teXView.renderAllContent(string);
                teXView.isRendering = false;
            } else if (teXView.hasInit) {
                teXView.updateTeXView(string);
            } else {
                LogUtils.INSTANCE.debugInfo(TAG, "First render, call initViewForNative");
                teXView.evaluateJavascript("initViewForNative(" + teXView.createJsonData(teXView.processContent(string)) + ", true, true)", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.z
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        TeXView.tryRender$lambda$20$lambda$18(this.a, (String) obj);
                    }
                });
            }
        } else {
            LogUtils.INSTANCE.debugInfo(TAG, "JS not ready, retry after delay");
            teXView.handler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.a0
                @Override // java.lang.Runnable
                public final void run() {
                    TeXView.tryRender$lambda$20$lambda$19(this.a);
                }
            }, RETRY_DELAY_MS);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryRender$lambda$20$lambda$18(TeXView teXView, String str) {
        LogUtils.INSTANCE.debugInfo(TAG, "Init result: " + str);
        teXView.hasInit = true;
        teXView.isRendering = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryRender$lambda$20$lambda$19(TeXView teXView) {
        LogUtils.INSTANCE.debugInfo(TAG, "不断重试");
        teXView.isRendering = false;
        teXView.tryRender();
    }

    private final void updateContentHeightIfNeeded() {
        int iHashCode = this.pendingContent.toString().hashCode();
        if (iHashCode != this.lastHeightCheckContentHash || this.contentHeightCache == 0) {
            this.lastHeightCheckContentHash = iHashCode;
            checkContentHeightOnce();
        }
    }

    private final void updateTeXView(final String content) {
        checkJsReady(1, new Function1() { // from class: com.mathsolvenow.panda.app.util.o
            public final Object invoke(Object obj) {
                return TeXView.updateTeXView$lambda$27(this.a, content, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateTeXView$lambda$27(final TeXView teXView, String str, boolean z) {
        if (z) {
            teXView.lastRenderedContent = str;
            teXView.evaluateJavascript(StringsKt.trimIndent("\n    (function() {\n        try {\n           let element = document.getElementById('TeXView');\n            if (element) {\n                if (window.isCurrentlyRendering) {\n                    console.log('Previous render still in progress');\n                    return false;\n                }\n                window.isCurrentlyRendering = true;\n                renderContent(element, " + teXView.createJsonData(teXView.processContent(str)) + ".data.data);\n                window.isCurrentlyRendering = false;\n                return true;\n            } else {\n                console.log('TeXView element not found');\n                return false;\n            }\n        } catch (error) {\n            console.error('Render error:', error);\n            return false;\n        }\n    })()\n    "), new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.p
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.updateTeXView$lambda$27$lambda$25(this.a, (String) obj);
                }
            });
        } else {
            LogUtils.INSTANCE.debugInfo(TAG, "window.render not ready, retry after delay");
            teXView.handler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.q
                @Override // java.lang.Runnable
                public final void run() {
                    TeXView.updateTeXView$lambda$27$lambda$26(this.a);
                }
            }, RETRY_DELAY_MS);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateTeXView$lambda$27$lambda$25(final TeXView teXView, String str) {
        LogUtils.INSTANCE.debugInfo(TAG, "Update result: " + str);
        teXView.isRendering = false;
        if (teXView.pendingContent.length() > 0) {
            teXView.tryRender();
        }
        teXView.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.app.util.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.scrollParentToBottom();
            }
        }, RETRY_DELAY_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateTeXView$lambda$27$lambda$26(TeXView teXView) {
        teXView.isRendering = false;
        teXView.tryRender();
    }

    public final void addGraphContent(@NotNull final String graphDataJson) {
        Intrinsics.checkNotNullParameter(graphDataJson, "graphDataJson");
        final String strCreateGraphJsonData = createGraphJsonData(graphDataJson);
        LogUtils.INSTANCE.debugInfo(TAG, "addGraphContent: " + strCreateGraphJsonData);
        checkJsReady(2, new Function1() { // from class: com.mathsolvenow.panda.app.util.r
            public final Object invoke(Object obj) {
                return TeXView.addGraphContent$lambda$13(this.a, strCreateGraphJsonData, graphDataJson, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void appendContent(@NotNull String content, @Nullable String stepId) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (stepId != null && Intrinsics.areEqual(stepId, this.lastStepId) && Intrinsics.areEqual(content, this.lastRenderedContent)) {
            LogUtils.INSTANCE.debugInfo(TAG, "Content with same stepId already rendered, skipping");
            return;
        }
        if (Intrinsics.areEqual(content, this.lastRenderedContent)) {
            LogUtils.INSTANCE.debugInfo(TAG, "Content already rendered, skipping");
            return;
        }
        this.isTyping = true;
        this.isTypingRendering = true;
        this.pendingContent.setLength(0);
        this.pendingContent.append(content);
        if (stepId != null) {
            this.lastStepId = stepId;
        }
        tryRender();
    }

    @NotNull
    public final String getContentText() {
        String string = this.pendingContent.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: isTyping, reason: from getter */
    public final boolean getIsTyping() {
        return this.isTyping;
    }

    /* JADX INFO: renamed from: isTypingRendering, reason: from getter */
    public final boolean getIsTypingRendering() {
        return this.isTypingRendering;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int scrollX, int scrollY, boolean clampedX, boolean clampedY) {
        super.onOverScrolled(scrollX, scrollY, clampedX, clampedY);
        this.verticalScrollFlag = clampedY;
        this.horizontalScrollFlag = clampedX;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // android.webkit.WebView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean z = false;
        if (action != 0) {
            boolean z2 = true;
            if (action == 1) {
                this.hasDecidedVerticalIntercept = false;
                this.shouldInterceptVertical = false;
                requestDisallowInterceptTouchEvent(false);
            } else if (action == 2) {
                float fAbs = Math.abs(event.getX() - this.touchStartX);
                float fAbs2 = Math.abs(event.getY() - this.touchStartY);
                if (!this.hasDecidedVerticalIntercept) {
                    float f = this.minScrollDistance;
                    if (fAbs2 > f || fAbs > f) {
                        if (fAbs2 > fAbs) {
                            if (this.isContentScrollableCache && !this.verticalScrollFlag) {
                                z = true;
                            }
                            this.shouldInterceptVertical = z;
                            this.hasDecidedVerticalIntercept = true;
                        } else {
                            this.shouldInterceptVertical = true;
                            this.hasDecidedVerticalIntercept = true;
                        }
                    }
                }
                if (this.hasDecidedVerticalIntercept) {
                    z2 = this.shouldInterceptVertical;
                } else if (fAbs2 > fAbs) {
                    z2 = this.isContentScrollableCache;
                }
                requestDisallowInterceptTouchEvent(z2);
            } else if (action != 3) {
                requestDisallowInterceptTouchEvent(false);
            } else {
                this.hasDecidedVerticalIntercept = false;
                this.shouldInterceptVertical = false;
                requestDisallowInterceptTouchEvent(false);
            }
        } else {
            this.horizontalScrollFlag = false;
            this.verticalScrollFlag = false;
            this.touchStartX = event.getX();
            this.touchStartY = event.getY();
            this.hasDecidedVerticalIntercept = false;
            this.shouldInterceptVertical = false;
            updateContentHeightIfNeeded();
            requestDisallowInterceptTouchEvent(false);
        }
        return super.onTouchEvent(event);
    }

    public final void refreshAllContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (this.pageLoaded.get()) {
            renderAllContent(content);
            return;
        }
        this.pendingContent.setLength(0);
        this.pendingContent.append(content);
        LogUtils.INSTANCE.debugInfo(TAG, "Page not loaded yet, wait for onPageFinished");
    }

    public final void scrollParentToBottom() {
        notifyRequestScrollToBottom();
    }

    public final void setIsNormalText(boolean isNormalText) {
        this.isNormalText = isNormalText;
    }

    public final void setIsReplaceFinalAnswer(boolean isReplaceFinalAnswer) {
        this.isReplaceFinalAnswer = isReplaceFinalAnswer;
    }

    public final void setMaxHeight(int height) {
        this.maxHeight = height;
        try {
            if (FirebaseConfigManager.INSTANCE.getBoolean("isDisGLMaxHeight")) {
                return;
            }
            evaluateJavascript("typeof setMaxHeightAfterLoad==='function'&&setMaxHeightAfterLoad(" + this.maxHeight + ")", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.m0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TeXView.setMaxHeight$lambda$5((String) obj);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseLogger.INSTANCE.logEvent("solve_get_gl_max_size_error", MapsKt.mapOf(TuplesKt.to("setSizeError", String.valueOf(e.getMessage()))));
        }
    }

    public final void setOnLoadGraphErrorListener(@NotNull LoadGraphErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.loadGraphErrorListener = listener;
    }

    public final void setOnRequestScrollToBottomListener(@NotNull OnRequestScrollToBottomListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.scrollToBottomListener = listener;
    }

    public final void setTypingListener(@NotNull TypingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.typingListener = listener;
    }

    public final void setTypingRendering(boolean z) {
        this.isTypingRendering = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TeXView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.mathsolvenow.panda.app.util.TeXView$mLifeListener$1] */
    @JvmOverloads
    public TeXView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pendingContent = new StringBuffer();
        this.pageLoaded = new AtomicBoolean(false);
        this.lastRenderedContent = "";
        this.lastStepId = "";
        this.handler = new Handler(Looper.getMainLooper());
        this.finalAnswerText = "";
        this.minScrollDistance = 10.0f;
        this.maxHeight = CommonExtKt.px2dp(this, (int) (((double) Preferences.INSTANCE.getGlobal().getInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, Build.VERSION.SDK_INT > 29 ? 16300 : 8100)) * 0.95d));
        this.mLifeListener = new DefaultLifecycleObserver() { // from class: com.mathsolvenow.panda.app.util.TeXView$mLifeListener$1
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.a.onPageDestroy();
                super.onDestroy(owner);
            }

            public void onPause(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                super.onPause(owner);
                this.a.onPagePause();
            }

            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                super.onResume(owner);
                this.a.onPageResume();
            }
        };
        this.finalAnswerArr = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.n0
            public final Object invoke() {
                return TeXView.finalAnswerArr_delegate$lambda$0();
            }
        });
        this.answerText = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.o0
            public final Object invoke() {
                return TeXView.answerText_delegate$lambda$1();
            }
        });
        this.isTypingRendering = true;
        restartWebView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setJSDarkMode$lambda$7(String str) {
    }
}
