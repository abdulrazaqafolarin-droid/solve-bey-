package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.page.WebPageExtension;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class AppWebFragment$createWebView$host$4 extends FunctionReferenceImpl implements Function1<WebEngine, WebPageExtension> {
    public AppWebFragment$createWebView$host$4(Object obj) {
        super(1, obj, AppWebFragment.class, "remoteProtocol", "remoteProtocol(Lcom/mathsolvenow/web/engine/WebEngine;)Lcom/mathsolvenow/web/page/WebPageExtension;", 0);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final WebPageExtension invoke(WebEngine webEngine) {
        Intrinsics.checkNotNullParameter(webEngine, "p0");
        return ((AppWebFragment) ((CallableReference) this).receiver).I0(webEngine);
    }
}
