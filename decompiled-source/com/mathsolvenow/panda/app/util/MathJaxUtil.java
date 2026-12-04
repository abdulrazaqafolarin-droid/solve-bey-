package com.mathsolvenow.panda.app.util;

import android.content.Context;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MathJaxUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/util/MathJaxUtil;", "", "<init>", "()V", "loadHtmlToWebView", "", "webView", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "textToInsert", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathJaxUtil {

    @NotNull
    public static final MathJaxUtil INSTANCE = new MathJaxUtil();

    public final void loadHtmlToWebView(@NotNull WebView webView, @NotNull Context context, @NotNull String textToInsert) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textToInsert, "textToInsert");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadDataWithBaseURL("file:///android_asset/flutter_tex/js/mathpix/", "\n            <!DOCTYPE html>\n            <html lang=\"en\" data-lt-installed=\"true\">\n            <head>\n              <meta charset=\"utf-8\">\n              <script>\n                let script = document.createElement('script');\n                script.src = \"file:///android_asset/flutter_tex/js/mathpix/bundle.js\";\n                document.head.append(script);\n        \n                // 检查 markdownToHTML 函数是否可用\n                function checkMarkdownToHTML() {\n                    if (typeof window.markdownToHTML === 'function') {\n                        clearInterval(checker);\n        \n                        const input = \"" + textToInsert + "\";\n                        const output = document.getElementById('output');\n                        const options = { htmlTags: true };\n                        const html = window.markdownToHTML(input, options);\n                        output.innerHTML = html;\n                    }\n                }\n        \n                var checker = setInterval(checkMarkdownToHTML, 10);\n              </script>\n            </head>\n        \n            <body>\n              <div id=\"frame\">\n                <br clear=\"all\">\n                <div id=\"output\">" + textToInsert + "</div> <!-- 直接显示 textToInsert -->\n              </div>\n            </body>\n            </html>\n            ", "text/html", C.UTF8_NAME, null);
    }
}
