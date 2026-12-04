package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetUploadDiagnostics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetUploadDiagnostics;", "", "<init>", "()V", "failure", "", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cancelled", "", "storageCode", TtmlNode.TAG_BODY, "preview", "params", "Lcom/google/gson/JsonObject;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetUploadDiagnostics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetUploadDiagnostics.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetUploadDiagnostics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class StudySetUploadDiagnostics {

    @NotNull
    public static final StudySetUploadDiagnostics INSTANCE = new StudySetUploadDiagnostics();

    @NotNull
    public final String failure(@NotNull Exception error, boolean cancelled) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (cancelled || (error instanceof CancellationException)) {
            return "CANCELLED";
        }
        if (error instanceof UnknownHostException) {
            return "DNS";
        }
        if (error instanceof SSLException) {
            return "TLS";
        }
        if (error instanceof InterruptedIOException) {
            return "TIMEOUT";
        }
        if (error instanceof IOException) {
            return "IO";
        }
        return error instanceof IllegalArgumentException ? "INVALID_REQUEST" : "INTERNAL";
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    @Nullable
    public final String preview(@NotNull JsonObject params) {
        Object obj;
        Object obj2;
        Object obj3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer num = null;
        try {
            Result.Companion companion = Result.Companion;
            JsonElement jsonElement = params.get("stage");
            obj = Result.constructor-impl(jsonElement != null ? jsonElement.getAsString() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
            if (!SetsKt.setOf(new String[]{"start", "ready", "error", "cancelled"}).contains(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    JsonElement jsonElement2 = params.get("code");
                    obj2 = Result.constructor-impl(jsonElement2 != null ? jsonElement2.getAsString() : null);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                String str2 = (String) obj2;
                if (str2 == null) {
                    str2 = "UNKNOWN";
                } else {
                    if (!SetsKt.setOf(new String[]{"NONE", "PASSWORD", "INVALID_PDF", "MISSING_PDF", "HTTP", "ABORTED", "UNKNOWN"}).contains(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = "UNKNOWN";
                    }
                }
                try {
                    JsonElement jsonElement3 = params.get("http");
                    obj3 = Result.constructor-impl(jsonElement3 != null ? Integer.valueOf(jsonElement3.getAsInt()) : null);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                Integer num2 = (Integer) obj3;
                if (num2 != null && 100 <= (iIntValue = num2.intValue()) && iIntValue < 600) {
                    num = num2;
                }
                return "operation=pdf_preview stage=" + str + " http=" + num + " code=" + str2;
            }
        }
        return null;
    }

    @NotNull
    public final String storageCode(@NotNull String body) {
        List groupValues;
        Intrinsics.checkNotNullParameter(body, TtmlNode.TAG_BODY);
        MatchResult matchResultFind$default = Regex.find$default(new Regex("<Code>([A-Za-z0-9]+)</Code>"), StringsKt.take(body, 4096), 0, 2, (Object) null);
        String str = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues.get(1);
        if (str != null) {
            String str2 = SetsKt.setOf(new String[]{"AccessDenied", "SignatureDoesNotMatch", "RequestExpired", "ExpiredToken", "InvalidToken", "EntityTooLarge", "RequestTimeout", "SlowDown", "InternalError"}).contains(str) ? str : null;
            if (str2 != null) {
                return str2;
            }
        }
        return "UNKNOWN";
    }
}
