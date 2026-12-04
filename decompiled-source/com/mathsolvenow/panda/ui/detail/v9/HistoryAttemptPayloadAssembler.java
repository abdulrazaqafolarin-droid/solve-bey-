package com.mathsolvenow.panda.ui.detail.v9;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: HistoryAttemptPayloadAssembler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayloadAssembler;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "attempt", "Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayload;", "assemble", "(Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;)Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayload;", "", "streamContent", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "c", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoryAttemptPayloadAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAttemptPayloadAssembler.kt\ncom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayloadAssembler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class HistoryAttemptPayloadAssembler {

    @NotNull
    public static final HistoryAttemptPayloadAssembler INSTANCE = new HistoryAttemptPayloadAssembler();

    public final String a(String streamContent) {
        if (StringsKt.isBlank(streamContent)) {
            return null;
        }
        try {
            String strOptString = new JSONObject(streamContent).optString(V9EventType.ContentSection.THINKING);
            Intrinsics.checkNotNull(strOptString);
            if (StringsKt.isBlank(strOptString)) {
                return null;
            }
            return strOptString;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    @NotNull
    public final HistoryAttemptPayload assemble(@NotNull AnswerAttemptEntity attempt) {
        String strA;
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        String streamContent = attempt.getStreamContent();
        if (streamContent == null) {
            streamContent = "";
        }
        String answerJsonWithReferences = attempt.getAnswerJsonWithReferences();
        if (StringsKt.isBlank(answerJsonWithReferences)) {
            answerJsonWithReferences = null;
        }
        String str = answerJsonWithReferences == null ? streamContent : answerJsonWithReferences;
        int questionType = attempt.getQuestionType();
        String thinking = attempt.getThinking();
        if (thinking == null) {
            strA = a(streamContent);
        } else {
            String str2 = StringsKt.isBlank(thinking) ? null : thinking;
            if (str2 == null) {
                strA = a(streamContent);
            } else {
                strA = str2;
            }
        }
        String feedback = attempt.getFeedback();
        return new HistoryAttemptPayload(str, questionType, strA, feedback == null ? "" : feedback, attempt.getDisplayModules(), d(str), c(str), b(str));
    }

    public final V9QuestionMultipleData b(String streamContent) {
        if (StringsKt.isBlank(streamContent)) {
            return null;
        }
        try {
            return (V9QuestionMultipleData) GsonUtils.fromJson(streamContent, V9QuestionMultipleData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final V9QuestionSingleData c(String streamContent) {
        if (StringsKt.isBlank(streamContent)) {
            return null;
        }
        try {
            return (V9QuestionSingleData) GsonUtils.fromJson(streamContent, V9QuestionSingleData.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final V9SolvingData d(String streamContent) {
        if (StringsKt.isBlank(streamContent)) {
            return null;
        }
        try {
            V9SolvingData v9SolvingData = (V9SolvingData) GsonUtils.fromJson(streamContent, V9SolvingData.class);
            Intrinsics.checkNotNull(v9SolvingData);
            if (HistoryAttemptPayloadAssemblerKt.a(v9SolvingData)) {
                return v9SolvingData;
            }
            return null;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("HistoryAttemptPayloadAssembler", "parseSolvingData failed: " + e.getMessage());
            return null;
        }
    }
}
