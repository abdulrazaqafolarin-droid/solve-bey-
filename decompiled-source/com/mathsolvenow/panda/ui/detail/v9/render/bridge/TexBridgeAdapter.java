package com.mathsolvenow.panda.ui.detail.v9.render.bridge;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: TexBridgeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "", "ensureCompatPageLoaded", "", "renderCompatHistorySolveContent", "solveContent", "Lorg/json/JSONObject;", "monitorDispatch", "", "renderCompatStreamSolveContent", "notifyStreamDone", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TexBridgeAdapter {

    /* JADX INFO: compiled from: TexBridgeAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void renderCompatHistorySolveContent(@NotNull TexBridgeAdapter texBridgeAdapter, @NotNull JSONObject jSONObject, boolean z) {
            Intrinsics.checkNotNullParameter(jSONObject, "solveContent");
            texBridgeAdapter.renderCompatHistorySolveContent(jSONObject);
        }

        public static void renderCompatStreamSolveContent(@NotNull TexBridgeAdapter texBridgeAdapter, @NotNull JSONObject jSONObject, boolean z) {
            Intrinsics.checkNotNullParameter(jSONObject, "solveContent");
            texBridgeAdapter.renderCompatStreamSolveContent(jSONObject);
        }
    }

    void ensureCompatPageLoaded();

    void notifyStreamDone();

    void renderCompatHistorySolveContent(@NotNull JSONObject solveContent);

    void renderCompatHistorySolveContent(@NotNull JSONObject solveContent, boolean monitorDispatch);

    void renderCompatStreamSolveContent(@NotNull JSONObject solveContent);

    void renderCompatStreamSolveContent(@NotNull JSONObject solveContent, boolean monitorDispatch);
}
