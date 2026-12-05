package com.afollestad.date.util;

import android.graphics.Typeface;
import androidx.annotation.CheckResult;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TypefaceHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bR0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/afollestad/date/util/TypefaceHelper;", "", "<init>", "()V", "", "familyName", "Landroid/graphics/Typeface;", "create", "(Ljava/lang/String;)Landroid/graphics/Typeface;", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "cache", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class TypefaceHelper {
    public static final TypefaceHelper INSTANCE = new TypefaceHelper();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final HashMap<String, Typeface> cache = new HashMap<>();

    public final Typeface a(String familyName) {
        Typeface typeface;
        try {
            Typeface typefaceCreate = Typeface.create(familyName, 0);
            HashMap<String, Typeface> map = cache;
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate, "it");
            map.put(familyName, typefaceCreate);
            Intrinsics.checkExpressionValueIsNotNull(typefaceCreate, "Typeface.create(familyNa… cache[familyName] = it }");
            return typefaceCreate;
        } catch (Exception unused) {
            if (StringsKt.contains$default(familyName, Constants.MEDIUM, false, 2, (Object) null) || StringsKt.contains$default(familyName, TtmlNode.BOLD, false, 2, (Object) null)) {
                typeface = Typeface.DEFAULT_BOLD;
                Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT_BOLD");
            } else {
                typeface = Typeface.DEFAULT;
                Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
            }
            return typeface;
        }
    }

    @CheckResult
    @NotNull
    public final Typeface create(@NotNull String familyName) {
        Intrinsics.checkParameterIsNotNull(familyName, "familyName");
        Typeface typeface = cache.get(familyName);
        return typeface != null ? typeface : a(familyName);
    }
}
