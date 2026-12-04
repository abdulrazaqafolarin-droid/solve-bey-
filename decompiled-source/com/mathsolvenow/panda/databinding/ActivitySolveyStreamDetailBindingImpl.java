package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.AnswerFeedbackButtonsView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivitySolveyStreamDetailBindingImpl extends ActivitySolveyStreamDetailBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.layoutLanguageSwitch, 1);
        sparseIntArray.put(R.id.viewTop, 2);
        sparseIntArray.put(R.id.btn_back, 3);
        sparseIntArray.put(R.id.solveScrollView, 4);
        sparseIntArray.put(R.id.layoutTop, 5);
        sparseIntArray.put(R.id.layoutTab, 6);
        sparseIntArray.put(R.id.multiModelContainer, 7);
        sparseIntArray.put(R.id.ivMoreAISparkle, 8);
        sparseIntArray.put(R.id.tvCurrentModelName, 9);
        sparseIntArray.put(R.id.multiModelTabLayout, 10);
        sparseIntArray.put(R.id.answersIndicator, 11);
        sparseIntArray.put(R.id.layoutImage, 12);
        sparseIntArray.put(R.id.view_image, 13);
        sparseIntArray.put(R.id.answersPager, 14);
        sparseIntArray.put(R.id.layoutSendAsk, 15);
        sparseIntArray.put(R.id.answerFeedbackButtons, 16);
        sparseIntArray.put(R.id.solvelyInputView, 17);
        sparseIntArray.put(R.id.layoutAnswerOcclusion, 18);
        sparseIntArray.put(R.id.blurOcclusion, 19);
        sparseIntArray.put(R.id.ivVipTop, 20);
        sparseIntArray.put(R.id.tvVip, 21);
        sparseIntArray.put(R.id.btnStartVip, 22);
    }

    public ActivitySolveyStreamDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, b, c));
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

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivitySolveyStreamDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        AnswerFeedbackButtonsView answerFeedbackButtonsView = (AnswerFeedbackButtonsView) objArr[16];
        TabLayout tabLayout = (TabLayout) objArr[11];
        ViewPager2 viewPager2 = (ViewPager2) objArr[14];
        BlurView blurView = (BlurView) objArr[19];
        TextView textView = (TextView) objArr[3];
        ShapeTextView shapeTextView = (ShapeTextView) objArr[22];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArr[8];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArr[20];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[18];
        ShapeFrameLayout shapeFrameLayout = (ShapeFrameLayout) objArr[12];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, answerFeedbackButtonsView, tabLayout, viewPager2, blurView, textView, shapeTextView, appCompatImageView, appCompatImageView2, constraintLayout, shapeFrameLayout, obj != null ? ViewLanguageSwitchButtonBinding.bind((View) obj) : null, (ConstraintLayout) objArr[15], (FrameLayout) objArr[6], (ShapeConstraintLayout) objArr[5], (ShapeConstraintLayout) objArr[7], (TabLayout) objArr[10], (RelativeLayout) objArr[0], (NestedScrollView) objArr[4], (SolvelyInputView) objArr[17], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[21], (RoundCornerImageView) objArr[13], (View) objArr[2]);
        this.a = -1L;
        this.solveRootView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
