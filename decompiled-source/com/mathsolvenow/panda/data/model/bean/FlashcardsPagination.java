package com.mathsolvenow.panda.data.model.bean;

import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlashcardsResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/FlashcardsPagination;", "", AppWebPayload.PRESENTATION_PAGE, "", "limit", "total", "totalPages", "hasNext", "", "hasPrev", "<init>", "(IIIIZZ)V", "getPage", "()I", "getLimit", "getTotal", "getTotalPages", "getHasNext", "()Z", "getHasPrev", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FlashcardsPagination {
    private final boolean hasNext;
    private final boolean hasPrev;
    private final int limit;
    private final int page;
    private final int total;
    private final int totalPages;

    public FlashcardsPagination() {
        this(0, 0, 0, 0, false, false, 63, null);
    }

    public static /* synthetic */ FlashcardsPagination copy$default(FlashcardsPagination flashcardsPagination, int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = flashcardsPagination.page;
        }
        if ((i5 & 2) != 0) {
            i2 = flashcardsPagination.limit;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = flashcardsPagination.total;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = flashcardsPagination.totalPages;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            z = flashcardsPagination.hasNext;
        }
        boolean z3 = z;
        if ((i5 & 32) != 0) {
            z2 = flashcardsPagination.hasPrev;
        }
        return flashcardsPagination.copy(i, i6, i7, i8, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalPages() {
        return this.totalPages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasNext() {
        return this.hasNext;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasPrev() {
        return this.hasPrev;
    }

    @NotNull
    public final FlashcardsPagination copy(int page, int limit, int total, int totalPages, boolean hasNext, boolean hasPrev) {
        return new FlashcardsPagination(page, limit, total, totalPages, hasNext, hasPrev);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlashcardsPagination)) {
            return false;
        }
        FlashcardsPagination flashcardsPagination = (FlashcardsPagination) other;
        return this.page == flashcardsPagination.page && this.limit == flashcardsPagination.limit && this.total == flashcardsPagination.total && this.totalPages == flashcardsPagination.totalPages && this.hasNext == flashcardsPagination.hasNext && this.hasPrev == flashcardsPagination.hasPrev;
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final boolean getHasPrev() {
        return this.hasPrev;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.page) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.totalPages)) * 31) + Boolean.hashCode(this.hasNext)) * 31) + Boolean.hashCode(this.hasPrev);
    }

    @NotNull
    public String toString() {
        return "FlashcardsPagination(page=" + this.page + ", limit=" + this.limit + ", total=" + this.total + ", totalPages=" + this.totalPages + ", hasNext=" + this.hasNext + ", hasPrev=" + this.hasPrev + ")";
    }

    public FlashcardsPagination(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.page = i;
        this.limit = i2;
        this.total = i3;
        this.totalPages = i4;
        this.hasNext = z;
        this.hasPrev = z2;
    }

    public /* synthetic */ FlashcardsPagination(int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? false : z2);
    }
}
