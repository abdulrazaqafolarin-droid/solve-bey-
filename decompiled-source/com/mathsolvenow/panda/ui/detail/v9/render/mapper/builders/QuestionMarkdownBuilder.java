package com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: QuestionMarkdownBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/QuestionMarkdownBuilder;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/ComponentBuilder;", "<init>", "()V", "build", "Lorg/json/JSONObject;", "rawData", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuestionMarkdownBuilder implements ComponentBuilder {
    @Override // com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder
    @Nullable
    public JSONObject build(@Nullable Object rawData) throws JSONException {
        String str = rawData instanceof String ? (String) rawData : null;
        if (str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("componentType", V9EventType.ComponentType.QUESTION_MARKDOWN);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("content", str);
        Unit unit = Unit.INSTANCE;
        jSONObject.put(DataSchemeDataSource.SCHEME_DATA, jSONObject2);
        return jSONObject;
    }
}
