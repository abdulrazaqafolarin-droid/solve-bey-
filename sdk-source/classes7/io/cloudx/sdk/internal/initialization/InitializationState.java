package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.internal.CXSdkContext;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitializationState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/initialization/InitializationState;", "", "<init>", "()V", "Uninitialized", "Initializing", "Initialized", "Lio/cloudx/sdk/internal/initialization/InitializationState$Initialized;", "Lio/cloudx/sdk/internal/initialization/InitializationState$Initializing;", "Lio/cloudx/sdk/internal/initialization/InitializationState$Uninitialized;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class InitializationState {

    /* JADX INFO: compiled from: InitializationState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/initialization/InitializationState$Initialized;", "Lio/cloudx/sdk/internal/initialization/InitializationState;", "Lio/cloudx/sdk/internal/CXSdkContext;", "sdkContext", "<init>", "(Lio/cloudx/sdk/internal/CXSdkContext;)V", "component1", "()Lio/cloudx/sdk/internal/CXSdkContext;", "copy", "(Lio/cloudx/sdk/internal/CXSdkContext;)Lio/cloudx/sdk/internal/initialization/InitializationState$Initialized;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/CXSdkContext;", "getSdkContext", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Initialized extends InitializationState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CXSdkContext sdkContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull CXSdkContext sdkContext) {
            super(null);
            Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
            this.sdkContext = sdkContext;
        }

        public static /* synthetic */ Initialized copy$default(Initialized initialized, CXSdkContext cXSdkContext, int i, Object obj) {
            if ((i & 1) != 0) {
                cXSdkContext = initialized.sdkContext;
            }
            return initialized.copy(cXSdkContext);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CXSdkContext getSdkContext() {
            return this.sdkContext;
        }

        @NotNull
        public final Initialized copy(@NotNull CXSdkContext sdkContext) {
            Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
            return new Initialized(sdkContext);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialized) && Intrinsics.areEqual(this.sdkContext, ((Initialized) other).sdkContext);
        }

        @NotNull
        public final CXSdkContext getSdkContext() {
            return this.sdkContext;
        }

        public int hashCode() {
            return this.sdkContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "Initialized(sdkContext=" + this.sdkContext + ')';
        }
    }

    /* JADX INFO: compiled from: InitializationState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/initialization/InitializationState$Initializing;", "Lio/cloudx/sdk/internal/initialization/InitializationState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Initializing extends InitializationState {

        @NotNull
        public static final Initializing INSTANCE = new Initializing();

        public Initializing() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Initializing);
        }

        public int hashCode() {
            return 1728721278;
        }

        @NotNull
        public String toString() {
            return "Initializing";
        }
    }

    /* JADX INFO: compiled from: InitializationState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/initialization/InitializationState$Uninitialized;", "Lio/cloudx/sdk/internal/initialization/InitializationState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Uninitialized extends InitializationState {

        @NotNull
        public static final Uninitialized INSTANCE = new Uninitialized();

        public Uninitialized() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Uninitialized);
        }

        public int hashCode() {
            return -146839670;
        }

        @NotNull
        public String toString() {
            return "Uninitialized";
        }
    }

    public /* synthetic */ InitializationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public InitializationState() {
    }
}
