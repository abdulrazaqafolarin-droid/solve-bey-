package com.mathsolvenow.panda.ui.vip;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.kingja.loadsir.core.LoadLayout;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseVbFragment;
import com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.databinding.ActivityVipMoreAiBuyBinding;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.view.VipAIContrastView;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import me.grantland.widget.AutofitTextView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipBuyFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 `2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002a`B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u001d\u0010\u0019\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0004\b \u0010\u0017J5\u0010%\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0005J!\u0010-\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0005J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b;\u0010:J\u0017\u0010<\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b<\u0010:J\u0017\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J+\u0010G\u001a\u00020\r2\u0006\u0010B\u001a\u00020A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\b2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\bH\u0016¢\u0006\u0004\bK\u0010\u0005J\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010\u0005R\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010+R\u0014\u0010V\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0016\u0010_\u001a\u0004\u0018\u00010\\8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006b"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbFragment;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityVipMoreAiBuyBinding;", "<init>", "()V", "", "forceHome", "", "y", "(Z)V", "J", "d0", "Landroid/view/View;", "childView", "Landroidx/core/widget/NestedScrollView;", "scrollView", "P", "(Landroid/view/View;Landroidx/core/widget/NestedScrollView;)Z", "", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "products", "R", "(Ljava/util/List;)V", "K", "f0", "L", "", "rice", "I", "(Ljava/lang/String;)V", "infos", "H", QSViewModel.KEY_IS_TRIAL_PERIOD, "firstPrice", "renewsPrice", "isWeek", "X", "(ZLjava/lang/String;Ljava/lang/String;Z)V", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "planType", "T", "(Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;Z)V", "Z", "info", "h0", "(Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;)V", "S", "Lcom/hjq/shape/layout/ShapeLinearLayout;", TtmlNode.TAG_LAYOUT, "V", "(Lcom/hjq/shape/layout/ShapeLinearLayout;)V", "U", "x", "w", "", "margin", "v", "(I)V", "u", "t", "Landroid/widget/TextView;", "textView", "W", "(Landroid/widget/TextView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "initView", "(Landroid/os/Bundle;)V", "createObserver", "onDestroyView", "Lcom/kingja/loadsir/core/LoadService;", "", "a", "Lcom/kingja/loadsir/core/LoadService;", "mLoadService", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "hasViewFAQExposed", "F", "()Ljava/lang/String;", "mFrom", "G", "()Z", "mIsUS", "O", "isSheet", "Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment$Host;", "E", "()Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment$Host;", "host", "Companion", "Host", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipBuyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipBuyFragment.kt\ncom/mathsolvenow/panda/ui/vip/VipBuyFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,553:1\n256#2,2:554\n256#2,2:556\n256#2,2:561\n256#2,2:563\n1869#3,2:558\n1#4:560\n470#5:565\n470#5:566\n470#5:567\n*S KotlinDebug\n*F\n+ 1 VipBuyFragment.kt\ncom/mathsolvenow/panda/ui/vip/VipBuyFragment\n*L\n229#1:554,2\n234#1:556,2\n379#1:561,2\n380#1:563,2\n273#1:558,2\n457#1:565\n547#1:566\n548#1:567\n*E\n"})
public final class VipBuyFragment extends BaseVbFragment<VipBuyViewModel, ActivityVipMoreAiBuyBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public LoadService<Object> mLoadService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean hasViewFAQExposed;

    /* JADX INFO: compiled from: VipBuyFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment;", "from", "", "isUS", "", "sheet", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ VipBuyFragment newInstance$default(Companion companion, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            return companion.newInstance(str, z, z2);
        }

        @NotNull
        public final VipBuyFragment newInstance(@NotNull String from, boolean isUS, boolean sheet) {
            Intrinsics.checkNotNullParameter(from, "from");
            VipBuyFragment vipBuyFragment = new VipBuyFragment();
            vipBuyFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("from", from), TuplesKt.to("isUS", Boolean.valueOf(isUS)), TuplesKt.to("sheet", Boolean.valueOf(sheet))}));
            return vipBuyFragment;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: VipBuyFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VipProductInfo.PlanType.values().length];
            try {
                iArr[VipProductInfo.PlanType.MONTHLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VipProductInfo.PlanType.QUARTERLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VipProductInfo.PlanType.ANNUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Unit A(final VipBuyFragment vipBuyFragment, final VipBuyViewModel.Catalog catalog) {
        final LoadService<Object> loadService = vipBuyFragment.mLoadService;
        if (loadService == null) {
            return Unit.INSTANCE;
        }
        loadService.getLoadLayout().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.vip.n
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                VipBuyFragment.B(this.a, loadService, catalog);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(VipBuyFragment vipBuyFragment, LoadService loadService, VipBuyViewModel.Catalog catalog) throws NoWhenBranchMatchedException {
        if (vipBuyFragment.mLoadService == loadService && Intrinsics.areEqual(((VipBuyViewModel) vipBuyFragment.getMViewModel()).getCatalog().getValue(), catalog)) {
            if (Intrinsics.areEqual(catalog, VipBuyViewModel.Catalog.Loading.INSTANCE)) {
                String string = StringUtils.getString(R.string.request_loading);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CustomViewExtKt.showLoading(loadService, string);
            } else if (catalog instanceof VipBuyViewModel.Catalog.Ready) {
                vipBuyFragment.R(((VipBuyViewModel.Catalog.Ready) catalog).getProducts());
            } else {
                if (!(catalog instanceof VipBuyViewModel.Catalog.Failed)) {
                    throw new NoWhenBranchMatchedException();
                }
                ToastUtils.showLong(((VipBuyViewModel.Catalog.Failed) catalog).getPlayStoreError() ? R.string.play_store_error_msg : 2131952645);
                String string2 = StringUtils.getString(R.string.try_again);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                CustomViewExtKt.showError(loadService, string2);
            }
        }
    }

    public static final Unit C(VipBuyFragment vipBuyFragment, Boolean bool) {
        Host hostE = vipBuyFragment.E();
        if (hostE != null) {
            Intrinsics.checkNotNull(bool);
            hostE.onPurchaseStateChanged(bool.booleanValue());
        }
        if (bool.booleanValue()) {
            String string = StringUtils.getString(R.string.request_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            vipBuyFragment.showLoading(string, false);
        } else {
            vipBuyFragment.dismissLoading();
        }
        return Unit.INSTANCE;
    }

    public static final Unit D(VipBuyFragment vipBuyFragment, String str) {
        if (str == null) {
            return Unit.INSTANCE;
        }
        LifecycleOwner viewLifecycleOwner = vipBuyFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new VipBuyFragment$createObserver$3$1(vipBuyFragment, str, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void K() {
        if (O()) {
            return;
        }
        TitleView titleView = ((ActivityVipMoreAiBuyBinding) getMViewBind()).titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(titleView, false, true, false, false, false, false, false, 112, null);
        LinearLayout linearLayout = ((ActivityVipMoreAiBuyBinding) getMViewBind()).bottomButtonArea;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "bottomButtonArea");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(linearLayout, false, false, false, true, false, false, false, 112, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void L() {
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).titleView.getBackButton().setVisibility(!O() ? 0 : 8);
        if (Intrinsics.areEqual(F(), "onBoarding") && !G()) {
            TitleView titleView = ((ActivityVipMoreAiBuyBinding) getMViewBind()).titleView;
            String string = StringUtils.getString(R.string.no_thanks);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            titleView.setRightText(string);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).titleView.setRightClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.vip.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VipBuyFragment.M(this.a, view);
                }
            });
        }
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).titleView.setBackClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.vip.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipBuyFragment.N(this.a, view);
            }
        });
    }

    public static final void M(VipBuyFragment vipBuyFragment, View view) {
        vipBuyFragment.y(true);
    }

    public static final void N(VipBuyFragment vipBuyFragment, View view) {
        z(vipBuyFragment, false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Q(VipBuyFragment vipBuyFragment, View view) {
        ((VipBuyViewModel) vipBuyFragment.getMViewModel()).loadProducts();
    }

    public static /* synthetic */ void Y(VipBuyFragment vipBuyFragment, boolean z, String str, String str2, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        vipBuyFragment.X(z, str, str2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit a0(VipBuyFragment vipBuyFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        VipProductInfo.PlanType planType = VipProductInfo.PlanType.ANNUAL;
        for (Object obj : ((VipBuyViewModel) vipBuyFragment.getMViewModel()).getCurrentProducts()) {
            if (((VipProductInfo) obj).getPlanType() == planType) {
                vipBuyFragment.h0(planType, (VipProductInfo) obj);
                return Unit.INSTANCE;
            }
        }
        obj = null;
        vipBuyFragment.h0(planType, (VipProductInfo) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityVipMoreAiBuyBinding access$getBindingOrNull(VipBuyFragment vipBuyFragment) {
        return (ActivityVipMoreAiBuyBinding) vipBuyFragment.getBindingOrNull();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit b0(VipBuyFragment vipBuyFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        VipProductInfo.PlanType planType = VipProductInfo.PlanType.QUARTERLY;
        for (Object obj : ((VipBuyViewModel) vipBuyFragment.getMViewModel()).getCurrentProducts()) {
            if (((VipProductInfo) obj).getPlanType() == planType) {
                vipBuyFragment.h0(planType, (VipProductInfo) obj);
                return Unit.INSTANCE;
            }
        }
        obj = null;
        vipBuyFragment.h0(planType, (VipProductInfo) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit c0(VipBuyFragment vipBuyFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        VipProductInfo.PlanType planType = VipProductInfo.PlanType.MONTHLY;
        for (Object obj : ((VipBuyViewModel) vipBuyFragment.getMViewModel()).getCurrentProducts()) {
            if (((VipProductInfo) obj).getPlanType() == planType) {
                vipBuyFragment.h0(planType, (VipProductInfo) obj);
                return Unit.INSTANCE;
            }
        }
        obj = null;
        vipBuyFragment.h0(planType, (VipProductInfo) obj);
        return Unit.INSTANCE;
    }

    public static final void e0(VipBuyFragment vipBuyFragment, View view, int i, int i2, int i3, int i4) {
        if (vipBuyFragment.hasViewFAQExposed) {
            return;
        }
        ConstraintLayout constraintLayout = vipBuyFragment.getMViewBind().viewFAQ;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "viewFAQ");
        NestedScrollView nestedScrollView = vipBuyFragment.getMViewBind().scrollView;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "scrollView");
        if (vipBuyFragment.P(constraintLayout, nestedScrollView)) {
            LogUtils.INSTANCE.debugInfo(VipBuyMoreAIActivity.LOG_TAG, "AIModeContrastView 已露出，用户已滑动到权益对比区域");
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Plus_Benefits_Page_Show_Benefits);
            vipBuyFragment.hasViewFAQExposed = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit g0(VipBuyFragment vipBuyFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        VipBuyViewModel vipBuyViewModel = (VipBuyViewModel) vipBuyFragment.getMViewModel();
        FragmentActivity fragmentActivityRequireActivity = vipBuyFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        vipBuyViewModel.purchase(fragmentActivityRequireActivity, vipBuyFragment.F());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void z(VipBuyFragment vipBuyFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        vipBuyFragment.y(z);
    }

    public final Host E() {
        Host parentFragment = getParentFragment();
        Host host = parentFragment instanceof Host ? parentFragment : null;
        if (host != null) {
            return host;
        }
        Host activity = getActivity();
        if (activity instanceof Host) {
            return activity;
        }
        return null;
    }

    public final String F() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("from") : null;
        return string == null ? "" : string;
    }

    public final boolean G() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("isUS");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetTextI18n"})
    public final void H(List<VipProductInfo> infos) {
        Object next;
        VipProductInfo.PlanType planType;
        Object obj = null;
        if (infos.isEmpty()) {
            ToastUtils.showShort(StringUtils.getString(R.string.try_again), new Object[0]);
            z(this, false, 1, null);
            return;
        }
        VipProductInfo.PlanType selectedPlanType = ((VipBuyViewModel) getMViewModel()).getSelectedPlanType();
        ((VipBuyViewModel) getMViewModel()).setProducts(infos);
        List<VipProductInfo> list = infos;
        for (VipProductInfo vipProductInfo : list) {
            int i = WhenMappings.$EnumSwitchMapping$0[vipProductInfo.getPlanType().ordinal()];
            if (i == 1) {
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1Unit.setText(String.valueOf(vipProductInfo.getUnitMonth()));
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1Price.setText(vipProductInfo.getFormattedMonthlyPrice());
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1MothPrice.setText(vipProductInfo.getFormattedCardBottomPrice());
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1MothPrice.setPaintFlags(vipProductInfo.getShowOldPriceStrikethrough() ? ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1MothPrice.getPaintFlags() | 16 : ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1MothPrice.getPaintFlags() & (-17));
            } else if (i == 2) {
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan3Unit.setText(String.valueOf(vipProductInfo.getUnitMonth()));
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan3Price.setText(vipProductInfo.getFormattedMonthlyPrice());
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan3MothPrice.setText(vipProductInfo.getFormattedTotalPrice());
            } else if (i == 3) {
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan12Unit.setText(String.valueOf(vipProductInfo.getUnitMonth()));
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan12Price.setText(vipProductInfo.getFormattedMonthlyPrice());
                ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan12MothPrice.setText(vipProductInfo.getFormattedTotalPrice());
                I(vipProductInfo.getCurrencySymbol() + AppKt.getQsViewModel().formatPrice(vipProductInfo.getMonthlyPriceAmount()));
            }
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((VipProductInfo) next).getPlanType() != selectedPlanType);
        VipProductInfo vipProductInfo2 = (VipProductInfo) next;
        if (vipProductInfo2 == null) {
            for (Object obj2 : list) {
                if (((VipProductInfo) obj2).getPlanType() == VipProductInfo.PlanType.ANNUAL) {
                    obj = obj2;
                    break;
                }
            }
            vipProductInfo2 = (VipProductInfo) obj;
            if (vipProductInfo2 == null) {
                vipProductInfo2 = (VipProductInfo) CollectionsKt.firstOrNull(infos);
            }
        }
        if (vipProductInfo2 == null || (planType = vipProductInfo2.getPlanType()) == null) {
            planType = VipProductInfo.PlanType.ANNUAL;
        }
        h0(planType, vipProductInfo2);
        AutofitTextView autofitTextView = ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv12MothFree;
        Intrinsics.checkNotNullExpressionValue(autofitTextView, "tv12MothFree");
        W(autofitTextView);
        AutofitTextView autofitTextView2 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv3MothFree;
        Intrinsics.checkNotNullExpressionValue(autofitTextView2, "tv3MothFree");
        W(autofitTextView2);
        AutofitTextView autofitTextView3 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv1MothFree;
        Intrinsics.checkNotNullExpressionValue(autofitTextView3, "tv1MothFree");
        W(autofitTextView3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(String rice) {
        String str;
        String str2 = "/" + StringUtils.getString(R.string.denominator_mo);
        Pair<String, String> aIPriceProductInfo = AppKt.getQsViewModel().getAIPriceProductInfo();
        if (aIPriceProductInfo == null || (str = (String) aIPriceProductInfo.getSecond()) == null) {
            str = "$60" + str2;
        }
        VipAIContrastView vipAIContrastView = ((ActivityVipMoreAiBuyBinding) getMViewBind()).priceContrastView;
        vipAIContrastView.getPriceView().setLeftPrice(str);
        vipAIContrastView.getPriceView().setRightPrice(rice + str2);
        vipAIContrastView.getPriceView().setRightLogo(R.mipmap.ic_launcher_round);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J() {
        String string = ContextCompat.getString(requireContext(), R.string.ad_free);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = ContextCompat.getString(requireContext(), R.string.unlimited_models_and_features);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(requireContext(), 2131099840)), 0, string.length(), 33);
        spannableString.setSpan(new StyleSpan(3), 0, string.length(), 33);
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvSubTitle.setText(spannableString);
    }

    public final boolean O() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("sheet");
    }

    public final boolean P(View childView, NestedScrollView scrollView) {
        if (childView.getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        scrollView.getHitRect(rect);
        return childView.getLocalVisibleRect(rect);
    }

    public final void R(List<VipProductInfo> products) {
        LoadService<Object> loadService = this.mLoadService;
        if (loadService != null) {
            loadService.showSuccess();
        }
        f0(products);
        x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(VipProductInfo.PlanType planType, VipProductInfo info) {
        int i = WhenMappings.$EnumSwitchMapping$0[planType.ordinal()];
        if (i == 2) {
            ShapeLinearLayout shapeLinearLayout = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan12Months;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "plan12Months");
            V(shapeLinearLayout);
            ShapeLinearLayout shapeLinearLayout2 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan6Month;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "plan6Month");
            U(shapeLinearLayout2);
            ShapeLinearLayout shapeLinearLayout3 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan1Month;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout3, "plan1Month");
            V(shapeLinearLayout3);
        } else if (i != 3) {
            ShapeLinearLayout shapeLinearLayout4 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan12Months;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout4, "plan12Months");
            V(shapeLinearLayout4);
            ShapeLinearLayout shapeLinearLayout5 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan6Month;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout5, "plan6Month");
            V(shapeLinearLayout5);
            ShapeLinearLayout shapeLinearLayout6 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan1Month;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout6, "plan1Month");
            U(shapeLinearLayout6);
        } else {
            ShapeLinearLayout shapeLinearLayout7 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan12Months;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout7, "plan12Months");
            U(shapeLinearLayout7);
            ShapeLinearLayout shapeLinearLayout8 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan6Month;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout8, "plan6Month");
            V(shapeLinearLayout8);
            ShapeLinearLayout shapeLinearLayout9 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan1Month;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout9, "plan1Month");
            V(shapeLinearLayout9);
        }
        LogUtils.INSTANCE.debugInfo(VipBuyMoreAIActivity.LOG_TAG, "选择计划: " + planType);
        VipBuyViewModel.selectPlan$default((VipBuyViewModel) getMViewModel(), planType, info, false, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(VipProductInfo.PlanType planType, boolean isTrialPeriod) {
        if (!isTrialPeriod) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv12MothFree.setVisibility(8);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv3MothFree.setVisibility(8);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv1MothFree.setVisibility(8);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[planType.ordinal()];
        if (i == 1) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv12MothFree.setVisibility(8);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv3MothFree.setVisibility(8);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv1MothFree.setVisibility(0);
        } else if (i != 2) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv12MothFree.setVisibility(0);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv3MothFree.setVisibility(8);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv1MothFree.setVisibility(8);
        } else {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv12MothFree.setVisibility(8);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv3MothFree.setVisibility(0);
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tv1MothFree.setVisibility(8);
        }
    }

    public final void U(ShapeLinearLayout layout) {
        ShapeDrawableBuilder shapeDrawableBuilder = layout.getShapeDrawableBuilder();
        shapeDrawableBuilder.setStrokeColor(Color.parseColor("#ffd725"));
        shapeDrawableBuilder.intoBackground();
    }

    public final void V(ShapeLinearLayout layout) {
        ShapeDrawableBuilder shapeDrawableBuilder = layout.getShapeDrawableBuilder();
        shapeDrawableBuilder.setStrokeColor(ContextCompat.getColor(requireContext(), 2131099706));
        shapeDrawableBuilder.intoBackground();
    }

    public final void W(TextView textView) {
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().getTextSize() * textView.getText().length(), 0.0f, Color.parseColor("#FF7700"), Color.parseColor("#FF0D00"), Shader.TileMode.CLAMP));
        textView.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(boolean isTrialPeriod, String firstPrice, String renewsPrice, boolean isWeek) {
        if (isTrialPeriod) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).btnStartTrial.setText(StringUtils.getString(R.string.start_3_day_free_trial));
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvVipDescription.setText(StringUtils.getString(R.string.no_payment_now_cancel_anytime));
            return;
        }
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).btnStartTrial.setText(StringUtils.getString(R.string.continue_text));
        if (firstPrice.length() <= 0 || renewsPrice.length() <= 0) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvVipDescription.setText(StringUtils.getString(R.string.cancel_anytime));
        } else if (isWeek) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvVipDescription.setText(StringUtils.getString(R.string.renews_week_price_tips, new Object[]{firstPrice, renewsPrice}));
        } else {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvVipDescription.setText(StringUtils.getString(R.string.renews_price_tips, new Object[]{firstPrice, renewsPrice}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        ShapeLinearLayout shapeLinearLayout = ((ActivityVipMoreAiBuyBinding) getMViewBind()).layoutPlan12OfferCard;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "layoutPlan12OfferCard");
        shapeLinearLayout.setVisibility(0);
        ShapeLinearLayout shapeLinearLayout2 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).layoutPlan1OfferCard;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "layoutPlan1OfferCard");
        shapeLinearLayout2.setVisibility(8);
        ShapeLinearLayout shapeLinearLayout3 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan12Months;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout3, "plan12Months");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout3, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.p
            public final Object invoke(Object obj) {
                return VipBuyFragment.a0(this.a, (View) obj);
            }
        }, 1, null);
        ShapeLinearLayout shapeLinearLayout4 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan6Month;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout4, "plan6Month");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout4, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.f
            public final Object invoke(Object obj) {
                return VipBuyFragment.b0(this.a, (View) obj);
            }
        }, 1, null);
        ShapeLinearLayout shapeLinearLayout5 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).plan1Month;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout5, "plan1Month");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout5, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.g
            public final Object invoke(Object obj) {
                return VipBuyFragment.c0(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseVbFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void createObserver() {
        ((VipBuyViewModel) getMViewModel()).getCatalog().observe(getViewLifecycleOwner(), new VipBuyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.vip.e
            public final Object invoke(Object obj) {
                return VipBuyFragment.A(this.a, (VipBuyViewModel.Catalog) obj);
            }
        }));
        ((VipBuyViewModel) getMViewModel()).getPurchasing().observe(getViewLifecycleOwner(), new VipBuyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.vip.h
            public final Object invoke(Object obj) {
                return VipBuyFragment.C(this.a, (Boolean) obj);
            }
        }));
        ((VipBuyViewModel) getMViewModel()).getPurchaseOutcome().observe(getViewLifecycleOwner(), new VipBuyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.vip.i
            public final Object invoke(Object obj) {
                return VipBuyFragment.D(this.a, (String) obj);
            }
        }));
        if (((VipBuyViewModel) getMViewModel()).getCatalog().getValue() == null) {
            ((VipBuyViewModel) getMViewModel()).loadProducts();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0() {
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.mathsolvenow.panda.ui.vip.l
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                VipBuyFragment.e0(this.a, view, i, i2, i3, i4);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(List<VipProductInfo> products) {
        H(products);
        Z();
        ShapeTextView shapeTextView = ((ActivityVipMoreAiBuyBinding) getMViewBind()).btnStartTrial;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnStartTrial");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.o
            public final Object invoke(Object obj) {
                return VipBuyFragment.g0(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatTextView appCompatTextView = ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvCancelTips;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvCancelTips");
        appCompatTextView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(VipProductInfo.PlanType planType, VipProductInfo info) {
        S(planType, info);
        T(planType, info != null ? info.getHasTrial() : false);
        if (planType != VipProductInfo.PlanType.MONTHLY || info == null || !info.getHasDiscount()) {
            Y(this, info != null ? info.getHasTrial() : false, null, null, false, 14, null);
            return;
        }
        String string = (String) CollectionsKt.firstOrNull(StringsKt.split$default(((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1Price.getText().toString(), new String[]{"/"}, false, 2, 2, (Object) null));
        if (string == null) {
            string = ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1Price.getText().toString();
        }
        boolean hasTrial = info.getHasTrial();
        CharSequence text = ((ActivityVipMoreAiBuyBinding) getMViewBind()).tvPlan1MothPrice.getText();
        Y(this, hasTrial, string, ((Object) text) + "/" + StringUtils.getString(R.string.denominator_mo), false, 8, null);
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        K();
        J();
        L();
        d0();
        if (!O()) {
            OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            onBackPressedDispatcher.addCallback(viewLifecycleOwner, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.vip.VipBuyFragment.initView.1
                {
                    super(true);
                }

                public void handleOnBackPressed() {
                    VipBuyFragment.z(VipBuyFragment.this, false, 1, null);
                }
            });
        }
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        firebaseLogger.logEvent(FirebaseEvent.Plus_Benefits_Page_Show, MapsKt.mapOf(new Pair[]{TuplesKt.to("isLogin", (userInfo == null || !userInfo.isValidUser()) ? "unlogged" : "logged"), TuplesKt.to("from", F())}));
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmVbFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        if (viewOnCreateView == null) {
            throw new IllegalStateException("Required value was null.");
        }
        LoadService<Object> loadServiceRegister = LoadSir.getDefault().register(viewOnCreateView, new m(this));
        this.mLoadService = loadServiceRegister;
        LoadLayout loadLayout = loadServiceRegister.getLoadLayout();
        Intrinsics.checkNotNullExpressionValue(loadLayout, "getLoadLayout(...)");
        return loadLayout;
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmVbFragment
    public void onDestroyView() {
        dismissLoading();
        this.mLoadService = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(int margin) {
        ViewGroup.LayoutParams layoutParams = ((ActivityVipMoreAiBuyBinding) getMViewBind()).bottomButtonArea.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = margin;
        }
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).bottomButtonArea.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(int margin) {
        ViewGroup.LayoutParams layoutParams = ((ActivityVipMoreAiBuyBinding) getMViewBind()).layoutPlanModule.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = margin;
        }
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).layoutPlanModule.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(int margin) {
        ViewGroup.LayoutParams layoutParams = ((ActivityVipMoreAiBuyBinding) getMViewBind()).topInfoArea.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = margin;
        }
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).topInfoArea.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w() {
        int height = ((ActivityVipMoreAiBuyBinding) getMViewBind()).topInfoArea.getHeight();
        int height2 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).layoutPlanModule.getHeight();
        int iDp2px = ConvertUtils.dp2px(48.0f);
        ViewGroup.LayoutParams layoutParams = ((ActivityVipMoreAiBuyBinding) getMViewBind()).bottomButtonArea.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int height3 = ((ActivityVipMoreAiBuyBinding) getMViewBind()).placeholderView.getHeight() - iDp2px;
        int i2 = height + height2;
        if (height3 >= i2) {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).ivTopIcon.setVisibility(0);
            int i3 = (height3 - i2) / 2;
            v(i3);
            u(i3);
        } else {
            ((ActivityVipMoreAiBuyBinding) getMViewBind()).ivTopIcon.setVisibility(8);
            int height4 = (height - ((ActivityVipMoreAiBuyBinding) getMViewBind()).ivTopIconCenter.getHeight()) + height2;
            if (height3 >= height4) {
                int i4 = (height3 - height4) / 2;
                v(i4);
                u(i4);
            } else {
                int i5 = (iDp2px + i) / 3;
                v(i5);
                u(i5);
                t(i5);
            }
        }
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).layoutVipRoot.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x() {
        ((ActivityVipMoreAiBuyBinding) getMViewBind()).priceContrastView.setOnLayoutOrientationChangedListener(new VipBuyFragment$checkScreenHeight$1(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(boolean forceHome) {
        Host hostE;
        if ((O() && Intrinsics.areEqual(((VipBuyViewModel) getMViewModel()).getPurchasing().getValue(), Boolean.TRUE)) || (hostE = E()) == null) {
            return;
        }
        hostE.onPaywallClosed(false, forceHome || Intrinsics.areEqual(F(), "onBoarding") || (Intrinsics.areEqual(((VipBuyViewModel) getMViewModel()).getPurchasing().getValue(), Boolean.TRUE) && Intrinsics.areEqual(F(), VipBuySuccessActivity.FROM_WELCOME)));
    }

    /* JADX INFO: compiled from: VipBuyFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment$Host;", "", "onPaywallClosed", "", "purchased", "", "routeToHome", "onPaymentResult", "result", "", "onPurchaseStateChanged", "purchasing", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Host {
        void onPaymentResult(@NotNull String result);

        void onPaywallClosed(boolean purchased, boolean routeToHome);

        void onPurchaseStateChanged(boolean purchasing);

        /* JADX INFO: compiled from: VipBuyFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onPaymentResult(@NotNull Host host, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "result");
            }

            public static void onPurchaseStateChanged(@NotNull Host host, boolean z) {
            }
        }
    }
}
