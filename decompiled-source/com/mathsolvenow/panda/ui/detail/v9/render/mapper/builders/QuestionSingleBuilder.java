package com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders;

import com.mathsolvenow.panda.ui.detail.v9.V9Option;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionSingleData;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: QuestionSingleBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionSingleBuilder;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/ComponentBuilder;", "<init>", "()V", "", "rawData", "Lorg/json/JSONObject;", "build", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "", "rawValue", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionSingleBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionSingleBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionSingleBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1869#2,2:59\n*S KotlinDebug\n*F\n+ 1 QuestionSingleBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionSingleBuilder\n*L\n33#1:59,2\n*E\n"})
public final class QuestionSingleBuilder implements ComponentBuilder {
    public final String a(String rawValue) {
        String lowerCase;
        String string;
        if (rawValue == null || (string = StringsKt.trim(rawValue).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 49) {
                if (iHashCode != 119527) {
                    if (iHashCode == 3569038 && lowerCase.equals("true")) {
                        return "true";
                    }
                } else if (lowerCase.equals("yes")) {
                    return "true";
                }
            } else if (lowerCase.equals("1")) {
                return "true";
            }
        }
        return "false";
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder
    @NotNull
    public JSONObject build(@Nullable Object rawData) throws JSONException {
        Object explanation;
        V9QuestionSingleData v9QuestionSingleData = rawData instanceof V9QuestionSingleData ? (V9QuestionSingleData) rawData : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("componentType", "question_single");
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List<V9Option> options = v9QuestionSingleData != null ? v9QuestionSingleData.getOptions() : null;
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        for (V9Option v9Option : options) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("label", v9Option.getLabel());
            jSONObject3.put(MimeTypes.BASE_TYPE_TEXT, v9Option.getText());
            jSONObject3.put("isCorrect", a(v9Option.isCorrect()));
            jSONArray.put(jSONObject3);
        }
        Unit unit = Unit.INSTANCE;
        jSONObject2.put("options", jSONArray);
        if (v9QuestionSingleData == null || (explanation = v9QuestionSingleData.getExplanation()) == null) {
            explanation = "";
        }
        jSONObject2.put("explanation", explanation);
        jSONObject.put(DataSchemeDataSource.SCHEME_DATA, jSONObject2);
        return jSONObject;
    }
}
