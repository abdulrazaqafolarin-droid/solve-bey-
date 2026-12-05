package com.chad.library.adapter.base.viewholder;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuickViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ!\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0002*\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0016J!\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0016J!\u0010\u001a\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0016J!\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0016J!\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0016J!\u0010'\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0016J\u001f\u0010*\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010,\u001a\u00020(¢\u0006\u0004\b-\u0010+J\u001f\u0010/\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010.\u001a\u00020(¢\u0006\u0004\b/\u0010+J\u0017\u0010.\u001a\u00020(2\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b.\u00100J\u001f\u00102\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\u0006\u00101\u001a\u00020(¢\u0006\u0004\b2\u0010+J\u0017\u00101\u001a\u00020(2\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b1\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "<init>", "(Landroid/view/View;)V", "", "resId", "Landroid/view/ViewGroup;", "parent", "(ILandroid/view/ViewGroup;)V", "T", "viewId", "getView", "(I)Landroid/view/View;", "getViewOrNull", "findView", "", SDKConstants.PARAM_VALUE, "setText", "(ILjava/lang/CharSequence;)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "strId", "(II)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "color", "setTextColor", "colorRes", "setTextColorRes", "imageResId", "setImageResource", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "(ILandroid/graphics/drawable/Drawable;)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "Landroid/graphics/Bitmap;", "bitmap", "setImageBitmap", "(ILandroid/graphics/Bitmap;)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "setBackgroundColor", "backgroundRes", "setBackgroundResource", "", "isVisible", "setVisible", "(IZ)Lcom/chad/library/adapter/base/viewholder/QuickViewHolder;", "isGone", "setGone", "isEnabled", "setEnabled", "(I)Z", "isSelected", "setSelected", "Landroid/util/SparseArray;", "c", "Landroid/util/SparseArray;", "views", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickViewHolder.kt\ncom/chad/library/adapter/base/viewholder/QuickViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public class QuickViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SparseArray<View> views;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, ViewHierarchyConstants.VIEW_KEY);
        this.views = new SparseArray<>();
    }

    @Nullable
    public final <T extends View> T findView(int i) {
        return (T) ((RecyclerView.ViewHolder) this).itemView.findViewById(i);
    }

    @NotNull
    public final <T extends View> T getView(@IdRes int viewId) {
        T t2 = (T) getViewOrNull(viewId);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException(("No view found with id " + viewId).toString());
    }

    @Nullable
    public final <T extends View> T getViewOrNull(@IdRes int viewId) {
        T t2 = (T) this.views.get(viewId);
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) ((RecyclerView.ViewHolder) this).itemView.findViewById(viewId);
        if (t3 == null) {
            return null;
        }
        this.views.put(viewId, t3);
        return t3;
    }

    public final boolean isEnabled(@IdRes int viewId) {
        return getView(viewId).isEnabled();
    }

    public final boolean isSelected(@IdRes int viewId) {
        return getView(viewId).isSelected();
    }

    @NotNull
    public final QuickViewHolder setBackgroundColor(@IdRes int viewId, @ColorInt int color) {
        getView(viewId).setBackgroundColor(color);
        return this;
    }

    @NotNull
    public final QuickViewHolder setBackgroundResource(@IdRes int viewId, @DrawableRes int backgroundRes) {
        getView(viewId).setBackgroundResource(backgroundRes);
        return this;
    }

    @NotNull
    public final QuickViewHolder setEnabled(@IdRes int viewId, boolean isEnabled) {
        getView(viewId).isSelected();
        getView(viewId).setEnabled(isEnabled);
        return this;
    }

    @NotNull
    public final QuickViewHolder setGone(@IdRes int viewId, boolean isGone) {
        getView(viewId).setVisibility(isGone ? 8 : 0);
        return this;
    }

    @NotNull
    public final QuickViewHolder setImageBitmap(@IdRes int viewId, @Nullable Bitmap bitmap) {
        ((ImageView) getView(viewId)).setImageBitmap(bitmap);
        return this;
    }

    @NotNull
    public final QuickViewHolder setImageDrawable(@IdRes int viewId, @Nullable Drawable drawable) {
        ((ImageView) getView(viewId)).setImageDrawable(drawable);
        return this;
    }

    @NotNull
    public final QuickViewHolder setImageResource(@IdRes int viewId, @DrawableRes int imageResId) {
        ((ImageView) getView(viewId)).setImageResource(imageResId);
        return this;
    }

    @NotNull
    public final QuickViewHolder setSelected(@IdRes int viewId, boolean isSelected) {
        getView(viewId).setSelected(isSelected);
        return this;
    }

    @NotNull
    public final QuickViewHolder setText(@IdRes int viewId, @Nullable CharSequence value) {
        ((TextView) getView(viewId)).setText(value);
        return this;
    }

    @NotNull
    public final QuickViewHolder setTextColor(@IdRes int viewId, @ColorInt int color) {
        ((TextView) getView(viewId)).setTextColor(color);
        return this;
    }

    @NotNull
    public final QuickViewHolder setTextColorRes(@IdRes int viewId, @ColorRes int colorRes) {
        ((TextView) getView(viewId)).setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), colorRes));
        return this;
    }

    @NotNull
    public final QuickViewHolder setVisible(@IdRes int viewId, boolean isVisible) {
        getView(viewId).setVisibility(isVisible ? 0 : 4);
        return this;
    }

    @NotNull
    public final QuickViewHolder setText(@IdRes int viewId, @StringRes int strId) {
        ((TextView) getView(viewId)).setText(strId);
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public QuickViewHolder(@LayoutRes int i, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inflate(resId, parent, false)");
        this(viewInflate);
    }
}
