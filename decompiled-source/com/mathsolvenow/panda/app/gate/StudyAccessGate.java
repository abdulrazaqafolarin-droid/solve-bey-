package com.mathsolvenow.panda.app.gate;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.auth.AuthManager;
import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IAuthCallback;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.ui.login.LoginActivity;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StudyAccessGate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001GBa\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\u0004\b\u0014\u0010\u0015BG\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\u0004\b\u0014\u0010\u0018BG\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\u0004\b\u0014\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u001dJ\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u001dJ\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u001dJ\u0019\u0010/\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00104R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00106R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010C¨\u0006H"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "", "Landroidx/activity/result/ActivityResultCaller;", "resultCaller", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateOwner", "Lkotlin/Function0;", "Landroid/content/Context;", "contextProvider", "", "entryKey", "", "requireSubscription", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/app/gate/DenyReason;", "", "onDenied", "onGranted", "<init>", "(Landroidx/activity/result/ActivityResultCaller;Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/activity/ComponentActivity;", "activity", "(Landroidx/activity/ComponentActivity;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "launch", "()V", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "event", "m", "(Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;)V", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "action", CampaignEx.JSON_KEY_AD_R, "(Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;)V", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;", "v", "()Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;", "o", "t", "s", TtmlNode.TAG_P, "Landroid/os/Bundle;", "state", "u", "(Landroid/os/Bundle;)V", "a", "Landroidx/lifecycle/LifecycleOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "e", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow;", "f", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow;", "flow", "g", "savedStateKey", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "h", "Landroidx/activity/result/ActivityResultLauncher;", "loginLauncher", "i", "paywallLauncher", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudyAccessGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudyAccessGate.kt\ncom/mathsolvenow/panda/app/gate/StudyAccessGate\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,191:1\n1310#2,2:192\n*S KotlinDebug\n*F\n+ 1 StudyAccessGate.kt\ncom/mathsolvenow/panda/app/gate/StudyAccessGate\n*L\n185#1:192,2\n*E\n"})
public final class StudyAccessGate {

    @NotNull
    public static final String PAYWALL_FROM_PREFIX = "study_";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Context> contextProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String entryKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<DenyReason, Unit> onDenied;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onGranted;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessFlow flow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String savedStateKey;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> loginLauncher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> paywallLauncher;

    /* JADX WARN: Multi-variable type inference failed */
    public StudyAccessGate(ActivityResultCaller activityResultCaller, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, Function0<? extends Context> function0, String str, boolean z, Function1<? super DenyReason, Unit> function1, Function0<Unit> function2) {
        this.lifecycleOwner = lifecycleOwner;
        this.contextProvider = function0;
        this.entryKey = str;
        this.onDenied = function1;
        this.onGranted = function2;
        this.flow = new StudyAccessFlow(z);
        String str2 = "study_access_gate_" + str;
        this.savedStateKey = str2;
        this.loginLauncher = activityResultCaller.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.app.gate.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onActivityResult(Object obj) throws NoWhenBranchMatchedException {
                StudyAccessGate.n(this.a, (ActivityResult) obj);
            }
        });
        this.paywallLauncher = activityResultCaller.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.app.gate.f
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onActivityResult(Object obj) throws NoWhenBranchMatchedException {
                StudyAccessGate.q(this.a, (ActivityResult) obj);
            }
        });
        final SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
        savedStateRegistry.registerSavedStateProvider(str2, new SavedStateRegistry.SavedStateProvider() { // from class: com.mathsolvenow.panda.app.gate.g
            public final Bundle saveState() {
                return StudyAccessGate.l(this.a);
            }
        });
        lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.mathsolvenow.panda.app.gate.StudyAccessGate.6
            public void onCreate(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                StudyAccessGate studyAccessGate = StudyAccessGate.this;
                studyAccessGate.u(savedStateRegistry.consumeRestoredStateForKey(studyAccessGate.savedStateKey));
            }

            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                savedStateRegistry.unregisterSavedStateProvider(StudyAccessGate.this.savedStateKey);
            }
        });
    }

    public static final Unit h(DenyReason denyReason) {
        Intrinsics.checkNotNullParameter(denyReason, "it");
        return Unit.INSTANCE;
    }

    public static final Unit j(DenyReason denyReason) {
        Intrinsics.checkNotNullParameter(denyReason, "it");
        return Unit.INSTANCE;
    }

    public static final Context k(Fragment fragment) {
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return contextRequireContext;
    }

    public static final Bundle l(StudyAccessGate studyAccessGate) {
        return BundleKt.bundleOf(new Pair[]{TuplesKt.to("stage", studyAccessGate.flow.getStage().name()), TuplesKt.to("entitlementRefreshed", Boolean.valueOf(studyAccessGate.flow.getEntitlementRefreshed()))});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void n(StudyAccessGate studyAccessGate, ActivityResult activityResult) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        studyAccessGate.m(StudyAccessFlow.Event.LoginReturned.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void q(StudyAccessGate studyAccessGate, ActivityResult activityResult) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        studyAccessGate.m(StudyAccessFlow.Event.PaywallReturned.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void launch() throws NoWhenBranchMatchedException {
        m(StudyAccessFlow.Event.Start.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void m(StudyAccessFlow.Event event) throws NoWhenBranchMatchedException {
        r(this.flow.onEvent(event, v()));
    }

    public final void o() {
        this.loginLauncher.launch(new Intent((Context) this.contextProvider.invoke(), (Class<?>) LoginActivity.class));
    }

    public final void p() {
        VipBuyMoreAIActivity.Companion companion = VipBuyMoreAIActivity.INSTANCE;
        ActivityResultLauncher<Intent> activityResultLauncher = this.paywallLauncher;
        VipBuyMoreAIActivity.Companion.start$default(companion, (ActivityResultLauncher) activityResultLauncher, (Context) this.contextProvider.invoke(), PAYWALL_FROM_PREFIX + this.entryKey, false, 8, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r(StudyAccessAction action) throws NoWhenBranchMatchedException {
        LogUtils.INSTANCE.debugInfo("StudyAccessGate", "entry=" + this.entryKey + " stage=" + this.flow.getStage() + " action=" + action);
        if (Intrinsics.areEqual(action, StudyAccessAction.None.INSTANCE)) {
            return;
        }
        if (Intrinsics.areEqual(action, StudyAccessAction.OpenLogin.INSTANCE)) {
            o();
            return;
        }
        if (Intrinsics.areEqual(action, StudyAccessAction.ResetSessionThenLogin.INSTANCE)) {
            t();
            return;
        }
        if (Intrinsics.areEqual(action, StudyAccessAction.RefreshEntitlement.INSTANCE)) {
            s();
            return;
        }
        if (Intrinsics.areEqual(action, StudyAccessAction.OpenPaywall.INSTANCE)) {
            p();
        } else if (Intrinsics.areEqual(action, StudyAccessAction.Grant.INSTANCE)) {
            this.onGranted.invoke();
        } else {
            if (!(action instanceof StudyAccessAction.Deny)) {
                throw new NoWhenBranchMatchedException();
            }
            this.onDenied.invoke(((StudyAccessAction.Deny) action).getReason());
        }
    }

    public final void s() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new StudyAccessGate$refreshEntitlement$1(this, null), 3, (Object) null);
    }

    public final void t() {
        LogUtils.INSTANCE.warnInfo("StudyAccessGate", "entry=" + this.entryKey + " firebase session missing for logged-in user, sign out and re-login");
        FirebaseIdTokenProvider.INSTANCE.clear();
        UserManager.INSTANCE.handleSignOut();
        IAuthCallback iAuthCallback = null;
        new AuthManager(iAuthCallback, 1, iAuthCallback).signInAnonymously();
        o();
    }

    public final void u(Bundle state) {
        String string;
        StudyAccessFlow.Stage stage;
        if (state == null || (string = state.getString("stage")) == null) {
            return;
        }
        StudyAccessFlow.Stage[] stageArrValues = StudyAccessFlow.Stage.values();
        int length = stageArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                stage = null;
                break;
            }
            stage = stageArrValues[i];
            if (Intrinsics.areEqual(stage.name(), string)) {
                break;
            } else {
                i++;
            }
        }
        if (stage == null) {
            return;
        }
        this.flow.restore(stage, state.getBoolean("entitlementRefreshed", false));
        LogUtils.INSTANCE.debugInfo("StudyAccessGate", "entry=" + this.entryKey + " restored stage=" + this.flow.getStage());
    }

    public final StudyAccessFlow.Snapshot v() {
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String uid = currentUser != null ? currentUser.getUid() : null;
        return new StudyAccessFlow.Snapshot(userManager.isRealLoggedIn(), uid != null && Intrinsics.areEqual(uid, userId), CacheUtil.INSTANCE.isPlusUser());
    }

    public /* synthetic */ StudyAccessGate(ComponentActivity componentActivity, String str, boolean z, Function1 function1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(componentActivity, str, (i & 4) != 0 ? true : z, (Function1<? super DenyReason, Unit>) ((i & 8) != 0 ? new Function1() { // from class: com.mathsolvenow.panda.app.gate.a
            public final Object invoke(Object obj) {
                return StudyAccessGate.h((DenyReason) obj);
            }
        } : function1), (Function0<Unit>) function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StudyAccessGate(@NotNull final ComponentActivity componentActivity, @NotNull String str, boolean z, @NotNull Function1<? super DenyReason, Unit> function1, @NotNull Function0<Unit> function0) {
        this(componentActivity, componentActivity, componentActivity, new Function0() { // from class: com.mathsolvenow.panda.app.gate.c
            public final Object invoke() {
                return StudyAccessGate.i(componentActivity);
            }
        }, str, z, function1, function0);
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        Intrinsics.checkNotNullParameter(str, "entryKey");
        Intrinsics.checkNotNullParameter(function1, "onDenied");
        Intrinsics.checkNotNullParameter(function0, "onGranted");
    }

    public /* synthetic */ StudyAccessGate(Fragment fragment, String str, boolean z, Function1 function1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, str, (i & 4) != 0 ? true : z, (Function1<? super DenyReason, Unit>) ((i & 8) != 0 ? new Function1() { // from class: com.mathsolvenow.panda.app.gate.b
            public final Object invoke(Object obj) {
                return StudyAccessGate.j((DenyReason) obj);
            }
        } : function1), (Function0<Unit>) function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StudyAccessGate(@NotNull final Fragment fragment, @NotNull String str, boolean z, @NotNull Function1<? super DenyReason, Unit> function1, @NotNull Function0<Unit> function0) {
        this(fragment, fragment, fragment, new Function0() { // from class: com.mathsolvenow.panda.app.gate.d
            public final Object invoke() {
                return StudyAccessGate.k(fragment);
            }
        }, str, z, function1, function0);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(str, "entryKey");
        Intrinsics.checkNotNullParameter(function1, "onDenied");
        Intrinsics.checkNotNullParameter(function0, "onGranted");
    }

    public static final Context i(ComponentActivity componentActivity) {
        return componentActivity;
    }
}
