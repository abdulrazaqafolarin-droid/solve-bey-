package com.mathsolvenow.panda.app.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppUrlConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\fR\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\fR\"\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\fR\"\u0010\u001d\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\fR\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\fR\"\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\fR\"\u0010)\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\fR\"\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\t\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\fR\"\u00101\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\t\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\fR\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\t\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\fR\"\u00109\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\t\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\fR\"\u0010=\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\t\u001a\u0004\b;\u0010\u0006\"\u0004\b<\u0010\fR\u0014\u0010>\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\tR\u0014\u0010?\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\tR\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/mathsolvenow/panda/app/util/AppUrlConfig;", "", "<init>", "()V", "", "getTermsOfServiceURL", "()Ljava/lang/String;", "getPrivacyPolicyURL", "a", "Ljava/lang/String;", "getBASE_API_URL", "setBASE_API_URL", "(Ljava/lang/String;)V", "BASE_API_URL", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getPURCHASE_INFO_API_URL", "setPURCHASE_INFO_API_URL", "PURCHASE_INFO_API_URL", "c", "getFLASHCARDS_API_URL", "setFLASHCARDS_API_URL", "FLASHCARDS_API_URL", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTERM_PROTOCOL_FR_URL", "setTERM_PROTOCOL_FR_URL", "TERM_PROTOCOL_FR_URL", "e", "getTERM_PROTOCOL_ES_URL", "setTERM_PROTOCOL_ES_URL", "TERM_PROTOCOL_ES_URL", "f", "getTERM_PROTOCOL_PT_URL", "setTERM_PROTOCOL_PT_URL", "TERM_PROTOCOL_PT_URL", "g", "getTERM_PROTOCOL_JA_URL", "setTERM_PROTOCOL_JA_URL", "TERM_PROTOCOL_JA_URL", "h", "getTERM_PROTOCOL_NOMARL_URL", "setTERM_PROTOCOL_NOMARL_URL", "TERM_PROTOCOL_NOMARL_URL", "i", "getPRIVACY_PROTOCOL_FR_URL", "setPRIVACY_PROTOCOL_FR_URL", "PRIVACY_PROTOCOL_FR_URL", "j", "getPRIVACY_PROTOCOL_ES_URL", "setPRIVACY_PROTOCOL_ES_URL", "PRIVACY_PROTOCOL_ES_URL", CampaignEx.JSON_KEY_AD_K, "getPRIVACY_PROTOCOL_PT_URL", "setPRIVACY_PROTOCOL_PT_URL", "PRIVACY_PROTOCOL_PT_URL", "l", "getPRIVACY_PROTOCOL_JA_URL", "setPRIVACY_PROTOCOL_JA_URL", "PRIVACY_PROTOCOL_JA_URL", "m", "getPRIVACY_PROTOCOL_NOMARL_URL", "setPRIVACY_PROTOCOL_NOMARL_URL", "PRIVACY_PROTOCOL_NOMARL_URL", "FLASHCARDS_API_URL_DEV", "FLASHCARDS_API_URL_PROD", "Lcom/mathsolvenow/panda/app/util/BuildType;", "n", "Lcom/mathsolvenow/panda/app/util/BuildType;", "mBuildType", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "o", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "mNetEnvironment", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppUrlConfig {

    @NotNull
    public static final String FLASHCARDS_API_URL_DEV = "https://dev-flashcards-api.solvely.ai/";

    @NotNull
    public static final String FLASHCARDS_API_URL_PROD = "https://flashcards-api.solvely.ai/";

    @NotNull
    public static final AppUrlConfig INSTANCE = new AppUrlConfig();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static String BASE_API_URL;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static String PURCHASE_INFO_API_URL;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static String FLASHCARDS_API_URL;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static String TERM_PROTOCOL_FR_URL;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static String TERM_PROTOCOL_ES_URL;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static String TERM_PROTOCOL_PT_URL;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static String TERM_PROTOCOL_JA_URL;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static String TERM_PROTOCOL_NOMARL_URL;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static String PRIVACY_PROTOCOL_FR_URL;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static String PRIVACY_PROTOCOL_ES_URL;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static String PRIVACY_PROTOCOL_PT_URL;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static String PRIVACY_PROTOCOL_JA_URL;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static String PRIVACY_PROTOCOL_NOMARL_URL;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static BuildType mBuildType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static NetEnvironment mNetEnvironment;

    /* JADX INFO: compiled from: AppUrlConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetEnvironment.values().length];
            try {
                iArr[NetEnvironment.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetEnvironment.RELEASE_TEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetEnvironment.RELEASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        mBuildType = appConstantInfo.getBuildType();
        mNetEnvironment = appConstantInfo.getNetEnvironment();
        mBuildType = appConstantInfo.getBuildType();
        NetEnvironment netEnvironment = appConstantInfo.getNetEnvironment();
        mNetEnvironment = netEnvironment;
        int i = WhenMappings.$EnumSwitchMapping$0[netEnvironment.ordinal()];
        if (i == 1) {
            BASE_API_URL = "https://api-test-android.justsolvely.com";
            PURCHASE_INFO_API_URL = "https://api-test.justsolvely.com";
            FLASHCARDS_API_URL = FLASHCARDS_API_URL_DEV;
            TERM_PROTOCOL_FR_URL = "https://sites.google.com/view/solvelytermsofservices/home/FR_TERM_OF_SERVICE";
            TERM_PROTOCOL_ES_URL = "https://sites.google.com/view/solvelytermsofservices/home/es_termofserivce";
            TERM_PROTOCOL_PT_URL = "https://sites.google.com/view/solvelytermsofservices/home/PT_TERM_OF_SERVICE";
            TERM_PROTOCOL_JA_URL = "https://sites.google.com/view/solvelytermsofservices/home/JP_TERM_OF_SERVICE";
            TERM_PROTOCOL_NOMARL_URL = "https://sites.google.com/view/solvenowtermsofservices/home";
            PRIVACY_PROTOCOL_FR_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/fr_pp";
            PRIVACY_PROTOCOL_ES_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/es_pp";
            PRIVACY_PROTOCOL_PT_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/pt_pp";
            PRIVACY_PROTOCOL_JA_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/jp_pp";
            PRIVACY_PROTOCOL_NOMARL_URL = "https://sites.google.com/view/solvenowpp/home";
            return;
        }
        if (i == 2) {
            BASE_API_URL = "https://api-gray-android.justsolvely.com";
            PURCHASE_INFO_API_URL = "https://api-gray-ios.justsolvely.com";
            FLASHCARDS_API_URL = FLASHCARDS_API_URL_PROD;
            TERM_PROTOCOL_FR_URL = "https://sites.google.com/view/solvelytermsofservices/home/FR_TERM_OF_SERVICE";
            TERM_PROTOCOL_ES_URL = "https://sites.google.com/view/solvelytermsofservices/home/es_termofserivce";
            TERM_PROTOCOL_PT_URL = "https://sites.google.com/view/solvelytermsofservices/home/PT_TERM_OF_SERVICE";
            TERM_PROTOCOL_JA_URL = "https://sites.google.com/view/solvelytermsofservices/home/JP_TERM_OF_SERVICE";
            TERM_PROTOCOL_NOMARL_URL = "https://sites.google.com/view/solvenowtermsofservices/home";
            PRIVACY_PROTOCOL_FR_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/fr_pp";
            PRIVACY_PROTOCOL_ES_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/es_pp";
            PRIVACY_PROTOCOL_PT_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/pt_pp";
            PRIVACY_PROTOCOL_JA_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/jp_pp";
            PRIVACY_PROTOCOL_NOMARL_URL = "https://sites.google.com/view/solvenowpp/home";
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        BASE_API_URL = "https://a-api.justsolvely.com";
        PURCHASE_INFO_API_URL = "https://api.justsolvely.com";
        FLASHCARDS_API_URL = FLASHCARDS_API_URL_PROD;
        TERM_PROTOCOL_FR_URL = "https://sites.google.com/view/solvelytermsofservices/home/FR_TERM_OF_SERVICE";
        TERM_PROTOCOL_ES_URL = "https://sites.google.com/view/solvelytermsofservices/home/es_termofserivce";
        TERM_PROTOCOL_PT_URL = "https://sites.google.com/view/solvelytermsofservices/home/PT_TERM_OF_SERVICE";
        TERM_PROTOCOL_JA_URL = "https://sites.google.com/view/solvelytermsofservices/home/JP_TERM_OF_SERVICE";
        TERM_PROTOCOL_NOMARL_URL = "https://sites.google.com/view/solvenowtermsofservices/home";
        PRIVACY_PROTOCOL_FR_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/fr_pp";
        PRIVACY_PROTOCOL_ES_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/es_pp";
        PRIVACY_PROTOCOL_PT_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/pt_pp";
        PRIVACY_PROTOCOL_JA_URL = "https://sites.google.com/view/solvelyprivacypolicy/home/jp_pp";
        PRIVACY_PROTOCOL_NOMARL_URL = "https://sites.google.com/view/solvenowpp/home";
    }

    @NotNull
    public final String getBASE_API_URL() {
        return BASE_API_URL;
    }

    @NotNull
    public final String getFLASHCARDS_API_URL() {
        return FLASHCARDS_API_URL;
    }

    @NotNull
    public final String getPRIVACY_PROTOCOL_ES_URL() {
        return PRIVACY_PROTOCOL_ES_URL;
    }

    @NotNull
    public final String getPRIVACY_PROTOCOL_FR_URL() {
        return PRIVACY_PROTOCOL_FR_URL;
    }

    @NotNull
    public final String getPRIVACY_PROTOCOL_JA_URL() {
        return PRIVACY_PROTOCOL_JA_URL;
    }

    @NotNull
    public final String getPRIVACY_PROTOCOL_NOMARL_URL() {
        return PRIVACY_PROTOCOL_NOMARL_URL;
    }

    @NotNull
    public final String getPRIVACY_PROTOCOL_PT_URL() {
        return PRIVACY_PROTOCOL_PT_URL;
    }

    @NotNull
    public final String getPURCHASE_INFO_API_URL() {
        return PURCHASE_INFO_API_URL;
    }

    @NotNull
    public final String getPrivacyPolicyURL() {
        String language = LanguageUtil.INSTANCE.getLanguage();
        int iHashCode = language.hashCode();
        if (iHashCode != 3246) {
            if (iHashCode != 3276) {
                if (iHashCode != 3383) {
                    if (iHashCode == 3588 && language.equals("pt")) {
                        return PRIVACY_PROTOCOL_PT_URL;
                    }
                } else if (language.equals("ja")) {
                    return PRIVACY_PROTOCOL_JA_URL;
                }
            } else if (language.equals("fr")) {
                return PRIVACY_PROTOCOL_FR_URL;
            }
        } else if (language.equals("es")) {
            return PRIVACY_PROTOCOL_ES_URL;
        }
        return PRIVACY_PROTOCOL_NOMARL_URL;
    }

    @NotNull
    public final String getTERM_PROTOCOL_ES_URL() {
        return TERM_PROTOCOL_ES_URL;
    }

    @NotNull
    public final String getTERM_PROTOCOL_FR_URL() {
        return TERM_PROTOCOL_FR_URL;
    }

    @NotNull
    public final String getTERM_PROTOCOL_JA_URL() {
        return TERM_PROTOCOL_JA_URL;
    }

    @NotNull
    public final String getTERM_PROTOCOL_NOMARL_URL() {
        return TERM_PROTOCOL_NOMARL_URL;
    }

    @NotNull
    public final String getTERM_PROTOCOL_PT_URL() {
        return TERM_PROTOCOL_PT_URL;
    }

    @NotNull
    public final String getTermsOfServiceURL() {
        String language = LanguageUtil.INSTANCE.getLanguage();
        int iHashCode = language.hashCode();
        if (iHashCode != 3246) {
            if (iHashCode != 3276) {
                if (iHashCode != 3383) {
                    if (iHashCode == 3588 && language.equals("pt")) {
                        return TERM_PROTOCOL_PT_URL;
                    }
                } else if (language.equals("ja")) {
                    return TERM_PROTOCOL_JA_URL;
                }
            } else if (language.equals("fr")) {
                return TERM_PROTOCOL_FR_URL;
            }
        } else if (language.equals("es")) {
            return TERM_PROTOCOL_ES_URL;
        }
        return TERM_PROTOCOL_NOMARL_URL;
    }

    public final void setBASE_API_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        BASE_API_URL = str;
    }

    public final void setFLASHCARDS_API_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        FLASHCARDS_API_URL = str;
    }

    public final void setPRIVACY_PROTOCOL_ES_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        PRIVACY_PROTOCOL_ES_URL = str;
    }

    public final void setPRIVACY_PROTOCOL_FR_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        PRIVACY_PROTOCOL_FR_URL = str;
    }

    public final void setPRIVACY_PROTOCOL_JA_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        PRIVACY_PROTOCOL_JA_URL = str;
    }

    public final void setPRIVACY_PROTOCOL_NOMARL_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        PRIVACY_PROTOCOL_NOMARL_URL = str;
    }

    public final void setPRIVACY_PROTOCOL_PT_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        PRIVACY_PROTOCOL_PT_URL = str;
    }

    public final void setPURCHASE_INFO_API_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        PURCHASE_INFO_API_URL = str;
    }

    public final void setTERM_PROTOCOL_ES_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TERM_PROTOCOL_ES_URL = str;
    }

    public final void setTERM_PROTOCOL_FR_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TERM_PROTOCOL_FR_URL = str;
    }

    public final void setTERM_PROTOCOL_JA_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TERM_PROTOCOL_JA_URL = str;
    }

    public final void setTERM_PROTOCOL_NOMARL_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TERM_PROTOCOL_NOMARL_URL = str;
    }

    public final void setTERM_PROTOCOL_PT_URL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TERM_PROTOCOL_PT_URL = str;
    }
}
