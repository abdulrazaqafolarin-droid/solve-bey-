package io.cloudx.sdk.internal.appinfo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import com.applovin.impl.sdk.c1;
import com.applovin.impl.sdk.r0;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProvider;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProviderKt;
import io.cloudx.sdk.internal.util.ContextSingleton;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InstallSourceProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lio/cloudx/sdk/internal/appinfo/InstallSourceProvider;", "", "Landroid/content/Context;", "appContext", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "buildInfo", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;)V", "", "getInstallerPackage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()Ljava/lang/String;", "a", "Landroid/content/Context;", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "Lio/cloudx/sdk/CloudXLogger;", "c", "Lio/cloudx/sdk/CloudXLogger;", "logger", "d", "Ljava/lang/String;", "cachedInstallerPackage", "", "e", "Z", "fetched", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstallSourceProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallSourceProvider.kt\nio/cloudx/sdk/internal/appinfo/InstallSourceProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class InstallSourceProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<InstallSourceProvider> f = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.appinfo.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return InstallSourceProvider.c((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BuildInfoProvider buildInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public volatile String cachedInstallerPackage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile boolean fetched;

    /* JADX INFO: compiled from: InstallSourceProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/appinfo/InstallSourceProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/appinfo/InstallSourceProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InstallSourceProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (InstallSourceProvider) InstallSourceProvider.f.get(context);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.appinfo.InstallSourceProvider$getInstallerPackage$2, reason: invalid class name */
    /* JADX INFO: compiled from: InstallSourceProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.appinfo.InstallSourceProvider$getInstallerPackage$2", f = "InstallSourceProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InstallSourceProvider.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strB;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                strB = InstallSourceProvider.this.b();
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                InstallSourceProvider.this.logger.w("Failed to resolve installer package", e2);
                strB = null;
            }
            InstallSourceProvider.this.cachedInstallerPackage = strB;
            InstallSourceProvider.this.fetched = true;
            return strB;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public InstallSourceProvider(@NotNull Context appContext, @NotNull BuildInfoProvider buildInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
        this.appContext = appContext;
        this.buildInfo = buildInfo;
        this.logger = CXLogger.INSTANCE.forComponent("InstallSourceProvider");
    }

    public static final InstallSourceProvider c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InstallSourceProvider(context, BuildInfoProviderKt.BuildInfoProvider());
    }

    @SuppressLint({"NewApi"})
    public final String b() {
        PackageManager packageManager = this.appContext.getPackageManager();
        String packageName = this.appContext.getPackageName();
        String strA = this.buildInfo.isAtLeastR() ? c1.a(r0.a(packageManager, packageName)) : packageManager.getInstallerPackageName(packageName);
        if (strA == null || StringsKt.isBlank(strA)) {
            return null;
        }
        return strA;
    }

    @Nullable
    public final Object getInstallerPackage(@NotNull Continuation<? super String> continuation) {
        return this.fetched ? this.cachedInstallerPackage : ThreadUtilsKt.withIOContext(new AnonymousClass2(null), continuation);
    }
}
