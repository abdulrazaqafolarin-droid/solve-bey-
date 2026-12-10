package com.mathsolvenow.panda.app.gate;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudyAccessFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001:\u0003'()B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR$\u0010#\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow;", "", "", "requireSubscription", "<init>", "(Z)V", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "event", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;", "snapshot", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "onEvent", "(Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;)Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Stage;", "savedStage", "savedEntitlementRefreshed", "", "restore", "(Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Stage;Z)V", "reset", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;)Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "a", "c", "e", "()Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;)Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "Z", "value", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Stage;", "getStage", "()Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Stage;", "stage", "getEntitlementRefreshed", "()Z", "entitlementRefreshed", "Stage", "Snapshot", "Event", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudyAccessFlow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean requireSubscription;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Stage stage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean entitlementRefreshed;

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "", "<init>", "()V", "Start", "LoginReturned", "EntitlementRefreshed", "PaywallReturned", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$EntitlementRefreshed;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$LoginReturned;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$PaywallReturned;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$Start;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Event {

        /* JADX INFO: compiled from: StudyAccessFlow.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$EntitlementRefreshed;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "", "completed", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$EntitlementRefreshed;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getCompleted", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class EntitlementRefreshed extends Event {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean completed;

            public EntitlementRefreshed(boolean z) {
                super(null);
                this.completed = z;
            }

            public static /* synthetic */ EntitlementRefreshed copy$default(EntitlementRefreshed entitlementRefreshed, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = entitlementRefreshed.completed;
                }
                return entitlementRefreshed.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getCompleted() {
                return this.completed;
            }

            @NotNull
            public final EntitlementRefreshed copy(boolean completed) {
                return new EntitlementRefreshed(completed);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EntitlementRefreshed) && this.completed == ((EntitlementRefreshed) other).completed;
            }

            public final boolean getCompleted() {
                return this.completed;
            }

            public int hashCode() {
                return Boolean.hashCode(this.completed);
            }

            @NotNull
            public String toString() {
                return "EntitlementRefreshed(completed=" + this.completed + ")";
            }
        }

        /* JADX INFO: compiled from: StudyAccessFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$LoginReturned;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class LoginReturned extends Event {

            @NotNull
            public static final LoginReturned INSTANCE = new LoginReturned();

            public LoginReturned() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: StudyAccessFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$PaywallReturned;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PaywallReturned extends Event {

            @NotNull
            public static final PaywallReturned INSTANCE = new PaywallReturned();

            public PaywallReturned() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: StudyAccessFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event$Start;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Event;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Start extends Event {

            @NotNull
            public static final Start INSTANCE = new Start();

            public Start() {
                super(null);
            }
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Event() {
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0003\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0005\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;", "", "", "isRealLoggedIn", "hasFirebaseSession", "isSubscribed", "<init>", "(ZZZ)V", "component1", "()Z", "component2", "component3", "copy", "(ZZZ)Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Snapshot;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getHasFirebaseSession", "c", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isRealLoggedIn;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean hasFirebaseSession;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isSubscribed;

        public Snapshot(boolean z, boolean z2, boolean z3) {
            this.isRealLoggedIn = z;
            this.hasFirebaseSession = z2;
            this.isSubscribed = z3;
        }

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = snapshot.isRealLoggedIn;
            }
            if ((i & 2) != 0) {
                z2 = snapshot.hasFirebaseSession;
            }
            if ((i & 4) != 0) {
                z3 = snapshot.isSubscribed;
            }
            return snapshot.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsRealLoggedIn() {
            return this.isRealLoggedIn;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasFirebaseSession() {
            return this.hasFirebaseSession;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsSubscribed() {
            return this.isSubscribed;
        }

        @NotNull
        public final Snapshot copy(boolean isRealLoggedIn, boolean hasFirebaseSession, boolean isSubscribed) {
            return new Snapshot(isRealLoggedIn, hasFirebaseSession, isSubscribed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return this.isRealLoggedIn == snapshot.isRealLoggedIn && this.hasFirebaseSession == snapshot.hasFirebaseSession && this.isSubscribed == snapshot.isSubscribed;
        }

        public final boolean getHasFirebaseSession() {
            return this.hasFirebaseSession;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isRealLoggedIn) * 31) + Boolean.hashCode(this.hasFirebaseSession)) * 31) + Boolean.hashCode(this.isSubscribed);
        }

        public final boolean isRealLoggedIn() {
            return this.isRealLoggedIn;
        }

        public final boolean isSubscribed() {
            return this.isSubscribed;
        }

        @NotNull
        public String toString() {
            return "Snapshot(isRealLoggedIn=" + this.isRealLoggedIn + ", hasFirebaseSession=" + this.hasFirebaseSession + ", isSubscribed=" + this.isSubscribed + ")";
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessFlow$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "AWAITING_LOGIN", "REFRESHING_ENTITLEMENT", "AWAITING_PAYWALL", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Stage {
        IDLE,
        AWAITING_LOGIN,
        REFRESHING_ENTITLEMENT,
        AWAITING_PAYWALL;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Stage> getEntries() {
            return b;
        }
    }

    public StudyAccessFlow() {
        this(false, 1, null);
    }

    public final StudyAccessAction a(Snapshot snapshot) {
        return this.requireSubscription ? c(snapshot) : d(StudyAccessAction.Grant.INSTANCE);
    }

    public final StudyAccessAction b(Snapshot snapshot) {
        if (!snapshot.isRealLoggedIn()) {
            this.stage = Stage.AWAITING_LOGIN;
            return StudyAccessAction.OpenLogin.INSTANCE;
        }
        if (snapshot.getHasFirebaseSession()) {
            return a(snapshot);
        }
        this.stage = Stage.AWAITING_LOGIN;
        return StudyAccessAction.ResetSessionThenLogin.INSTANCE;
    }

    public final StudyAccessAction c(Snapshot snapshot) {
        if (snapshot.isSubscribed()) {
            return d(StudyAccessAction.Grant.INSTANCE);
        }
        if (this.entitlementRefreshed) {
            return e();
        }
        this.stage = Stage.REFRESHING_ENTITLEMENT;
        return StudyAccessAction.RefreshEntitlement.INSTANCE;
    }

    public final StudyAccessAction d(StudyAccessAction action) {
        reset();
        return action;
    }

    public final StudyAccessAction e() {
        this.stage = Stage.AWAITING_PAYWALL;
        return StudyAccessAction.OpenPaywall.INSTANCE;
    }

    public final boolean getEntitlementRefreshed() {
        return this.entitlementRefreshed;
    }

    @NotNull
    public final Stage getStage() {
        return this.stage;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final StudyAccessAction onEvent(@NotNull Event event, @NotNull Snapshot snapshot) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        if (Intrinsics.areEqual(event, Event.Start.INSTANCE)) {
            if (this.stage != Stage.IDLE) {
                return StudyAccessAction.None.INSTANCE;
            }
            this.entitlementRefreshed = false;
            return b(snapshot);
        }
        if (Intrinsics.areEqual(event, Event.LoginReturned.INSTANCE)) {
            if (this.stage != Stage.AWAITING_LOGIN) {
                return StudyAccessAction.None.INSTANCE;
            }
            if (snapshot.isRealLoggedIn()) {
                return !snapshot.getHasFirebaseSession() ? d(new StudyAccessAction.Deny(DenyReason.SESSION_INVALID)) : a(snapshot);
            }
            return d(new StudyAccessAction.Deny(DenyReason.LOGIN_CANCELLED));
        }
        if (event instanceof Event.EntitlementRefreshed) {
            if (this.stage != Stage.REFRESHING_ENTITLEMENT) {
                return StudyAccessAction.None.INSTANCE;
            }
            this.entitlementRefreshed = true;
            if (snapshot.isSubscribed()) {
                return d(StudyAccessAction.Grant.INSTANCE);
            }
            return !((Event.EntitlementRefreshed) event).getCompleted() ? d(new StudyAccessAction.Deny(DenyReason.ENTITLEMENT_UNAVAILABLE)) : e();
        }
        if (!Intrinsics.areEqual(event, Event.PaywallReturned.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.stage != Stage.AWAITING_PAYWALL) {
            return StudyAccessAction.None.INSTANCE;
        }
        if (snapshot.isRealLoggedIn()) {
            return snapshot.isSubscribed() ? d(StudyAccessAction.Grant.INSTANCE) : d(new StudyAccessAction.Deny(DenyReason.NOT_SUBSCRIBED));
        }
        return d(new StudyAccessAction.Deny(DenyReason.LOGIN_CANCELLED));
    }

    public final void reset() {
        this.stage = Stage.IDLE;
        this.entitlementRefreshed = false;
    }

    public final void restore(@NotNull Stage savedStage, boolean savedEntitlementRefreshed) {
        Intrinsics.checkNotNullParameter(savedStage, "savedStage");
        if (savedStage == Stage.REFRESHING_ENTITLEMENT) {
            reset();
        } else {
            this.stage = savedStage;
            this.entitlementRefreshed = savedEntitlementRefreshed;
        }
    }

    public StudyAccessFlow(boolean z) {
        this.requireSubscription = z;
        this.stage = Stage.IDLE;
    }

    public /* synthetic */ StudyAccessFlow(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
