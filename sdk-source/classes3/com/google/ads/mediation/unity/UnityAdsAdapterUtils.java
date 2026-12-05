package com.google.ads.mediation.unity;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.UnityBannerSize;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UnityAdsAdapterUtils {

    /* JADX INFO: renamed from: com.google.ads.mediation.unity.UnityAdsAdapterUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[UnityAds.UnityAdsShowError.values().length];
            d = iArr;
            try {
                iArr[UnityAds.UnityAdsShowError.NOT_INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[UnityAds.UnityAdsShowError.NOT_READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[UnityAds.UnityAdsShowError.VIDEO_PLAYER_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[UnityAds.UnityAdsShowError.INVALID_ARGUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[UnityAds.UnityAdsShowError.NO_CONNECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                d[UnityAds.UnityAdsShowError.INTERNAL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                d[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[UnityAds.UnityAdsLoadError.values().length];
            c = iArr2;
            try {
                iArr2[UnityAds.UnityAdsLoadError.INITIALIZE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[UnityAds.UnityAdsLoadError.INTERNAL_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[UnityAds.UnityAdsLoadError.INVALID_ARGUMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[UnityAds.UnityAdsLoadError.NO_FILL.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[UnityAds.UnityAdsLoadError.TIMEOUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr3 = new int[UnityAds.UnityAdsInitializationError.values().length];
            b = iArr3;
            try {
                iArr3[UnityAds.UnityAdsInitializationError.INTERNAL_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[UnityAds.UnityAdsInitializationError.INVALID_ARGUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[UnityAds.UnityAdsInitializationError.AD_BLOCKER_DETECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr4 = new int[BannerErrorCode.values().length];
            a = iArr4;
            try {
                iArr4[BannerErrorCode.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[BannerErrorCode.NATIVE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[BannerErrorCode.WEBVIEW_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[BannerErrorCode.NO_FILL.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public enum AdEvent {
        LOADED,
        OPENED,
        CLICKED,
        CLOSED,
        LEFT_APPLICATION,
        IMPRESSION,
        VIDEO_START,
        REWARD,
        VIDEO_COMPLETE
    }

    @NonNull
    public static AdError a(int i, @NonNull String str) {
        return new AdError(i, str, UnityMediationAdapter.SDK_ERROR_DOMAIN);
    }

    public static boolean areValidIds(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? false : true;
    }

    @NonNull
    public static AdError b(@NonNull UnityAds.UnityAdsInitializationError unityAdsInitializationError, @NonNull String str) {
        return a(f(unityAdsInitializationError), str);
    }

    @NonNull
    public static AdError c(@NonNull UnityAds.UnityAdsLoadError unityAdsLoadError, @NonNull String str) {
        return a(g(unityAdsLoadError), str);
    }

    @NonNull
    public static AdError d(@NonNull UnityAds.UnityAdsShowError unityAdsShowError, @NonNull String str) {
        return a(h(unityAdsShowError), str);
    }

    @Nullable
    public static AdFormat e(RtbSignalData rtbSignalData) {
        Iterator it = rtbSignalData.getConfigurations().iterator();
        if (it.hasNext()) {
            return ((MediationConfiguration) it.next()).getFormat();
        }
        return null;
    }

    public static int f(@NonNull UnityAds.UnityAdsInitializationError unityAdsInitializationError) {
        int i = AnonymousClass1.b[unityAdsInitializationError.ordinal()];
        if (i == 1) {
            return 301;
        }
        if (i != 2) {
            return i != 3 ? 300 : 303;
        }
        return 302;
    }

    public static int g(@NonNull UnityAds.UnityAdsLoadError unityAdsLoadError) {
        int i = AnonymousClass1.c[unityAdsLoadError.ordinal()];
        if (i == 1) {
            return TTAdConstant.MATE_IS_NULL_CODE;
        }
        if (i == 2) {
            return TTAdConstant.AD_ID_IS_NULL_CODE;
        }
        if (i == 3) {
            return TTAdConstant.DEEPLINK_UNAVAILABLE_CODE;
        }
        if (i == 4) {
            return TTAdConstant.DEEPLINK_FALLBACK_CODE;
        }
        if (i != 5) {
            return 400;
        }
        return TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE;
    }

    @Nullable
    public static UnityBannerSize getUnityBannerSize(@NonNull Context context, @NonNull AdSize adSize, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AdSize.BANNER);
        arrayList.add(AdSize.LEADERBOARD);
        AdSize adSizeFindClosestSize = MediationUtils.findClosestSize(context, adSize, arrayList);
        if (adSizeFindClosestSize != null) {
            return new UnityBannerSize(adSizeFindClosestSize.getWidth(), adSizeFindClosestSize.getHeight());
        }
        if (z2) {
            return new UnityBannerSize(adSize.getWidth(), adSize.getHeight());
        }
        return null;
    }

    public static int h(@NonNull UnityAds.UnityAdsShowError unityAdsShowError) {
        switch (AnonymousClass1.d[unityAdsShowError.ordinal()]) {
            case 1:
                return PglCryptUtils.LOAD_SO_FAILED;
            case 2:
                return PglCryptUtils.INPUT_INVALID;
            case 3:
                return PglCryptUtils.COMPRESS_FAILED;
            case 4:
                return PglCryptUtils.BASE64_FAILED;
            case 5:
                return PglCryptUtils.ENCRYPT_FAILED;
            case 6:
                return PglCryptUtils.DECRYPT_FAILED;
            case 7:
                return PglCryptUtils.UNKNOWN_ERR;
            case 8:
                return 508;
            default:
                return 500;
        }
    }

    public static int i(@NonNull BannerErrorInfo bannerErrorInfo) {
        int i = AnonymousClass1.a[bannerErrorInfo.errorCode.ordinal()];
        if (i == 1) {
            return 201;
        }
        if (i == 2) {
            return 202;
        }
        if (i != 3) {
            return i != 4 ? 200 : 204;
        }
        return 203;
    }

    public static boolean j(RequestConfiguration requestConfiguration) {
        int tagForChildDirectedTreatment = requestConfiguration.getTagForChildDirectedTreatment();
        int tagForUnderAgeOfConsent = requestConfiguration.getTagForUnderAgeOfConsent();
        return (tagForChildDirectedTreatment == 1 || tagForUnderAgeOfConsent == 1 || (tagForChildDirectedTreatment != 0 && tagForUnderAgeOfConsent != 0)) ? false : true;
    }

    public static void setUnityAdsPrivacy(RequestConfiguration requestConfiguration, MetaData metaData) {
        if (j(requestConfiguration)) {
            metaData.set("user.nonbehavioral", Boolean.FALSE);
        } else {
            metaData.set("user.nonbehavioral", Boolean.TRUE);
        }
        metaData.commit();
    }
}
