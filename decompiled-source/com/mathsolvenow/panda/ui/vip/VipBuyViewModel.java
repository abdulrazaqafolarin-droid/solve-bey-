package com.mathsolvenow.panda.ui.vip;

import android.app.Activity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.AppStatusManager;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.qonversion.android.sdk.dto.QonversionError;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipBuyViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\u001b\u0010\u0010\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020#0\u001f2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b$\u0010%J?\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020#0\u001f2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020#0\u001f¢\u0006\u0004\b'\u0010(J+\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001f2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010%JS\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u000e2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00104\u001a\b\u0012\u0004\u0012\u000200038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\"\u00109\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010\u00150\u00150/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00102R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0015038\u0006¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u00107R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00102R\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038\u0006¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u00107R0\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR(\u0010D\u001a\u0004\u0018\u00010\u00122\b\u0010?\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR(\u0010H\u001a\u0004\u0018\u00010\u000e2\b\u0010?\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR(\u0010L\u001a\u0004\u0018\u00010+2\b\u0010?\u001a\u0004\u0018\u00010+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010PR,\u0010R\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0\u001a0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "loadProducts", "Landroid/app/Activity;", "activity", "", "from", "purchase", "(Landroid/app/Activity;Ljava/lang/String;)V", "consumePurchaseOutcome", "", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "infos", "setProducts", "(Ljava/util/List;)V", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "planType", "info", "", "isWeekPlan", "selectPlan", "(Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;Z)V", "baseId", "Lkotlin/Pair;", "", "getProductPair", "(Ljava/lang/String;)Lkotlin/Pair;", "offerId", "", "buildProjectParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "productInfo", "", "buildUpgradeClickParams", "(Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;Ljava/lang/String;)Ljava/util/Map;", "extra", "buildProductAnalyticsParams", "(Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "f", "planInfo", "", "planUnitMonth", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;Ljava/lang/Integer;Z)Ljava/util/Map;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog;", "mutableCatalog", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "catalog", "Landroidx/lifecycle/LiveData;", "getCatalog", "()Landroidx/lifecycle/LiveData;", "kotlin.jvm.PlatformType", "mutablePurchasing", "purchasing", "getPurchasing", "mutablePurchaseOutcome", "purchaseOutcome", "getPurchaseOutcome", "value", "currentProducts", "Ljava/util/List;", "getCurrentProducts", "()Ljava/util/List;", "selectedPlanType", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "getSelectedPlanType", "()Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "selectedInfo", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "getSelectedInfo", "()Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "unitMonth", "Ljava/lang/Integer;", "getUnitMonth", "()Ljava/lang/Integer;", "Z", "", "productPairMap", "Ljava/util/Map;", "Catalog", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipBuyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipBuyViewModel.kt\ncom/mathsolvenow/panda/ui/vip/VipBuyViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,192:1\n1869#2,2:193\n*S KotlinDebug\n*F\n+ 1 VipBuyViewModel.kt\ncom/mathsolvenow/panda/ui/vip/VipBuyViewModel\n*L\n106#1:193,2\n*E\n"})
public final class VipBuyViewModel extends BaseViewModel {

    @NotNull
    private final LiveData<Catalog> catalog;

    @NotNull
    private List<VipProductInfo> currentProducts;
    private boolean isWeekPlan;

    @NotNull
    private final MutableLiveData<Catalog> mutableCatalog;

    @NotNull
    private final MutableLiveData<String> mutablePurchaseOutcome;

    @NotNull
    private final MutableLiveData<Boolean> mutablePurchasing;

    @NotNull
    private final Map<String, Pair<Double, String>> productPairMap;

    @NotNull
    private final LiveData<String> purchaseOutcome;

    @NotNull
    private final LiveData<Boolean> purchasing;

    @Nullable
    private VipProductInfo selectedInfo;

    @Nullable
    private VipProductInfo.PlanType selectedPlanType;

    @Nullable
    private Integer unitMonth;

    /* JADX INFO: compiled from: VipBuyViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog;", "", "Loading", "Ready", "Failed", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Failed;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Loading;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Ready;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Catalog {

        /* JADX INFO: compiled from: VipBuyViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Failed;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog;", "", "playStoreError", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Failed;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getPlayStoreError", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements Catalog {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean playStoreError;

            public Failed(boolean z) {
                this.playStoreError = z;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = failed.playStoreError;
                }
                return failed.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getPlayStoreError() {
                return this.playStoreError;
            }

            @NotNull
            public final Failed copy(boolean playStoreError) {
                return new Failed(playStoreError);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.playStoreError == ((Failed) other).playStoreError;
            }

            public final boolean getPlayStoreError() {
                return this.playStoreError;
            }

            public int hashCode() {
                return Boolean.hashCode(this.playStoreError);
            }

            @NotNull
            public String toString() {
                return "Failed(playStoreError=" + this.playStoreError + ")";
            }
        }

        /* JADX INFO: compiled from: VipBuyViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Loading;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Loading implements Catalog {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof Loading);
            }

            public int hashCode() {
                return -235332353;
            }

            @NotNull
            public String toString() {
                return "Loading";
            }
        }

        /* JADX INFO: compiled from: VipBuyViewModel.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Ready;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog;", "", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "products", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel$Catalog$Ready;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getProducts", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ready implements Catalog {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<VipProductInfo> products;

            public Ready(@NotNull List<VipProductInfo> list) {
                Intrinsics.checkNotNullParameter(list, "products");
                this.products = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ready copy$default(Ready ready, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = ready.products;
                }
                return ready.copy(list);
            }

            @NotNull
            public final List<VipProductInfo> component1() {
                return this.products;
            }

            @NotNull
            public final Ready copy(@NotNull List<VipProductInfo> products) {
                Intrinsics.checkNotNullParameter(products, "products");
                return new Ready(products);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ready) && Intrinsics.areEqual(this.products, ((Ready) other).products);
            }

            @NotNull
            public final List<VipProductInfo> getProducts() {
                return this.products;
            }

            public int hashCode() {
                return this.products.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ready(products=" + this.products + ")";
            }
        }
    }

    public VipBuyViewModel() {
        MutableLiveData<Catalog> mutableLiveData = new MutableLiveData<>();
        this.mutableCatalog = mutableLiveData;
        this.catalog = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this.mutablePurchasing = mutableLiveData2;
        this.purchasing = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this.mutablePurchaseOutcome = mutableLiveData3;
        this.purchaseOutcome = mutableLiveData3;
        this.currentProducts = CollectionsKt.emptyList();
        this.productPairMap = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map buildProductAnalyticsParams$default(VipBuyViewModel vipBuyViewModel, VipProductInfo vipProductInfo, String str, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return vipBuyViewModel.buildProductAnalyticsParams(vipProductInfo, str, map);
    }

    public static final Unit h(VipBuyViewModel vipBuyViewModel, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        vipBuyViewModel.mutableCatalog.setValue(new Catalog.Ready(AppKt.getQsViewModel().getVipProductInfoList()));
        return Unit.INSTANCE;
    }

    public static final Unit i(VipBuyViewModel vipBuyViewModel, QonversionError qonversionError) {
        Intrinsics.checkNotNullParameter(qonversionError, "error");
        vipBuyViewModel.mutableCatalog.setValue(new Catalog.Failed(StringsKt.contains(qonversionError.getDescription(), "Play Store", true)));
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Google_Play_Query_Fail, MapsKt.mapOf(TuplesKt.to("error", qonversionError.getDescription())));
        return Unit.INSTANCE;
    }

    public static final Unit j(VipProductInfo vipProductInfo, VipBuyViewModel vipBuyViewModel, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        if (!vipProductInfo.getHasTrial()) {
            AdjustLogger.logEvent$default(AdjustLogger.INSTANCE, "jmex2g", null, 2, null);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Google_Play_Pay_Success, vipBuyViewModel.f(vipProductInfo, str));
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Google_Play_Subscribe_Success, vipBuyViewModel.f(vipProductInfo, str));
        SNAnalytics.INSTANCE.logEvent("Pay_Success", "pawekm");
        AdjustLogger.logEvent$default(AdjustLogger.INSTANCE, "tnru7j", null, 2, null);
        vipBuyViewModel.mutablePurchasing.setValue(Boolean.FALSE);
        vipBuyViewModel.mutablePurchaseOutcome.setValue("purchased");
        return Unit.INSTANCE;
    }

    public static final Unit k(VipBuyViewModel vipBuyViewModel, VipProductInfo vipProductInfo, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(str2, "description");
        vipBuyViewModel.mutablePurchasing.setValue(Boolean.FALSE);
        vipBuyViewModel.mutablePurchaseOutcome.setValue(z ? "dismissed" : "failed");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Google_Play_Pay_Fail, MapsKt.plus(vipBuyViewModel.f(vipProductInfo, str), TuplesKt.to("error", str2)));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void selectPlan$default(VipBuyViewModel vipBuyViewModel, VipProductInfo.PlanType planType, VipProductInfo vipProductInfo, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        vipBuyViewModel.selectPlan(planType, vipProductInfo, z);
    }

    @NotNull
    public final Map<String, Object> buildProductAnalyticsParams(@NotNull VipProductInfo productInfo, @NotNull String from, @NotNull Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(f(productInfo, from));
        linkedHashMap.put("productID", productInfo.getBasePlanId());
        linkedHashMap.put("channel", productInfo.getChannel().name());
        linkedHashMap.put("planType", productInfo.getPlanType().name());
        String priceId = productInfo.getPriceId();
        if (priceId == null) {
            priceId = "";
        }
        linkedHashMap.put("priceId", priceId);
        linkedHashMap.put("hasTrial", Boolean.valueOf(productInfo.getHasTrial()));
        linkedHashMap.put("hasDiscount", Boolean.valueOf(productInfo.getHasDiscount()));
        linkedHashMap.put("currencyCode", productInfo.getCurrencyCode());
        linkedHashMap.put("totalPriceAmount", Double.valueOf(productInfo.getTotalPriceAmount()));
        linkedHashMap.putAll(extra);
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, String> buildProjectParams(@Nullable String baseId, @Nullable String offerId, @NotNull String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return g(baseId, offerId, from, this.selectedInfo, this.unitMonth, this.isWeekPlan);
    }

    @NotNull
    public final Map<String, Object> buildUpgradeClickParams(@NotNull VipProductInfo productInfo, @NotNull String from) {
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        return buildProductAnalyticsParams(productInfo, from, MapsKt.mapOf(TuplesKt.to("isLogin", (userInfo == null || !userInfo.isValidUser()) ? "unlogged" : "logged")));
    }

    public final void consumePurchaseOutcome() {
        this.mutablePurchaseOutcome.setValue((Object) null);
    }

    public final Map<String, String> f(VipProductInfo productInfo, String from) {
        return g(productInfo.getBasePlanId(), productInfo.getOfferId(), from, productInfo, Integer.valueOf(productInfo.getUnitMonth()), productInfo.isWeekPlan());
    }

    public final Map<String, String> g(String baseId, String offerId, String from, VipProductInfo planInfo, Integer planUnitMonth, boolean isWeekPlan) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (baseId == null) {
            baseId = "";
        }
        linkedHashMap.put("baseId", baseId);
        if (offerId == null) {
            offerId = "";
        }
        linkedHashMap.put("offerId", offerId);
        if (isWeekPlan) {
            str = "1week";
        } else if (planUnitMonth != null && planUnitMonth.intValue() == 3) {
            str = "3month";
        } else if (planUnitMonth != null && planUnitMonth.intValue() == 1) {
            str = "1month";
        } else {
            str = (planInfo == null || !planInfo.getHasTrial()) ? "12month" : "12monthFreeTrial";
        }
        linkedHashMap.put("planId", str);
        linkedHashMap.put("from", from);
        return linkedHashMap;
    }

    @NotNull
    public final LiveData<Catalog> getCatalog() {
        return this.catalog;
    }

    @NotNull
    public final List<VipProductInfo> getCurrentProducts() {
        return this.currentProducts;
    }

    @Nullable
    public final Pair<Double, String> getProductPair(@Nullable String baseId) {
        return this.productPairMap.get(baseId);
    }

    @NotNull
    public final LiveData<String> getPurchaseOutcome() {
        return this.purchaseOutcome;
    }

    @NotNull
    public final LiveData<Boolean> getPurchasing() {
        return this.purchasing;
    }

    @Nullable
    public final VipProductInfo getSelectedInfo() {
        return this.selectedInfo;
    }

    @Nullable
    public final VipProductInfo.PlanType getSelectedPlanType() {
        return this.selectedPlanType;
    }

    @Nullable
    public final Integer getUnitMonth() {
        return this.unitMonth;
    }

    public final void loadProducts() {
        Object value = this.mutableCatalog.getValue();
        Catalog.Loading loading = Catalog.Loading.INSTANCE;
        if (Intrinsics.areEqual(value, loading)) {
            return;
        }
        if (AppStatusManager.INSTANCE.getAppStatus() == 0) {
            AppKt.getQsViewModel().initBilling();
        }
        this.mutableCatalog.setValue(loading);
        AppKt.getQsViewModel().queryInAppPurchases(new Function1() { // from class: com.mathsolvenow.panda.ui.vip.w
            public final Object invoke(Object obj) {
                return VipBuyViewModel.h(this.a, (List) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.x
            public final Object invoke(Object obj) {
                return VipBuyViewModel.i(this.a, (QonversionError) obj);
            }
        });
    }

    public final void purchase(@NotNull Activity activity, @NotNull final String from) {
        final VipProductInfo vipProductInfo;
        Integer num;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Object value = this.mutablePurchasing.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || (vipProductInfo = this.selectedInfo) == null || (num = this.unitMonth) == null) {
            return;
        }
        int iIntValue = num.intValue();
        this.mutablePurchasing.setValue(bool);
        AppKt.getQsViewModel().initThreeIds();
        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("开启了购买");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.IAP_Purchasing, MapsKt.mapOf(TuplesKt.to("productID", vipProductInfo.getBasePlanId())));
        AdjustLogger.logEvent$default(AdjustLogger.INSTANCE, "lbxbmt", null, 2, null);
        Pair<Double, String> productPair = getProductPair(vipProductInfo.getBasePlanId());
        QSViewModel qsViewModel = AppKt.getQsViewModel();
        String basePlanId = vipProductInfo.getBasePlanId();
        String offerId = vipProductInfo.getOfferId();
        double dDoubleValue = productPair != null ? ((Number) productPair.getFirst()).doubleValue() : 0.0d;
        String str = productPair != null ? (String) productPair.getSecond() : null;
        qsViewModel.purchase(activity, basePlanId, offerId, iIntValue, dDoubleValue, str == null ? "" : str, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.u
            public final Object invoke(Object obj) {
                return VipBuyViewModel.j(vipProductInfo, this, from, (Map) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.vip.v
            public final Object invoke(Object obj, Object obj2) {
                return VipBuyViewModel.k(this.a, vipProductInfo, from, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        });
        firebaseLogger.logEvent(FirebaseEvent.Plus_Benefits_Page_Upgrade_Click, buildUpgradeClickParams(vipProductInfo, from));
    }

    public final void selectPlan(@NotNull VipProductInfo.PlanType planType, @Nullable VipProductInfo info, boolean isWeekPlan) {
        Intrinsics.checkNotNullParameter(planType, "planType");
        this.selectedPlanType = planType;
        this.selectedInfo = info;
        this.unitMonth = info != null ? Integer.valueOf(info.getUnitMonth()) : null;
        boolean z = true;
        if (!isWeekPlan && (info == null || !info.isWeekPlan())) {
            z = false;
        }
        this.isWeekPlan = z;
    }

    public final void setProducts(@NotNull List<VipProductInfo> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        this.currentProducts = infos;
        this.productPairMap.clear();
        for (VipProductInfo vipProductInfo : infos) {
            this.productPairMap.put(vipProductInfo.getBasePlanId(), new Pair<>(Double.valueOf(vipProductInfo.getTotalPriceAmount()), vipProductInfo.getCurrencyCode()));
        }
    }
}
