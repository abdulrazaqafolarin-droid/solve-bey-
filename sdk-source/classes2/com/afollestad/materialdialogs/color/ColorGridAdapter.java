package com.afollestad.materialdialogs.color;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.color.utils.ViewExtKt;
import com.afollestad.materialdialogs.color.view.ColorCircleView;
import com.afollestad.materialdialogs.list.DialogListExtKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ColorGridAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b#\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012<\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rj\u0002`\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00112\b\b\u0001\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010/R\u0016\u00109\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00108RJ\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\rj\u0002`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00108¨\u0006\u0010"}, d2 = {"Lcom/afollestad/materialdialogs/color/ColorGridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/afollestad/materialdialogs/color/ColorGridViewHolder;", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "", "colors", "", "subColors", "", "initialSelection", "", "waitForPositiveButton", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", TtmlNode.ATTR_TTS_COLOR, "", "Lcom/afollestad/materialdialogs/color/ColorCallback;", "callback", "enableARGBButton", "<init>", "(Lcom/afollestad/materialdialogs/MaterialDialog;[I[[ILjava/lang/Integer;ZLkotlin/jvm/functions/Function2;Z)V", "index", "itemSelected$color", "(I)V", "itemSelected", "selectedColor", "()Ljava/lang/Integer;", "updateSelection$color", "updateSelection", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/afollestad/materialdialogs/color/ColorGridViewHolder;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Lcom/afollestad/materialdialogs/color/ColorGridViewHolder;I)V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "()V", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "I", "upIcon", "j", "customIcon", "k", "selectedTopIndex", CmcdData.Factory.STREAM_TYPE_LIVE, "selectedSubIndex", "m", "Z", "inSub", "n", "Lcom/afollestad/materialdialogs/MaterialDialog;", "o", "[I", TtmlNode.TAG_P, "[[I", "q", "Ljava/lang/Integer;", "r", CmcdData.Factory.STREAMING_FORMAT_SS, "Lkotlin/jvm/functions/Function2;", "t"}, k = 1, mv = {1, 4, 0})
public final class ColorGridAdapter extends RecyclerView.Adapter<ColorGridViewHolder> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int upIcon;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final int customIcon;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int selectedTopIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int selectedSubIndex;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean inSub;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MaterialDialog dialog;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int[] colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int[][] subColors;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Integer initialSelection;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final boolean waitForPositiveButton;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Function2<MaterialDialog, Integer, Unit> callback;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final boolean enableARGBButton;

    /* JADX WARN: Multi-variable type inference failed */
    public ColorGridAdapter(@NotNull MaterialDialog materialDialog, @NotNull int[] iArr, @Nullable int[][] iArr2, @ColorInt @Nullable Integer num, boolean z, @Nullable Function2<? super MaterialDialog, ? super Integer, Unit> function2, boolean z2) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "dialog");
        Intrinsics.checkParameterIsNotNull(iArr, "colors");
        this.dialog = materialDialog;
        this.colors = iArr;
        this.subColors = iArr2;
        this.initialSelection = num;
        this.waitForPositiveButton = z;
        this.callback = function2;
        this.enableARGBButton = z2;
        MDUtil mDUtil = MDUtil.INSTANCE;
        Context windowContext = materialDialog.getWindowContext();
        Integer numValueOf = Integer.valueOf(android.R.attr.textColorPrimary);
        this.upIcon = MDUtil.isColorDark$default(mDUtil, MDUtil.resolveColor$default(mDUtil, windowContext, null, numValueOf, null, 10, null), 0.0d, 1, null) ? R.drawable.icon_back_black : R.drawable.icon_back_white;
        this.customIcon = MDUtil.isColorDark$default(mDUtil, MDUtil.resolveColor$default(mDUtil, materialDialog.getWindowContext(), null, numValueOf, null, 10, null), 0.0d, 1, null) ? R.drawable.icon_custom_black : R.drawable.icon_custom_white;
        this.selectedTopIndex = -1;
        this.selectedSubIndex = -1;
        if (num != null) {
            updateSelection$color(num.intValue());
        }
    }

    public final void a() {
        Function2<MaterialDialog, Integer, Unit> function2;
        Integer numSelectedColor = selectedColor();
        int iIntValue = numSelectedColor != null ? numSelectedColor.intValue() : 0;
        if ((!this.waitForPositiveButton || !DialogActionExtKt.hasActionButtons(this.dialog)) && (function2 = this.callback) != null) {
        }
        DialogColorChooserExtKt.updateActionButtonsColor(this.dialog, iIntValue);
        DialogColorChooserExtKt.setArgbColor(this.dialog, iIntValue);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.inSub) {
            return this.colors.length + (this.enableARGBButton ? 1 : 0);
        }
        int[][] iArr = this.subColors;
        if (iArr == null) {
            Intrinsics.throwNpe();
        }
        return iArr[this.selectedTopIndex].length + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        boolean z = this.inSub;
        if (z && position == 0) {
            return 1;
        }
        return (this.enableARGBButton && !z && position == getItemCount() - 1) ? 1 : 0;
    }

    public final void itemSelected$color(int index) {
        boolean z = this.inSub;
        int i2 = 0;
        if (z && index == 0) {
            this.inSub = false;
            notifyDataSetChanged();
            return;
        }
        if (this.enableARGBButton && !z && index == getItemCount() - 1) {
            DialogColorChooserExtKt.setPage(this.dialog, 1);
            return;
        }
        DialogActionExtKt.setActionButtonEnabled(this.dialog, WhichButton.POSITIVE, true);
        if (this.inSub) {
            int i3 = this.selectedSubIndex;
            this.selectedSubIndex = index;
            notifyItemChanged(i3);
            notifyItemChanged(this.selectedSubIndex);
            a();
            return;
        }
        if (index != this.selectedTopIndex) {
            this.selectedSubIndex = -1;
        }
        this.selectedTopIndex = index;
        int[][] iArr = this.subColors;
        if (iArr != null) {
            this.inSub = true;
            int[] iArr2 = iArr[index];
            int length = iArr2.length;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (iArr2[i2] == this.colors[this.selectedTopIndex]) {
                    break;
                } else {
                    i2++;
                }
            }
            this.selectedSubIndex = i2;
            if (i2 > -1) {
                this.selectedSubIndex = i2 + 1;
            }
        }
        a();
        notifyDataSetChanged();
    }

    @Nullable
    public final Integer selectedColor() {
        int[][] iArr;
        int i2 = this.selectedTopIndex;
        if (i2 <= -1) {
            return null;
        }
        int i3 = this.selectedSubIndex;
        return (i3 <= -1 || (iArr = this.subColors) == null) ? Integer.valueOf(this.colors[i2]) : Integer.valueOf(iArr[i2][i3 - 1]);
    }

    public final void updateSelection$color(@ColorInt int color) {
        int[] iArr = this.colors;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            } else if (iArr[i2] == color) {
                break;
            } else {
                i2++;
            }
        }
        this.selectedTopIndex = i2;
        int[][] iArr2 = this.subColors;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            for (int i3 = 0; i3 < length2; i3++) {
                int[] iArr3 = this.subColors[i3];
                int length3 = iArr3.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length3) {
                        i4 = -1;
                        break;
                    } else if (iArr3[i4] == color) {
                        break;
                    } else {
                        i4++;
                    }
                }
                this.selectedSubIndex = i4;
                boolean z = i4 != -1;
                this.inSub = z;
                if (z) {
                    this.selectedSubIndex = i4 + 1;
                    this.selectedTopIndex = i3;
                    break;
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ColorGridViewHolder holder, int position) {
        int i2;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        boolean z = this.inSub;
        if (z && position == 0) {
            holder.getIconView().setImageResource(this.upIcon);
            return;
        }
        boolean z2 = true;
        if (this.enableARGBButton && !z && position == getItemCount() - 1) {
            holder.getIconView().setImageResource(this.customIcon);
            return;
        }
        if (this.inSub) {
            int[][] iArr = this.subColors;
            if (iArr == null) {
                Intrinsics.throwNpe();
            }
            i2 = iArr[this.selectedTopIndex][position - 1];
        } else {
            i2 = this.colors[position];
        }
        int i3 = i2;
        ColorCircleView colorCircle = holder.getColorCircle();
        if (colorCircle != null) {
            colorCircle.setColor(i3);
        }
        ColorCircleView colorCircle2 = holder.getColorCircle();
        if (colorCircle2 != null) {
            MDUtil mDUtil = MDUtil.INSTANCE;
            View view = holder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            Context context = view.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "holder.itemView.context");
            colorCircle2.setBorder(MDUtil.resolveColor$default(mDUtil, context, null, Integer.valueOf(android.R.attr.textColorPrimary), null, 10, null));
        }
        holder.getIconView().setImageResource(MDUtil.isColorDark$default(MDUtil.INSTANCE, i3, 0.0d, 1, null) ? R.drawable.icon_checkmark_white : R.drawable.icon_checkmark_black);
        ImageView iconView = holder.getIconView();
        if (!this.inSub ? position != this.selectedTopIndex : position != this.selectedSubIndex) {
            z2 = false;
        }
        ViewExtKt.setVisibleOrGone(iconView, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ColorGridViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(viewType == 1 ? R.layout.md_color_grid_item_go_up : R.layout.md_color_grid_item, parent, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "view");
        viewInflate.setBackground(DialogListExtKt.getItemSelector(this.dialog));
        return new ColorGridViewHolder(viewInflate, this);
    }
}
