package com.mathsolvenow.panda.ui.dialog;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.StringUtils;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.ui.dialog.AIModeAdapter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MoreVipSelectDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00103\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/AIModeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/dialog/AIModeAdapter$ViewHolder;", "", "Lcom/mathsolvenow/panda/ui/dialog/AIModeItem;", "modeList", "", "isUserVip", "Lkotlin/Function1;", "", "onItemClick", "<init>", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;)V", "getAllData", "()Ljava/util/List;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/dialog/AIModeAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/dialog/AIModeAdapter$ViewHolder;I)V", "getItemCount", "()I", "isVip", "", MoreVipSelectDialog.ARGUMENT_SELECT_TYPE, "updateUserVipStatus", "(ZLjava/lang/String;)V", "Lcom/hjq/shape/view/ShapeTextView;", "textView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/hjq/shape/view/ShapeTextView;)V", "c", "e", "(I)V", "i", "Ljava/util/List;", "j", "Z", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function1;", "l", "I", "selectedPosition", "m", "selectedBackgroundColor", "n", "normalBackgroundColor", "ViewHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreVipSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreVipSelectDialog.kt\ncom/mathsolvenow/panda/ui/dialog/AIModeAdapter\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,358:1\n470#2:359\n470#2:360\n470#2:361\n470#2:362\n470#2:363\n470#2:364\n470#2:365\n1878#3,3:366\n*S KotlinDebug\n*F\n+ 1 MoreVipSelectDialog.kt\ncom/mathsolvenow/panda/ui/dialog/AIModeAdapter\n*L\n229#1:359\n230#1:360\n309#1:361\n312#1:362\n313#1:363\n325#1:364\n327#1:365\n337#1:366,3\n*E\n"})
public final class AIModeAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<AIModeItem> modeList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isUserVip;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<AIModeItem, Unit> onItemClick;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int selectedPosition;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int selectedBackgroundColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int normalBackgroundColor;

    /* JADX INFO: compiled from: MoreVipSelectDialog.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/AIModeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/hjq/shape/layout/ShapeConstraintLayout;", "c", "Lcom/hjq/shape/layout/ShapeConstraintLayout;", "getClItemRoot", "()Lcom/hjq/shape/layout/ShapeConstraintLayout;", "clItemRoot", "Landroid/widget/ImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/ImageView;", "getIvModeIcon", "()Landroid/widget/ImageView;", "ivModeIcon", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getTvModeTitle", "()Landroid/widget/TextView;", "tvModeTitle", "f", "getTvModeDescription", "tvModeDescription", "Lcom/hjq/shape/view/ShapeTextView;", "g", "Lcom/hjq/shape/view/ShapeTextView;", "getTvProTag", "()Lcom/hjq/shape/view/ShapeTextView;", "tvProTag", "h", "Landroid/view/View;", "getVDivider", "()Landroid/view/View;", "vDivider", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ShapeConstraintLayout clItemRoot;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ImageView ivModeIcon;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final TextView tvModeTitle;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final TextView tvModeDescription;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final ShapeTextView tvProTag;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final View vDivider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            ShapeConstraintLayout shapeConstraintLayoutFindViewById = view.findViewById(R.id.clItemRoot);
            Intrinsics.checkNotNullExpressionValue(shapeConstraintLayoutFindViewById, "findViewById(...)");
            this.clItemRoot = shapeConstraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.ivModeIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivModeIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tvModeTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvModeTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tvModeDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvModeDescription = (TextView) viewFindViewById3;
            ShapeTextView shapeTextViewFindViewById = view.findViewById(R.id.tvProTag);
            Intrinsics.checkNotNullExpressionValue(shapeTextViewFindViewById, "findViewById(...)");
            this.tvProTag = shapeTextViewFindViewById;
            View viewFindViewById4 = view.findViewById(R.id.vDivider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.vDivider = viewFindViewById4;
        }

        @NotNull
        public final ShapeConstraintLayout getClItemRoot() {
            return this.clItemRoot;
        }

        @NotNull
        public final ImageView getIvModeIcon() {
            return this.ivModeIcon;
        }

        @NotNull
        public final TextView getTvModeDescription() {
            return this.tvModeDescription;
        }

        @NotNull
        public final TextView getTvModeTitle() {
            return this.tvModeTitle;
        }

        @NotNull
        public final ShapeTextView getTvProTag() {
            return this.tvProTag;
        }

        @NotNull
        public final View getVDivider() {
            return this.vDivider;
        }
    }

    public /* synthetic */ AIModeAdapter(List list, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z, function1);
    }

    public static final void b(AIModeAdapter aIModeAdapter, AIModeItem aIModeItem, int i, View view) {
        aIModeAdapter.onItemClick.invoke(aIModeItem);
        if (aIModeAdapter.isUserVip) {
            aIModeAdapter.e(i);
        }
    }

    public final void c(ShapeTextView textView) {
        textView.setText(StringUtils.getString(R.string.pro));
        textView.setTextColor(Color.parseColor("#461702"));
        textView.getShapeDrawableBuilder().setSolidColor(Color.parseColor("#FFCE4F")).setRadius(ConvertUtils.dp2px(4.0f)).intoBackground();
    }

    public final void d(ShapeTextView textView) {
        textView.setText(StringUtils.getString(R.string.free_trial));
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.getShapeDrawableBuilder().setSolidGradientColors(Color.parseColor("#FF7700"), Color.parseColor("#FF0D00")).setRadius(ConvertUtils.dp2px(4.0f)).intoBackground();
    }

    public final void e(int position) {
        int i = this.selectedPosition;
        AIModeItem aIModeItem = (AIModeItem) CollectionsKt.getOrNull(getAllData(), this.selectedPosition);
        if (aIModeItem != null) {
            aIModeItem.setSelect(false);
        }
        this.selectedPosition = position;
        AIModeItem aIModeItem2 = (AIModeItem) CollectionsKt.getOrNull(getAllData(), position);
        if (aIModeItem2 != null) {
            aIModeItem2.setSelect(true);
        }
        notifyItemChanged(i);
        notifyItemChanged(this.selectedPosition);
    }

    @NotNull
    public final List<AIModeItem> getAllData() {
        return this.modeList;
    }

    public int getItemCount() {
        return this.modeList.size();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateUserVipStatus(boolean isVip, @NotNull String selectType) {
        Intrinsics.checkNotNullParameter(selectType, MoreVipSelectDialog.ARGUMENT_SELECT_TYPE);
        this.isUserVip = isVip;
        int i = 0;
        for (Object obj : getAllData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AIModeItem aIModeItem = (AIModeItem) obj;
            aIModeItem.setShowProFeature(!isVip && SolveAIModelConfig.INSTANCE.isProModel(aIModeItem.getId()));
            if (Intrinsics.areEqual(selectType, aIModeItem.getId())) {
                this.selectedPosition = i;
                aIModeItem.setSelect(true);
            } else {
                aIModeItem.setSelect(false);
            }
            i = i2;
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIModeAdapter(@NotNull List<AIModeItem> list, boolean z, @NotNull Function1<? super AIModeItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "modeList");
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        this.modeList = list;
        this.isUserVip = z;
        this.onItemClick = function1;
        this.selectedBackgroundColor = Color.parseColor("#1AFFFFFF");
        this.normalBackgroundColor = Color.parseColor("#00000000");
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final AIModeItem aIModeItem = this.modeList.get(position);
        holder.getIvModeIcon().setImageResource(aIModeItem.getIconResId());
        holder.getTvModeTitle().setText(aIModeItem.getTitle());
        holder.getTvModeDescription().setText(aIModeItem.getDescription());
        if (aIModeItem.isShowProFeature()) {
            holder.getTvProTag().setVisibility(0);
            if (Intrinsics.areEqual(AppKt.getQsViewModel().getIsTrialPeriod(), Boolean.TRUE)) {
                d(holder.getTvProTag());
            } else {
                c(holder.getTvProTag());
            }
        } else {
            holder.getTvProTag().setVisibility(8);
        }
        if (aIModeItem.isSelect()) {
            holder.getClItemRoot().getShapeDrawableBuilder().setSolidColor(this.selectedBackgroundColor).intoBackground();
        } else {
            holder.getClItemRoot().getShapeDrawableBuilder().setSolidColor(this.normalBackgroundColor).intoBackground();
        }
        if (position == this.modeList.size() - 1) {
            holder.getVDivider().setVisibility(8);
        } else {
            holder.getVDivider().setVisibility(0);
        }
        holder.getClItemRoot().setOnClickListener(new View.OnClickListener() { // from class: g1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIModeAdapter.b(this.a, aIModeItem, position, view);
            }
        });
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ai_mode, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }
}
