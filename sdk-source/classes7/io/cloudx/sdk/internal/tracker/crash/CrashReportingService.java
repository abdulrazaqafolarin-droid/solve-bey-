package io.cloudx.sdk.internal.tracker.crash;

import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.telemetry.CrashTelemetryTracker;
import io.cloudx.sdk.internal.tracker.crash.CrashReportingService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CrashReportingService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/tracker/crash/CrashReportingService;", "", "crashTracker", "Lio/cloudx/sdk/internal/tracker/crash/CrashTracker;", "crashTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker;", "<init>", "(Lio/cloudx/sdk/internal/tracker/crash/CrashTracker;Lio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker;)V", "registerSdkCrashHandler", "", "sendPendingCrash", "isSdkRelatedCrash", "", "throwable", "", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrashReportingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashReportingService.kt\nio/cloudx/sdk/internal/tracker/crash/CrashReportingService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1#2:52\n1#2:68\n12637#3:53\n12638#3:57\n1761#4,3:54\n1617#4,9:58\n1869#4:67\n1870#4:69\n1626#4:70\n*S KotlinDebug\n*F\n+ 1 CrashReportingService.kt\nio/cloudx/sdk/internal/tracker/crash/CrashReportingService\n*L\n47#1:68\n40#1:53\n40#1:57\n41#1:54,3\n47#1:58,9\n47#1:67\n47#1:69\n47#1:70\n*E\n"})
public final class CrashReportingService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<List<String>> crashPackagePrefixes$delegate = LazyKt.lazy(new Function0() { // from class: c2.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CrashReportingService.crashPackagePrefixes_delegate$lambda$8();
        }
    });

    @NotNull
    private final CrashTelemetryTracker crashTelemetryTracker;

    @NotNull
    private final CrashTracker crashTracker;

    /* JADX INFO: compiled from: CrashReportingService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/tracker/crash/CrashReportingService$Companion;", "", "<init>", "()V", "crashPackagePrefixes", "", "", "getCrashPackagePrefixes", "()Ljava/util/List;", "crashPackagePrefixes$delegate", "Lkotlin/Lazy;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> getCrashPackagePrefixes() {
            return (List) CrashReportingService.crashPackagePrefixes$delegate.getValue();
        }

        private Companion() {
        }
    }

    public CrashReportingService(@NotNull CrashTracker crashTracker, @NotNull CrashTelemetryTracker crashTelemetryTracker) {
        Intrinsics.checkNotNullParameter(crashTracker, "crashTracker");
        Intrinsics.checkNotNullParameter(crashTelemetryTracker, "crashTelemetryTracker");
        this.crashTracker = crashTracker;
        this.crashTelemetryTracker = crashTelemetryTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List crashPackagePrefixes_delegate$lambda$8() {
        List<AdNetwork> entries = AdNetwork.INSTANCE.getEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            String strSdkPackagePrefix = AdNetworkKt.sdkPackagePrefix((AdNetwork) it.next());
            if (strSdkPackagePrefix != null) {
                arrayList.add(strSdkPackagePrefix);
            }
        }
        return arrayList;
    }

    private final boolean isSdkRelatedCrash(Throwable throwable) {
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        for (StackTraceElement stackTraceElement : stackTrace) {
            List<String> crashPackagePrefixes = INSTANCE.getCrashPackagePrefixes();
            if (!(crashPackagePrefixes instanceof Collection) || !crashPackagePrefixes.isEmpty()) {
                for (String str : crashPackagePrefixes) {
                    String className = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                    if (StringsKt.startsWith$default(className, str, false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSdkCrashHandler$lambda$2(CrashReportingService crashReportingService, Thread thread, Throwable throwable) {
        Intrinsics.checkNotNullParameter(thread, "<unused var>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!crashReportingService.isSdkRelatedCrash(throwable)) {
            return Unit.INSTANCE;
        }
        String message = throwable.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        String strStackTraceToString = ExceptionsKt.stackTraceToString(throwable);
        try {
            Result.Companion companion = Result.INSTANCE;
            crashReportingService.crashTracker.cacheCrash(message, strStackTraceToString);
            Result.m282constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m282constructorimpl(ResultKt.createFailure(th));
        }
        try {
            crashReportingService.crashTelemetryTracker.cacheCrash(message, strStackTraceToString);
            Result.m282constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m282constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    public final void registerSdkCrashHandler() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof SdkCrashHandler) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new SdkCrashHandler(defaultUncaughtExceptionHandler, new Function2() { // from class: c2.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CrashReportingService.registerSdkCrashHandler$lambda$2(this.a, (Thread) obj, (Throwable) obj2);
            }
        }));
    }

    public final void sendPendingCrash() {
        try {
            Result.Companion companion = Result.INSTANCE;
            this.crashTracker.sendPendingCrash();
            Result.m282constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m282constructorimpl(ResultKt.createFailure(th));
        }
        try {
            this.crashTelemetryTracker.sendPendingCrash();
            Result.m282constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m282constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
