package com.mathsolvenow.panda.ui.detail;

import androidx.annotation.Keep;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/JsonRenderCategory;", "", "typeName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTypeName", "()Ljava/lang/String;", "QUESTION_SINGLE", "QUESTION_MULTIPLE", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum JsonRenderCategory {
    QUESTION_SINGLE("question_single"),
    QUESTION_MULTIPLE("question_multiple");


    @NotNull
    private final String typeName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/JsonRenderCategory$Companion;", "", "<init>", "()V", "fromTypeName", "Lcom/mathsolvenow/panda/ui/detail/JsonRenderCategory;", RewardPlus.NAME, "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSolveDetailEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveDetailEvent.kt\ncom/mathsolvenow/panda/ui/detail/JsonRenderCategory$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,373:1\n1#2:374\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final JsonRenderCategory fromTypeName(@Nullable String name) {
            Object next;
            Iterator it = JsonRenderCategory.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((JsonRenderCategory) next).getTypeName(), name)) {
                    return (JsonRenderCategory) next;
                }
            }
            next = null;
            return (JsonRenderCategory) next;
        }

        public Companion() {
        }
    }

    JsonRenderCategory(String str) {
        this.typeName = str;
    }

    @NotNull
    public static EnumEntries<JsonRenderCategory> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getTypeName() {
        return this.typeName;
    }
}
