package com.mathsolvenow.libbaseimpl.ext;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONObjectExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004\u001a\u0016\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006*\u00020\u0004¨\u0006\u0007"}, d2 = {"toMap", "", "", "", "Lorg/json/JSONObject;", "toMutableMap", "", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJSONObjectExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSONObjectExt.kt\ncom/mathsolvenow/libbaseimpl/ext/JSONObjectExtKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,12:1\n693#2:13\n726#2,4:14\n693#2:18\n726#2,4:19\n*S KotlinDebug\n*F\n+ 1 JSONObjectExt.kt\ncom/mathsolvenow/libbaseimpl/ext/JSONObjectExtKt\n*L\n9#1:13\n9#1:14,4\n11#1:18\n11#1:19,4\n*E\n"})
public final class JSONObjectExtKt {
    @NotNull
    public static final Map<String, Object> toMap(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : sequenceAsSequence) {
            Intrinsics.checkNotNull(str);
            linkedHashMap.put(str, jSONObject.get(str));
        }
        return linkedHashMap;
    }

    @NotNull
    public static final Map<String, Object> toMutableMap(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : sequenceAsSequence) {
            linkedHashMap.put(str, jSONObject.get(str));
        }
        return MapsKt.toMutableMap(linkedHashMap);
    }
}
