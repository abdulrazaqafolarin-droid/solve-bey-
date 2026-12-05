package io.cloudx.sdk.internal.ilrd.provider;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.sdk.AppLovinSdk;
import com.qonversion.android.sdk.internal.Constants;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ilrd.model.IlrdProviderEvent;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ApplovinIlrd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0011\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001:B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R!\u00100\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010%\u0012\u0004\b/\u0010\u0010\u001a\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00102R#\u00109\u001a\n 5*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/provider/ApplovinIlrd;", "Lio/cloudx/sdk/internal/ilrd/provider/IlrdProvider;", "Landroid/content/Context;", "context", "", "accountName", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;)V", "Lio/cloudx/sdk/internal/util/CXResult;", "", "subscribe", "()Lio/cloudx/sdk/internal/util/CXResult;", "unsubscribe", "j", "()V", "io/cloudx/sdk/internal/ilrd/provider/ApplovinIlrd$createCallback$1", "f", "()Lio/cloudx/sdk/internal/ilrd/provider/ApplovinIlrd$createCallback$1;", "Landroid/os/Bundle;", JsonStorageKeyNames.DATA_KEY, "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "g", "(Landroid/os/Bundle;)Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "a", "Landroid/content/Context;", "b", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/internal/ilrd/provider/IlrdProvider$Platform;", "c", "Lio/cloudx/sdk/internal/ilrd/provider/IlrdProvider$Platform;", "getPlatform", "()Lio/cloudx/sdk/internal/ilrd/provider/IlrdProvider$Platform;", "platform", "Lkotlinx/coroutines/flow/SharedFlow;", "d", "Lkotlin/Lazy;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "e", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_events", "getAccountNameAsSnakeCase", "()Ljava/lang/String;", "getAccountNameAsSnakeCase$annotations", "accountNameAsSnakeCase", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "_callback", "Lcom/applovin/communicator/AppLovinCommunicator;", "kotlin.jvm.PlatformType", "h", "i", "()Lcom/applovin/communicator/AppLovinCommunicator;", "communicator", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApplovinIlrd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplovinIlrd.kt\nio/cloudx/sdk/internal/ilrd/provider/ApplovinIlrd\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
public final class ApplovinIlrd implements IlrdProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final CloudXLogger i = CXLogger.INSTANCE.forComponent("ApplovinIlrd");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final IlrdProvider.Platform platform;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy events;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<IlrdProviderEvent> _events;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy accountNameAsSnakeCase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public AppLovinCommunicatorSubscriber _callback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy communicator;

    /* JADX INFO: compiled from: ApplovinIlrd.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/provider/ApplovinIlrd$Companion;", "", "<init>", "()V", "", "Lio/cloudx/sdk/internal/AdType;", "toAdType$sdk_release", "(Ljava/lang/String;)Lio/cloudx/sdk/internal/AdType;", "toAdType", "prefix", "", "a", "(Ljava/lang/String;Ljava/lang/String;)Z", "MAX_REVENUE_EVENTS", "Ljava/lang/String;", "", "SDK_VERSION_13_2", "I", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lio/cloudx/sdk/CloudXLogger;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String str, String str2) {
            return StringsKt.startsWith(str, str2, true);
        }

        @VisibleForTesting
        @Nullable
        public final AdType toAdType$sdk_release(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (a(str, "inter")) {
                return AdType.Interstitial.INSTANCE;
            }
            if (a(str, "reward")) {
                return AdType.Rewarded.INSTANCE;
            }
            if (a(str, "banner")) {
                return AdType.Banner.Standard.INSTANCE;
            }
            if (a(str, "mrec")) {
                return AdType.Banner.MREC.INSTANCE;
            }
            CloudXLogger.DefaultImpls.w$default(ApplovinIlrd.i, "Unknown AppLovin ad format: " + str, null, 2, null);
            return null;
        }

        public Companion() {
        }
    }

    public ApplovinIlrd(@NotNull Context context, @NotNull final String accountName, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.scope = scope;
        this.platform = IlrdProvider.Platform.AppLovin;
        this.events = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.ilrd.provider.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ApplovinIlrd.h(this.a);
            }
        });
        this._events = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this.accountNameAsSnakeCase = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.ilrd.provider.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ApplovinIlrd.d(accountName);
            }
        });
        this.communicator = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.ilrd.provider.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ApplovinIlrd.e(this.a);
            }
        });
    }

    public static final String d(String str) {
        String lowerCase = new Regex("\\s+").replace(new Regex("([a-z])([A-Z])").replace(str, "$1_$2"), Constants.USER_ID_SEPARATOR).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final AppLovinCommunicator e(ApplovinIlrd applovinIlrd) {
        return AppLovinSdk.VERSION_CODE >= 13020000 ? AppLovinCommunicator.getInstance() : AppLovinCommunicator.getInstance(applovinIlrd.context);
    }

    public static final SharedFlow h(ApplovinIlrd applovinIlrd) {
        return FlowKt.asSharedFlow(applovinIlrd._events);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.sdk.internal.ilrd.provider.ApplovinIlrd$createCallback$1] */
    public final ApplovinIlrd$createCallback$1 f() {
        return new AppLovinCommunicatorSubscriber() { // from class: io.cloudx.sdk.internal.ilrd.provider.ApplovinIlrd$createCallback$1
            public String getCommunicatorId() {
                return this.a.getAccountNameAsSnakeCase();
            }

            public void onMessageReceived(AppLovinCommunicatorMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (CoroutineScopeKt.isActive(this.a.scope)) {
                    BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new ApplovinIlrd$createCallback$1$onMessageReceived$1(this.a, message, null), 3, (Object) null);
                }
            }
        };
    }

    public final IlrdProviderEvent g(Bundle data) {
        String string = data.getString("ad_format");
        return new IlrdProviderEvent(System.currentTimeMillis(), getPlatform().name(), data.containsKey("revenue") ? Double.valueOf(data.getDouble("revenue")) : null, data.getString("precision"), data.getString("country_code"), data.getString("network_name"), data.getString("max_ad_unit_id"), data.getString("third_party_ad_placement_id"), string, string != null ? INSTANCE.toAdType$sdk_release(string) : null, data.getString("creative_id"), data.getString("network_placement"), data.getString("user_segment"), data.getString("id"));
    }

    @NotNull
    public final String getAccountNameAsSnakeCase() {
        return (String) this.accountNameAsSnakeCase.getValue();
    }

    @Override // io.cloudx.sdk.internal.ilrd.provider.IlrdProvider
    @NotNull
    public SharedFlow<IlrdProviderEvent> getEvents() {
        return (SharedFlow) this.events.getValue();
    }

    @Override // io.cloudx.sdk.internal.ilrd.provider.IlrdProvider
    @NotNull
    public IlrdProvider.Platform getPlatform() {
        return this.platform;
    }

    public final AppLovinCommunicator i() {
        return (AppLovinCommunicator) this.communicator.getValue();
    }

    public final void j() {
        String str = AppLovinSdk.VERSION;
        int i2 = AppLovinCommunicator.g;
        int i3 = AppLovinCommunicatorMessage.b;
    }

    @Override // io.cloudx.sdk.internal.ilrd.provider.IlrdProvider
    @NotNull
    public CXResult<Unit> subscribe() {
        try {
            j();
            AppLovinCommunicator appLovinCommunicatorI = i();
            if (this._callback == null) {
                ApplovinIlrd$createCallback$1 applovinIlrd$createCallback$1F = f();
                this._callback = applovinIlrd$createCallback$1F;
                appLovinCommunicatorI.subscribe(applovinIlrd$createCallback$1F, "max_revenue_events");
            }
            return CXResultKt.toSuccess(Unit.INSTANCE);
        } catch (Throwable th) {
            return new CXResult.Failure(CloudXErrorKt.toCloudXError(th));
        }
    }

    @Override // io.cloudx.sdk.internal.ilrd.provider.IlrdProvider
    @NotNull
    public CXResult<Unit> unsubscribe() {
        try {
            j();
            AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = this._callback;
            if (appLovinCommunicatorSubscriber != null) {
                i().unsubscribe(appLovinCommunicatorSubscriber, "max_revenue_events");
            }
            this._callback = null;
            return CXResultKt.toSuccess(Unit.INSTANCE);
        } catch (Throwable th) {
            return new CXResult.Failure(CloudXErrorKt.toCloudXError(th));
        }
    }

    public /* synthetic */ ApplovinIlrd(Context context, String str, CoroutineScope coroutineScope, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i2 & 4) != 0 ? ThreadUtils.INSTANCE.createIOScope("ApplovinIlrd") : coroutineScope);
    }

    @VisibleForTesting
    public static /* synthetic */ void getAccountNameAsSnakeCase$annotations() {
    }
}
