package com.mathsolvenow.panda.ui.detail.v9.render.route;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RenderProtocol.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/route/RenderProtocol;", "", "<init>", "()V", "", "renderProtocol", "baseTags", "buildExperimentalTags", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "stripExperimentalTags", "(Ljava/lang/String;)Ljava/lang/String;", "tag", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "a", "LEGACY_V4", "Ljava/lang/String;", "COMPAT_V1", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRenderProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderProtocol.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/route/RenderProtocol\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,69:1\n1563#2:70\n1634#2,3:71\n774#2:74\n865#2,2:75\n1563#2:77\n1634#2,3:78\n774#2:81\n865#2,2:82\n*S KotlinDebug\n*F\n+ 1 RenderProtocol.kt\ncom/mathsolvenow/panda/ui/detail/v9/render/route/RenderProtocol\n*L\n33#1:70\n33#1:71,3\n34#1:74\n34#1:75,2\n45#1:77\n45#1:78,3\n46#1:81\n46#1:82,2\n*E\n"})
public final class RenderProtocol {

    @NotNull
    public static final String COMPAT_V1 = "compat_v1";

    @NotNull
    public static final RenderProtocol INSTANCE = new RenderProtocol();

    @NotNull
    public static final String LEGACY_V4 = "legacy_v4";

    public final String a(String renderProtocol) {
        if (Intrinsics.areEqual(renderProtocol, COMPAT_V1)) {
            return FirebaseEvent.TEST_iOS_Android;
        }
        Intrinsics.areEqual(renderProtocol, LEGACY_V4);
        return FirebaseEvent.TEST_ios_Old;
    }

    public final boolean b(String tag) {
        return Intrinsics.areEqual(tag, FirebaseEvent.TEST_iOS_Android) || Intrinsics.areEqual(tag, FirebaseEvent.TEST_ios_Old);
    }

    @NotNull
    public final String buildExperimentalTags(@NotNull String renderProtocol, @NotNull String baseTags) {
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        Intrinsics.checkNotNullParameter(baseTags, "baseTags");
        List listSplit$default = StringsKt.split$default(stripExperimentalTags(baseTags), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList2);
        mutableList.add(a(renderProtocol));
        return CollectionsKt.joinToString$default(CollectionsKt.distinct(mutableList), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final String stripExperimentalTags(@NotNull String baseTags) {
        Intrinsics.checkNotNullParameter(baseTags, "baseTags");
        List listSplit$default = StringsKt.split$default(baseTags, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (str.length() > 0 && !INSTANCE.b(str)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList2), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
