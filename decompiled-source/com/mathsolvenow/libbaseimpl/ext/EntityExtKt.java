package com.mathsolvenow.libbaseimpl.ext;

import android.os.Parcelable;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EntityExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0001*\u00020\u0005¨\u0006\u0006"}, d2 = {"toPartMap", "", "", "Lokhttp3/RequestBody;", "Lkotlin/jvm/JvmSuppressWildcards;", "Landroid/os/Parcelable;", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EntityExtKt {
    @NotNull
    public static final Map<String, RequestBody> toPartMap(@NotNull Parcelable parcelable) {
        Intrinsics.checkNotNullParameter(parcelable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objFromJson = new Gson().fromJson(new Gson().toJson(parcelable), new TypeToken<Map<String, ? extends Object>>() { // from class: com.mathsolvenow.libbaseimpl.ext.EntityExtKt$toPartMap$type$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
            linkedHashMap.put((String) entry.getKey(), RequestBody.create(MediaType.parse("text/plain"), entry.getValue().toString()));
        }
        return linkedHashMap;
    }
}
