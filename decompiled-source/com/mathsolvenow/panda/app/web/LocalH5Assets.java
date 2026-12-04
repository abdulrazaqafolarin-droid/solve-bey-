package com.mathsolvenow.panda.app.web;

import android.content.Context;
import androidx.webkit.WebViewAssetLoader;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocalH5Assets.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/app/web/LocalH5Assets;", "", "<init>", "()V", "", "assetPath", "url", "(Ljava/lang/String;)Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "isBridgeDemoAsset", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "Landroidx/webkit/WebViewAssetLoader;", "createAssetLoader", "(Landroid/content/Context;)Landroidx/webkit/WebViewAssetLoader;", "a", "Ljava/lang/String;", "getORIGIN", "()Ljava/lang/String;", "ORIGIN", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalH5Assets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalH5Assets.kt\ncom/mathsolvenow/panda/app/web/LocalH5Assets\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n2746#2,3:42\n*S KotlinDebug\n*F\n+ 1 LocalH5Assets.kt\ncom/mathsolvenow/panda/app/web/LocalH5Assets\n*L\n32#1:42,3\n*E\n"})
public final class LocalH5Assets {

    @NotNull
    public static final LocalH5Assets INSTANCE = new LocalH5Assets();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final String ORIGIN = "https://appassets.androidplatform.net";

    @NotNull
    public final WebViewAssetLoader createAssetLoader(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WebViewAssetLoader webViewAssetLoaderBuild = new WebViewAssetLoader.Builder().addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(context.getApplicationContext())).build();
        Intrinsics.checkNotNullExpressionValue(webViewAssetLoaderBuild, "build(...)");
        return webViewAssetLoaderBuild;
    }

    @NotNull
    public final String getORIGIN() {
        return ORIGIN;
    }

    public final boolean isBridgeDemoAsset(@Nullable String path) {
        if (path != null && StringsKt.startsWith$default(path, "/assets/bridge/", false, 2, (Object) null) && !StringsKt.contains$default(path, '\\', false, 2, (Object) null)) {
            List<String> listSplit$default = StringsKt.split$default(path, new char[]{'/'}, false, 0, 6, (Object) null);
            if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
                return true;
            }
            for (String str : listSplit$default) {
                if (Intrinsics.areEqual(str, ".") || Intrinsics.areEqual(str, "..")) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final String url(@NotNull String assetPath) {
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        return ORIGIN + "/assets/" + StringsKt.trimStart(assetPath, new char[]{'/'});
    }
}
