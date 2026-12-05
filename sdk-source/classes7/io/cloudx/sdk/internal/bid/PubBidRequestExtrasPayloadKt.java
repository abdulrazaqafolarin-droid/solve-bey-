package io.cloudx.sdk.internal.bid;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PubBidRequestExtrasPayload.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0011\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "Lio/cloudx/sdk/CloudXLogger;", "logger", "coercePubBidRequestExtra", "(Ljava/lang/String;Ljava/lang/Object;Lio/cloudx/sdk/CloudXLogger;)Ljava/lang/Object;", "", HandleInvocationsFromAdViewer.KEY_EXTRAS, "Lorg/json/JSONObject;", "toPubBidRequestExtrasJson", "(Ljava/util/Map;)Lorg/json/JSONObject;", "path", "e", "(Ljava/lang/Object;Ljava/lang/String;Lio/cloudx/sdk/CloudXLogger;)Ljava/lang/Object;", "map", "d", "(Ljava/util/Map;Ljava/lang/String;Lio/cloudx/sdk/CloudXLogger;)Lorg/json/JSONObject;", "", "items", "Lorg/json/JSONArray;", "c", "(Ljava/lang/Iterable;Ljava/lang/String;Lio/cloudx/sdk/CloudXLogger;)Lorg/json/JSONArray;", "", "a", "(Ljava/lang/Object;)Ljava/lang/Double;", "", "b", "(Ljava/lang/Object;)Ljava/util/List;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPubBidRequestExtrasPayload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PubBidRequestExtrasPayload.kt\nio/cloudx/sdk/internal/bid/PubBidRequestExtrasPayloadKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n1#2:152\n216#3,2:153\n216#3,2:155\n1878#4,3:157\n1563#4:160\n1634#4,3:161\n*S KotlinDebug\n*F\n+ 1 PubBidRequestExtrasPayload.kt\nio/cloudx/sdk/internal/bid/PubBidRequestExtrasPayloadKt\n*L\n51#1:153,2\n89#1:155,2\n104#1:157,3\n146#1:160\n146#1:161,3\n*E\n"})
public final class PubBidRequestExtrasPayloadKt {
    public static final Double a(Object obj) {
        Double doubleOrNull;
        if (obj instanceof Number) {
            doubleOrNull = Double.valueOf(((Number) obj).doubleValue());
        } else {
            doubleOrNull = obj instanceof String ? StringsKt.toDoubleOrNull(StringsKt.trim((String) obj).toString()) : null;
        }
        if (doubleOrNull == null) {
            return null;
        }
        double dDoubleValue = doubleOrNull.doubleValue();
        if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue < 0.0d) {
            return null;
        }
        return doubleOrNull;
    }

    public static final List<Double> b(Object obj) {
        Object objM282constructorimpl;
        List list;
        Double dA;
        if (obj instanceof Iterable) {
            list = CollectionsKt.toList((Iterable) obj);
        } else if (obj instanceof Object[]) {
            list = ArraysKt.toList((Object[]) obj);
        } else if (obj instanceof double[]) {
            list = ArraysKt.toList((double[]) obj);
        } else if (obj instanceof float[]) {
            list = ArraysKt.toList((float[]) obj);
        } else if (obj instanceof int[]) {
            list = ArraysKt.toList((int[]) obj);
        } else {
            if (!(obj instanceof long[])) {
                if (obj instanceof String) {
                    String string = StringsKt.trim((String) obj).toString();
                    if (string.length() == 0) {
                        return null;
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        JSONArray jSONArray = new JSONArray(string);
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            arrayList.add(jSONArray.get(i));
                        }
                        objM282constructorimpl = Result.m282constructorimpl(arrayList);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m285exceptionOrNullimpl(objM282constructorimpl) == null) {
                        list = (List) objM282constructorimpl;
                    }
                }
                return null;
            }
            list = ArraysKt.toList((long[]) obj);
        }
        if (list.isEmpty()) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Object obj2 : list2) {
            if (obj2 == null || (dA = a(obj2)) == null) {
                return null;
            }
            arrayList2.add(dA);
        }
        return arrayList2;
    }

    public static final JSONArray c(Iterable<?> iterable, String str, CloudXLogger cloudXLogger) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Object objE = e(obj, str + '[' + i + ']', cloudXLogger);
            if (objE == null) {
                CloudXLogger.DefaultImpls.w$default(cloudXLogger, "Discarding " + str + ": element at index " + i + " is unsupported", null, 2, null);
                return null;
            }
            jSONArray.put(objE);
            i = i2;
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    @Nullable
    public static final Object coercePubBidRequestExtra(@NotNull String key, @NotNull Object value, @NotNull CloudXLogger logger) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (Intrinsics.areEqual(key, "minFloor")) {
            Double dA = a(value);
            if (dA != null) {
                return dA;
            }
            CloudXLogger.DefaultImpls.w$default(logger, "Dropped invalid minFloor value: " + value, null, 2, null);
            return dA;
        }
        if (!Intrinsics.areEqual(key, "minFloors")) {
            return e(value, "local_extra_parameters." + key, logger);
        }
        List<Double> listB = b(value);
        JSONArray jSONArray = listB != null ? new JSONArray((Collection) listB) : null;
        if (jSONArray != null) {
            return jSONArray;
        }
        CloudXLogger.DefaultImpls.w$default(logger, "Dropped invalid minFloors value: " + value, null, 2, null);
        return jSONArray;
    }

    public static final JSONObject d(Map<?, ?> map, String str, CloudXLogger cloudXLogger) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str2 = key instanceof String ? (String) key : null;
            if (str2 == null) {
                CloudXLogger.DefaultImpls.w$default(cloudXLogger, "Dropped " + str + " entry with non-string key: " + key, null, 2, null);
            } else {
                Object objE = e(value, str + '.' + str2, cloudXLogger);
                if (objE != null) {
                    jSONObject.put(str2, objE);
                }
            }
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }

    public static final Object e(Object obj, String str, CloudXLogger cloudXLogger) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                Number number = (Number) obj;
                if (Math.abs(number.doubleValue()) <= Double.MAX_VALUE) {
                    return (Double) obj;
                }
                CloudXLogger.DefaultImpls.w$default(cloudXLogger, "Dropped " + str + ": non-finite Double (" + number.doubleValue() + ") not permitted in JSON", null, 2, null);
            } else if (obj instanceof Float) {
                Number number2 = (Number) obj;
                if (Math.abs(number2.floatValue()) <= Float.MAX_VALUE) {
                    return (Float) obj;
                }
                CloudXLogger.DefaultImpls.w$default(cloudXLogger, "Dropped " + str + ": non-finite Float (" + number2.floatValue() + ") not permitted in JSON", null, 2, null);
            } else {
                if ((obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean)) {
                    return obj;
                }
                if (obj instanceof Map) {
                    return d((Map) obj, str, cloudXLogger);
                }
                if (obj instanceof Iterable) {
                    return c((Iterable) obj, str, cloudXLogger);
                }
                if (obj instanceof Object[]) {
                    return c(ArraysKt.asList((Object[]) obj), str, cloudXLogger);
                }
                if (obj instanceof double[]) {
                    return c(ArraysKt.toList((double[]) obj), str, cloudXLogger);
                }
                if (obj instanceof float[]) {
                    return c(ArraysKt.toList((float[]) obj), str, cloudXLogger);
                }
                if (obj instanceof int[]) {
                    return c(ArraysKt.toList((int[]) obj), str, cloudXLogger);
                }
                if (obj instanceof long[]) {
                    return c(ArraysKt.toList((long[]) obj), str, cloudXLogger);
                }
                CloudXLogger.DefaultImpls.w$default(cloudXLogger, "Dropped " + str + " of unsupported type " + obj.getClass().getSimpleName(), null, 2, null);
            }
        }
        return null;
    }

    @Nullable
    public static final JSONObject toPubBidRequestExtrasJson(@NotNull Map<String, ? extends Object> extras) throws JSONException {
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (extras.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends Object> entry : extras.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }
}
