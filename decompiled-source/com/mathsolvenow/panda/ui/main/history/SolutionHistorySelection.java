package com.mathsolvenow.panda.ui.main.history;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SolutionHistorySelection.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R'\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0015j\b\u0012\u0004\u0012\u00020\u0005`\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/SolutionHistorySelection;", "", "<init>", "()V", "", "", "ids", "", "update", "(Ljava/util/List;)V", "id", "", "toggle", "(Ljava/lang/String;)Z", "toggleAll", "()Z", "orderedSelection", "()Ljava/util/List;", "a", "Ljava/util/List;", "orderedIds", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/LinkedHashSet;", "getSelectedIds", "()Ljava/util/LinkedHashSet;", "selectedIds", "getAllSelected", "allSelected", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolutionHistorySelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionHistorySelection.kt\ncom/mathsolvenow/panda/ui/main/history/SolutionHistorySelection\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n774#2:36\n865#2,2:37\n774#2:39\n865#2,2:40\n*S KotlinDebug\n*F\n+ 1 SolutionHistorySelection.kt\ncom/mathsolvenow/panda/ui/main/history/SolutionHistorySelection\n*L\n12#1:36\n12#1:37,2\n33#1:39\n33#1:40,2\n*E\n"})
public final class SolutionHistorySelection {
    public static final int LIMIT = 20;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<String> orderedIds = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<String> selectedIds = new LinkedHashSet<>();

    public final boolean getAllSelected() {
        return !this.selectedIds.isEmpty() && this.selectedIds.size() == Math.min(this.orderedIds.size(), 20);
    }

    @NotNull
    public final LinkedHashSet<String> getSelectedIds() {
        return this.selectedIds;
    }

    @NotNull
    public final List<String> orderedSelection() {
        List<String> list = this.orderedIds;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.selectedIds.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean toggle(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.orderedIds.contains(id) && !this.selectedIds.remove(id)) {
            if (this.selectedIds.size() == 20) {
                return true;
            }
            this.selectedIds.add(id);
        }
        return false;
    }

    public final boolean toggleAll() {
        if (getAllSelected()) {
            this.selectedIds.clear();
            return false;
        }
        this.selectedIds.clear();
        this.selectedIds.addAll(CollectionsKt.take(this.orderedIds, 20));
        return this.orderedIds.size() > 20;
    }

    public final void update(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList arrayList = new ArrayList();
        for (Object obj : ids) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        List<String> listDistinct = CollectionsKt.distinct(arrayList);
        this.orderedIds = listDistinct;
        this.selectedIds.retainAll(CollectionsKt.toSet(listDistinct));
    }
}
