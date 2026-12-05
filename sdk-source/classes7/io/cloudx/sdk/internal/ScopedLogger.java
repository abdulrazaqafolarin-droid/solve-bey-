package io.cloudx.sdk.internal;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXLogger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ!\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/cloudx/sdk/internal/ScopedLogger;", "Lio/cloudx/sdk/CloudXLogger;", "", "component", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "message", "", "throwable", "", "v", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "d", "i", "w", "e", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScopedLogger implements CloudXLogger {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String component;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final String adUnitId;

    public ScopedLogger(@NotNull String component, @Nullable String str) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
        this.adUnitId = str;
    }

    public final String a(String message) {
        if (this.adUnitId == null) {
            return message;
        }
        return '[' + this.adUnitId + "] " + message;
    }

    @Override // io.cloudx.sdk.CloudXLogger
    public void d(@NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        CXLogger.INSTANCE.d(this.component, a(message), throwable);
    }

    @Override // io.cloudx.sdk.CloudXLogger
    public void e(@NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        CXLogger.INSTANCE.e(this.component, a(message), throwable);
    }

    @Override // io.cloudx.sdk.CloudXLogger
    public void i(@NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        CXLogger.INSTANCE.i(this.component, a(message), throwable);
    }

    @Override // io.cloudx.sdk.CloudXLogger
    public void v(@NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        CXLogger.INSTANCE.v(this.component, a(message), throwable);
    }

    @Override // io.cloudx.sdk.CloudXLogger
    public void w(@NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        CXLogger.INSTANCE.w(this.component, a(message), throwable);
    }

    public /* synthetic */ ScopedLogger(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
