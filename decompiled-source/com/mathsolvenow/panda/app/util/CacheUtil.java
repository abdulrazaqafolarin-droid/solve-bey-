package com.mathsolvenow.panda.app.util;

import android.text.TextUtils;
import com.android.billingclient.api.ProductDetails;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CacheUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b5\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\bJ\r\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\r\u0010 \u001a\u00020\u0016¢\u0006\u0004\b \u0010\u0018J\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u000fJ\u0019\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\t¢\u0006\u0004\b$\u0010\fJ\u0019\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\t¢\u0006\u0004\b%\u0010\fJ\u001b\u0010(\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0&¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0&¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\n¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0003J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010\u000fJ\r\u00104\u001a\u00020\r¢\u0006\u0004\b4\u0010\u000fJ\u0015\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u00020\r¢\u0006\u0004\b6\u0010\u0012J\r\u00107\u001a\u00020\r¢\u0006\u0004\b7\u0010\u000fJ\u0015\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020\r¢\u0006\u0004\b9\u0010\u0012J\r\u0010:\u001a\u00020\r¢\u0006\u0004\b:\u0010\u000fJ\u0015\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\r¢\u0006\u0004\b<\u0010\u0012J\r\u0010=\u001a\u00020\r¢\u0006\u0004\b=\u0010\u000fJ\u0015\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\r¢\u0006\u0004\b?\u0010\u0012J\u0017\u0010B\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u0004\u0018\u00010@¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\r¢\u0006\u0004\bF\u0010\u000fJ\u0019\u0010H\u001a\u00020\r2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010@¢\u0006\u0004\bH\u0010IJ\r\u0010>\u001a\u00020\r¢\u0006\u0004\b>\u0010\u000fJ\u0015\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0004¢\u0006\u0004\bK\u0010\bJ\r\u0010L\u001a\u00020\u0004¢\u0006\u0004\bL\u0010,J\u0015\u0010M\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0016¢\u0006\u0004\bM\u0010\u001eJ\r\u0010N\u001a\u00020\u0016¢\u0006\u0004\bN\u0010\u0018J\u0015\u0010O\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0016¢\u0006\u0004\bO\u0010\u001eJ\r\u0010P\u001a\u00020\u0016¢\u0006\u0004\bP\u0010\u0018J\u0015\u0010Q\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0016¢\u0006\u0004\bQ\u0010\u001eJ\r\u0010R\u001a\u00020\u0016¢\u0006\u0004\bR\u0010\u0018J\u0015\u0010S\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0016¢\u0006\u0004\bS\u0010\u001eJ\r\u0010T\u001a\u00020\u0016¢\u0006\u0004\bT\u0010\u0018J\u0015\u0010V\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0016¢\u0006\u0004\bV\u0010\u001eJ\r\u0010W\u001a\u00020\u0016¢\u0006\u0004\bW\u0010\u0018J\u000f\u0010X\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bX\u0010,J\u0015\u0010Z\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u0004¢\u0006\u0004\bZ\u0010\bJ\u0015\u0010\\\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0016¢\u0006\u0004\b\\\u0010\u001eJ\r\u0010]\u001a\u00020\u0016¢\u0006\u0004\b]\u0010\u0018J\r\u0010^\u001a\u00020\u0006¢\u0006\u0004\b^\u0010\u0003J\u0015\u0010`\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u0004¢\u0006\u0004\b`\u0010\bJ\u0015\u0010a\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u0004¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u0004¢\u0006\u0004\bc\u0010\bJ\u0015\u0010e\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\r¢\u0006\u0004\be\u0010\u0012J\r\u0010f\u001a\u00020\r¢\u0006\u0004\bf\u0010\u000fJ\u001d\u0010i\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u00162\u0006\u0010h\u001a\u00020\r¢\u0006\u0004\bi\u0010jJ\u0015\u0010k\u001a\u00020\r2\u0006\u0010g\u001a\u00020\u0016¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\r¢\u0006\u0004\bm\u0010\u000fJ\u0015\u0010o\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\r¢\u0006\u0004\bo\u0010\u0012J\r\u0010p\u001a\u00020\n¢\u0006\u0004\bp\u00101J\u0015\u0010r\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\n¢\u0006\u0004\br\u0010/J\r\u0010s\u001a\u00020\u0016¢\u0006\u0004\bs\u0010\u0018J\u0015\u0010t\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0016¢\u0006\u0004\bt\u0010\u001e¨\u0006u"}, d2 = {"Lcom/mathsolvenow/panda/app/util/CacheUtil;", "", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "", "", "a", "()Ljava/util/Map;", "", "isFirst", "()Z", "first", "setFirst", "(Z)V", "setFirstInAitutor", "isFirstInAitutor", "recordInSolveyDetail", "", "getInSolveyDetailCount", "()I", "recordUniqueSolveyDetail", "getUniqueQuestionCount", "getGlobalUniqueQuestionCount", "isRward", "recordIsRward", "(I)V", "getIsRward", "getGlobalIsRward", "isFirstInSolveyDetail", "isGlobalFirstInSolveyDetail", "Lcom/android/billingclient/api/ProductDetails;", "getInAppProducts", "getSubsProducts", "", "products", "setInAppProducts", "(Ljava/util/List;)V", "setSubsProducts", "getFirstInstallTime", "()Ljava/lang/String;", "endTime", "setFlashDealEndTime", "(J)V", "getFlashDealEndTime", "()J", "setUserEarnedReward", "isFirstUserEarnedReward", "hasFirstUserEarnedReward", "hasPurchase", "setUserHasPurchase", "isUserHasPurchase", "freeMode", "setUserOpenFreeMode", "isUserOpenFreeMode", "hasOpenCoinsMode", "setUserHasOpenCoinsMode", "isUserHasOpenCoinsMode", "isPlusUser", "setIsPlusUser", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "subscriptionInfo", "setBackendSubscriptionInfo", "(Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;)V", "getBackendSubscriptionInfo", "()Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "isQonversionPlusUser", "backendInfo", "isBackendPlusUser", "(Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;)Z", "count", "setBalance", "getBalance", "setCoinsCount", "getCoinsCount", "setDiamondRuleConsumScan", "getDiamondRuleConsumScan", "setDiamondRuleConsumTutor", "getDiamondRuleConsumTutor", "setDiamondRuleConsumCoins", "getDiamondRuleConsumCoins", "group", "setAnonymityLoginTest", "getAnonymityLoginTest", "getAnonymityUserId", "uid", "setAnonymityUserId", "state", "updateSendFirstSolveState", "getSendFirstSolveState", "cleanQuestionAnswerMap", "id", "addQuestionAnswerMap", "getQuestionAnswerStartTime", "(Ljava/lang/String;)J", "removeQuestionAnswer", "isCall", "setCallGPReviewApi", "isAlreadyCallGPReviewApi", "type", "isShow", "setAlreadyShowReviewDialog", "(IZ)V", "isAlreadyShowReviewDialog", "(I)Z", "isAlreadyFeedback", "submit", "setAlreadyFeedback", "getLastShowGoodeReviewTime", "time", "setLastShowGoodeReviewTime", "getNetEnvironment", "setNetEnvironment", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCacheUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheUtil.kt\ncom/mathsolvenow/panda/app/util/CacheUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,607:1\n1208#2,2:608\n1236#2,4:610\n1208#2,2:614\n1236#2,4:616\n*S KotlinDebug\n*F\n+ 1 CacheUtil.kt\ncom/mathsolvenow/panda/app/util/CacheUtil\n*L\n182#1:608,2\n182#1:610,4\n197#1:614,2\n197#1:616,4\n*E\n"})
public final class CacheUtil {

    @NotNull
    public static final CacheUtil INSTANCE = new CacheUtil();

    public static /* synthetic */ boolean isBackendPlusUser$default(CacheUtil cacheUtil, SubscriptionInfo subscriptionInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            subscriptionInfo = null;
        }
        return cacheUtil.isBackendPlusUser(subscriptionInfo);
    }

    public final Map<String, Long> a() {
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("answer_list");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        String strDecodeString = mmkvMmkvWithID.decodeString("answer_map");
        if (TextUtils.isEmpty(strDecodeString)) {
            return new HashMap();
        }
        Object objFromJson = new Gson().fromJson(strDecodeString, new TypeToken<Map<String, ? extends Long>>() { // from class: com.mathsolvenow.panda.app.util.CacheUtil$getQuestionAnswerMap$type$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }

    public final void addQuestionAnswerMap(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("answer_list");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        Map<String, Long> mapA = a();
        if (mapA.containsKey(id)) {
            return;
        }
        Map mutableMap = MapsKt.toMutableMap(mapA);
        mutableMap.put(id, Long.valueOf(System.currentTimeMillis()));
        mmkvMmkvWithID.encode("answer_map", new Gson().toJson(mutableMap));
    }

    public final void b(String questionId) {
        Preferences preferences = Preferences.INSTANCE;
        Set<String> stringSet = preferences.getGlobal().getStringSet("unique_question_ids", SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        Set set = CollectionsKt.toSet(CollectionsKt.filterNotNull(stringSet));
        if (set.contains(questionId) || set.size() >= 10) {
            return;
        }
        preferences.getGlobal().putInt("question_count", preferences.getGlobal().getInt("question_count", 0) + 1);
        HashSet hashSet = new HashSet(set);
        hashSet.add(questionId);
        preferences.getGlobal().putStringSet("unique_question_ids", hashSet);
    }

    public final void cleanQuestionAnswerMap() {
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("answer_list");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        mmkvMmkvWithID.clearAll();
    }

    public final int getAnonymityLoginTest() {
        return Preferences.INSTANCE.getGlobal().getInt("testAnonymityLogin", 0);
    }

    @Nullable
    public final String getAnonymityUserId() {
        return Preferences.INSTANCE.getGlobal().getString("anonymityUserId");
    }

    @Nullable
    public final SubscriptionInfo getBackendSubscriptionInfo() {
        String string;
        if (!UserManager.INSTANCE.isRealLoggedIn() || (string = ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).getString("backendSubscriptionInfo", "")) == null || string.length() == 0) {
            return null;
        }
        try {
            return (SubscriptionInfo) new Gson().fromJson(string, SubscriptionInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final String getBalance() {
        String string = Preferences.INSTANCE.getCurrent().getString("balanceCount");
        return (string == null || string.length() == 0) ? "0" : string;
    }

    public final int getCoinsCount() {
        return Preferences.INSTANCE.getCurrent().getInt("coinsCount", 0);
    }

    public final int getDiamondRuleConsumCoins() {
        return 10;
    }

    public final int getDiamondRuleConsumScan() {
        return Preferences.INSTANCE.getCurrent().getInt("consumScan", 10);
    }

    public final int getDiamondRuleConsumTutor() {
        return Preferences.INSTANCE.getCurrent().getInt("consumTutor", 3);
    }

    @NotNull
    public final String getFirstInstallTime() {
        Preferences preferences = Preferences.INSTANCE;
        String string = preferences.getGlobal().getString("firstInstallTime");
        if (TextUtils.isEmpty(string)) {
            App.Companion companion = App.INSTANCE;
            String strValueOf = String.valueOf(companion.getInstance().getPackageManager().getPackageInfo(companion.getInstance().getPackageName(), 0).firstInstallTime);
            preferences.getGlobal().putString("firstInstallTime", strValueOf);
            return strValueOf;
        }
        if (string != null) {
            return string;
        }
        String string2 = Thread.currentThread().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final long getFlashDealEndTime() {
        return Preferences.INSTANCE.getCurrent().getLong("flashDealEndTime", 0L);
    }

    public final int getGlobalIsRward() {
        return Preferences.INSTANCE.getGlobal().getInt("isRward", 0);
    }

    public final int getGlobalUniqueQuestionCount() {
        return Preferences.INSTANCE.getGlobal().getInt("question_count", 0);
    }

    @NotNull
    public final Map<String, ProductDetails> getInAppProducts() {
        String string = Preferences.INSTANCE.getCurrentSub().getString("inapp");
        if (TextUtils.isEmpty(string)) {
            return MapsKt.emptyMap();
        }
        try {
            Object objFromJson = new Gson().fromJson(string, new TypeToken<List<? extends ProductDetails>>() { // from class: com.mathsolvenow.panda.app.util.CacheUtil$getInAppProducts$listType$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            List list = (List) objFromJson;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                String productId = ((ProductDetails) obj).getProductId();
                Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
                linkedHashMap.put(productId, obj);
            }
            return linkedHashMap;
        } catch (Exception e) {
            e.printStackTrace();
            return MapsKt.emptyMap();
        }
    }

    public final int getInSolveyDetailCount() {
        return Preferences.INSTANCE.getCurrent().getInt("detailCount", 0);
    }

    public final int getIsRward() {
        return Preferences.INSTANCE.getCurrent().getInt("isRward", 0);
    }

    public final long getLastShowGoodeReviewTime() {
        return Preferences.INSTANCE.getGlobal().getLong("lastShowGoodeReviewTime", -1L);
    }

    public final int getNetEnvironment() {
        return Preferences.INSTANCE.getGlobal().getInt("netEnvironment", -1);
    }

    public final long getQuestionAnswerStartTime(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return a().getOrDefault(id, -1L).longValue();
    }

    public final int getSendFirstSolveState() {
        MMKV mmkvDefaultMMKV = MMKV.defaultMMKV();
        Intrinsics.checkNotNullExpressionValue(mmkvDefaultMMKV, "defaultMMKV(...)");
        return mmkvDefaultMMKV.decodeInt("sendFirstSolveState", 0);
    }

    @NotNull
    public final Map<String, ProductDetails> getSubsProducts() {
        String string = Preferences.INSTANCE.getCurrentSub().getString("subs");
        if (TextUtils.isEmpty(string)) {
            return MapsKt.emptyMap();
        }
        Object objFromJson = new Gson().fromJson(string, new TypeToken<List<? extends ProductDetails>>() { // from class: com.mathsolvenow.panda.app.util.CacheUtil$getSubsProducts$listType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = (List) objFromJson;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            String productId = ((ProductDetails) obj).getProductId();
            Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
            linkedHashMap.put(productId, obj);
        }
        return linkedHashMap;
    }

    public final int getUniqueQuestionCount() {
        return Preferences.INSTANCE.getCurrent().getInt("question_count", 0);
    }

    public final boolean hasFirstUserEarnedReward() {
        return Preferences.INSTANCE.getCurrent().getInt("userEarnedReward", 0) != 0;
    }

    public final boolean isAlreadyCallGPReviewApi() {
        return Preferences.INSTANCE.getGlobal().getBoolean("isAlreadyCallGPReviewApi", false);
    }

    public final boolean isAlreadyFeedback() {
        return Preferences.INSTANCE.getGlobal().getBoolean("isAlreadyFeedback", false);
    }

    public final boolean isAlreadyShowReviewDialog(int type) {
        return Preferences.INSTANCE.getGlobal().getBoolean("isAlreadyShowReviewDialog" + type, false);
    }

    public final boolean isBackendPlusUser(@Nullable SubscriptionInfo backendInfo) {
        return ((backendInfo == null && (backendInfo = getBackendSubscriptionInfo()) == null) || backendInfo.isExpired() || backendInfo.getExpiredTimestamp() <= System.currentTimeMillis()) ? false : true;
    }

    public final boolean isFirst() {
        return Preferences.INSTANCE.getGlobal().getBoolean("firstOpenApp", true);
    }

    public final boolean isFirstInAitutor() {
        return Preferences.INSTANCE.getGlobal().getBoolean("firstOpenAiTutor", true);
    }

    public final boolean isFirstInSolveyDetail() {
        return Preferences.INSTANCE.getCurrent().getInt("detailCount", 0) == 1;
    }

    public final boolean isFirstUserEarnedReward() {
        return Preferences.INSTANCE.getCurrent().getInt("userEarnedReward", 0) == 0;
    }

    public final boolean isGlobalFirstInSolveyDetail() {
        return Preferences.INSTANCE.getGlobal().getInt("detailCount", 0) == 1;
    }

    public final boolean isPlusUser() {
        return isQonversionPlusUser() || isBackendPlusUser$default(this, null, 1, null);
    }

    public final boolean isQonversionPlusUser() {
        MMKVGlobalPreferences mMKVGlobalPreferences = (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID);
        return mMKVGlobalPreferences.getBoolean("qonversionActive", mMKVGlobalPreferences.getBoolean("isPlusUser", false));
    }

    public final boolean isUserHasOpenCoinsMode() {
        return Preferences.INSTANCE.getCurrent().getBoolean("hasOpenCoinsMode", false);
    }

    public final boolean isUserHasPurchase() {
        return Preferences.INSTANCE.getCurrent().getBoolean("hasOpenCoinsMode", false);
    }

    public final boolean isUserOpenFreeMode() {
        return Preferences.INSTANCE.getCurrent().getBoolean("hasOpenFreeMode", false);
    }

    public final void recordInSolveyDetail() {
        Preferences preferences = Preferences.INSTANCE;
        preferences.getCurrent().putInt("detailCount", preferences.getCurrent().getInt("detailCount", 0) + 1);
    }

    public final void recordIsRward(int isRward) {
        Preferences preferences = Preferences.INSTANCE;
        preferences.getCurrent().putInt("isRward", isRward);
        if (preferences.getGlobal().getInt("isRward", 0) == 0) {
            preferences.getGlobal().putInt("isRward", isRward);
        }
    }

    public final void recordUniqueSolveyDetail(@NotNull String questionId) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Preferences preferences = Preferences.INSTANCE;
        Set<String> stringSet = preferences.getCurrent().getStringSet("unique_question_ids", SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        Set set = CollectionsKt.toSet(CollectionsKt.filterNotNull(stringSet));
        if (!set.contains(questionId) && set.size() < 10) {
            preferences.getCurrent().putInt("question_count", preferences.getCurrent().getInt("question_count", 0) + 1);
            HashSet hashSet = new HashSet(set);
            hashSet.add(questionId);
            preferences.getCurrent().putStringSet("unique_question_ids", hashSet);
        }
        b(questionId);
    }

    public final void removeQuestionAnswer(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("answer_list");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        Map<String, Long> mapA = a();
        if (mapA.containsKey(id)) {
            Map mutableMap = MapsKt.toMutableMap(mapA);
            mutableMap.remove(id);
            mmkvMmkvWithID.encode("answer_map", new Gson().toJson(mutableMap));
        }
    }

    public final void setAlreadyFeedback(boolean submit) {
        Preferences.INSTANCE.getGlobal().putBoolean("isAlreadyFeedback", submit);
    }

    public final void setAlreadyShowReviewDialog(int type, boolean isShow) {
        Preferences.INSTANCE.getGlobal().putBoolean("isAlreadyShowReviewDialog" + type, isShow);
    }

    public final void setAnonymityLoginTest(int group) {
        Preferences.INSTANCE.getGlobal().putInt("testAnonymityLogin", group);
    }

    public final void setAnonymityUserId(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Preferences.INSTANCE.getGlobal().putString("anonymityUserId", uid);
    }

    public final void setBackendSubscriptionInfo(@Nullable SubscriptionInfo subscriptionInfo) {
        MMKVGlobalPreferences mMKVGlobalPreferences = (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID);
        boolean z = false;
        if (subscriptionInfo == null) {
            mMKVGlobalPreferences.putBoolean("backendActive", false);
            mMKVGlobalPreferences.remove("backendSubscriptionInfo");
            return;
        }
        mMKVGlobalPreferences.putString("backendSubscriptionInfo", new Gson().toJson(subscriptionInfo));
        if (!subscriptionInfo.isExpired() && subscriptionInfo.getExpiredTimestamp() > System.currentTimeMillis()) {
            z = true;
        }
        mMKVGlobalPreferences.putBoolean("backendActive", z);
    }

    public final void setBalance(@NotNull String count) {
        Intrinsics.checkNotNullParameter(count, "count");
        Preferences.INSTANCE.getCurrent().putString("balanceCount", count);
        AppKt.getAppViewModel().getBalanceCount().postValue(count);
    }

    public final void setCallGPReviewApi(boolean isCall) {
        Preferences.INSTANCE.getGlobal().putBoolean("isAlreadyCallGPReviewApi", isCall);
    }

    public final void setCoinsCount(int count) {
        Preferences.INSTANCE.getCurrent().putInt("coinsCount", count);
        AppKt.getAppViewModel().getCoinsCount().postValue(Integer.valueOf(count));
    }

    public final void setDiamondRuleConsumCoins(int count) {
        Preferences.INSTANCE.getCurrent().putInt("consumCoins", count);
    }

    public final void setDiamondRuleConsumScan(int count) {
        Preferences.INSTANCE.getCurrent().putInt("consumScan", count);
    }

    public final void setDiamondRuleConsumTutor(int count) {
        Preferences.INSTANCE.getCurrent().putInt("consumTutor", count);
    }

    public final void setFirst(boolean first) {
        Preferences.INSTANCE.getGlobal().putBoolean("firstOpenApp", first);
    }

    public final void setFirstInAitutor(boolean first) {
        Preferences.INSTANCE.getGlobal().putBoolean("firstOpenAiTutor", first);
    }

    public final void setFlashDealEndTime(long endTime) {
        Preferences.INSTANCE.getCurrent().putLong("flashDealEndTime", endTime);
    }

    public final void setInAppProducts(@NotNull List<ProductDetails> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        if (products.isEmpty()) {
            Preferences.INSTANCE.getCurrentSub().putString("inapp", new Gson().toJson(CollectionsKt.emptyList()));
        } else {
            Preferences.INSTANCE.getCurrentSub().putString("inapp", new Gson().toJson(products));
        }
    }

    public final void setIsPlusUser(boolean isPlusUser) {
        MMKVGlobalPreferences mMKVGlobalPreferences = (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID);
        mMKVGlobalPreferences.putBoolean("isPlusUser", isPlusUser);
        mMKVGlobalPreferences.putBoolean("qonversionActive", isPlusUser);
    }

    public final void setLastShowGoodeReviewTime(long time) {
        Preferences.INSTANCE.getGlobal().putLong("lastShowGoodeReviewTime", time);
    }

    public final void setNetEnvironment(int type) {
        Preferences.INSTANCE.getGlobal().putInt("netEnvironment", type);
    }

    public final void setSubsProducts(@NotNull List<ProductDetails> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        if (products.isEmpty()) {
            Preferences.INSTANCE.getCurrentSub().putString("subs", new Gson().toJson(CollectionsKt.emptyList()));
        } else {
            Preferences.INSTANCE.getCurrentSub().putString("subs", new Gson().toJson(products));
        }
    }

    public final void setUserEarnedReward() {
        Preferences.INSTANCE.getCurrent().putInt("userEarnedReward", 1);
    }

    public final void setUserHasOpenCoinsMode(boolean hasOpenCoinsMode) {
        Preferences.INSTANCE.getCurrent().putBoolean("hasOpenCoinsMode", hasOpenCoinsMode);
        AppKt.getAppViewModel().isUserHasOpenCoinsMode().postValue(Boolean.valueOf(hasOpenCoinsMode));
    }

    public final void setUserHasPurchase(boolean hasPurchase) {
        Preferences.INSTANCE.getCurrent().putBoolean("userHasPurchase", hasPurchase);
        if (hasPurchase) {
            return;
        }
        setUserOpenFreeMode(true);
    }

    public final void setUserOpenFreeMode(boolean freeMode) {
        Preferences.INSTANCE.getCurrent().putBoolean("hasOpenFreeMode", freeMode);
        AppKt.getAppViewModel().isUserHasOpenFreeMode().postValue(Boolean.valueOf(freeMode));
    }

    public final void updateSendFirstSolveState(int state) {
        MMKV mmkvDefaultMMKV = MMKV.defaultMMKV();
        Intrinsics.checkNotNullExpressionValue(mmkvDefaultMMKV, "defaultMMKV(...)");
        mmkvDefaultMMKV.encode("sendFirstSolveState", state);
    }
}
