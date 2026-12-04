package com.mathsolvenow.panda.ui.detail.v9;

import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HistoryAttemptPayloadAssembler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "", "a", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HistoryAttemptPayloadAssemblerKt {
    public static final boolean a(V9SolvingData v9SolvingData) {
        V9QuestionsStepStyleData data;
        List<V9Question> questions;
        V9FinalAnswerData data2;
        String content;
        V9FinalAnswer finalAnswer = v9SolvingData.getFinalAnswer();
        boolean z = (finalAnswer == null || (data2 = finalAnswer.getData()) == null || (content = data2.getContent()) == null || !(StringsKt.isBlank(content) ^ true)) ? false : true;
        V9QuestionsStepStyle questionsStepStyle = v9SolvingData.getQuestionsStepStyle();
        return z || (questionsStepStyle != null && (data = questionsStepStyle.getData()) != null && (questions = data.getQuestions()) != null && (questions.isEmpty() ^ true)) || (v9SolvingData.getAnswerChemistryPic() != null) || (v9SolvingData.getAnimatedIllustration() != null);
    }
}
