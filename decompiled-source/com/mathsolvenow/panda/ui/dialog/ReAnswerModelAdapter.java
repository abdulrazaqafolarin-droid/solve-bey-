package com.mathsolvenow.panda.ui.dialog;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.StringUtils;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerModelAdapter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ReAnswerDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0014\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter$ViewHolder;", "", "Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelItem;", "modeList", "", "isUserVip", "Lkotlin/Function1;", "", "onItemClick", "<init>", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;)V", "Lcom/hjq/shape/view/ShapeTextView;", "textView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/hjq/shape/view/ShapeTextView;)V", "c", "newModeList", "newIsUserVip", "updateModelList", "(Ljava/util/List;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter$ViewHolder;I)V", "getItemCount", "()I", "i", "Ljava/util/List;", "j", "Z", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function1;", "l", "I", "selectedBackgroundColor", "m", "normalBackgroundColor", "ViewHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReAnswerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReAnswerDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,368:1\n470#2:369\n470#2:370\n*S KotlinDebug\n*F\n+ 1 ReAnswerDialog.kt\ncom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter\n*L\n298#1:369\n299#1:370\n*E\n"})
public final class ReAnswerModelAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<ReAnswerModelItem> modeList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isUserVip;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<ReAnswerModelItem, Unit> onItemClick;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int selectedBackgroundColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int normalBackgroundColor;

    /* JADX INFO: compiled from: ReAnswerDialog.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/ReAnswerModelAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/hjq/shape/layout/ShapeConstraintLayout;", "c", "Lcom/hjq/shape/layout/ShapeConstraintLayout;", "getClItemRoot", "()Lcom/hjq/shape/layout/ShapeConstraintLayout;", "clItemRoot", "Landroid/widget/ImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/ImageView;", "getIvModelIcon", "()Landroid/widget/ImageView;", "ivModelIcon", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getTvModelTitle", "()Landroid/widget/TextView;", "tvModelTitle", "f", "getTvModelDescription", "tvModelDescription", "Lcom/hjq/shape/view/ShapeTextView;", "g", "Lcom/hjq/shape/view/ShapeTextView;", "getTvProTag", "()Lcom/hjq/shape/view/ShapeTextView;", "tvProTag", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ShapeConstraintLayout clItemRoot;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ImageView ivModelIcon;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final TextView tvModelTitle;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final TextView tvModelDescription;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final ShapeTextView tvProTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            ShapeConstraintLayout shapeConstraintLayoutFindViewById = view.findViewById(R.id.clItemRoot);
            Intrinsics.checkNotNullExpressionValue(shapeConstraintLayoutFindViewById, "findViewById(...)");
            this.clItemRoot = shapeConstraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.ivModelIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivModelIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tvModelTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvModelTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tvModelDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvModelDescription = (TextView) viewFindViewById3;
            ShapeTextView shapeTextViewFindViewById = view.findViewById(R.id.tvProTag);
            Intrinsics.checkNotNullExpressionValue(shapeTextViewFindViewById, "findViewById(...)");
            this.tvProTag = shapeTextViewFindViewById;
        }

        @NotNull
        public final ShapeConstraintLayout getClItemRoot() {
            return this.clItemRoot;
        }

        @NotNull
        public final ImageView getIvModelIcon() {
            return this.ivModelIcon;
        }

        @NotNull
        public final TextView getTvModelDescription() {
            return this.tvModelDescription;
        }

        @NotNull
        public final TextView getTvModelTitle() {
            return this.tvModelTitle;
        }

        @NotNull
        public final ShapeTextView getTvProTag() {
            return this.tvProTag;
        }
    }

    public /* synthetic */ ReAnswerModelAdapter(List list, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z, function1);
    }

    public static final void b(ReAnswerModelAdapter reAnswerModelAdapter, ReAnswerModelItem reAnswerModelItem, View view) {
        reAnswerModelAdapter.onItemClick.invoke(reAnswerModelItem);
    }

    private final void c(ShapeTextView textView) {
        textView.setText(StringUtils.getString(R.string.pro));
    }

    private final void d(ShapeTextView textView) {
        textView.setText(StringUtils.getString(R.string.free_trial));
    }

    public int getItemCount() {
        return this.modeList.size();
    }

    public final void updateModelList(@NotNull List<ReAnswerModelItem> newModeList, boolean newIsUserVip) {
        Intrinsics.checkNotNullParameter(newModeList, "newModeList");
        this.modeList = newModeList;
        this.isUserVip = newIsUserVip;
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReAnswerModelAdapter(@NotNull List<ReAnswerModelItem> list, boolean z, @NotNull Function1<? super ReAnswerModelItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "modeList");
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        this.modeList = list;
        this.isUserVip = z;
        this.onItemClick = function1;
        this.selectedBackgroundColor = Color.parseColor("#1AFFFFFF");
        this.normalBackgroundColor = Color.parseColor("#00000000");
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ReAnswerModelItem reAnswerModelItem = this.modeList.get(position);
        holder.getIvModelIcon().setImageResource(reAnswerModelItem.getIconResId());
        holder.getTvModelTitle().setText(reAnswerModelItem.getTitle());
        holder.getTvModelDescription().setText(reAnswerModelItem.getDescription());
        if (Intrinsics.areEqual(reAnswerModelItem.getId(), MoreAIType.GPT.getValue())) {
            Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
            if (mCurrentActivity != null) {
                holder.getIvModelIcon().setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(mCurrentActivity, 2131099828)));
            }
        } else {
            holder.getIvModelIcon().setImageTintList(null);
        }
        if (reAnswerModelItem.isShowProFeature()) {
            holder.getTvProTag().setVisibility(0);
            if (Intrinsics.areEqual(AppKt.getQsViewModel().getIsTrialPeriod(), Boolean.TRUE)) {
                d(holder.getTvProTag());
            } else {
                c(holder.getTvProTag());
            }
        } else {
            holder.getTvProTag().setVisibility(8);
        }
        holder.getClItemRoot().getShapeDrawableBuilder().setSolidColor(this.normalBackgroundColor).intoBackground();
        holder.getClItemRoot().setOnClickListener(new View.OnClickListener() { // from class: g1.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReAnswerModelAdapter.b(this.a, reAnswerModelItem, view);
            }
        });
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_re_answer_model, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }
}
