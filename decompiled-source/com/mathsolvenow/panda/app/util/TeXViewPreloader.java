package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXViewPreloader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0003J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewPreloader;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$TeXViewType;", "type", "", "preload", "(Landroid/content/Context;Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$TeXViewType;)V", "activityContext", "Landroid/view/View;", "getPreloadedWebView", "(Landroid/content/Context;Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$TeXViewType;)Landroid/view/View;", "", "isReady", "(Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$TeXViewType;)Z", "clear", "(Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$TeXViewType;)V", "clearAll", "reloadIfNeeded", "f", "Lcom/mathsolvenow/panda/app/util/TeXViewV3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)Lcom/mathsolvenow/panda/app/util/TeXViewV3;", "Lcom/mathsolvenow/panda/app/util/TeXViewV4;", "e", "(Landroid/content/Context;)Lcom/mathsolvenow/panda/app/util/TeXViewV4;", "Landroid/webkit/WebView;", "webView", "h", "(Landroid/webkit/WebView;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$PreloadEntry;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "preloadPool", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "mainHandler", "TeXViewType", "PreloadEntry", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTeXViewPreloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeXViewPreloader.kt\ncom/mathsolvenow/panda/app/util/TeXViewPreloader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1869#2,2:296\n*S KotlinDebug\n*F\n+ 1 TeXViewPreloader.kt\ncom/mathsolvenow/panda/app/util/TeXViewPreloader\n*L\n278#1:296,2\n*E\n"})
public final class TeXViewPreloader {

    @NotNull
    public static final TeXViewPreloader INSTANCE = new TeXViewPreloader();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<TeXViewType, PreloadEntry> preloadPool = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: TeXViewPreloader.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$PreloadEntry;", "", "Ljava/lang/ref/SoftReference;", "Landroid/view/View;", "webView", "Landroid/content/MutableContextWrapper;", "contextWrapper", "<init>", "(Ljava/lang/ref/SoftReference;Landroid/content/MutableContextWrapper;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/ref/SoftReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/ref/SoftReference;", "Landroid/content/MutableContextWrapper;", "()Landroid/content/MutableContextWrapper;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PreloadEntry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SoftReference<View> webView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MutableContextWrapper contextWrapper;

        public PreloadEntry(@NotNull SoftReference<View> softReference, @NotNull MutableContextWrapper mutableContextWrapper) {
            Intrinsics.checkNotNullParameter(softReference, "webView");
            Intrinsics.checkNotNullParameter(mutableContextWrapper, "contextWrapper");
            this.webView = softReference;
            this.contextWrapper = mutableContextWrapper;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MutableContextWrapper getContextWrapper() {
            return this.contextWrapper;
        }

        @NotNull
        public final SoftReference<View> b() {
            return this.webView;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreloadEntry)) {
                return false;
            }
            PreloadEntry preloadEntry = (PreloadEntry) other;
            return Intrinsics.areEqual(this.webView, preloadEntry.webView) && Intrinsics.areEqual(this.contextWrapper, preloadEntry.contextWrapper);
        }

        public int hashCode() {
            return (this.webView.hashCode() * 31) + this.contextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreloadEntry(webView=" + this.webView + ", contextWrapper=" + this.contextWrapper + ")";
        }
    }

    /* JADX INFO: compiled from: TeXViewPreloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewPreloader$TeXViewType;", "", "<init>", "(Ljava/lang/String;I)V", "V3", "V4", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum TeXViewType {
        V3,
        V4;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<TeXViewType> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: TeXViewPreloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TeXViewType.values().length];
            try {
                iArr[TeXViewType.V3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TeXViewType.V4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void c(TeXViewType teXViewType) {
        PreloadEntry preloadEntry = preloadPool.get(teXViewType);
        if (preloadEntry == null) {
            return;
        }
        View view = preloadEntry.b().get();
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                if (view instanceof TeXViewV3) {
                    ((TeXViewV3) view).destroy();
                } else if (view instanceof TeXViewV4) {
                    ((TeXViewV4) view).destroy();
                }
                LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + teXViewType + "] 预加载的 WebView 已清理");
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + teXViewType + "] 清理失败: " + e.getMessage());
            }
        }
        preloadPool.remove(teXViewType);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean g(Context context, TeXViewType teXViewType) throws NoWhenBranchMatchedException {
        INSTANCE.f(context, teXViewType);
        return false;
    }

    public final void clear(@NotNull final TeXViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        mainHandler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.t0
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewPreloader.c(type);
            }
        });
    }

    public final void clearAll() {
        Iterator it = TeXViewType.getEntries().iterator();
        while (it.hasNext()) {
            INSTANCE.clear((TeXViewType) it.next());
        }
    }

    public final TeXViewV3 d(Context context) {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("TeXViewPreloader", "[V3] 开始创建 TeXViewV3 实例...");
        TeXViewV3 teXViewV3 = new TeXViewV3(context, null, 0, 6, null);
        logUtils.debugInfo("TeXViewPreloader", "[V3] TeXViewV3 实例创建完成");
        teXViewV3.setCallback(new TeXViewV3.Callback() { // from class: com.mathsolvenow.panda.app.util.TeXViewPreloader$createTeXViewV3$1
            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onHeightChange(int i) {
                TeXViewV3.Callback.DefaultImpls.onHeightChange(this, i);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onPageFinished() {
                LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "✅ [V3] markdown-renderer 页面预加载完成");
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onReAnswerClick() {
                TeXViewV3.Callback.DefaultImpls.onReAnswerClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onReady() {
                TeXViewV3.Callback.DefaultImpls.onReady(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onScrollBoundaryChanged(boolean z, boolean z2) {
                TeXViewV3.Callback.DefaultImpls.onScrollBoundaryChanged(this, z, z2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onStepAsk(String str, String str2, String str3, String str4, int i) {
                TeXViewV3.Callback.DefaultImpls.onStepAsk(this, str, str2, str3, str4, i);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onStepAskClick(String str, String str2, String str3) {
                TeXViewV3.Callback.DefaultImpls.onStepAskClick(this, str, str2, str3);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onStepComplete() {
                TeXViewV3.Callback.DefaultImpls.onStepComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onTypingComplete() {
                TeXViewV3.Callback.DefaultImpls.onTypingComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
            public void onUserScrollContent() {
                TeXViewV3.Callback.DefaultImpls.onUserScrollContent(this);
            }
        });
        teXViewV3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        logUtils.debugInfo("TeXViewPreloader", "[V3] Callback 已设置，等待页面加载完成...");
        return teXViewV3;
    }

    public final TeXViewV4 e(Context context) {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("TeXViewPreloader", "[V4] 开始创建 TeXViewV4 实例...");
        final TeXViewV4 teXViewV4 = new TeXViewV4(context, null, 0, 6, null);
        logUtils.debugInfo("TeXViewPreloader", "[V4] TeXViewV4 实例创建完成");
        teXViewV4.setCallback(new TeXViewV4.Callback() { // from class: com.mathsolvenow.panda.app.util.TeXViewPreloader$createTeXViewV4$1
            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onAnnotationSelected(String str) {
                TeXViewV4.Callback.DefaultImpls.onAnnotationSelected(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onAskHistoryClick() {
                TeXViewV4.Callback.DefaultImpls.onAskHistoryClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onChemistryCopy(String str) {
                TeXViewV4.Callback.DefaultImpls.onChemistryCopy(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onChemistryFullscreen(String str) {
                TeXViewV4.Callback.DefaultImpls.onChemistryFullscreen(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onCompatSolveContentDispatched() {
                TeXViewV4.Callback.DefaultImpls.onCompatSolveContentDispatched(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onCopyText(String str, String str2, String str3) {
                TeXViewV4.Callback.DefaultImpls.onCopyText(this, str, str2, str3);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onGraphFullScreenClick(String str) {
                TeXViewV4.Callback.DefaultImpls.onGraphFullScreenClick(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onGraphLoadError() {
                TeXViewV4.Callback.DefaultImpls.onGraphLoadError(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onGraphTypingComplete() {
                TeXViewV4.Callback.DefaultImpls.onGraphTypingComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onH5Analytics(JSONObject jSONObject) {
                TeXViewV4.Callback.DefaultImpls.onH5Analytics(this, jSONObject);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onH5StepAsk(String str, String str2, String str3, Integer num, Integer num2) {
                TeXViewV4.Callback.DefaultImpls.onH5StepAsk(this, str, str2, str3, num, num2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHeightChange(int i) {
                TeXViewV4.Callback.DefaultImpls.onHeightChange(this, i);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionNoClick() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionNoClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionTellClick() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionTellClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionVisible() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionVisible(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionYesClick() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionYesClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onIllustrationDownload(String str) {
                TeXViewV4.Callback.DefaultImpls.onIllustrationDownload(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onIllustrationFullscreen(String str) {
                TeXViewV4.Callback.DefaultImpls.onIllustrationFullscreen(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onImageGalleryClick(int i, String str) {
                TeXViewV4.Callback.DefaultImpls.onImageGalleryClick(this, i, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onJsxGraphFullscreen(String str, String str2) {
                TeXViewV4.Callback.DefaultImpls.onJsxGraphFullscreen(this, str, str2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onPageFinished() {
                LogUtils logUtils2 = LogUtils.INSTANCE;
                logUtils2.debugInfo("TeXViewPreloader", "✅ [V4] onPageFinished 触发，开始预加载 bundle.js");
                TeXViewPreloader.INSTANCE.h(teXViewV4);
                logUtils2.debugInfo("TeXViewPreloader", "✅ [V4] 预加载完成，状态已更新");
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onPlotlyFullscreen(String str, String str2) {
                TeXViewV4.Callback.DefaultImpls.onPlotlyFullscreen(this, str, str2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onReAnswerClick() {
                TeXViewV4.Callback.DefaultImpls.onReAnswerClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onReady() {
                TeXViewV4.Callback.DefaultImpls.onReady(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onRenderProcessGone(boolean z) {
                TeXViewV4.Callback.DefaultImpls.onRenderProcessGone(this, z);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onScrollToOffset(int i, boolean z) {
                TeXViewV4.Callback.DefaultImpls.onScrollToOffset(this, i, z);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onSectionTabClick(String str, String str2) {
                TeXViewV4.Callback.DefaultImpls.onSectionTabClick(this, str, str2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onStepAsk(String str, String str2, String str3, String str4, int i) {
                TeXViewV4.Callback.DefaultImpls.onStepAsk(this, str, str2, str3, str4, i);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onStepAskClick(String str, String str2, String str3) {
                TeXViewV4.Callback.DefaultImpls.onStepAskClick(this, str, str2, str3);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onStepComplete() {
                TeXViewV4.Callback.DefaultImpls.onStepComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onTableFullscreen(String str) {
                TeXViewV4.Callback.DefaultImpls.onTableFullscreen(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onTypingComplete() {
                TeXViewV4.Callback.DefaultImpls.onTypingComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onUpgradeVipClick() {
                TeXViewV4.Callback.DefaultImpls.onUpgradeVipClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onVideoEntryClick(String str) {
                TeXViewV4.Callback.DefaultImpls.onVideoEntryClick(this, str);
            }
        });
        teXViewV4.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        logUtils.debugInfo("TeXViewPreloader", "[V4] Callback 已设置，等待页面加载完成...");
        return teXViewV4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"SetJavaScriptEnabled"})
    public final void f(Context context, TeXViewType type) throws NoWhenBranchMatchedException {
        Object objD;
        ConcurrentHashMap<TeXViewType, PreloadEntry> concurrentHashMap = preloadPool;
        PreloadEntry preloadEntry = concurrentHashMap.get(type);
        if (preloadEntry == null || preloadEntry.b().get() == null) {
            try {
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.debugInfo("TeXViewPreloader", "🚀 [" + type + "] 主线程空闲，开始预加载...");
                MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context.getApplicationContext());
                int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i == 1) {
                    objD = d(mutableContextWrapper);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    objD = e(mutableContextWrapper);
                }
                concurrentHashMap.put(type, new PreloadEntry(new SoftReference(objD), mutableContextWrapper));
                logUtils.debugInfo("TeXViewPreloader", "[" + type + "] 实例已创建，等待加载完成...");
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + type + "] 预加载失败: " + e.getMessage());
                preloadPool.remove(type);
            }
        }
    }

    @Nullable
    public final View getPreloadedWebView(@NotNull Context activityContext, @NotNull TeXViewType type) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap<TeXViewType, PreloadEntry> concurrentHashMap = preloadPool;
        PreloadEntry preloadEntry = concurrentHashMap.get(type);
        if (preloadEntry == null) {
            LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + type + "] 预加载池中无此类型");
            return null;
        }
        View view = preloadEntry.b().get();
        if (view == null) {
            LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "⚠️ [" + type + "] 预加载的 WebView 不可用");
            return null;
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("TeXViewPreloader", "✅ [" + type + "] 获取预加载的 WebView 成功");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        preloadEntry.getContextWrapper().setBaseContext(activityContext);
        logUtils.debugInfo("TeXViewPreloader", "✅ [" + type + "] Context 已切换到 Activity");
        concurrentHashMap.remove(type);
        return view;
    }

    public final void h(WebView webView) {
        try {
            LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "触发 bundle.js 预加载...");
            webView.evaluateJavascript("(function() {\n    if (typeof MathJaxLoader !== 'undefined' && MathJaxLoader.ensureLoaded) {\n        MathJaxLoader.ensureLoaded()\n            .then(function() { console.log('✅ bundle.js 预加载完成'); })\n            .catch(function(err) { console.error('❌ bundle.js 预加载失败:', err); });\n    }\n})();", null);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "预加载 bundle.js 失败: " + e.getMessage());
        }
    }

    public final boolean isReady(@NotNull TeXViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        PreloadEntry preloadEntry = preloadPool.get(type);
        return (preloadEntry == null || preloadEntry.b().get() == null) ? false : true;
    }

    public final void preload(@NotNull final Context context, @NotNull final TeXViewType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (FirebaseConfigManager.INSTANCE.getBoolean("isCloseV9WebPre")) {
            return;
        }
        PreloadEntry preloadEntry = preloadPool.get(type);
        if (preloadEntry != null && preloadEntry.b().get() != null) {
            LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + type + "] 预加载已在进行中或已完成，跳过");
            return;
        }
        LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + type + "] 预加载已提交，等待主线程空闲...");
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.mathsolvenow.panda.app.util.u0
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return TeXViewPreloader.g(context, type);
            }
        });
    }

    public final void reloadIfNeeded(@NotNull Context context, @NotNull TeXViewType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        PreloadEntry preloadEntry = preloadPool.get(type);
        if (preloadEntry == null || preloadEntry.b().get() == null) {
            LogUtils.INSTANCE.debugInfo("TeXViewPreloader", "[" + type + "] 重新预加载...");
            preload(context, type);
        }
    }
}
