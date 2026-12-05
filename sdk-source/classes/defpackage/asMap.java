package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: ObjectExtKt, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ObjectExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a,\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0003*\u0002H\u0004H\u0086\b¢\u0006\u0002\u0010\u0005\u001a*\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0003*\u0002H\u0004H\u0086\b¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0004*\u0002H\u0004¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"asMap", "", "", "", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Object;)Ljava/util/Map;", "asMapValueNotNull", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectExt.kt\nObjectExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,21:1\n1202#2,2:22\n1230#2,4:24\n1279#2,2:28\n1293#2,4:30\n1202#2,2:34\n1230#2,4:36\n1246#2,4:49\n503#3,7:40\n462#3:47\n412#3:48\n*S KotlinDebug\n*F\n+ 1 ObjectExt.kt\nObjectExtKt\n*L\n9#1:22,2\n9#1:24,4\n10#1:28,2\n10#1:30,4\n14#1:34,2\n14#1:36,4\n15#1:49,4\n15#1:40,7\n15#1:47\n15#1:48\n*E\n"})
public final class asMap {
    public static final /* synthetic */ <T> Map<String, Object> asMap(T t) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        Collection memberProperties = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(Object.class));
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(memberProperties, 10)), 16));
        for (T t2 : memberProperties) {
            linkedHashMap.put(((KProperty1) t2).getName(), t2);
        }
        Set setKeySet = linkedHashMap.keySet();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setKeySet, 10)), 16));
        for (Object obj : setKeySet) {
            KProperty1 kProperty1 = (KProperty1) linkedHashMap.get((String) obj);
            linkedHashMap2.put(obj, kProperty1 != null ? kProperty1.get(t) : null);
        }
        return linkedHashMap2;
    }

    public static final /* synthetic */ <T> Map<String, Object> asMapValueNotNull(T t) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        Collection memberProperties = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(Object.class));
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(memberProperties, 10)), 16));
        for (T t2 : memberProperties) {
            linkedHashMap.put(((KProperty1) t2).getName(), t2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            KProperty1 kProperty1 = (KProperty1) entry.getValue();
            if ((kProperty1 != null ? kProperty1.get(t) : null) != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            KProperty1 kProperty2 = (KProperty1) entry2.getValue();
            Object obj = kProperty2 != null ? kProperty2.get(t) : null;
            Intrinsics.checkNotNull(obj);
            linkedHashMap3.put(key, obj);
        }
        return linkedHashMap3;
    }

    @NotNull
    public static final <T> String toJson(T t) {
        String json = new Gson().toJson(t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
