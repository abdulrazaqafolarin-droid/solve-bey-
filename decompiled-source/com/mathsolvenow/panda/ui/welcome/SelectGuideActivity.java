package com.mathsolvenow.panda.ui.welcome;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.StringUtils;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.libbase.activity.BaseVmActivity;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.ActivitySelectGuideBinding;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SelectGuideActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002$%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0005R\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/welcome/SelectGuideViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivitySelectGuideBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "v", "type", "z", "(I)V", "Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeItem;", "item", "y", "(Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeItem;)V", "u", "isUs", "isGradeAllowed", "w", "(ZZ)V", "x", "", "a", "Ljava/lang/String;", "TAG", "GradeItem", "GradeAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectGuideActivity extends BaseActivity<SelectGuideViewModel, ActivitySelectGuideBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SelectGuideActivity";

    /* JADX INFO: compiled from: SelectGuideActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB/\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\b2\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeAdapter$ViewHolder;", "", "Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeItem;", "items", "Lkotlin/Function2;", "", "", "onClick", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeAdapter$ViewHolder;I)V", "getItemCount", "()I", "i", "Ljava/util/List;", "j", "Lkotlin/jvm/functions/Function2;", CampaignEx.JSON_KEY_AD_K, "I", "selectedPosition", "ViewHolder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GradeAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<GradeItem> items;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Function2<GradeItem, Integer, Unit> onClick;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public int selectedPosition;

        /* JADX INFO: compiled from: SelectGuideActivity.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", RewardPlus.ICON, "Landroid/widget/TextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", RewardPlus.NAME, "Lcom/hjq/shape/layout/ShapeConstraintLayout;", "e", "Lcom/hjq/shape/layout/ShapeConstraintLayout;", "getLayout", "()Lcom/hjq/shape/layout/ShapeConstraintLayout;", TtmlNode.TAG_LAYOUT, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public final class ViewHolder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final ImageView icon;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final TextView name;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final ShapeConstraintLayout layout;
            public final /* synthetic */ GradeAdapter f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(@NotNull GradeAdapter gradeAdapter, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                this.f = gradeAdapter;
                View viewFindViewById = view.findViewById(R.id.ivGradeIcon);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.icon = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R.id.tvGradeName);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.name = (TextView) viewFindViewById2;
                ShapeConstraintLayout shapeConstraintLayoutFindViewById = view.findViewById(R.id.layoutGradeItem);
                Intrinsics.checkNotNullExpressionValue(shapeConstraintLayoutFindViewById, "findViewById(...)");
                this.layout = shapeConstraintLayoutFindViewById;
            }

            @NotNull
            public final ImageView getIcon() {
                return this.icon;
            }

            @NotNull
            public final ShapeConstraintLayout getLayout() {
                return this.layout;
            }

            @NotNull
            public final TextView getName() {
                return this.name;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public GradeAdapter(@NotNull List<GradeItem> list, @NotNull Function2<? super GradeItem, ? super Integer, Unit> function2) {
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(function2, "onClick");
            this.items = list;
            this.onClick = function2;
            this.selectedPosition = -1;
        }

        public static final Unit c(final GradeAdapter gradeAdapter, ViewHolder viewHolder, final GradeItem gradeItem, View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            int i = gradeAdapter.selectedPosition;
            gradeAdapter.selectedPosition = viewHolder.getBindingAdapterPosition();
            gradeAdapter.notifyItemChanged(i);
            gradeAdapter.notifyItemChanged(gradeAdapter.selectedPosition);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.welcome.k
                @Override // java.lang.Runnable
                public final void run() {
                    SelectGuideActivity.GradeAdapter.d(this.a, gradeItem);
                }
            }, 1000L);
            return Unit.INSTANCE;
        }

        public static final void d(GradeAdapter gradeAdapter, GradeItem gradeItem) {
            gradeAdapter.onClick.invoke(gradeItem, Integer.valueOf(gradeAdapter.selectedPosition));
        }

        public int getItemCount() {
            return this.items.size();
        }

        public void onBindViewHolder(@NotNull final ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final GradeItem gradeItem = this.items.get(position);
            holder.getIcon().setImageResource(gradeItem.getIcon());
            holder.getName().setText(gradeItem.getName());
            if (position == this.selectedPosition) {
                holder.getLayout().getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(((RecyclerView.ViewHolder) holder).itemView.getContext(), R.color.c_007aff)).intoBackground();
                holder.getName().setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) holder).itemView.getContext(), 2131100715));
            } else {
                holder.getLayout().getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(((RecyclerView.ViewHolder) holder).itemView.getContext(), 2131100715)).intoBackground();
                holder.getName().setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) holder).itemView.getContext(), R.color.c_111111));
            }
            View view = ((RecyclerView.ViewHolder) holder).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewExtKt.clickNoRepeat(view, 1000L, new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.j
                public final Object invoke(Object obj) {
                    return SelectGuideActivity.GradeAdapter.c(this.a, holder, gradeItem, (View) obj);
                }
            });
        }

        @NotNull
        public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_grade, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ViewHolder(this, viewInflate);
        }
    }

    /* JADX INFO: compiled from: SelectGuideActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeItem;", "", "", RewardPlus.ICON, "", RewardPlus.NAME, "type", "<init>", "(ILjava/lang/String;I)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;I)Lcom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$GradeItem;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getIcon", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getName", "c", "getType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GradeItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int icon;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int type;

        public GradeItem(int i, @NotNull String str, int i2) {
            Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
            this.icon = i;
            this.name = str;
            this.type = i2;
        }

        public static /* synthetic */ GradeItem copy$default(GradeItem gradeItem, int i, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = gradeItem.icon;
            }
            if ((i3 & 2) != 0) {
                str = gradeItem.name;
            }
            if ((i3 & 4) != 0) {
                i2 = gradeItem.type;
            }
            return gradeItem.copy(i, str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getType() {
            return this.type;
        }

        @NotNull
        public final GradeItem copy(int icon, @NotNull String name, int type) {
            Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
            return new GradeItem(icon, name, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GradeItem)) {
                return false;
            }
            GradeItem gradeItem = (GradeItem) other;
            return this.icon == gradeItem.icon && Intrinsics.areEqual(this.name, gradeItem.name) && this.type == gradeItem.type;
        }

        public final int getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.icon) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.type);
        }

        @NotNull
        public String toString() {
            return "GradeItem(icon=" + this.icon + ", name=" + this.name + ", type=" + this.type + ")";
        }
    }

    public static final void s(SelectGuideActivity selectGuideActivity, View view) {
        selectGuideActivity.v();
    }

    public static final Unit t(SelectGuideActivity selectGuideActivity, GradeItem gradeItem, int i) {
        Intrinsics.checkNotNullParameter(gradeItem, "item");
        selectGuideActivity.y(gradeItem);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, true);
        TextView textView = ((ActivitySelectGuideBinding) getMDatabind()).tvTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
        textView.setText(1 == UserIdentityType.STUDENT.getValue() ? StringUtils.getString(R.string.what_grade_are_you_in) : StringUtils.getString(R.string.what_grade_is_your_child_in));
        ((ActivitySelectGuideBinding) getMDatabind()).tvSkip.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectGuideActivity.s(this.a, view);
            }
        });
        RecyclerView recyclerView = ((ActivitySelectGuideBinding) getMDatabind()).recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        String string = StringUtils.getString(R.string.primary_school);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GradeItem gradeItem = new GradeItem(R.mipmap.ic_guide_primary, string, UserGuideType.PRIMARY.getValue());
        String string2 = StringUtils.getString(R.string.middle_school);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        GradeItem gradeItem2 = new GradeItem(R.mipmap.ic_guide_middle, string2, UserGuideType.MIDDLE.getValue());
        String string3 = StringUtils.getString(R.string.high_school);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        GradeItem gradeItem3 = new GradeItem(R.mipmap.ic_guide_high, string3, UserGuideType.HIGH.getValue());
        String string4 = StringUtils.getString(R.string.university);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        GradeItem gradeItem4 = new GradeItem(R.mipmap.ic_guide_university, string4, UserGuideType.UNIVERSITY.getValue());
        String string5 = StringUtils.getString(R.string.not_in_school);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        GradeAdapter gradeAdapter = new GradeAdapter(CollectionsKt.listOf(new GradeItem[]{gradeItem, gradeItem2, gradeItem3, gradeItem4, new GradeItem(R.mipmap.ic_guide_not_school, string5, UserGuideType.NOT_SCHOOL.getValue())}), new Function2() { // from class: com.mathsolvenow.panda.ui.welcome.i
            public final Object invoke(Object obj, Object obj2) {
                return SelectGuideActivity.t(this.a, (SelectGuideActivity.GradeItem) obj, ((Integer) obj2).intValue());
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(gradeAdapter);
        z(1);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.welcome.SelectGuideActivity.initView.2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                SelectGuideActivity.this.v();
            }
        });
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        v();
        return super.onKeyDown(keyCode, event);
    }

    public final void u(GradeItem item) {
        BaseVmActivity.showLoading$default(this, null, false, 3, null);
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new SelectGuideActivity$setNextVip$1(this, item, null));
    }

    public final void v() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_identity_page_skip);
        u(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(boolean isUs, boolean isGradeAllowed) {
        VipBuyMoreAIActivity.INSTANCE.start((Context) this, "onBoarding", isUs, isGradeAllowed);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x() {
        dismissLoading();
        MainActivity.Companion.start$default(MainActivity.INSTANCE, this, null, 2, null);
        finish();
    }

    public final void y(GradeItem item) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.onboarding_grade_page_next);
        firebaseLogger.logEvent(FirebaseEvent.onboarding_grade_page_select, MapsKt.mapOf(TuplesKt.to("guide", Integer.valueOf(item.getType()))));
        Preferences.INSTANCE.getGlobal().putString("KEY_USER_GRADE", String.valueOf(item.getType()));
        u(item);
    }

    public final void z(int type) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("role", type == UserIdentityType.STUDENT.getValue() ? "students" : "parents");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_grade_page, linkedHashMap);
    }
}
