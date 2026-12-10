package com.mathsolvenow.panda.ui.appweb;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TutorSttResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorSttResponse;", "", "<init>", "()V", "httpFailure", "Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceFailure;", "status", "", "networkFailure", "error", "Ljava/io/IOException;", MimeTypes.BASE_TYPE_TEXT, "", "raw", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTutorSttResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TutorSttResponse.kt\ncom/mathsolvenow/panda/ui/appweb/TutorSttResponse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class TutorSttResponse {

    @NotNull
    public static final TutorSttResponse INSTANCE = new TutorSttResponse();

    @NotNull
    public final TutorVoiceFailure httpFailure(int status) {
        StringBuilder sb;
        String str;
        if (status == 401 || status == 403) {
            sb = new StringBuilder();
            str = "stt_auth_";
        } else {
            sb = new StringBuilder();
            str = "stt_http_";
        }
        sb.append(str);
        sb.append(status);
        return new TutorVoiceFailure(sb.toString(), null, 2, null);
    }

    @NotNull
    public final TutorVoiceFailure networkFailure(@NotNull IOException error) {
        String str;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof TutorVoiceFailure) {
            return (TutorVoiceFailure) error;
        }
        if (error instanceof UnknownHostException) {
            str = "stt_dns_failed";
        } else if (error instanceof SSLException) {
            str = "stt_tls_failed";
        } else {
            str = error instanceof InterruptedIOException ? "stt_timeout" : "stt_network_failed";
        }
        return new TutorVoiceFailure(str, null, 2, null);
    }

    @NotNull
    public final String text(@NotNull String raw) throws TutorVoiceFailure {
        JsonObject asJsonObject;
        String asString;
        Integer intOrNull;
        String str;
        Intrinsics.checkNotNullParameter(raw, "raw");
        try {
            JsonElement string = JsonParser.parseString(raw);
            if (!string.isJsonObject()) {
                throw new TutorVoiceFailure("stt_invalid_response", null, 2, null);
            }
            JsonObject asJsonObject2 = string.getAsJsonObject();
            JsonElement jsonElement = asJsonObject2.get("statusCode");
            if (jsonElement != null) {
                if (!jsonElement.isJsonPrimitive()) {
                    jsonElement = null;
                }
                if (jsonElement == null || (asString = jsonElement.getAsString()) == null || (intOrNull = StringsKt.toIntOrNull(asString)) == null) {
                    throw new TutorVoiceFailure("stt_invalid_response", null, 2, null);
                }
                int iIntValue = intOrNull.intValue();
                if (200 > iIntValue || iIntValue >= 300) {
                    if (100 > iIntValue || iIntValue >= 600) {
                        str = "stt_server_error";
                    } else {
                        str = "stt_server_" + iIntValue;
                    }
                    throw new TutorVoiceFailure(str, null, 2, null);
                }
            }
            JsonElement jsonElement2 = asJsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
            if (jsonElement2 != null) {
                if (!jsonElement2.isJsonObject()) {
                    jsonElement2 = null;
                }
                if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                    asJsonObject2 = asJsonObject;
                }
            }
            JsonElement jsonElement3 = asJsonObject2.get(MimeTypes.BASE_TYPE_TEXT);
            if (jsonElement3 != null) {
                if (!jsonElement3.isJsonPrimitive() || !jsonElement3.getAsJsonPrimitive().isString()) {
                    jsonElement3 = null;
                }
                if (jsonElement3 != null) {
                    String asString2 = jsonElement3.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                    return StringsKt.trim(asString2).toString();
                }
            }
            throw new TutorVoiceFailure("stt_invalid_response", null, 2, null);
        } catch (TutorVoiceFailure e) {
            throw e;
        } catch (Exception unused) {
            throw new TutorVoiceFailure("stt_invalid_response", null, 2, null);
        }
    }
}
