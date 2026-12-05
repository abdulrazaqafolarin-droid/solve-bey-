package io.cloudx.sdk.internal.ads.banner;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BannerAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "", "<init>", "()V", "Load", "Show", "Impression", "Click", "Hide", "Expanded", "Collapsed", "Error", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Click;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Collapsed;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Error;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Expanded;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Hide;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Impression;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Load;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Show;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BannerAdapterDelegateEvent {

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Click;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Click extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Click INSTANCE = new Click();

        public Click() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Collapsed;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Collapsed extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Collapsed INSTANCE = new Collapsed();

        public Collapsed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Error;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "<init>", "(Lio/cloudx/sdk/CloudXError;)V", "component1", "()Lio/cloudx/sdk/CloudXError;", "copy", "(Lio/cloudx/sdk/CloudXError;)Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Error;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error extends BannerAdapterDelegateEvent {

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

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Expanded;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Expanded extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Expanded INSTANCE = new Expanded();

        public Expanded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Hide;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Hide extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Hide INSTANCE = new Hide();

        public Hide() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Impression;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Impression extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Impression INSTANCE = new Impression();

        public Impression() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Load;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Load extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Load INSTANCE = new Load();

        public Load() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent$Show;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Show extends BannerAdapterDelegateEvent {

        @NotNull
        public static final Show INSTANCE = new Show();

        public Show() {
            super(null);
        }
    }

    public /* synthetic */ BannerAdapterDelegateEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public BannerAdapterDelegateEvent() {
    }
}
