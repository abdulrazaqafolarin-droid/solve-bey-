package com.mathsolvenow.panda.ui.examprep;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ItemNewHomeRecentBinding;
import com.mathsolvenow.panda.ui.main.home.NewHomeViewModel;
import com.mathsolvenow.panda.ui.main.home.RecentDeleteAnalytics;
import com.mathsolvenow.panda.ui.main.home.RecentDeleteDialogKt;
import com.mathsolvenow.panda.ui.main.home.RecentLearning;
import com.mathsolvenow.panda.ui.main.home.RecentLearningBindingKt;
import com.mathsolvenow.panda.ui.main.home.RecentLearningTime;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ExamPrepPlanBinding.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001aH\u0010\u0007\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¨\u0006\u0011"}, d2 = {"bindExamPrepPlan", "", "Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;", "record", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "inSheet", "", "confirmExamPrepDelete", "Landroidx/fragment/app/Fragment;", VipBuyMoreAIActivity.FROM_HOME, "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "network", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "onBusy", "Lkotlin/Function1;", "onDeleted", "Lkotlin/Function0;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepPlanBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepPlanBinding.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepPlanBindingKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,57:1\n774#2:58\n865#2,2:59\n1#3:61\n256#4,2:62\n*S KotlinDebug\n*F\n+ 1 ExamPrepPlanBinding.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepPlanBindingKt\n*L\n28#1:58\n28#1:59,2\n30#1:62,2\n*E\n"})
public final class ExamPrepPlanBindingKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void bindExamPrepPlan(@NotNull ItemNewHomeRecentBinding itemNewHomeRecentBinding, @NotNull RecentLearning recentLearning, boolean z) throws NoWhenBranchMatchedException {
        Integer progress;
        Intrinsics.checkNotNullParameter(itemNewHomeRecentBinding, "<this>");
        Intrinsics.checkNotNullParameter(recentLearning, "record");
        Context context = itemNewHomeRecentBinding.getRoot().getContext();
        RecentLearningTime recentLearningTime = RecentLearningTime.INSTANCE;
        Resources resources = itemNewHomeRecentBinding.getRoot().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        String string = recentLearningTime.format(resources, recentLearning.getCreatedAt());
        itemNewHomeRecentBinding.title.setText(recentLearning.getTitle());
        RecentLearningBindingKt.bindRecentIcon(itemNewHomeRecentBinding, recentLearning, recentLearning.getPublicExam() ? 40 : 22);
        if (!recentLearning.getFailed() && (progress = recentLearning.getProgress()) != null && progress.intValue() == 0) {
            string = context.getString(R.string.ep_home_not_started);
        }
        Intrinsics.checkNotNull(string);
        String string2 = recentLearning.getFailed() ? context.getString(R.string.new_home_failed) : recentLearning.getProgress() != null ? context.getString(R.string.ep_home_progress, recentLearning.getProgress()) : "";
        Intrinsics.checkNotNull(string2);
        AppCompatTextView appCompatTextView = itemNewHomeRecentBinding.subtitle;
        List listListOf = CollectionsKt.listOf(new String[]{string, string2});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        appCompatTextView.setText(CollectionsKt.joinToString$default(arrayList, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        Integer progress2 = recentLearning.getProgress();
        if (recentLearning.getFailed()) {
            progress2 = null;
        }
        RecentLearningBindingKt.bindRecentProgress(itemNewHomeRecentBinding, progress2);
        ShapeTextView shapeTextView = itemNewHomeRecentBinding.failedTag;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "failedTag");
        shapeTextView.setVisibility(8);
        if (z) {
            int i = (int) (66 * itemNewHomeRecentBinding.getRoot().getResources().getDisplayMetrics().density);
            itemNewHomeRecentBinding.getRoot().setMinimumHeight(i);
            View childAt = itemNewHomeRecentBinding.getRoot().getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) childAt).setMinimumHeight(i);
            itemNewHomeRecentBinding.getRoot().getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(context, R.color.ep_sheet_row)).intoBackground();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void bindExamPrepPlan$default(ItemNewHomeRecentBinding itemNewHomeRecentBinding, RecentLearning recentLearning, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = false;
        }
        bindExamPrepPlan(itemNewHomeRecentBinding, recentLearning, z);
    }

    public static final void confirmExamPrepDelete(@NotNull final Fragment fragment, @NotNull final RecentLearning recentLearning, @NotNull final NewHomeViewModel newHomeViewModel, @NotNull final ExamPrepViewModel examPrepViewModel, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(recentLearning, "record");
        Intrinsics.checkNotNullParameter(newHomeViewModel, VipBuyMoreAIActivity.FROM_HOME);
        Intrinsics.checkNotNullParameter(examPrepViewModel, "network");
        Intrinsics.checkNotNullParameter(function1, "onBusy");
        Intrinsics.checkNotNullParameter(function0, "onDeleted");
        final RecentDeleteAnalytics recentDeleteAnalytics = new RecentDeleteAnalytics(null, 1, null);
        RecentDeleteDialogKt.showRecentDeleteDialog(fragment, recentLearning, recentDeleteAnalytics, new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.g0
            public final Object invoke() {
                return ExamPrepPlanBindingKt.f(recentLearning, newHomeViewModel, examPrepViewModel, recentDeleteAnalytics, function1, fragment, function0);
            }
        });
    }

    public static /* synthetic */ void confirmExamPrepDelete$default(Fragment fragment, RecentLearning recentLearning, NewHomeViewModel newHomeViewModel, ExamPrepViewModel examPrepViewModel, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.h0
                public final Object invoke(Object obj2) {
                    return ExamPrepPlanBindingKt.d(((Boolean) obj2).booleanValue());
                }
            };
        }
        Function1 function2 = function1;
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.i0
                public final Object invoke() {
                    return ExamPrepPlanBindingKt.e();
                }
            };
        }
        confirmExamPrepDelete(fragment, recentLearning, newHomeViewModel, examPrepViewModel, function2, function0);
    }

    public static final Unit d(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit e() {
        return Unit.INSTANCE;
    }

    public static final Unit f(RecentLearning recentLearning, NewHomeViewModel newHomeViewModel, ExamPrepViewModel examPrepViewModel, RecentDeleteAnalytics recentDeleteAnalytics, Function1 function1, Fragment fragment, Function0 function0) {
        if (!recentLearning.getOwned() || !newHomeViewModel.owns(recentLearning) || !examPrepViewModel.validSession()) {
            return Unit.INSTANCE;
        }
        recentDeleteAnalytics.confirmed(recentLearning);
        function1.invoke(Boolean.TRUE);
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new ExamPrepPlanBindingKt$confirmExamPrepDelete$3$1(newHomeViewModel, recentLearning, function0, function1, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
