package com.mathsolvenow.web.page;

import com.mathsolvenow.web.bridge.BridgeRuntime;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BridgeMounter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/web/page/BridgeMounter;", "", "runtime", "Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "getRuntime", "()Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "mount", "", "replaceDocumentScript", "script", "", "injectDocumentScript", "", "url", "dispose", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BridgeMounter {
    void dispose();

    @NotNull
    BridgeRuntime getRuntime();

    void injectDocumentScript(@Nullable String url);

    boolean mount();

    boolean replaceDocumentScript(@Nullable String script);

    /* JADX INFO: compiled from: BridgeMounter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void injectDocumentScript(@NotNull BridgeMounter bridgeMounter, @Nullable String str) {
        }
    }
}
