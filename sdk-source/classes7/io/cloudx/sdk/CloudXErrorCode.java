package io.cloudx.sdk;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.internal.CXConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXErrorCode.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/CloudXErrorCode;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "getCode", "()I", MediationMetaData.KEY_NAME, "", "getName", "()Ljava/lang/String;", "description", "getDescription", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXErrorCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @NotNull
    static CloudXErrorCode getADAPTER_AD_EXPIRED() {
        return INSTANCE.getADAPTER_AD_EXPIRED();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_AD_FREQUENCY_CAPPED() {
        return INSTANCE.getADAPTER_AD_FREQUENCY_CAPPED();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_AD_NOT_READY() {
        return INSTANCE.getADAPTER_AD_NOT_READY();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_BAD_REQUEST() {
        return INSTANCE.getADAPTER_BAD_REQUEST();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_BID_TOKEN_NOT_SUPPORTED() {
        return INSTANCE.getADAPTER_BID_TOKEN_NOT_SUPPORTED();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_BID_TOKEN_TIMEOUT() {
        return INSTANCE.getADAPTER_BID_TOKEN_TIMEOUT();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_DISPLAY_FAILED() {
        return INSTANCE.getADAPTER_DISPLAY_FAILED();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_INITIALIZATION_ERROR() {
        return INSTANCE.getADAPTER_INITIALIZATION_ERROR();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_INITIALIZATION_TIMEOUT() {
        return INSTANCE.getADAPTER_INITIALIZATION_TIMEOUT();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_INTERNAL_ERROR() {
        return INSTANCE.getADAPTER_INTERNAL_ERROR();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_INVALID_CONFIGURATION() {
        return INSTANCE.getADAPTER_INVALID_CONFIGURATION();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_INVALID_LOAD_STATE() {
        return INSTANCE.getADAPTER_INVALID_LOAD_STATE();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_INVALID_SERVER_EXTRAS() {
        return INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_LOAD_TIMEOUT() {
        return INSTANCE.getADAPTER_LOAD_TIMEOUT();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_MISSING_ACTIVITY() {
        return INSTANCE.getADAPTER_MISSING_ACTIVITY();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_MISSING_NATIVE_AD_ASSETS() {
        return INSTANCE.getADAPTER_MISSING_NATIVE_AD_ASSETS();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_NOT_INITIALIZED() {
        return INSTANCE.getADAPTER_NOT_INITIALIZED();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_NO_CONNECTION() {
        return INSTANCE.getADAPTER_NO_CONNECTION();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_NO_FILL() {
        return INSTANCE.getADAPTER_NO_FILL();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_REWARD_ERROR() {
        return INSTANCE.getADAPTER_REWARD_ERROR();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_SERVER_ERROR() {
        return INSTANCE.getADAPTER_SERVER_ERROR();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_TIMEOUT() {
        return INSTANCE.getADAPTER_TIMEOUT();
    }

    @NotNull
    static CloudXErrorCode getADAPTER_WEBVIEW_ERROR() {
        return INSTANCE.getADAPTER_WEBVIEW_ERROR();
    }

    @NotNull
    static CloudXErrorCode getADS_DISABLED() {
        return INSTANCE.getADS_DISABLED();
    }

    @NotNull
    static CloudXErrorCode getAD_ALREADY_SHOWING() {
        return INSTANCE.getAD_ALREADY_SHOWING();
    }

    @NotNull
    static CloudXErrorCode getAD_NOT_READY() {
        return INSTANCE.getAD_NOT_READY();
    }

    @NotNull
    static CloudXErrorCode getDONT_KEEP_ACTIVITIES_ENABLED() {
        return INSTANCE.getDONT_KEEP_ACTIVITIES_ENABLED();
    }

    @NotNull
    static CloudXErrorCode getINTERNAL_ERROR() {
        return INSTANCE.getINTERNAL_ERROR();
    }

    @NotNull
    static CloudXErrorCode getINVALID_AD_UNIT() {
        return INSTANCE.getINVALID_AD_UNIT();
    }

    @NotNull
    static CloudXErrorCode getINVALID_APP_KEY() {
        return INSTANCE.getINVALID_APP_KEY();
    }

    @NotNull
    static CloudXErrorCode getLOAD_NOT_ALLOWED_WHILE_SHOWING() {
        return INSTANCE.getLOAD_NOT_ALLOWED_WHILE_SHOWING();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_CLIENT_ERROR() {
        return INSTANCE.getNETWORK_CLIENT_ERROR();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_ERROR() {
        return INSTANCE.getNETWORK_ERROR();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_INVALID_RESPONSE() {
        return INSTANCE.getNETWORK_INVALID_RESPONSE();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_NO_CONNECTION() {
        return INSTANCE.getNETWORK_NO_CONNECTION();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_SERVER_ERROR() {
        return INSTANCE.getNETWORK_SERVER_ERROR();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_TIMEOUT() {
        return INSTANCE.getNETWORK_TIMEOUT();
    }

    @NotNull
    static CloudXErrorCode getNETWORK_TOO_MANY_REQUESTS() {
        return INSTANCE.getNETWORK_TOO_MANY_REQUESTS();
    }

    @NotNull
    static CloudXErrorCode getNOT_INITIALIZED() {
        return INSTANCE.getNOT_INITIALIZED();
    }

    @NotNull
    static CloudXErrorCode getNO_ADAPTERS_FOUND() {
        return INSTANCE.getNO_ADAPTERS_FOUND();
    }

    @NotNull
    static CloudXErrorCode getNO_FILL() {
        return INSTANCE.getNO_FILL();
    }

    @NotNull
    static CloudXErrorCode getNO_NETWORKS_CONFIGURED() {
        return INSTANCE.getNO_NETWORKS_CONFIGURED();
    }

    @NotNull
    static CloudXErrorCode getSDK_DISABLED() {
        return INSTANCE.getSDK_DISABLED();
    }

    int getCode();

    @NotNull
    String getDescription();

    @NotNull
    String getName();

    /* JADX INFO: compiled from: CloudXErrorCode.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b¯\u0001*\u0001\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0012\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0016\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\u0010R \u0010\u001a\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0018\u0010\u0010R \u0010\u001e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u000e\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001c\u0010\u0010R \u0010\"\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u000e\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\u0010R \u0010&\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u000e\u0012\u0004\b%\u0010\u0003\u001a\u0004\b$\u0010\u0010R \u0010*\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010\u000e\u0012\u0004\b)\u0010\u0003\u001a\u0004\b(\u0010\u0010R \u0010.\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\u000e\u0012\u0004\b-\u0010\u0003\u001a\u0004\b,\u0010\u0010R \u00102\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010\u000e\u0012\u0004\b1\u0010\u0003\u001a\u0004\b0\u0010\u0010R \u00106\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010\u000e\u0012\u0004\b5\u0010\u0003\u001a\u0004\b4\u0010\u0010R \u0010:\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010\u000e\u0012\u0004\b9\u0010\u0003\u001a\u0004\b8\u0010\u0010R \u0010>\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010\u000e\u0012\u0004\b=\u0010\u0003\u001a\u0004\b<\u0010\u0010R \u0010B\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010\u000e\u0012\u0004\bA\u0010\u0003\u001a\u0004\b@\u0010\u0010R \u0010F\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010\u000e\u0012\u0004\bE\u0010\u0003\u001a\u0004\bD\u0010\u0010R \u0010J\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010\u000e\u0012\u0004\bI\u0010\u0003\u001a\u0004\bH\u0010\u0010R \u0010N\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010\u000e\u0012\u0004\bM\u0010\u0003\u001a\u0004\bL\u0010\u0010R \u0010R\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010\u000e\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bP\u0010\u0010R \u0010V\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bS\u0010\u000e\u0012\u0004\bU\u0010\u0003\u001a\u0004\bT\u0010\u0010R \u0010Z\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bW\u0010\u000e\u0012\u0004\bY\u0010\u0003\u001a\u0004\bX\u0010\u0010R \u0010^\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b[\u0010\u000e\u0012\u0004\b]\u0010\u0003\u001a\u0004\b\\\u0010\u0010R \u0010b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b_\u0010\u000e\u0012\u0004\ba\u0010\u0003\u001a\u0004\b`\u0010\u0010R \u0010f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bc\u0010\u000e\u0012\u0004\be\u0010\u0003\u001a\u0004\bd\u0010\u0010R \u0010j\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bg\u0010\u000e\u0012\u0004\bi\u0010\u0003\u001a\u0004\bh\u0010\u0010R \u0010n\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bk\u0010\u000e\u0012\u0004\bm\u0010\u0003\u001a\u0004\bl\u0010\u0010R \u0010r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bo\u0010\u000e\u0012\u0004\bq\u0010\u0003\u001a\u0004\bp\u0010\u0010R \u0010v\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bs\u0010\u000e\u0012\u0004\bu\u0010\u0003\u001a\u0004\bt\u0010\u0010R \u0010z\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bw\u0010\u000e\u0012\u0004\by\u0010\u0003\u001a\u0004\bx\u0010\u0010R \u0010~\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b{\u0010\u000e\u0012\u0004\b}\u0010\u0003\u001a\u0004\b|\u0010\u0010R#\u0010\u0082\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u007f\u0010\u000e\u0012\u0005\b\u0081\u0001\u0010\u0003\u001a\u0005\b\u0080\u0001\u0010\u0010R$\u0010\u0086\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010\u000e\u0012\u0005\b\u0085\u0001\u0010\u0003\u001a\u0005\b\u0084\u0001\u0010\u0010R$\u0010\u008a\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010\u000e\u0012\u0005\b\u0089\u0001\u0010\u0003\u001a\u0005\b\u0088\u0001\u0010\u0010R$\u0010\u008e\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010\u000e\u0012\u0005\b\u008d\u0001\u0010\u0003\u001a\u0005\b\u008c\u0001\u0010\u0010R$\u0010\u0092\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010\u000e\u0012\u0005\b\u0091\u0001\u0010\u0003\u001a\u0005\b\u0090\u0001\u0010\u0010R$\u0010\u0096\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010\u000e\u0012\u0005\b\u0095\u0001\u0010\u0003\u001a\u0005\b\u0094\u0001\u0010\u0010R$\u0010\u009a\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010\u000e\u0012\u0005\b\u0099\u0001\u0010\u0003\u001a\u0005\b\u0098\u0001\u0010\u0010R$\u0010\u009e\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010\u000e\u0012\u0005\b\u009d\u0001\u0010\u0003\u001a\u0005\b\u009c\u0001\u0010\u0010R$\u0010¢\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010\u000e\u0012\u0005\b¡\u0001\u0010\u0003\u001a\u0005\b \u0001\u0010\u0010R$\u0010¦\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b£\u0001\u0010\u000e\u0012\u0005\b¥\u0001\u0010\u0003\u001a\u0005\b¤\u0001\u0010\u0010R$\u0010ª\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b§\u0001\u0010\u000e\u0012\u0005\b©\u0001\u0010\u0003\u001a\u0005\b¨\u0001\u0010\u0010R$\u0010®\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b«\u0001\u0010\u000e\u0012\u0005\b\u00ad\u0001\u0010\u0003\u001a\u0005\b¬\u0001\u0010\u0010R$\u0010²\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b¯\u0001\u0010\u000e\u0012\u0005\b±\u0001\u0010\u0003\u001a\u0005\b°\u0001\u0010\u0010R$\u0010¶\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b³\u0001\u0010\u000e\u0012\u0005\bµ\u0001\u0010\u0003\u001a\u0005\b´\u0001\u0010\u0010R$\u0010º\u0001\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b·\u0001\u0010\u000e\u0012\u0005\b¹\u0001\u0010\u0003\u001a\u0005\b¸\u0001\u0010\u0010¨\u0006»\u0001"}, d2 = {"Lio/cloudx/sdk/CloudXErrorCode$Companion;", "", "<init>", "()V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", MediationMetaData.KEY_NAME, "description", "io/cloudx/sdk/CloudXErrorCode$Companion$of$1", "a", "(ILjava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/CloudXErrorCode$Companion$of$1;", "Lio/cloudx/sdk/CloudXErrorCode;", "b", "Lio/cloudx/sdk/CloudXErrorCode;", "getINTERNAL_ERROR", "()Lio/cloudx/sdk/CloudXErrorCode;", "getINTERNAL_ERROR$annotations", "INTERNAL_ERROR", "c", "getNETWORK_ERROR", "getNETWORK_ERROR$annotations", "NETWORK_ERROR", "d", "getNETWORK_TIMEOUT", "getNETWORK_TIMEOUT$annotations", "NETWORK_TIMEOUT", "e", "getNETWORK_SERVER_ERROR", "getNETWORK_SERVER_ERROR$annotations", "NETWORK_SERVER_ERROR", "f", "getNETWORK_CLIENT_ERROR", "getNETWORK_CLIENT_ERROR$annotations", "NETWORK_CLIENT_ERROR", "g", "getNETWORK_TOO_MANY_REQUESTS", "getNETWORK_TOO_MANY_REQUESTS$annotations", "NETWORK_TOO_MANY_REQUESTS", "h", "getNETWORK_INVALID_RESPONSE", "getNETWORK_INVALID_RESPONSE$annotations", "NETWORK_INVALID_RESPONSE", "i", "getNETWORK_NO_CONNECTION", "getNETWORK_NO_CONNECTION$annotations", "NETWORK_NO_CONNECTION", "j", "getNOT_INITIALIZED", "getNOT_INITIALIZED$annotations", "NOT_INITIALIZED", "k", "getNO_ADAPTERS_FOUND", "getNO_ADAPTERS_FOUND$annotations", "NO_ADAPTERS_FOUND", "l", "getNO_NETWORKS_CONFIGURED", "getNO_NETWORKS_CONFIGURED$annotations", "NO_NETWORKS_CONFIGURED", "m", "getINVALID_APP_KEY", "getINVALID_APP_KEY$annotations", "INVALID_APP_KEY", "n", "getSDK_DISABLED", "getSDK_DISABLED$annotations", CXConstantsKt.STATUS_SDK_DISABLED, "o", "getINVALID_AD_UNIT", "getINVALID_AD_UNIT$annotations", "INVALID_AD_UNIT", "p", "getADS_DISABLED", "getADS_DISABLED$annotations", CXConstantsKt.STATUS_ADS_DISABLED, "q", "getNO_FILL", "getNO_FILL$annotations", "NO_FILL", "r", "getLOAD_NOT_ALLOWED_WHILE_SHOWING", "getLOAD_NOT_ALLOWED_WHILE_SHOWING$annotations", "LOAD_NOT_ALLOWED_WHILE_SHOWING", "s", "getAD_NOT_READY", "getAD_NOT_READY$annotations", "AD_NOT_READY", "t", "getAD_ALREADY_SHOWING", "getAD_ALREADY_SHOWING$annotations", "AD_ALREADY_SHOWING", "u", "getDONT_KEEP_ACTIVITIES_ENABLED", "getDONT_KEEP_ACTIVITIES_ENABLED$annotations", "DONT_KEEP_ACTIVITIES_ENABLED", "v", "getADAPTER_INTERNAL_ERROR", "getADAPTER_INTERNAL_ERROR$annotations", "ADAPTER_INTERNAL_ERROR", "w", "getADAPTER_NO_FILL", "getADAPTER_NO_FILL$annotations", "ADAPTER_NO_FILL", "x", "getADAPTER_INVALID_LOAD_STATE", "getADAPTER_INVALID_LOAD_STATE$annotations", "ADAPTER_INVALID_LOAD_STATE", "y", "getADAPTER_INVALID_CONFIGURATION", "getADAPTER_INVALID_CONFIGURATION$annotations", "ADAPTER_INVALID_CONFIGURATION", "z", "getADAPTER_INVALID_SERVER_EXTRAS", "getADAPTER_INVALID_SERVER_EXTRAS$annotations", "ADAPTER_INVALID_SERVER_EXTRAS", "A", "getADAPTER_BAD_REQUEST", "getADAPTER_BAD_REQUEST$annotations", "ADAPTER_BAD_REQUEST", "B", "getADAPTER_NOT_INITIALIZED", "getADAPTER_NOT_INITIALIZED$annotations", "ADAPTER_NOT_INITIALIZED", "C", "getADAPTER_INITIALIZATION_ERROR", "getADAPTER_INITIALIZATION_ERROR$annotations", "ADAPTER_INITIALIZATION_ERROR", "D", "getADAPTER_AD_NOT_READY", "getADAPTER_AD_NOT_READY$annotations", "ADAPTER_AD_NOT_READY", "E", "getADAPTER_LOAD_TIMEOUT", "getADAPTER_LOAD_TIMEOUT$annotations", "ADAPTER_LOAD_TIMEOUT", "F", "getADAPTER_TIMEOUT", "getADAPTER_TIMEOUT$annotations", "ADAPTER_TIMEOUT", "G", "getADAPTER_NO_CONNECTION", "getADAPTER_NO_CONNECTION$annotations", "ADAPTER_NO_CONNECTION", "H", "getADAPTER_SERVER_ERROR", "getADAPTER_SERVER_ERROR$annotations", "ADAPTER_SERVER_ERROR", "I", "getADAPTER_BID_TOKEN_TIMEOUT", "getADAPTER_BID_TOKEN_TIMEOUT$annotations", "ADAPTER_BID_TOKEN_TIMEOUT", "J", "getADAPTER_BID_TOKEN_NOT_SUPPORTED", "getADAPTER_BID_TOKEN_NOT_SUPPORTED$annotations", "ADAPTER_BID_TOKEN_NOT_SUPPORTED", "K", "getADAPTER_WEBVIEW_ERROR", "getADAPTER_WEBVIEW_ERROR$annotations", "ADAPTER_WEBVIEW_ERROR", "L", "getADAPTER_AD_EXPIRED", "getADAPTER_AD_EXPIRED$annotations", "ADAPTER_AD_EXPIRED", "M", "getADAPTER_AD_FREQUENCY_CAPPED", "getADAPTER_AD_FREQUENCY_CAPPED$annotations", "ADAPTER_AD_FREQUENCY_CAPPED", "N", "getADAPTER_REWARD_ERROR", "getADAPTER_REWARD_ERROR$annotations", "ADAPTER_REWARD_ERROR", "O", "getADAPTER_MISSING_NATIVE_AD_ASSETS", "getADAPTER_MISSING_NATIVE_AD_ASSETS$annotations", "ADAPTER_MISSING_NATIVE_AD_ASSETS", "P", "getADAPTER_MISSING_ACTIVITY", "getADAPTER_MISSING_ACTIVITY$annotations", "ADAPTER_MISSING_ACTIVITY", "Q", "getADAPTER_DISPLAY_FAILED", "getADAPTER_DISPLAY_FAILED$annotations", "ADAPTER_DISPLAY_FAILED", "R", "getADAPTER_INITIALIZATION_TIMEOUT", "getADAPTER_INITIALIZATION_TIMEOUT$annotations", "ADAPTER_INITIALIZATION_TIMEOUT", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_BAD_REQUEST;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_NOT_INITIALIZED;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_INITIALIZATION_ERROR;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_AD_NOT_READY;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_LOAD_TIMEOUT;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_TIMEOUT;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_NO_CONNECTION;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_SERVER_ERROR;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_BID_TOKEN_TIMEOUT;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_BID_TOKEN_NOT_SUPPORTED;

        /* JADX INFO: renamed from: K, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_WEBVIEW_ERROR;

        /* JADX INFO: renamed from: L, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_AD_EXPIRED;

        /* JADX INFO: renamed from: M, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_AD_FREQUENCY_CAPPED;

        /* JADX INFO: renamed from: N, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_REWARD_ERROR;

        /* JADX INFO: renamed from: O, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_MISSING_NATIVE_AD_ASSETS;

        /* JADX INFO: renamed from: P, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_MISSING_ACTIVITY;

        /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_DISPLAY_FAILED;

        /* JADX INFO: renamed from: R, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_INITIALIZATION_TIMEOUT;
        public static final /* synthetic */ Companion a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode INTERNAL_ERROR;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_ERROR;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_TIMEOUT;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_SERVER_ERROR;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_CLIENT_ERROR;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_TOO_MANY_REQUESTS;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_INVALID_RESPONSE;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NETWORK_NO_CONNECTION;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NOT_INITIALIZED;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NO_ADAPTERS_FOUND;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NO_NETWORKS_CONFIGURED;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode INVALID_APP_KEY;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode SDK_DISABLED;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode INVALID_AD_UNIT;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADS_DISABLED;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode NO_FILL;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode LOAD_NOT_ALLOWED_WHILE_SHOWING;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode AD_NOT_READY;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode AD_ALREADY_SHOWING;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode DONT_KEEP_ACTIVITIES_ENABLED;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_INTERNAL_ERROR;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_NO_FILL;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_INVALID_LOAD_STATE;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_INVALID_CONFIGURATION;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @NotNull
        public static final CloudXErrorCode ADAPTER_INVALID_SERVER_EXTRAS;

        static {
            Companion companion = new Companion();
            a = companion;
            INTERNAL_ERROR = companion.a(0, "INTERNAL_ERROR", "Internal error.");
            NETWORK_ERROR = companion.a(100, "NETWORK_ERROR", "Network error.");
            NETWORK_TIMEOUT = companion.a(101, "NETWORK_TIMEOUT", "Network request timed out.");
            NETWORK_SERVER_ERROR = companion.a(102, "NETWORK_SERVER_ERROR", "Server error (5xx).");
            NETWORK_CLIENT_ERROR = companion.a(103, "NETWORK_CLIENT_ERROR", "Client error (4xx).");
            NETWORK_TOO_MANY_REQUESTS = companion.a(104, "NETWORK_TOO_MANY_REQUESTS", "Rate limited (429).");
            NETWORK_INVALID_RESPONSE = companion.a(105, "NETWORK_INVALID_RESPONSE", "Invalid or unparseable server response.");
            NETWORK_NO_CONNECTION = companion.a(106, "NETWORK_NO_CONNECTION", "No network connectivity.");
            NOT_INITIALIZED = companion.a(200, "NOT_INITIALIZED", "SDK not initialized.");
            NO_ADAPTERS_FOUND = companion.a(201, "NO_ADAPTERS_FOUND", "No ad adapters found. Add at least one adapter to show ads.");
            NO_NETWORKS_CONFIGURED = companion.a(Sdk.SDKError.Reason.AD_CONSUMED_VALUE, "NO_NETWORKS_CONFIGURED", "No ad networks configured for this app.");
            INVALID_APP_KEY = companion.a(Sdk.SDKError.Reason.AD_IS_LOADING_VALUE, "INVALID_APP_KEY", "Invalid app key.");
            SDK_DISABLED = companion.a(Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE, CXConstantsKt.STATUS_SDK_DISABLED, "SDK is disabled by server configuration.");
            INVALID_AD_UNIT = companion.a(300, "INVALID_AD_UNIT", "Ad unit not found. Check ad unit ID.");
            ADS_DISABLED = companion.a(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, CXConstantsKt.STATUS_ADS_DISABLED, "Ads disabled for this ad unit.");
            NO_FILL = companion.a(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, "NO_FILL", "No ad available.");
            LOAD_NOT_ALLOWED_WHILE_SHOWING = companion.a(303, "LOAD_NOT_ALLOWED_WHILE_SHOWING", "Cannot load ad while another ad is currently being displayed.");
            AD_NOT_READY = companion.a(400, "AD_NOT_READY", "Ad not ready.");
            AD_ALREADY_SHOWING = companion.a(401, "AD_ALREADY_SHOWING", "Ad already showing.");
            DONT_KEEP_ACTIVITIES_ENABLED = companion.a(402, "DONT_KEEP_ACTIVITIES_ENABLED", "'Don't keep activities' is enabled.");
            ADAPTER_INTERNAL_ERROR = companion.a(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, "ADAPTER_INTERNAL_ERROR", "Internal error.");
            ADAPTER_NO_FILL = companion.a(Sdk.SDKError.Reason.NATIVE_VIDEO_PLAYBACK_ERROR_VALUE, "ADAPTER_NO_FILL", "No fill.");
            ADAPTER_INVALID_LOAD_STATE = companion.a(602, "ADAPTER_INVALID_LOAD_STATE", "Invalid load state.");
            ADAPTER_INVALID_CONFIGURATION = companion.a(603, "ADAPTER_INVALID_CONFIGURATION", "Invalid configuration.");
            ADAPTER_INVALID_SERVER_EXTRAS = companion.a(604, "ADAPTER_INVALID_SERVER_EXTRAS", "Invalid server parameters for adapter.");
            ADAPTER_BAD_REQUEST = companion.a(605, "ADAPTER_BAD_REQUEST", "Bad request.");
            ADAPTER_NOT_INITIALIZED = companion.a(606, "ADAPTER_NOT_INITIALIZED", "Not initialized.");
            ADAPTER_INITIALIZATION_ERROR = companion.a(607, "ADAPTER_INITIALIZATION_ERROR", "Ad network SDK failed to initialize.");
            ADAPTER_AD_NOT_READY = companion.a(608, "ADAPTER_AD_NOT_READY", "Ad not ready.");
            ADAPTER_LOAD_TIMEOUT = companion.a(609, "ADAPTER_LOAD_TIMEOUT", "Adapter load timed out.");
            ADAPTER_TIMEOUT = companion.a(610, "ADAPTER_TIMEOUT", "Request timed out.");
            ADAPTER_NO_CONNECTION = companion.a(611, "ADAPTER_NO_CONNECTION", "No connection.");
            ADAPTER_SERVER_ERROR = companion.a(612, "ADAPTER_SERVER_ERROR", "Server error.");
            ADAPTER_BID_TOKEN_TIMEOUT = companion.a(613, "ADAPTER_BID_TOKEN_TIMEOUT", "Bid token collection timed out.");
            ADAPTER_BID_TOKEN_NOT_SUPPORTED = companion.a(614, "ADAPTER_BID_TOKEN_NOT_SUPPORTED", "Bid token collection not supported.");
            ADAPTER_WEBVIEW_ERROR = companion.a(615, "ADAPTER_WEBVIEW_ERROR", "WebView error.");
            ADAPTER_AD_EXPIRED = companion.a(616, "ADAPTER_AD_EXPIRED", "Ad expired.");
            ADAPTER_AD_FREQUENCY_CAPPED = companion.a(617, "ADAPTER_AD_FREQUENCY_CAPPED", "Ad frequency capped.");
            ADAPTER_REWARD_ERROR = companion.a(618, "ADAPTER_REWARD_ERROR", "Reward error.");
            ADAPTER_MISSING_NATIVE_AD_ASSETS = companion.a(619, "ADAPTER_MISSING_NATIVE_AD_ASSETS", "Missing native ad assets.");
            ADAPTER_MISSING_ACTIVITY = companion.a(620, "ADAPTER_MISSING_ACTIVITY", "Missing activity.");
            ADAPTER_DISPLAY_FAILED = companion.a(621, "ADAPTER_DISPLAY_FAILED", "Ad display failed.");
            ADAPTER_INITIALIZATION_TIMEOUT = companion.a(622, "ADAPTER_INITIALIZATION_TIMEOUT", "Ad network SDK initialization timed out.");
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.sdk.CloudXErrorCode$Companion$of$1] */
        public final CloudXErrorCode$Companion$of$1 a(final int code, final String name, final String description) {
            return new CloudXErrorCode(code, name, description) { // from class: io.cloudx.sdk.CloudXErrorCode$Companion$of$1

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final int code;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final String name;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String description;
                public final /* synthetic */ String d;

                {
                    this.d = name;
                    this.code = code;
                    this.name = name;
                    this.description = description;
                }

                @Override // io.cloudx.sdk.CloudXErrorCode
                public int getCode() {
                    return this.code;
                }

                @Override // io.cloudx.sdk.CloudXErrorCode
                public String getDescription() {
                    return this.description;
                }

                @Override // io.cloudx.sdk.CloudXErrorCode
                public String getName() {
                    return this.name;
                }

                /* JADX INFO: renamed from: toString, reason: from getter */
                public String getD() {
                    return this.d;
                }
            };
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_AD_EXPIRED() {
            return ADAPTER_AD_EXPIRED;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_AD_FREQUENCY_CAPPED() {
            return ADAPTER_AD_FREQUENCY_CAPPED;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_AD_NOT_READY() {
            return ADAPTER_AD_NOT_READY;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_BAD_REQUEST() {
            return ADAPTER_BAD_REQUEST;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_BID_TOKEN_NOT_SUPPORTED() {
            return ADAPTER_BID_TOKEN_NOT_SUPPORTED;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_BID_TOKEN_TIMEOUT() {
            return ADAPTER_BID_TOKEN_TIMEOUT;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_DISPLAY_FAILED() {
            return ADAPTER_DISPLAY_FAILED;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_INITIALIZATION_ERROR() {
            return ADAPTER_INITIALIZATION_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_INITIALIZATION_TIMEOUT() {
            return ADAPTER_INITIALIZATION_TIMEOUT;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_INTERNAL_ERROR() {
            return ADAPTER_INTERNAL_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_INVALID_CONFIGURATION() {
            return ADAPTER_INVALID_CONFIGURATION;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_INVALID_LOAD_STATE() {
            return ADAPTER_INVALID_LOAD_STATE;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_INVALID_SERVER_EXTRAS() {
            return ADAPTER_INVALID_SERVER_EXTRAS;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_LOAD_TIMEOUT() {
            return ADAPTER_LOAD_TIMEOUT;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_MISSING_ACTIVITY() {
            return ADAPTER_MISSING_ACTIVITY;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_MISSING_NATIVE_AD_ASSETS() {
            return ADAPTER_MISSING_NATIVE_AD_ASSETS;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_NOT_INITIALIZED() {
            return ADAPTER_NOT_INITIALIZED;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_NO_CONNECTION() {
            return ADAPTER_NO_CONNECTION;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_NO_FILL() {
            return ADAPTER_NO_FILL;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_REWARD_ERROR() {
            return ADAPTER_REWARD_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_SERVER_ERROR() {
            return ADAPTER_SERVER_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_TIMEOUT() {
            return ADAPTER_TIMEOUT;
        }

        @NotNull
        public final CloudXErrorCode getADAPTER_WEBVIEW_ERROR() {
            return ADAPTER_WEBVIEW_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getADS_DISABLED() {
            return ADS_DISABLED;
        }

        @NotNull
        public final CloudXErrorCode getAD_ALREADY_SHOWING() {
            return AD_ALREADY_SHOWING;
        }

        @NotNull
        public final CloudXErrorCode getAD_NOT_READY() {
            return AD_NOT_READY;
        }

        @NotNull
        public final CloudXErrorCode getDONT_KEEP_ACTIVITIES_ENABLED() {
            return DONT_KEEP_ACTIVITIES_ENABLED;
        }

        @NotNull
        public final CloudXErrorCode getINTERNAL_ERROR() {
            return INTERNAL_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getINVALID_AD_UNIT() {
            return INVALID_AD_UNIT;
        }

        @NotNull
        public final CloudXErrorCode getINVALID_APP_KEY() {
            return INVALID_APP_KEY;
        }

        @NotNull
        public final CloudXErrorCode getLOAD_NOT_ALLOWED_WHILE_SHOWING() {
            return LOAD_NOT_ALLOWED_WHILE_SHOWING;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_CLIENT_ERROR() {
            return NETWORK_CLIENT_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_ERROR() {
            return NETWORK_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_INVALID_RESPONSE() {
            return NETWORK_INVALID_RESPONSE;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_NO_CONNECTION() {
            return NETWORK_NO_CONNECTION;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_SERVER_ERROR() {
            return NETWORK_SERVER_ERROR;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_TIMEOUT() {
            return NETWORK_TIMEOUT;
        }

        @NotNull
        public final CloudXErrorCode getNETWORK_TOO_MANY_REQUESTS() {
            return NETWORK_TOO_MANY_REQUESTS;
        }

        @NotNull
        public final CloudXErrorCode getNOT_INITIALIZED() {
            return NOT_INITIALIZED;
        }

        @NotNull
        public final CloudXErrorCode getNO_ADAPTERS_FOUND() {
            return NO_ADAPTERS_FOUND;
        }

        @NotNull
        public final CloudXErrorCode getNO_FILL() {
            return NO_FILL;
        }

        @NotNull
        public final CloudXErrorCode getNO_NETWORKS_CONFIGURED() {
            return NO_NETWORKS_CONFIGURED;
        }

        @NotNull
        public final CloudXErrorCode getSDK_DISABLED() {
            return SDK_DISABLED;
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_AD_EXPIRED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_AD_FREQUENCY_CAPPED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_AD_NOT_READY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_BAD_REQUEST$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_BID_TOKEN_NOT_SUPPORTED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_BID_TOKEN_TIMEOUT$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_DISPLAY_FAILED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_INITIALIZATION_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_INITIALIZATION_TIMEOUT$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_INTERNAL_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_INVALID_CONFIGURATION$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_INVALID_LOAD_STATE$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_INVALID_SERVER_EXTRAS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_LOAD_TIMEOUT$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_MISSING_ACTIVITY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_MISSING_NATIVE_AD_ASSETS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_NOT_INITIALIZED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_NO_CONNECTION$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_NO_FILL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_REWARD_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_SERVER_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_TIMEOUT$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADAPTER_WEBVIEW_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getADS_DISABLED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getAD_ALREADY_SHOWING$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getAD_NOT_READY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDONT_KEEP_ACTIVITIES_ENABLED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getINTERNAL_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getINVALID_AD_UNIT$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getINVALID_APP_KEY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getLOAD_NOT_ALLOWED_WHILE_SHOWING$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_CLIENT_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_INVALID_RESPONSE$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_NO_CONNECTION$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_SERVER_ERROR$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_TIMEOUT$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNETWORK_TOO_MANY_REQUESTS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNOT_INITIALIZED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNO_ADAPTERS_FOUND$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNO_FILL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNO_NETWORKS_CONFIGURED$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getSDK_DISABLED$annotations() {
        }
    }
}
