package io.cloudx.sdk.internal.util;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0019\u001aB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J4\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\fH\u0086\bø\u0001\u0000J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\fH\u0086\bø\u0001\u0000J&\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\fH\u0086\bø\u0001\u0000J,\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0000\"\u0004\b\u0001\u0010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00110\fH\u0086\bø\u0001\u0000J2\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0000\"\u0004\b\u0001\u0010\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00000\fH\u0086\bø\u0001\u0000J\u000b\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u000eJ\r\u0010\u0017\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0015J\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eR\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007\u0082\u0001\u0002\u001b\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"}, d2 = {"Lio/cloudx/sdk/internal/util/CXResult;", "R", "", "<init>", "()V", "isSuccess", "", "()Z", "isFailure", "fold", "", "onSuccess", "Lkotlin/Function1;", "onFailure", "Lio/cloudx/sdk/CloudXError;", HandleInvocationsFromAdViewer.KEY_ACTION, "map", "T", "transform", "flatMap", "requireSuccess", "()Ljava/lang/Object;", "requireFailure", "successOrNull", "failureOrNull", "Success", "Failure", "Lio/cloudx/sdk/internal/util/CXResult$Failure;", "Lio/cloudx/sdk/internal/util/CXResult$Success;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CXResult<R> {

    /* JADX INFO: compiled from: CXResult.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lio/cloudx/sdk/internal/util/CXResult$Failure;", "Lio/cloudx/sdk/internal/util/CXResult;", "", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "<init>", "(Lio/cloudx/sdk/CloudXError;)V", "component1", "()Lio/cloudx/sdk/CloudXError;", "copy", "(Lio/cloudx/sdk/CloudXError;)Lio/cloudx/sdk/internal/util/CXResult$Failure;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failure extends CXResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloudXError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull CloudXError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, CloudXError cloudXError, int i, Object obj) {
            if ((i & 1) != 0) {
                cloudXError = failure.error;
            }
            return failure.copy(cloudXError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CloudXError getError() {
            return this.error;
        }

        @NotNull
        public final Failure copy(@NotNull CloudXError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
        }

        @NotNull
        public final CloudXError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(error=" + this.error + ')';
        }
    }

    /* JADX INFO: compiled from: CXResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/util/CXResult$Success;", "R", "Lio/cloudx/sdk/internal/util/CXResult;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "<init>", "(Ljava/lang/Object;)V", "component1", "()Ljava/lang/Object;", "copy", "(Ljava/lang/Object;)Lio/cloudx/sdk/internal/util/CXResult$Success;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getValue", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success<R> extends CXResult<R> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final R value;

        public Success(R r) {
            super(null);
            this.value = r;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.value;
            }
            return success.copy(obj);
        }

        public final R component1() {
            return this.value;
        }

        @NotNull
        public final Success<R> copy(R value) {
            return new Success<>(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.value, ((Success) other).value);
        }

        public final R getValue() {
            return this.value;
        }

        public int hashCode() {
            R r = this.value;
            if (r == null) {
                return 0;
            }
            return r.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.value + ')';
        }
    }

    public /* synthetic */ CXResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public final CloudXError failureOrNull() {
        if (this instanceof Success) {
            return null;
        }
        if (this instanceof Failure) {
            return ((Failure) this).getError();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> CXResult<T> flatMap(@NotNull Function1<? super R, ? extends CXResult<? extends T>> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (this instanceof Success) {
            return transform.invoke((Object) ((Success) this).getValue());
        }
        if (this instanceof Failure) {
            return this;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void fold(@NotNull Function1<? super R, Unit> onSuccess, @NotNull Function1<? super CloudXError, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (this instanceof Success) {
            onSuccess.invoke((Object) ((Success) this).getValue());
        } else {
            if (!(this instanceof Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            onFailure.invoke(((Failure) this).getError());
        }
    }

    public final boolean isFailure() {
        return this instanceof Failure;
    }

    public final boolean isSuccess() {
        return this instanceof Success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> CXResult<T> map(@NotNull Function1<? super R, ? extends T> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (this instanceof Success) {
            return new Success(transform.invoke((Object) ((Success) this).getValue()));
        }
        if (this instanceof Failure) {
            return this;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final CXResult<R> onFailure(@NotNull Function1<? super CloudXError, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this instanceof Failure) {
            action.invoke(((Failure) this).getError());
        }
        return this;
    }

    @NotNull
    public final CXResult<R> onSuccess(@NotNull Function1<? super R, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this instanceof Success) {
            action.invoke((Object) ((Success) this).getValue());
        }
        return this;
    }

    @NotNull
    public final CloudXError requireFailure() {
        if (!(this instanceof Success)) {
            if (this instanceof Failure) {
                return ((Failure) this).getError();
            }
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException(("Expected Failure but was Success: " + ((Success) this).getValue()).toString());
    }

    public final R requireSuccess() {
        if (this instanceof Success) {
            return (R) ((Success) this).getValue();
        }
        if (!(this instanceof Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException(("Expected Success but was Failure: " + ((Failure) this).getError()).toString());
    }

    @Nullable
    public final R successOrNull() {
        if (this instanceof Success) {
            return (R) ((Success) this).getValue();
        }
        if (this instanceof Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public CXResult() {
    }
}
