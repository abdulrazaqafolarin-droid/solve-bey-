package com.mathsolvenow.panda.ui.detail.v9.render.mapper.builders;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GraphContentBuilder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/ComponentBuilder;", "<init>", "()V", "", "rawData", "Lorg/json/JSONObject;", "build", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder$GraphContentInput;", "input", "a", "(Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder$GraphContentInput;)Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "GraphContentInput", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphContentBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphContentBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1563#2:116\n1634#2,3:117\n774#2:120\n865#2,2:121\n1#3:123\n*S KotlinDebug\n*F\n+ 1 GraphContentBuilder.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder\n*L\n47#1:116\n47#1:117,3\n48#1:120\n48#1:121,2\n*E\n"})
public final class GraphContentBuilder implements ComponentBuilder {
    public final JSONObject a(GraphContentInput input) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("componentType", "final_answer");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("content", StringsKt.trim(input.getMarkdownContent()).toString());
        jSONObject2.put("answerContent", StringsKt.trim(input.getMarkdownContent()).toString());
        Unit unit = Unit.INSTANCE;
        jSONObject.put(DataSchemeDataSource.SCHEME_DATA, jSONObject2);
        jSONObject.put("legacyGeoGebraGraph", b(input));
        return jSONObject;
    }

    public final JSONObject b(GraphContentInput input) throws JSONException {
        JSONObject jSONObject = new JSONObject(GsonUtils.toJson(input.getGraphData()));
        jSONObject.put("id", "legacy_geogebra_" + System.currentTimeMillis());
        if (input.getWidth() > 0) {
            jSONObject.put("width", input.getWidth());
        }
        if (input.getHeight() > 0) {
            jSONObject.put("height", input.getHeight());
        }
        if (!StringsKt.isBlank(input.getLanguage())) {
            jSONObject.put("language", input.getLanguage());
        }
        jSONObject.put("isFullScreen", false);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("componentType", V9EventType.ComponentType.LEGACY_GEOGEBRA_GRAPH);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(GraphActivity.GRAPH_DATA, jSONObject);
        jSONObject3.put("graphDataForFullScreen", input.getGraphDataForFullScreen());
        Unit unit = Unit.INSTANCE;
        jSONObject2.put(DataSchemeDataSource.SCHEME_DATA, jSONObject3);
        return jSONObject2;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.mapper.ComponentBuilder
    @Nullable
    public JSONObject build(@Nullable Object rawData) throws JSONException {
        GraphContentInput graphContentInput = rawData instanceof GraphContentInput ? (GraphContentInput) rawData : null;
        if (graphContentInput == null) {
            return null;
        }
        if (graphContentInput.getRenderAsLegacyGeoGebraGraph() && graphContentInput.getGraphData() != null) {
            return a(graphContentInput);
        }
        RawGraphData graphData = graphContentInput.getGraphData();
        List<String> commands = graphData != null ? graphData.getCommands() : null;
        if (commands == null) {
            commands = CollectionsKt.emptyList();
        }
        List<String> list = commands;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String str = StringsKt.isBlank(strJoinToString$default) ? null : strJoinToString$default;
        StringBuilder sb = new StringBuilder();
        String string = StringsKt.trim(graphContentInput.getMarkdownContent()).toString();
        if (string.length() > 0) {
            sb.append(string);
        }
        if (str != null && !StringsKt.isBlank(str)) {
            if (sb.length() > 0) {
                sb.append("\n\n");
            }
            sb.append("```jsxgraph_1\n");
            sb.append(str);
            sb.append("\n```");
        }
        String string2 = sb.toString();
        if (str == null || StringsKt.isBlank(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("componentType", V9EventType.ComponentType.QUESTION_MARKDOWN);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("content", string2);
            Unit unit = Unit.INSTANCE;
            jSONObject.put(DataSchemeDataSource.SCHEME_DATA, jSONObject2);
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("componentType", "chart_steps_single");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("answerContent", string2);
        Unit unit2 = Unit.INSTANCE;
        jSONObject3.put(DataSchemeDataSource.SCHEME_DATA, jSONObject4);
        return jSONObject3;
    }

    /* JADX INFO: compiled from: GraphContentBuilder.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010JX\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0016J\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0016R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b0\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010\u0010¨\u00063"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder$GraphContentInput;", "", "", "markdownContent", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", GraphActivity.GRAPH_DATA, "", "renderAsLegacyGeoGebraGraph", "", "width", "height", "language", "graphDataForFullScreen", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;ZIILjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "component3", "()Z", "component4", "()I", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;ZIILjava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/builders/GraphContentBuilder$GraphContentInput;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMarkdownContent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "getGraphData", "c", "Z", "getRenderAsLegacyGeoGebraGraph", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getWidth", "e", "getHeight", "f", "getLanguage", "g", "getGraphDataForFullScreen", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GraphContentInput {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String markdownContent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final RawGraphData graphData;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean renderAsLegacyGeoGebraGraph;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int width;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int height;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String language;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String graphDataForFullScreen;

        public GraphContentInput(@NotNull String str, @Nullable RawGraphData rawGraphData, boolean z, int i, int i2, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "markdownContent");
            Intrinsics.checkNotNullParameter(str2, "language");
            Intrinsics.checkNotNullParameter(str3, "graphDataForFullScreen");
            this.markdownContent = str;
            this.graphData = rawGraphData;
            this.renderAsLegacyGeoGebraGraph = z;
            this.width = i;
            this.height = i2;
            this.language = str2;
            this.graphDataForFullScreen = str3;
        }

        public static /* synthetic */ GraphContentInput copy$default(GraphContentInput graphContentInput, String str, RawGraphData rawGraphData, boolean z, int i, int i2, String str2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = graphContentInput.markdownContent;
            }
            if ((i3 & 2) != 0) {
                rawGraphData = graphContentInput.graphData;
            }
            RawGraphData rawGraphData2 = rawGraphData;
            if ((i3 & 4) != 0) {
                z = graphContentInput.renderAsLegacyGeoGebraGraph;
            }
            boolean z2 = z;
            if ((i3 & 8) != 0) {
                i = graphContentInput.width;
            }
            int i4 = i;
            if ((i3 & 16) != 0) {
                i2 = graphContentInput.height;
            }
            int i5 = i2;
            if ((i3 & 32) != 0) {
                str2 = graphContentInput.language;
            }
            String str4 = str2;
            if ((i3 & 64) != 0) {
                str3 = graphContentInput.graphDataForFullScreen;
            }
            return graphContentInput.copy(str, rawGraphData2, z2, i4, i5, str4, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMarkdownContent() {
            return this.markdownContent;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RawGraphData getGraphData() {
            return this.graphData;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRenderAsLegacyGeoGebraGraph() {
            return this.renderAsLegacyGeoGebraGraph;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getGraphDataForFullScreen() {
            return this.graphDataForFullScreen;
        }

        @NotNull
        public final GraphContentInput copy(@NotNull String markdownContent, @Nullable RawGraphData graphData, boolean renderAsLegacyGeoGebraGraph, int width, int height, @NotNull String language, @NotNull String graphDataForFullScreen) {
            Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(graphDataForFullScreen, "graphDataForFullScreen");
            return new GraphContentInput(markdownContent, graphData, renderAsLegacyGeoGebraGraph, width, height, language, graphDataForFullScreen);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GraphContentInput)) {
                return false;
            }
            GraphContentInput graphContentInput = (GraphContentInput) other;
            return Intrinsics.areEqual(this.markdownContent, graphContentInput.markdownContent) && Intrinsics.areEqual(this.graphData, graphContentInput.graphData) && this.renderAsLegacyGeoGebraGraph == graphContentInput.renderAsLegacyGeoGebraGraph && this.width == graphContentInput.width && this.height == graphContentInput.height && Intrinsics.areEqual(this.language, graphContentInput.language) && Intrinsics.areEqual(this.graphDataForFullScreen, graphContentInput.graphDataForFullScreen);
        }

        @Nullable
        public final RawGraphData getGraphData() {
            return this.graphData;
        }

        @NotNull
        public final String getGraphDataForFullScreen() {
            return this.graphDataForFullScreen;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final String getMarkdownContent() {
            return this.markdownContent;
        }

        public final boolean getRenderAsLegacyGeoGebraGraph() {
            return this.renderAsLegacyGeoGebraGraph;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            int iHashCode = this.markdownContent.hashCode() * 31;
            RawGraphData rawGraphData = this.graphData;
            return ((((((((((iHashCode + (rawGraphData == null ? 0 : rawGraphData.hashCode())) * 31) + Boolean.hashCode(this.renderAsLegacyGeoGebraGraph)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + this.language.hashCode()) * 31) + this.graphDataForFullScreen.hashCode();
        }

        @NotNull
        public String toString() {
            return "GraphContentInput(markdownContent=" + this.markdownContent + ", graphData=" + this.graphData + ", renderAsLegacyGeoGebraGraph=" + this.renderAsLegacyGeoGebraGraph + ", width=" + this.width + ", height=" + this.height + ", language=" + this.language + ", graphDataForFullScreen=" + this.graphDataForFullScreen + ")";
        }

        public /* synthetic */ GraphContentInput(String str, RawGraphData rawGraphData, boolean z, int i, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rawGraphData, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? "" : str2, (i3 & 64) != 0 ? "" : str3);
        }
    }
}
