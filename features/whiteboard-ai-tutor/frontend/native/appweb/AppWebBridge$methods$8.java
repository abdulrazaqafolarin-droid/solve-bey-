package com.mathsolvenow.panda.ui.appweb;

import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AppWebBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class AppWebBridge$methods$8 extends FunctionReferenceImpl implements Function2<JsonObject, String, AppWebBridge.Message> {
    public AppWebBridge$methods$8(Object obj) {
        super(2, obj, AppWebBridge.class, "parseSaveFile", "parseSaveFile(Lcom/google/gson/JsonObject;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", 0);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AppWebBridge.Message invoke(JsonObject jsonObject, String str) {
        return ((AppWebBridge) ((CallableReference) this).receiver).G(jsonObject, str);
    }
}
