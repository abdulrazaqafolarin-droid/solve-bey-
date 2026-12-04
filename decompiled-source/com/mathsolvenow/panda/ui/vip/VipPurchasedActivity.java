package com.mathsolvenow.panda.ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.StringUtils;
import com.mathsolvenow.libbase.activity.BaseVmActivity;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.databinding.ActivityVipPurchasedBinding;
import com.mathsolvenow.panda.ui.dialog.CancelSubscriptionDialog;
import com.mathsolvenow.panda.ui.dialog.ManageSubscriptionDialog;
import com.mathsolvenow.panda.ui.dialog.SubscriptionResultDialog;
import com.mathsolvenow.panda.ui.view.StatusBarHolderLinearLayout;
import com.mathsolvenow.panda.ui.view.VipPurchasedView;
import com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet;
import com.mathsolvenow.panda.viewmodel.UserEntitlementBean;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipPurchasedActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J-\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipPurchasedActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityVipPurchasedBinding;", "<init>", "()V", "", "y", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "", "subscriptionId", "H", "(Ljava/lang/String;)V", "", "expiresTimestamp", "v", "(Ljava/lang/String;J)V", "w", "J", "K", "A", "eventName", "E", "(Ljava/lang/String;Ljava/lang/String;J)V", "timestamp", "x", "(J)Ljava/lang/String;", OnboardingCalendarSheet.DATE_KEY, "G", "(Ljava/lang/String;)J", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipPurchasedActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipPurchasedActivity.kt\ncom/mathsolvenow/panda/ui/vip/VipPurchasedActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class VipPurchasedActivity extends BaseActivity<VipBuyViewModel, ActivityVipPurchasedBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String LOG_TAG = "VipPurchased";

    /* JADX INFO: compiled from: VipPurchasedActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipPurchasedActivity$Companion;", "", "<init>", "()V", "LOG_TAG", "", "start", "", "context", "Landroid/content/Context;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) VipPurchasedActivity.class));
        }

        public Companion() {
        }
    }

    public static final Unit B(final VipPurchasedActivity vipPurchasedActivity, SubscriptionInfo subscriptionInfo, final String str) {
        Intrinsics.checkNotNullParameter(str, "subscriptionId");
        vipPurchasedActivity.E(FirebaseEvent.SP_Subscription_Manage_Show, str, subscriptionInfo.getExpiredTimestamp());
        ManageSubscriptionDialog manageSubscriptionDialogNewInstance$default = ManageSubscriptionDialog.Companion.newInstance$default(ManageSubscriptionDialog.INSTANCE, subscriptionInfo.getExpiredTimestamp(), new Function0() { // from class: com.mathsolvenow.panda.ui.vip.b0
            public final Object invoke() {
                return VipPurchasedActivity.C(this.a, str);
            }
        }, null, 4, null);
        FragmentManager supportFragmentManager = vipPurchasedActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        manageSubscriptionDialogNewInstance$default.show(supportFragmentManager, "manage_subscription");
        return Unit.INSTANCE;
    }

    public static final Unit C(VipPurchasedActivity vipPurchasedActivity, String str) {
        vipPurchasedActivity.H(str);
        return Unit.INSTANCE;
    }

    public static final Unit D(VipPurchasedActivity vipPurchasedActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "subscriptionId");
        vipPurchasedActivity.w(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void F(VipPurchasedActivity vipPurchasedActivity, String str, String str2, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        vipPurchasedActivity.E(str, str2, j);
    }

    public static final Unit I(VipPurchasedActivity vipPurchasedActivity, String str) {
        SubscriptionInfo backendSubscriptionInfo = CacheUtil.INSTANCE.getBackendSubscriptionInfo();
        long expiredTimestamp = backendSubscriptionInfo != null ? backendSubscriptionInfo.getExpiredTimestamp() : 0L;
        vipPurchasedActivity.E(FirebaseEvent.SP_Subscription_Cancel_Click, str, expiredTimestamp);
        vipPurchasedActivity.v(str, expiredTimestamp);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void y() {
        StatusBarHolderLinearLayout statusBarHolderLinearLayout = ((ActivityVipPurchasedBinding) getMDatabind()).layoutVipRoot;
        Intrinsics.checkNotNullExpressionValue(statusBarHolderLinearLayout, "layoutVipRoot");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(statusBarHolderLinearLayout, false, false, false, true, false, false, false, 112, null);
        ViewExtKt.clickNoRepeat$default(((ActivityVipPurchasedBinding) getMDatabind()).titleView.getBackButton(), 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.y
            public final Object invoke(Object obj) {
                return VipPurchasedActivity.z(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z(VipPurchasedActivity vipPurchasedActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        vipPurchasedActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        String userExpirationDate;
        String string;
        UserEntitlementBean userEntitlement = AppKt.getQsViewModel().getUserEntitlement();
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        final SubscriptionInfo backendSubscriptionInfo = cacheUtil.getBackendSubscriptionInfo();
        if (backendSubscriptionInfo == null || !cacheUtil.isBackendPlusUser(backendSubscriptionInfo)) {
            backendSubscriptionInfo = null;
        }
        if (userEntitlement == null) {
            userExpirationDate = "";
        } else {
            userExpirationDate = TextUtils.isEmpty(userEntitlement.getExpirationDate()) ? userEntitlement.getUserExpirationDate() : userEntitlement.getExpirationDate();
            if (userExpirationDate == null) {
                userExpirationDate = "";
            }
        }
        long jG = G(userExpirationDate);
        int i = R.string.renews_on;
        if (backendSubscriptionInfo == null || backendSubscriptionInfo.getExpiredTimestamp() < jG) {
            if (userEntitlement != null) {
                ((ActivityVipPurchasedBinding) getMDatabind()).vipPurchasedView.setVipInfo(userEntitlement.getMonth(), StringUtils.getString(R.string.renews_on) + " " + userExpirationDate);
                return;
            }
            return;
        }
        String strX = x(backendSubscriptionInfo.getExpiredTimestamp());
        if (backendSubscriptionInfo.isCancel()) {
            i = R.string.expires_on;
        }
        if (TextUtils.isEmpty(strX)) {
            string = StringUtils.getString(i);
        } else {
            string = StringUtils.getString(i) + " " + strX;
        }
        VipPurchasedView vipPurchasedView = ((ActivityVipPurchasedBinding) getMDatabind()).vipPurchasedView;
        double period = backendSubscriptionInfo.getPeriod();
        Intrinsics.checkNotNull(string);
        vipPurchasedView.setVipInfo(period, string);
        ((ActivityVipPurchasedBinding) getMDatabind()).vipPurchasedView.initManageEntry(backendSubscriptionInfo, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.z
            public final Object invoke(Object obj) {
                return VipPurchasedActivity.B(this.a, backendSubscriptionInfo, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.a0
            public final Object invoke(Object obj) {
                return VipPurchasedActivity.D(this.a, (String) obj);
            }
        });
    }

    public final void E(String eventName, String subscriptionId, long expiresTimestamp) {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("source", LOG_TAG)});
        if (subscriptionId != null) {
            if (StringsKt.isBlank(subscriptionId)) {
                subscriptionId = null;
            }
            if (subscriptionId != null) {
                mapMutableMapOf.put("subscriptionId", subscriptionId);
            }
        }
        if (expiresTimestamp > 0) {
            mapMutableMapOf.put("expiresTimestamp", Long.valueOf(expiresTimestamp));
        }
        FirebaseLogger.INSTANCE.logEvent(eventName, mapMutableMapOf);
    }

    public final long G(String date) {
        if (TextUtils.isEmpty(date)) {
            return 0L;
        }
        try {
            Date date2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(date);
            if (date2 != null) {
                return date2.getTime();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final void H(final String subscriptionId) {
        F(this, FirebaseEvent.SP_Subscription_Cancel_Confirm_Show, subscriptionId, 0L, 4, null);
        CancelSubscriptionDialog cancelSubscriptionDialogNewInstance$default = CancelSubscriptionDialog.Companion.newInstance$default(CancelSubscriptionDialog.INSTANCE, new Function0() { // from class: com.mathsolvenow.panda.ui.vip.c0
            public final Object invoke() {
                return VipPurchasedActivity.I(this.a, subscriptionId);
            }
        }, null, 2, null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        cancelSubscriptionDialogNewInstance$default.show(supportFragmentManager, "cancel_subscription");
    }

    public final void J(String subscriptionId, long expiresTimestamp) {
        E(FirebaseEvent.SP_Subscription_Cancel_Result_Show, subscriptionId, expiresTimestamp);
        SubscriptionResultDialog subscriptionResultDialogNewCancelInstance = SubscriptionResultDialog.INSTANCE.newCancelInstance(expiresTimestamp);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        subscriptionResultDialogNewCancelInstance.show(supportFragmentManager, "subscription_cancel_result");
    }

    public final void K(String subscriptionId) {
        F(this, FirebaseEvent.SP_Reactivate_Result_Show, subscriptionId, 0L, 4, null);
        SubscriptionResultDialog subscriptionResultDialogNewReactivateInstance = SubscriptionResultDialog.INSTANCE.newReactivateInstance();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        subscriptionResultDialogNewReactivateInstance.show(supportFragmentManager, "subscription_reactivate_result");
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        y();
        A();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Plus_Benefits_subscribed_Page_Show);
    }

    public final void v(String subscriptionId, long expiresTimestamp) {
        BaseVmActivity.showLoading$default(this, null, false, 1, null);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new VipPurchasedActivity$doCancel$1(subscriptionId, this, expiresTimestamp, null), 2, (Object) null);
    }

    public final void w(String subscriptionId) {
        F(this, FirebaseEvent.SP_Reactivate_Click, subscriptionId, 0L, 4, null);
        BaseVmActivity.showLoading$default(this, null, false, 1, null);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), (CoroutineStart) null, new VipPurchasedActivity$doReactivate$1(subscriptionId, this, null), 2, (Object) null);
    }

    public final String x(long timestamp) {
        if (timestamp <= 0) {
            return "";
        }
        try {
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(timestamp));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return "";
        }
    }
}
