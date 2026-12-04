package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.flexbox.FlexboxLayout;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class AiModeContrastBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatTextView benefitsHeader;

    @NonNull
    public final AutofitTextView freeHeader;

    @NonNull
    public final AppCompatImageView ivPremiumHeader;

    @NonNull
    public final AppCompatTextView ivSpecializedAI;

    @NonNull
    public final View lineFreeHeader;

    @NonNull
    public final FrameLayout premiumHeader;

    @NonNull
    public final ShapeConstraintLayout row1;

    @NonNull
    public final AppCompatTextView row1Benefit;

    @NonNull
    public final FrameLayout row1Free;

    @NonNull
    public final FrameLayout row1Premium;

    @NonNull
    public final FlexboxLayout row1SubItems;

    @NonNull
    public final ShapeConstraintLayout row2;

    @NonNull
    public final AppCompatTextView row2Benefit;

    @NonNull
    public final FrameLayout row2Free;

    @NonNull
    public final FrameLayout row2Premium;

    @NonNull
    public final ShapeConstraintLayout row3;

    @NonNull
    public final LinearLayout row3Benefit;

    @NonNull
    public final FrameLayout row3Free;

    @NonNull
    public final FrameLayout row3Premium;

    @NonNull
    public final ShapeConstraintLayout row4;

    @NonNull
    public final TextView row4Benefit;

    @NonNull
    public final FrameLayout row4Free;

    @NonNull
    public final FrameLayout row4Premium;

    public AiModeContrastBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AutofitTextView autofitTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull View view, @NonNull FrameLayout frameLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull AppCompatTextView appCompatTextView3, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull FlexboxLayout flexboxLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout3, @NonNull AppCompatTextView appCompatTextView4, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5, @NonNull ShapeConstraintLayout shapeConstraintLayout4, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout6, @NonNull FrameLayout frameLayout7, @NonNull ShapeConstraintLayout shapeConstraintLayout5, @NonNull TextView textView, @NonNull FrameLayout frameLayout8, @NonNull FrameLayout frameLayout9) {
        this.a = shapeConstraintLayout;
        this.benefitsHeader = appCompatTextView;
        this.freeHeader = autofitTextView;
        this.ivPremiumHeader = appCompatImageView;
        this.ivSpecializedAI = appCompatTextView2;
        this.lineFreeHeader = view;
        this.premiumHeader = frameLayout;
        this.row1 = shapeConstraintLayout2;
        this.row1Benefit = appCompatTextView3;
        this.row1Free = frameLayout2;
        this.row1Premium = frameLayout3;
        this.row1SubItems = flexboxLayout;
        this.row2 = shapeConstraintLayout3;
        this.row2Benefit = appCompatTextView4;
        this.row2Free = frameLayout4;
        this.row2Premium = frameLayout5;
        this.row3 = shapeConstraintLayout4;
        this.row3Benefit = linearLayout;
        this.row3Free = frameLayout6;
        this.row3Premium = frameLayout7;
        this.row4 = shapeConstraintLayout5;
        this.row4Benefit = textView;
        this.row4Free = frameLayout8;
        this.row4Premium = frameLayout9;
    }

    @NonNull
    public static AiModeContrastBinding bind(@NonNull View view) {
        int i = R.id.benefitsHeader;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.benefitsHeader);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.freeHeader;
            AutofitTextView autofitTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.freeHeader);
            if (autofitTextViewFindChildViewById != null) {
                i = R.id.ivPremiumHeader;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivPremiumHeader);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.ivSpecializedAI;
                    AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivSpecializedAI);
                    if (appCompatTextViewFindChildViewById2 != null) {
                        i = R.id.lineFreeHeader;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.lineFreeHeader);
                        if (viewFindChildViewById != null) {
                            i = R.id.premiumHeader;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.premiumHeader);
                            if (frameLayout != null) {
                                i = R.id.row1;
                                ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.row1);
                                if (shapeConstraintLayoutFindChildViewById != null) {
                                    i = R.id.row1Benefit;
                                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.row1Benefit);
                                    if (appCompatTextViewFindChildViewById3 != null) {
                                        i = R.id.row1Free;
                                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row1Free);
                                        if (frameLayout2 != null) {
                                            i = R.id.row1Premium;
                                            FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row1Premium);
                                            if (frameLayout3 != null) {
                                                i = R.id.row1SubItems;
                                                FlexboxLayout flexboxLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.row1SubItems);
                                                if (flexboxLayoutFindChildViewById != null) {
                                                    i = R.id.row2;
                                                    ShapeConstraintLayout shapeConstraintLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.row2);
                                                    if (shapeConstraintLayoutFindChildViewById2 != null) {
                                                        i = R.id.row2Benefit;
                                                        AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.row2Benefit);
                                                        if (appCompatTextViewFindChildViewById4 != null) {
                                                            i = R.id.row2Free;
                                                            FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row2Free);
                                                            if (frameLayout4 != null) {
                                                                i = R.id.row2Premium;
                                                                FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row2Premium);
                                                                if (frameLayout5 != null) {
                                                                    i = R.id.row3;
                                                                    ShapeConstraintLayout shapeConstraintLayoutFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.row3);
                                                                    if (shapeConstraintLayoutFindChildViewById3 != null) {
                                                                        i = R.id.row3Benefit;
                                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.row3Benefit);
                                                                        if (linearLayout != null) {
                                                                            i = R.id.row3Free;
                                                                            FrameLayout frameLayout6 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row3Free);
                                                                            if (frameLayout6 != null) {
                                                                                i = R.id.row3Premium;
                                                                                FrameLayout frameLayout7 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row3Premium);
                                                                                if (frameLayout7 != null) {
                                                                                    i = R.id.row4;
                                                                                    ShapeConstraintLayout shapeConstraintLayoutFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.row4);
                                                                                    if (shapeConstraintLayoutFindChildViewById4 != null) {
                                                                                        i = R.id.row4Benefit;
                                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.row4Benefit);
                                                                                        if (textView != null) {
                                                                                            i = R.id.row4Free;
                                                                                            FrameLayout frameLayout8 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row4Free);
                                                                                            if (frameLayout8 != null) {
                                                                                                i = R.id.row4Premium;
                                                                                                FrameLayout frameLayout9 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.row4Premium);
                                                                                                if (frameLayout9 != null) {
                                                                                                    return new AiModeContrastBinding((ShapeConstraintLayout) view, appCompatTextViewFindChildViewById, autofitTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2, viewFindChildViewById, frameLayout, shapeConstraintLayoutFindChildViewById, appCompatTextViewFindChildViewById3, frameLayout2, frameLayout3, flexboxLayoutFindChildViewById, shapeConstraintLayoutFindChildViewById2, appCompatTextViewFindChildViewById4, frameLayout4, frameLayout5, shapeConstraintLayoutFindChildViewById3, linearLayout, frameLayout6, frameLayout7, shapeConstraintLayoutFindChildViewById4, textView, frameLayout8, frameLayout9);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static AiModeContrastBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AiModeContrastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ai_mode_contrast, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeConstraintLayout getRoot() {
        return this.a;
    }
}
