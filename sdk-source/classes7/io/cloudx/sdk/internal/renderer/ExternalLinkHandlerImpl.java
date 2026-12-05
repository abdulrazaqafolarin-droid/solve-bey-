package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ExternalLinkHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/renderer/ExternalLinkHandlerImpl;", "Lio/cloudx/sdk/internal/renderer/ExternalLinkHandler;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "uri", "", "invoke", "(Ljava/lang/String;)Z", "a", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalLinkHandlerImpl implements ExternalLinkHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public ExternalLinkHandlerImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // io.cloudx.sdk.internal.renderer.ExternalLinkHandler
    public boolean invoke(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ExternalLinkHandlerKt.a(this.context, uri);
    }
}
