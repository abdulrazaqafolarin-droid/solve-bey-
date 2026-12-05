package io.cloudx.sdk.internal.appsetid;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.ContextSingleton;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppSetIdProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/appsetid/AppSetIdProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getAppSetId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "a", "Landroid/content/Context;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "c", "Ljava/lang/String;", "cachedAppSetId", "", "d", "Z", "fetched", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppSetIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSetIdProvider.kt\nio/cloudx/sdk/internal/appsetid/AppSetIdProvider\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,108:1\n426#2,11:109\n*S KotlinDebug\n*F\n+ 1 AppSetIdProvider.kt\nio/cloudx/sdk/internal/appsetid/AppSetIdProvider\n*L\n78#1:109,11\n*E\n"})
public final class AppSetIdProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<AppSetIdProvider> e = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.appsetid.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AppSetIdProvider.c((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public volatile String cachedAppSetId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public volatile boolean fetched;

    /* JADX INFO: compiled from: AppSetIdProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/appsetid/AppSetIdProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/appsetid/AppSetIdProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AppSetIdProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (AppSetIdProvider) AppSetIdProvider.e.get(context);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.appsetid.AppSetIdProvider$getAppSetId$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppSetIdProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.appsetid.AppSetIdProvider$getAppSetId$2", f = "AppSetIdProvider.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppSetIdProvider.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AppSetIdProvider appSetIdProvider = AppSetIdProvider.this;
                    this.label = 1;
                    obj = appSetIdProvider.b(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                AppSetIdProvider.this.logger.w("Failed to get App Set ID", e2);
                str = null;
            }
            AppSetIdProvider.this.cachedAppSetId = str;
            AppSetIdProvider.this.fetched = true;
            return str;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AppSetIdProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.logger = CXLogger.INSTANCE.forComponent("AppSetIdProvider");
    }

    public static final AppSetIdProvider c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AppSetIdProvider(context);
    }

    public final Object b(Continuation<? super String> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Task appSetIdInfo = AppSet.getClient(this.context).getAppSetIdInfo();
        Intrinsics.checkNotNullExpressionValue(appSetIdInfo, "getAppSetIdInfo(...)");
        final Function1<AppSetIdInfo, Unit> function1 = new Function1<AppSetIdInfo, Unit>() { // from class: io.cloudx.sdk.internal.appsetid.AppSetIdProvider$fetchAppSetId$2$1
            public final void a(AppSetIdInfo appSetIdInfo2) {
                String id;
                String str = null;
                if (appSetIdInfo2.getScope() == 2 && (id = appSetIdInfo2.getId()) != null && !StringsKt.isBlank(id)) {
                    str = id;
                }
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m282constructorimpl(str));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppSetIdInfo appSetIdInfo2) {
                a(appSetIdInfo2);
                return Unit.INSTANCE;
            }
        };
        appSetIdInfo.addOnSuccessListener(new OnSuccessListener(function1) { // from class: io.cloudx.sdk.internal.appsetid.AppSetIdProvider$sam$com_google_android_gms_tasks_OnSuccessListener$0
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            public final /* synthetic */ void onSuccess(Object obj) {
                this.a.invoke(obj);
            }
        });
        appSetIdInfo.addOnFailureListener(new OnFailureListener() { // from class: io.cloudx.sdk.internal.appsetid.AppSetIdProvider$fetchAppSetId$2$2
            public final void onFailure(Exception error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.a.logger.w("App Set ID request failed", error);
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m282constructorimpl(null));
                }
            }
        });
        appSetIdInfo.addOnCanceledListener(new OnCanceledListener() { // from class: io.cloudx.sdk.internal.appsetid.AppSetIdProvider$fetchAppSetId$2$3
            public final void onCanceled() {
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m282constructorimpl(null));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object getAppSetId(@NotNull Continuation<? super String> continuation) {
        return this.fetched ? this.cachedAppSetId : ThreadUtilsKt.withIOContext(new AnonymousClass2(null), continuation);
    }
}
