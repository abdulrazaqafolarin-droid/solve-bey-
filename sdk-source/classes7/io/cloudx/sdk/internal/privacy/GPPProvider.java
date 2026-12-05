package io.cloudx.sdk.internal.privacy;

import android.content.Context;
import io.cloudx.sdk.internal.util.ContextSingleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GPPProviderImpl.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0003H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/internal/privacy/GPPProvider;", "", "gppString", "", "gppSid", "", "", "decodeGpp", "Lio/cloudx/sdk/internal/privacy/GppConsent;", "target", "Lio/cloudx/sdk/internal/privacy/GppTarget;", "decodeTcString", "tcString", "extractTcStringFromGpp", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GPPProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: compiled from: GPPProviderImpl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/privacy/GPPProvider$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "instance", "(Landroid/content/Context;)Lio/cloudx/sdk/internal/privacy/GPPProvider;", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/privacy/GPPProviderImpl;", "b", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "singleton", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final ContextSingleton<GPPProviderImpl> singleton = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.privacy.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GPPProvider.Companion.b((Context) obj);
            }
        });

        public static final GPPProviderImpl b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return GPPProviderImpl.INSTANCE.create(context);
        }

        @NotNull
        public final GPPProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return singleton.get(context);
        }
    }

    /* JADX INFO: compiled from: GPPProviderImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ GppConsent decodeGpp$default(GPPProvider gPPProvider, GppTarget gppTarget, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeGpp");
            }
            if ((i & 1) != 0) {
                gppTarget = null;
            }
            return gPPProvider.decodeGpp(gppTarget);
        }
    }

    @Nullable
    GppConsent decodeGpp(@Nullable GppTarget target);

    @Nullable
    GppConsent decodeTcString(@NotNull String tcString);

    @Nullable
    String extractTcStringFromGpp();

    @Nullable
    List<Integer> gppSid();

    @Nullable
    String gppString();
}
