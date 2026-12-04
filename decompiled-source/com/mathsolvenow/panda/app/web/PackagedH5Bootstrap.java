package com.mathsolvenow.panda.app.web;

import com.mathsolvenow.panda.ui.vip.VipBuySheet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PackagedH5Bootstrap.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/app/web/PackagedH5Bootstrap;", "", "<init>", "()V", VipBuySheet.DOCUMENT_KEY, "", "html", "script", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PackagedH5Bootstrap {

    @NotNull
    public static final PackagedH5Bootstrap INSTANCE = new PackagedH5Bootstrap();

    @NotNull
    public final String document(@NotNull String html, @NotNull String script) {
        Intrinsics.checkNotNullParameter(html, "html");
        Intrinsics.checkNotNullParameter(script, "script");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("<head(?:\\s[^>]*)?>", RegexOption.IGNORE_CASE), html, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strReplace = StringsKt.replace(script, "</script", "<\\/script", true);
        return StringsKt.replaceRange(html, matchResultFind$default.getRange().getLast() + 1, matchResultFind$default.getRange().getLast() + 1, "<script>" + strReplace + "</script>").toString();
    }
}
