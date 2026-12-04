package com.mathsolvenow.panda.ui.main.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.DialogRecentFilterBinding;
import com.mathsolvenow.panda.databinding.ItemRecentFilterBinding;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentFilterSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentFilterSheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogRecentFilterBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogRecentFilterBinding;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "state", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "h", "()Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", VipBuyMoreAIActivity.FROM_HOME, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentFilterSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentFilterSheet.kt\ncom/mathsolvenow/panda/ui/main/home/RecentFilterSheet\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,46:1\n172#2,9:47\n774#3:56\n865#3,2:57\n1788#3,4:61\n13537#4,2:59\n13539#4:67\n256#5,2:65\n*S KotlinDebug\n*F\n+ 1 RecentFilterSheet.kt\ncom/mathsolvenow/panda/ui/main/home/RecentFilterSheet\n*L\n16#1:47,9\n22#1:56\n22#1:57,2\n27#1:61,4\n25#1:59,2\n25#1:67\n28#1:65,2\n*E\n"})
public final class RecentFilterSheet extends HomeBottomSheet<DialogRecentFilterBinding> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy home;

    public RecentFilterSheet() {
        final Function0 function0 = null;
        this.home = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(NewHomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.main.home.RecentFilterSheet$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m211invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.main.home.RecentFilterSheet$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m212invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.main.home.RecentFilterSheet$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m213invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    private final NewHomeViewModel h() {
        return (NewHomeViewModel) this.home.getValue();
    }

    public static final Unit i(final RecentFilterSheet recentFilterSheet, NewHomeViewModel.RecentState recentState) {
        int i;
        NewHomeViewModel.RecentState.Ready ready = recentState instanceof NewHomeViewModel.RecentState.Ready ? (NewHomeViewModel.RecentState.Ready) recentState : null;
        List<RecentLearning> records = ready != null ? ready.getRecords() : null;
        if (records == null) {
            records = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : records) {
            if (((RecentLearning) obj).getAvailableInCurrentRelease()) {
                arrayList.add(obj);
            }
        }
        recentFilterSheet.getBinding().options.removeAllViews();
        List listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.string.new_home_all), Integer.valueOf(R.string.new_home_study_sets), Integer.valueOf(R.string.new_home_exam_prep)});
        RecentLearning.Filter[] filterArrValues = RecentLearning.Filter.values();
        int length = filterArrValues.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            final RecentLearning.Filter filter = filterArrValues[i2];
            int i4 = i3 + 1;
            ItemRecentFilterBinding itemRecentFilterBindingInflate = ItemRecentFilterBinding.inflate(recentFilterSheet.getLayoutInflater(), recentFilterSheet.getBinding().options, false);
            Intrinsics.checkNotNullExpressionValue(itemRecentFilterBindingInflate, "inflate(...)");
            AppCompatTextView appCompatTextView = itemRecentFilterBindingInflate.title;
            String string = recentFilterSheet.getString(((Number) listListOf.get(i3)).intValue());
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                Iterator it = arrayList.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (filter.includes((RecentLearning) it.next()) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            appCompatTextView.setText(recentFilterSheet.getString(R.string.new_home_filter_count, new Object[]{string, Integer.valueOf(i)}));
            AppCompatImageView appCompatImageView = itemRecentFilterBindingInflate.checked;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "checked");
            appCompatImageView.setVisibility(recentFilterSheet.h().getFilter() == filter ? 0 : 8);
            itemRecentFilterBindingInflate.getRoot().setSelected(recentFilterSheet.h().getFilter() == filter);
            itemRecentFilterBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.home.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecentFilterSheet.j(this.a, filter, view);
                }
            });
            recentFilterSheet.getBinding().options.addView(itemRecentFilterBindingInflate.getRoot());
            if (i3 < CollectionsKt.getLastIndex(listListOf)) {
                ShapeLinearLayout shapeLinearLayout = recentFilterSheet.getBinding().options;
                View view = new View(recentFilterSheet.requireContext());
                view.setBackgroundResource(2131099931);
                view.setLayoutParams(new LinearLayout.LayoutParams(-1, RangesKt.coerceAtLeast((int) view.getResources().getDisplayMetrics().density, 1)));
                shapeLinearLayout.addView(view);
            }
            i2++;
            i3 = i4;
        }
        return Unit.INSTANCE;
    }

    public static final void j(RecentFilterSheet recentFilterSheet, RecentLearning.Filter filter, View view) {
        recentFilterSheet.h().setFilter(filter);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String lowerCase = filter.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        firebaseLogger.logEvent("AS_iOS_ChangeSet_Changed", MapsKt.mapOf(TuplesKt.to("type", lowerCase)));
        recentFilterSheet.getParentFragmentManager().setFragmentResult("recentFilterChanged", new Bundle());
        recentFilterSheet.dismiss();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle state) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        h().getRecent().observe(getViewLifecycleOwner(), new RecentFilterSheet$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.k0
            public final Object invoke(Object obj) {
                return RecentFilterSheet.i(this.a, (NewHomeViewModel.RecentState) obj);
            }
        }));
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogRecentFilterBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogRecentFilterBinding dialogRecentFilterBindingInflate = DialogRecentFilterBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogRecentFilterBindingInflate, "inflate(...)");
        return dialogRecentFilterBindingInflate;
    }
}
