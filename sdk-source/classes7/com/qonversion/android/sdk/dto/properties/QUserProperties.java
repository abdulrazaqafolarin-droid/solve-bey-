package com.qonversion.android.sdk.dto.properties;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QUserProperties.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\rJ\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\rHÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\b¨\u0006!"}, d2 = {"Lcom/qonversion/android/sdk/dto/properties/QUserProperties;", "", "properties", "", "Lcom/qonversion/android/sdk/dto/properties/QUserProperty;", "(Ljava/util/List;)V", "customProperties", "getCustomProperties", "()Ljava/util/List;", "definedProperties", "getDefinedProperties", "flatCustomPropertiesMap", "", "", "getFlatCustomPropertiesMap", "()Ljava/util/Map;", "flatDefinedPropertiesMap", "Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "getFlatDefinedPropertiesMap", "flatPropertiesMap", "getFlatPropertiesMap", "getProperties", "component1", "copy", "equals", "", "other", "getDefinedProperty", "key", "getProperty", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQUserProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QUserProperties.kt\ncom/qonversion/android/sdk/dto/properties/QUserProperties\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n766#2:64\n857#2,2:65\n766#2:67\n857#2,2:68\n1179#2,2:70\n1253#2,4:72\n1179#2,2:76\n1253#2,4:78\n1179#2,2:82\n1253#2,4:84\n1#3:88\n*S KotlinDebug\n*F\n+ 1 QUserProperties.kt\ncom/qonversion/android/sdk/dto/properties/QUserProperties\n*L\n17#1:64\n17#1:65,2\n25#1:67\n25#1:68,2\n32#1:70,2\n32#1:72,4\n40#1:76,2\n40#1:78,4\n48#1:82,2\n48#1:84,4\n*E\n"})
public final /* data */ class QUserProperties {

    @NotNull
    private final List<QUserProperty> customProperties;

    @NotNull
    private final List<QUserProperty> definedProperties;

    @NotNull
    private final Map<String, String> flatCustomPropertiesMap;

    @NotNull
    private final Map<QUserPropertyKey, String> flatDefinedPropertiesMap;

    @NotNull
    private final Map<String, String> flatPropertiesMap;

    @NotNull
    private final List<QUserProperty> properties;

    public QUserProperties(@NotNull List<QUserProperty> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.properties = properties;
        ArrayList arrayList = new ArrayList();
        for (Object obj : properties) {
            if (((QUserProperty) obj).getDefinedKey() != QUserPropertyKey.Custom) {
                arrayList.add(obj);
            }
        }
        this.definedProperties = arrayList;
        List<QUserProperty> list = this.properties;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((QUserProperty) obj2).getDefinedKey() == QUserPropertyKey.Custom) {
                arrayList2.add(obj2);
            }
        }
        this.customProperties = arrayList2;
        List<QUserProperty> list2 = this.properties;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (QUserProperty qUserProperty : list2) {
            Pair pair = TuplesKt.to(qUserProperty.getKey(), qUserProperty.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.flatPropertiesMap = linkedHashMap;
        List<QUserProperty> list3 = this.definedProperties;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (QUserProperty qUserProperty2 : list3) {
            Pair pair2 = TuplesKt.to(qUserProperty2.getDefinedKey(), qUserProperty2.getValue());
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        this.flatDefinedPropertiesMap = linkedHashMap2;
        List<QUserProperty> list4 = this.customProperties;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list4, 10)), 16));
        for (QUserProperty qUserProperty3 : list4) {
            Pair pair3 = TuplesKt.to(qUserProperty3.getKey(), qUserProperty3.getValue());
            linkedHashMap3.put(pair3.getFirst(), pair3.getSecond());
        }
        this.flatCustomPropertiesMap = linkedHashMap3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QUserProperties copy$default(QUserProperties qUserProperties, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qUserProperties.properties;
        }
        return qUserProperties.copy(list);
    }

    @NotNull
    public final List<QUserProperty> component1() {
        return this.properties;
    }

    @NotNull
    public final QUserProperties copy(@NotNull List<QUserProperty> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        return new QUserProperties(properties);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QUserProperties) && Intrinsics.areEqual(this.properties, ((QUserProperties) other).properties);
    }

    @NotNull
    public final List<QUserProperty> getCustomProperties() {
        return this.customProperties;
    }

    @NotNull
    public final List<QUserProperty> getDefinedProperties() {
        return this.definedProperties;
    }

    @Nullable
    public final QUserProperty getDefinedProperty(@NotNull QUserPropertyKey key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = this.definedProperties.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((QUserProperty) next).getDefinedKey() == key) {
                return (QUserProperty) next;
            }
        }
        next = null;
        return (QUserProperty) next;
    }

    @NotNull
    public final Map<String, String> getFlatCustomPropertiesMap() {
        return this.flatCustomPropertiesMap;
    }

    @NotNull
    public final Map<QUserPropertyKey, String> getFlatDefinedPropertiesMap() {
        return this.flatDefinedPropertiesMap;
    }

    @NotNull
    public final Map<String, String> getFlatPropertiesMap() {
        return this.flatPropertiesMap;
    }

    @NotNull
    public final List<QUserProperty> getProperties() {
        return this.properties;
    }

    @Nullable
    public final QUserProperty getProperty(@NotNull String key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = this.properties.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((QUserProperty) next).getKey(), key)) {
                return (QUserProperty) next;
            }
        }
        next = null;
        return (QUserProperty) next;
    }

    public int hashCode() {
        return this.properties.hashCode();
    }

    @NotNull
    public String toString() {
        return "QUserProperties(properties=" + this.properties + ")";
    }
}
