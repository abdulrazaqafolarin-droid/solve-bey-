package com.mathsolvenow.libbase.viewmodel;

import androidx.lifecycle.ViewModel;
import com.mathsolvenow.libbase.callback.livedata.event.EventLiveData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0004\u001a\u00060\u0005R\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "loadingChange", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel$UiLoadingChange;", "getLoadingChange", "()Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel$UiLoadingChange;", "loadingChange$delegate", "Lkotlin/Lazy;", "UiLoadingChange", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseViewModel extends ViewModel {

    /* JADX INFO: renamed from: loadingChange$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy loadingChange = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.libbase.viewmodel.a
        public final Object invoke() {
            return BaseViewModel.loadingChange_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: compiled from: BaseViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel$UiLoadingChange;", "", "<init>", "(Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;)V", "showDialog", "Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "", "getShowDialog", "()Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "showDialog$delegate", "Lkotlin/Lazy;", "dismissDialog", "", "getDismissDialog", "dismissDialog$delegate", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class UiLoadingChange {

        /* JADX INFO: renamed from: showDialog$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy showDialog = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.libbase.viewmodel.b
            public final Object invoke() {
                return BaseViewModel.UiLoadingChange.showDialog_delegate$lambda$0();
            }
        });

        /* JADX INFO: renamed from: dismissDialog$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dismissDialog = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.libbase.viewmodel.c
            public final Object invoke() {
                return BaseViewModel.UiLoadingChange.dismissDialog_delegate$lambda$1();
            }
        });

        public UiLoadingChange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EventLiveData dismissDialog_delegate$lambda$1() {
            return new EventLiveData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EventLiveData showDialog_delegate$lambda$0() {
            return new EventLiveData();
        }

        @NotNull
        public final EventLiveData<Boolean> getDismissDialog() {
            return (EventLiveData) this.dismissDialog.getValue();
        }

        @NotNull
        public final EventLiveData<String> getShowDialog() {
            return (EventLiveData) this.showDialog.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiLoadingChange loadingChange_delegate$lambda$0(BaseViewModel baseViewModel) {
        return baseViewModel.new UiLoadingChange();
    }

    @NotNull
    public final UiLoadingChange getLoadingChange() {
        return (UiLoadingChange) this.loadingChange.getValue();
    }
}
