package com.qonversion.android.sdk.dto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QonversionError.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006 "}, d2 = {"Lcom/qonversion/android/sdk/dto/QonversionErrorCode;", "", "specification", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSpecification", "()Ljava/lang/String;", "Unknown", "PlayStoreError", "BillingUnavailable", "PurchasePending", "PurchaseUnspecified", "PurchaseInvalid", "PurchaseCanceled", "ProductNotOwned", "ProductAlreadyOwned", "FeatureNotSupported", "StoreProductNotAvailable", "NetworkConnectionFailed", "ResponseParsingFailed", "BackendError", "ProductNotFound", "OfferingsNotFound", "LaunchError", "InvalidCredentials", "InvalidClientUid", "UnknownClientPlatform", "FraudPurchase", "ProjectConfigError", "InvalidStoreCredentials", "RemoteConfigurationNotAvailable", "ApiRateLimitExceeded", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QonversionErrorCode {
    Unknown("Unknown error"),
    PlayStoreError("There was an issue with the Play Store service"),
    BillingUnavailable("The Billing service is unavailable on the device"),
    PurchasePending("Purchase is pending"),
    PurchaseUnspecified("Unspecified state of the purchase"),
    PurchaseInvalid("Failure of purchase"),
    PurchaseCanceled("User pressed back or canceled a dialog for purchase"),
    ProductNotOwned("Failed to consume purchase since item is not owned"),
    ProductAlreadyOwned("Failed to purchase since item is already owned"),
    FeatureNotSupported("The requested feature is not supported"),
    StoreProductNotAvailable("Requested product is not available for purchase or its product id was not found"),
    NetworkConnectionFailed("There was a network issue. Please make sure that the Internet connection is available on the device"),
    ResponseParsingFailed("A problem occurred while serializing or deserializing data"),
    BackendError("There was a backend error"),
    ProductNotFound("Failed to purchase since the Qonversion product was not found"),
    OfferingsNotFound("No offerings found"),
    LaunchError("There was an error while launching Qonversion SDK"),
    InvalidCredentials("Access token is invalid or not set"),
    InvalidClientUid("Client Uid is invalid or not set"),
    UnknownClientPlatform("The current platform is not supported"),
    FraudPurchase("Fraud purchase was detected"),
    ProjectConfigError("The project is not configured or configured incorrectly in the Qonversion Dashboard"),
    InvalidStoreCredentials("This account does not have access to the requested application"),
    RemoteConfigurationNotAvailable("Remote configuration is not available for the current user or for the provided context key"),
    ApiRateLimitExceeded("API requests rate limit exceeded");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String specification;

    QonversionErrorCode(String str) {
        this.specification = str;
    }

    @NotNull
    public static EnumEntries<QonversionErrorCode> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getSpecification() {
        return this.specification;
    }
}
