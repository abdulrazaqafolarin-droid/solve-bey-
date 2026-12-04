package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityAnimatedVideoFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final VideoView videoView;

    public ActivityAnimatedVideoFullscreenBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, VideoView videoView) {
        super(obj, view, i);
        this.btnClose = appCompatImageView;
        this.videoView = videoView;
    }

    public static ActivityAnimatedVideoFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityAnimatedVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAnimatedVideoFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityAnimatedVideoFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.activity_animated_video_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ActivityAnimatedVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityAnimatedVideoFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_animated_video_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityAnimatedVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityAnimatedVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityAnimatedVideoFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_animated_video_fullscreen, (ViewGroup) null, false, obj);
    }
}
