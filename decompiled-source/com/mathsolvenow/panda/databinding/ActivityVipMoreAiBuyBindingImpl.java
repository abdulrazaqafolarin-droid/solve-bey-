package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.AIModeContrastView;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.view.VipAIContrastView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityVipMoreAiBuyBindingImpl extends ActivityVipMoreAiBuyBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.viewTop, 1);
        sparseIntArray.put(R.id.titleView, 2);
        sparseIntArray.put(2131363233, 3);
        sparseIntArray.put(R.id.topInfoArea, 4);
        sparseIntArray.put(R.id.ivTopIconRight, 5);
        sparseIntArray.put(R.id.ivTopIconCenter, 6);
        sparseIntArray.put(R.id.ivTopIcon, 7);
        sparseIntArray.put(2131363600, 8);
        sparseIntArray.put(R.id.tvSubTitle, 9);
        sparseIntArray.put(R.id.priceContrastView, 10);
        sparseIntArray.put(R.id.layoutPlanModule, 11);
        sparseIntArray.put(R.id.plan12Months, 12);
        sparseIntArray.put(R.id.layoutPlan12OfferCard, 13);
        sparseIntArray.put(R.id.tvPlan12Unit, 14);
        sparseIntArray.put(R.id.tvPlan12TimeUnit, 15);
        sparseIntArray.put(R.id.tvPlan12Price, 16);
        sparseIntArray.put(R.id.tvPlan12MothPrice, 17);
        sparseIntArray.put(R.id.tv12MothFree, 18);
        sparseIntArray.put(R.id.plan6Month, 19);
        sparseIntArray.put(R.id.tvPlan3Unit, 20);
        sparseIntArray.put(R.id.tvPlan3TimeUnit, 21);
        sparseIntArray.put(R.id.tvPlan3Price, 22);
        sparseIntArray.put(R.id.tvPlan3MothPrice, 23);
        sparseIntArray.put(R.id.tv3MothFree, 24);
        sparseIntArray.put(R.id.plan1Month, 25);
        sparseIntArray.put(R.id.layoutPlan1OfferCard, 26);
        sparseIntArray.put(R.id.tvPlan1Unit, 27);
        sparseIntArray.put(R.id.tvPlan1TimeUnit, 28);
        sparseIntArray.put(R.id.tvPlan1Price, 29);
        sparseIntArray.put(R.id.tvPlan1MothPrice, 30);
        sparseIntArray.put(R.id.tv1MothFree, 31);
        sparseIntArray.put(R.id.viewFAQ, 32);
        sparseIntArray.put(R.id.tvCancelTips, 33);
        sparseIntArray.put(R.id.placeholderView, 34);
        sparseIntArray.put(R.id.bottomButtonArea, 35);
        sparseIntArray.put(R.id.btnStartTrial, 36);
        sparseIntArray.put(R.id.tvVipDescription, 37);
    }

    public ActivityVipMoreAiBuyBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 38, b, c));
    }

    public void executeBindings() {
        synchronized (this) {
            this.a = 0L;
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.a != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.a = 1L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    public ActivityVipMoreAiBuyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[35], (ShapeTextView) objArr[36], (Group) objArr[7], (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[5], (ShapeLinearLayout) objArr[13], (ShapeLinearLayout) objArr[26], (LinearLayout) objArr[11], (ConstraintLayout) objArr[0], (View) objArr[34], (ShapeLinearLayout) objArr[12], (ShapeLinearLayout) objArr[25], (ShapeLinearLayout) objArr[19], (VipAIContrastView) objArr[10], (NestedScrollView) objArr[3], (TitleView) objArr[2], (ConstraintLayout) objArr[4], (AutofitTextView) objArr[18], (AutofitTextView) objArr[31], (AutofitTextView) objArr[24], (AppCompatTextView) objArr[33], (AutofitTextView) objArr[17], (AutofitTextView) objArr[16], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[14], (AutofitTextView) objArr[30], (AutofitTextView) objArr[29], (AppCompatTextView) objArr[28], (AppCompatTextView) objArr[27], (AutofitTextView) objArr[23], (AutofitTextView) objArr[22], (AppCompatTextView) objArr[21], (AppCompatTextView) objArr[20], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[37], (AIModeContrastView) objArr[32], (View) objArr[1]);
        this.a = -1L;
        this.layoutVipRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
