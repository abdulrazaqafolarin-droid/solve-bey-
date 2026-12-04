package com.mathsolvenow.panda.preference;

import android.text.TextUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.LogUtils;
import com.google.gson.Gson;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tencent.mmkv.MMKV;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DataMigrationManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u001c\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/preference/DataMigrationManager;", "", "<init>", "()V", "", "migrate", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Lcom/tencent/mmkv/MMKV;", "Lcom/tencent/mmkv/MMKV;", "appMmkv", "coinsMmkv", "productsMmkv", "diamondRuleMmkv", "e", "balanceMmkv", "f", "tabAitutorMmkv", "g", "abTestMmkv", "h", "phoneMmkv", "i", "solveyDetailMmkv", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "j", "Lcom/google/gson/Gson;", "gson", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataMigrationManager {

    @NotNull
    public static final DataMigrationManager INSTANCE = new DataMigrationManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final MMKV appMmkv;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MMKV coinsMmkv;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final MMKV productsMmkv;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final MMKV diamondRuleMmkv;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final MMKV balanceMmkv;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final MMKV tabAitutorMmkv;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final MMKV abTestMmkv;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final MMKV phoneMmkv;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final MMKV solveyDetailMmkv;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Gson gson;

    static {
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        appMmkv = mmkvMmkvWithID;
        MMKV mmkvMmkvWithID2 = MMKV.mmkvWithID("coins");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID2, "mmkvWithID(...)");
        coinsMmkv = mmkvMmkvWithID2;
        MMKV mmkvMmkvWithID3 = MMKV.mmkvWithID("products");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID3, "mmkvWithID(...)");
        productsMmkv = mmkvMmkvWithID3;
        MMKV mmkvMmkvWithID4 = MMKV.mmkvWithID("diamondRule");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID4, "mmkvWithID(...)");
        diamondRuleMmkv = mmkvMmkvWithID4;
        MMKV mmkvMmkvWithID5 = MMKV.mmkvWithID("balance");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID5, "mmkvWithID(...)");
        balanceMmkv = mmkvMmkvWithID5;
        MMKV mmkvMmkvWithID6 = MMKV.mmkvWithID("tab_aitutor");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID6, "mmkvWithID(...)");
        tabAitutorMmkv = mmkvMmkvWithID6;
        MMKV mmkvMmkvWithID7 = MMKV.mmkvWithID("ab_test");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID7, "mmkvWithID(...)");
        abTestMmkv = mmkvMmkvWithID7;
        MMKV mmkvMmkvWithID8 = MMKV.mmkvWithID(Preferences.GLOBAL_MMKV_ID);
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID8, "mmkvWithID(...)");
        phoneMmkv = mmkvMmkvWithID8;
        MMKV mmkvMmkvWithID9 = MMKV.mmkvWithID("solvey_detail");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID9, "mmkvWithID(...)");
        solveyDetailMmkv = mmkvMmkvWithID9;
        gson = GsonUtils.getGson();
    }

    public final void a() {
        int iDecodeInt = phoneMmkv.decodeInt("netEnvironment", -1);
        if (iDecodeInt != -1) {
            Preferences.INSTANCE.getGlobal().putInt("netEnvironment", iDecodeInt);
        }
        int iDecodeInt2 = abTestMmkv.decodeInt("testAnonymityLogin", 0);
        Preferences preferences = Preferences.INSTANCE;
        preferences.getGlobal().putInt("testAnonymityLogin", iDecodeInt2);
        MMKV mmkv = appMmkv;
        preferences.getGlobal().putBoolean("firstOpenApp", mmkv.decodeBool("first", true));
        preferences.getGlobal().putBoolean("firstOpenAiTutor", tabAitutorMmkv.decodeBool("first", true));
        String strDecodeString = mmkv.decodeString("firstInstallTime");
        if (TextUtils.isEmpty(strDecodeString)) {
            return;
        }
        preferences.getGlobal().putString("firstInstallTime", strDecodeString);
    }

    public final void b() {
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        String userId = userInfo != null ? userInfo.getUserId() : null;
        LogUtils.vTag("迁移校验", new Object[]{"迁移用户业务信息,userid:" + userId + " "});
        if (TextUtils.isEmpty(userId)) {
            return;
        }
        MMKV mmkv = coinsMmkv;
        int iDecodeInt = mmkv.decodeInt("coinsCount", 0);
        if (iDecodeInt > 0) {
            Preferences.INSTANCE.getCurrent().putInt("coinsCount", iDecodeInt);
        }
        boolean zDecodeBool = mmkv.decodeBool("userHasPurchase", false);
        Preferences preferences = Preferences.INSTANCE;
        preferences.getCurrent().putBoolean("userHasPurchase", zDecodeBool);
        preferences.getCurrent().putBoolean("hasOpenCoinsMode", mmkv.decodeBool("hasOpenCoinsMode", false));
        preferences.getCurrent().putBoolean("hasOpenFreeMode", mmkv.decodeBool("hasOpenFreeMode", false));
        int iDecodeInt2 = mmkv.decodeInt("userEarnedReward");
        if (iDecodeInt2 > 0) {
            preferences.getCurrent().putInt("userEarnedReward", iDecodeInt2);
        }
        MMKV mmkv2 = balanceMmkv;
        String strDecodeString = mmkv2.decodeString("balanceCount");
        if (strDecodeString != null && strDecodeString.length() != 0) {
            preferences.getCurrent().putString("balanceCount", strDecodeString);
        }
        preferences.getCurrent().putBoolean("isPlusUser", mmkv2.decodeBool("isPlusUser", false));
        MMKV mmkv3 = diamondRuleMmkv;
        int iDecodeInt3 = mmkv3.decodeInt("consumScan", 10);
        int iDecodeInt4 = mmkv3.decodeInt("consumTutor", 3);
        int iDecodeInt5 = mmkv3.decodeInt("consumCoins", 10);
        preferences.getCurrent().putInt("consumScan", iDecodeInt3);
        preferences.getCurrent().putInt("consumTutor", iDecodeInt4);
        preferences.getCurrent().putInt("consumCoins", iDecodeInt5);
        MMKV mmkv4 = solveyDetailMmkv;
        int iDecodeInt6 = mmkv4.decodeInt("count", 0);
        if (iDecodeInt6 > 0) {
            preferences.getCurrent().putInt("detailCount", iDecodeInt6);
            preferences.getGlobal().putInt("detailCount", iDecodeInt6);
        }
        Set<String> setDecodeStringSet = mmkv4.decodeStringSet("unique_question_ids", SetsKt.emptySet());
        Set<String> set = setDecodeStringSet;
        if (set != null && !set.isEmpty()) {
            preferences.getCurrent().putStringSet("unique_question_ids", setDecodeStringSet);
            preferences.getGlobal().putStringSet("unique_question_ids", setDecodeStringSet);
        }
        int iDecodeInt7 = mmkv4.decodeInt("question_count", 0);
        if (iDecodeInt7 > 0) {
            preferences.getCurrent().putInt("question_count", iDecodeInt7);
            preferences.getGlobal().putInt("question_count", iDecodeInt7);
        }
        int iDecodeInt8 = mmkv4.decodeInt("isRward", 0);
        if (iDecodeInt8 > 0) {
            preferences.getCurrent().putInt("isRward", iDecodeInt8);
            preferences.getGlobal().putInt("isRward", iDecodeInt8);
        }
        long jDecodeLong = appMmkv.decodeLong("flashDealEndTime", 0L);
        if (jDecodeLong > 0) {
            preferences.getCurrent().putLong("flashDealEndTime", jDecodeLong);
        }
    }

    public final void c() {
        MMKV mmkv = appMmkv;
        String strDecodeString = mmkv.decodeString("user");
        if (strDecodeString == null || strDecodeString.length() == 0) {
            return;
        }
        try {
            UserInfo userInfo = (UserInfo) gson.fromJson(strDecodeString, UserInfo.class);
            if (userInfo != null) {
                UserManager.INSTANCE.saveUserInfo(userInfo);
                mmkv.removeValueForKey("user");
                mmkv.removeValueForKey("login");
            }
            IUserInfoProvider userInfo2 = UserManager.INSTANCE.getUserInfo();
            LogUtils.dTag("迁移模块", new Object[]{"newUser:" + (userInfo2 != null ? userInfo2.getUserId() : null) + "，oldUserJson: " + strDecodeString});
        } catch (Exception e) {
            LogUtils.eTag("迁移模块", new Object[]{"迁移用户信息失败: " + e.getMessage()});
        }
    }

    public final void d() {
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (TextUtils.isEmpty(userInfo != null ? userInfo.getUserId() : null)) {
            return;
        }
        MMKV mmkv = productsMmkv;
        String strDecodeString = mmkv.decodeString("inapp");
        if (strDecodeString != null && strDecodeString.length() != 0) {
            Preferences.INSTANCE.getCurrentSub().putString("inapp", strDecodeString);
        }
        String strDecodeString2 = mmkv.decodeString("subs");
        if (strDecodeString2 == null || strDecodeString2.length() == 0) {
            return;
        }
        Preferences.INSTANCE.getCurrentSub().putString("subs", strDecodeString2);
    }

    public final void migrate() {
        try {
            Preferences preferences = Preferences.INSTANCE;
            if (preferences.getGlobal().getInt("data_migration_version", 0) < 1 && UserManager.INSTANCE.getUserInfo() == null) {
                a();
                c();
                b();
                d();
                preferences.getGlobal().putInt("data_migration_version", 1);
                LogUtils.dTag("迁移模块", new Object[]{"数据迁移完成，版本: 1"});
            }
        } catch (Exception e) {
            LogUtils.eTag("迁移模块", new Object[]{"数据迁移失败: " + e.getMessage()});
        }
    }
}
