package com.mathsolvenow.panda.ui.detail.v9.render.route;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.app.util.ABTest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HighlightAnnotationRouteConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/route/HighlightAnnotationRouteConfig;", "", "<init>", "()V", "", "renderProtocol", "", "shouldEnable", "(Ljava/lang/String;)Z", "rawTags", "filterExperimentalTags", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "a", "Ljava/util/Set;", "annotationTags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHighlightAnnotationRouteConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HighlightAnnotationRouteConfig.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/route/HighlightAnnotationRouteConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1563#2:38\n1634#2,3:39\n774#2:42\n865#2,2:43\n*S KotlinDebug\n*F\n+ 1 HighlightAnnotationRouteConfig.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/route/HighlightAnnotationRouteConfig\n*L\n32#1:38\n32#1:39,3\n33#1:42\n33#1:43,2\n*E\n"})
public final class HighlightAnnotationRouteConfig {

    @NotNull
    public static final HighlightAnnotationRouteConfig INSTANCE = new HighlightAnnotationRouteConfig();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> annotationTags = SetsKt.setOf(new String[]{FirebaseEvent.TEST_G_Annotation_Control, FirebaseEvent.TEST_G_Annotation_Exposed});

    @NotNull
    public final String filterExperimentalTags(@NotNull String rawTags, @NotNull String renderProtocol) {
        Intrinsics.checkNotNullParameter(rawTags, "rawTags");
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        if (Intrinsics.areEqual(renderProtocol, RenderProtocol.COMPAT_V1)) {
            return rawTags;
        }
        List listSplit$default = StringsKt.split$default(rawTags, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (str.length() > 0 && !annotationTags.contains(str)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final boolean shouldEnable(@NotNull String renderProtocol) {
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        return ABTest.INSTANCE.isHighlightAnnotationExperiment() && Intrinsics.areEqual(renderProtocol, RenderProtocol.COMPAT_V1) && CompatRenderRouteConfig.INSTANCE.shouldUseCompatRenderer(renderProtocol);
    }
}
