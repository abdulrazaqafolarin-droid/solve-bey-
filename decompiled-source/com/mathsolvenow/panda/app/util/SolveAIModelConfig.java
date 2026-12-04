package com.mathsolvenow.panda.app.util;

import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveAIModelConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u0007J\u0018\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0013\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/app/util/SolveAIModelConfig;", "", "<init>", "()V", "renderProtocolForNewSolve", "", "shouldEnableMultiModelForNewSolve", "", "shouldEnableMultiModelForRenderProtocol", "renderProtocol", "availableModelTypes", "", "Lcom/mathsolvenow/panda/data/model/bean/MoreAIType;", "enableMultiModel", "normalizeRememberedModel", "modelId", "isProModel", "normalizeModelId", "toRequestDisplayModelId", "isMultiModel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SolveAIModelConfig {

    @NotNull
    public static final SolveAIModelConfig INSTANCE = new SolveAIModelConfig();

    @NotNull
    public final List<MoreAIType> availableModelTypes(boolean enableMultiModel) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(MoreAIType.Solvely);
        if (enableMultiModel) {
            listCreateListBuilder.add(MoreAIType.MultiModel);
        }
        listCreateListBuilder.add(MoreAIType.GPT);
        listCreateListBuilder.add(MoreAIType.Google);
        listCreateListBuilder.add(MoreAIType.Claude);
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final boolean isMultiModel(@Nullable String modelId) {
        return MoreAIType.INSTANCE.isMultiModel(modelId);
    }

    public final boolean isProModel(@NotNull String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return MoreAIType.INSTANCE.isProModel(modelId);
    }

    @NotNull
    public final String normalizeModelId(@Nullable String modelId) {
        return MoreAIType.INSTANCE.normalizeValue(modelId);
    }

    @NotNull
    public final String normalizeRememberedModel(@Nullable String modelId, boolean enableMultiModel) {
        String value = MoreAIType.Solvely.getValue();
        MoreAIType moreAITypeFromModelId = MoreAIType.INSTANCE.fromModelId(modelId);
        if (moreAITypeFromModelId == null) {
            return value;
        }
        return ((moreAITypeFromModelId != MoreAIType.MultiModel || enableMultiModel) && availableModelTypes(enableMultiModel).contains(moreAITypeFromModelId)) ? moreAITypeFromModelId.getValue() : value;
    }

    @NotNull
    public final String renderProtocolForNewSolve() {
        return AppKt.getQsViewModel().isUS() ? RenderProtocol.COMPAT_V1 : RenderProtocol.LEGACY_V4;
    }

    public final boolean shouldEnableMultiModelForNewSolve() {
        return Intrinsics.areEqual(renderProtocolForNewSolve(), RenderProtocol.COMPAT_V1);
    }

    public final boolean shouldEnableMultiModelForRenderProtocol(@Nullable String renderProtocol) {
        return Intrinsics.areEqual(renderProtocol, RenderProtocol.COMPAT_V1);
    }

    @NotNull
    public final String toRequestDisplayModelId(@Nullable String modelId) {
        return MoreAIType.INSTANCE.toRealValue(modelId);
    }
}
