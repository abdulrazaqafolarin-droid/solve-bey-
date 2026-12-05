package io.cloudx.sdk.internal.renderer;

import android.webkit.WebView;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BaseWebView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u001f\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/renderer/BaseWebView;", "Lkotlin/Function0;", "", "onClick", "(Lio/cloudx/sdk/internal/renderer/BaseWebView;Lkotlin/jvm/functions/Function0;)V", "Landroid/webkit/WebView;", "", JsonStorageKeyNames.DATA_KEY, "loadDataWithDefaultBaseUrl", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "toHtml", "applyCSSRenderingFix", "(Ljava/lang/String;)Ljava/lang/String;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BaseWebViewKt {
    @NotNull
    public static final String applyCSSRenderingFix(@NotNull String toHtml) {
        Intrinsics.checkNotNullParameter(toHtml, "toHtml");
        return "\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\">\n    <style> body { margin:0; padding:0; overflow:hidden; } </style>\n" + toHtml;
    }

    public static final void loadDataWithDefaultBaseUrl(@NotNull WebView webView, @NotNull String data) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        webView.loadDataWithBaseURL("https://appassets.androidplatform.net", data, "text/html", "utf-8", null);
    }

    public static final void onClick(@NotNull BaseWebView baseWebView, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(baseWebView, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        baseWebView.setOnTouchListener(OnClickOnTouchCompatKt.createOnClickOnTouchCompatListener(onClick));
    }
}
