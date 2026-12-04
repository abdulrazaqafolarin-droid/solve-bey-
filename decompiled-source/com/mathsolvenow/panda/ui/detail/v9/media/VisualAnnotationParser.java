package com.mathsolvenow.panda.ui.detail.v9.media;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: VisualAnnotationModels.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationParser;", "", "<init>", "()V", "parse", "", "Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;", "json", "", "imageIndex", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisualAnnotationModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisualAnnotationModels.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1740#2,3:59\n1#3:62\n*S KotlinDebug\n*F\n+ 1 VisualAnnotationModels.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationParser\n*L\n43#1:59,3\n*E\n"})
public final class VisualAnnotationParser {

    @NotNull
    public static final VisualAnnotationParser INSTANCE = new VisualAnnotationParser();

    public static /* synthetic */ List parse$default(VisualAnnotationParser visualAnnotationParser, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return visualAnnotationParser.parse(str, i);
    }

    @NotNull
    public final List<VisualAnnotationItem> parse(@Nullable String json, int imageIndex) {
        Object objEmptyList;
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        if (json == null || StringsKt.isBlank(json)) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            JSONArray jSONArray = new JSONArray(json);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            int length = jSONArray.length();
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null && (iOptInt = jSONObjectOptJSONObject2.optInt("imageIndex", i)) == imageIndex && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("boundingBox")) != null) {
                    float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("x_min", Double.NaN);
                    float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("y_min", Double.NaN);
                    float fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("x_max", Double.NaN);
                    float fOptDouble4 = (float) jSONObjectOptJSONObject.optDouble("y_max", Double.NaN);
                    List listListOf = CollectionsKt.listOf(new Float[]{Float.valueOf(fOptDouble), Float.valueOf(fOptDouble2), Float.valueOf(fOptDouble3), Float.valueOf(fOptDouble4)});
                    if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                        Iterator it = listListOf.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (Math.abs(((Number) it.next()).floatValue()) <= Float.MAX_VALUE) {
                                }
                            }
                        }
                    }
                    if (fOptDouble3 > fOptDouble && fOptDouble4 > fOptDouble2) {
                        String strOptString = jSONObjectOptJSONObject2.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        VisualAnnotationBoundingBox visualAnnotationBoundingBox = new VisualAnnotationBoundingBox(fOptDouble, fOptDouble2, fOptDouble3, fOptDouble4);
                        String strOptString2 = jSONObjectOptJSONObject2.optString("referenceText");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        listCreateListBuilder.add(new VisualAnnotationItem(strOptString, visualAnnotationBoundingBox, strOptString2, iOptInt));
                    }
                }
                i2++;
                i = 0;
            }
            objEmptyList = Result.constructor-impl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objEmptyList = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objEmptyList) != null) {
            objEmptyList = CollectionsKt.emptyList();
        }
        return (List) objEmptyList;
    }
}
