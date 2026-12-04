package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ExamPrepCatalogRequest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"buildExamPrepCatalogRequest", "Lokhttp3/Request;", "environment", "Lcom/google/gson/JsonObject;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExamPrepCatalogRequestKt {
    @NotNull
    public static final Request buildExamPrepCatalogRequest(@NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "environment");
        return new Request.Builder().url(jsonObject.get("solvingApiBase").getAsString() + "/ep/packages/catalog").build();
    }
}
