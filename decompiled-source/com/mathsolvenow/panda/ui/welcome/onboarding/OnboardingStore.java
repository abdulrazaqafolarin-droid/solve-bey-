package com.mathsolvenow.panda.ui.welcome.onboarding;

import com.google.gson.Gson;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingStore.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStore;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "read", "()Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "state", "", "save", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;)V", "", "uid", "claim", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "", "hasExistingPlan", "", "prefill", "(Ljava/lang/String;Z)Ljava/util/Map;", "consumePlan", "(Ljava/lang/String;)V", "Lcom/google/gson/Gson;", "a", "Lcom/google/gson/Gson;", "gson", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingStore.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class OnboardingStore {

    @NotNull
    public static final OnboardingStore INSTANCE = new OnboardingStore();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Gson gson = new Gson();

    @Nullable
    public final OnboardingState claim(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        OnboardingState onboardingState = read();
        if (!onboardingState.getCompleted() || !AppWebSessions.INSTANCE.isCurrentUser(uid) || (onboardingState.getOwnerUid() != null && !Intrinsics.areEqual(onboardingState.getOwnerUid(), uid))) {
            return null;
        }
        OnboardingState onboardingStateCopy$default = OnboardingState.copy$default(onboardingState, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, uid, 65535, null);
        save(onboardingStateCopy$default);
        return onboardingStateCopy$default;
    }

    public final void consumePlan(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        OnboardingState onboardingStateClaim = claim(uid);
        if (onboardingStateClaim == null) {
            return;
        }
        save(OnboardingState.copy$default(onboardingStateClaim, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 98303, null));
    }

    @NotNull
    public final Map<String, String> prefill(@NotNull String uid, boolean hasExistingPlan) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (hasExistingPlan) {
            return MapsKt.emptyMap();
        }
        OnboardingState onboardingStateClaim = claim(uid);
        if (onboardingStateClaim == null) {
            return MapsKt.emptyMap();
        }
        if (!onboardingStateClaim.getPendingPlan() || !Intrinsics.areEqual(onboardingStateClaim.getGoal(), "exam_prep") || StringsKt.isBlank(onboardingStateClaim.getExamName())) {
            return MapsKt.emptyMap();
        }
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("onboardingExamName", onboardingStateClaim.getExamName());
        String examId = onboardingStateClaim.getExamId();
        if (examId != null) {
        }
        String examDate = onboardingStateClaim.getExamDate();
        if (examDate != null) {
            String string = LocalDate.now().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (examDate.compareTo(string) <= 0) {
                examDate = null;
            }
            if (examDate != null) {
                mapCreateMapBuilder.put("onboardingExamDate", examDate);
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    @NotNull
    public final OnboardingState read() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            OnboardingState onboardingState = (OnboardingState) gson.fromJson(Preferences.INSTANCE.getGlobal().getString("new_onboarding_v1", ""), OnboardingState.class);
            if (onboardingState == null || !onboardingState.flow(true).contains(onboardingState.getStep())) {
                onboardingState = null;
            }
            obj = Result.constructor-impl(onboardingState);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        OnboardingState onboardingState2 = (OnboardingState) (Result.isFailure-impl(obj) ? null : obj);
        return onboardingState2 == null ? new OnboardingState(null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 131071, null) : onboardingState2;
    }

    public final void save(@NotNull OnboardingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Preferences preferences = Preferences.INSTANCE;
        preferences.getGlobal().putString("new_onboarding_v1", gson.toJson(state));
        if (state.getCompleted()) {
            preferences.getGlobal().putBoolean("IsShowBoarding", true);
        }
    }
}
