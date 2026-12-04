package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.v9.AnnotationEntryView;
import com.mathsolvenow.panda.ui.detail.v9.ThinkingView;
import com.mathsolvenow.panda.ui.view.AnswerFeedbackButtonsView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivitySolveyStreamDetailV9BindingImpl extends ActivitySolveyStreamDetailV9Binding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(24);
        b = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"view_solve_model_selector_entry"}, new int[]{2}, new int[]{R.layout.view_solve_model_selector_entry});
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.layoutLanguageSwitch, 1);
        sparseIntArray.put(R.id.btnBack, 3);
        sparseIntArray.put(R.id.solveRootView, 4);
        sparseIntArray.put(R.id.appBarLayout, 5);
        sparseIntArray.put(R.id.layoutTop, 6);
        sparseIntArray.put(R.id.multiModelContainer, 7);
        sparseIntArray.put(R.id.thinkingView, 8);
        sparseIntArray.put(R.id.layoutImage, 9);
        sparseIntArray.put(R.id.view_image, 10);
        sparseIntArray.put(R.id.vpMultiPhoto, 11);
        sparseIntArray.put(R.id.tvPhotoIndicator, 12);
        sparseIntArray.put(R.id.annotationEntryView, 13);
        sparseIntArray.put(R.id.layoutAnswersPager, 14);
        sparseIntArray.put(R.id.answersPager, 15);
        sparseIntArray.put(R.id.layoutSendAsk, 16);
        sparseIntArray.put(R.id.answerFeedbackButtons, 17);
        sparseIntArray.put(R.id.solvelyInputView, 18);
        sparseIntArray.put(R.id.layoutAnswerOcclusion, 19);
        sparseIntArray.put(R.id.blurOcclusion, 20);
        sparseIntArray.put(R.id.ivVipTop, 21);
        sparseIntArray.put(R.id.tvVip, 22);
        sparseIntArray.put(R.id.btnStartVip, 23);
    }

    public ActivitySolveyStreamDetailV9BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, b, c));
    }

    public final boolean c(ViewSolveModelSelectorEntryBinding viewSolveModelSelectorEntryBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.a |= 1;
        }
        return true;
    }

    public void executeBindings() {
        synchronized (this) {
            this.a = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.navModelSelectorEntry);
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.a != 0) {
                    return true;
                }
                return this.navModelSelectorEntry.hasPendingBindings();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.a = 2L;
        }
        this.navModelSelectorEntry.invalidateAll();
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return c((ViewSolveModelSelectorEntryBinding) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.navModelSelectorEntry.setLifecycleOwner(lifecycleOwner);
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivitySolveyStreamDetailV9BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        AnnotationEntryView annotationEntryView = (AnnotationEntryView) objArr[13];
        AnswerFeedbackButtonsView answerFeedbackButtonsView = (AnswerFeedbackButtonsView) objArr[17];
        ViewPager2 viewPager2 = (ViewPager2) objArr[15];
        AppBarLayout appBarLayout = (AppBarLayout) objArr[5];
        BlurView blurView = (BlurView) objArr[20];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArr[3];
        ShapeTextView shapeTextView = (ShapeTextView) objArr[23];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArr[21];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[19];
        ShapeFrameLayout shapeFrameLayout = (ShapeFrameLayout) objArr[14];
        ShapeFrameLayout shapeFrameLayout2 = (ShapeFrameLayout) objArr[9];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 1, annotationEntryView, answerFeedbackButtonsView, viewPager2, appBarLayout, blurView, appCompatImageView, shapeTextView, appCompatImageView2, constraintLayout, shapeFrameLayout, shapeFrameLayout2, obj != null ? ViewLanguageSwitchButtonBinding.bind((View) obj) : null, (ShapeConstraintLayout) objArr[16], (ConstraintLayout) objArr[0], (ShapeConstraintLayout) objArr[6], (ShapeConstraintLayout) objArr[7], (ViewSolveModelSelectorEntryBinding) objArr[2], (CoordinatorLayout) objArr[4], (SolvelyInputView) objArr[18], (ThinkingView) objArr[8], (ShapeTextView) objArr[12], (AppCompatTextView) objArr[22], (RoundCornerImageView) objArr[10], (ViewPager2) objArr[11]);
        this.a = -1L;
        this.layoutSolveRoot.setTag(null);
        setContainedBinding(this.navModelSelectorEntry);
        setRootTag(view);
        invalidateAll();
    }
}
