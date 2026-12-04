package com.mathsolvenow.panda.ui.detail.v9.render.mapper;

import com.blankj.utilcode.util.GsonUtils;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.RawGraphData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: LegacyGraphContentExtractor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor;", "", "<init>", "()V", "", "content", "", "allowBareJson", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$ExtractedLegacyGraph;", "extract", "(Ljava/lang/String;Z)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$ExtractedLegacyGraph;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$BareGraphJson;", "a", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$BareGraphJson;", "graphJson", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "graphTagRegex", "ExtractedLegacyGraph", "BareGraphJson", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyGraphContentExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyGraphContentExtractor.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,136:1\n1#2:137\n1188#3,3:138\n*S KotlinDebug\n*F\n+ 1 LegacyGraphContentExtractor.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor\n*L\n78#1:138,3\n*E\n"})
public final class LegacyGraphContentExtractor {

    @NotNull
    public static final LegacyGraphContentExtractor INSTANCE = new LegacyGraphContentExtractor();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Regex graphTagRegex = new Regex("<graph>(.*?)</graph>", SetsKt.setOf(new RegexOption[]{RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE}));

    /* JADX INFO: compiled from: LegacyGraphContentExtractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$BareGraphJson;", "", "", "startIndex", "endIndex", "", "json", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", GraphActivity.GRAPH_DATA, "<init>", "(IILjava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/lang/String;", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "()Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BareGraphJson {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int startIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int endIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String json;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RawGraphData graphData;

        public BareGraphJson(int i, int i2, @NotNull String str, @NotNull RawGraphData rawGraphData) {
            Intrinsics.checkNotNullParameter(str, "json");
            Intrinsics.checkNotNullParameter(rawGraphData, GraphActivity.GRAPH_DATA);
            this.startIndex = i;
            this.endIndex = i2;
            this.json = str;
            this.graphData = rawGraphData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEndIndex() {
            return this.endIndex;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final RawGraphData getGraphData() {
            return this.graphData;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getJson() {
            return this.json;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getStartIndex() {
            return this.startIndex;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BareGraphJson)) {
                return false;
            }
            BareGraphJson bareGraphJson = (BareGraphJson) other;
            return this.startIndex == bareGraphJson.startIndex && this.endIndex == bareGraphJson.endIndex && Intrinsics.areEqual(this.json, bareGraphJson.json) && Intrinsics.areEqual(this.graphData, bareGraphJson.graphData);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.startIndex) * 31) + Integer.hashCode(this.endIndex)) * 31) + this.json.hashCode()) * 31) + this.graphData.hashCode();
        }

        @NotNull
        public String toString() {
            return "BareGraphJson(startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ", json=" + this.json + ", graphData=" + this.graphData + ")";
        }
    }

    /* JADX INFO: compiled from: LegacyGraphContentExtractor.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$ExtractedLegacyGraph;", "", "", "markdownContent", "graphJson", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", GraphActivity.GRAPH_DATA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/RawGraphData;)Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/LegacyGraphContentExtractor$ExtractedLegacyGraph;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMarkdownContent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getGraphJson", "c", "Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "getGraphData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExtractedLegacyGraph {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String markdownContent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String graphJson;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final RawGraphData graphData;

        public ExtractedLegacyGraph(@NotNull String str, @Nullable String str2, @Nullable RawGraphData rawGraphData) {
            Intrinsics.checkNotNullParameter(str, "markdownContent");
            this.markdownContent = str;
            this.graphJson = str2;
            this.graphData = rawGraphData;
        }

        public static /* synthetic */ ExtractedLegacyGraph copy$default(ExtractedLegacyGraph extractedLegacyGraph, String str, String str2, RawGraphData rawGraphData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = extractedLegacyGraph.markdownContent;
            }
            if ((i & 2) != 0) {
                str2 = extractedLegacyGraph.graphJson;
            }
            if ((i & 4) != 0) {
                rawGraphData = extractedLegacyGraph.graphData;
            }
            return extractedLegacyGraph.copy(str, str2, rawGraphData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMarkdownContent() {
            return this.markdownContent;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGraphJson() {
            return this.graphJson;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final RawGraphData getGraphData() {
            return this.graphData;
        }

        @NotNull
        public final ExtractedLegacyGraph copy(@NotNull String markdownContent, @Nullable String graphJson, @Nullable RawGraphData graphData) {
            Intrinsics.checkNotNullParameter(markdownContent, "markdownContent");
            return new ExtractedLegacyGraph(markdownContent, graphJson, graphData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtractedLegacyGraph)) {
                return false;
            }
            ExtractedLegacyGraph extractedLegacyGraph = (ExtractedLegacyGraph) other;
            return Intrinsics.areEqual(this.markdownContent, extractedLegacyGraph.markdownContent) && Intrinsics.areEqual(this.graphJson, extractedLegacyGraph.graphJson) && Intrinsics.areEqual(this.graphData, extractedLegacyGraph.graphData);
        }

        @Nullable
        public final RawGraphData getGraphData() {
            return this.graphData;
        }

        @Nullable
        public final String getGraphJson() {
            return this.graphJson;
        }

        @NotNull
        public final String getMarkdownContent() {
            return this.markdownContent;
        }

        public int hashCode() {
            int iHashCode = this.markdownContent.hashCode() * 31;
            String str = this.graphJson;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            RawGraphData rawGraphData = this.graphData;
            return iHashCode2 + (rawGraphData != null ? rawGraphData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExtractedLegacyGraph(markdownContent=" + this.markdownContent + ", graphJson=" + this.graphJson + ", graphData=" + this.graphData + ")";
        }
    }

    public static /* synthetic */ ExtractedLegacyGraph extract$default(LegacyGraphContentExtractor legacyGraphContentExtractor, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return legacyGraphContentExtractor.extract(str, z);
    }

    public final BareGraphJson a(String content) {
        BareGraphJson bareGraphJson;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        int i4 = -1;
        while (i < content.length()) {
            char cCharAt = content.charAt(i);
            int i5 = i2 + 1;
            if (z) {
                z = false;
            } else if (cCharAt == '\\' && z2) {
                z = true;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (!z2) {
                if (cCharAt == '{') {
                    if (i3 != 0) {
                        i2 = i4;
                    }
                    i3++;
                    i4 = i2;
                } else if (cCharAt == '}' && i3 > 0 && (i3 = i3 - 1) == 0 && i4 >= 0) {
                    arrayList.add(TuplesKt.to(Integer.valueOf(i4), Integer.valueOf(i2)));
                    i4 = -1;
                }
            }
            i++;
            i2 = i5;
        }
        Iterator it = CollectionsKt.asReversedMutable(arrayList).iterator();
        do {
            bareGraphJson = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            String strSubstring = content.substring(iIntValue, iIntValue2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string = StringsKt.trim(strSubstring).toString();
            RawGraphData rawGraphDataB = INSTANCE.b(string);
            if (rawGraphDataB != null) {
                bareGraphJson = new BareGraphJson(iIntValue, iIntValue2, string, rawGraphDataB);
            }
        } while (bareGraphJson == null);
        return bareGraphJson;
    }

    public final RawGraphData b(String graphJson) {
        if (graphJson == null || StringsKt.isBlank(graphJson)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(graphJson);
            if (jSONObject.has("axisType") && jSONObject.has("coordSystem") && jSONObject.has("commands") && jSONObject.has("latex_expressions")) {
                return (RawGraphData) GsonUtils.fromJson(graphJson, RawGraphData.class);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final ExtractedLegacyGraph extract(@NotNull String content, boolean allowBareJson) {
        BareGraphJson bareGraphJsonA;
        Intrinsics.checkNotNullParameter(content, "content");
        MatchResult matchResultFind$default = Regex.find$default(graphTagRegex, content, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return (!allowBareJson || (bareGraphJsonA = a(content)) == null) ? new ExtractedLegacyGraph(StringsKt.trim(content).toString(), null, null) : new ExtractedLegacyGraph(StringsKt.trim(StringsKt.removeRange(content, bareGraphJsonA.getStartIndex(), bareGraphJsonA.getEndIndex() + 1).toString()).toString(), bareGraphJsonA.getJson(), bareGraphJsonA.getGraphData());
        }
        MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
        String value = matchGroup != null ? matchGroup.getValue() : null;
        if (value == null) {
            value = "";
        }
        String string = StringsKt.trim(value).toString();
        return new ExtractedLegacyGraph(StringsKt.trim(StringsKt.replaceRange(content, matchResultFind$default.getRange(), "").toString()).toString(), StringsKt.isBlank(string) ? null : string, b(string));
    }
}
