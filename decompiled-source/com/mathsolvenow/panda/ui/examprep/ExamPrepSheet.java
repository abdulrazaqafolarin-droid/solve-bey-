package com.mathsolvenow.panda.ui.examprep;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.DialogExamPrepSheetBinding;
import com.mathsolvenow.panda.databinding.ItemNewHomeRecentBinding;
import com.mathsolvenow.panda.ui.main.home.HomeBottomSheet;
import com.mathsolvenow.panda.ui.main.home.NewHomeViewModel;
import com.mathsolvenow.panda.ui.main.home.RecentLearning;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepSheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogExamPrepSheetBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogExamPrepSheetBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "state", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", TtmlNode.TAG_P, "(Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;)V", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "record", CampaignEx.JSON_KEY_AD_K, "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;)V", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "m", "()Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", VipBuyMoreAIActivity.FROM_HOME, "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "e", "n", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "network", "", "f", "Z", "deleting", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepSheet.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepSheet\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,82:1\n172#2,9:83\n106#2,15:92\n774#3:107\n865#3,2:108\n1869#3,2:114\n256#4,2:110\n256#4,2:112\n*S KotlinDebug\n*F\n+ 1 ExamPrepSheet.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepSheet\n*L\n29#1:83,9\n30#1:92,15\n43#1:107\n43#1:108,2\n53#1:114,2\n45#1:110,2\n46#1:112,2\n*E\n"})
public final class ExamPrepSheet extends HomeBottomSheet<DialogExamPrepSheetBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy home;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy network;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean deleting;

    /* JADX INFO: compiled from: ExamPrepSheet.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepSheet$Companion;", "", "<init>", "()V", "TAG", "", "show", "", "manager", "Landroidx/fragment/app/FragmentManager;", "uid", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExamPrepSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepSheet.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepSheet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull String uid) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(uid, "uid");
            if (manager.isStateSaved() || manager.findFragmentByTag("examPrepBusinessSheet") != null) {
                return;
            }
            ExamPrepSheet examPrepSheet = new ExamPrepSheet();
            Bundle bundle = new Bundle();
            bundle.putString("tabUid", uid);
            examPrepSheet.setArguments(bundle);
            examPrepSheet.showNow(manager, "examPrepBusinessSheet");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<NewHomeViewModel.RecentState, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ExamPrepSheet.class, "render", "render(Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(NewHomeViewModel.RecentState recentState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(recentState, "p0");
            ((ExamPrepSheet) ((CallableReference) this).receiver).p(recentState);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((NewHomeViewModel.RecentState) obj);
            return Unit.INSTANCE;
        }
    }

    public ExamPrepSheet() {
        final Function0 function0 = null;
        this.home = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(NewHomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m201invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m202invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m203invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m204invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStoreOwner m205invoke() {
                return (ViewModelStoreOwner) function1.invoke();
            }
        });
        this.network = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ExamPrepViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m206invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m207invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function0;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepSheet$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m208invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return (hasDefaultViewModelProviderFactory2 == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    public static final Unit l(ExamPrepSheet examPrepSheet, boolean z) {
        examPrepSheet.deleting = z;
        examPrepSheet.setCancelable(!z);
        return Unit.INSTANCE;
    }

    public static final void o(ExamPrepSheet examPrepSheet, View view) {
        if (examPrepSheet.deleting) {
            return;
        }
        examPrepSheet.dismiss();
    }

    public static final void q(NewHomeViewModel.RecentState recentState, ExamPrepSheet examPrepSheet, View view) {
        if (recentState instanceof NewHomeViewModel.RecentState.Error) {
            NewHomeViewModel.refresh$default(examPrepSheet.m(), true, false, 2, null);
        }
    }

    public static final void r(ExamPrepSheet examPrepSheet, RecentLearning recentLearning, View view) {
        if (!examPrepSheet.deleting && examPrepSheet.m().owns(recentLearning) && examPrepSheet.n().validSession()) {
            if (recentLearning.getFailed()) {
                ToastUtils.showShort(R.string.new_home_failed);
                return;
            }
            ExamPrepLocation location = recentLearning.getLocation();
            if (location != null) {
                examPrepSheet.dismiss();
                ExamPrepActivity.Companion companion = ExamPrepActivity.INSTANCE;
                Context contextRequireContext = examPrepSheet.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                companion.start(contextRequireContext, ExamPrepRoute.INSTANCE.plan(location));
            }
        }
    }

    public static final boolean s(ExamPrepSheet examPrepSheet, RecentLearning recentLearning, View view) {
        if (examPrepSheet.deleting || !recentLearning.getOwned() || !examPrepSheet.m().owns(recentLearning)) {
            return true;
        }
        examPrepSheet.k(recentLearning);
        return true;
    }

    public final void k(RecentLearning record) {
        ExamPrepPlanBindingKt.confirmExamPrepDelete$default(this, record, m(), n(), new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.n0
            public final Object invoke(Object obj) {
                return ExamPrepSheet.l(this.a, ((Boolean) obj).booleanValue());
            }
        }, null, 16, null);
    }

    public final NewHomeViewModel m() {
        return (NewHomeViewModel) this.home.getValue();
    }

    public final ExamPrepViewModel n() {
        return (ExamPrepViewModel) this.network.getValue();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle state) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (!Intrinsics.areEqual(arguments != null ? arguments.getString("tabUid") : null, n().getUid()) || !n().validSession()) {
            dismiss();
        } else {
            getBinding().close.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ExamPrepSheet.o(this.a, view2);
                }
            });
            m().getRecent().observe(getViewLifecycleOwner(), new ExamPrepSheet$sam$androidx_lifecycle_Observer$0(new AnonymousClass2(this)));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void p(final NewHomeViewModel.RecentState state) throws NoWhenBranchMatchedException {
        int i;
        if (!n().validSession()) {
            dismiss();
            return;
        }
        boolean z = state instanceof NewHomeViewModel.RecentState.Ready;
        NewHomeViewModel.RecentState.Ready ready = z ? (NewHomeViewModel.RecentState.Ready) state : null;
        List<RecentLearning> records = ready != null ? ready.getRecords() : null;
        if (records == null) {
            records = CollectionsKt.emptyList();
        }
        ArrayList<RecentLearning> arrayList = new ArrayList();
        for (Object obj : records) {
            if (((RecentLearning) obj).getKind() == RecentLearning.Kind.EXAM_PREP) {
                arrayList.add(obj);
            }
        }
        getBinding().rows.removeAllViews();
        NestedScrollView nestedScrollView = getBinding().scroll;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "scroll");
        nestedScrollView.setVisibility(!arrayList.isEmpty() ? 0 : 8);
        AppCompatTextView appCompatTextView = getBinding().status;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "status");
        appCompatTextView.setVisibility(arrayList.isEmpty() ? 0 : 8);
        AppCompatTextView appCompatTextView2 = getBinding().status;
        if (Intrinsics.areEqual(state, NewHomeViewModel.RecentState.Loading.INSTANCE)) {
            i = R.string.new_home_loading;
        } else if (Intrinsics.areEqual(state, NewHomeViewModel.RecentState.Error.INSTANCE)) {
            i = R.string.new_home_error;
        } else {
            if (!z) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.new_home_empty;
        }
        appCompatTextView2.setText(i);
        getBinding().status.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepSheet.q(state, this, view);
            }
        });
        for (final RecentLearning recentLearning : arrayList) {
            ItemNewHomeRecentBinding itemNewHomeRecentBindingInflate = ItemNewHomeRecentBinding.inflate(getLayoutInflater(), getBinding().rows, false);
            Intrinsics.checkNotNullExpressionValue(itemNewHomeRecentBindingInflate, "inflate(...)");
            ExamPrepPlanBindingKt.bindExamPrepPlan(itemNewHomeRecentBindingInflate, recentLearning, true);
            itemNewHomeRecentBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamPrepSheet.r(this.a, recentLearning, view);
                }
            });
            itemNewHomeRecentBindingInflate.getRoot().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.l0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return ExamPrepSheet.s(this.a, recentLearning, view);
                }
            });
            getBinding().rows.addView(itemNewHomeRecentBindingInflate.getRoot());
        }
        int iMax = (int) ((Math.max(80, (arrayList.size() * 74) - 8) + 114) * getResources().getDisplayMetrics().density);
        ShapeLinearLayout root = getBinding().getRoot();
        ViewGroup.LayoutParams layoutParams = getBinding().getRoot().getLayoutParams();
        layoutParams.height = Math.min((int) (getResources().getDisplayMetrics().heightPixels * 0.82f), iMax);
        root.setLayoutParams(layoutParams);
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogExamPrepSheetBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogExamPrepSheetBinding dialogExamPrepSheetBindingInflate = DialogExamPrepSheetBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogExamPrepSheetBindingInflate, "inflate(...)");
        return dialogExamPrepSheetBindingInflate;
    }
}
