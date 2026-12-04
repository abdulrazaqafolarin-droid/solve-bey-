package com.mathsolvenow.panda.config;

import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/config/PhotoConfig;", "", "<init>", "()V", "", "isUserOptimization", "()Z", "", "getPhotoSize", "()Ljava/lang/Integer;", "", "refreshConfig", "Lcom/mathsolvenow/panda/config/BlackConfig;", "config", "a", "(Lcom/mathsolvenow/panda/config/BlackConfig;)Z", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "photoSize", "", "TAG", "Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConfig.kt\ncom/mathsolvenow/panda/config/PhotoConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1869#2,2:121\n1869#2,2:123\n1869#2,2:125\n1869#2,2:127\n1869#2,2:129\n1869#2,2:131\n*S KotlinDebug\n*F\n+ 1 PhotoConfig.kt\ncom/mathsolvenow/panda/config/PhotoConfig\n*L\n66#1:121,2\n77#1:123,2\n86#1:125,2\n92#1:127,2\n98#1:129,2\n104#1:131,2\n*E\n"})
public final class PhotoConfig {

    @NotNull
    public static final String TAG = "PhotoConfig";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static Integer photoSize;

    @NotNull
    public static final PhotoConfig INSTANCE = new PhotoConfig();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static boolean isUserOptimization = true;

    public final boolean a(BlackConfig config) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4;
        String lowerCase5;
        if (config == null) {
            return false;
        }
        List<VersionBrandModel> versionBrandModel = config.getVersionBrandModel();
        if (versionBrandModel != null) {
            for (VersionBrandModel versionBrandModel2 : versionBrandModel) {
                String str = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(str, "BRAND");
                Locale locale = Locale.ROOT;
                String lowerCase6 = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                String brand = versionBrandModel2.getBrand();
                if (brand != null) {
                    lowerCase4 = brand.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                } else {
                    lowerCase4 = null;
                }
                if (TextUtils.equals(lowerCase6, lowerCase4)) {
                    String str2 = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
                    String lowerCase7 = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                    String model = versionBrandModel2.getModel();
                    if (model != null) {
                        lowerCase5 = model.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    } else {
                        lowerCase5 = null;
                    }
                    if (TextUtils.equals(lowerCase7, lowerCase5)) {
                        int i = Build.VERSION.SDK_INT;
                        Integer version = versionBrandModel2.getVersion();
                        if (version != null && i == version.intValue()) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        List<VersionBrand> versionBrand = config.getVersionBrand();
        if (versionBrand != null) {
            for (VersionBrand versionBrand2 : versionBrand) {
                String str3 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(str3, "BRAND");
                Locale locale2 = Locale.ROOT;
                String lowerCase8 = str3.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                String brand2 = versionBrand2.getBrand();
                if (brand2 != null) {
                    lowerCase3 = brand2.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                } else {
                    lowerCase3 = null;
                }
                if (TextUtils.equals(lowerCase8, lowerCase3)) {
                    int i2 = Build.VERSION.SDK_INT;
                    Integer version2 = versionBrand2.getVersion();
                    if (version2 != null && i2 == version2.intValue()) {
                        return true;
                    }
                }
            }
        }
        List<Version> version3 = config.getVersion();
        if (version3 != null) {
            for (Version version4 : version3) {
                int i3 = Build.VERSION.SDK_INT;
                Integer version5 = version4.getVersion();
                if (version5 != null && i3 == version5.intValue()) {
                    return true;
                }
            }
        }
        List<BrandConfig> brands = config.getBrands();
        if (brands != null) {
            for (BrandConfig brandConfig : brands) {
                String str4 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(str4, "BRAND");
                Locale locale3 = Locale.ROOT;
                String lowerCase9 = str4.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                String brand3 = brandConfig.getBrand();
                if (brand3 != null) {
                    lowerCase2 = brand3.toLowerCase(locale3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                } else {
                    lowerCase2 = null;
                }
                if (TextUtils.equals(lowerCase9, lowerCase2)) {
                    return true;
                }
            }
        }
        List<ModelConfig> models = config.getModels();
        if (models != null) {
            for (ModelConfig modelConfig : models) {
                String str5 = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(str5, "MODEL");
                Locale locale4 = Locale.ROOT;
                String lowerCase10 = str5.toLowerCase(locale4);
                Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                String model2 = modelConfig.getModel();
                if (model2 != null) {
                    lowerCase = model2.toLowerCase(locale4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (TextUtils.equals(lowerCase10, lowerCase)) {
                    return true;
                }
            }
        }
        List<UserConfig> userIDs = config.getUserIDs();
        if (userIDs == null) {
            return false;
        }
        for (UserConfig userConfig : userIDs) {
            IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
            if (Intrinsics.areEqual(userInfo != null ? userInfo.getUserId() : null, userConfig.getUserId())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Integer getPhotoSize() {
        return photoSize;
    }

    public final boolean isUserOptimization() {
        return isUserOptimization;
    }

    public final void refreshConfig() {
        String string = FirebaseConfigManager.INSTANCE.getString(FirebaseConfigKeys.CAMERA_ENABLE);
        try {
            PhotoOptimizationConfig photoOptimizationConfig = (PhotoOptimizationConfig) GsonUtils.fromJson(string, PhotoOptimizationConfig.class);
            photoSize = photoOptimizationConfig.getPhotoSize();
            Boolean enable = photoOptimizationConfig.getEnable();
            boolean z = true;
            if (!(enable != null ? enable.booleanValue() : true) || a(photoOptimizationConfig.getBlackConfig())) {
                z = false;
            }
            isUserOptimization = z;
            LogUtils.INSTANCE.debugInfo(TAG, "刷新photo配置 isUserOptimization:" + isUserOptimization + "，json:" + string + ",brand:" + Build.BRAND + "  " + Build.MODEL);
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.INSTANCE.debugInfo(TAG, "刷新photo配置异常," + e);
        }
    }
}
