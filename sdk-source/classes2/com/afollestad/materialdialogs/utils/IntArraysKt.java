package com.afollestad.materialdialogs.utils;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IntArrays.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u001a\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0006"}, d2 = {"appendAll", "", "values", "", "", "removeAll", "core"}, k = 2, mv = {1, 1, 16})
public final class IntArraysKt {
    @NotNull
    public static final int[] appendAll(@NotNull int[] iArr, @NotNull Collection<Integer> collection) {
        Intrinsics.checkParameterIsNotNull(iArr, "$this$appendAll");
        Intrinsics.checkParameterIsNotNull(collection, "values");
        List mutableList = kotlin.collections.ArraysKt.toMutableList(iArr);
        mutableList.addAll(collection);
        return CollectionsKt.toIntArray(mutableList);
    }

    @NotNull
    public static final int[] removeAll(@NotNull int[] iArr, @NotNull final Collection<Integer> collection) {
        Intrinsics.checkParameterIsNotNull(iArr, "$this$removeAll");
        Intrinsics.checkParameterIsNotNull(collection, "values");
        List mutableList = kotlin.collections.ArraysKt.toMutableList(iArr);
        CollectionsKt.removeAll(mutableList, new Function1<Integer, Boolean>() { // from class: com.afollestad.materialdialogs.utils.IntArraysKt$removeAll$$inlined$apply$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final boolean a(int i2) {
                return collection.contains(Integer.valueOf(i2));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Boolean.valueOf(a(((Number) obj).intValue()));
            }
        });
        return CollectionsKt.toIntArray(mutableList);
    }
}
