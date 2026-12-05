package io.cloudx.sdk.internal.tracker.metrics;

import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MetricsType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType;", "", "typeCode", "", "<init>", "(Ljava/lang/String;)V", "getTypeCode", "()Ljava/lang/String;", AndroidInitializeBoldSDK.MSG_NETWORK, "Method", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MetricsType {

    @NotNull
    private final String typeCode;

    /* JADX INFO: compiled from: MetricsType.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\f\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType;", "typeCode", "", "<init>", "(Ljava/lang/String;)V", "SdkInitMethod", "CreateBanner", "CreateInterstitial", "CreateRewarded", "CreateMrec", "CreateNative", "SetHashedUserId", "SetUserKeyValues", "SetAppKeyValues", "BannerRefresh", "SetHasUserConsent", "SetDoNotSell", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$BannerRefresh;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateBanner;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateInterstitial;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateMrec;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateNative;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateRewarded;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SdkInitMethod;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetAppKeyValues;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetDoNotSell;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetHasUserConsent;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetHashedUserId;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetUserKeyValues;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Method extends MetricsType {

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$BannerRefresh;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class BannerRefresh extends Method {

            @NotNull
            public static final BannerRefresh INSTANCE = new BannerRefresh();

            private BannerRefresh() {
                super("method_banner_refresh", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateBanner;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CreateBanner extends Method {

            @NotNull
            public static final CreateBanner INSTANCE = new CreateBanner();

            private CreateBanner() {
                super("method_create_banner", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateInterstitial;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CreateInterstitial extends Method {

            @NotNull
            public static final CreateInterstitial INSTANCE = new CreateInterstitial();

            private CreateInterstitial() {
                super("method_create_interstitial", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateMrec;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CreateMrec extends Method {

            @NotNull
            public static final CreateMrec INSTANCE = new CreateMrec();

            private CreateMrec() {
                super("method_create_mrec", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateNative;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CreateNative extends Method {

            @NotNull
            public static final CreateNative INSTANCE = new CreateNative();

            private CreateNative() {
                super("method_create_native", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$CreateRewarded;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CreateRewarded extends Method {

            @NotNull
            public static final CreateRewarded INSTANCE = new CreateRewarded();

            private CreateRewarded() {
                super("method_create_rewarded", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SdkInitMethod;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SdkInitMethod extends Method {

            @NotNull
            public static final SdkInitMethod INSTANCE = new SdkInitMethod();

            private SdkInitMethod() {
                super("method_sdk_init", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetAppKeyValues;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SetAppKeyValues extends Method {

            @NotNull
            public static final SetAppKeyValues INSTANCE = new SetAppKeyValues();

            private SetAppKeyValues() {
                super("method_set_app_key_values", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetDoNotSell;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SetDoNotSell extends Method {

            @NotNull
            public static final SetDoNotSell INSTANCE = new SetDoNotSell();

            private SetDoNotSell() {
                super("method_set_do_not_sell", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetHasUserConsent;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SetHasUserConsent extends Method {

            @NotNull
            public static final SetHasUserConsent INSTANCE = new SetHasUserConsent();

            private SetHasUserConsent() {
                super("method_set_has_user_consent", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetHashedUserId;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SetHashedUserId extends Method {

            @NotNull
            public static final SetHashedUserId INSTANCE = new SetHashedUserId();

            private SetHashedUserId() {
                super("method_set_hashed_user_id", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method$SetUserKeyValues;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SetUserKeyValues extends Method {

            @NotNull
            public static final SetUserKeyValues INSTANCE = new SetUserKeyValues();

            private SetUserKeyValues() {
                super("method_set_user_key_values", null);
            }
        }

        public /* synthetic */ Method(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private Method(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: MetricsType.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType;", "typeCode", "", "<init>", "(Ljava/lang/String;)V", "SdkInit", "GeoApi", "BidRequest", "AdapterInit", "AdapterLoad", "AdapterError", "TimeToFirstAd", "BidTokenCollection", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$AdapterError;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$AdapterInit;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$AdapterLoad;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$BidRequest;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$BidTokenCollection;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$GeoApi;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$SdkInit;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$TimeToFirstAd;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Network extends MetricsType {

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$AdapterError;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AdapterError extends Network {

            @NotNull
            public static final AdapterError INSTANCE = new AdapterError();

            private AdapterError() {
                super("network_call_adapter_error", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$AdapterInit;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AdapterInit extends Network {

            @NotNull
            public static final AdapterInit INSTANCE = new AdapterInit();

            private AdapterInit() {
                super("network_call_adapter_init", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$AdapterLoad;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AdapterLoad extends Network {

            @NotNull
            public static final AdapterLoad INSTANCE = new AdapterLoad();

            private AdapterLoad() {
                super("network_call_adapter_load", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$BidRequest;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class BidRequest extends Network {

            @NotNull
            public static final BidRequest INSTANCE = new BidRequest();

            private BidRequest() {
                super("network_call_bid_req", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$BidTokenCollection;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class BidTokenCollection extends Network {

            @NotNull
            public static final BidTokenCollection INSTANCE = new BidTokenCollection();

            private BidTokenCollection() {
                super("network_call_bid_token", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$GeoApi;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GeoApi extends Network {

            @NotNull
            public static final GeoApi INSTANCE = new GeoApi();

            private GeoApi() {
                super("network_call_geo_req", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$SdkInit;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SdkInit extends Network {

            @NotNull
            public static final SdkInit INSTANCE = new SdkInit();

            private SdkInit() {
                super("network_call_sdk_init_req", null);
            }
        }

        /* JADX INFO: compiled from: MetricsType.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network$TimeToFirstAd;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class TimeToFirstAd extends Network {

            @NotNull
            public static final TimeToFirstAd INSTANCE = new TimeToFirstAd();

            private TimeToFirstAd() {
                super("network_call_time_to_first_ad", null);
            }
        }

        public /* synthetic */ Network(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private Network(String str) {
            super(str, null);
        }
    }

    public /* synthetic */ MetricsType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getTypeCode() {
        return this.typeCode;
    }

    private MetricsType(String str) {
        this.typeCode = str;
    }
}
