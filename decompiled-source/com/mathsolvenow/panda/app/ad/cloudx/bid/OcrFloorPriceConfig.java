package com.mathsolvenow.panda.app.ad.cloudx.bid;

import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: OcrFloorPriceConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR'\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010*\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u001dR\u0014\u0010+\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104¨\u00067"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig;", "", "<init>", "()V", "", "reload", "", "adUnitId", "", "estimateAdmobEcpm", "(Ljava/lang/String;)D", "getCloudxFloor", "()D", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig$Tier;", "getCurrentTier", "()Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig$Tier;", "floor", "", "selectAdmobAdUnitIds", "(Ljava/lang/Double;)Ljava/util/List;", "e", "country", "j", "(Ljava/lang/String;)V", "tier", "g", "(Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig$Tier;)D", "h", "f", "()Ljava/lang/String;", "", "a", "Lkotlin/Lazy;", "i", "()Ljava/util/Map;", "LOGICAL_KEY_TO_AD_UNIT_ID", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "DEFAULT_T0_COUNTRIES", "c", "getFALLBACK_AD_UNIT_ID", "FALLBACK_AD_UNIT_ID", "FALLBACK_ESTIMATE_ECPM", "D", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Map;", "admobPriceTable", "cloudxFloor", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig$Tier;", "currentTier", "", "Z", "initialized", "Tier", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrFloorPriceConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrFloorPriceConfig.kt\ncom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,315:1\n1617#2,9:316\n1869#2:325\n1870#2:327\n1626#2:328\n1563#2:329\n1634#2,3:330\n1563#2:333\n1634#2,3:334\n1068#2:337\n1563#2:338\n1634#2,3:339\n388#2,7:342\n1563#2:349\n1634#2,3:350\n1#3:326\n*S KotlinDebug\n*F\n+ 1 OcrFloorPriceConfig.kt\ncom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig\n*L\n145#1:316,9\n145#1:325\n145#1:327\n145#1:328\n149#1:329\n149#1:330,3\n196#1:333\n196#1:334,3\n297#1:337\n299#1:338\n299#1:339,3\n300#1:342,7\n302#1:349\n302#1:350,3\n145#1:326\n*E\n"})
public final class OcrFloorPriceConfig {
    public static final double FALLBACK_ESTIMATE_ECPM = 1.0d;

    @NotNull
    public static final OcrFloorPriceConfig INSTANCE = new OcrFloorPriceConfig();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy LOGICAL_KEY_TO_AD_UNIT_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.n
        public final Object invoke() {
            return OcrFloorPriceConfig.d();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> DEFAULT_T0_COUNTRIES = SetsKt.setOf(new String[]{"US", "CA", "GB", "AU", "NZ", "JP", "KR", "SG", "AE"});

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy FALLBACK_AD_UNIT_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.o
        public final Object invoke() {
            return OcrFloorPriceConfig.c();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static Map<String, Double> admobPriceTable = MapsKt.emptyMap();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static double cloudxFloor = 8.0d;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static Tier currentTier = Tier.T2;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static volatile boolean initialized;

    /* JADX INFO: compiled from: OcrFloorPriceConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/OcrFloorPriceConfig$Tier;", "", "<init>", "(Ljava/lang/String;I)V", "T0", "T2", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Tier {
        T0,
        T2;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Tier> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: OcrFloorPriceConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Tier.values().length];
            try {
                iArr[Tier.T0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Tier.T2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String c() {
        return AdUnitIds.INSTANCE.getINTERSTITIALS_AD_ID();
    }

    public static final Map d() {
        AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("OCR_A1", adUnitIds.getOCR_A1()), TuplesKt.to("OCR_B1", adUnitIds.getOCR_B1()), TuplesKt.to("OCR_A3", adUnitIds.getOCR_A3()), TuplesKt.to("OCR_B2", adUnitIds.getOCR_B2()), TuplesKt.to("OCR_A5", adUnitIds.getOCR_A5())});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        Map<String, Double> mapMapOf;
        String strF = f();
        Set<String> set = DEFAULT_T0_COUNTRIES;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            arrayList.add(upperCase);
        }
        String upperCase2 = strF.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        Tier tier = arrayList.contains(upperCase2) ? Tier.T0 : Tier.T2;
        currentTier = tier;
        int i = WhenMappings.$EnumSwitchMapping$0[tier.ordinal()];
        if (i == 1) {
            AdUnitIds adUnitIds = AdUnitIds.INSTANCE;
            mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(adUnitIds.getOCR_A1(), Double.valueOf(50.0d)), TuplesKt.to(adUnitIds.getOCR_B1(), Double.valueOf(30.0d)), TuplesKt.to(adUnitIds.getOCR_A3(), Double.valueOf(15.0d)), TuplesKt.to(adUnitIds.getOCR_B2(), Double.valueOf(8.0d)), TuplesKt.to(adUnitIds.getOCR_A5(), Double.valueOf(5.0d))});
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            AdUnitIds adUnitIds2 = AdUnitIds.INSTANCE;
            mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(adUnitIds2.getOCR_A1(), Double.valueOf(20.0d)), TuplesKt.to(adUnitIds2.getOCR_B1(), Double.valueOf(10.0d)), TuplesKt.to(adUnitIds2.getOCR_A3(), Double.valueOf(6.0d)), TuplesKt.to(adUnitIds2.getOCR_B2(), Double.valueOf(3.0d)), TuplesKt.to(adUnitIds2.getOCR_A5(), Double.valueOf(2.0d))});
        }
        admobPriceTable = mapMapOf;
        cloudxFloor = g(currentTier);
        initialized = true;
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "applyDefault country=" + strF + " tier=" + currentTier + " cloudx_floor=" + cloudxFloor);
        j(strF);
    }

    public final double estimateAdmobEcpm(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        h();
        Double d = admobPriceTable.get(adUnitId);
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public final String f() {
        UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
        String countryCode = userInfoData != null ? userInfoData.getCountryCode() : null;
        return (countryCode == null || StringsKt.isBlank(countryCode)) ? DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext()) : countryCode;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final double g(Tier tier) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[tier.ordinal()];
        if (i == 1) {
            return 20.0d;
        }
        if (i == 2) {
            return 8.0d;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final double getCloudxFloor() throws NoWhenBranchMatchedException {
        h();
        return cloudxFloor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Tier getCurrentTier() throws NoWhenBranchMatchedException {
        h();
        return currentTier;
    }

    @NotNull
    public final String getFALLBACK_AD_UNIT_ID() {
        return (String) FALLBACK_AD_UNIT_ID.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        if (initialized) {
            return;
        }
        reload();
    }

    public final Map<String, String> i() {
        return (Map) LOGICAL_KEY_TO_AD_UNIT_ID.getValue();
    }

    public final void j(String country) {
        IPreferences global = Preferences.INSTANCE.getGlobal();
        String string = global.getString("cxbid_ocr_last_reported_tier", null);
        if (Intrinsics.areEqual(string, currentTier.name())) {
            return;
        }
        global.putString("cxbid_ocr_last_reported_tier", currentTier.name());
        FirebaseLogger.INSTANCE.logEvent("ads_user_tier_assigned", MapsKt.mapOf(new Pair[]{TuplesKt.to(BidSession.PARAMS_COUNTRY_TIER, currentTier.name()), TuplesKt.to("country_code", country), TuplesKt.to("cloudx_floor", Double.valueOf(cloudxFloor))}));
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "上报 ads_user_tier_assigned tier=" + currentTier + " country=" + country + " (last=" + string + ")");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void reload() throws NoWhenBranchMatchedException {
        Set<String> set;
        Map<String, Double> mapEmptyMap;
        try {
            String string = FirebaseConfigManager.INSTANCE.getString("ocr_floor_price_v1");
            if (StringsKt.isBlank(string)) {
                LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "Remote Config ocr_floor_price_v1 为空，使用代码默认值");
                e();
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("t0_countries");
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList();
                IntIterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    String strOptString = jSONArrayOptJSONArray.optString(it.nextInt());
                    if (strOptString != null) {
                        arrayList.add(strOptString);
                    }
                }
                set = CollectionsKt.toSet(arrayList);
            } else {
                set = DEFAULT_T0_COUNTRIES;
            }
            String strF = f();
            Set<String> set2 = set;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it2 = set2.iterator();
            while (it2.hasNext()) {
                String upperCase = ((String) it2.next()).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                arrayList2.add(upperCase);
            }
            String upperCase2 = strF.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            currentTier = arrayList2.contains(upperCase2) ? Tier.T0 : Tier.T2;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tiers");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(currentTier.name()) : null;
            if (jSONObjectOptJSONObject2 == null) {
                LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "Remote Config 缺失 tier " + currentTier + "，使用代码默认值");
                e();
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("admob");
            if (jSONObjectOptJSONObject3 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String str = i().get(next);
                    if (str == null) {
                        LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "Remote Config 出现未知逻辑 key=" + next + "，跳过");
                    } else {
                        linkedHashMap.put(str, Double.valueOf(jSONObjectOptJSONObject3.optDouble(next, 0.0d)));
                    }
                }
                mapEmptyMap = MapsKt.toMap(linkedHashMap);
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            admobPriceTable = mapEmptyMap;
            cloudxFloor = jSONObjectOptJSONObject2.optDouble("cloudx_floor", g(currentTier));
            initialized = true;
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "Remote Config 解析完成 country=" + strF + " tier=" + currentTier + " admob.size=" + admobPriceTable.size() + " cloudx_floor=" + cloudxFloor);
            j(strF);
        } catch (Throwable th) {
            LogUtils.INSTANCE.debugInfo("广告服务-CXbid-FloorConfig", "Remote Config 解析异常 " + th.getMessage() + "，使用代码默认值");
            e();
        }
    }

    @NotNull
    public final List<String> selectAdmobAdUnitIds(@Nullable Double floor) {
        int iNextIndex;
        h();
        List listSortedWith = CollectionsKt.sortedWith(admobPriceTable.entrySet(), new Comparator() { // from class: com.mathsolvenow.panda.app.ad.cloudx.bid.OcrFloorPriceConfig$selectAdmobAdUnitIds$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Map.Entry) t2).getValue(), (Double) ((Map.Entry) t).getValue());
            }
        });
        if (listSortedWith.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (floor == null) {
            List list = listSortedWith;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getKey());
            }
            return arrayList;
        }
        ListIterator listIterator = listSortedWith.listIterator(listSortedWith.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (((Number) ((Map.Entry) listIterator.previous()).getValue()).doubleValue() >= floor.doubleValue()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        List listTake = CollectionsKt.take(listSortedWith, RangesKt.coerceAtMost(iNextIndex + 2, listSortedWith.size()));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it2 = listTake.iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
        }
        return arrayList2;
    }
}
