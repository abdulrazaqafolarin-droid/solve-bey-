package com.mathsolvenow.panda.app.ad.manager;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\"\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J~\u0010\u0016\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u000fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u000fR)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0013R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0015¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "", "Lkotlin/Function1;", "", "", "onAdShowSuccess", "onAdClosed", "onAdClick", "Lkotlin/Function2;", "onAdFailedToShow", "Lkotlin/Function0;", "onAdFailedOfReject", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "component1", "()Lkotlin/jvm/functions/Function1;", "component2", "component3", "component4", "()Lkotlin/jvm/functions/Function2;", "component5", "()Lkotlin/jvm/functions/Function0;", "copy", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/jvm/functions/Function1;", "getOnAdShowSuccess", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOnAdClosed", "c", "getOnAdClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "getOnAdFailedToShow", "e", "Lkotlin/jvm/functions/Function0;", "getOnAdFailedOfReject", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdCallbacks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> onAdShowSuccess;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> onAdClosed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> onAdClick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<String, String, Unit> onAdFailedToShow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onAdFailedOfReject;

    public AdCallbacks() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdCallbacks copy$default(AdCallbacks adCallbacks, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = adCallbacks.onAdShowSuccess;
        }
        if ((i & 2) != 0) {
            function2 = adCallbacks.onAdClosed;
        }
        Function1 function5 = function2;
        if ((i & 4) != 0) {
            function3 = adCallbacks.onAdClick;
        }
        Function1 function6 = function3;
        if ((i & 8) != 0) {
            function4 = adCallbacks.onAdFailedToShow;
        }
        Function2 function7 = function4;
        if ((i & 16) != 0) {
            function0 = adCallbacks.onAdFailedOfReject;
        }
        return adCallbacks.copy(function1, function5, function6, function7, function0);
    }

    public static final Unit f(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final Unit g(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final Unit h(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final Unit i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        return Unit.INSTANCE;
    }

    public static final Unit j() {
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function1<String, Unit> component1() {
        return this.onAdShowSuccess;
    }

    @NotNull
    public final Function1<String, Unit> component2() {
        return this.onAdClosed;
    }

    @NotNull
    public final Function1<String, Unit> component3() {
        return this.onAdClick;
    }

    @NotNull
    public final Function2<String, String, Unit> component4() {
        return this.onAdFailedToShow;
    }

    @NotNull
    public final Function0<Unit> component5() {
        return this.onAdFailedOfReject;
    }

    @NotNull
    public final AdCallbacks copy(@NotNull Function1<? super String, Unit> onAdShowSuccess, @NotNull Function1<? super String, Unit> onAdClosed, @NotNull Function1<? super String, Unit> onAdClick, @NotNull Function2<? super String, ? super String, Unit> onAdFailedToShow, @NotNull Function0<Unit> onAdFailedOfReject) {
        Intrinsics.checkNotNullParameter(onAdShowSuccess, "onAdShowSuccess");
        Intrinsics.checkNotNullParameter(onAdClosed, "onAdClosed");
        Intrinsics.checkNotNullParameter(onAdClick, "onAdClick");
        Intrinsics.checkNotNullParameter(onAdFailedToShow, "onAdFailedToShow");
        Intrinsics.checkNotNullParameter(onAdFailedOfReject, "onAdFailedOfReject");
        return new AdCallbacks(onAdShowSuccess, onAdClosed, onAdClick, onAdFailedToShow, onAdFailedOfReject);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdCallbacks)) {
            return false;
        }
        AdCallbacks adCallbacks = (AdCallbacks) other;
        return Intrinsics.areEqual(this.onAdShowSuccess, adCallbacks.onAdShowSuccess) && Intrinsics.areEqual(this.onAdClosed, adCallbacks.onAdClosed) && Intrinsics.areEqual(this.onAdClick, adCallbacks.onAdClick) && Intrinsics.areEqual(this.onAdFailedToShow, adCallbacks.onAdFailedToShow) && Intrinsics.areEqual(this.onAdFailedOfReject, adCallbacks.onAdFailedOfReject);
    }

    @NotNull
    public final Function1<String, Unit> getOnAdClick() {
        return this.onAdClick;
    }

    @NotNull
    public final Function1<String, Unit> getOnAdClosed() {
        return this.onAdClosed;
    }

    @NotNull
    public final Function0<Unit> getOnAdFailedOfReject() {
        return this.onAdFailedOfReject;
    }

    @NotNull
    public final Function2<String, String, Unit> getOnAdFailedToShow() {
        return this.onAdFailedToShow;
    }

    @NotNull
    public final Function1<String, Unit> getOnAdShowSuccess() {
        return this.onAdShowSuccess;
    }

    public int hashCode() {
        return (((((((this.onAdShowSuccess.hashCode() * 31) + this.onAdClosed.hashCode()) * 31) + this.onAdClick.hashCode()) * 31) + this.onAdFailedToShow.hashCode()) * 31) + this.onAdFailedOfReject.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdCallbacks(onAdShowSuccess=" + this.onAdShowSuccess + ", onAdClosed=" + this.onAdClosed + ", onAdClick=" + this.onAdClick + ", onAdFailedToShow=" + this.onAdFailedToShow + ", onAdFailedOfReject=" + this.onAdFailedOfReject + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdCallbacks(@NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function2, @NotNull Function1<? super String, Unit> function3, @NotNull Function2<? super String, ? super String, Unit> function4, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function1, "onAdShowSuccess");
        Intrinsics.checkNotNullParameter(function2, "onAdClosed");
        Intrinsics.checkNotNullParameter(function3, "onAdClick");
        Intrinsics.checkNotNullParameter(function4, "onAdFailedToShow");
        Intrinsics.checkNotNullParameter(function0, "onAdFailedOfReject");
        this.onAdShowSuccess = function1;
        this.onAdClosed = function2;
        this.onAdClick = function3;
        this.onAdFailedToShow = function4;
        this.onAdFailedOfReject = function0;
    }

    public /* synthetic */ AdCallbacks(Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.mathsolvenow.panda.app.ad.manager.a
            public final Object invoke(Object obj) {
                return AdCallbacks.f((String) obj);
            }
        } : function1, (i & 2) != 0 ? new Function1() { // from class: com.mathsolvenow.panda.app.ad.manager.b
            public final Object invoke(Object obj) {
                return AdCallbacks.g((String) obj);
            }
        } : function2, (i & 4) != 0 ? new Function1() { // from class: com.mathsolvenow.panda.app.ad.manager.c
            public final Object invoke(Object obj) {
                return AdCallbacks.h((String) obj);
            }
        } : function3, (i & 8) != 0 ? new Function2() { // from class: com.mathsolvenow.panda.app.ad.manager.d
            public final Object invoke(Object obj, Object obj2) {
                return AdCallbacks.i((String) obj, (String) obj2);
            }
        } : function4, (i & 16) != 0 ? new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.e
            public final Object invoke() {
                return AdCallbacks.j();
            }
        } : function0);
    }
}
