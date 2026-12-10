package com.mathsolvenow.panda.ui.main.aitutor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatWebView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001:\u0001VB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0013\u0010\u0011\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001d\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\b\u0002\u0010\"\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\u0017J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u0017J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0017J\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u0017R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R0\u0010D\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u000b\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CRT\u0010P\u001a4\u0012\u0013\u0012\u00110\u001c¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u001c¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u000b\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR0\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010?\u001a\u0004\bR\u0010A\"\u0004\bS\u0010CR\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010:¨\u0006W"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/ChatWebView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/webkit/WebView;", "", "setupWebView", "(Landroid/webkit/WebView;)V", "setupWebViewClient", "setupWebChromeClient", "setupJavascriptInterface", "j", "Lkotlin/Function0;", "action", "i", "(Lkotlin/jvm/functions/Function0;)V", "h", "()V", CampaignEx.JSON_KEY_AD_K, "l", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "messages", "isFirstLoad", "updateMessages", "(Ljava/util/List;Z)V", "", "messageId", "content", "appendStreamingContent", "(Ljava/lang/String;Ljava/lang/String;)V", "scrollToBottom", "onResume", "onPause", "onDestroy", "a", "Landroid/webkit/WebView;", "webView", "Lcom/google/gson/Gson;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/Gson;", "gson", "c", "Z", "isReady", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "pendingActions", "Lkotlin/Function1;", "", "e", "Lkotlin/jvm/functions/Function1;", "getOnTryAgainClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnTryAgainClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onTryAgainClickListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", RewardPlus.NAME, "isScrolled", "isAtBottom", "f", "Lkotlin/jvm/functions/Function2;", "getOnUserScrollListener", "()Lkotlin/jvm/functions/Function2;", "setOnUserScrollListener", "(Lkotlin/jvm/functions/Function2;)V", "onUserScrollListener", "g", "getOnTapEventListener", "setOnTapEventListener", "onTapEventListener", "allMessages", "ChatJSInterface", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
@SourceDebugExtension({"SMAP\nChatWebView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatWebView.kt\ncom/mathsolvenow/panda/ui/main/aitutor/ChatWebView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n1869#2,2:311\n*S KotlinDebug\n*F\n+ 1 ChatWebView.kt\ncom/mathsolvenow/panda/ui/main/aitutor/ChatWebView\n*L\n208#1:311,2\n*E\n"})
public final class ChatWebView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public WebView webView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Gson gson;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isReady;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Function0<Unit>> pendingActions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Long, Unit> onTryAgainClickListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super Boolean, Unit> onUserScrollListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Function1<? super MotionEvent, Unit> onTapEventListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<AiTutor> allMessages;

    /* JADX INFO: compiled from: ChatWebView.kt */
    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0083\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/ChatWebView$ChatJSInterface;", "", "<init>", "(Lcom/mathsolvenow/panda/ui/main/aitutor/ChatWebView;)V", "onReady", "", "onMessageClick", "messageId", "", "onTryAgainClick", "askTime", "", "onUserScroll", "isScrolled", "", "isAtBottom", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ChatJSInterface {
        public ChatJSInterface() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onReady$lambda$0(ChatWebView chatWebView) {
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🎉 [ChatJSInterface.onReady] JS 准备就绪");
            chatWebView.isReady = true;
            chatWebView.h();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onTryAgainClick$lambda$1(ChatWebView chatWebView, long j) {
            Function1<Long, Unit> onTryAgainClickListener = chatWebView.getOnTryAgainClickListener();
            if (onTryAgainClickListener != null) {
                onTryAgainClickListener.invoke(Long.valueOf(j));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onUserScroll$lambda$2(ChatWebView chatWebView, boolean z, boolean z2) {
            Function2<Boolean, Boolean, Unit> onUserScrollListener = chatWebView.getOnUserScrollListener();
            if (onUserScrollListener != null) {
                onUserScrollListener.invoke(Boolean.valueOf(z), Boolean.valueOf(z2));
            }
        }

        @JavascriptInterface
        public final void onMessageClick(@NotNull String messageId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "👆 [ChatJSInterface.onMessageClick] 消息点击 messageId=" + messageId);
        }

        @JavascriptInterface
        public final void onReady() {
            final ChatWebView chatWebView = ChatWebView.this;
            chatWebView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.aitutor.a0
                @Override // java.lang.Runnable
                public final void run() {
                    ChatWebView.ChatJSInterface.onReady$lambda$0(chatWebView);
                }
            });
        }

        @JavascriptInterface
        public final void onTryAgainClick(final long askTime) {
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🔄 [ChatJSInterface.onTryAgainClick] Try Again 点击 askTime=" + askTime);
            final ChatWebView chatWebView = ChatWebView.this;
            chatWebView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.aitutor.b0
                @Override // java.lang.Runnable
                public final void run() {
                    ChatWebView.ChatJSInterface.onTryAgainClick$lambda$1(chatWebView, askTime);
                }
            });
        }

        @JavascriptInterface
        public final void onUserScroll(final boolean isScrolled, final boolean isAtBottom) {
            final ChatWebView chatWebView = ChatWebView.this;
            chatWebView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.aitutor.z
                @Override // java.lang.Runnable
                public final void run() {
                    ChatWebView.ChatJSInterface.onUserScroll$lambda$2(chatWebView, isScrolled, isAtBottom);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatWebView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit f(String str, String str2, ChatWebView chatWebView, String str3) {
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🌊 [ChatWebView.appendStreamingContent] 执行流式更新 messageId=" + str + ", 内容长度=" + str2.length());
        WebView webView = chatWebView.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.evaluateJavascript("window.ChatApp.appendStreamingContent('" + str + "', " + str3 + ");", new ValueCallback() { // from class: com.mathsolvenow.panda.ui.main.aitutor.x
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                ChatWebView.g((String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void g(String str) {
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "✅ [ChatWebView.appendStreamingContent] JS 执行完成，结果=" + str);
    }

    public static final Unit m(ChatWebView chatWebView) {
        WebView webView = chatWebView.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.evaluateJavascript("window.ChatApp.scrollToBottom();", null);
        return Unit.INSTANCE;
    }

    public static final Unit n(String str, boolean z, ChatWebView chatWebView) {
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🔄 [ChatWebView.updateMessages] 执行 JS 更新，JSON 长度=" + str.length() + ", isFirstLoad=" + z);
        WebView webView = chatWebView.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.evaluateJavascript("window.ChatApp.updateMessages(" + str + ", " + z + ");", new ValueCallback() { // from class: com.mathsolvenow.panda.ui.main.aitutor.y
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                ChatWebView.o((String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void o(String str) {
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "✅ [ChatWebView.updateMessages] JS 执行完成，结果=" + str);
    }

    private final void setupJavascriptInterface(WebView webView) {
        webView.addJavascriptInterface(new ChatJSInterface(), "ChatNative");
    }

    private final void setupWebChromeClient(WebView webView) {
        webView.setWebChromeClient(new WebChromeClient());
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void setupWebView(WebView webView) {
        WebSettings settings = webView.getSettings();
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
        webView.setLayerType(2, null);
        webView.setVerticalScrollBarEnabled(true);
        webView.setScrollBarStyle(0);
        webView.setOverScrollMode(1);
        webView.setBackgroundColor(0);
    }

    private final void setupWebViewClient(WebView webView) {
        webView.setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.ui.main.aitutor.ChatWebView.setupWebViewClient.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "✅ [ChatWebView] 页面加载完成: " + url);
                ChatWebView.this.isReady = true;
                ChatWebView.this.h();
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🌐 [ChatWebView] 页面开始加载: " + url);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                LogUtils logUtils = LogUtils.INSTANCE;
                Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
                CharSequence description = error != null ? error.getDescription() : null;
                logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "❌ [ChatWebView] 页面加载错误: code=" + numValueOf + ", desc=" + ((Object) description) + ", url=" + (request != null ? request.getUrl() : null));
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(detail, "detail");
                ChatWebView.this.k();
                ChatWebView.this.l();
                if (ChatWebView.this.allMessages.isEmpty()) {
                    return true;
                }
                ChatWebView chatWebView = ChatWebView.this;
                ChatWebView.updateMessages$default(chatWebView, chatWebView.allMessages, false, 2, null);
                return true;
            }
        });
    }

    public static /* synthetic */ void updateMessages$default(ChatWebView chatWebView, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        chatWebView.updateMessages(list, z);
    }

    public final void appendStreamingContent(@NotNull final String messageId, @NotNull final String content) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.length() != 0) {
            final String json = this.gson.toJson(content);
            i(new Function0() { // from class: com.mathsolvenow.panda.ui.main.aitutor.v
                public final Object invoke() {
                    return ChatWebView.f(messageId, content, this, json);
                }
            });
            return;
        }
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⚠️ [ChatWebView.appendStreamingContent] 内容为空，跳过更新 messageId=" + messageId);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        Function1<? super MotionEvent, Unit> function1;
        if (ev != null && ((ev.getAction() == 0 || ev.getAction() == 1) && (function1 = this.onTapEventListener) != null)) {
            function1.invoke(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Nullable
    public final Function1<MotionEvent, Unit> getOnTapEventListener() {
        return this.onTapEventListener;
    }

    @Nullable
    public final Function1<Long, Unit> getOnTryAgainClickListener() {
        return this.onTryAgainClickListener;
    }

    @Nullable
    public final Function2<Boolean, Boolean, Unit> getOnUserScrollListener() {
        return this.onUserScrollListener;
    }

    public final void h() {
        int size = this.pendingActions.size();
        if (size > 0) {
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🚀 [ChatWebView] 执行待执行操作，数量=" + size);
            Iterator<T> it = this.pendingActions.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            this.pendingActions.clear();
        }
    }

    public final void i(Function0<Unit> action) {
        if (this.isReady) {
            action.invoke();
            return;
        }
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⏳ [ChatWebView] WebView 未就绪，加入待执行队列，队列大小=" + (this.pendingActions.size() + 1));
        this.pendingActions.add(action);
    }

    public final void j(WebView webView) {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = "file:///android_asset/flutter_tex/js/chat/ChatView.html?isDark=" + appearanceManager.isDarkMode(context) + "&debug=" + AppConstantInfo.INSTANCE.isDebug();
        webView.loadUrl(str);
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "ChatWebView: 加载 HTML: " + str);
    }

    public final void k() {
        try {
            WebView webView = this.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.destroy();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "removeView error: " + e.getMessage());
        }
    }

    public final void l() {
        removeAllViews();
        WebView webView = new WebView(getContext());
        setupWebView(webView);
        setupWebViewClient(webView);
        setupWebChromeClient(webView);
        setupJavascriptInterface(webView);
        j(webView);
        this.webView = webView;
        addView(webView, -1, -1);
    }

    public final void onDestroy() {
        try {
            WebView webView = this.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onPause() {
        try {
            WebView webView = this.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.onPause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void onResume() {
        try {
            WebView webView = this.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.onResume();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void scrollToBottom() {
        i(new Function0() { // from class: com.mathsolvenow.panda.ui.main.aitutor.w
            public final Object invoke() {
                return ChatWebView.m(this.a);
            }
        });
    }

    public final void setOnTapEventListener(@Nullable Function1<? super MotionEvent, Unit> function1) {
        this.onTapEventListener = function1;
    }

    public final void setOnTryAgainClickListener(@Nullable Function1<? super Long, Unit> function1) {
        this.onTryAgainClickListener = function1;
    }

    public final void setOnUserScrollListener(@Nullable Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.onUserScrollListener = function2;
    }

    public final void updateMessages(@NotNull List<AiTutor> messages, final boolean isFirstLoad) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.allMessages = messages;
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "📨 [ChatWebView.updateMessages] 准备更新消息列表，数量=" + messages.size() + ", isFirstLoad=" + isFirstLoad);
        if (messages.isEmpty()) {
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "⚠️ [ChatWebView.updateMessages] 消息列表为空，跳过更新");
        } else {
            final String json = this.gson.toJson(messages);
            i(new Function0() { // from class: com.mathsolvenow.panda.ui.main.aitutor.u
                public final Object invoke() {
                    return ChatWebView.n(json, isFirstLoad, this);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatWebView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ChatWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatWebView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gson = new Gson();
        this.pendingActions = new ArrayList();
        this.allMessages = CollectionsKt.emptyList();
        l();
    }
}
