package com.mathsolvenow.panda.ui.detail.v9.render.bridge;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: TexBridgeAdapterV4.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\tR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapterV4;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "Lkotlin/Function0;", "Lcom/mathsolvenow/panda/app/util/TeXViewV4;", "webViewProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "ensureCompatPageLoaded", "()V", "Lorg/json/JSONObject;", "solveContent", "renderCompatHistorySolveContent", "(Lorg/json/JSONObject;)V", "", "monitorDispatch", "(Lorg/json/JSONObject;Z)V", "renderCompatStreamSolveContent", "notifyStreamDone", "a", "Lkotlin/jvm/functions/Function0;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TexBridgeAdapterV4 implements TexBridgeAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<TeXViewV4> webViewProvider;

    public TexBridgeAdapterV4(@NotNull Function0<TeXViewV4> function0) {
        Intrinsics.checkNotNullParameter(function0, "webViewProvider");
        this.webViewProvider = function0;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
    public void ensureCompatPageLoaded() {
        TeXViewV4 teXViewV4 = (TeXViewV4) this.webViewProvider.invoke();
        if (teXViewV4 == null) {
            LogUtils.INSTANCE.debugInfo("TexBridgeAdapterV4", "ensureCompatPageLoaded: texView为空");
        } else {
            teXViewV4.ensureCompatPageLoaded();
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
    public void notifyStreamDone() {
        TeXViewV4 teXViewV4 = (TeXViewV4) this.webViewProvider.invoke();
        if (teXViewV4 == null) {
            LogUtils.INSTANCE.debugInfo("TexBridgeAdapterV4", "notifyStreamDone: texView为空");
        } else {
            teXViewV4.notifyStreamDone();
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
    public void renderCompatHistorySolveContent(@NotNull JSONObject solveContent) {
        Intrinsics.checkNotNullParameter(solveContent, "solveContent");
        renderCompatHistorySolveContent(solveContent, false);
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
    public void renderCompatStreamSolveContent(@NotNull JSONObject solveContent) {
        Intrinsics.checkNotNullParameter(solveContent, "solveContent");
        renderCompatStreamSolveContent(solveContent, false);
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
    public void renderCompatHistorySolveContent(@NotNull JSONObject solveContent, boolean monitorDispatch) {
        Intrinsics.checkNotNullParameter(solveContent, "solveContent");
        TeXViewV4 teXViewV4 = (TeXViewV4) this.webViewProvider.invoke();
        if (teXViewV4 == null) {
            LogUtils.INSTANCE.debugInfo("TexBridgeAdapterV4", "renderCompatHistorySolveContent: texView为空");
        } else {
            teXViewV4.renderCompatHistorySolveContent(solveContent, monitorDispatch);
        }
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter
    public void renderCompatStreamSolveContent(@NotNull JSONObject solveContent, boolean monitorDispatch) {
        Intrinsics.checkNotNullParameter(solveContent, "solveContent");
        TeXViewV4 teXViewV4 = (TeXViewV4) this.webViewProvider.invoke();
        if (teXViewV4 == null) {
            LogUtils.INSTANCE.debugInfo("TexBridgeAdapterV4", "renderCompatStreamSolveContent: texView为空");
        } else {
            teXViewV4.renderCompatStreamSolveContent(solveContent, monitorDispatch);
        }
    }
}
