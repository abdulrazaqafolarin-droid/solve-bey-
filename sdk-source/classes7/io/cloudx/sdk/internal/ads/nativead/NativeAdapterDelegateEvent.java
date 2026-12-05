package io.cloudx.sdk.internal.ads.nativead;

import android.os.Bundle;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXNativeAd;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "", "<init>", "()V", "NativeAdLoaded", "Impression", "Click", "Closed", "Expired", "Error", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Click;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Closed;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Error;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Expired;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Impression;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$NativeAdLoaded;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NativeAdapterDelegateEvent {

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Click;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Click extends NativeAdapterDelegateEvent {

        @NotNull
        public static final Click INSTANCE = new Click();

        public Click() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Closed;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Closed extends NativeAdapterDelegateEvent {

        @NotNull
        public static final Closed INSTANCE = new Closed();

        public Closed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Error;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "<init>", "(Lio/cloudx/sdk/CloudXError;)V", "component1", "()Lio/cloudx/sdk/CloudXError;", "copy", "(Lio/cloudx/sdk/CloudXError;)Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Error;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error extends NativeAdapterDelegateEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloudXError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull CloudXError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, CloudXError cloudXError, int i, Object obj) {
            if ((i & 1) != 0) {
                cloudXError = error.error;
            }
            return error.copy(cloudXError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CloudXError getError() {
            return this.error;
        }

        @NotNull
        public final Error copy(@NotNull CloudXError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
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
            return "Error(error=" + this.error + ')';
        }
    }

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Expired;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Expired extends NativeAdapterDelegateEvent {

        @NotNull
        public static final Expired INSTANCE = new Expired();

        public Expired() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Impression;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "Landroid/os/Bundle;", "extraInfo", "<init>", "(Landroid/os/Bundle;)V", "component1", "()Landroid/os/Bundle;", "copy", "(Landroid/os/Bundle;)Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$Impression;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/os/Bundle;", "getExtraInfo", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Impression extends NativeAdapterDelegateEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bundle extraInfo;

        public Impression(@Nullable Bundle bundle) {
            super(null);
            this.extraInfo = bundle;
        }

        public static /* synthetic */ Impression copy$default(Impression impression, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = impression.extraInfo;
            }
            return impression.copy(bundle);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bundle getExtraInfo() {
            return this.extraInfo;
        }

        @NotNull
        public final Impression copy(@Nullable Bundle extraInfo) {
            return new Impression(extraInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Impression) && Intrinsics.areEqual(this.extraInfo, ((Impression) other).extraInfo);
        }

        @Nullable
        public final Bundle getExtraInfo() {
            return this.extraInfo;
        }

        public int hashCode() {
            Bundle bundle = this.extraInfo;
            if (bundle == null) {
                return 0;
            }
            return bundle.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(extraInfo=" + this.extraInfo + ')';
        }
    }

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$NativeAdLoaded;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "Lio/cloudx/sdk/CloudXNativeAd;", "nativeAd", "Landroid/os/Bundle;", "extraInfo", "<init>", "(Lio/cloudx/sdk/CloudXNativeAd;Landroid/os/Bundle;)V", "component1", "()Lio/cloudx/sdk/CloudXNativeAd;", "component2", "()Landroid/os/Bundle;", "copy", "(Lio/cloudx/sdk/CloudXNativeAd;Landroid/os/Bundle;)Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent$NativeAdLoaded;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXNativeAd;", "getNativeAd", "b", "Landroid/os/Bundle;", "getExtraInfo", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NativeAdLoaded extends NativeAdapterDelegateEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloudXNativeAd nativeAd;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bundle extraInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NativeAdLoaded(@NotNull CloudXNativeAd nativeAd, @Nullable Bundle bundle) {
            super(null);
            Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
            this.nativeAd = nativeAd;
            this.extraInfo = bundle;
        }

        public static /* synthetic */ NativeAdLoaded copy$default(NativeAdLoaded nativeAdLoaded, CloudXNativeAd cloudXNativeAd, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                cloudXNativeAd = nativeAdLoaded.nativeAd;
            }
            if ((i & 2) != 0) {
                bundle = nativeAdLoaded.extraInfo;
            }
            return nativeAdLoaded.copy(cloudXNativeAd, bundle);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CloudXNativeAd getNativeAd() {
            return this.nativeAd;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Bundle getExtraInfo() {
            return this.extraInfo;
        }

        @NotNull
        public final NativeAdLoaded copy(@NotNull CloudXNativeAd nativeAd, @Nullable Bundle extraInfo) {
            Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
            return new NativeAdLoaded(nativeAd, extraInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NativeAdLoaded)) {
                return false;
            }
            NativeAdLoaded nativeAdLoaded = (NativeAdLoaded) other;
            return Intrinsics.areEqual(this.nativeAd, nativeAdLoaded.nativeAd) && Intrinsics.areEqual(this.extraInfo, nativeAdLoaded.extraInfo);
        }

        @Nullable
        public final Bundle getExtraInfo() {
            return this.extraInfo;
        }

        @NotNull
        public final CloudXNativeAd getNativeAd() {
            return this.nativeAd;
        }

        public int hashCode() {
            int iHashCode = this.nativeAd.hashCode() * 31;
            Bundle bundle = this.extraInfo;
            return iHashCode + (bundle == null ? 0 : bundle.hashCode());
        }

        @NotNull
        public String toString() {
            return "NativeAdLoaded(nativeAd=" + this.nativeAd + ", extraInfo=" + this.extraInfo + ')';
        }
    }

    public /* synthetic */ NativeAdapterDelegateEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public NativeAdapterDelegateEvent() {
    }
}
