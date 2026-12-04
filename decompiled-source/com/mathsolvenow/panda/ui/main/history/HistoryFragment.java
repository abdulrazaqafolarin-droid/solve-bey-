package com.mathsolvenow.panda.ui.main.history;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.QuickViewHolder;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.SolveBackAdHelper;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithMessageSummary;
import com.mathsolvenow.panda.databinding.FragmentHistoryBinding;
import com.mathsolvenow.panda.ui.ask.AskIntentData;
import com.mathsolvenow.panda.ui.ask.SolveAskActivity;
import com.mathsolvenow.panda.ui.detail.SolveyDetailActivity;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistoryFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/panda/ui/main/history/HistoryViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentHistoryBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "onResume", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "item", "t", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;)V", "", "a", "Ljava/lang/String;", "TAG", "Landroidx/recyclerview/widget/RecyclerView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/mathsolvenow/panda/ui/main/history/HistoryFragment$HistoryAdapter;", "c", "Lcom/mathsolvenow/panda/ui/main/history/HistoryFragment$HistoryAdapter;", "adapter", "HistoryAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryFragment extends BaseFragment<HistoryViewModel, FragmentHistoryBinding> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "广告服务-历史记录";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HistoryAdapter adapter = new HistoryAdapter(new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.a
        public final Object invoke(Object obj) {
            return HistoryFragment.n(this.a, (SolvedProblemWithMessageSummary) obj);
        }
    }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.b
        public final Object invoke(Object obj) {
            return HistoryFragment.o(this.a, (SolvedProblemWithMessageSummary) obj);
        }
    });

    /* JADX INFO: compiled from: HistoryFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistoryFragment$HistoryAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "Lkotlin/Function1;", "", "onRetryClick", "onAskClick", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "holder", "position", "item", "onBindViewHolder", "(Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;ILcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;)V", "v", "Lkotlin/jvm/functions/Function1;", "w", "x", "Landroid/content/Context;", "mContext", "", "", "y", "Lkotlin/Lazy;", "n", "()Ljava/util/Map;", "statusColorMap", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HistoryAdapter extends BaseQuickAdapter<SolvedProblemWithMessageSummary, QuickViewHolder> {

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @NotNull
        public final Function1<SolvedProblemWithMessageSummary, Unit> onRetryClick;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @NotNull
        public final Function1<SolvedProblemWithMessageSummary, Unit> onAskClick;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        public Context mContext;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @NotNull
        public final Lazy statusColorMap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HistoryAdapter(@NotNull Function1<? super SolvedProblemWithMessageSummary, Unit> function1, @NotNull Function1<? super SolvedProblemWithMessageSummary, Unit> function2) {
            super((List) null, 1, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(function1, "onRetryClick");
            Intrinsics.checkNotNullParameter(function2, "onAskClick");
            this.onRetryClick = function1;
            this.onAskClick = function2;
            this.statusColorMap = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.main.history.g
                public final Object invoke() {
                    return HistoryFragment.HistoryAdapter.q(this.a);
                }
            });
        }

        public static final void o(HistoryAdapter historyAdapter, SolvedProblemWithMessageSummary solvedProblemWithMessageSummary, View view) {
            historyAdapter.onRetryClick.invoke(solvedProblemWithMessageSummary);
            FirebaseLogger.INSTANCE.logEvent("Solve_Unsolved_Retry");
        }

        public static final void p(HistoryAdapter historyAdapter, SolvedProblemWithMessageSummary solvedProblemWithMessageSummary, View view) {
            historyAdapter.onAskClick.invoke(solvedProblemWithMessageSummary);
        }

        public static final Map q(HistoryAdapter historyAdapter) {
            SolvedProblemStatus solvedProblemStatus = SolvedProblemStatus.SUCCESS;
            Context context = historyAdapter.mContext;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            Pair pair = TuplesKt.to(solvedProblemStatus.toStatusString(context), Integer.valueOf(R.color.c_40c700));
            SolvedProblemStatus solvedProblemStatus2 = SolvedProblemStatus.ANALYZING;
            Context context3 = historyAdapter.mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context3 = null;
            }
            Pair pair2 = TuplesKt.to(solvedProblemStatus2.toStatusString(context3), Integer.valueOf(R.color.c_f6a507));
            SolvedProblemStatus solvedProblemStatus3 = SolvedProblemStatus.RECOGNIZE_FAIL;
            Context context4 = historyAdapter.mContext;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context4 = null;
            }
            Pair pair3 = TuplesKt.to(solvedProblemStatus3.toStatusString(context4), Integer.valueOf(R.color.c_f30a34));
            SolvedProblemStatus solvedProblemStatus4 = SolvedProblemStatus.FAIL;
            Context context5 = historyAdapter.mContext;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context5 = null;
            }
            Pair pair4 = TuplesKt.to(solvedProblemStatus4.toStatusString(context5), Integer.valueOf(R.color.c_f30a34));
            SolvedProblemStatus solvedProblemStatus5 = SolvedProblemStatus.REFUND;
            Context context6 = historyAdapter.mContext;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context6;
            }
            return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(solvedProblemStatus5.toStatusString(context2), Integer.valueOf(R.color.c_007aff))});
        }

        public final Map<String, Integer> n() {
            return (Map) this.statusColorMap.getValue();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:12:0x0067  */
        /* JADX WARN: Code duplicated, block: B:20:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b1  */
        public void onBindViewHolder(@NotNull QuickViewHolder holder, int position, @Nullable final SolvedProblemWithMessageSummary item) throws NoWhenBranchMatchedException {
            int i;
            Context context;
            String statusString;
            Intrinsics.checkNotNullParameter(holder, "holder");
            View view = ((RecyclerView.ViewHolder) holder).itemView;
            if (item != null) {
                ImageView imageView = (ImageView) view.findViewById(R.id.view_image);
                TextView textView = (TextView) view.findViewById(R.id.text_status);
                AppCompatButton appCompatButtonFindViewById = view.findViewById(R.id.btn_refush);
                View viewFindViewById = view.findViewById(R.id.view_dot);
                View viewFindViewById2 = view.findViewById(R.id.layoutAsk);
                TextView textView2 = (TextView) view.findViewById(R.id.tvAskContent);
                if (Intrinsics.areEqual(Boolean.TRUE, item.getProblem().getUnread())) {
                    Integer status = item.getProblem().getStatus();
                    int value = SolvedProblemStatus.SUCCESS.getValue();
                    if (status != null && status.intValue() == value) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                } else {
                    i = 8;
                }
                viewFindViewById.setVisibility(i);
                Glide.with(view).load(new File(item.getProblem().getImagePath())).into(imageView);
                SolvedProblemStatus.Companion companion = SolvedProblemStatus.INSTANCE;
                Integer status2 = item.getProblem().getStatus();
                Intrinsics.checkNotNull(status2);
                SolvedProblemStatus solvedProblemStatusFromValue = companion.fromValue(status2.intValue());
                Context context2 = null;
                if (solvedProblemStatusFromValue == null) {
                    SolvedProblemStatus solvedProblemStatus = SolvedProblemStatus.FAIL;
                    context = this.mContext;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context = null;
                    }
                    statusString = solvedProblemStatus.toStatusString(context);
                } else {
                    Context context3 = this.mContext;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context3 = null;
                    }
                    statusString = solvedProblemStatusFromValue.toStatusString(context3);
                    if (statusString == null) {
                        SolvedProblemStatus solvedProblemStatus2 = SolvedProblemStatus.FAIL;
                        context = this.mContext;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        statusString = solvedProblemStatus2.toStatusString(context);
                    }
                }
                textView.setText(statusString);
                Integer num = n().get(statusString);
                int iIntValue = num != null ? num.intValue() : R.color.c_f6a507;
                Drawable drawable = view.getResources().getDrawable(R.drawable.rounded_status_background);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                Context context4 = this.mContext;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                } else {
                    context2 = context4;
                }
                gradientDrawable.setColor(ContextCompat.getColor(context2, iIntValue));
                textView.setBackground(gradientDrawable);
                boolean z = solvedProblemStatusFromValue == SolvedProblemStatus.FAIL;
                boolean z2 = solvedProblemStatusFromValue == SolvedProblemStatus.RECOGNIZE_FAIL;
                appCompatButtonFindViewById.setVisibility((z || z2) ? 0 : 8);
                if (z2) {
                    appCompatButtonFindViewById.setBackgroundResource(R.mipmap.ic_history_camera);
                } else {
                    appCompatButtonFindViewById.setBackgroundResource(R.mipmap.ic_refresh_solvi);
                }
                appCompatButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HistoryFragment.HistoryAdapter.o(this.a, item, view2);
                    }
                });
                if (item.getMessage() == null) {
                    viewFindViewById2.setVisibility(8);
                    return;
                }
                viewFindViewById2.setVisibility(0);
                textView2.setText(item.getMessage().getContent());
                viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HistoryFragment.HistoryAdapter.p(this.a, item, view2);
                    }
                });
            }
        }

        @NotNull
        public QuickViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.mContext = context;
            return new QuickViewHolder(R.layout.fragment_history_item, parent);
        }
    }

    public static final Unit n(HistoryFragment historyFragment, SolvedProblemWithMessageSummary solvedProblemWithMessageSummary) {
        Intrinsics.checkNotNullParameter(solvedProblemWithMessageSummary, "item");
        String questionId = solvedProblemWithMessageSummary.getProblem().getQuestionId();
        Context activity = historyFragment.getActivity();
        if (activity != null && Intrinsics.areEqual(solvedProblemWithMessageSummary.getProblem().isStream(), Boolean.TRUE)) {
            if (Intrinsics.areEqual(solvedProblemWithMessageSummary.getProblem().getApiVersion(), "v9")) {
                Integer status = solvedProblemWithMessageSummary.getProblem().getStatus();
                int value = SolvedProblemStatus.RECOGNIZE_FAIL.getValue();
                if (status != null && status.intValue() == value) {
                    MainActivity.INSTANCE.start(activity, 0);
                } else {
                    SolveyStreamDetailActivityV9.INSTANCE.launchFromHistory(activity, questionId);
                }
            } else {
                SolveyStreamDetailActivityV2.Companion.toSolveyStreamDetailActivity$default(SolveyStreamDetailActivityV2.INSTANCE, activity, questionId, null, 4, null);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.History_Question_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
            }
            SolveBackAdHelper.INSTANCE.loadAds();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit o(final HistoryFragment historyFragment, SolvedProblemWithMessageSummary solvedProblemWithMessageSummary) {
        Intrinsics.checkNotNullParameter(solvedProblemWithMessageSummary, "item");
        final boolean zShouldLockFollowup = ThirdPartyModelUsageTracker.INSTANCE.shouldLockFollowup(solvedProblemWithMessageSummary.getProblem().getQuestionId());
        ((HistoryViewModel) historyFragment.getMViewModel()).handleAskClick(solvedProblemWithMessageSummary, new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.e
            public final Object invoke(Object obj) {
                return HistoryFragment.p(this.a, zShouldLockFollowup, (AskIntentData) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit p(HistoryFragment historyFragment, boolean z, AskIntentData askIntentData) {
        Intrinsics.checkNotNullParameter(askIntentData, "askIntentData");
        Context activity = historyFragment.getActivity();
        if (activity != null) {
            if (!historyFragment.isActive()) {
                return Unit.INSTANCE;
            }
            askIntentData.setFollowupLocked(z);
            SolveAskActivity.INSTANCE.start(activity, askIntentData);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.History_Question_Followup_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, askIntentData.getQuestionId())));
        }
        return Unit.INSTANCE;
    }

    public static final Unit q(final HistoryFragment historyFragment, List list) {
        historyFragment.adapter.submitList(list);
        historyFragment.adapter.notifyDataSetChanged();
        historyFragment.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.f
            public final void onClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HistoryFragment.r(this.a, baseQuickAdapter, view, i);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void r(HistoryFragment historyFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        historyFragment.t((SolvedProblemWithMessageSummary) baseQuickAdapter.getItems().get(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit s(HistoryFragment historyFragment, List list) {
        ((HistoryViewModel) historyFragment.getMViewModel()).getSolvedProblems().setValue(list);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public void initView(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("standalone")) {
            ((FragmentHistoryBinding) getMDatabind()).historyTitle.setVisibility(8);
        }
        RecyclerView recyclerView = ((FragmentHistoryBinding) getMDatabind()).recyclerview;
        this.recyclerView = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(this.adapter);
        HistoryAdapter historyAdapter = this.adapter;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        historyAdapter.setEmptyViewLayout(contextRequireContext, R.layout.fragment_history_empty);
        this.adapter.setEmptyViewEnable(true);
        ((HistoryViewModel) getMViewModel()).getSolvedProblems().observe(this, new HistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.c
            public final Object invoke(Object obj) {
                return HistoryFragment.q(this.a, (List) obj);
            }
        }));
        ((HistoryViewModel) getMViewModel()).getRepository().observeSolvedMsgData().observe(this, new HistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.history.d
            public final Object invoke(Object obj) {
                return HistoryFragment.s(this.a, (List) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        ((HistoryViewModel) getMViewModel()).updateAnalyzingProblems();
    }

    public final void t(SolvedProblemWithMessageSummary item) {
        String questionId = item.getProblem().getQuestionId();
        Context activity = getActivity();
        if (activity != null) {
            if (!Intrinsics.areEqual(item.getProblem().isStream(), Boolean.TRUE)) {
                SolveyDetailActivity.Companion.toSolveyDetailActivity$default(SolveyDetailActivity.INSTANCE, activity, questionId, null, 4, null);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.History_Question_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
                return;
            }
            if (!Intrinsics.areEqual(item.getProblem().getApiVersion(), "v9")) {
                SolveyStreamDetailActivityV2.Companion.toSolveyStreamDetailActivity$default(SolveyStreamDetailActivityV2.INSTANCE, activity, questionId, null, 4, null);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.History_Question_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
                return;
            }
            Integer status = item.getProblem().getStatus();
            int value = SolvedProblemStatus.SUCCESS.getValue();
            if (status != null && status.intValue() == value) {
                SolveyStreamDetailActivityV9.INSTANCE.launchFromHistory(activity, questionId);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.History_Question_Click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId)));
                return;
            }
            int value2 = SolvedProblemStatus.RECOGNIZE_FAIL.getValue();
            if (status != null && status.intValue() == value2) {
                MainActivity.INSTANCE.start(activity, 0);
                return;
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "V9版本且未成功，不跳转解析页: questionId=" + questionId + ", status=" + item.getProblem().getStatus());
        }
    }
}
