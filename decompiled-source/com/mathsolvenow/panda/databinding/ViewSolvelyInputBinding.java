package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.WaveformView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewSolvelyInputBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatEditText editText;

    @NonNull
    public final TextView holdToSpeakLabel;

    @NonNull
    public final FrameLayout inputBarLayout;

    @NonNull
    public final ShapeFrameLayout inputContainer;

    @NonNull
    public final AppCompatImageView keyboardButton;

    @NonNull
    public final LinearLayout layoutSolveRoot;

    @NonNull
    public final LottieAnimationView lottieView;

    @NonNull
    public final FrameLayout rightButtonContainer;

    @NonNull
    public final AppCompatImageView sendButton;

    @NonNull
    public final AppCompatImageView stopButton;

    @NonNull
    public final AppCompatImageView voiceButton;

    @NonNull
    public final LinearLayout voiceButtonLayout;

    @NonNull
    public final AppCompatImageView voiceClearButton;

    @NonNull
    public final FrameLayout voicePanelLayout;

    @NonNull
    public final AppCompatImageView voiceRecordButton;

    @NonNull
    public final AppCompatImageView voiceSendButton;

    @NonNull
    public final WaveformView waveformView;

    public ViewSolvelyInputBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatEditText appCompatEditText, @NonNull TextView textView, @NonNull FrameLayout frameLayout, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout2, @NonNull LottieAnimationView lottieAnimationView, @NonNull FrameLayout frameLayout2, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3, @NonNull AppCompatImageView appCompatImageView4, @NonNull LinearLayout linearLayout3, @NonNull AppCompatImageView appCompatImageView5, @NonNull FrameLayout frameLayout3, @NonNull AppCompatImageView appCompatImageView6, @NonNull AppCompatImageView appCompatImageView7, @NonNull WaveformView waveformView) {
        this.a = linearLayout;
        this.editText = appCompatEditText;
        this.holdToSpeakLabel = textView;
        this.inputBarLayout = frameLayout;
        this.inputContainer = shapeFrameLayout;
        this.keyboardButton = appCompatImageView;
        this.layoutSolveRoot = linearLayout2;
        this.lottieView = lottieAnimationView;
        this.rightButtonContainer = frameLayout2;
        this.sendButton = appCompatImageView2;
        this.stopButton = appCompatImageView3;
        this.voiceButton = appCompatImageView4;
        this.voiceButtonLayout = linearLayout3;
        this.voiceClearButton = appCompatImageView5;
        this.voicePanelLayout = frameLayout3;
        this.voiceRecordButton = appCompatImageView6;
        this.voiceSendButton = appCompatImageView7;
        this.waveformView = waveformView;
    }

    @NonNull
    public static ViewSolvelyInputBinding bind(@NonNull View view) {
        int i = R.id.editText;
        AppCompatEditText appCompatEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.editText);
        if (appCompatEditTextFindChildViewById != null) {
            i = R.id.holdToSpeakLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.holdToSpeakLabel);
            if (textView != null) {
                i = R.id.inputBarLayout;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.inputBarLayout);
                if (frameLayout != null) {
                    i = R.id.inputContainer;
                    ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.inputContainer);
                    if (shapeFrameLayoutFindChildViewById != null) {
                        i = R.id.keyboardButton;
                        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.keyboardButton);
                        if (appCompatImageViewFindChildViewById != null) {
                            LinearLayout linearLayout = (LinearLayout) view;
                            i = R.id.lottieView;
                            LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.lottieView);
                            if (lottieAnimationViewFindChildViewById != null) {
                                i = R.id.rightButtonContainer;
                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.rightButtonContainer);
                                if (frameLayout2 != null) {
                                    i = R.id.sendButton;
                                    AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.sendButton);
                                    if (appCompatImageViewFindChildViewById2 != null) {
                                        i = R.id.stopButton;
                                        AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.stopButton);
                                        if (appCompatImageViewFindChildViewById3 != null) {
                                            i = R.id.voiceButton;
                                            AppCompatImageView appCompatImageViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.voiceButton);
                                            if (appCompatImageViewFindChildViewById4 != null) {
                                                i = R.id.voiceButtonLayout;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.voiceButtonLayout);
                                                if (linearLayout2 != null) {
                                                    i = R.id.voiceClearButton;
                                                    AppCompatImageView appCompatImageViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.voiceClearButton);
                                                    if (appCompatImageViewFindChildViewById5 != null) {
                                                        i = R.id.voicePanelLayout;
                                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.voicePanelLayout);
                                                        if (frameLayout3 != null) {
                                                            i = R.id.voiceRecordButton;
                                                            AppCompatImageView appCompatImageViewFindChildViewById6 = ViewBindings.findChildViewById(view, R.id.voiceRecordButton);
                                                            if (appCompatImageViewFindChildViewById6 != null) {
                                                                i = R.id.voiceSendButton;
                                                                AppCompatImageView appCompatImageViewFindChildViewById7 = ViewBindings.findChildViewById(view, R.id.voiceSendButton);
                                                                if (appCompatImageViewFindChildViewById7 != null) {
                                                                    i = R.id.waveformView;
                                                                    WaveformView waveformView = (WaveformView) ViewBindings.findChildViewById(view, R.id.waveformView);
                                                                    if (waveformView != null) {
                                                                        return new ViewSolvelyInputBinding(linearLayout, appCompatEditTextFindChildViewById, textView, frameLayout, shapeFrameLayoutFindChildViewById, appCompatImageViewFindChildViewById, linearLayout, lottieAnimationViewFindChildViewById, frameLayout2, appCompatImageViewFindChildViewById2, appCompatImageViewFindChildViewById3, appCompatImageViewFindChildViewById4, linearLayout2, appCompatImageViewFindChildViewById5, frameLayout3, appCompatImageViewFindChildViewById6, appCompatImageViewFindChildViewById7, waveformView);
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
    public static ViewSolvelyInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewSolvelyInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_solvely_input, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
