package io.cloudx.sdk.internal.telemetry;

import io.cloudx.sdk.internal.util.UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"newTelemetryHeader", "Lorg/json/JSONObject;", "id", "", "timestamp", "", "clientTrustedTimestamp", "(Ljava/lang/String;JLjava/lang/Long;)Lorg/json/JSONObject;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryUtils.kt\nio/cloudx/sdk/internal/telemetry/TelemetryUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final class TelemetryUtilsKt {
    @NotNull
    public static final JSONObject newTelemetryHeader(@NotNull String id, long j, @Nullable Long l) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", id);
        jSONObject.put("timestamp", j);
        if (l != null) {
            jSONObject.put("clientTrustedTimestamp", l.longValue());
        }
        return jSONObject;
    }

    public static /* synthetic */ JSONObject newTelemetryHeader$default(String str, long j, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = UtilsKt.randomUUID();
        }
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return newTelemetryHeader(str, j, l);
    }
}
