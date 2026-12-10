package com.mathsolvenow.web.page;

import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mathsolvenow.web.engine.WebEngineClient;
import com.mathsolvenow.web.engine.WebEngineDownloadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebPageContainer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0012H&R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/web/page/WebPageExtension;", "", "client", "Lcom/mathsolvenow/web/engine/WebEngineClient;", "getClient", "()Lcom/mathsolvenow/web/engine/WebEngineClient;", "chromeClient", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "getChromeClient", "()Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "downloadListener", "Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "getDownloadListener", "()Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "mount", "", "ready", "Lkotlin/Function0;", "", "onDocumentChanged", "injectDocumentScript", "url", "", "onBrowserNavigation", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebPageExtension {
    void close();

    @Nullable
    WebEngineChromeClient getChromeClient();

    @Nullable
    WebEngineClient getClient();

    @Nullable
    WebEngineDownloadListener getDownloadListener();

    void injectDocumentScript(@Nullable String url);

    boolean mount(@NotNull Function0<Unit> ready);

    void onBrowserNavigation(@Nullable String url);

    void onDocumentChanged();

    /* JADX INFO: compiled from: WebPageContainer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static WebEngineChromeClient getChromeClient(@NotNull WebPageExtension webPageExtension) {
            return null;
        }

        @Nullable
        public static WebEngineClient getClient(@NotNull WebPageExtension webPageExtension) {
            return null;
        }

        @Nullable
        public static WebEngineDownloadListener getDownloadListener(@NotNull WebPageExtension webPageExtension) {
            return null;
        }

        public static void onDocumentChanged(@NotNull WebPageExtension webPageExtension) {
        }

        public static void injectDocumentScript(@NotNull WebPageExtension webPageExtension, @Nullable String str) {
        }

        public static void onBrowserNavigation(@NotNull WebPageExtension webPageExtension, @Nullable String str) {
        }
    }
}
