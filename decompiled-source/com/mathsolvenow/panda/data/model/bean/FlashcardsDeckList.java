package com.mathsolvenow.panda.data.model.bean;

import com.google.gson.JsonElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlashcardsResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/FlashcardsDeckList;", "", "decks", "", "Lcom/google/gson/JsonElement;", "sharedWithMe", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getDecks", "()Ljava/util/List;", "getSharedWithMe", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FlashcardsDeckList {

    @Nullable
    private final List<JsonElement> decks;

    @Nullable
    private final List<JsonElement> sharedWithMe;

    /* JADX WARN: Illegal instructions before constructor call */
    public FlashcardsDeckList() {
        List list = null;
        this(list, list, 3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlashcardsDeckList copy$default(FlashcardsDeckList flashcardsDeckList, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = flashcardsDeckList.decks;
        }
        if ((i & 2) != 0) {
            list2 = flashcardsDeckList.sharedWithMe;
        }
        return flashcardsDeckList.copy(list, list2);
    }

    @Nullable
    public final List<JsonElement> component1() {
        return this.decks;
    }

    @Nullable
    public final List<JsonElement> component2() {
        return this.sharedWithMe;
    }

    @NotNull
    public final FlashcardsDeckList copy(@Nullable List<? extends JsonElement> decks, @Nullable List<? extends JsonElement> sharedWithMe) {
        return new FlashcardsDeckList(decks, sharedWithMe);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlashcardsDeckList)) {
            return false;
        }
        FlashcardsDeckList flashcardsDeckList = (FlashcardsDeckList) other;
        return Intrinsics.areEqual(this.decks, flashcardsDeckList.decks) && Intrinsics.areEqual(this.sharedWithMe, flashcardsDeckList.sharedWithMe);
    }

    @Nullable
    public final List<JsonElement> getDecks() {
        return this.decks;
    }

    @Nullable
    public final List<JsonElement> getSharedWithMe() {
        return this.sharedWithMe;
    }

    public int hashCode() {
        List<JsonElement> list = this.decks;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<JsonElement> list2 = this.sharedWithMe;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlashcardsDeckList(decks=" + this.decks + ", sharedWithMe=" + this.sharedWithMe + ")";
    }

    public FlashcardsDeckList(@Nullable List<? extends JsonElement> list, @Nullable List<? extends JsonElement> list2) {
        this.decks = list;
        this.sharedWithMe = list2;
    }

    public /* synthetic */ FlashcardsDeckList(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }
}
