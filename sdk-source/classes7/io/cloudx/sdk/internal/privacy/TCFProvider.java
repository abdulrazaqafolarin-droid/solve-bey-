package io.cloudx.sdk.internal.privacy;

import android.content.Context;
import io.cloudx.sdk.internal.util.ContextSingleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TCFProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/privacy/TCFProvider;", "", "tcString", "", "gdprApplies", "", "()Ljava/lang/Boolean;", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TCFProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: compiled from: TCFProvider.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/privacy/TCFProvider$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/privacy/TCFProvider;", "instance", "(Landroid/content/Context;)Lio/cloudx/sdk/internal/privacy/TCFProvider;", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/privacy/TCFProviderImpl;", "b", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "singleton", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final ContextSingleton<TCFProviderImpl> singleton = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.privacy.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TCFProvider.Companion.b((Context) obj);
            }
        });

        public static final TCFProviderImpl b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return TCFProviderImpl.INSTANCE.create(context);
        }

        @NotNull
        public final TCFProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return singleton.get(context);
        }
    }

    @Nullable
    Boolean gdprApplies();

    @Nullable
    String tcString();
}
