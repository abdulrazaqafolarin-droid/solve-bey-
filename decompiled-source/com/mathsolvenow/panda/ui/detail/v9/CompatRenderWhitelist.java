package com.mathsolvenow.panda.ui.detail.v9;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CompatRenderWhitelist.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/CompatRenderWhitelist;", "", "<init>", "()V", "", "", "a", "Ljava/util/Set;", "getSolvingDataJsonKeys", "()Ljava/util/Set;", "solvingDataJsonKeys", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getChartComponentJsonKeys", "()Ljava/util/List;", "chartComponentJsonKeys", "c", "getChartComponentJsonKeySet", "chartComponentJsonKeySet", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompatRenderWhitelist {

    @NotNull
    public static final CompatRenderWhitelist INSTANCE = new CompatRenderWhitelist();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> solvingDataJsonKeys = SetsKt.setOf(new String[]{"final_answer", "questions_step_style", "answer_chemistry_pic", "animated_illustration", "video_entry", "image_gallery"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> chartComponentJsonKeys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> chartComponentJsonKeySet;

    static {
        List<String> listListOf = CollectionsKt.listOf(new String[]{"chart_steps_single", "jsxgraph_steps_single"});
        chartComponentJsonKeys = listListOf;
        chartComponentJsonKeySet = CollectionsKt.toSet(listListOf);
    }

    @NotNull
    public final Set<String> getChartComponentJsonKeySet() {
        return chartComponentJsonKeySet;
    }

    @NotNull
    public final List<String> getChartComponentJsonKeys() {
        return chartComponentJsonKeys;
    }

    @NotNull
    public final Set<String> getSolvingDataJsonKeys() {
        return solvingDataJsonKeys;
    }
}
