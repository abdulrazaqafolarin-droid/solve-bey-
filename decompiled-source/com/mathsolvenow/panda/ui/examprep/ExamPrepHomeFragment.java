package com.mathsolvenow.panda.ui.examprep;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbaseimpl.base.BaseVbFragment;
import com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.FragmentExamPrepHomeBinding;
import com.mathsolvenow.panda.databinding.ItemExamPrepCourseBinding;
import com.mathsolvenow.panda.databinding.ItemExamPrepFilterBinding;
import com.mathsolvenow.panda.databinding.ItemExamPrepGroupBinding;
import com.mathsolvenow.panda.databinding.ItemNewHomeRecentBinding;
import com.mathsolvenow.panda.ui.main.home.FailedPlanExposure;
import com.mathsolvenow.panda.ui.main.home.NewHomeViewModel;
import com.mathsolvenow.panda.ui.main.home.RecentLearning;
import com.mathsolvenow.panda.ui.main.home.RecentLearningIllustration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u0004\u0018\u00010\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbFragment;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentExamPrepHomeBinding;", "<init>", "()V", "", "f0", "", "source", "T", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "route", "S", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;)V", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "state", "a0", "(Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;)V", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$State;", "V", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$State;)V", "Landroid/os/Bundle;", "initView", "(Landroid/os/Bundle;)V", "onResume", "onPause", "", "hidden", "onHiddenChanged", "(Z)V", "onDestroyView", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "a", "Lkotlin/Lazy;", "F", "()Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "shared", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "E", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "network", "Lcom/mathsolvenow/panda/ui/main/home/FailedPlanExposure;", "c", "Lcom/mathsolvenow/panda/ui/main/home/FailedPlanExposure;", "failedPlanExposure", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "planLayoutListener", "", "e", "I", "filterScrollX", "f", "Z", "deletingPlan", "C", "()Lcom/mathsolvenow/panda/databinding/FragmentExamPrepHomeBinding;", "binding", "D", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel;", "model", "CourseAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepHomeFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,215:1\n172#2,9:216\n106#2,15:225\n1#3:240\n1#3:258\n1563#4:241\n1634#4,3:242\n774#4:245\n865#4,2:246\n1617#4,9:248\n1869#4:257\n1870#4:259\n1626#4:260\n774#4:261\n865#4,2:262\n1869#4,2:276\n1869#4:288\n774#4:289\n865#4,2:290\n1869#4,2:294\n774#4:296\n865#4,2:297\n1870#4:301\n256#5,2:264\n256#5,2:266\n256#5,2:268\n256#5,2:270\n256#5,2:272\n256#5,2:274\n256#5,2:278\n256#5,2:280\n256#5,2:282\n254#5,4:284\n256#5,2:292\n256#5,2:299\n157#5,8:302\n*S KotlinDebug\n*F\n+ 1 ExamPrepHomeFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment\n*L\n30#1:216,9\n32#1:225,15\n99#1:258\n97#1:241\n97#1:242,3\n98#1:245\n98#1:246,2\n99#1:248,9\n99#1:257\n99#1:259\n99#1:260\n118#1:261\n118#1:262,2\n129#1:276,2\n161#1:288\n162#1:289\n162#1:290,2\n170#1:294,2\n184#1:296\n184#1:297,2\n161#1:301\n120#1:264,2\n121#1:266,2\n122#1:268,2\n123#1:270,2\n126#1:272,2\n127#1:274,2\n155#1:278,2\n156#1:280,2\n157#1:282,2\n158#1:284,4\n166#1:292,2\n185#1:299,2\n42#1:302,8\n*E\n"})
public final class ExamPrepHomeFragment extends BaseVbFragment<ExamPrepHomeViewModel, FragmentExamPrepHomeBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy shared;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy network;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FailedPlanExposure failedPlanExposure;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnGlobalLayoutListener planLayoutListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int filterScrollX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean deletingPlan;

    /* JADX INFO: compiled from: ExamPrepHomeFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment$CourseAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment$CourseAdapter$Holder;", "", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", "courses", "Lkotlin/Function1;", "", "select", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "type", "e", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment$CourseAdapter$Holder;", "getItemCount", "()I", "holder", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment$CourseAdapter$Holder;I)V", "i", "Ljava/util/List;", "getCourses", "()Ljava/util/List;", "j", "Lkotlin/jvm/functions/Function1;", "getSelect", "()Lkotlin/jvm/functions/Function1;", "Holder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExamPrepHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepHomeFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment$CourseAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n1#2:216\n*E\n"})
    public static final class CourseAdapter extends RecyclerView.Adapter<Holder> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<ExamPrepCourse> courses;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Function1<ExamPrepCourse, Unit> select;

        /* JADX INFO: compiled from: ExamPrepHomeFragment.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeFragment$CourseAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemExamPrepCourseBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemExamPrepCourseBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemExamPrepCourseBinding;", "getBinding", "()Lcom/mathsolvenow/panda/databinding/ItemExamPrepCourseBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Holder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final ItemExamPrepCourseBinding binding;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Holder(@NotNull ItemExamPrepCourseBinding itemExamPrepCourseBinding) {
                super(itemExamPrepCourseBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemExamPrepCourseBinding, "binding");
                this.binding = itemExamPrepCourseBinding;
            }

            @NotNull
            public final ItemExamPrepCourseBinding getBinding() {
                return this.binding;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CourseAdapter(@NotNull List<ExamPrepCourse> list, @NotNull Function1<? super ExamPrepCourse, Unit> function1) {
            Intrinsics.checkNotNullParameter(list, "courses");
            Intrinsics.checkNotNullParameter(function1, "select");
            this.courses = list;
            this.select = function1;
        }

        public static final String c(int i) {
            if (i < 1000) {
                String str = NumberFormat.getIntegerInstance().format(Integer.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            if (i % 1000 == 0) {
                return (i / 1000) + CampaignEx.JSON_KEY_AD_K;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(((double) i) / 1000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public static final void d(CourseAdapter courseAdapter, ExamPrepCourse examPrepCourse, View view) {
            courseAdapter.select.invoke(examPrepCourse);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0040  */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull Holder holder, int position) {
            String title;
            List groupValues;
            Intrinsics.checkNotNullParameter(holder, "holder");
            final ExamPrepCourse examPrepCourse = this.courses.get(position);
            ItemExamPrepCourseBinding binding = holder.getBinding();
            MatchResult matchResultFind$default = Regex.find$default(new Regex("\\s+(20[0-9]{2})$"), examPrepCourse.getTitle(), 0, 2, (Object) null);
            TextView textView = binding.title;
            if (matchResultFind$default != null) {
                title = examPrepCourse.getTitle().substring(0, matchResultFind$default.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(title, "substring(...)");
                if (title == null) {
                    title = examPrepCourse.getTitle();
                }
            } else {
                title = examPrepCourse.getTitle();
            }
            textView.setText(title);
            binding.title.setLines(Intrinsics.areEqual(examPrepCourse.getFamily(), "ADMISSIONS") ? 1 : 2);
            TextView textView2 = binding.year;
            String str = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues.get(1);
            if (str == null) {
                str = "";
            }
            textView2.setText(str);
            binding.icon.setImageResource(RecentLearningIllustration.INSTANCE.resource(examPrepCourse.getExamCode(), examPrepCourse.getTitle()));
            TextView textView3 = binding.summary;
            Integer videos = examPrepCourse.getVideos();
            String string = videos != null ? binding.getRoot().getContext().getString(R.string.ep_home_videos, c(videos.intValue())) : null;
            Integer questions = examPrepCourse.getQuestions();
            textView3.setText(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{string, questions != null ? binding.getRoot().getContext().getString(R.string.ep_home_questions, c(questions.intValue())) : null}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamPrepHomeFragment.CourseAdapter.d(this.a, examPrepCourse, view);
                }
            });
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Holder onCreateViewHolder(@NotNull ViewGroup parent, int type) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemExamPrepCourseBinding itemExamPrepCourseBindingInflate = ItemExamPrepCourseBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemExamPrepCourseBindingInflate, "inflate(...)");
            return new Holder(itemExamPrepCourseBindingInflate);
        }

        public int getItemCount() {
            return this.courses.size();
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$initView$12, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepHomeFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function1<ExamPrepHomeViewModel.State, Unit> {
        public AnonymousClass12(Object obj) {
            super(1, obj, ExamPrepHomeFragment.class, "renderCatalog", "renderCatalog(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$State;)V", 0);
        }

        public final void a(ExamPrepHomeViewModel.State state) {
            Intrinsics.checkNotNullParameter(state, "p0");
            ((ExamPrepHomeFragment) ((CallableReference) this).receiver).V(state);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ExamPrepHomeViewModel.State) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$initView$9, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepHomeFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function1<NewHomeViewModel.RecentState, Unit> {
        public AnonymousClass9(Object obj) {
            super(1, obj, ExamPrepHomeFragment.class, "renderPlans", "renderPlans(Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(NewHomeViewModel.RecentState recentState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(recentState, "p0");
            ((ExamPrepHomeFragment) ((CallableReference) this).receiver).a0(recentState);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((NewHomeViewModel.RecentState) obj);
            return Unit.INSTANCE;
        }
    }

    public ExamPrepHomeFragment() {
        final Function0 function0 = null;
        this.shared = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(NewHomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m193invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m194invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m195invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m196invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStoreOwner m197invoke() {
                return (ViewModelStoreOwner) function1.invoke();
            }
        });
        this.network = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ExamPrepViewModel.class), new Function0<ViewModelStore>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m198invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m199invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function0;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m200invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
                return (hasDefaultViewModelProviderFactory2 == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.failedPlanExposure = new FailedPlanExposure(null, 1, null);
        this.planLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.examprep.v
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ExamPrepHomeFragment.U(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExamPrepViewModel E() {
        return (ExamPrepViewModel) this.network.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat G(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "root");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, view.getPaddingBottom());
        return windowInsetsCompat;
    }

    public static final Unit H(ExamPrepHomeFragment examPrepHomeFragment, Long l) {
        if (l.longValue() > 0) {
            examPrepHomeFragment.D().refresh(examPrepHomeFragment.E(), true);
        }
        return Unit.INSTANCE;
    }

    public static final void I(ExamPrepHomeFragment examPrepHomeFragment, View view) {
        examPrepHomeFragment.T("header");
    }

    public static final void J(ExamPrepHomeFragment examPrepHomeFragment, View view) {
        examPrepHomeFragment.T("empty_state");
    }

    public static final void K(ExamPrepHomeFragment examPrepHomeFragment, View view) {
        examPrepHomeFragment.S(ExamPrepRoute.INSTANCE.list());
    }

    public static final boolean L(FragmentExamPrepHomeBinding fragmentExamPrepHomeBinding, SwipeRefreshLayout swipeRefreshLayout, View view) {
        Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<unused var>");
        return fragmentExamPrepHomeBinding.scroll.canScrollVertically(-1);
    }

    public static final Unit M(ExamPrepHomeFragment examPrepHomeFragment) {
        examPrepHomeFragment.D().refreshAll(new ExamPrepHomeFragment$initView$6$1(examPrepHomeFragment, null), new ExamPrepHomeFragment$initView$6$2(examPrepHomeFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit N(FragmentExamPrepHomeBinding fragmentExamPrepHomeBinding, Boolean bool) {
        fragmentExamPrepHomeBinding.refreshLayout.setRefreshing(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit O(ExamPrepHomeFragment examPrepHomeFragment, Unit unit) {
        if (examPrepHomeFragment.isResumed() && !examPrepHomeFragment.isHidden() && examPrepHomeFragment.E().validSession()) {
            ToastUtils.showShort(R.string.please_try_again_later);
        }
        return Unit.INSTANCE;
    }

    public static final void P(ExamPrepHomeFragment examPrepHomeFragment, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
        examPrepHomeFragment.f0();
    }

    public static final void Q(ExamPrepHomeFragment examPrepHomeFragment) {
        examPrepHomeFragment.f0();
    }

    public static final void R(ExamPrepHomeFragment examPrepHomeFragment) {
        examPrepHomeFragment.f0();
    }

    public static final void U(ExamPrepHomeFragment examPrepHomeFragment) {
        examPrepHomeFragment.f0();
    }

    public static final void W(ExamPrepHomeViewModel.State state, ExamPrepHomeFragment examPrepHomeFragment, View view) {
        if (state.getFailed()) {
            ExamPrepHomeViewModel.refresh$default(examPrepHomeFragment.D(), examPrepHomeFragment.E(), false, 2, null);
        }
    }

    public static final void X(ExamPrepHomeFragment examPrepHomeFragment, String str, ShapeTextView shapeTextView, ItemExamPrepGroupBinding itemExamPrepGroupBinding, ExamPrepHomeViewModel.State state, View view) {
        examPrepHomeFragment.D().setSubject(str);
        examPrepHomeFragment.filterScrollX = RangesKt.coerceAtLeast((shapeTextView.getLeft() + (shapeTextView.getWidth() / 2)) - (itemExamPrepGroupBinding.filterScroll.getWidth() / 2), 0);
        examPrepHomeFragment.V(state);
    }

    public static final void Y(ItemExamPrepGroupBinding itemExamPrepGroupBinding, ExamPrepHomeFragment examPrepHomeFragment) {
        itemExamPrepGroupBinding.filterScroll.scrollTo(examPrepHomeFragment.filterScrollX, 0);
    }

    public static final Unit Z(ExamPrepHomeFragment examPrepHomeFragment, ExamPrepHomeViewModel.State state, ExamPrepCourse examPrepCourse) {
        List<ExamPrepCourse> courses;
        Intrinsics.checkNotNullParameter(examPrepCourse, "course");
        ExamPrepHomeViewModel.State state2 = (ExamPrepHomeViewModel.State) examPrepHomeFragment.D().getState().getValue();
        if (state2 != null && (courses = state2.getCourses()) != null && courses.contains(examPrepCourse) && !state.getLoading() && !state.getFailed()) {
            examPrepHomeFragment.S(examPrepHomeFragment.D().courseRoute(examPrepCourse));
        }
        return Unit.INSTANCE;
    }

    public static final void b0(NewHomeViewModel.RecentState recentState, ExamPrepHomeFragment examPrepHomeFragment, View view) {
        if (recentState instanceof NewHomeViewModel.RecentState.Error) {
            NewHomeViewModel.refresh$default(examPrepHomeFragment.F(), false, false, 3, null);
        }
    }

    public static final void c0(ExamPrepHomeFragment examPrepHomeFragment, RecentLearning recentLearning, View view) {
        if (examPrepHomeFragment.F().owns(recentLearning)) {
            if (recentLearning.getFailed()) {
                ToastUtils.showShort(R.string.new_home_failed);
                return;
            }
            ExamPrepLocation location = recentLearning.getLocation();
            if (location != null) {
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                Pair pair = TuplesKt.to("ep_id", location.getEpId());
                String status = location.getStatus();
                if (status == null) {
                    status = "";
                }
                firebaseLogger.logEvent("study_plan_list_click", MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("status", status)}));
                examPrepHomeFragment.S(ExamPrepRoute.INSTANCE.plan(location));
            }
        }
    }

    public static final boolean d0(final ExamPrepHomeFragment examPrepHomeFragment, RecentLearning recentLearning, View view) {
        if (examPrepHomeFragment.deletingPlan || !recentLearning.getOwned() || !examPrepHomeFragment.F().owns(recentLearning)) {
            return true;
        }
        ExamPrepPlanBindingKt.confirmExamPrepDelete$default(examPrepHomeFragment, recentLearning, examPrepHomeFragment.F(), examPrepHomeFragment.E(), new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.w
            public final Object invoke(Object obj) {
                return ExamPrepHomeFragment.e0(this.a, ((Boolean) obj).booleanValue());
            }
        }, null, 16, null);
        return true;
    }

    public static final Unit e0(ExamPrepHomeFragment examPrepHomeFragment, boolean z) {
        examPrepHomeFragment.deletingPlan = z;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentExamPrepHomeBinding C() {
        return (FragmentExamPrepHomeBinding) getBindingOrNull();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ExamPrepHomeViewModel D() {
        return (ExamPrepHomeViewModel) getMViewModel();
    }

    public final NewHomeViewModel F() {
        return (NewHomeViewModel) this.shared.getValue();
    }

    public final void S(ExamPrepRoute route) {
        if (E().validSession() && isResumed()) {
            if (Intrinsics.areEqual(route.getEntry(), "list")) {
                ExamPrepSheet.Companion companion = ExamPrepSheet.INSTANCE;
                FragmentManager parentFragmentManager = getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
                companion.show(parentFragmentManager, E().getUid());
                return;
            }
            ExamPrepActivity.Companion companion2 = ExamPrepActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion2.start(contextRequireContext, route);
        }
    }

    public final void T(String source) {
        FirebaseLogger.INSTANCE.logEvent("Exam_TAB_Create", MapsKt.mapOf(TuplesKt.to("source", source)));
        S(ExamPrepRoute.INSTANCE.create());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [android.view.View, android.widget.HorizontalScrollView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35, types: [int] */
    /* JADX WARN: Type inference failed for: r1v60 */
    public final void V(final ExamPrepHomeViewModel.State state) {
        Iterator it;
        String str;
        FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC = C();
        if (fragmentExamPrepHomeBindingC == null) {
            return;
        }
        fragmentExamPrepHomeBindingC.catalog.removeAllViews();
        LinearLayout linearLayout = fragmentExamPrepHomeBindingC.catalogSkeleton;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "catalogSkeleton");
        boolean z = false;
        linearLayout.setVisibility(state.getLoading() && state.getCourses().isEmpty() ? 0 : 8);
        TextView textView = fragmentExamPrepHomeBindingC.catalogStatus;
        Intrinsics.checkNotNullExpressionValue(textView, "catalogStatus");
        textView.setVisibility(state.getFailed() ? 0 : 8);
        TextView textView2 = fragmentExamPrepHomeBindingC.catalogTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "catalogTitle");
        textView2.setVisibility(!state.getCourses().isEmpty() || (!state.getFailed() && state.getLoading()) ? 0 : 8);
        TextView textView3 = fragmentExamPrepHomeBindingC.catalogSubtitle;
        Intrinsics.checkNotNullExpressionValue(textView3, "catalogSubtitle");
        TextView textView4 = fragmentExamPrepHomeBindingC.catalogTitle;
        Intrinsics.checkNotNullExpressionValue(textView4, "catalogTitle");
        textView3.setVisibility(textView4.getVisibility() == 0 ? 0 : 8);
        fragmentExamPrepHomeBindingC.catalogStatus.setText(state.getLoading() ? R.string.new_home_loading : state.getFailed() ? R.string.new_home_error : R.string.ep_home_no_courses);
        fragmentExamPrepHomeBindingC.catalogStatus.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepHomeFragment.W(state, this, view);
            }
        });
        Iterator it2 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("ADMISSIONS", Integer.valueOf(R.string.ep_home_admissions)), TuplesKt.to("AP", Integer.valueOf(R.string.ep_home_ap)), TuplesKt.to("OTHER", Integer.valueOf(R.string.ep_home_other))}).iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            String str2 = (String) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            List<ExamPrepCourse> courses = state.getCourses();
            ArrayList arrayList = new ArrayList();
            for (Object obj : courses) {
                if (Intrinsics.areEqual(((ExamPrepCourse) obj).getFamily(), str2)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                it = it2;
            } else {
                final ItemExamPrepGroupBinding itemExamPrepGroupBindingInflate = ItemExamPrepGroupBinding.inflate(getLayoutInflater(), fragmentExamPrepHomeBindingC.catalog, z);
                Intrinsics.checkNotNullExpressionValue(itemExamPrepGroupBindingInflate, "inflate(...)");
                itemExamPrepGroupBindingInflate.title.setText(iIntValue);
                ?? r2 = itemExamPrepGroupBindingInflate.filterScroll;
                Intrinsics.checkNotNullExpressionValue((Object) r2, "filterScroll");
                r2.setVisibility(Intrinsics.areEqual(str2, "AP") ? z : 8);
                String str3 = "all";
                if (Intrinsics.areEqual(str2, "AP")) {
                    for (Pair pair2 : CollectionsKt.listOf(new Pair[]{TuplesKt.to("all", Integer.valueOf(R.string.ep_home_all)), TuplesKt.to("math", Integer.valueOf(R.string.ep_home_math)), TuplesKt.to("science", Integer.valueOf(R.string.ep_home_science)), TuplesKt.to("arts", Integer.valueOf(R.string.ep_home_arts)), TuplesKt.to("language", Integer.valueOf(R.string.ep_home_language)), TuplesKt.to("social", Integer.valueOf(R.string.ep_home_social)), TuplesKt.to("business", Integer.valueOf(R.string.ep_home_business)), TuplesKt.to("engineering", Integer.valueOf(R.string.ep_home_engineering))})) {
                        final String str4 = (String) pair2.component1();
                        int iIntValue2 = ((Number) pair2.component2()).intValue();
                        final ShapeTextView root = ItemExamPrepFilterBinding.inflate(getLayoutInflater(), itemExamPrepGroupBindingInflate.filters, z).getRoot();
                        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                        root.setText(iIntValue2);
                        root.setSelected(Intrinsics.areEqual(str4, D().getSubject()));
                        root.setTextColor(getResources().getColor(root.isSelected() ? R.color.ep_home_chip_selected_text : R.color.ep_home_chip_text, null));
                        root.getShapeDrawableBuilder().setSolidColor(getResources().getColor(root.isSelected() ? R.color.ep_home_chip_selected_bg : R.color.ep_home_chip_bg, null)).intoBackground();
                        root.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.y
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ExamPrepHomeFragment.X(this.a, str4, root, itemExamPrepGroupBindingInflate, state, view);
                            }
                        });
                        itemExamPrepGroupBindingInflate.filters.addView(root);
                        str3 = str3;
                        it2 = it2;
                        z = false;
                    }
                    it = it2;
                    str = str3;
                    itemExamPrepGroupBindingInflate.filterScroll.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.examprep.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            ExamPrepHomeFragment.Y(itemExamPrepGroupBindingInflate, this);
                        }
                    });
                } else {
                    it = it2;
                    str = "all";
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    ExamPrepCourse examPrepCourse = (ExamPrepCourse) obj2;
                    if (!Intrinsics.areEqual(str2, "AP") || Intrinsics.areEqual(D().getSubject(), str) || Intrinsics.areEqual(examPrepCourse.getSubject(), D().getSubject())) {
                        arrayList2.add(obj2);
                    }
                }
                TextView textView5 = itemExamPrepGroupBindingInflate.empty;
                Intrinsics.checkNotNullExpressionValue(textView5, "empty");
                textView5.setVisibility(arrayList2.isEmpty() ? 0 : 8);
                itemExamPrepGroupBindingInflate.courses.setLayoutManager(new GridLayoutManager(requireContext(), 2));
                itemExamPrepGroupBindingInflate.courses.setAdapter(new CourseAdapter(arrayList2, new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.a0
                    public final Object invoke(Object obj3) {
                        return ExamPrepHomeFragment.Z(this.a, state, (ExamPrepCourse) obj3);
                    }
                }));
                fragmentExamPrepHomeBindingC.catalog.addView(itemExamPrepGroupBindingInflate.getRoot());
            }
            it2 = it;
            z = false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a0(final NewHomeViewModel.RecentState state) throws NoWhenBranchMatchedException {
        FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC = C();
        if (fragmentExamPrepHomeBindingC == null) {
            return;
        }
        boolean z = state instanceof NewHomeViewModel.RecentState.Ready;
        NewHomeViewModel.RecentState.Ready ready = z ? (NewHomeViewModel.RecentState.Ready) state : null;
        List<RecentLearning> records = ready != null ? ready.getRecords() : null;
        if (records == null) {
            records = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : records) {
            if (((RecentLearning) obj).getKind() == RecentLearning.Kind.EXAM_PREP) {
                arrayList.add(obj);
            }
        }
        ShapeTextView shapeTextView = fragmentExamPrepHomeBindingC.create;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "create");
        shapeTextView.setVisibility(!arrayList.isEmpty() ? 0 : 8);
        ShapeLinearLayout shapeLinearLayout = fragmentExamPrepHomeBindingC.createFirst;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "createFirst");
        shapeLinearLayout.setVisibility(z && arrayList.isEmpty() ? 0 : 8);
        LinearLayout linearLayout = fragmentExamPrepHomeBindingC.listSkeleton;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "listSkeleton");
        linearLayout.setVisibility(state instanceof NewHomeViewModel.RecentState.Loading ? 0 : 8);
        TextView textView = fragmentExamPrepHomeBindingC.listStatus;
        Intrinsics.checkNotNullExpressionValue(textView, "listStatus");
        boolean z2 = state instanceof NewHomeViewModel.RecentState.Error;
        textView.setVisibility(z2 ? 0 : 8);
        fragmentExamPrepHomeBindingC.listStatus.setText(z2 ? R.string.new_home_error : R.string.new_home_loading);
        fragmentExamPrepHomeBindingC.listStatus.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepHomeFragment.b0(state, this, view);
            }
        });
        LinearLayout linearLayout2 = fragmentExamPrepHomeBindingC.myPrepHeader;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "myPrepHeader");
        linearLayout2.setVisibility(!arrayList.isEmpty() ? 0 : 8);
        TextView textView2 = fragmentExamPrepHomeBindingC.seeAll;
        Intrinsics.checkNotNullExpressionValue(textView2, "seeAll");
        textView2.setVisibility(arrayList.size() > 3 ? 0 : 8);
        fragmentExamPrepHomeBindingC.myPrepRows.removeAllViews();
        for (final RecentLearning recentLearning : CollectionsKt.take(arrayList, 3)) {
            ItemNewHomeRecentBinding itemNewHomeRecentBindingInflate = ItemNewHomeRecentBinding.inflate(getLayoutInflater(), fragmentExamPrepHomeBindingC.myPrepRows, false);
            Intrinsics.checkNotNullExpressionValue(itemNewHomeRecentBindingInflate, "inflate(...)");
            ExamPrepPlanBindingKt.bindExamPrepPlan$default(itemNewHomeRecentBindingInflate, recentLearning, false, 2, null);
            itemNewHomeRecentBindingInflate.getRoot().setTag(recentLearning);
            itemNewHomeRecentBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamPrepHomeFragment.c0(this.a, recentLearning, view);
                }
            });
            itemNewHomeRecentBindingInflate.getRoot().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.u
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return ExamPrepHomeFragment.d0(this.a, recentLearning, view);
                }
            });
            fragmentExamPrepHomeBindingC.myPrepRows.addView(itemNewHomeRecentBindingInflate.getRoot());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f0() {
        FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC = C();
        if (fragmentExamPrepHomeBindingC != null && isResumed() && !isHidden() && fragmentExamPrepHomeBindingC.scroll.isShown()) {
            Rect rect = new Rect();
            fragmentExamPrepHomeBindingC.scroll.getHitRect(rect);
            IntRange intRangeUntil = RangesKt.until(0, fragmentExamPrepHomeBindingC.myPrepRows.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(fragmentExamPrepHomeBindingC.myPrepRows.getChildAt(it.nextInt()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                View view = (View) obj;
                if (view.isShown() && view.getLocalVisibleRect(new Rect())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object tag = ((View) it2.next()).getTag();
                RecentLearning recentLearning = tag instanceof RecentLearning ? (RecentLearning) tag : null;
                if (recentLearning != null) {
                    arrayList3.add(recentLearning);
                }
            }
            if (rect.isEmpty()) {
                return;
            }
            FailedPlanExposure failedPlanExposure = this.failedPlanExposure;
            String uid = E().getUid();
            failedPlanExposure.rowsShown(uid.length() > 0 ? uid : null, arrayList3);
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle state) {
        final FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC = C();
        if (fragmentExamPrepHomeBindingC == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ViewCompat.setOnApplyWindowInsetsListener(fragmentExamPrepHomeBindingC.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.examprep.c0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ExamPrepHomeFragment.G(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(fragmentExamPrepHomeBindingC.getRoot());
        fragmentExamPrepHomeBindingC.create.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepHomeFragment.I(this.a, view);
            }
        });
        fragmentExamPrepHomeBindingC.createFirst.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepHomeFragment.J(this.a, view);
            }
        });
        fragmentExamPrepHomeBindingC.seeAll.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.examprep.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamPrepHomeFragment.K(this.a, view);
            }
        });
        fragmentExamPrepHomeBindingC.refreshLayout.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.mathsolvenow.panda.ui.examprep.m
            public final boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return ExamPrepHomeFragment.L(fragmentExamPrepHomeBindingC, swipeRefreshLayout, view);
            }
        });
        SwipeRefreshLayout swipeRefreshLayout = fragmentExamPrepHomeBindingC.refreshLayout;
        Intrinsics.checkNotNullExpressionValue(swipeRefreshLayout, "refreshLayout");
        CustomViewExtKt.init(swipeRefreshLayout, (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.n
            public final Object invoke() {
                return ExamPrepHomeFragment.M(this.a);
            }
        });
        D().getRefreshing().observe(getViewLifecycleOwner(), new ExamPrepHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.o
            public final Object invoke(Object obj) {
                return ExamPrepHomeFragment.N(fragmentExamPrepHomeBindingC, (Boolean) obj);
            }
        }));
        D().getRefreshFailed().observe(getViewLifecycleOwner(), new ExamPrepHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.p
            public final Object invoke(Object obj) {
                return ExamPrepHomeFragment.O(this.a, (Unit) obj);
            }
        }));
        F().getRecent().observe(getViewLifecycleOwner(), new ExamPrepHomeFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass9(this)));
        fragmentExamPrepHomeBindingC.scroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.mathsolvenow.panda.ui.examprep.q
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                ExamPrepHomeFragment.P(this.a, nestedScrollView, i, i2, i3, i4);
            }
        });
        fragmentExamPrepHomeBindingC.myPrepRows.getViewTreeObserver().addOnGlobalLayoutListener(this.planLayoutListener);
        F().getRevision().observe(getViewLifecycleOwner(), new ExamPrepHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.r
            public final Object invoke(Object obj) {
                return ExamPrepHomeFragment.H(this.a, (Long) obj);
            }
        }));
        D().getState().observe(getViewLifecycleOwner(), new ExamPrepHomeFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass12(this)));
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmVbFragment
    public void onDestroyView() {
        LinearLayout linearLayout;
        ViewTreeObserver viewTreeObserver;
        FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC = C();
        if (fragmentExamPrepHomeBindingC != null && (linearLayout = fragmentExamPrepHomeBindingC.myPrepRows) != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.planLayoutListener);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean hidden) {
        FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC;
        LinearLayout linearLayout;
        super.onHiddenChanged(hidden);
        this.failedPlanExposure.setPageVisible(!hidden && isResumed());
        if (hidden || (fragmentExamPrepHomeBindingC = C()) == null || (linearLayout = fragmentExamPrepHomeBindingC.myPrepRows) == null) {
            return;
        }
        linearLayout.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.examprep.k
            @Override // java.lang.Runnable
            public final void run() {
                ExamPrepHomeFragment.Q(this.a);
            }
        });
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseVbFragment
    public void onPause() {
        this.failedPlanExposure.setPageVisible(false);
        super.onPause();
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        LinearLayout linearLayout;
        super.onResume();
        this.failedPlanExposure.setPageVisible(!isHidden());
        FragmentExamPrepHomeBinding fragmentExamPrepHomeBindingC = C();
        if (fragmentExamPrepHomeBindingC != null && (linearLayout = fragmentExamPrepHomeBindingC.myPrepRows) != null) {
            linearLayout.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.examprep.b0
                @Override // java.lang.Runnable
                public final void run() {
                    ExamPrepHomeFragment.R(this.a);
                }
            });
        }
        FirebaseLogger.INSTANCE.logEvent("Home_Exam_TAB");
        NewHomeViewModel.refresh$default(F(), false, false, 3, null);
        ExamPrepHomeViewModel.refresh$default(D(), E(), false, 2, null);
    }
}
