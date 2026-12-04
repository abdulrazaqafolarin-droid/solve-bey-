package com.mathsolvenow.libbaseimpl.util;

import android.util.Log;
import androidx.room.TypeConverter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Converters.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007J\u0018\u0010\u000e\u001a\u00020\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/util/Converters;", "", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "stringToList", "", "", DataSchemeDataSource.SCHEME_DATA, "listToString", "someObjects", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Converters {
    private final Gson gson = new GsonBuilder().disableHtmlEscaping().create();

    public final Gson getGson() {
        return this.gson;
    }

    @TypeConverter
    @NotNull
    public final String listToString(@Nullable List<String> someObjects) {
        if (someObjects == null) {
            String json = this.gson.toJson(CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
        String json2 = this.gson.toJson(someObjects);
        Log.d("listToString", json2);
        Intrinsics.checkNotNull(json2);
        return json2;
    }

    @TypeConverter
    @NotNull
    public final List<String> stringToList(@Nullable String data) {
        if (data == null) {
            return CollectionsKt.emptyList();
        }
        Object objFromJson = this.gson.fromJson(data, new TypeToken<List<? extends String>>() { // from class: com.mathsolvenow.libbaseimpl.util.Converters$stringToList$listType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List<String> list = (List) objFromJson;
        Log.d("stringToList", list.toString());
        return list;
    }
}
