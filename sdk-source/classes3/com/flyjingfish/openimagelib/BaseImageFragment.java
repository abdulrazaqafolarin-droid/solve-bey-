package com.flyjingfish.openimagelib;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Observer;
import com.flyjingfish.openimagelib.listener.OnItemClickListener;
import com.flyjingfish.openimagelib.listener.OnItemLongClickListener;
import com.flyjingfish.openimagelib.listener.OnLoadBigImageListener;
import com.flyjingfish.openimagelib.photoview.PhotoView;
import com.flyjingfish.openimagelib.utils.ScreenUtils;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class BaseImageFragment<T extends View> extends BaseFragment {
    protected View clickableViewRootView;
    protected T loadingView;
    protected PhotoView photoView;
    protected boolean shouldUseSmallCoverAnim;
    protected PhotoView smallCoverImageView;

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.BaseImageFragment$2, reason: invalid class name */
    public class AnonymousClass2 implements OnLoadBigImageListener {
        public AnonymousClass2() {
        }

        public final /* synthetic */ void b() {
            BaseImageFragment baseImageFragment = BaseImageFragment.this;
            if (baseImageFragment.isTransitionEnd) {
                baseImageFragment.setInitImageError();
            }
            BaseImageFragment baseImageFragment2 = BaseImageFragment.this;
            baseImageFragment2.f353l = false;
            baseImageFragment2.f361t = true;
        }

        @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
        public void onLoadImageFailed() {
            BaseImageFragment.this.k.post(new Runnable() { // from class: com.flyjingfish.openimagelib.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            });
        }

        @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
        public void onLoadImageSuccess(Drawable drawable, String str) {
            BaseImageFragment.this.onImageSuccess(drawable, str);
        }
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.BaseImageFragment$3, reason: invalid class name */
    public class AnonymousClass3 implements OnLoadBigImageListener {
        public AnonymousClass3() {
        }

        public final /* synthetic */ void c() {
            BaseImageFragment baseImageFragment = BaseImageFragment.this;
            baseImageFragment.hideLoading(baseImageFragment.loadingView);
            BaseImageFragment baseImageFragment2 = BaseImageFragment.this;
            int i = baseImageFragment2.f355n;
            if (i != 0) {
                baseImageFragment2.photoView.setImageResource(i);
            } else {
                Drawable drawable = baseImageFragment2.smallCoverImageView.getDrawable();
                if (drawable != null) {
                    BaseImageFragment.this.photoView.setImageDrawable(drawable);
                }
            }
            BaseImageFragment.this.smallCoverImageView.setVisibility(8);
            BaseImageFragment.this.photoView.setAlpha(1.0f);
            BaseImageFragment.this.U(false);
            BaseImageFragment baseImageFragment3 = BaseImageFragment.this;
            baseImageFragment3.f353l = false;
            baseImageFragment3.f361t = true;
        }

        public final /* synthetic */ void d(Drawable drawable, String str) {
            BaseImageFragment.this.photoView.setImageDrawable(drawable);
            BaseImageFragment.this.photoView.setImageFilePath(str);
            BaseImageFragment.this.U(true);
            BaseImageFragment baseImageFragment = BaseImageFragment.this;
            baseImageFragment.hideLoading(baseImageFragment.loadingView);
            BaseImageFragment baseImageFragment2 = BaseImageFragment.this;
            baseImageFragment2.f353l = true;
            baseImageFragment2.f361t = true;
            ImageLoadUtils.z().X(BaseImageFragment.this.g.getImageUrl());
        }

        @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
        public void onLoadImageFailed() {
            BaseImageFragment.this.k.post(new Runnable() { // from class: com.flyjingfish.openimagelib.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            });
        }

        @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
        public void onLoadImageSuccess(final Drawable drawable, final String str) {
            BaseImageFragment.this.k.post(new Runnable() { // from class: com.flyjingfish.openimagelib.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(drawable, str);
                }
            });
        }
    }

    public final /* synthetic */ void K(Boolean bool) {
        hideLoading(this.loadingView);
    }

    public final /* synthetic */ void L(Boolean bool) {
        hideLoading(this.loadingView);
        this.smallCoverImageView.setVisibility(8);
        this.smallCoverImageView.setAlpha(0.0f);
        this.photoView.setAlpha(1.0f);
        U(true);
    }

    public final /* synthetic */ void M(Drawable drawable, String str) {
        ShapeImageView.ShapeScaleType shapeScaleType;
        AnimatorSet animatorSet;
        this.photoView.setImageDrawable(drawable);
        this.photoView.setImageFilePath(str);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.shouldUseSmallCoverAnim) {
            initCoverAnim(intrinsicWidth, intrinsicHeight, true);
            Observer<Boolean> observer = new Observer() { // from class: com.flyjingfish.openimagelib.j
                public final void onChanged(Object obj) {
                    this.a.K((Boolean) obj);
                }
            };
            if (this.isTransitionEnd) {
                observer.onChanged(Boolean.TRUE);
            } else {
                setTransitionEndListener(observer);
            }
            boolean z2 = this.isTransitionEnd;
            if (z2 && (animatorSet = this.f365x) != null) {
                animatorSet.start();
            } else if (z2) {
                this.f363v = true;
            } else {
                this.smallCoverImageView.setVisibility(8);
                this.smallCoverImageView.setAlpha(0.0f);
                this.photoView.setAlpha(1.0f);
                this.f363v = false;
                U(true);
            }
        } else {
            Observer<Boolean> observer2 = new Observer() { // from class: com.flyjingfish.openimagelib.k
                public final void onChanged(Object obj) {
                    this.a.L((Boolean) obj);
                }
            };
            if (this.photoView.getAlpha() != 0.0f || (!((shapeScaleType = this.f364w) == ShapeImageView.ShapeScaleType.CENTER_INSIDE || shapeScaleType == ShapeImageView.ShapeScaleType.CENTER) || this.isTransitionEnd)) {
                observer2.onChanged(Boolean.valueOf(this.isTransitionEnd));
            } else {
                setTransitionEndListener(observer2);
            }
        }
        this.f353l = true;
        this.f361t = true;
        ImageLoadUtils.z().X(this.g.getImageUrl());
    }

    public final /* synthetic */ void N(View view) {
        Iterator<OnItemClickListener> it = this.onItemClickListeners.iterator();
        while (it.hasNext()) {
            it.next().onItemClick(this, this.openImageUrl, this.h);
        }
    }

    public final /* synthetic */ boolean O(View view) {
        Iterator<OnItemLongClickListener> it = this.onItemLongClickListeners.iterator();
        while (it.hasNext()) {
            it.next().onItemLongClick(this, this.openImageUrl, this.h);
        }
        return true;
    }

    public final /* synthetic */ void P(View view) {
        close();
    }

    public final /* synthetic */ void Q(String str) {
        setOnListener();
    }

    public final /* synthetic */ void R(String str) {
        setOnListener();
    }

    public final /* synthetic */ void S(String str) {
        setOnListener();
    }

    public final /* synthetic */ void T(String str) {
        setOnListener();
    }

    public final void U(boolean z2) {
        loadImageFinish(z2);
    }

    public final void V(View view) {
        boolean z2;
        if (this.onItemClickListeners.size() > 0) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.flyjingfish.openimagelib.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.N(view2);
                }
            });
            z2 = true;
        } else {
            view.setOnClickListener(null);
            z2 = false;
        }
        if (this.onItemLongClickListeners.size() > 0) {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.flyjingfish.openimagelib.h
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return this.a.O(view2);
                }
            });
        } else {
            view.setOnLongClickListener(null);
        }
        if (this.f354m || z2) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyjingfish.openimagelib.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.P(view2);
            }
        });
    }

    public final void W() {
        this.j.onAddItemListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.c
            public final void onChanged(Object obj) {
                this.a.Q((String) obj);
            }
        });
        this.j.onAddItemLongListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.d
            public final void onChanged(Object obj) {
                this.a.R((String) obj);
            }
        });
        this.j.onRemoveItemListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.e
            public final void onChanged(Object obj) {
                this.a.S((String) obj);
            }
        });
        this.j.onRemoveItemLongListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.f
            public final void onChanged(Object obj) {
                this.a.T((String) obj);
            }
        });
    }

    public void createCoverAnim(int i, int i2, final boolean z2) {
        float screenWidth;
        float f;
        OpenImageDetail openImageDetail = this.g;
        float f2 = (openImageDetail.srcHeight * 1.0f) / openImageDetail.srcWidth;
        float f3 = (i2 * 1.0f) / i;
        if (this.f364w != ShapeImageView.ShapeScaleType.CENTER_CROP) {
            screenWidth = ScreenUtils.getScreenWidth(requireContext());
            f = screenWidth * f3;
        } else if (f3 > f2) {
            screenWidth = ScreenUtils.getScreenWidth(requireContext());
            f = f2 * screenWidth;
        } else {
            float screenWidth2 = ScreenUtils.getScreenWidth(requireContext()) * f3;
            float f4 = screenWidth2 / f2;
            f = screenWidth2;
            screenWidth = f4;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.smallCoverImageView, "scaleX", 1.0f, (screenWidth * 1.0f) / this.g.srcWidth);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.smallCoverImageView, "scaleY", 1.0f, (f * 1.0f) / this.g.srcHeight);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.smallCoverImageView, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.photoView, "alpha", 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(100L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f365x = animatorSet3;
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        this.f365x.addListener(new Animator.AnimatorListener() { // from class: com.flyjingfish.openimagelib.BaseImageFragment.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseImageFragment.this.U(z2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    @Override // com.flyjingfish.openimagelib.BaseFragment
    public View getExitImageView() {
        this.smallCoverImageView.setExitMode(true);
        this.photoView.setExitMode(true);
        this.smallCoverImageView.setExitFloat(this.currentScale);
        this.photoView.setExitFloat(this.currentScale);
        if (!this.f353l) {
            return (this.smallCoverImageView.getVisibility() == 0 && this.smallCoverImageView.getAlpha() == 1.0f) ? this.smallCoverImageView : this.photoView;
        }
        this.smallCoverImageView.setVisibility(8);
        this.photoView.setVisibility(0);
        this.photoView.setAlpha(1.0f);
        return this.photoView;
    }

    public abstract View getItemClickableView();

    public abstract T getLoadingView();

    public abstract PhotoView getPhotoView();

    public abstract PhotoView getSmallCoverImageView();

    public void hideLoading(T t2) {
        t2.setVisibility(8);
        this.f362u = false;
    }

    public void initCoverAnim(int i, int i2, boolean z2) {
        ShapeImageView.ShapeScaleType shapeScaleType;
        if (this.shouldUseSmallCoverAnim && ((shapeScaleType = this.f364w) == ShapeImageView.ShapeScaleType.CENTER_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.FIT_XY)) {
            OpenImageDetail openImageDetail = this.g;
            if (openImageDetail.srcWidth != 0 && openImageDetail.srcHeight != 0) {
                createCoverAnim(i, i2, z2);
                return;
            }
        }
        this.smallCoverImageView.setVisibility(8);
        this.photoView.setAlpha(1.0f);
    }

    public void loadBigImage() {
        Drawable drawable;
        if (!TextUtils.equals(this.g.getImageUrl(), this.g.getCoverImageUrl()) || (drawable = this.f356o) == null) {
            NetworkHelper.INSTANCE.f(requireContext(), this.g.getImageUrl(), new AnonymousClass2(), getViewLifecycleOwner());
        } else {
            onImageSuccess(drawable, this.f357p);
        }
    }

    public abstract void loadImageFinish(boolean z2);

    public void loadSmallImage() {
        if (TextUtils.equals(this.g.getImageUrl(), this.g.getCoverImageUrl()) || !this.A) {
            return;
        }
        NetworkHelper.INSTANCE.f(requireContext(), this.g.getCoverImageUrl(), new OnLoadBigImageListener() { // from class: com.flyjingfish.openimagelib.BaseImageFragment.1
            @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
            public void onLoadImageSuccess(Drawable drawable, String str) {
                BaseImageFragment baseImageFragment = BaseImageFragment.this;
                if (baseImageFragment.f353l) {
                    return;
                }
                baseImageFragment.smallCoverImageView.setAlpha(1.0f);
                BaseImageFragment.this.photoView.setAlpha(0.0f);
                BaseImageFragment.this.smallCoverImageView.setImageDrawable(drawable);
            }

            @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
            public void onLoadImageFailed() {
            }
        }, getViewLifecycleOwner());
    }

    @Override // com.flyjingfish.openimagelib.BaseFragment, com.flyjingfish.openimagelib.BaseInnerFragment
    public /* bridge */ /* synthetic */ void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.flyjingfish.openimagelib.BaseFragment
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.flyjingfish.openimagelib.BaseFragment, com.flyjingfish.openimagelib.BaseInnerFragment
    public /* bridge */ /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    public void onImageSuccess(final Drawable drawable, final String str) {
        this.k.post(new Runnable() { // from class: com.flyjingfish.openimagelib.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M(drawable, str);
            }
        });
    }

    public void onResume() {
        super.onResume();
        boolean z2 = this.f362u;
        if (!z2 && !this.f353l && this.f361t) {
            showLoading(this.loadingView);
            NetworkHelper.INSTANCE.f(requireContext(), this.g.getImageUrl(), new AnonymousClass3(), getViewLifecycleOwner());
        } else if (this.isTransitionEnd) {
            this.loadingView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // com.flyjingfish.openimagelib.BaseFragment
    public void onTransitionEnd() {
        AnimatorSet animatorSet;
        super.onTransitionEnd();
        boolean z2 = this.f361t;
        if (z2 && (animatorSet = this.f365x) != null && this.f353l && this.f363v) {
            animatorSet.start();
        } else if (z2 && !this.f353l) {
            setInitImageError();
        }
        if (this.f362u) {
            this.loadingView.setVisibility(0);
        }
        ViewCompat.setTransitionName(this.photoView, "");
        ViewCompat.setTransitionName(this.smallCoverImageView, "");
    }

    @Override // com.flyjingfish.openimagelib.BaseFragment, com.flyjingfish.openimagelib.BaseInnerFragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        int i;
        super.onViewCreated(view, bundle);
        if (this.g == null) {
            requireActivity().finishAfterTransition();
            return;
        }
        this.smallCoverImageView = getSmallCoverImageView();
        this.photoView = getPhotoView();
        this.loadingView = (T) getLoadingView();
        this.clickableViewRootView = getItemClickableView();
        this.smallCoverImageView.setClickOpenImage(w());
        this.photoView.setClickOpenImage(w());
        this.smallCoverImageView.setSrcScaleType(this.f364w);
        this.photoView.setSrcScaleType(this.f364w);
        this.photoView.setStartWidth(this.g.srcWidth);
        this.photoView.setStartHeight(this.g.srcHeight);
        this.smallCoverImageView.setStartWidth(this.g.srcWidth);
        this.smallCoverImageView.setStartHeight(this.g.srcHeight);
        this.smallCoverImageView.setZoomable(false);
        ShapeImageView.ShapeScaleType shapeScaleType = this.f364w;
        if (shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP) {
            this.smallCoverImageView.setAutoCropHeightWidthRatio(this.f366y);
            this.photoView.setAutoCropHeightWidthRatio(this.f366y);
        }
        this.photoView.setNoneClickView(this.f359r);
        this.smallCoverImageView.setNoneClickView(this.f359r);
        showLoading(this.loadingView);
        this.loadingView.setVisibility(8);
        if (this.f356o == null) {
            Drawable drawable = this.f358q;
            if (drawable != null) {
                OpenImageDetail openImageDetail = this.g;
                int i2 = openImageDetail.srcWidth;
                float f = (i2 <= 0 || (i = openImageDetail.srcHeight) <= 0) ? 0.0f : (i2 * 1.0f) / i;
                float intrinsicWidth = (drawable.getIntrinsicWidth() * 1.0f) / this.f358q.getIntrinsicHeight();
                this.smallCoverImageView.setAlpha(1.0f);
                this.photoView.setAlpha(0.0f);
                this.smallCoverImageView.setImageDrawable(this.f358q);
                if (intrinsicWidth == f) {
                    setCoverImageView();
                    this.shouldUseSmallCoverAnim = true;
                }
            } else {
                this.smallCoverImageView.setAlpha(0.0f);
                this.photoView.setAlpha(1.0f);
                loadSmallImage();
            }
        } else if (TextUtils.equals(this.g.getImageUrl(), this.g.getCoverImageUrl())) {
            this.smallCoverImageView.setAlpha(0.0f);
            this.photoView.setAlpha(1.0f);
            this.photoView.setImageDrawable(this.f356o);
            this.photoView.setImageFilePath(this.f357p);
        } else {
            this.smallCoverImageView.setAlpha(1.0f);
            this.photoView.setAlpha(0.0f);
            this.smallCoverImageView.setImageDrawable(this.f356o);
        }
        loadBigImage();
        setOnListener();
        W();
    }

    public void setCoverImageView() {
        ViewGroup.LayoutParams layoutParams = this.smallCoverImageView.getLayoutParams();
        ShapeImageView.ShapeScaleType shapeScaleType = this.f364w;
        if (shapeScaleType == ShapeImageView.ShapeScaleType.CENTER_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.FIT_XY) {
            OpenImageDetail openImageDetail = this.g;
            layoutParams.width = openImageDetail.srcWidth;
            layoutParams.height = openImageDetail.srcHeight;
            this.smallCoverImageView.setLayoutParams(layoutParams);
            this.smallCoverImageView.setScaleType(ShapeImageView.ShapeScaleType.getScaleType(this.f364w));
            return;
        }
        if (shapeScaleType == ShapeImageView.ShapeScaleType.CENTER) {
            this.smallCoverImageView.setScaleType(ShapeImageView.ShapeScaleType.getScaleType(shapeScaleType));
        } else if (shapeScaleType == ShapeImageView.ShapeScaleType.FIT_CENTER || shapeScaleType == ShapeImageView.ShapeScaleType.FIT_START || shapeScaleType == ShapeImageView.ShapeScaleType.FIT_END) {
            this.smallCoverImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    public void setInitImageError() {
        hideLoading(this.loadingView);
        if (this.f355n != 0) {
            this.smallCoverImageView.setVisibility(8);
            this.photoView.setImageResource(this.f355n);
            this.photoView.setAlpha(1.0f);
            U(false);
            return;
        }
        Drawable drawable = this.smallCoverImageView.getDrawable();
        if (drawable == null) {
            this.smallCoverImageView.setVisibility(8);
            this.photoView.setAlpha(1.0f);
            U(false);
            return;
        }
        this.photoView.setImageDrawable(drawable);
        initCoverAnim(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), false);
        AnimatorSet animatorSet = this.f365x;
        if (animatorSet != null) {
            animatorSet.start();
        } else {
            U(false);
        }
    }

    public void setOnListener() {
        View view = this.clickableViewRootView;
        if (view != null) {
            V(view);
        }
        AppCompatImageView appCompatImageView = this.photoView;
        if (appCompatImageView != null) {
            V(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = this.smallCoverImageView;
        if (appCompatImageView2 != null) {
            V(appCompatImageView2);
        }
    }

    public void showLoading(T t2) {
        t2.setVisibility(0);
        this.f362u = true;
    }
}
