package io.cloudx.sdk.internal.advertisingid;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.ContextSingleton;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdvertisingIdProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdData;", "getAdvertisingId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "Lio/cloudx/sdk/CloudXLogger;", "b", "Lio/cloudx/sdk/CloudXLogger;", "logger", "c", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdData;", "cachedAdvertisingIdData", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdvertisingIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdvertisingIdProvider.kt\nio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class AdvertisingIdProvider {

    @NotNull
    public static final String ANONYMOUS_ADVERTISING_ID = "00000000-0000-0000-0000-000000000000";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<AdvertisingIdProvider> d = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.advertisingid.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AdvertisingIdProvider.b((Context) obj);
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
    public volatile AdvertisingIdData cachedAdvertisingIdData;

    /* JADX INFO: compiled from: AdvertisingIdProvider.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;", "instance", "context", "Landroid/content/Context;", "ANONYMOUS_ADVERTISING_ID", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AdvertisingIdProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (AdvertisingIdProvider) AdvertisingIdProvider.d.get(context);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider$getAdvertisingId$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdvertisingIdProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider", f = "AdvertisingIdProvider.kt", i = {}, l = {35}, m = "getAdvertisingId", n = {}, s = {})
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
            return AdvertisingIdProvider.this.getAdvertisingId(this);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider$getAdvertisingId$3, reason: invalid class name */
    /* JADX INFO: compiled from: AdvertisingIdProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider$getAdvertisingId$3", f = "AdvertisingIdProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAdvertisingIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdvertisingIdProvider.kt\nio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider$getAdvertisingId$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AdvertisingIdData>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdvertisingIdProvider.this.new AnonymousClass3(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x003f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AdvertisingIdClient.Info advertisingIdInfo;
            String str;
            String id;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(AdvertisingIdProvider.this.context);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                AdvertisingIdProvider.this.logger.w("Failed to get advertising ID", e2);
                advertisingIdInfo = null;
            }
            boolean zIsLimitAdTrackingEnabled = advertisingIdInfo != null ? advertisingIdInfo.isLimitAdTrackingEnabled() : true;
            if (advertisingIdInfo == null || (id = advertisingIdInfo.getId()) == null) {
                str = AdvertisingIdProvider.ANONYMOUS_ADVERTISING_ID;
            } else {
                str = advertisingIdInfo.isLimitAdTrackingEnabled() ? null : id;
                if (str == null) {
                    str = AdvertisingIdProvider.ANONYMOUS_ADVERTISING_ID;
                }
            }
            return new AdvertisingIdData(str, zIsLimitAdTrackingEnabled);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AdvertisingIdData> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AdvertisingIdProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.logger = CXLogger.INSTANCE.forComponent("AdvertisingIdProvider");
    }

    public static final AdvertisingIdProvider b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AdvertisingIdProvider(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAdvertisingId(@NotNull Continuation<? super AdvertisingIdData> continuation) {
        AnonymousClass1 anonymousClass1;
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
            AdvertisingIdData advertisingIdData = this.cachedAdvertisingIdData;
            if (advertisingIdData != null) {
                return advertisingIdData;
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
            anonymousClass1.label = 1;
            objWithIOContext = ThreadUtilsKt.withIOContext(anonymousClass3, anonymousClass1);
            if (objWithIOContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithIOContext);
        }
        AdvertisingIdData advertisingIdData2 = (AdvertisingIdData) objWithIOContext;
        this.cachedAdvertisingIdData = advertisingIdData2;
        CloudXLogger.DefaultImpls.i$default(this.logger, "Device IFA for test whitelisting: " + advertisingIdData2.getAdvertisingId() + " (LAT: " + advertisingIdData2.isLimitAdTrackingEnabled() + ')', null, 2, null);
        return objWithIOContext;
    }
}
