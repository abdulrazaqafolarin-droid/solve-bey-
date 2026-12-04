package com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders;

import com.mathsolvenow.panda.ui.detail.v9.V9Explanation;
import com.mathsolvenow.panda.ui.detail.v9.V9MultipleQuestion;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionMultipleData;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: QuestionMultipleBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionMultipleBuilder;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/ComponentBuilder;", "<init>", "()V", "build", "Lorg/json/JSONObject;", "rawData", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionMultipleBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionMultipleBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionMultipleBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1869#2:61\n1869#2,2:62\n1870#2:64\n1869#2:65\n1869#2,2:66\n1870#2:68\n*S KotlinDebug\n*F\n+ 1 QuestionMultipleBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionMultipleBuilder\n*L\n36#1:61\n40#1:62,2\n36#1:64\n46#1:65\n51#1:66,2\n46#1:68\n*E\n"})
public final class QuestionMultipleBuilder implements ComponentBuilder {
    @Override // com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder
    @Nullable
    public JSONObject build(@Nullable Object rawData) throws JSONException {
        V9QuestionMultipleData v9QuestionMultipleData = rawData instanceof V9QuestionMultipleData ? (V9QuestionMultipleData) rawData : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("componentType", "question_multiple");
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List<V9MultipleQuestion> questions = v9QuestionMultipleData != null ? v9QuestionMultipleData.getQuestions() : null;
        if (questions == null) {
            questions = CollectionsKt.emptyList();
        }
        for (V9MultipleQuestion v9MultipleQuestion : questions) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("number", v9MultipleQuestion.getNumber());
            JSONArray jSONArray2 = new JSONArray();
            List<String> answer = v9MultipleQuestion.getAnswer();
            if (answer == null) {
                answer = CollectionsKt.emptyList();
            }
            Iterator<T> it = answer.iterator();
            while (it.hasNext()) {
                jSONArray2.put((String) it.next());
            }
            Unit unit = Unit.INSTANCE;
            jSONObject3.put("answer", jSONArray2);
            jSONArray.put(jSONObject3);
        }
        Unit unit2 = Unit.INSTANCE;
        jSONObject2.put("questions", jSONArray);
        JSONArray jSONArray3 = new JSONArray();
        List<V9Explanation> explanations = v9QuestionMultipleData != null ? v9QuestionMultipleData.getExplanations() : null;
        if (explanations == null) {
            explanations = CollectionsKt.emptyList();
        }
        for (V9Explanation v9Explanation : explanations) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("number", v9Explanation.getNumber());
            String explanation = v9Explanation.getExplanation();
            if (explanation == null) {
                explanation = "";
            }
            jSONObject4.put("explanation", explanation);
            JSONArray jSONArray4 = new JSONArray();
            List<String> answer2 = v9Explanation.getAnswer();
            if (answer2 == null) {
                answer2 = CollectionsKt.emptyList();
            }
            Iterator<T> it2 = answer2.iterator();
            while (it2.hasNext()) {
                jSONArray4.put((String) it2.next());
            }
            Unit unit3 = Unit.INSTANCE;
            jSONObject4.put("answer", jSONArray4);
            jSONArray3.put(jSONObject4);
        }
        Unit unit4 = Unit.INSTANCE;
        jSONObject2.put("explanations", jSONArray3);
        jSONObject.put(DataSchemeDataSource.SCHEME_DATA, jSONObject2);
        return jSONObject;
    }
}
