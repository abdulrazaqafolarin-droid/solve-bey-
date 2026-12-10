package com.mathsolvenow.panda.app.gate;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudyAccessFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "", "<init>", "()V", "None", "OpenLogin", "ResetSessionThenLogin", "RefreshEntitlement", "OpenPaywall", "Grant", "Deny", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$Deny;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$Grant;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$None;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$OpenLogin;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$OpenPaywall;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$RefreshEntitlement;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$ResetSessionThenLogin;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class StudyAccessAction {

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$Deny;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "Lcom/mathsolvenow/panda/app/gate/DenyReason;", "reason", "<init>", "(Lcom/mathsolvenow/panda/app/gate/DenyReason;)V", "component1", "()Lcom/mathsolvenow/panda/app/gate/DenyReason;", "copy", "(Lcom/mathsolvenow/panda/app/gate/DenyReason;)Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$Deny;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/app/gate/DenyReason;", "getReason", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Deny extends StudyAccessAction {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DenyReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Deny(@NotNull DenyReason denyReason) {
            super(null);
            Intrinsics.checkNotNullParameter(denyReason, "reason");
            this.reason = denyReason;
        }

        public static /* synthetic */ Deny copy$default(Deny deny, DenyReason denyReason, int i, Object obj) {
            if ((i & 1) != 0) {
                denyReason = deny.reason;
            }
            return deny.copy(denyReason);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DenyReason getReason() {
            return this.reason;
        }

        @NotNull
        public final Deny copy(@NotNull DenyReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Deny(reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deny) && this.reason == ((Deny) other).reason;
        }

        @NotNull
        public final DenyReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        @NotNull
        public String toString() {
            return "Deny(reason=" + this.reason + ")";
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$Grant;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Grant extends StudyAccessAction {

        @NotNull
        public static final Grant INSTANCE = new Grant();

        public Grant() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$None;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None extends StudyAccessAction {

        @NotNull
        public static final None INSTANCE = new None();

        public None() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$OpenLogin;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OpenLogin extends StudyAccessAction {

        @NotNull
        public static final OpenLogin INSTANCE = new OpenLogin();

        public OpenLogin() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$OpenPaywall;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OpenPaywall extends StudyAccessAction {

        @NotNull
        public static final OpenPaywall INSTANCE = new OpenPaywall();

        public OpenPaywall() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$RefreshEntitlement;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RefreshEntitlement extends StudyAccessAction {

        @NotNull
        public static final RefreshEntitlement INSTANCE = new RefreshEntitlement();

        public RefreshEntitlement() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StudyAccessFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/app/gate/StudyAccessAction$ResetSessionThenLogin;", "Lcom/mathsolvenow/panda/app/gate/StudyAccessAction;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ResetSessionThenLogin extends StudyAccessAction {

        @NotNull
        public static final ResetSessionThenLogin INSTANCE = new ResetSessionThenLogin();

        public ResetSessionThenLogin() {
            super(null);
        }
    }

    public /* synthetic */ StudyAccessAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public StudyAccessAction() {
    }
}
