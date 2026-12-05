package io.cloudx.sdk.internal.tracker;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider;
import io.cloudx.sdk.internal.privacy.PrivacyService;
import io.cloudx.sdk.internal.state.SdkKeyValueState;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TrackingFieldResolver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000fJ\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000fJ\u001e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003J\u001a\u0010\"\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003J\u0018\u0010$\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020\u0003H\u0002J$\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003J\u0012\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00190\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "", JsonStorageKeyNames.SESSION_ID_KEY, "", "sdkVersion", "pluginVersion", "deviceTypeName", "deviceTypeCode", "", "abTestGroup", "appBundleProvider", "Lkotlin/Function0;", "tracking", "", "configDataMap", "Lorg/json/JSONObject;", "hashedGeoIp", "privacyService", "Lio/cloudx/sdk/internal/privacy/PrivacyService;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lorg/json/JSONObject;Ljava/lang/String;Lio/cloudx/sdk/internal/privacy/PrivacyService;)V", "requestDataMap", "Ljava/util/concurrent/ConcurrentHashMap;", "responseDataMap", "sdkMap", "", "setRequestData", "", "auctionId", "json", "setResponseData", "setSdkParam", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "buildPayload", "bidId", "resolveNestedField", "path", "resolveField", "field", "handleIfaField", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackingFieldResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackingFieldResolver.kt\nio/cloudx/sdk/internal/tracker/TrackingFieldResolver\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,192:1\n72#2,2:193\n1#3:195\n1563#4:196\n1634#4,3:197\n1563#4:200\n1634#4,3:201\n295#4,2:204\n183#5,2:206\n*S KotlinDebug\n*F\n+ 1 TrackingFieldResolver.kt\nio/cloudx/sdk/internal/tracker/TrackingFieldResolver\n*L\n38#1:193,2\n38#1:195\n43#1:196\n43#1:197,3\n63#1:200\n63#1:201,3\n64#1:204,2\n107#1:206,2\n*E\n"})
public final class TrackingFieldResolver {

    @NotNull
    private static final String SDK_PARAM_ABTEST_GROUP = "sdk.testGroupName";

    @NotNull
    private static final String SDK_PARAM_APP_BUNDLE = "sdk.app.bundle";

    @NotNull
    public static final String SDK_PARAM_CUSTOM_DATA = "sdk.customData";

    @NotNull
    private static final String SDK_PARAM_DEVICE_TYPE_CODE = "sdk.deviceTypeCode";

    @NotNull
    private static final String SDK_PARAM_DEVICE_TYPE_NAME = "sdk.deviceTypeName";

    @NotNull
    private static final String SDK_PARAM_IFA = "sdk.ifa";

    @NotNull
    public static final String SDK_PARAM_PLACEMENT = "sdk.placement";

    @NotNull
    private static final String SDK_PARAM_PLUGIN_VERSION = "sdk.pluginVersion";

    @NotNull
    public static final String SDK_PARAM_RESPONSE_IN_MILLIS = "sdk.responseTimeMillis";

    @NotNull
    private static final String SDK_PARAM_SDK_VERSION = "sdk.releaseVersion";

    @NotNull
    private static final String SDK_PARAM_SESSION_ID = "sdk.sessionId";

    @NotNull
    private final String abTestGroup;

    @NotNull
    private final Function0<String> appBundleProvider;

    @NotNull
    private final JSONObject configDataMap;
    private final int deviceTypeCode;

    @NotNull
    private final String deviceTypeName;

    @Nullable
    private final String hashedGeoIp;

    @Nullable
    private final String pluginVersion;

    @NotNull
    private final PrivacyService privacyService;

    @NotNull
    private final ConcurrentHashMap<String, JSONObject> requestDataMap;

    @NotNull
    private final ConcurrentHashMap<String, JSONObject> responseDataMap;

    @NotNull
    private final ConcurrentHashMap<String, Map<String, String>> sdkMap;

    @NotNull
    private final String sdkVersion;

    @NotNull
    private final String sessionId;

    @NotNull
    private final List<String> tracking;

    public TrackingFieldResolver(@NotNull String sessionId, @NotNull String sdkVersion, @Nullable String str, @NotNull String deviceTypeName, int i, @NotNull String abTestGroup, @NotNull Function0<String> appBundleProvider, @NotNull List<String> tracking, @NotNull JSONObject configDataMap, @Nullable String str2, @NotNull PrivacyService privacyService) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(deviceTypeName, "deviceTypeName");
        Intrinsics.checkNotNullParameter(abTestGroup, "abTestGroup");
        Intrinsics.checkNotNullParameter(appBundleProvider, "appBundleProvider");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(configDataMap, "configDataMap");
        Intrinsics.checkNotNullParameter(privacyService, "privacyService");
        this.sessionId = sessionId;
        this.sdkVersion = sdkVersion;
        this.pluginVersion = str;
        this.deviceTypeName = deviceTypeName;
        this.deviceTypeCode = i;
        this.abTestGroup = abTestGroup;
        this.appBundleProvider = appBundleProvider;
        this.tracking = tracking;
        this.configDataMap = configDataMap;
        this.hashedGeoIp = str2;
        this.privacyService = privacyService;
        this.requestDataMap = new ConcurrentHashMap<>();
        this.responseDataMap = new ConcurrentHashMap<>();
        this.sdkMap = new ConcurrentHashMap<>();
    }

    public static /* synthetic */ String buildPayload$default(TrackingFieldResolver trackingFieldResolver, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return trackingFieldResolver.buildPayload(str, str2);
    }

    private final String handleIfaField(String auctionId) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (this.privacyService.shouldClearPersonalData()) {
            return AdvertisingIdProvider.ANONYMOUS_ADVERTISING_ID;
        }
        JSONObject jSONObject = this.requestDataMap.get(auctionId);
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("device")) != null && jSONObjectOptJSONObject2.optInt("dnt") == 1) {
            String hashedUserId = SdkKeyValueState.INSTANCE.getHashedUserId();
            if (hashedUserId == null) {
                hashedUserId = "";
            }
            return !StringsKt.isBlank(hashedUserId) ? hashedUserId : this.hashedGeoIp;
        }
        JSONObject jSONObject2 = this.requestDataMap.get(auctionId);
        if (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("device")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("ifa");
    }

    public static /* synthetic */ Object resolveField$default(TrackingFieldResolver trackingFieldResolver, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return trackingFieldResolver.resolveField(str, str2, str3);
    }

    private static final String resolveField$expandTemplate(Regex regex, final TrackingFieldResolver trackingFieldResolver, final String str, final String str2, String str3) {
        return regex.replace(str3, new Function1() { // from class: io.cloudx.sdk.internal.tracker.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackingFieldResolver.resolveField$expandTemplate$lambda$4(this.a, str, str2, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveField$expandTemplate$lambda$4(TrackingFieldResolver trackingFieldResolver, String str, String str2, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Object objResolveField = trackingFieldResolver.resolveField(str, (String) m.getGroupValues().get(1), str2);
        String string = objResolveField != null ? objResolveField.toString() : null;
        return string == null ? "" : string;
    }

    private final Object resolveNestedField(Object obj, String str) {
        JSONArray jSONArrayOptJSONArray;
        Object next;
        for (String str2 : StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, (Object) null)) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("^(\\w+)\\[(\\w+)=(.+)]$"), str2, 0, 2, (Object) null);
            if (matchResultFind$default != null) {
                String str3 = (String) matchResultFind$default.getGroupValues().get(1);
                String str4 = (String) matchResultFind$default.getGroupValues().get(2);
                String str5 = (String) matchResultFind$default.getGroupValues().get(3);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(str3)) != null) {
                    IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                    Iterator<Integer> it = intRangeUntil.iterator();
                    while (it.hasNext()) {
                        arrayList.add(jSONArrayOptJSONArray.getJSONObject(((IntIterator) it).nextInt()));
                    }
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((JSONObject) next).optString(str4), str5));
                    obj = (JSONObject) next;
                    if (obj == null) {
                    }
                }
                return null;
            }
            while (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray.length() <= 0) {
                    return null;
                }
                obj = jSONArray.opt(0);
            }
            JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject2 == null || (obj = jSONObject2.opt(str2)) == null) {
                return null;
            }
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        JSONArray jSONArray2 = (JSONArray) obj;
        if (jSONArray2.length() > 0) {
            return jSONArray2.opt(0);
        }
        return null;
    }

    @NotNull
    public final String buildPayload(@NotNull String auctionId, @Nullable String bidId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        List<String> list = this.tracking;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object objResolveField = resolveField(auctionId, (String) it.next(), bidId);
            String string = objResolveField != null ? objResolveField.toString() : null;
            if (string == null) {
                string = "";
            }
            arrayList.add(UtilsKt.escapeSemicolons(string));
        }
        return CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public final Object resolveField(@NotNull String auctionId, @NotNull String field, @Nullable String bidId) {
        JSONObject jSONObject;
        String str;
        String str2;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        Object next;
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(field, "field");
        Regex regex = new Regex("\\$\\{([^}]+)\\}");
        if (StringsKt.startsWith$default(field, "bid.", false, 2, (Object) null)) {
            if (bidId == null || (jSONObject2 = this.responseDataMap.get(auctionId)) == null || (jSONArrayOptJSONArray = jSONObject2.optJSONArray("seatbid")) == null) {
                return null;
            }
            Iterator it = SequencesKt.sequence(new TrackingFieldResolver$resolveField$bidObj$1(jSONArrayOptJSONArray, null)).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((JSONObject) next).optString("id"), bidId));
            JSONObject jSONObject3 = (JSONObject) next;
            if (jSONObject3 == null) {
                return null;
            }
            return resolveNestedField(jSONObject3, resolveField$expandTemplate(regex, this, auctionId, bidId, StringsKt.removePrefix(field, "bid.")));
        }
        if (StringsKt.startsWith$default(field, "bidRequest.", false, 2, (Object) null)) {
            JSONObject jSONObject4 = this.requestDataMap.get(auctionId);
            if (jSONObject4 == null) {
                return null;
            }
            return resolveNestedField(jSONObject4, resolveField$expandTemplate(regex, this, auctionId, bidId, StringsKt.removePrefix(field, "bidRequest.")));
        }
        if (StringsKt.startsWith$default(field, "config.", false, 2, (Object) null)) {
            return resolveNestedField(this.configDataMap, resolveField$expandTemplate(regex, this, auctionId, bidId, StringsKt.removePrefix(field, "config.")));
        }
        if (!StringsKt.startsWith$default(field, "sdk.", false, 2, (Object) null)) {
            if (!StringsKt.startsWith$default(field, "bidResponse.", false, 2, (Object) null) || (jSONObject = this.responseDataMap.get(auctionId)) == null) {
                return null;
            }
            return resolveNestedField(jSONObject, resolveField$expandTemplate(regex, this, auctionId, bidId, StringsKt.removePrefix(field, "bidResponse.")));
        }
        switch (field.hashCode()) {
            case -2021660923:
                if (field.equals(SDK_PARAM_SDK_VERSION)) {
                    return this.sdkVersion;
                }
                break;
            case -1448198365:
                if (field.equals(SDK_PARAM_APP_BUNDLE)) {
                    return this.appBundleProvider.invoke();
                }
                break;
            case -1310219727:
                if (field.equals(SDK_PARAM_PLACEMENT)) {
                    Map<String, String> map = this.sdkMap.get(auctionId);
                    if (map == null || (str = map.get(field)) == null) {
                        return null;
                    }
                    return UtilsKt.encodeBase64(str);
                }
                break;
            case 37056753:
                if (field.equals(SDK_PARAM_DEVICE_TYPE_CODE)) {
                    return Integer.valueOf(this.deviceTypeCode);
                }
                break;
            case 37371279:
                if (field.equals(SDK_PARAM_DEVICE_TYPE_NAME)) {
                    return this.deviceTypeName;
                }
                break;
            case 1004153071:
                if (field.equals(SDK_PARAM_CUSTOM_DATA)) {
                    Map<String, String> map2 = this.sdkMap.get(auctionId);
                    if (map2 == null || (str2 = map2.get(field)) == null) {
                        return null;
                    }
                    return UtilsKt.encodeBase64(str2);
                }
                break;
            case 1297905284:
                if (field.equals(SDK_PARAM_ABTEST_GROUP)) {
                    return this.abTestGroup;
                }
                break;
            case 1462787953:
                if (field.equals(SDK_PARAM_PLUGIN_VERSION)) {
                    return this.pluginVersion;
                }
                break;
            case 1799605661:
                if (field.equals(SDK_PARAM_SESSION_ID)) {
                    return this.sessionId;
                }
                break;
            case 1946914608:
                if (field.equals(SDK_PARAM_IFA)) {
                    return handleIfaField(auctionId);
                }
                break;
        }
        Map<String, String> map3 = this.sdkMap.get(auctionId);
        if (map3 != null) {
            return map3.get(field);
        }
        return null;
    }

    public final void setRequestData(@NotNull String auctionId, @NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(json, "json");
        this.requestDataMap.put(auctionId, json);
    }

    public final void setResponseData(@NotNull String auctionId, @NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(json, "json");
        this.responseDataMap.put(auctionId, json);
    }

    public final void setSdkParam(@NotNull String auctionId, @NotNull String key, @NotNull String value) {
        Map<String, String> mapPutIfAbsent;
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.sdkMap;
        Map<String, String> linkedHashMap = concurrentHashMap.get(auctionId);
        if (linkedHashMap == null && (mapPutIfAbsent = concurrentHashMap.putIfAbsent(auctionId, (linkedHashMap = new LinkedHashMap<>()))) != null) {
            linkedHashMap = mapPutIfAbsent;
        }
        Map<String, String> map = linkedHashMap;
        Intrinsics.checkNotNull(map);
        map.put(key, value);
    }

    public /* synthetic */ TrackingFieldResolver(String str, String str2, String str3, String str4, int i, String str5, Function0 function0, List list, JSONObject jSONObject, String str6, PrivacyService privacyService, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, str5, function0, list, jSONObject, (i2 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, privacyService);
    }
}
