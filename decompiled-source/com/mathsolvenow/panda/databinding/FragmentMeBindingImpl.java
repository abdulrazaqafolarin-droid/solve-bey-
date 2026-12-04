package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.flyjingfish.gradienttextviewlib.GradientTextView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.MeMoreItemView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.mathsolvenow.panda.ui.view.VipPurchasedView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class FragmentMeBindingImpl extends FragmentMeBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts c = null;

    @Nullable
    public static final SparseIntArray d;

    @NonNull
    public final ConstraintLayout a;
    public long b;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        d = sparseIntArray;
        sparseIntArray.put(R.id.ivTop, 1);
        sparseIntArray.put(R.id.header_container, 2);
        sparseIntArray.put(R.id.ivAvatar, 3);
        sparseIntArray.put(R.id.btnScan, 4);
        sparseIntArray.put(R.id.btnLogin, 5);
        sparseIntArray.put(R.id.tvUserName, 6);
        sparseIntArray.put(R.id.layoutNotVip, 7);
        sparseIntArray.put(R.id.layoutPlus, 8);
        sparseIntArray.put(R.id.tvVipTitle, 9);
        sparseIntArray.put(R.id.layoutBuy, 10);
        sparseIntArray.put(R.id.tvBuy, 11);
        sparseIntArray.put(R.id.vipPurchasedView, 12);
        sparseIntArray.put(R.id.itemFeedback, 13);
        sparseIntArray.put(R.id.itemLanguage, 14);
        sparseIntArray.put(R.id.itemAppearance, 15);
        sparseIntArray.put(R.id.itemAbout, 16);
        sparseIntArray.put(R.id.itemLogout, 17);
    }

    public FragmentMeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, c, d));
    }

    public void executeBindings() {
        synchronized (this) {
            this.b = 0L;
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.b != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.b = 1L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    public FragmentMeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ShapeTextView) objArr[5], (AppCompatImageButton) objArr[4], (ConstraintLayout) objArr[2], (MeMoreItemView) objArr[16], (MeMoreItemView) objArr[15], (MeMoreItemView) objArr[13], (MeMoreItemView) objArr[14], (MeMoreItemView) objArr[17], (RoundCornerImageView) objArr[3], (View) objArr[1], (ShapeLinearLayout) objArr[10], (ShapeConstraintLayout) objArr[7], (ShapeLinearLayout) objArr[8], (AutofitTextView) objArr[11], (TextView) objArr[6], (GradientTextView) objArr[9], (VipPurchasedView) objArr[12]);
        this.b = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.a = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
