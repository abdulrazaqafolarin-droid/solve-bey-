package com.qonversion.android.sdk.internal.redemption;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.view.q;
import com.qonversion.android.sdk.dto.redemption.RedemptionResult;
import com.qonversion.android.sdk.dto.redemption.ReissueResult;
import com.qonversion.android.sdk.internal.CallBackKt;
import com.qonversion.android.sdk.internal.ExtensionsKt;
import com.qonversion.android.sdk.internal.InternalConfig;
import com.qonversion.android.sdk.internal.api.Api;
import com.qonversion.android.sdk.internal.dto.redemption.RedeemResponse;
import com.qonversion.android.sdk.internal.dto.redemption.RedeemStatusResponse;
import com.qonversion.android.sdk.internal.dto.request.RedeemReissueRequest;
import com.qonversion.android.sdk.internal.dto.request.RedeemRequest;
import com.qonversion.android.sdk.internal.dto.request.RedeemStatusRequest;
import com.qonversion.android.sdk.internal.logger.Logger;
import com.qonversion.android.sdk.internal.storage.Cache;
import com.qonversion.android.sdk.listeners.QonversionRedemptionCallback;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: compiled from: RedemptionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J$\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010\u0016\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0016\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0002J.\u0010!\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010&\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0018\u0010(\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f0\u0019J \u0010+\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/qonversion/android/sdk/internal/redemption/RedemptionManager;", "", "api", "Lcom/qonversion/android/sdk/internal/api/Api;", "internalConfig", "Lcom/qonversion/android/sdk/internal/InternalConfig;", "logger", "Lcom/qonversion/android/sdk/internal/logger/Logger;", "cache", "Lcom/qonversion/android/sdk/internal/storage/Cache;", "refreshEntitlements", "Lkotlin/Function0;", "", "(Lcom/qonversion/android/sdk/internal/api/Api;Lcom/qonversion/android/sdk/internal/InternalConfig;Lcom/qonversion/android/sdk/internal/logger/Logger;Lcom/qonversion/android/sdk/internal/storage/Cache;Lkotlin/jvm/functions/Function0;)V", "handler", "Landroid/os/Handler;", "inFlightToken", "Ljava/util/concurrent/atomic/AtomicReference;", "", "deliver", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionRedemptionCallback;", "result", "Lcom/qonversion/android/sdk/dto/redemption/RedemptionResult;", "deliverReissue", "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/dto/redemption/ReissueResult;", "extractToken", "uri", "Landroid/net/Uri;", "handleRedemptionLink", "idempotencyKeyForToken", "token", "onRedeemResponse", "response", "Lretrofit2/Response;", "Lcom/qonversion/android/sdk/internal/dto/redemption/RedeemResponse;", "idempotencyKey", "postToMainThread", "runnable", "rejectWithoutGuard", "requestReissue", "email", "resolveConflict", "sha256", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedemptionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedemptionManager.kt\ncom/qonversion/android/sdk/internal/redemption/RedemptionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,352:1\n1#2:353\n*E\n"})
public final class RedemptionManager {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int HTTP_BAD_REQUEST = 400;

    @Deprecated
    public static final int HTTP_CONFLICT = 409;

    @Deprecated
    public static final int HTTP_GONE = 410;

    @Deprecated
    public static final int HTTP_NOT_FOUND = 404;

    @Deprecated
    public static final int HTTP_TOO_MANY_REQUESTS = 429;

    @Deprecated
    @NotNull
    public static final String IDEMPOTENCY_KEY_PREFIX = "com.qonversion.web2app.redeem.idempotency.";

    @Deprecated
    @NotNull
    public static final String REDEEM_HOST = "screens.qonversion.io";

    @Deprecated
    public static final int REDEEM_PATH_MIN_SEGMENTS = 3;

    @Deprecated
    @NotNull
    public static final String REDEEM_PATH_PREFIX = "r";

    @Deprecated
    @NotNull
    public static final String REDEEM_SCHEME_HTTPS = "https";

    @Deprecated
    public static final int REDEEM_TOKEN_SEGMENT_INDEX = 2;

    @NotNull
    private final Api api;

    @NotNull
    private final Cache cache;

    @NotNull
    private final Handler handler;

    @NotNull
    private final AtomicReference<String> inFlightToken;

    @NotNull
    private final InternalConfig internalConfig;

    @NotNull
    private final Logger logger;

    @NotNull
    private final Function0<Unit> refreshEntitlements;

    /* JADX INFO: compiled from: RedemptionManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/qonversion/android/sdk/internal/redemption/RedemptionManager$Companion;", "", "()V", "HTTP_BAD_REQUEST", "", "HTTP_CONFLICT", "HTTP_GONE", "HTTP_NOT_FOUND", "HTTP_TOO_MANY_REQUESTS", "IDEMPOTENCY_KEY_PREFIX", "", "REDEEM_HOST", "REDEEM_PATH_MIN_SEGMENTS", "REDEEM_PATH_PREFIX", "REDEEM_SCHEME_HTTPS", "REDEEM_TOKEN_SEGMENT_INDEX", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public RedemptionManager(@NotNull Api api, @NotNull InternalConfig internalConfig, @NotNull Logger logger, @NotNull Cache cache, @NotNull Function0<Unit> refreshEntitlements) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(internalConfig, "internalConfig");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(refreshEntitlements, "refreshEntitlements");
        this.api = api;
        this.internalConfig = internalConfig;
        this.logger = logger;
        this.cache = cache;
        this.refreshEntitlements = refreshEntitlements;
        this.handler = new Handler(Looper.getMainLooper());
        this.inFlightToken = new AtomicReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deliver(final QonversionRedemptionCallback callback, final RedemptionResult result) {
        this.inFlightToken.set(null);
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.deliver.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                callback.onResult(result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deliverReissue(final Function1<? super ReissueResult, Unit> callback, final ReissueResult result) {
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.deliverReissue.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                callback.invoke(result);
            }
        });
    }

    private final String extractToken(Uri uri) {
        List<String> pathSegments;
        if (!StringsKt.equals(uri.getScheme(), "https", true) || !StringsKt.equals(uri.getHost(), REDEEM_HOST, true) || (pathSegments = uri.getPathSegments()) == null || pathSegments.size() < 3 || !Intrinsics.areEqual(pathSegments.get(0), "r")) {
            return null;
        }
        String str = (String) CollectionsKt.getOrNull(pathSegments, 2);
        String string = str != null ? StringsKt.trim(str).toString() : null;
        if (string == null || StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }

    private final String idempotencyKeyForToken(String token) throws NoSuchAlgorithmException {
        String str = IDEMPOTENCY_KEY_PREFIX + sha256(token);
        String string = this.cache.getString(str, null);
        if (string != null) {
            String str2 = StringsKt.isBlank(string) ? null : string;
            if (str2 != null) {
                return str2;
            }
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        this.cache.putString(str, string2);
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRedeemResponse(Response<RedeemResponse> response, String token, String idempotencyKey, QonversionRedemptionCallback callback) {
        if (response.isSuccessful()) {
            try {
                this.refreshEntitlements.invoke();
            } catch (Throwable th) {
                this.logger.error("RedemptionManager: entitlements refresh after redeem threw: " + th);
            }
            deliver(callback, RedemptionResult.Success);
            return;
        }
        if (response.code() == 409) {
            resolveConflict(token, idempotencyKey, callback);
            return;
        }
        if (response.code() == 404) {
            deliver(callback, RedemptionResult.InvalidToken);
            return;
        }
        if (response.code() == 410) {
            deliver(callback, RedemptionResult.TokenExpired);
            return;
        }
        this.logger.error("RedemptionManager: redeem reachable but non-success " + response.code() + " — treating as Retryable.");
        deliver(callback, RedemptionResult.Retryable);
    }

    private final void postToMainThread(final Function0<Unit> runnable) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.invoke();
        } else {
            this.handler.post(new Runnable() { // from class: com.qonversion.android.sdk.internal.redemption.a
                @Override // java.lang.Runnable
                public final void run() {
                    RedemptionManager.postToMainThread$lambda$4(runnable);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postToMainThread$lambda$4(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    private final void rejectWithoutGuard(final QonversionRedemptionCallback callback, final RedemptionResult result) {
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.rejectWithoutGuard.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                callback.onResult(result);
            }
        });
    }

    private final void resolveConflict(String token, String idempotencyKey, final QonversionRedemptionCallback callback) {
        ExtensionsKt.enqueue(this.api.redeemStatus(new RedeemStatusRequest(token), idempotencyKey), new Function1<CallBackKt<RedeemStatusResponse>, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.resolveConflict.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CallBackKt<RedeemStatusResponse> callBackKt) {
                invoke2(callBackKt);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CallBackKt<RedeemStatusResponse> enqueue) {
                Intrinsics.checkNotNullParameter(enqueue, "$this$enqueue");
                final RedemptionManager redemptionManager = RedemptionManager.this;
                final QonversionRedemptionCallback qonversionRedemptionCallback = callback;
                enqueue.setOnResponse(new Function1<Response<RedeemStatusResponse>, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.resolveConflict.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response<RedeemStatusResponse> response) {
                        invoke2(response);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Response<RedeemStatusResponse> response) {
                        RedemptionResult redemptionResult;
                        Intrinsics.checkNotNullParameter(response, "response");
                        RedeemStatusResponse redeemStatusResponse = (RedeemStatusResponse) response.body();
                        if (response.isSuccessful()) {
                            redemptionResult = ((redeemStatusResponse == null || !redeemStatusResponse.getConsumed()) && redeemStatusResponse != null && redeemStatusResponse.getExpired()) ? RedemptionResult.TokenExpired : RedemptionResult.AlreadyConsumed;
                        } else {
                            redemptionResult = RedemptionResult.AlreadyConsumed;
                        }
                        redemptionManager.deliver(qonversionRedemptionCallback, redemptionResult);
                    }
                });
                final RedemptionManager redemptionManager2 = RedemptionManager.this;
                final QonversionRedemptionCallback qonversionRedemptionCallback2 = callback;
                enqueue.setOnFailure(new Function1<Throwable, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.resolveConflict.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Throwable t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        redemptionManager2.logger.error("RedemptionManager: redeem/status failure: " + t);
                        redemptionManager2.deliver(qonversionRedemptionCallback2, RedemptionResult.AlreadyConsumed);
                    }
                });
            }
        });
    }

    private final String sha256(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.sha256.1
            @NotNull
            public final CharSequence invoke(byte b) {
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }
        }, 30, (Object) null);
    }

    public final void handleRedemptionLink(@NotNull Uri uri, @NotNull final QonversionRedemptionCallback callback) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strExtractToken = extractToken(uri);
        if (strExtractToken == null) {
            this.logger.error("RedemptionManager: malformed or untrusted redemption Uri (scheme=" + uri.getScheme() + ", host=" + uri.getHost() + ") — no valid token segment found.");
            rejectWithoutGuard(callback, RedemptionResult.InvalidToken);
            return;
        }
        String uid = this.internalConfig.getUid();
        String str = !StringsKt.isBlank(uid) ? uid : null;
        if (str == null) {
            this.logger.error("RedemptionManager: no app_uid available yet — skipping redeem (retryable).");
            rejectWithoutGuard(callback, RedemptionResult.Retryable);
        } else if (!q.a(this.inFlightToken, (Object) null, strExtractToken)) {
            this.logger.error("RedemptionManager: redemption already in flight — rejecting duplicate link as retryable.");
            rejectWithoutGuard(callback, RedemptionResult.Retryable);
        } else {
            RedeemRequest redeemRequest = new RedeemRequest(strExtractToken, str, null, 4, null);
            final String strIdempotencyKeyForToken = idempotencyKeyForToken(strExtractToken);
            ExtensionsKt.enqueue(this.api.redeem(redeemRequest, strIdempotencyKeyForToken), new Function1<CallBackKt<RedeemResponse>, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.handleRedemptionLink.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CallBackKt<RedeemResponse> callBackKt) {
                    invoke2(callBackKt);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull CallBackKt<RedeemResponse> enqueue) {
                    Intrinsics.checkNotNullParameter(enqueue, "$this$enqueue");
                    final RedemptionManager redemptionManager = RedemptionManager.this;
                    final String str2 = strExtractToken;
                    final String str3 = strIdempotencyKeyForToken;
                    final QonversionRedemptionCallback qonversionRedemptionCallback = callback;
                    enqueue.setOnResponse(new Function1<Response<RedeemResponse>, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.handleRedemptionLink.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Response<RedeemResponse> response) {
                            invoke2(response);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull Response<RedeemResponse> response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            redemptionManager.onRedeemResponse(response, str2, str3, qonversionRedemptionCallback);
                        }
                    });
                    final RedemptionManager redemptionManager2 = RedemptionManager.this;
                    final QonversionRedemptionCallback qonversionRedemptionCallback2 = callback;
                    enqueue.setOnFailure(new Function1<Throwable, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.handleRedemptionLink.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull Throwable t) {
                            Intrinsics.checkNotNullParameter(t, "t");
                            redemptionManager2.logger.error("RedemptionManager: redeem network failure: " + t);
                            redemptionManager2.deliver(qonversionRedemptionCallback2, RedemptionResult.NetworkError);
                        }
                    });
                }
            });
        }
    }

    public final void requestReissue(@NotNull String email, @NotNull final Function1<? super ReissueResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = StringsKt.trim(email).toString();
        if (string.length() == 0) {
            this.logger.error("RedemptionManager: reissue called with a blank email — rejecting without network call.");
            deliverReissue(callback, ReissueResult.InvalidEmail);
            return;
        }
        Api api = this.api;
        RedeemReissueRequest redeemReissueRequest = new RedeemReissueRequest(string);
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        ExtensionsKt.enqueue(api.redeemReissue(redeemReissueRequest, string2), new Function1<CallBackKt<Void>, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.requestReissue.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CallBackKt<Void> callBackKt) {
                invoke2(callBackKt);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CallBackKt<Void> enqueue) {
                Intrinsics.checkNotNullParameter(enqueue, "$this$enqueue");
                final RedemptionManager redemptionManager = RedemptionManager.this;
                final Function1<ReissueResult, Unit> function1 = callback;
                enqueue.setOnResponse(new Function1<Response<Void>, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.requestReissue.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response<Void> response) {
                        invoke2(response);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Response<Void> response) {
                        ReissueResult reissueResult;
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (response.isSuccessful()) {
                            reissueResult = ReissueResult.Sent;
                        } else if (response.code() == 429) {
                            reissueResult = ReissueResult.RateLimited;
                        } else {
                            reissueResult = response.code() == 400 ? ReissueResult.InvalidEmail : ReissueResult.ServerError;
                        }
                        redemptionManager.deliverReissue(function1, reissueResult);
                    }
                });
                final RedemptionManager redemptionManager2 = RedemptionManager.this;
                final Function1<ReissueResult, Unit> function2 = callback;
                enqueue.setOnFailure(new Function1<Throwable, Unit>() { // from class: com.qonversion.android.sdk.internal.redemption.RedemptionManager.requestReissue.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Throwable t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        redemptionManager2.logger.error("RedemptionManager: reissue network failure: " + t);
                        redemptionManager2.deliverReissue(function2, ReissueResult.ServerError);
                    }
                });
            }
        });
    }
}
