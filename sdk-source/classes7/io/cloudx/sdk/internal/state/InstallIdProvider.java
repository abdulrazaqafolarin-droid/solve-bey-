package io.cloudx.sdk.internal.state;

import android.content.Context;
import io.cloudx.sdk.internal.state.InstallIdProvider;
import io.cloudx.sdk.internal.util.ContextSingleton;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: InstallIdProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/state/InstallIdProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/io/File;", "file", "", "c", "(Ljava/io/File;)Ljava/lang/String;", "a", "Landroid/content/Context;", "b", "Lkotlin/Lazy;", "getInstallId", "()Ljava/lang/String;", "installId", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstallIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallIdProvider.kt\nio/cloudx/sdk/internal/state/InstallIdProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class InstallIdProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<InstallIdProvider> c = new ContextSingleton<>(new Function1() { // from class: b2.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return InstallIdProvider.e((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy installId;

    /* JADX INFO: compiled from: InstallIdProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/state/InstallIdProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/state/InstallIdProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InstallIdProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (InstallIdProvider) InstallIdProvider.c.get(context);
        }

        public Companion() {
        }
    }

    public InstallIdProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.installId = LazyKt.lazy(new Function0() { // from class: b2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InstallIdProvider.d(this.a);
            }
        });
    }

    public static final String d(InstallIdProvider installIdProvider) {
        File file = new File(installIdProvider.context.getNoBackupFilesDir(), "cloudx_install_id");
        if (!file.exists()) {
            return installIdProvider.c(file);
        }
        String text$default = FilesKt.readText$default(file, null, 1, null);
        String str = StringsKt.isBlank(text$default) ? null : text$default;
        return str == null ? installIdProvider.c(file) : str;
    }

    public static final InstallIdProvider e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InstallIdProvider(context);
    }

    public final String c(File file) {
        String strRandomUUID = UtilsKt.randomUUID();
        FilesKt.writeText$default(file, strRandomUUID, null, 2, null);
        return strRandomUUID;
    }

    @NotNull
    public final String getInstallId() {
        return (String) this.installId.getValue();
    }
}
