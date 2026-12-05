package io.cloudx.sdk.internal.appinfo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.recaptcha.internal.c;
import com.google.android.recaptcha.internal.d;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProvider;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProviderKt;
import io.cloudx.sdk.internal.testing.CXDebugConfig;
import io.cloudx.sdk.internal.util.ContextSingleton;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;", "", "Landroid/content/Context;", "appContext", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "buildInfo", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;)V", "Lio/cloudx/sdk/internal/appinfo/AppInfo;", "getAppInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "realPackageName$sdk_release", "()Ljava/lang/String;", "realPackageName", "effectivePackageName$sdk_release", "(Ljava/lang/String;)Ljava/lang/String;", "effectivePackageName", "Landroid/content/pm/PackageInfo;", "b", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "a", "Landroid/content/Context;", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "Lio/cloudx/sdk/CloudXLogger;", "c", "Lio/cloudx/sdk/CloudXLogger;", "logger", "d", "Lio/cloudx/sdk/internal/appinfo/AppInfo;", "cachedAppInfo", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInfoProvider.kt\nio/cloudx/sdk/internal/appinfo/AppInfoProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class AppInfoProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<AppInfoProvider> e = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.appinfo.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AppInfoProvider.c((Context) obj);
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
    public volatile AppInfo cachedAppInfo;

    /* JADX INFO: compiled from: AppInfoProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/appinfo/AppInfoProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AppInfoProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (AppInfoProvider) AppInfoProvider.e.get(context);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.appinfo.AppInfoProvider$getAppInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppInfoProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.appinfo.AppInfoProvider", f = "AppInfoProvider.kt", i = {}, l = {43}, m = "getAppInfo", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AppInfoProvider.this.getAppInfo(this);
        }
    }

    public AppInfoProvider(@NotNull Context appContext, @NotNull BuildInfoProvider buildInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
        this.appContext = appContext;
        this.buildInfo = buildInfo;
        this.logger = CXLogger.INSTANCE.forComponent("AppInfoProvider");
    }

    public static final AppInfoProvider c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AppInfoProvider(context, BuildInfoProviderKt.BuildInfoProvider());
    }

    public static /* synthetic */ String effectivePackageName$sdk_release$default(AppInfoProvider appInfoProvider, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appInfoProvider.realPackageName$sdk_release();
        }
        return appInfoProvider.effectivePackageName$sdk_release(str);
    }

    @SuppressLint({"NewApi"})
    public final PackageInfo b(Context context) throws PackageManager.NameNotFoundException {
        if (this.buildInfo.isAtLeastTiramisu()) {
            PackageInfo packageInfoA = d.a(context.getPackageManager(), context.getPackageName(), c.a(0L));
            Intrinsics.checkNotNull(packageInfoA);
            return packageInfoA;
        }
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        Intrinsics.checkNotNull(packageInfo);
        return packageInfo;
    }

    @NotNull
    public final String effectivePackageName$sdk_release(@NotNull String realPackageName) {
        Intrinsics.checkNotNullParameter(realPackageName, "realPackageName");
        String str = null;
        if (StringsKt.isBlank(realPackageName)) {
            realPackageName = null;
        }
        if (realPackageName == null) {
            realPackageName = this.appContext.getPackageName();
        }
        String packageNameOverride = CXDebugConfig.getPackageNameOverride();
        if (packageNameOverride != null && !StringsKt.isBlank(packageNameOverride)) {
            str = packageNameOverride;
        }
        if (str != null) {
            return str;
        }
        Intrinsics.checkNotNull(realPackageName);
        return realPackageName;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAppInfo(@NotNull Continuation<? super AppInfo> continuation) {
        AnonymousClass1 anonymousClass1;
        AppInfo appInfo;
        AppInfo appInfo2;
        String strEffectivePackageName$sdk_release;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithIOContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithIOContext);
            appInfo = this.cachedAppInfo;
            if (appInfo == null) {
                AppInfoProvider$getAppInfo$appInfo$1 appInfoProvider$getAppInfo$appInfo$1 = new AppInfoProvider$getAppInfo$appInfo$1(this, null);
                anonymousClass1.label = 1;
                objWithIOContext = ThreadUtilsKt.withIOContext(appInfoProvider$getAppInfo$appInfo$1, anonymousClass1);
                if (objWithIOContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            appInfo2 = appInfo;
            strEffectivePackageName$sdk_release = effectivePackageName$sdk_release(appInfo2.getPackageName());
            if (Intrinsics.areEqual(strEffectivePackageName$sdk_release, appInfo2.getPackageName())) {
                return appInfo2;
            }
            return AppInfo.copy$default(appInfo2, strEffectivePackageName$sdk_release, null, null, 6, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWithIOContext);
        appInfo = (AppInfo) objWithIOContext;
        this.cachedAppInfo = appInfo;
        appInfo2 = appInfo;
        strEffectivePackageName$sdk_release = effectivePackageName$sdk_release(appInfo2.getPackageName());
        if (Intrinsics.areEqual(strEffectivePackageName$sdk_release, appInfo2.getPackageName())) {
            return appInfo2;
        }
        return AppInfo.copy$default(appInfo2, strEffectivePackageName$sdk_release, null, null, 6, null);
    }

    @NotNull
    public final String realPackageName$sdk_release() {
        String packageName;
        AppInfo appInfo = this.cachedAppInfo;
        if (appInfo != null && (packageName = appInfo.getPackageName()) != null) {
            if (StringsKt.isBlank(packageName)) {
                packageName = null;
            }
            if (packageName != null) {
                return packageName;
            }
        }
        String packageName2 = this.appContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        return packageName2;
    }
}
