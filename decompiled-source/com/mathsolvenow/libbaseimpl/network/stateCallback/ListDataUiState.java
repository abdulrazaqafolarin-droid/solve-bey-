package com.mathsolvenow.libbaseimpl.network.stateCallback;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ListDataUiState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B[\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\rHÆ\u0003Je\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\rHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0010R!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/network/stateCallback/ListDataUiState;", "T", "", "isSuccess", "", "errMessage", "", "isRefresh", "isEmpty", "hasMore", "isFirstEmpty", "listData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(ZLjava/lang/String;ZZZZLjava/util/ArrayList;)V", "()Z", "getErrMessage", "()Ljava/lang/String;", "getHasMore", "getListData", "()Ljava/util/ArrayList;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ListDataUiState<T> {

    @NotNull
    private final String errMessage;
    private final boolean hasMore;
    private final boolean isEmpty;
    private final boolean isFirstEmpty;
    private final boolean isRefresh;
    private final boolean isSuccess;

    @NotNull
    private final ArrayList<T> listData;

    public ListDataUiState(boolean z, @NotNull String str, boolean z2, boolean z3, boolean z4, boolean z5, @NotNull ArrayList<T> arrayList) {
        Intrinsics.checkNotNullParameter(str, "errMessage");
        Intrinsics.checkNotNullParameter(arrayList, "listData");
        this.isSuccess = z;
        this.errMessage = str;
        this.isRefresh = z2;
        this.isEmpty = z3;
        this.hasMore = z4;
        this.isFirstEmpty = z5;
        this.listData = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListDataUiState copy$default(ListDataUiState listDataUiState, boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            z = listDataUiState.isSuccess;
        }
        if ((i & 2) != 0) {
            str = listDataUiState.errMessage;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z2 = listDataUiState.isRefresh;
        }
        boolean z6 = z2;
        if ((i & 8) != 0) {
            z3 = listDataUiState.isEmpty;
        }
        boolean z7 = z3;
        if ((i & 16) != 0) {
            z4 = listDataUiState.hasMore;
        }
        boolean z8 = z4;
        if ((i & 32) != 0) {
            z5 = listDataUiState.isFirstEmpty;
        }
        boolean z9 = z5;
        if ((i & 64) != 0) {
            arrayList = listDataUiState.listData;
        }
        return listDataUiState.copy(z, str2, z6, z7, z8, z9, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrMessage() {
        return this.errMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsRefresh() {
        return this.isRefresh;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasMore() {
        return this.hasMore;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFirstEmpty() {
        return this.isFirstEmpty;
    }

    @NotNull
    public final ArrayList<T> component7() {
        return this.listData;
    }

    @NotNull
    public final ListDataUiState<T> copy(boolean isSuccess, @NotNull String errMessage, boolean isRefresh, boolean isEmpty, boolean hasMore, boolean isFirstEmpty, @NotNull ArrayList<T> listData) {
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        Intrinsics.checkNotNullParameter(listData, "listData");
        return new ListDataUiState<>(isSuccess, errMessage, isRefresh, isEmpty, hasMore, isFirstEmpty, listData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListDataUiState)) {
            return false;
        }
        ListDataUiState listDataUiState = (ListDataUiState) other;
        return this.isSuccess == listDataUiState.isSuccess && Intrinsics.areEqual(this.errMessage, listDataUiState.errMessage) && this.isRefresh == listDataUiState.isRefresh && this.isEmpty == listDataUiState.isEmpty && this.hasMore == listDataUiState.hasMore && this.isFirstEmpty == listDataUiState.isFirstEmpty && Intrinsics.areEqual(this.listData, listDataUiState.listData);
    }

    @NotNull
    public final String getErrMessage() {
        return this.errMessage;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final ArrayList<T> getListData() {
        return this.listData;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isSuccess) * 31) + this.errMessage.hashCode()) * 31) + Boolean.hashCode(this.isRefresh)) * 31) + Boolean.hashCode(this.isEmpty)) * 31) + Boolean.hashCode(this.hasMore)) * 31) + Boolean.hashCode(this.isFirstEmpty)) * 31) + this.listData.hashCode();
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    public final boolean isFirstEmpty() {
        return this.isFirstEmpty;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public String toString() {
        return "ListDataUiState(isSuccess=" + this.isSuccess + ", errMessage=" + this.errMessage + ", isRefresh=" + this.isRefresh + ", isEmpty=" + this.isEmpty + ", hasMore=" + this.hasMore + ", isFirstEmpty=" + this.isFirstEmpty + ", listData=" + this.listData + ")";
    }

    public /* synthetic */ ListDataUiState(boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) == 0 ? z5 : false, (i & 64) != 0 ? new ArrayList() : arrayList);
    }
}
