package com.mathsolvenow.panda.ui.studyset;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StudySetNetworkPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012RT\u0010\u0017\u001aB\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00030\u0003 \u0014* \u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetPurchaseAccess;", "", "Lkotlin/Function0;", "", "current", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "deckId", "", "grant", "(J)V", "", "method", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "allows", "(Ljava/lang/String;Ljava/lang/String;)Z", "a", "Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "decks", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetNetworkPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetNetworkPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPurchaseAccess\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class StudySetPurchaseAccess {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> current;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap.KeySetView<Long, Boolean> decks;

    public StudySetPurchaseAccess(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "current");
        this.current = function0;
        this.decks = ConcurrentHashMap.newKeySet();
    }

    public final boolean allows(@NotNull String method, @NotNull String path) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        if (((Boolean) this.current.invoke()).booleanValue()) {
            Long lContentGenerationDeckId = StudySetNetworkPolicy.INSTANCE.contentGenerationDeckId(method, path);
            return lContentGenerationDeckId != null && this.decks.contains(lContentGenerationDeckId);
        }
        this.decks.clear();
        return false;
    }

    public final void grant(long deckId) {
        if (deckId <= 0 || !((Boolean) this.current.invoke()).booleanValue()) {
            return;
        }
        this.decks.add(Long.valueOf(deckId));
    }
}
