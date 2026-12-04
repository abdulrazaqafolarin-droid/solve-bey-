package com.mathsolvenow.panda.app.event;

import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/app/event/AppViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "isUserHasOpenCoinsMode", "Landroidx/lifecycle/MutableLiveData;", "", "()Landroidx/lifecycle/MutableLiveData;", "setUserHasOpenCoinsMode", "(Landroidx/lifecycle/MutableLiveData;)V", "isUserHasOpenFreeMode", "setUserHasOpenFreeMode", "coinsCount", "", "getCoinsCount", "setCoinsCount", "balanceCount", "", "getBalanceCount", "setBalanceCount", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppViewModel extends BaseViewModel {

    @NotNull
    private MutableLiveData<Boolean> isUserHasOpenCoinsMode = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<Boolean> isUserHasOpenFreeMode = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<Integer> coinsCount = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<String> balanceCount = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> getBalanceCount() {
        return this.balanceCount;
    }

    @NotNull
    public final MutableLiveData<Integer> getCoinsCount() {
        return this.coinsCount;
    }

    @NotNull
    public final MutableLiveData<Boolean> isUserHasOpenCoinsMode() {
        return this.isUserHasOpenCoinsMode;
    }

    @NotNull
    public final MutableLiveData<Boolean> isUserHasOpenFreeMode() {
        return this.isUserHasOpenFreeMode;
    }

    public final void setBalanceCount(@NotNull MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.balanceCount = mutableLiveData;
    }

    public final void setCoinsCount(@NotNull MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.coinsCount = mutableLiveData;
    }

    public final void setUserHasOpenCoinsMode(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isUserHasOpenCoinsMode = mutableLiveData;
    }

    public final void setUserHasOpenFreeMode(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isUserHasOpenFreeMode = mutableLiveData;
    }
}
