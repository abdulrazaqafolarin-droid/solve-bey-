package com.mathsolvenow.panda.ui.main.history;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.databinding.ItemHistorySelectionMonthBinding;
import com.mathsolvenow.panda.databinding.ItemHistorySelectionQuestionBinding;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HistorySelectionActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0018\u0019B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlin/Function1;", "", "", "toggle", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "i", "Lkotlin/jvm/functions/Function1;", "MonthHolder", "QuestionHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistorySelectionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistorySelectionActivity.kt\ncom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,135:1\n1#2:136\n256#3,2:137\n256#3,2:139\n256#3,2:141\n*S KotlinDebug\n*F\n+ 1 HistorySelectionActivity.kt\ncom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter\n*L\n125#1:137,2\n126#1:139,2\n130#1:141,2\n*E\n"})
final class HistorySelectionAdapter extends ListAdapter<HistorySelectionViewModel.Row, RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> toggle;

    /* JADX INFO: compiled from: HistorySelectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter$MonthHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionMonthBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionMonthBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionMonthBinding;", "a", "()Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionMonthBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MonthHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemHistorySelectionMonthBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MonthHolder(@NotNull ItemHistorySelectionMonthBinding itemHistorySelectionMonthBinding) {
            super(itemHistorySelectionMonthBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemHistorySelectionMonthBinding, "binding");
            this.binding = itemHistorySelectionMonthBinding;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ItemHistorySelectionMonthBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX INFO: compiled from: HistorySelectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionAdapter$QuestionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionQuestionBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionQuestionBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionQuestionBinding;", "a", "()Lcom/mathsolvenow/panda/databinding/ItemHistorySelectionQuestionBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class QuestionHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ItemHistorySelectionQuestionBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuestionHolder(@NotNull ItemHistorySelectionQuestionBinding itemHistorySelectionQuestionBinding) {
            super(itemHistorySelectionQuestionBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemHistorySelectionQuestionBinding, "binding");
            this.binding = itemHistorySelectionQuestionBinding;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ItemHistorySelectionQuestionBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HistorySelectionAdapter(@NotNull Function1<? super String, Unit> function1) {
        super(new DiffUtil.ItemCallback<HistorySelectionViewModel.Row>() { // from class: com.mathsolvenow.panda.ui.main.history.HistorySelectionAdapter.1
            public boolean areContentsTheSame(HistorySelectionViewModel.Row old, HistorySelectionViewModel.Row row) {
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(row, "new");
                return Intrinsics.areEqual(old, row);
            }

            public boolean areItemsTheSame(HistorySelectionViewModel.Row old, HistorySelectionViewModel.Row row) {
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(row, "new");
                if ((old instanceof HistorySelectionViewModel.Row.Month) && (row instanceof HistorySelectionViewModel.Row.Month)) {
                    return Intrinsics.areEqual(((HistorySelectionViewModel.Row.Month) old).getTitle(), ((HistorySelectionViewModel.Row.Month) row).getTitle());
                }
                if ((old instanceof HistorySelectionViewModel.Row.Question) && (row instanceof HistorySelectionViewModel.Row.Question)) {
                    return Intrinsics.areEqual(((HistorySelectionViewModel.Row.Question) old).getItem().getProblem().getQuestionId(), ((HistorySelectionViewModel.Row.Question) row).getItem().getProblem().getQuestionId());
                }
                return false;
            }
        });
        Intrinsics.checkNotNullParameter(function1, "toggle");
        this.toggle = function1;
    }

    public static final void b(HistorySelectionAdapter historySelectionAdapter, SolvedProblem solvedProblem, View view) {
        historySelectionAdapter.toggle.invoke(solvedProblem.getQuestionId());
    }

    public int getItemViewType(int position) {
        return !(getItem(position) instanceof HistorySelectionViewModel.Row.Month) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        File file;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        HistorySelectionViewModel.Row row = (HistorySelectionViewModel.Row) getItem(position);
        if ((holder instanceof MonthHolder) && (row instanceof HistorySelectionViewModel.Row.Month)) {
            ((MonthHolder) holder).getBinding().monthTitle.setText(((HistorySelectionViewModel.Row.Month) row).getTitle());
        }
        if ((holder instanceof QuestionHolder) && (row instanceof HistorySelectionViewModel.Row.Question)) {
            ItemHistorySelectionQuestionBinding binding = ((QuestionHolder) holder).getBinding();
            HistorySelectionViewModel.Row.Question question = (HistorySelectionViewModel.Row.Question) row;
            final SolvedProblem problem = question.getItem().getProblem();
            String imagePath = problem.getImagePath();
            if (imagePath == null) {
                file = null;
            } else {
                if (StringsKt.isBlank(imagePath)) {
                    imagePath = null;
                }
                if (imagePath != null) {
                    file = new File(imagePath);
                    if (!file.exists()) {
                        file = null;
                    }
                } else {
                    file = null;
                }
            }
            binding.selected.setChecked(question.getSelected());
            binding.getRoot().setSelected(question.getSelected());
            LinearLayout root = binding.getRoot();
            String questionText = problem.getQuestionText();
            if (questionText == null) {
                questionText = "";
            }
            root.setContentDescription(questionText);
            ShapeFrameLayout shapeFrameLayout = binding.imageContainer;
            Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "imageContainer");
            shapeFrameLayout.setVisibility(file != null ? 0 : 8);
            ShapeTextView shapeTextView = binding.questionText;
            Intrinsics.checkNotNullExpressionValue(shapeTextView, "questionText");
            shapeTextView.setVisibility(file == null ? 0 : 8);
            ShapeTextView shapeTextView2 = binding.questionText;
            String questionText2 = problem.getQuestionText();
            shapeTextView2.setText(questionText2 != null ? questionText2 : "");
            Glide.with(binding.previewImage).load(file).into(binding.previewImage);
            AppCompatTextView appCompatTextView = binding.followupText;
            ProblemMessage message = question.getItem().getMessage();
            appCompatTextView.setText(message != null ? message.getContent() : null);
            AppCompatTextView appCompatTextView2 = binding.followupText;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "followupText");
            if (file != null) {
                ProblemMessage message2 = question.getItem().getMessage();
                String content = message2 != null ? message2.getContent() : null;
                z = (content == null || StringsKt.isBlank(content)) ? false : true;
            }
            appCompatTextView2.setVisibility(z ? 0 : 8);
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.history.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HistorySelectionAdapter.b(this.a, problem, view);
                }
            });
        }
    }

    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            ItemHistorySelectionMonthBinding itemHistorySelectionMonthBindingInflate = ItemHistorySelectionMonthBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemHistorySelectionMonthBindingInflate, "inflate(...)");
            return new MonthHolder(itemHistorySelectionMonthBindingInflate);
        }
        ItemHistorySelectionQuestionBinding itemHistorySelectionQuestionBindingInflate = ItemHistorySelectionQuestionBinding.inflate(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemHistorySelectionQuestionBindingInflate, "inflate(...)");
        return new QuestionHolder(itemHistorySelectionQuestionBindingInflate);
    }
}
