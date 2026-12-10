package com.mathsolvenow.panda.ui.appweb;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TutorNativeBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorNativeBridge;", "", "<init>", "()V", "", "requestId", "backScript", "(Ljava/lang/String;)Ljava/lang/String;", "source", "result", "paymentScript", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "getScript", "()Ljava/lang/String;", "script", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTutorNativeBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TutorNativeBridge.kt\ncom/mathsolvenow/panda/ui/appweb/TutorNativeBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
public final class TutorNativeBridge {

    @NotNull
    public static final TutorNativeBridge INSTANCE = new TutorNativeBridge();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final String script = "if (window.top === window) {\n  window.AiTutor = Object.freeze({ postMessage: function (raw) {\n    var body = JSON.parse(raw);\n    if (!window.__solvelyBridgeNonce) throw new Error('bridge_not_ready');\n    window.pocHybridCall.postMessage(JSON.stringify({\n      channel: 'pocHybridCall', documentNonce: window.__solvelyBridgeNonce,\n      body: { method: 'tutorVoice', params: body }\n    }));\n  }});\n}";

    @NotNull
    public final String backScript(@NotNull String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", requestId);
        return "window.dispatchEvent(new CustomEvent('solvely:back', {detail:" + new Gson().toJson(jsonObject) + "}));";
    }

    @NotNull
    public final String getScript() {
        return script;
    }

    @NotNull
    public final String paymentScript(@NotNull String requestId, @NotNull String source, @NotNull String result) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("source", source);
        jsonObject.addProperty("result", result);
        return AppWebBridge.replyScript$default(AppWebBridge.INSTANCE, requestId, jsonObject, null, null, 12, null) + "window.dispatchEvent(new CustomEvent('solvely:paywall-result', {detail:" + new Gson().toJson(jsonObject) + "}));";
    }
}
