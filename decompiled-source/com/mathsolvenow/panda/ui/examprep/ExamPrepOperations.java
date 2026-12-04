package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ExamPrepOperations.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepOperations;", "", "<init>", "()V", "unwrap", "Lcom/google/gson/JsonElement;", "raw", "", "flashcards", "", "allowEmpty", "Failure", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepOperations.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepOperations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
public final class ExamPrepOperations {

    @NotNull
    public static final ExamPrepOperations INSTANCE = new ExamPrepOperations();

    /* JADX INFO: compiled from: ExamPrepOperations.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepOperations$Failure;", "Ljava/io/IOException;", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends IOException {

        @NotNull
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }
    }

    @NotNull
    public final JsonElement unwrap(@NotNull String raw, boolean flashcards, boolean allowEmpty) throws Failure {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (StringsKt.isBlank(raw)) {
            if (!allowEmpty) {
                throw new Failure("EMPTY_RESPONSE");
            }
            JsonNull jsonNull = JsonNull.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(jsonNull, "INSTANCE");
            return jsonNull;
        }
        JsonElement string = JsonParser.parseString(raw);
        if (!string.isJsonObject()) {
            string = null;
        }
        if (string == null || (asJsonObject = string.getAsJsonObject()) == null) {
            throw new Failure("INVALID_RESPONSE");
        }
        JsonElement jsonElement = asJsonObject.get(flashcards ? "code" : "statusCode");
        Integer numValueOf = jsonElement != null ? Integer.valueOf(jsonElement.getAsInt()) : null;
        if (numValueOf != null && (!flashcards ? new IntRange(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 299).contains(numValueOf.intValue()) : numValueOf.intValue() == 0)) {
            throw new Failure(numValueOf.toString());
        }
        JsonElement jsonElement2 = asJsonObject.get(DataSchemeDataSource.SCHEME_DATA);
        if ((jsonElement2 == null || jsonElement2.isJsonNull()) && !allowEmpty) {
            throw new Failure("EMPTY_RESPONSE");
        }
        if (jsonElement2 != null) {
            return jsonElement2;
        }
        JsonNull jsonNull2 = JsonNull.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(jsonNull2, "INSTANCE");
        return jsonNull2;
    }
}
