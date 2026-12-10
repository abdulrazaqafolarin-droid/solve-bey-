package com.mathsolvenow.panda.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import com.mathsolvenow.panda.app.network.V9HeaderInterceptorKt;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.appweb.AppWebBridge;
import com.mathsolvenow.panda.ui.appweb.AppWebDestination;
import com.mathsolvenow.panda.ui.appweb.AppWebNavigation;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.panda.ui.appweb.AppWebSessionPolicy;
import com.mathsolvenow.panda.ui.appweb.AppWebState;
import com.mathsolvenow.panda.ui.appweb.AppWebUrls;
import com.mathsolvenow.panda.ui.appweb.TutorImageAttachments;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.web.bridge.CapabilityRegistry;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 l2\u00020\u0001:\u0003lmnB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0011¢\u0006\u0004\b(\u0010\u0003J&\u00100\u001a\u00020-2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\r2\u0006\u0010,\u001a\u00020+H\u0080@¢\u0006\u0004\b.\u0010/J)\u00105\u001a\u00020\u00142\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u00062\b\u00104\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0014¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0006¢\u0006\u0004\b9\u0010'J\u0017\u0010;\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b;\u0010\u0013J\u001f\u0010=\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010\u00062\u0006\u0010<\u001a\u00020\u0014¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b?\u0010@JI\u0010B\u001a\u0004\u0018\u00010\u00062\u0006\u0010A\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\bB\u0010CJ'\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bE\u0010FJ%\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020G2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bI\u0010JJ%\u0010K\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bK\u0010%J\r\u0010L\u001a\u00020\u0011¢\u0006\u0004\bL\u0010\u0003J.\u0010P\u001a\u0004\u0018\u00010\u00062\u0006\u0010M\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010O\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0011¢\u0006\u0004\bT\u0010\u0003J\r\u0010U\u001a\u00020\u0011¢\u0006\u0004\bU\u0010\u0003R$\u00102\u001a\u0002012\u0006\u0010V\u001a\u0002018\u0006@BX\u0086.¢\u0006\f\n\u0004\b2\u0010W\u001a\u0004\bX\u0010YR$\u0010Z\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010'R\u0018\u00103\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0016\u0010d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001b\u0010k\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010'¨\u0006o"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$BridgeCall;", "call", "", "requestId", "Lkotlin/Function0;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "command", "W", "(Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$BridgeCall;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "U", "()Ljava/util/List;", RewardPlus.NAME, "", "S", "(Ljava/lang/String;)V", "", "nativePaymentEnabled", "darkTheme", "embeddedInTab", "isVisible", "", "safeAreaTop", "webOwnsTopInset", "Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;", "T", "(ZZZZLjava/lang/Float;Z)Lcom/mathsolvenow/panda/ui/appweb/AppWebPayload$Input;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "decision", "isForeground", "", "nowMs", "V", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;ZJ)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "Q", "()Ljava/lang/String;", "onDocumentNavigation", "Landroid/net/Uri;", "uris", "", "maxCount", "Lcom/google/gson/JsonArray;", "prepareTutorImages$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareTutorImages", "Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;", "destination", "initialUrl", "writingEntry", V9EventType.Type.INIT, "(Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;Ljava/lang/String;Ljava/lang/String;)Z", "isSessionValid", "()Z", "startUrl", "url", "onUrlVisited", "loadFailed", "onPageFinished", "(Ljava/lang/String;Z)V", "themeChangeScript", "(Z)Ljava/lang/String;", "bridgeInstalled", "documentStartScript", "(ZZZZLjava/lang/Float;Z)Ljava/lang/String;", "raw", "onBridgeMessage", "(Ljava/lang/String;ZJ)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "request", "onBridgeRequest", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;ZJ)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "onUserLinkRequest", "onPaywallClosed", "isMember", "currentUrl", "force", "onMembershipChanged", "(ZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recoverWebSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTabVisible", "refreshPurchaseInfoOnLeave", "value", "Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;", "getDestination", "()Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;", "sessionUid", "Ljava/lang/String;", "getSessionUid", "lastVisitedUrl", "Lcom/mathsolvenow/panda/ui/appweb/AppWebState;", "state", "Lcom/mathsolvenow/panda/ui/appweb/AppWebState;", "hasRefreshedPurchaseInfo", "Z", "bridgeReady", "pageReady", "Lcom/mathsolvenow/web/bridge/CapabilityRegistry;", "capabilities", "Lcom/mathsolvenow/web/bridge/CapabilityRegistry;", "h5Origin$delegate", "Lkotlin/Lazy;", "getH5Origin", "h5Origin", "Companion", "Command", "BridgeCall", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebViewModel.kt\ncom/mathsolvenow/panda/viewmodel/AppWebViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1869#2,2:360\n774#2:363\n865#2,2:364\n1#3:362\n*S KotlinDebug\n*F\n+ 1 AppWebViewModel.kt\ncom/mathsolvenow/panda/viewmodel/AppWebViewModel\n*L\n131#1:360,2\n168#1:363\n168#1:364,2\n*E\n"})
public final class AppWebViewModel extends BaseViewModel {

    @NotNull
    private static final String KEY_TUTOR_REPORTED_EXPERIMENTS = "tutor_web_reported_experiments";

    @NotNull
    private static final String KEY_WRITING_ONBOARDING_SEEN = "writing_onboarding_seen_v1";
    private boolean bridgeReady;

    @NotNull
    private final CapabilityRegistry<BridgeCall, Command> capabilities;
    private AppWebDestination destination;

    /* JADX INFO: renamed from: h5Origin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy h5Origin;
    private boolean hasRefreshedPurchaseInfo;

    @Nullable
    private String initialUrl;

    @Nullable
    private String lastVisitedUrl;
    private boolean pageReady;

    @Nullable
    private AppWebState state;

    @NotNull
    private String sessionUid = "";

    @NotNull
    private String writingEntry = "";

    /* JADX INFO: compiled from: AppWebViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$BridgeCall;", "", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "request", "", "isForeground", "", "nowMs", "<init>", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;ZJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "Z", "c", "()Z", "J", "()J", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BridgeCall {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppWebBridge.Request request;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isForeground;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long nowMs;

        public BridgeCall(@NotNull AppWebBridge.Request request, boolean z, long j) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.isForeground = z;
            this.nowMs = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getNowMs() {
            return this.nowMs;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final AppWebBridge.Request getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsForeground() {
            return this.isForeground;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BridgeCall)) {
                return false;
            }
            BridgeCall bridgeCall = (BridgeCall) other;
            return Intrinsics.areEqual(this.request, bridgeCall.request) && this.isForeground == bridgeCall.isForeground && this.nowMs == bridgeCall.nowMs;
        }

        public int hashCode() {
            return (((this.request.hashCode() * 31) + Boolean.hashCode(this.isForeground)) * 31) + Long.hashCode(this.nowMs);
        }

        @NotNull
        public String toString() {
            return "BridgeCall(request=" + this.request + ", isForeground=" + this.isForeground + ", nowMs=" + this.nowMs + ")";
        }
    }

    /* JADX INFO: compiled from: AppWebViewModel.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0011\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0011\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "<init>", "()V", "OpenPaywall", "OpenTutorPaywall", "AuthExpired", "Close", "GoBack", "SaveFile", "ReplyError", "Reply", "CloseTutor", "ResolveTutorBack", "SaveImage", "PickTutorImages", "OpenExternalUrl", "CopyText", "OpenInApp", "OpenExternal", "None", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$AuthExpired;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$Close;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$CloseTutor;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$CopyText;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$GoBack;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$None;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenExternal;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenExternalUrl;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenInApp;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenPaywall;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenTutorPaywall;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$PickTutorImages;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$Reply;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$ReplyError;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$ResolveTutorBack;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveImage;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Command {

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$AuthExpired;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AuthExpired extends Command {

            @NotNull
            public static final AuthExpired INSTANCE = new AuthExpired();

            public AuthExpired() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$Close;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Close extends Command {

            @NotNull
            public static final Close INSTANCE = new Close();

            public Close() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$CloseTutor;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$CloseTutor;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class CloseTutor extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String requestId;

            public CloseTutor(@Nullable String str) {
                super(null);
                this.requestId = str;
            }

            public static /* synthetic */ CloseTutor copy$default(CloseTutor closeTutor, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = closeTutor.requestId;
                }
                return closeTutor.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final CloseTutor copy(@Nullable String requestId) {
                return new CloseTutor(requestId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CloseTutor) && Intrinsics.areEqual(this.requestId, ((CloseTutor) other).requestId);
            }

            @Nullable
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                String str = this.requestId;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "CloseTutor(requestId=" + this.requestId + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$CopyText;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", MimeTypes.BASE_TYPE_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$CopyText;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getText", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class CopyText extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CopyText(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, MimeTypes.BASE_TYPE_TEXT);
                this.requestId = str;
                this.text = str2;
            }

            public static /* synthetic */ CopyText copy$default(CopyText copyText, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = copyText.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = copyText.text;
                }
                return copyText.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final CopyText copy(@NotNull String requestId, @NotNull String text) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
                return new CopyText(requestId, text);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CopyText)) {
                    return false;
                }
                CopyText copyText = (CopyText) other;
                return Intrinsics.areEqual(this.requestId, copyText.requestId) && Intrinsics.areEqual(this.text, copyText.text);
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.text.hashCode();
            }

            @NotNull
            public String toString() {
                return "CopyText(requestId=" + this.requestId + ", text=" + this.text + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$GoBack;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GoBack extends Command {

            @NotNull
            public static final GoBack INSTANCE = new GoBack();

            public GoBack() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$None;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class None extends Command {

            @NotNull
            public static final None INSTANCE = new None();

            public None() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenExternal;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenExternal;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenExternal extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenExternal(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            public static /* synthetic */ OpenExternal copy$default(OpenExternal openExternal, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openExternal.url;
                }
                return openExternal.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenExternal copy(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenExternal(url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenExternal) && Intrinsics.areEqual(this.url, ((OpenExternal) other).url);
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenExternal(url=" + this.url + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenExternalUrl;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenExternalUrl;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenExternalUrl extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenExternalUrl(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "url");
                this.requestId = str;
                this.url = str2;
            }

            public static /* synthetic */ OpenExternalUrl copy$default(OpenExternalUrl openExternalUrl, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openExternalUrl.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = openExternalUrl.url;
                }
                return openExternalUrl.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenExternalUrl copy(@NotNull String requestId, @NotNull String url) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenExternalUrl(requestId, url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenExternalUrl)) {
                    return false;
                }
                OpenExternalUrl openExternalUrl = (OpenExternalUrl) other;
                return Intrinsics.areEqual(this.requestId, openExternalUrl.requestId) && Intrinsics.areEqual(this.url, openExternalUrl.url);
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.url.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenExternalUrl(requestId=" + this.requestId + ", url=" + this.url + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenInApp;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenInApp;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenInApp extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenInApp(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            public static /* synthetic */ OpenInApp copy$default(OpenInApp openInApp, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openInApp.url;
                }
                return openInApp.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenInApp copy(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenInApp(url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenInApp) && Intrinsics.areEqual(this.url, ((OpenInApp) other).url);
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenInApp(url=" + this.url + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenPaywall;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class OpenPaywall extends Command {

            @NotNull
            public static final OpenPaywall INSTANCE = new OpenPaywall();

            public OpenPaywall() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenTutorPaywall;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$OpenTutorPaywall;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSource", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenTutorPaywall extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String source;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenTutorPaywall(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "source");
                this.requestId = str;
                this.source = str2;
            }

            public static /* synthetic */ OpenTutorPaywall copy$default(OpenTutorPaywall openTutorPaywall, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openTutorPaywall.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = openTutorPaywall.source;
                }
                return openTutorPaywall.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSource() {
                return this.source;
            }

            @NotNull
            public final OpenTutorPaywall copy(@NotNull String requestId, @NotNull String source) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(source, "source");
                return new OpenTutorPaywall(requestId, source);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenTutorPaywall)) {
                    return false;
                }
                OpenTutorPaywall openTutorPaywall = (OpenTutorPaywall) other;
                return Intrinsics.areEqual(this.requestId, openTutorPaywall.requestId) && Intrinsics.areEqual(this.source, openTutorPaywall.source);
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final String getSource() {
                return this.source;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.source.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenTutorPaywall(requestId=" + this.requestId + ", source=" + this.source + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$PickTutorImages;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "", "maxCount", "", "camera", "<init>", "(Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Z", "copy", "(Ljava/lang/String;IZ)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$PickTutorImages;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getMaxCount", "c", "Z", "getCamera", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PickTutorImages extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int maxCount;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final boolean camera;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PickTutorImages(@NotNull String str, int i, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                this.requestId = str;
                this.maxCount = i;
                this.camera = z;
            }

            public static /* synthetic */ PickTutorImages copy$default(PickTutorImages pickTutorImages, String str, int i, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = pickTutorImages.requestId;
                }
                if ((i2 & 2) != 0) {
                    i = pickTutorImages.maxCount;
                }
                if ((i2 & 4) != 0) {
                    z = pickTutorImages.camera;
                }
                return pickTutorImages.copy(str, i, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getMaxCount() {
                return this.maxCount;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getCamera() {
                return this.camera;
            }

            @NotNull
            public final PickTutorImages copy(@NotNull String requestId, int maxCount, boolean camera) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                return new PickTutorImages(requestId, maxCount, camera);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PickTutorImages)) {
                    return false;
                }
                PickTutorImages pickTutorImages = (PickTutorImages) other;
                return Intrinsics.areEqual(this.requestId, pickTutorImages.requestId) && this.maxCount == pickTutorImages.maxCount && this.camera == pickTutorImages.camera;
            }

            public final boolean getCamera() {
                return this.camera;
            }

            public final int getMaxCount() {
                return this.maxCount;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (((this.requestId.hashCode() * 31) + Integer.hashCode(this.maxCount)) * 31) + Boolean.hashCode(this.camera);
            }

            @NotNull
            public String toString() {
                return "PickTutorImages(requestId=" + this.requestId + ", maxCount=" + this.maxCount + ", camera=" + this.camera + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$Reply;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "Lcom/google/gson/JsonObject;", DataSchemeDataSource.SCHEME_DATA, "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/google/gson/JsonObject;", "copy", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$Reply;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/JsonObject;", "getData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Reply extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final JsonObject data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Reply(@NotNull String str, @NotNull JsonObject jsonObject) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(jsonObject, DataSchemeDataSource.SCHEME_DATA);
                this.requestId = str;
                this.data = jsonObject;
            }

            public static /* synthetic */ Reply copy$default(Reply reply, String str, JsonObject jsonObject, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = reply.requestId;
                }
                if ((i & 2) != 0) {
                    jsonObject = reply.data;
                }
                return reply.copy(str, jsonObject);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final JsonObject getData() {
                return this.data;
            }

            @NotNull
            public final Reply copy(@NotNull String requestId, @NotNull JsonObject data) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
                return new Reply(requestId, data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reply)) {
                    return false;
                }
                Reply reply = (Reply) other;
                return Intrinsics.areEqual(this.requestId, reply.requestId) && Intrinsics.areEqual(this.data, reply.data);
            }

            @NotNull
            public final JsonObject getData() {
                return this.data;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "Reply(requestId=" + this.requestId + ", data=" + this.data + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$ReplyError;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$ReplyError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCode", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ReplyError extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String code;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReplyError(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "code");
                this.requestId = str;
                this.code = str2;
            }

            public static /* synthetic */ ReplyError copy$default(ReplyError replyError, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = replyError.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = replyError.code;
                }
                return replyError.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            @NotNull
            public final ReplyError copy(@NotNull String requestId, @NotNull String code) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(code, "code");
                return new ReplyError(requestId, code);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReplyError)) {
                    return false;
                }
                ReplyError replyError = (ReplyError) other;
                return Intrinsics.areEqual(this.requestId, replyError.requestId) && Intrinsics.areEqual(this.code, replyError.code);
            }

            @NotNull
            public final String getCode() {
                return this.code;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.code.hashCode();
            }

            @NotNull
            public String toString() {
                return "ReplyError(requestId=" + this.requestId + ", code=" + this.code + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$ResolveTutorBack;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "backId", "", "handled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$ResolveTutorBack;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getBackId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getHandled", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ResolveTutorBack extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String backId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean handled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResolveTutorBack(@NotNull String str, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "backId");
                this.backId = str;
                this.handled = z;
            }

            public static /* synthetic */ ResolveTutorBack copy$default(ResolveTutorBack resolveTutorBack, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resolveTutorBack.backId;
                }
                if ((i & 2) != 0) {
                    z = resolveTutorBack.handled;
                }
                return resolveTutorBack.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBackId() {
                return this.backId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getHandled() {
                return this.handled;
            }

            @NotNull
            public final ResolveTutorBack copy(@NotNull String backId, boolean handled) {
                Intrinsics.checkNotNullParameter(backId, "backId");
                return new ResolveTutorBack(backId, handled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResolveTutorBack)) {
                    return false;
                }
                ResolveTutorBack resolveTutorBack = (ResolveTutorBack) other;
                return Intrinsics.areEqual(this.backId, resolveTutorBack.backId) && this.handled == resolveTutorBack.handled;
            }

            @NotNull
            public final String getBackId() {
                return this.backId;
            }

            public final boolean getHandled() {
                return this.handled;
            }

            public int hashCode() {
                return (this.backId.hashCode() * 31) + Boolean.hashCode(this.handled);
            }

            @NotNull
            public String toString() {
                return "ResolveTutorBack(backId=" + this.backId + ", handled=" + this.handled + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\n¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "fileName", "mimeType", "base64", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveFile;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getFileName", "c", "getMimeType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBase64", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SaveFile extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String fileName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String mimeType;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String base64;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveFile(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "fileName");
                Intrinsics.checkNotNullParameter(str3, "mimeType");
                Intrinsics.checkNotNullParameter(str4, "base64");
                this.requestId = str;
                this.fileName = str2;
                this.mimeType = str3;
                this.base64 = str4;
            }

            public static /* synthetic */ SaveFile copy$default(SaveFile saveFile, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = saveFile.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = saveFile.fileName;
                }
                if ((i & 4) != 0) {
                    str3 = saveFile.mimeType;
                }
                if ((i & 8) != 0) {
                    str4 = saveFile.base64;
                }
                return saveFile.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMimeType() {
                return this.mimeType;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final SaveFile copy(@Nullable String requestId, @NotNull String fileName, @NotNull String mimeType, @NotNull String base64) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                Intrinsics.checkNotNullParameter(base64, "base64");
                return new SaveFile(requestId, fileName, mimeType, base64);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SaveFile)) {
                    return false;
                }
                SaveFile saveFile = (SaveFile) other;
                return Intrinsics.areEqual(this.requestId, saveFile.requestId) && Intrinsics.areEqual(this.fileName, saveFile.fileName) && Intrinsics.areEqual(this.mimeType, saveFile.mimeType) && Intrinsics.areEqual(this.base64, saveFile.base64);
            }

            @NotNull
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final String getFileName() {
                return this.fileName;
            }

            @NotNull
            public final String getMimeType() {
                return this.mimeType;
            }

            @Nullable
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                String str = this.requestId;
                return ((((((str == null ? 0 : str.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.base64.hashCode();
            }

            @NotNull
            public String toString() {
                return "SaveFile(requestId=" + this.requestId + ", fileName=" + this.fileName + ", mimeType=" + this.mimeType + ", base64=" + this.base64 + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveImage;", "Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command;", "", "requestId", "base64", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/AppWebViewModel$Command$SaveImage;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getBase64", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SaveImage extends Command {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String base64;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveImage(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "base64");
                this.requestId = str;
                this.base64 = str2;
            }

            public static /* synthetic */ SaveImage copy$default(SaveImage saveImage, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = saveImage.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = saveImage.base64;
                }
                return saveImage.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final SaveImage copy(@NotNull String requestId, @NotNull String base64) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(base64, "base64");
                return new SaveImage(requestId, base64);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SaveImage)) {
                    return false;
                }
                SaveImage saveImage = (SaveImage) other;
                return Intrinsics.areEqual(this.requestId, saveImage.requestId) && Intrinsics.areEqual(this.base64, saveImage.base64);
            }

            @NotNull
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.base64.hashCode();
            }

            @NotNull
            public String toString() {
                return "SaveImage(requestId=" + this.requestId + ", base64=" + this.base64 + ")";
            }
        }

        public /* synthetic */ Command(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Command() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppWebViewModel$onMembershipChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppWebViewModel", f = "AppWebViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {313, 326}, m = "onMembershipChanged", n = {"this", "currentUrl", "current", "isMember", "attempt", "this", "currentUrl", "current", "isMember"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$2", "L$0", "L$1", "L$2", "Z$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppWebViewModel.this.onMembershipChanged(false, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppWebViewModel$recoverWebSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppWebViewModel", f = "AppWebViewModel.kt", i = {0}, l = {334}, m = "recoverWebSession", n = {"this"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppWebViewModel.this.recoverWebSession(this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppWebViewModel$refreshPurchaseInfoOnLeave$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppWebViewModel$refreshPurchaseInfoOnLeave$1", f = "AppWebViewModel.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$reason = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$reason, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
                String str = this.$reason;
                this.label = 1;
                if (remotePurchaseInfoManager.refreshPurchaseInfo(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AppWebViewModel() {
        CapabilityRegistry<BridgeCall, Command> capabilityRegistry = new CapabilityRegistry<>();
        capabilityRegistry.register("bridgeReady", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.c
            public final Object invoke(Object obj) {
                return AppWebViewModel.w(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("pageReady", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.u
            public final Object invoke(Object obj) {
                return AppWebViewModel.x(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("authExpired", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.v
            public final Object invoke(Object obj) {
                return AppWebViewModel.H((AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.w
            public final Object invoke(Object obj) {
                return AppWebViewModel.M((AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("goBack", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.d
            public final Object invoke(Object obj) {
                return AppWebViewModel.N((AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("saveFile", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.e
            public final Object invoke(Object obj) {
                return AppWebViewModel.O(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register(AppWebBridge.METHOD_OPEN_PAYWALL, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.f
            public final Object invoke(Object obj) {
                return AppWebViewModel.P(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("closeTutor", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.g
            public final Object invoke(Object obj) {
                return AppWebViewModel.y(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("resolveTutorBack", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.h
            public final Object invoke(Object obj) {
                return AppWebViewModel.A(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("saveImage", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.i
            public final Object invoke(Object obj) {
                return AppWebViewModel.B(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        Iterator it = CollectionsKt.listOf(new String[]{"pickTutorImages", "takeTutorPhoto"}).iterator();
        while (it.hasNext()) {
            capabilityRegistry.register((String) it.next(), new Function1() { // from class: com.mathsolvenow.panda.viewmodel.n
                public final Object invoke(Object obj) {
                    return AppWebViewModel.D(this.a, (AppWebViewModel.BridgeCall) obj);
                }
            });
        }
        capabilityRegistry.register("openExternalUrl", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.p
            public final Object invoke(Object obj) {
                return AppWebViewModel.F(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("copyText", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.q
            public final Object invoke(Object obj) {
                return AppWebViewModel.I(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("markExperimentReported", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.r
            public final Object invoke(Object obj) {
                return AppWebViewModel.K(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        capabilityRegistry.register("openWindow", new Function1() { // from class: com.mathsolvenow.panda.viewmodel.s
            public final Object invoke(Object obj) {
                return AppWebViewModel.L(this.a, (AppWebViewModel.BridgeCall) obj);
            }
        });
        this.capabilities = capabilityRegistry;
        this.h5Origin = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.viewmodel.t
            public final Object invoke() {
                return AppWebViewModel.R();
            }
        });
    }

    public static final Command A(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.ResolveTutorBack");
        AppWebBridge.Message.ResolveTutorBack resolveTutorBack = (AppWebBridge.Message.ResolveTutorBack) message;
        return appWebViewModel.getDestination() == AppWebDestination.TUTOR ? new Command.ResolveTutorBack(resolveTutorBack.getBackId(), resolveTutorBack.getHandled()) : Command.None.INSTANCE;
    }

    public static final Command B(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.SaveImage");
        final AppWebBridge.Message.SaveImage saveImage = (AppWebBridge.Message.SaveImage) message;
        return appWebViewModel.W(bridgeCall, saveImage.getRequestId(), new Function0() { // from class: com.mathsolvenow.panda.viewmodel.m
            public final Object invoke() {
                return AppWebViewModel.C(saveImage);
            }
        });
    }

    public static final Command C(AppWebBridge.Message.SaveImage saveImage) {
        return new Command.SaveImage(saveImage.getRequestId(), saveImage.getBase64());
    }

    public static final Command D(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.PickTutorImages");
        final AppWebBridge.Message.PickTutorImages pickTutorImages = (AppWebBridge.Message.PickTutorImages) message;
        return appWebViewModel.W(bridgeCall, pickTutorImages.getRequestId(), new Function0() { // from class: com.mathsolvenow.panda.viewmodel.o
            public final Object invoke() {
                return AppWebViewModel.E(pickTutorImages);
            }
        });
    }

    public static final Command E(AppWebBridge.Message.PickTutorImages pickTutorImages) {
        return new Command.PickTutorImages(pickTutorImages.getRequestId(), pickTutorImages.getMaxCount(), pickTutorImages.getCamera());
    }

    public static final Command F(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.OpenExternalUrl");
        final AppWebBridge.Message.OpenExternalUrl openExternalUrl = (AppWebBridge.Message.OpenExternalUrl) message;
        return appWebViewModel.W(bridgeCall, openExternalUrl.getRequestId(), new Function0() { // from class: com.mathsolvenow.panda.viewmodel.k
            public final Object invoke() {
                return AppWebViewModel.G(openExternalUrl);
            }
        });
    }

    public static final Command G(AppWebBridge.Message.OpenExternalUrl openExternalUrl) {
        return new Command.OpenExternalUrl(openExternalUrl.getRequestId(), openExternalUrl.getUrl());
    }

    public static final Command H(BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "it");
        return bridgeCall.getIsForeground() ? Command.AuthExpired.INSTANCE : Command.None.INSTANCE;
    }

    public static final Command I(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.CopyText");
        final AppWebBridge.Message.CopyText copyText = (AppWebBridge.Message.CopyText) message;
        return appWebViewModel.W(bridgeCall, copyText.getRequestId(), new Function0() { // from class: com.mathsolvenow.panda.viewmodel.j
            public final Object invoke() {
                return AppWebViewModel.J(copyText);
            }
        });
    }

    public static final Command J(AppWebBridge.Message.CopyText copyText) {
        return new Command.CopyText(copyText.getRequestId(), copyText.getText());
    }

    public static final Command K(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.MarkExperimentReported");
        AppWebBridge.Message.MarkExperimentReported markExperimentReported = (AppWebBridge.Message.MarkExperimentReported) message;
        if (appWebViewModel.getDestination() != AppWebDestination.TUTOR) {
            return new Command.ReplyError(markExperimentReported.getRequestId(), "unsupported_method");
        }
        appWebViewModel.S(markExperimentReported.getName());
        String requestId = markExperimentReported.getRequestId();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("recorded", Boolean.TRUE);
        return new Command.Reply(requestId, jsonObject);
    }

    public static final Command L(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        AppWebBridge.Message.OpenWindow openWindow = message instanceof AppWebBridge.Message.OpenWindow ? (AppWebBridge.Message.OpenWindow) message : null;
        return openWindow == null ? Command.None.INSTANCE : appWebViewModel.V(AppWebNavigation.INSTANCE.forNewWindow(openWindow.getUrl()), bridgeCall.getIsForeground(), bridgeCall.getNowMs());
    }

    public static final Command M(BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "it");
        return bridgeCall.getIsForeground() ? Command.Close.INSTANCE : Command.None.INSTANCE;
    }

    public static final Command N(BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "it");
        return bridgeCall.getIsForeground() ? Command.GoBack.INSTANCE : Command.None.INSTANCE;
    }

    public static final Command O(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        AppWebBridge.Message.SaveFile saveFile = message instanceof AppWebBridge.Message.SaveFile ? (AppWebBridge.Message.SaveFile) message : null;
        if (saveFile == null) {
            return Command.None.INSTANCE;
        }
        if (bridgeCall.getIsForeground() && ((appWebViewModel.getDestination().getIsWriting() && appWebViewModel.bridgeReady) || (appWebViewModel.getDestination() == AppWebDestination.TUTOR && appWebViewModel.pageReady))) {
            return new Command.SaveFile(saveFile.getRequestId(), saveFile.getFileName(), saveFile.getMimeType(), saveFile.getBase64());
        }
        String requestId = saveFile.getRequestId();
        return requestId != null ? new Command.ReplyError(requestId, "NOT_AVAILABLE") : Command.None.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public static final Command P(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        boolean z;
        AppWebState appWebState;
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        if (appWebViewModel.getDestination().getSupportsNativePayment() && (appWebState = appWebViewModel.state) != null) {
            z = appWebState.tryOpenPaywall(appWebViewModel.Q(), bridgeCall.getIsForeground());
        }
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        AppWebBridge.Message.TutorPaywall tutorPaywall = message instanceof AppWebBridge.Message.TutorPaywall ? (AppWebBridge.Message.TutorPaywall) message : null;
        if (!z) {
            String id = bridgeCall.getRequest().getId();
            return id != null ? new Command.ReplyError(id, "BUSY") : Command.None.INSTANCE;
        }
        AppWebDestination destination = appWebViewModel.getDestination();
        AppWebDestination appWebDestination = AppWebDestination.TUTOR;
        if (destination == appWebDestination && tutorPaywall != null) {
            return new Command.OpenTutorPaywall(tutorPaywall.getRequestId(), tutorPaywall.getSource());
        }
        if (appWebViewModel.getDestination() != appWebDestination) {
            return Command.OpenPaywall.INSTANCE;
        }
        AppWebState appWebState2 = appWebViewModel.state;
        if (appWebState2 != null) {
            appWebState2.onPaywallClosed();
        }
        return Command.None.INSTANCE;
    }

    public static final String R() {
        return AppWebUrls.INSTANCE.h5Origin(AppConstantInfo.INSTANCE.getNetEnvironment());
    }

    public static /* synthetic */ String documentStartScript$default(AppWebViewModel appWebViewModel, boolean z, boolean z2, boolean z3, boolean z4, Float f, boolean z5, int i, Object obj) {
        boolean z6;
        boolean z7 = false;
        boolean z8 = (i & 4) != 0 ? false : z3;
        boolean z9 = (i & 8) != 0 ? true : z4;
        Float f2 = (i & 16) != 0 ? null : f;
        if ((i & 32) != 0) {
            if (appWebViewModel.getDestination().getIsWriting() && z8) {
                z7 = true;
            }
            z6 = z7;
        } else {
            z6 = z5;
        }
        return appWebViewModel.documentStartScript(z, z2, z8, z9, f2, z6);
    }

    public static /* synthetic */ Object onMembershipChanged$default(AppWebViewModel appWebViewModel, boolean z, String str, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return appWebViewModel.onMembershipChanged(z, str, z2, continuation);
    }

    public static final Command w(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "it");
        appWebViewModel.bridgeReady = true;
        return Command.None.INSTANCE;
    }

    public static final Command x(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "it");
        appWebViewModel.pageReady = appWebViewModel.bridgeReady;
        return Command.None.INSTANCE;
    }

    public static final Command y(AppWebViewModel appWebViewModel, BridgeCall bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "call");
        AppWebBridge.Message message = bridgeCall.getRequest().getMessage();
        Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.appweb.AppWebBridge.Message.CloseTutor");
        final AppWebBridge.Message.CloseTutor closeTutor = (AppWebBridge.Message.CloseTutor) message;
        return appWebViewModel.W(bridgeCall, closeTutor.getRequestId(), new Function0() { // from class: com.mathsolvenow.panda.viewmodel.l
            public final Object invoke() {
                return AppWebViewModel.z(closeTutor);
            }
        });
    }

    public static final Command z(AppWebBridge.Message.CloseTutor closeTutor) {
        return new Command.CloseTutor(closeTutor.getRequestId());
    }

    public final String Q() {
        IUserInfoProvider userInfo;
        String userId;
        UserManager userManager = UserManager.INSTANCE;
        if (!userManager.isRealLoggedIn() || (userInfo = userManager.getUserInfo()) == null || (userId = userInfo.getUserId()) == null || StringsKt.isBlank(userId)) {
            return null;
        }
        return userId;
    }

    public final void S(String name) {
        List<String> listU = U();
        if (listU.contains(name)) {
            return;
        }
        Preferences.INSTANCE.getCurrent().putString(KEY_TUTOR_REPORTED_EXPERIMENTS, CollectionsKt.joinToString$default(CollectionsKt.plus(listU, name), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    public final AppWebPayload.Input T(boolean nativePaymentEnabled, boolean darkTheme, boolean embeddedInTab, boolean isVisible, Float safeAreaTop, boolean webOwnsTopInset) {
        return new AppWebPayload.Input(getDestination().getIsWriting(), this.sessionUid, BuildConfig.VERSION_NAME, LanguageUtil.INSTANCE.getLanguage(), darkTheme, nativePaymentEnabled, embeddedInTab ? "tab" : AppWebPayload.PRESENTATION_PAGE, this.writingEntry, getDestination().getIsWriting() && Preferences.INSTANCE.getCurrent().getBoolean(KEY_WRITING_ONBOARDING_SEEN, false), V9HeaderInterceptorKt.USER_GROUP_LABEL, V9HeaderInterceptorKt.USER_GLOBAL_LABEL, CacheUtil.INSTANCE.getFirstInstallTime(), null, getDestination().getContainer(), isVisible, getDestination() == AppWebDestination.TUTOR ? U() : CollectionsKt.emptyList(), safeAreaTop, webOwnsTopInset, 4096, null);
    }

    public final List<String> U() {
        String string = Preferences.INSTANCE.getCurrent().getString(KEY_TUTOR_REPORTED_EXPERIMENTS, "");
        List listSplit$default = StringsKt.split$default(string == null ? "" : string, new char[]{','}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Command V(AppWebNavigation.Decision decision, boolean isForeground, long nowMs) throws NoWhenBranchMatchedException {
        Command openExternal;
        AppWebState appWebState = this.state;
        if (appWebState == null) {
            return Command.None.INSTANCE;
        }
        if (decision instanceof AppWebNavigation.Decision.OpenInApp) {
            openExternal = new Command.OpenInApp(((AppWebNavigation.Decision.OpenInApp) decision).getUrl());
        } else {
            if (!(decision instanceof AppWebNavigation.Decision.OpenExternal)) {
                if (Intrinsics.areEqual(decision, AppWebNavigation.Decision.Allow.INSTANCE) || Intrinsics.areEqual(decision, AppWebNavigation.Decision.Block.INSTANCE)) {
                    return Command.None.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
            openExternal = new Command.OpenExternal(((AppWebNavigation.Decision.OpenExternal) decision).getUrl());
        }
        return appWebState.tryOpenLink(nowMs, isForeground) ? openExternal : Command.None.INSTANCE;
    }

    public final Command W(BridgeCall call, String requestId, Function0<? extends Command> command) {
        if (getDestination() != AppWebDestination.TUTOR) {
            return requestId != null ? new Command.ReplyError(requestId, "unsupported_method") : Command.None.INSTANCE;
        }
        if (call.getIsForeground()) {
            return (Command) command.invoke();
        }
        return requestId != null ? new Command.ReplyError(requestId, "not_visible") : Command.None.INSTANCE;
    }

    @Nullable
    public final String documentStartScript(boolean bridgeInstalled, boolean darkTheme, boolean embeddedInTab, boolean isVisible, @Nullable Float safeAreaTop, boolean webOwnsTopInset) {
        if (getDestination().getInjectsAppData()) {
            return AppWebPayload.INSTANCE.documentStartScript(T(bridgeInstalled && getDestination().getSupportsNativePayment(), darkTheme, embeddedInTab, isVisible, safeAreaTop, webOwnsTopInset));
        }
        return null;
    }

    @NotNull
    public final AppWebDestination getDestination() {
        AppWebDestination appWebDestination = this.destination;
        if (appWebDestination != null) {
            return appWebDestination;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destination");
        return null;
    }

    @NotNull
    public final String getH5Origin() {
        return (String) this.h5Origin.getValue();
    }

    @NotNull
    public final String getSessionUid() {
        return this.sessionUid;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003a  */
    public final boolean init(@NotNull AppWebDestination destination, @Nullable String initialUrl, @Nullable String writingEntry) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (this.state != null) {
            return isSessionValid();
        }
        String strQ = Q();
        if (strQ == null) {
            return false;
        }
        if (initialUrl == null || !AppWebUrls.INSTANCE.isTrustedHttpsUrl(initialUrl)) {
            initialUrl = null;
        }
        if (destination == AppWebDestination.LINK && initialUrl == null) {
            return false;
        }
        this.destination = destination;
        this.initialUrl = initialUrl;
        if (writingEntry == null) {
            writingEntry = destination.getDefaultEntry();
        } else {
            if (StringsKt.isBlank(writingEntry)) {
                writingEntry = null;
            }
            if (writingEntry == null) {
                writingEntry = destination.getDefaultEntry();
            }
        }
        this.writingEntry = writingEntry;
        this.sessionUid = strQ;
        AppWebState appWebState = new AppWebState(strQ);
        appWebState.seedMembership(CacheUtil.INSTANCE.isPlusUser());
        this.state = appWebState;
        return true;
    }

    public final boolean isSessionValid() {
        AppWebState appWebState = this.state;
        return appWebState != null && appWebState.isSameAccount(Q());
    }

    @NotNull
    public final Command onBridgeMessage(@Nullable String raw, boolean isForeground, long nowMs) {
        return onBridgeRequest(AppWebBridge.INSTANCE.parseRequest(raw), isForeground, nowMs);
    }

    @NotNull
    public final Command onBridgeRequest(@NotNull AppWebBridge.Request request, boolean isForeground, long nowMs) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.state == null) {
            return Command.None.INSTANCE;
        }
        if (!isSessionValid()) {
            return Command.None.INSTANCE;
        }
        if (request.getMessage() instanceof AppWebBridge.Message.NativeResponse) {
            return Command.None.INSTANCE;
        }
        if ((request.getMessage() instanceof AppWebBridge.Message.Invalid) || (request.getMessage() instanceof AppWebBridge.Message.Unsupported)) {
            String id = request.getId();
            return id != null ? new Command.ReplyError(id, "INVALID_REQUEST") : Command.None.INSTANCE;
        }
        CapabilityRegistry<BridgeCall, Command> capabilityRegistry = this.capabilities;
        String method = request.getMethod();
        if (method == null) {
            method = "";
        }
        Command commandDispatch = capabilityRegistry.dispatch(method, new BridgeCall(request, isForeground, nowMs));
        if (commandDispatch != null) {
            return commandDispatch;
        }
        String id2 = request.getId();
        Command.ReplyError replyError = id2 != null ? new Command.ReplyError(id2, "INVALID_REQUEST") : null;
        return replyError != null ? replyError : Command.None.INSTANCE;
    }

    public final void onDocumentNavigation() {
        this.bridgeReady = false;
        this.pageReady = false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x010f -> B:53:0x0113). Please report as a decompilation issue!!! */
    @Nullable
    public final Object onMembershipChanged(boolean z, @Nullable String str, boolean z2, @NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean z3;
        AppWebViewModel appWebViewModel;
        int i;
        int i2;
        AnonymousClass1 anonymousClass2;
        AppWebState appWebState;
        String str2;
        String str3;
        AppWebViewModel appWebViewModel2;
        AppWebState appWebState2;
        boolean z4;
        int i3;
        int i4;
        SubscriptionInfo subscriptionInfo;
        boolean z5;
        boolean zIsQonversionPlusUser;
        String strPaymentResumeUrl;
        AnonymousClass1 anonymousClass3;
        Object objWithTimeoutOrNull;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i5 = anonymousClass1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i5 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = anonymousClass1.label;
        int i7 = 2;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = anonymousClass1.I$2;
                i3 = anonymousClass1.I$1;
                int i8 = anonymousClass1.I$0;
                boolean z6 = anonymousClass1.Z$0;
                appWebState2 = (AppWebState) anonymousClass1.L$2;
                String str4 = (String) anonymousClass1.L$1;
                AppWebViewModel appWebViewModel3 = (AppWebViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                i = i8;
                z4 = z6;
                str3 = str4;
                appWebViewModel2 = appWebViewModel3;
                subscriptionInfo = (SubscriptionInfo) obj;
                if (!appWebViewModel2.isSessionValid()) {
                    return null;
                }
                if (subscriptionInfo != null || subscriptionInfo.isExpired() || subscriptionInfo.getExpiredTimestamp() <= System.currentTimeMillis()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                zIsQonversionPlusUser = CacheUtil.INSTANCE.isQonversionPlusUser();
                if (!z5 || zIsQonversionPlusUser) {
                    if (appWebState2.onMembershipConfirmed(z5, zIsQonversionPlusUser)) {
                        return (appWebViewModel2.getDestination().getIsWriting() || (strPaymentResumeUrl = AppWebUrls.INSTANCE.paymentResumeUrl(str3, appWebViewModel2.getH5Origin(), true)) == null) ? str3 : strPaymentResumeUrl;
                    }
                    return null;
                }
                if (!z4 || i4 == i7) {
                    return null;
                }
                anonymousClass1.L$0 = appWebViewModel2;
                anonymousClass1.L$1 = str3;
                anonymousClass1.L$2 = appWebState2;
                anonymousClass1.Z$0 = z4;
                anonymousClass1.I$0 = i;
                anonymousClass1.I$1 = i3;
                anonymousClass1.label = i7;
                if (DelayKt.delay(1500L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass3 = anonymousClass1;
                appWebState = appWebState2;
                appWebViewModel = appWebViewModel2;
                str2 = str3;
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i9 = anonymousClass1.I$1;
                int i10 = anonymousClass1.I$0;
                z4 = anonymousClass1.Z$0;
                AppWebState appWebState3 = (AppWebState) anonymousClass1.L$2;
                String str5 = (String) anonymousClass1.L$1;
                AppWebViewModel appWebViewModel4 = (AppWebViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass3 = anonymousClass1;
                appWebState = appWebState3;
                str2 = str5;
                appWebViewModel = appWebViewModel4;
                i = i10;
                i3 = i9;
            }
            int i11 = i3 + 1;
            anonymousClass2 = anonymousClass3;
            z3 = z4;
            i2 = i11;
            i7 = 2;
            if (i2 < i) {
                AppWebViewModel$onMembershipChanged$2$info$1 appWebViewModel$onMembershipChanged$2$info$1 = new AppWebViewModel$onMembershipChanged$2$info$1(appWebViewModel, null);
                anonymousClass2.L$0 = appWebViewModel;
                anonymousClass2.L$1 = str2;
                anonymousClass2.L$2 = appWebState;
                anonymousClass2.Z$0 = z3;
                anonymousClass2.I$0 = i;
                anonymousClass2.I$1 = i2;
                anonymousClass2.I$2 = i2;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, appWebViewModel$onMembershipChanged$2$info$1, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                obj = objWithTimeoutOrNull;
                appWebViewModel2 = appWebViewModel;
                appWebState2 = appWebState;
                anonymousClass1 = anonymousClass2;
                i3 = i2;
                z4 = z3;
                i4 = i3;
                subscriptionInfo = (SubscriptionInfo) obj;
                if (!appWebViewModel2.isSessionValid()) {
                    return null;
                }
                if (subscriptionInfo != null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                zIsQonversionPlusUser = CacheUtil.INSTANCE.isQonversionPlusUser();
                if (z5) {
                }
                if (appWebState2.onMembershipConfirmed(z5, zIsQonversionPlusUser)) {
                    return null;
                }
                if (appWebViewModel2.getDestination().getIsWriting()) {
                    return str3;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AppWebState appWebState4 = this.state;
            if (appWebState4 != null && getDestination().getIsWriting() && isSessionValid()) {
                z3 = z;
                if (appWebState4.shouldCheckMembership(z3, z2)) {
                    appWebViewModel = this;
                    i = 3;
                    i2 = 0;
                    anonymousClass2 = anonymousClass1;
                    appWebState = appWebState4;
                    str2 = str;
                    if (i2 < i) {
                        AppWebViewModel$onMembershipChanged$2$info$1 appWebViewModel$onMembershipChanged$2$info$2 = new AppWebViewModel$onMembershipChanged$2$info$1(appWebViewModel, null);
                        anonymousClass2.L$0 = appWebViewModel;
                        anonymousClass2.L$1 = str2;
                        anonymousClass2.L$2 = appWebState;
                        anonymousClass2.Z$0 = z3;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.I$1 = i2;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, appWebViewModel$onMembershipChanged$2$info$2, anonymousClass2);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        obj = objWithTimeoutOrNull;
                        appWebViewModel2 = appWebViewModel;
                        appWebState2 = appWebState;
                        anonymousClass1 = anonymousClass2;
                        i3 = i2;
                        z4 = z3;
                        i4 = i3;
                        subscriptionInfo = (SubscriptionInfo) obj;
                        if (!appWebViewModel2.isSessionValid()) {
                            return null;
                        }
                        if (subscriptionInfo != null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        zIsQonversionPlusUser = CacheUtil.INSTANCE.isQonversionPlusUser();
                        if (z5) {
                        }
                        if (appWebState2.onMembershipConfirmed(z5, zIsQonversionPlusUser)) {
                            return null;
                        }
                        if (appWebViewModel2.getDestination().getIsWriting()) {
                            return str3;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void onPageFinished(@Nullable String url, boolean loadFailed) {
        if (!loadFailed && getDestination().getIsWriting() && isSessionValid() && AppWebUrls.INSTANCE.isSameOrigin(url, getH5Origin())) {
            Preferences.INSTANCE.getCurrent().putBoolean(KEY_WRITING_ONBOARDING_SEEN, true);
        }
    }

    public final void onPaywallClosed() {
        AppWebState appWebState = this.state;
        if (appWebState != null) {
            appWebState.onPaywallClosed();
        }
    }

    public final void onTabVisible() {
        this.hasRefreshedPurchaseInfo = false;
    }

    public final void onUrlVisited(@Nullable String url) {
        if (AppWebUrls.INSTANCE.isTrustedHttpsUrl(url)) {
            this.lastVisitedUrl = url;
        }
    }

    @NotNull
    public final Command onUserLinkRequest(@NotNull AppWebNavigation.Decision decision, boolean isForeground, long nowMs) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        return V(decision, isForeground, nowMs);
    }

    @Nullable
    public final Object prepareTutorImages$Solvely_v3_0_6_11_27_00_41_release(@NotNull List<? extends Uri> list, int i, @NotNull Continuation<? super JsonArray> continuation) {
        return TutorImageAttachments.INSTANCE.encode(list, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object recoverWebSession(@NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        AppWebViewModel appWebViewModel;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object idToken = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(idToken);
            if (!isSessionValid()) {
                return Boxing.boxBoolean(false);
            }
            FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
            String str = this.sessionUid;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            idToken = firebaseIdTokenProvider.getIdToken(str, true, anonymousClass1);
            if (idToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            appWebViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            appWebViewModel = (AppWebViewModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(idToken);
        }
        if ((((IdTokenResult) idToken) instanceof IdTokenResult.Success) && appWebViewModel.isSessionValid()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public final void refreshPurchaseInfoOnLeave() {
        if (this.state == null || !getDestination().getIsWriting() || this.hasRefreshedPurchaseInfo || !isSessionValid()) {
            return;
        }
        this.hasRefreshedPurchaseInfo = true;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(AppWebSessionPolicy.PROFILE_PREFIX + getDestination().getGateKey() + "_leave", null), 2, (Object) null);
    }

    @NotNull
    public final String startUrl() {
        String str = this.lastVisitedUrl;
        String strRestorableUrl = str != null ? AppWebUrls.INSTANCE.restorableUrl(str, getH5Origin()) : null;
        if (strRestorableUrl != null) {
            return strRestorableUrl;
        }
        String str2 = this.initialUrl;
        return str2 == null ? AppWebUrls.INSTANCE.pageUrl(AppConstantInfo.INSTANCE.getNetEnvironment(), getDestination().getPath()) : str2;
    }

    @Nullable
    public final String themeChangeScript(boolean darkTheme) {
        if (getDestination().getInjectsAppData()) {
            return AppWebPayload.INSTANCE.themeChangeScript(darkTheme);
        }
        return null;
    }
}
