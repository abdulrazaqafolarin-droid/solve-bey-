package com.mathsolvenow.panda.ui.main.me;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.auth.AuthManager;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.databinding.FragmentMeBinding;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.feedback.FeedbackActivity;
import com.mathsolvenow.panda.ui.login.LoginActivity;
import com.mathsolvenow.panda.ui.login.qr.QrLoginActivity;
import com.mathsolvenow.panda.ui.view.ChangeAppearanceDialog;
import com.mathsolvenow.panda.ui.view.ChangeLanguageDialog;
import com.mathsolvenow.panda.ui.view.DoubleSelectConfig;
import com.mathsolvenow.panda.ui.view.DoubleSelectDialog;
import com.mathsolvenow.panda.ui.view.MeMoreItemView;
import com.mathsolvenow.panda.ui.view.VipPurchasedView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.ui.vip.VipProductInfo;
import com.mathsolvenow.panda.ui.vip.VipPurchasedActivity;
import com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingCalendarSheet;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mathsolvenow.panda.viewmodel.UserEntitlementBean;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/me/MeFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/panda/ui/main/me/MeViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentMeBinding;", "<init>", "()V", "", "G", "h0", "K", "", "timestamp", "", "B", "(J)Ljava/lang/String;", OnboardingCalendarSheet.DATE_KEY, "P", "(Ljava/lang/String;)J", "F", "T", "Q", "A", "e0", "g0", "M", "E", "D", "b0", "f0", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Landroidx/fragment/app/DialogFragment;", "a", "Landroidx/fragment/app/DialogFragment;", "logoutDialog", "Lcom/mathsolvenow/panda/app/auth/AuthManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "C", "()Lcom/mathsolvenow/panda/app/auth/AuthManager;", "authManager", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "longPressHandler", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeFragment.kt\ncom/mathsolvenow/panda/ui/main/me/MeFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n1#2:397\n1761#3,3:398\n*S KotlinDebug\n*F\n+ 1 MeFragment.kt\ncom/mathsolvenow/panda/ui/main/me/MeFragment\n*L\n166#1:398,3\n*E\n"})
public final class MeFragment extends BaseFragment<MeViewModel, FragmentMeBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public DialogFragment logoutDialog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy authManager = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.main.me.m
        public final Object invoke() {
            return MeFragment.z();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Handler longPressHandler = new Handler(Looper.getMainLooper());

    private final String B(long timestamp) {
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

    public static final void H(MeFragment meFragment, Boolean bool) {
        meFragment.h0();
    }

    public static final void I(MeFragment meFragment, Boolean bool) {
        meFragment.h0();
    }

    public static final Unit J(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FragmentActivity activity = meFragment.getActivity();
        if (activity != null) {
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_MY, false, false, 8, (Object) null);
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String userStatus = AppKt.getQsViewModel().getUserStatus();
            if (userStatus == null) {
                userStatus = FirebaseEvent.INSTANCE.getPlus_Status_Unsubscribed();
            }
            firebaseLogger.logEvent(FirebaseEvent.My_Plus_Entry_Click, MapsKt.mapOf(TuplesKt.to("status", userStatus)));
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(MeFragment meFragment) {
        VipPurchasedActivity.Companion companion = VipPurchasedActivity.INSTANCE;
        Context contextRequireContext = meFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.My_Plus_Entry_Click, MapsKt.mapOf(TuplesKt.to("status", FirebaseEvent.INSTANCE.getPlus_Status_Subscribed())));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N(MeFragment meFragment, Boolean bool) {
        LogUtils logUtils = LogUtils.INSTANCE;
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        logUtils.debugInfo("登录状态变化," + bool + ",name:" + (userInfo != null ? userInfo.getUserName() : null));
        if (bool.booleanValue()) {
            ((FragmentMeBinding) meFragment.getMDatabind()).btnLogin.setVisibility(8);
            ((FragmentMeBinding) meFragment.getMDatabind()).tvUserName.setVisibility(0);
            ((FragmentMeBinding) meFragment.getMDatabind()).itemLogout.setVisibility(0);
        } else {
            ((FragmentMeBinding) meFragment.getMDatabind()).btnLogin.setVisibility(0);
            ((FragmentMeBinding) meFragment.getMDatabind()).tvUserName.setVisibility(8);
            ((FragmentMeBinding) meFragment.getMDatabind()).itemLogout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit O(MeFragment meFragment, String str) {
        LogUtils.INSTANCE.debugInfo("登录状态变化 ,用户名:" + str);
        ((FragmentMeBinding) meFragment.getMDatabind()).tvUserName.setText(str);
        return Unit.INSTANCE;
    }

    private final long P(String date) {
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

    public static final boolean R(Ref.ObjectRef objectRef, final MeFragment meFragment, long j, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.main.me.j
                @Override // java.lang.Runnable
                public final void run() {
                    MeFragment.S(this.a);
                }
            };
            objectRef.element = runnable;
            Handler handler = meFragment.longPressHandler;
            Intrinsics.checkNotNull(runnable);
            handler.postDelayed(runnable, j);
            return true;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        Runnable runnable2 = (Runnable) objectRef.element;
        if (runnable2 == null) {
            return true;
        }
        meFragment.longPressHandler.removeCallbacks(runnable2);
        return true;
    }

    public static final void S(MeFragment meFragment) {
        meFragment.A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T() {
        AppCompatImageButton appCompatImageButton = ((FragmentMeBinding) getMDatabind()).btnScan;
        Intrinsics.checkNotNullExpressionValue(appCompatImageButton, "btnScan");
        ViewExtKt.clickNoRepeat$default(appCompatImageButton, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.n
            public final Object invoke(Object obj) {
                return MeFragment.a0(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView = ((FragmentMeBinding) getMDatabind()).btnLogin;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnLogin");
        ViewExtKt.clickNoRepeat(shapeTextView, 2000L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.o
            public final Object invoke(Object obj) {
                return MeFragment.U(this.a, (View) obj);
            }
        });
        MeMoreItemView meMoreItemView = ((FragmentMeBinding) getMDatabind()).itemFeedback;
        Intrinsics.checkNotNullExpressionValue(meMoreItemView, "itemFeedback");
        ViewExtKt.clickNoRepeat$default(meMoreItemView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.p
            public final Object invoke(Object obj) {
                return MeFragment.V(this.a, (View) obj);
            }
        }, 1, null);
        MeMoreItemView meMoreItemView2 = ((FragmentMeBinding) getMDatabind()).itemLanguage;
        Intrinsics.checkNotNullExpressionValue(meMoreItemView2, "itemLanguage");
        ViewExtKt.clickNoRepeat$default(meMoreItemView2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.q
            public final Object invoke(Object obj) {
                return MeFragment.W(this.a, (View) obj);
            }
        }, 1, null);
        MeMoreItemView meMoreItemView3 = ((FragmentMeBinding) getMDatabind()).itemAppearance;
        Intrinsics.checkNotNullExpressionValue(meMoreItemView3, "itemAppearance");
        ViewExtKt.clickNoRepeat$default(meMoreItemView3, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.r
            public final Object invoke(Object obj) {
                return MeFragment.X(this.a, (View) obj);
            }
        }, 1, null);
        MeMoreItemView meMoreItemView4 = ((FragmentMeBinding) getMDatabind()).itemLogout;
        Intrinsics.checkNotNullExpressionValue(meMoreItemView4, "itemLogout");
        ViewExtKt.clickNoRepeat$default(meMoreItemView4, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.s
            public final Object invoke(Object obj) {
                return MeFragment.Y(this.a, (View) obj);
            }
        }, 1, null);
        MeMoreItemView meMoreItemView5 = ((FragmentMeBinding) getMDatabind()).itemAbout;
        Intrinsics.checkNotNullExpressionValue(meMoreItemView5, "itemAbout");
        ViewExtKt.clickNoRepeat$default(meMoreItemView5, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.t
            public final Object invoke(Object obj) {
                return MeFragment.Z(this.a, (View) obj);
            }
        }, 1, null);
    }

    public static final Unit U(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.g0();
        return Unit.INSTANCE;
    }

    public static final Unit V(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.f0();
        return Unit.INSTANCE;
    }

    public static final Unit W(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.E();
        return Unit.INSTANCE;
    }

    public static final Unit X(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.D();
        return Unit.INSTANCE;
    }

    public static final Unit Y(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.b0();
        return Unit.INSTANCE;
    }

    public static final Unit Z(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.e0();
        return Unit.INSTANCE;
    }

    public static final Unit a0(MeFragment meFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        meFragment.startActivity(new Intent(meFragment.requireContext(), (Class<?>) QrLoginActivity.class).putExtra(QrLoginActivity.EXTRA_FROM_ME, true));
        FirebaseLogger.INSTANCE.logEvent("Me_Account_Clicked", MapsKt.mapOf(TuplesKt.to("source", "1")));
        return Unit.INSTANCE;
    }

    public static final Unit c0(MeFragment meFragment) {
        DialogFragment dialogFragment = meFragment.logoutDialog;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final Unit d0(MeFragment meFragment) {
        DialogFragment dialogFragment = meFragment.logoutDialog;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        UserManager userManager = UserManager.INSTANCE;
        if (!userManager.isAnonymous()) {
            userManager.handleSignOut();
        }
        meFragment.C().signInAnonymously();
        return Unit.INSTANCE;
    }

    public static final AuthManager z() {
        return new AuthManager(null, 1, null);
    }

    public final void A() {
        Context context;
        String userID;
        if (!isActive() || !isResumed() || isHidden() || (context = getContext()) == null) {
            return;
        }
        UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
        if (userInfoData == null || (userID = userInfoData.getUserID()) == null) {
            userID = "";
        }
        Preferences preferences = Preferences.INSTANCE;
        String string = preferences.getGlobal().getString(FirebaseLogger.KEY_FIREBASE_PSEUDO_ID, "");
        if (string == null) {
            string = "";
        }
        String string2 = ((MMKVGlobalPreferences) preferences.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).getString(QSViewModel.KEY_SAVE_QON_VERSION_ID, "");
        String str = "userId: " + userID + "\nuserPseudoId: " + string + "\nqonversionId: " + (string2 != null ? string2 : "");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText("user_ids", str));
        ToastUtils.showShort(R.string.user_id_copied_to_clipboard);
    }

    public final AuthManager C() {
        return (AuthManager) this.authManager.getValue();
    }

    public final void D() {
        FragmentActivity activity;
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) getViewLifecycleOwnerLiveData().getValue();
        if (lifecycleOwner == null || (activity = getActivity()) == null || activity.isFinishing()) {
            return;
        }
        ChangeAppearanceDialog changeAppearanceDialog = new ChangeAppearanceDialog();
        changeAppearanceDialog.setOnAppearanceChangeListener(new ChangeAppearanceDialog.OnAppearanceChangeListener() { // from class: com.mathsolvenow.panda.ui.main.me.MeFragment$handleShowChangeAppearanceDialog$1$dialog$1$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.mathsolvenow.panda.ui.view.ChangeAppearanceDialog.OnAppearanceChangeListener
            public void onAppearanceChanged(int mode) {
                Context context;
                if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || !this.isActive() || (context = this.getContext()) == null) {
                    return;
                }
                ((FragmentMeBinding) this.getMDatabind()).itemAppearance.setRightText(AppearanceManager.INSTANCE.modeLabel(context, mode));
            }
        });
        changeAppearanceDialog.show(activity.getSupportFragmentManager(), "appearance_dialog");
    }

    public final void E() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ChangeLanguageDialog changeLanguageDialog = new ChangeLanguageDialog();
        changeLanguageDialog.setOnLanguageChangeListener(new ChangeLanguageDialog.OnLanguageChangeListener() { // from class: com.mathsolvenow.panda.ui.main.me.MeFragment$handleShowChangeLanguageDialog$1$dialogFragment$1$1
            @Override // com.mathsolvenow.panda.ui.view.ChangeLanguageDialog.OnLanguageChangeListener
            public void onLanguageChanged(String languageCode) {
                Intrinsics.checkNotNullParameter(languageCode, "languageCode");
            }
        });
        changeLanguageDialog.show(activity.getSupportFragmentManager(), "tag");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        List<VipProductInfo> currentVipProducts = AppKt.getQsViewModel().getCurrentVipProducts();
        if (!(currentVipProducts instanceof Collection) || !currentVipProducts.isEmpty()) {
            Iterator<T> it = currentVipProducts.iterator();
            while (it.hasNext()) {
                if (((VipProductInfo) it.next()).getHasTrial()) {
                    ((FragmentMeBinding) getMDatabind()).tvBuy.setText(getString(R.string.start_3_day_free_trial));
                    return;
                }
            }
        }
        ((FragmentMeBinding) getMDatabind()).tvBuy.setText(getString(R.string.upgrade_now));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String userStatus = AppKt.getQsViewModel().getUserStatus();
        if (userStatus == null) {
            userStatus = FirebaseEvent.INSTANCE.getPlus_Status_Unsubscribed();
        }
        firebaseLogger.logEvent(FirebaseEvent.My_Plus_Entry_Show, MapsKt.mapOf(TuplesKt.to("status", userStatus)));
        Class cls = Boolean.TYPE;
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, cls).observe(getViewLifecycleOwner(), new Observer() { // from class: com.mathsolvenow.panda.ui.main.me.f
            public final void onChanged(Object obj) {
                MeFragment.H(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get(QSViewModel.VIP_TRIAL_STATUS, cls).observe(getViewLifecycleOwner(), new Observer() { // from class: com.mathsolvenow.panda.ui.main.me.g
            public final void onChanged(Object obj) {
                MeFragment.I(this.a, (Boolean) obj);
            }
        });
        h0();
        ShapeLinearLayout shapeLinearLayout = ((FragmentMeBinding) getMDatabind()).layoutBuy;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "layoutBuy");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.h
            public final Object invoke(Object obj) {
                return MeFragment.J(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void K() {
        String userExpirationDate;
        String string;
        UserEntitlementBean userEntitlement = AppKt.getQsViewModel().getUserEntitlement();
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        SubscriptionInfo backendSubscriptionInfo = cacheUtil.getBackendSubscriptionInfo();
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
        long jP = P(userExpirationDate);
        int i = R.string.renews_on;
        if (backendSubscriptionInfo != null && backendSubscriptionInfo.getExpiredTimestamp() >= jP) {
            String strB = B(backendSubscriptionInfo.getExpiredTimestamp());
            if (backendSubscriptionInfo.isCancel()) {
                i = R.string.expires_on;
            }
            if (TextUtils.isEmpty(strB)) {
                string = StringUtils.getString(i);
            } else {
                string = StringUtils.getString(i) + " " + strB;
            }
            VipPurchasedView vipPurchasedView = ((FragmentMeBinding) getMDatabind()).vipPurchasedView;
            double period = backendSubscriptionInfo.getPeriod();
            Intrinsics.checkNotNull(string);
            vipPurchasedView.setVipInfo(period, string);
        } else if (userEntitlement != null) {
            ((FragmentMeBinding) getMDatabind()).vipPurchasedView.setVipInfo(userEntitlement.getMonth(), StringUtils.getString(R.string.renews_on) + " " + userExpirationDate);
        }
        ((FragmentMeBinding) getMDatabind()).vipPurchasedView.setOnVipPurchasedClickListener(new Function0() { // from class: com.mathsolvenow.panda.ui.main.me.i
            public final Object invoke() {
                return MeFragment.L(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        ((MeViewModel) getMViewModel()).getLoginState().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.u
            public final Object invoke(Object obj) {
                return MeFragment.N(this.a, (Boolean) obj);
            }
        }));
        ((MeViewModel) getMViewModel()).getUsername().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.me.e
            public final Object invoke(Object obj) {
                return MeFragment.O(this.a, (String) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void Q() {
        try {
            if (FirebaseConfigManager.INSTANCE.getBoolean("isCloseMeUserIdCopy")) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final long j = 4000;
            ((FragmentMeBinding) getMDatabind()).ivAvatar.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.main.me.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MeFragment.R(objectRef, this, j, view, motionEvent);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b0() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        String string = StringUtils.getString(R.string.are_you_sure_you_want_to_log_out);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = StringUtils.getString(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = StringUtils.getString(R.string.log_out);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DoubleSelectDialog doubleSelectDialogNewInstance$default = DoubleSelectDialog.Companion.newInstance$default(DoubleSelectDialog.INSTANCE, new DoubleSelectConfig(null, string, string2, string3, null, null, false, 113, null), new Function0() { // from class: com.mathsolvenow.panda.ui.main.me.k
            public final Object invoke() {
                return MeFragment.c0(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.main.me.l
            public final Object invoke() {
                return MeFragment.d0(this.a);
            }
        }, null, 8, null);
        this.logoutDialog = doubleSelectDialogNewInstance$default;
        if (doubleSelectDialogNewInstance$default != null) {
            doubleSelectDialogNewInstance$default.show(activity.getSupportFragmentManager(), "logout_dialog");
        }
    }

    public final void e0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivity(new Intent((Context) activity, (Class<?>) AboutMEActivity.class));
        }
    }

    public final void f0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivity(new Intent((Context) activity, (Class<?>) FeedbackActivity.class));
        }
    }

    public final void g0() {
        LoginActivity.Companion companion = LoginActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        if (CacheUtil.INSTANCE.isPlusUser()) {
            ((FragmentMeBinding) getMDatabind()).layoutNotVip.setVisibility(8);
            ((FragmentMeBinding) getMDatabind()).vipPurchasedView.setVisibility(0);
            K();
        } else {
            ((FragmentMeBinding) getMDatabind()).layoutNotVip.setVisibility(0);
            ((FragmentMeBinding) getMDatabind()).vipPurchasedView.setVisibility(8);
            F();
        }
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        T();
        Q();
        M();
        G();
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmDbFragment
    public void onDestroyView() {
        this.longPressHandler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        ((MeViewModel) getMViewModel()).checkStatus();
        MeMoreItemView meMoreItemView = ((FragmentMeBinding) getMDatabind()).itemAppearance;
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        meMoreItemView.setRightText(AppearanceManager.modeLabel$default(appearanceManager, contextRequireContext, 0, 2, null));
    }
}
