package com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders;

import com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChartStepsComponentBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/ChartStepsComponentBuilder;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/ComponentBuilder;", "<init>", "()V", "", "rawData", "Lorg/json/JSONObject;", "build", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "", "", "a", "Ljava/util/Set;", "supportedTypes", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChartStepsComponentBuilder implements ComponentBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<String> supportedTypes = SetsKt.setOf(new String[]{"chart_steps_single", "jsxgraph_steps_single"});

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder
    @Nullable
    public JSONObject build(@Nullable Object rawData) throws JSONException {
        JSONObject jSONObject = rawData instanceof JSONObject ? (JSONObject) rawData : null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        if (!jSONObject2.has("componentType")) {
            jSONObject2.put("componentType", "chart_steps_single");
        }
        return jSONObject2;
    }
}
