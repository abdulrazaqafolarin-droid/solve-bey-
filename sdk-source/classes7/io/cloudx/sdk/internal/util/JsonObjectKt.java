package io.cloudx.sdk.internal.util;

import android.os.Bundle;
import io.cloudx.sdk.internal.CXLogger;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonObject.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toBundle", "Landroid/os/Bundle;", "Lorg/json/JSONObject;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JsonObjectKt {
    @NotNull
    public static final Bundle toBundle(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof String) {
                bundle.putString(next, (String) objOpt);
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objOpt;
                int length = jSONArray.length();
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = jSONArray.optString(i);
                }
                bundle.putStringArray(next, strArr);
            } else {
                CXLogger cXLogger = CXLogger.INSTANCE;
                StringBuilder sb = new StringBuilder();
                sb.append("Unsupported type for key '");
                sb.append(next);
                sb.append("': ");
                sb.append(objOpt != null ? objOpt.getClass().getName() : null);
                CXLogger.w$default(cXLogger, "JSONObject.toBundle", sb.toString(), null, 4, null);
            }
        }
        return bundle;
    }
}
