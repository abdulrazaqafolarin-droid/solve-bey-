package com.flyjingfish.openimagelib;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.Transition;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.beans.CloseParams;
import com.flyjingfish.openimagelib.beans.DownloadParams;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.beans.RectangleConnerRadius;
import com.flyjingfish.openimagelib.databinding.OpenImageIndicatorTextBinding;
import com.flyjingfish.openimagelib.enums.ImageShapeType;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.enums.MoreViewShowType;
import com.flyjingfish.openimagelib.enums.OpenImageOrientation;
import com.flyjingfish.openimagelib.listener.ImageFragmentCreate;
import com.flyjingfish.openimagelib.listener.OnDownloadMediaListener;
import com.flyjingfish.openimagelib.listener.OnLoadViewFinishListener;
import com.flyjingfish.openimagelib.listener.OnPermissionsInterceptListener;
import com.flyjingfish.openimagelib.listener.OnRequestPermissionListener;
import com.flyjingfish.openimagelib.listener.OnSelectMediaListener;
import com.flyjingfish.openimagelib.listener.UpperLayerFragmentCreate;
import com.flyjingfish.openimagelib.listener.VideoFragmentCreate;
import com.flyjingfish.openimagelib.photoview.PhotoView;
import com.flyjingfish.openimagelib.utils.ScreenUtils;
import com.flyjingfish.openimagelib.utils.StatusBarHelper;
import com.flyjingfish.openimagelib.widget.PercentImageView;
import com.flyjingfish.openimagelib.widget.TouchCloseLayout;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class OpenImageActivity extends BaseActivity implements TouchCloseLayout.OnTouchCloseListener {
    protected static final int RequestPermissionsCode = 101;
    public boolean U = false;
    public boolean V;
    public List<OpenImageUrl> W;
    public PercentImageView X;
    public AppCompatImageView Y;
    public Map<Long, Float> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f410a0;
    protected View contentView;
    protected FrameLayout flTouchView;
    protected TouchCloseLayout rootView;
    protected View vBg;
    protected ViewPager2 viewPager;

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentByTag("f" + this.openImageAdapter.getItemId(this.h));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        Transition sharedElementEnterTransition = getWindow().getSharedElementEnterTransition();
        if (sharedElementEnterTransition != null) {
            long longExtra = getIntent().getLongExtra("open_anim_time_ms", 0L);
            if (longExtra != 0) {
                sharedElementEnterTransition.setDuration(longExtra);
            }
            sharedElementEnterTransition.addListener(new Transition.TransitionListener() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.4
                @Override // android.transition.Transition.TransitionListener
                public void onTransitionCancel(Transition transition) {
                    transition.removeListener(this);
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionEnd(Transition transition) {
                    transition.removeListener(this);
                    OpenImageActivity.this.onShareTransitionEnd();
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionPause(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionResume(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionStart(Transition transition) {
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(View view) {
        Transition sharedElementEnterTransition = getWindow().getSharedElementEnterTransition();
        if (sharedElementEnterTransition != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            this.A = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setStartDelay(200L);
            this.A.setDuration(50L);
            sharedElementEnterTransition.setDuration(250L);
            sharedElementEnterTransition.addListener(new Transition.TransitionListener() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.8
                @Override // android.transition.Transition.TransitionListener
                public void onTransitionCancel(Transition transition) {
                    transition.removeListener(this);
                    OpenImageActivity.this.A.cancel();
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionEnd(Transition transition) {
                    transition.removeListener(this);
                    OpenImageActivity.this.A.cancel();
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionPause(Transition transition) {
                    OpenImageActivity.this.A.pause();
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionResume(Transition transition) {
                    OpenImageActivity.this.A.resume();
                }

                @Override // android.transition.Transition.TransitionListener
                public void onTransitionStart(Transition transition) {
                    OpenImageActivity.this.A.start();
                }
            });
        }
    }

    public final View H() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof BaseFragment) {
            return ((BaseFragment) currentFragment).getExitImageView();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I() {
        CloseParams closeParamsT;
        FrameLayout.LayoutParams layoutParams;
        if (getIntent().getBooleanExtra("closeShow", false)) {
            String stringExtra = getIntent().getStringExtra("closeParams");
            this.K = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                closeParamsT = null;
            } else {
                closeParamsT = ImageLoadUtils.z().t(this.K);
                if (closeParamsT != null) {
                    MoreViewShowType moreViewShowType = closeParamsT.getMoreViewShowType();
                    this.O = moreViewShowType;
                    if (moreViewShowType == null) {
                        this.O = MoreViewShowType.IMAGE;
                    }
                }
            }
            if (closeParamsT == null || closeParamsT.getCloseLayoutParams() == null) {
                layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.dp2px(this, 24.0f), (int) ScreenUtils.dp2px(this, 24.0f));
                layoutParams.gravity = 8388691;
                layoutParams.setMarginStart((int) ScreenUtils.dp2px(this, 14.0f));
                layoutParams.bottomMargin = (int) ScreenUtils.dp2px(this, 8.0f);
            } else {
                layoutParams = closeParamsT.getCloseLayoutParams();
            }
            this.Y = new AppCompatImageView(this);
            int closeSrc = R.drawable.ic_open_image_close;
            if (closeParamsT != null) {
                closeSrc = closeParamsT.getCloseSrc();
                this.M = closeParamsT.isTouchingHide();
            }
            this.Y.setImageResource(closeSrc);
            this.rootView.addView((View) this.Y, (ViewGroup.LayoutParams) layoutParams);
            this.Y.setOnClickListener(new View.OnClickListener() { // from class: com.flyjingfish.openimagelib.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.R(view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J() {
        DownloadParams downloadParamsW;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout frameLayout;
        ColorStateList percentColors;
        if (getIntent().getBooleanExtra("downloadShow", false)) {
            if (OpenImageConfig.getInstance().getDownloadMediaHelper() == null) {
                if (ImageLoadUtils.z().O()) {
                    throw new IllegalArgumentException("DownloadMediaHelper 不可为null 请调用 OpenImageConfig 的 setDownloadMediaHelper 来设置");
                }
                return;
            }
            this.Z = new HashMap();
            String stringExtra = getIntent().getStringExtra("downloadParams");
            this.J = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                downloadParamsW = null;
            } else {
                downloadParamsW = ImageLoadUtils.z().w(this.J);
                if (downloadParamsW != null) {
                    MoreViewShowType moreViewShowType = downloadParamsW.getMoreViewShowType();
                    this.N = moreViewShowType;
                    if (moreViewShowType == null) {
                        this.N = MoreViewShowType.BOTH;
                    }
                }
            }
            if (downloadParamsW == null || downloadParamsW.getDownloadLayoutParams() == null) {
                layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.dp2px(this, 24.0f), (int) ScreenUtils.dp2px(this, 24.0f));
                layoutParams.gravity = 8388693;
                layoutParams.setMarginEnd((int) ScreenUtils.dp2px(this, 14.0f));
                layoutParams.bottomMargin = (int) ScreenUtils.dp2px(this, 8.0f);
            } else {
                layoutParams = downloadParamsW.getDownloadLayoutParams();
            }
            this.X = new PercentImageView(this);
            int downloadSrc = R.drawable.ic_open_image_download;
            if (downloadParamsW != null) {
                downloadSrc = downloadParamsW.getDownloadSrc();
                this.L = downloadParamsW.isTouchingHide();
            }
            this.X.setImageResource(downloadSrc);
            ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
            if (viewGroup instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewGroup;
            } else {
                FrameLayout frameLayout2 = new FrameLayout(this);
                frameLayout2.addView(viewGroup, new ViewGroup.LayoutParams(-1, -1));
                frameLayout = frameLayout2;
            }
            frameLayout.addView((View) this.X, (ViewGroup.LayoutParams) layoutParams);
            this.X.setOnClickListener(new View.OnClickListener() { // from class: com.flyjingfish.openimagelib.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.S(view);
                }
            });
            this.X.setElevation(10.0f);
            this.X.setTranslationZ(10.0f);
            if (downloadParamsW == null || (percentColors = downloadParamsW.getPercentColors()) == null) {
                return;
            }
            this.X.setPercentColors(percentColors);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K() {
        if (this.I != null) {
            return;
        }
        if (this.P == 0) {
            if (o().size() > 1) {
                OpenImageIndicatorTextBinding openImageIndicatorTextBindingInflate = OpenImageIndicatorTextBinding.inflate(getLayoutInflater(), this.rootView, true);
                this.indicatorTextBinding = openImageIndicatorTextBindingInflate;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) openImageIndicatorTextBindingInflate.tvShowPos.getLayoutParams();
                layoutParams.bottomMargin = (int) ScreenUtils.dp2px(this, 10.0f);
                layoutParams.gravity = 81;
                this.indicatorTextBinding.tvShowPos.setLayoutParams(layoutParams);
                this.I = this.indicatorTextBinding.getRoot();
                return;
            }
            return;
        }
        if (this.g >= 2 || o().size() <= 1) {
            return;
        }
        if (this.g == 1) {
            float fD = AttrsUtils.d(this, this.P, R.attr.openImage_indicator_image_interval, -1.0f);
            int iH = AttrsUtils.h(this, this.P, R.attr.openImage_indicator_imageRes);
            if (fD == -1.0f) {
                fD = ScreenUtils.dp2px(this, 4.0f);
            }
            if (iH == 0) {
                iH = R.drawable.open_image_indicator_image;
            }
            View recyclerView = new RecyclerView(this);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            a0(layoutParams2, this.P);
            this.rootView.addView(recyclerView, layoutParams2);
            OpenImageOrientation orientation = OpenImageOrientation.getOrientation(AttrsUtils.f(this, this.P, R.attr.openImage_indicator_image_orientation));
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, orientation == OpenImageOrientation.HORIZONTAL ? 0 : 1, false);
            this.imageIndicatorLayoutManager = linearLayoutManager;
            recyclerView.setLayoutManager(linearLayoutManager);
            ImageIndicatorAdapter imageIndicatorAdapter = new ImageIndicatorAdapter(o().size(), fD, iH, orientation);
            this.imageIndicatorAdapter = imageIndicatorAdapter;
            recyclerView.setAdapter(imageIndicatorAdapter);
            this.I = recyclerView;
            return;
        }
        int iB = AttrsUtils.b(this, this.P, R.attr.openImage_indicator_textColor, -1);
        float fC = AttrsUtils.c(this, this.P, R.attr.openImage_indicator_textSize);
        OpenImageIndicatorTextBinding openImageIndicatorTextBindingInflate2 = OpenImageIndicatorTextBinding.inflate(getLayoutInflater(), this.rootView, true);
        this.indicatorTextBinding = openImageIndicatorTextBindingInflate2;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) openImageIndicatorTextBindingInflate2.tvShowPos.getLayoutParams();
        a0(layoutParams3, this.P);
        this.indicatorTextBinding.tvShowPos.setLayoutParams(layoutParams3);
        this.indicatorTextBinding.tvShowPos.setTextColor(iB);
        if (fC != 0.0f) {
            this.indicatorTextBinding.tvShowPos.setTextSize(0, fC);
        }
        this.I = this.indicatorTextBinding.getRoot();
        CharSequence charSequenceI = AttrsUtils.i(this, this.P, R.attr.openImage_indicator_textFormat);
        if (TextUtils.isEmpty(charSequenceI)) {
            return;
        }
        this.textFormat = ((Object) charSequenceI) + "";
    }

    public final void L() {
        PhotosViewModel photosViewModel = new ViewModelProvider(this).get(PhotosViewModel.class);
        this.f351y = photosViewModel;
        photosViewModel.closeViewLiveData.observe(this, new Observer() { // from class: com.flyjingfish.openimagelib.g0
            public final void onChanged(Object obj) {
                this.a.T((Boolean) obj);
            }
        });
        this.f351y.onAddOnSelectMediaListenerLiveData.observe(this, new Observer() { // from class: com.flyjingfish.openimagelib.h0
            public final void onChanged(Object obj) {
                this.a.U((String) obj);
            }
        });
        this.f351y.onRemoveOnSelectMediaListenerLiveData.observe(this, new Observer() { // from class: com.flyjingfish.openimagelib.i0
            public final void onChanged(Object obj) {
                this.a.V((String) obj);
            }
        });
    }

    public final void M() {
        this.contentView = getContentView();
        this.vBg = getBgView();
        this.rootView = getTouchCloseLayout();
        this.flTouchView = getViewPager2Container();
        this.viewPager = getViewPager2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N() {
        this.P = getIntent().getIntExtra("open_image_style", 0);
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        int i = this.P;
        if (i != 0) {
            setTheme(i);
            this.fontStyle = BaseActivity.FontStyle.getStyle(AttrsUtils.f(this, this.P, R.attr.openImage_statusBar_fontStyle));
            StatusBarHelper.translucent((Activity) this);
            BaseActivity.FontStyle fontStyle = this.fontStyle;
            if (fontStyle == BaseActivity.FontStyle.LIGHT) {
                StatusBarHelper.setStatusBarLightMode(this);
            } else if (fontStyle == BaseActivity.FontStyle.FULL_SCREEN) {
                StatusBarHelper.setFullScreen(this);
            } else {
                StatusBarHelper.setStatusBarDarkMode(this);
            }
            AttrsUtils.j(this, this.P, R.attr.openImage_background, this.vBg);
            this.g = AttrsUtils.f(this, this.P, R.attr.openImage_indicator_type);
            this.orientation = OpenImageOrientation.getOrientation(AttrsUtils.f(this, this.P, R.attr.openImage_viewPager_orientation));
            this.touchCloseOrientation = OpenImageOrientation.getOrientation(AttrsUtils.g(this, this.P, R.attr.openImage_touchClose_orientation, -1));
            int iD = (int) AttrsUtils.d(this, this.P, R.attr.openImage_viewPager_pageMargin, -1.0f);
            if (iD >= 0) {
                compositePageTransformer.addTransformer(new MarginPageTransformer(iD));
            } else {
                compositePageTransformer.addTransformer(new MarginPageTransformer((int) ScreenUtils.dp2px(this, 10.0f)));
            }
            this.H = AttrsUtils.a(this, this.P, R.attr.openImage_indicator_touchingHide, true);
            this.downloadToast = AttrsUtils.a(this, this.P, R.attr.openImage_download_toast, true);
            this.startToast = (String) AttrsUtils.i(this, this.P, R.attr.openImage_download_startToast);
            this.successToast = (String) AttrsUtils.i(this, this.P, R.attr.openImage_download_successToast);
            this.errorToast = (String) AttrsUtils.i(this, this.P, R.attr.openImage_download_errorToast);
            if (this.startToast == null) {
                this.startToast = getResources().getString(R.string.download_start_toast);
            }
            if (this.successToast == null) {
                this.successToast = getResources().getString(R.string.download_end_toast);
            }
            if (this.errorToast == null) {
                this.errorToast = getResources().getString(R.string.download_error_toast);
            }
            this.requestWriteExternalStoragePermissionsFail = (String) AttrsUtils.i(this, this.P, R.attr.openImage_requestWriteExternalStoragePermissionsFail);
        } else {
            this.fontStyle = BaseActivity.FontStyle.DARK;
            StatusBarHelper.translucent((Activity) this);
            StatusBarHelper.setStatusBarDarkMode(this);
            this.orientation = OpenImageOrientation.HORIZONTAL;
            compositePageTransformer.addTransformer(new MarginPageTransformer((int) ScreenUtils.dp2px(this, 10.0f)));
            this.startToast = getResources().getString(R.string.download_start_toast);
            this.successToast = getResources().getString(R.string.download_end_toast);
            this.errorToast = getResources().getString(R.string.download_error_toast);
        }
        K();
        this.f339m = getIntent().getStringExtra("page_transformers");
        List<ViewPager2.PageTransformer> listI = ImageLoadUtils.z().I(this.f339m);
        if (listI != null && listI.size() > 0) {
            Iterator<ViewPager2.PageTransformer> it = listI.iterator();
            while (it.hasNext()) {
                compositePageTransformer.addTransformer(it.next());
            }
        }
        this.viewPager.setPageTransformer(compositePageTransformer);
        int intExtra = getIntent().getIntExtra("gallery_effect_width", 0);
        if (intExtra > 0) {
            RecyclerView childAt = this.viewPager.getChildAt(0);
            if (childAt instanceof RecyclerView) {
                float f = intExtra;
                childAt.setPadding((int) ScreenUtils.dp2px(this, f), 0, (int) ScreenUtils.dp2px(this, f), 0);
                childAt.setClipToPadding(false);
            }
        }
        if (this.orientation == OpenImageOrientation.VERTICAL) {
            this.viewPager.setOrientation(1);
        } else {
            this.viewPager.setOrientation(0);
        }
        if (this.requestWriteExternalStoragePermissionsFail == null) {
            this.requestWriteExternalStoragePermissionsFail = getString(R.string.request_WRITE_EXTERNAL_STORAGE_permissions_fail);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        boolean booleanExtra = getIntent().getBooleanExtra("disEnableTouchClose", false);
        this.rootView.setTouchCloseScale(getIntent().getFloatExtra("touch_close_scale", 0.76f));
        this.rootView.setTouchView(this.flTouchView, this.vBg);
        this.rootView.setDisEnableTouchClose(booleanExtra);
        OpenImageOrientation openImageOrientation = this.touchCloseOrientation;
        if (openImageOrientation != null) {
            this.rootView.setOrientation(openImageOrientation);
        } else {
            TouchCloseLayout touchCloseLayout = this.rootView;
            OpenImageOrientation openImageOrientation2 = this.orientation;
            OpenImageOrientation openImageOrientation3 = OpenImageOrientation.VERTICAL;
            if (openImageOrientation2 == openImageOrientation3) {
                openImageOrientation3 = OpenImageOrientation.HORIZONTAL;
            }
            touchCloseLayout.setOrientation(openImageOrientation3);
        }
        this.rootView.setViewPager2(this.viewPager);
        this.rootView.setOnTouchCloseListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P() {
        final int intExtra = getIntent().getIntExtra("error_res_id", 0);
        final float floatExtra = getIntent().getFloatExtra("auto_aspect_ratio", 0.0f);
        final boolean booleanExtra = getIntent().getBooleanExtra("disable_click_close", false);
        VideoFragmentCreate videoFragmentCreateN = ImageLoadUtils.z().N(this.f344r);
        ImageFragmentCreate imageFragmentCreateX = ImageLoadUtils.z().x(this.f345s);
        if (videoFragmentCreateN == null) {
            videoFragmentCreateN = OpenImageConfig.getInstance().getVideoFragmentCreate();
        }
        final VideoFragmentCreate videoFragmentCreate = videoFragmentCreateN;
        final ImageFragmentCreate imageFragmentCreate = imageFragmentCreateX == null ? OpenImageConfig.getInstance().getImageFragmentCreate() : imageFragmentCreateX;
        OpenImageFragmentStateAdapter openImageFragmentStateAdapter = new OpenImageFragmentStateAdapter(this, this.viewPager) { // from class: com.flyjingfish.openimagelib.OpenImageActivity.1
            @Override // com.flyjingfish.openimagelib.OpenImageFragmentStateAdapter
            @NonNull
            public Fragment createFragment(int i) {
                BaseImageFragment<? extends View> baseImageFragmentCreateImageFragment;
                OpenImageDetail openImageDetail = this.openImageBeans.get(i);
                if (openImageDetail.getType() == MediaType.VIDEO) {
                    VideoFragmentCreate videoFragmentCreate2 = videoFragmentCreate;
                    if (videoFragmentCreate2 == null) {
                        throw new IllegalArgumentException("请设置视频播放器fragment --> https://github.com/FlyJingFish/OpenImage/wiki");
                    }
                    baseImageFragmentCreateImageFragment = videoFragmentCreate2.createVideoFragment();
                    if (baseImageFragmentCreateImageFragment == null) {
                        throw new IllegalArgumentException(videoFragmentCreate.getClass().getName() + "请重写createVideoFragment");
                    }
                } else {
                    ImageFragmentCreate imageFragmentCreate2 = imageFragmentCreate;
                    baseImageFragmentCreateImageFragment = imageFragmentCreate2 != null ? imageFragmentCreate2.createImageFragment() : new ImageFragment();
                }
                Bundle bundle = new Bundle();
                String str = OpenImageActivity.this.D + openImageDetail;
                bundle.putString("open_data_image", str);
                ImageLoadUtils.z().f0(str, openImageDetail);
                bundle.putInt("show_position", i);
                bundle.putInt("error_res_id", intExtra);
                bundle.putInt("click_position", OpenImageActivity.this.i);
                ShapeImageView.ShapeScaleType shapeScaleType = OpenImageActivity.this.srcScaleType;
                if (shapeScaleType != null) {
                    bundle.putInt("src_scale_type", shapeScaleType.ordinal());
                }
                bundle.putBoolean("disable_click_close", booleanExtra);
                bundle.putString("on_item_click_key", OpenImageActivity.this.f340n);
                bundle.putString("on_item_long_click_key", OpenImageActivity.this.f341o);
                bundle.putString("open_cover_drawable", OpenImageActivity.this.f338l);
                bundle.putFloat("auto_aspect_ratio", floatExtra);
                bundle.putBoolean("none_click_view", OpenImageActivity.this.isNoneClickView());
                bundle.putInt("preloadCount", OpenImageActivity.this.Q);
                bundle.putBoolean("lazyPreload", OpenImageActivity.this.R);
                bundle.putBoolean("bothLoadCover", OpenImageActivity.this.S);
                baseImageFragmentCreateImageFragment.setArguments(bundle);
                return baseImageFragmentCreateImageFragment;
            }
        };
        this.openImageAdapter = openImageFragmentStateAdapter;
        openImageFragmentStateAdapter.k(this.G);
        this.openImageAdapter.j(o());
        this.viewPager.setAdapter(this.openImageAdapter);
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.2
            public void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
            }

            public void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
            }

            public void onPageSelected(int i) {
                OpenImageActivity openImageActivity;
                ImageLoadUtils.OnBackView onBackView;
                super.onPageSelected(i);
                OpenImageActivity openImageActivity2 = OpenImageActivity.this;
                openImageActivity2.h = i;
                if (openImageActivity2.R) {
                    int offscreenPageLimit = openImageActivity2.viewPager.getOffscreenPageLimit();
                    OpenImageActivity openImageActivity3 = OpenImageActivity.this;
                    int i2 = openImageActivity3.Q;
                    if (offscreenPageLimit != i2) {
                        openImageActivity3.viewPager.setOffscreenPageLimit(i2);
                    }
                }
                OpenImageActivity openImageActivity4 = OpenImageActivity.this;
                openImageActivity4.setIndicatorPosition(i, openImageActivity4.o().size());
                OpenImageActivity.this.showMoreView();
                if (OpenImageActivity.this.U && (onBackView = (openImageActivity = OpenImageActivity.this).B) != null) {
                    onBackView.onScrollPos(openImageActivity.o().get(OpenImageActivity.this.h).viewPosition);
                }
                OpenImageActivity openImageActivity5 = OpenImageActivity.this;
                OnSelectMediaListener onSelectMediaListener = openImageActivity5.f352z;
                if (onSelectMediaListener != null) {
                    onSelectMediaListener.onSelect(openImageActivity5.o().get(OpenImageActivity.this.h).openImageUrl, OpenImageActivity.this.h);
                }
                Iterator<OnSelectMediaListener> it = OpenImageActivity.this.f347u.iterator();
                while (it.hasNext()) {
                    it.next().onSelect(OpenImageActivity.this.o().get(OpenImageActivity.this.h).openImageUrl, OpenImageActivity.this.h);
                }
                OpenImageActivity.this.U = true;
                if (OpenImageActivity.this.X != null && OpenImageActivity.this.Z != null) {
                    OpenImageActivity.this.f410a0 = OpenImageActivity.this.o().get(OpenImageActivity.this.h).d();
                    Float f = (Float) OpenImageActivity.this.Z.get(Long.valueOf(OpenImageActivity.this.f410a0));
                    if (f == null) {
                        OpenImageActivity.this.X.setPercent(0.0f);
                    } else {
                        OpenImageActivity.this.X.setPercent(f.floatValue());
                    }
                }
                if (OpenImageActivity.this.viewPager.isUserInputEnabled()) {
                    return;
                }
                OpenImageActivity.this.viewPager.setUserInputEnabled(true);
            }
        });
        this.openImageAdapter.setOnUpdateIndicator(new OpenImageFragmentStateAdapter.OnUpdateIndicator() { // from class: com.flyjingfish.openimagelib.l0
            @Override // com.flyjingfish.openimagelib.OpenImageFragmentStateAdapter.OnUpdateIndicator
            public final void onUpdate() {
                this.a.W();
            }
        });
        if (!this.R) {
            this.viewPager.setOffscreenPageLimit(this.Q);
        }
        this.viewPager.setCurrentItem(this.i, false);
    }

    public final /* synthetic */ void Q(boolean z2) {
        if (z2) {
            downloadMedia();
        }
    }

    public final /* synthetic */ void R(View view) {
        close(false);
    }

    public final /* synthetic */ void S(View view) {
        checkPermissionAndDownload();
    }

    public final /* synthetic */ void T(Boolean bool) {
        close(false);
    }

    public final /* synthetic */ void U(String str) {
        OnSelectMediaListener onSelectMediaListenerE = ImageLoadUtils.z().E(str);
        if (onSelectMediaListenerE != null) {
            this.f347u.add(onSelectMediaListenerE);
            if (this.U && this.h < o().size()) {
                onSelectMediaListenerE.onSelect(o().get(this.h).openImageUrl, this.h);
            }
        }
        this.f348v.add(str);
    }

    public final /* synthetic */ void V(String str) {
        OnSelectMediaListener onSelectMediaListenerE = ImageLoadUtils.z().E(str);
        if (onSelectMediaListenerE != null) {
            this.f347u.remove(onSelectMediaListenerE);
        }
        ImageLoadUtils.z().i(str);
    }

    public final /* synthetic */ void W() {
        K();
        setIndicatorPosition(this.h, o().size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void X() {
        if (this.upperLayerOption == null || getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        UpperLayerFragmentCreate upperLayerFragmentCreateA = this.upperLayerOption.a();
        if (upperLayerFragmentCreateA != null) {
            this.upLayerFragment = upperLayerFragmentCreateA.createLayerFragment();
        }
        if (this.upLayerFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            FrameLayout frameLayout = new FrameLayout(this);
            int i = R.id.open_image_upper_layer_container;
            frameLayout.setId(i);
            Bundle bundleExtra = getIntent().getBundleExtra("upperLayerBundle");
            if (bundleExtra != null) {
                this.upLayerFragment.setArguments(bundleExtra);
            }
            if (this.upperLayerOption.b()) {
                this.flTouchView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            } else {
                this.rootView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            }
            fragmentTransactionBeginTransaction.replace(i, this.upLayerFragment).commitAllowingStateLoss();
        }
    }

    public final /* synthetic */ void Y(int i, int i2) {
        OpenImageIndicatorTextBinding openImageIndicatorTextBinding;
        int i3 = this.g;
        if (i3 != 1) {
            if (i3 != 0 || (openImageIndicatorTextBinding = this.indicatorTextBinding) == null) {
                return;
            }
            openImageIndicatorTextBinding.tvShowPos.setText(String.format(this.textFormat, Integer.valueOf(i2 + 1), Integer.valueOf(i)));
            return;
        }
        ImageIndicatorAdapter imageIndicatorAdapter = this.imageIndicatorAdapter;
        if (imageIndicatorAdapter != null) {
            imageIndicatorAdapter.d(i);
            this.imageIndicatorAdapter.c(i2);
            this.imageIndicatorLayoutManager.scrollToPosition(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        final ImageView imageView;
        BackViewType backViewType;
        Drawable drawable;
        ExitOnBackView.ShareExitViewBean shareExitViewBeanOnBack;
        BackViewType backViewType2 = BackViewType.NO_SHARE;
        ImageLoadUtils.OnBackView onBackView = this.B;
        if (onBackView == null || (shareExitViewBeanOnBack = onBackView.onBack(this.h)) == null) {
            imageView = null;
            backViewType = backViewType2;
        } else {
            backViewType = shareExitViewBeanOnBack.backViewType;
            imageView = shareExitViewBeanOnBack.shareExitView;
        }
        if (backViewType == backViewType2) {
            ViewCompat.setTransitionName(this.viewPager, "");
            setEnterSharedElementCallback(new SharedElementCallback() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.5
                @Override // android.app.SharedElementCallback
                public void onMapSharedElements(List<String> list, Map<String, View> map) {
                    super.onMapSharedElements(list, map);
                    if (list.size() == 0) {
                        return;
                    }
                    list.clear();
                    map.clear();
                }
            });
            return;
        }
        final View viewH = H();
        if (viewH == 0) {
            if (backViewType == BackViewType.SHARE_WECHAT) {
                G(this.viewPager);
            }
            ViewCompat.setTransitionName(this.viewPager, "open_image_share_view" + this.h);
            setEnterSharedElementCallback(new SharedElementCallback() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.7
                @Override // android.app.SharedElementCallback
                public void onMapSharedElements(List<String> list, Map<String, View> map) {
                    super.onMapSharedElements(list, map);
                    if (list.size() == 0) {
                        return;
                    }
                    map.put("open_image_share_view" + OpenImageActivity.this.h, OpenImageActivity.this.viewPager);
                }
            });
            return;
        }
        ViewCompat.setTransitionName(this.viewPager, "");
        ViewCompat.setTransitionName(viewH, "open_image_share_view" + this.h);
        if (backViewType == BackViewType.SHARE_WECHAT) {
            G(viewH);
        }
        if (viewH instanceof PhotoView) {
            PhotoView photoView = (PhotoView) viewH;
            if ((photoView.getSrcScaleType() == ShapeImageView.ShapeScaleType.CENTER || photoView.getSrcScaleType() == ShapeImageView.ShapeScaleType.CENTER_INSIDE) && imageView != null && (drawable = imageView.getDrawable()) != null) {
                photoView.setExitDrawableWidthHeight(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
        }
        setEnterSharedElementCallback(new SharedElementCallback() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.6
            @Override // android.app.SharedElementCallback
            public void onMapSharedElements(List<String> list, Map<String, View> map) {
                super.onMapSharedElements(list, map);
                if (list.size() == 0) {
                    return;
                }
                int width = imageView.getWidth();
                int height = imageView.getHeight();
                Object obj = imageView;
                if ((obj instanceof ShapeImageView) && (viewH instanceof PhotoView)) {
                    ShapeImageView.ShapeScaleType shapeScaleType = ((ShapeImageView) obj).getShapeScaleType();
                    ((PhotoView) viewH).setSrcScaleType(shapeScaleType);
                    if (shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP || OpenImageActivity.this.srcScaleType == ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP) {
                        ((PhotoView) viewH).setAutoCropHeightWidthRatio(((ShapeImageView) imageView).getAutoCropHeightWidthRatio());
                    }
                    if (((ShapeImageView) imageView).getShapeType() == ShapeImageView.ShapeType.OVAL && width == height) {
                        ((PhotoView) viewH).setShapeType(ShapeImageView.ShapeType.RECTANGLE);
                        PhotoView photoView2 = (PhotoView) viewH;
                        float f = width / 2;
                        float f2 = OpenImageActivity.this.E;
                        photoView2.setRadius((int) (f / f2), (int) (f / f2), (int) (f / f2), (int) (f / f2));
                        PhotoView photoView3 = (PhotoView) viewH;
                        float f3 = OpenImageActivity.this.E;
                        photoView3.setRelativeRadius((int) (f / f3), (int) (f / f3), (int) (f / f3), (int) (f / f3));
                    } else {
                        ((PhotoView) viewH).setShapeType(((ShapeImageView) imageView).getShapeType());
                        ((PhotoView) viewH).setRadius((int) (((int) ((ShapeImageView) imageView).getLeftTopRadius()) / OpenImageActivity.this.E), (int) (((int) ((ShapeImageView) imageView).getRightTopRadius()) / OpenImageActivity.this.E), (int) (((int) ((ShapeImageView) imageView).getRightBottomRadius()) / OpenImageActivity.this.E), (int) (((int) ((ShapeImageView) imageView).getLeftBottomRadius()) / OpenImageActivity.this.E));
                        ((PhotoView) viewH).setRelativeRadius((int) (((int) ((ShapeImageView) imageView).getStartTopRadius()) / OpenImageActivity.this.E), (int) (((int) ((ShapeImageView) imageView).getEndTopRadius()) / OpenImageActivity.this.E), (int) (((int) ((ShapeImageView) imageView).getEndBottomRadius()) / OpenImageActivity.this.E), (int) (((int) ((ShapeImageView) imageView).getStartBottomRadius()) / OpenImageActivity.this.E));
                    }
                } else {
                    ImageShapeParams imageShapeParams = OpenImageActivity.this.F;
                    if (imageShapeParams != null) {
                        Object obj2 = viewH;
                        if (obj2 instanceof PhotoView) {
                            if (imageShapeParams.shapeType == ImageShapeType.OVAL) {
                                if (width == height) {
                                    ((PhotoView) obj2).setShapeType(ShapeImageView.ShapeType.RECTANGLE);
                                    PhotoView photoView4 = (PhotoView) viewH;
                                    float f4 = width / 2;
                                    float f5 = OpenImageActivity.this.E;
                                    photoView4.setRadius((int) (f4 / f5), (int) (f4 / f5), (int) (f4 / f5), (int) (f4 / f5));
                                } else {
                                    ((PhotoView) obj2).setShapeType(ShapeImageView.ShapeType.OVAL);
                                }
                            } else if (imageShapeParams.rectangleConnerRadius != null) {
                                ((PhotoView) obj2).setShapeType(ShapeImageView.ShapeType.RECTANGLE);
                                PhotoView photoView5 = (PhotoView) viewH;
                                OpenImageActivity openImageActivity = OpenImageActivity.this;
                                RectangleConnerRadius rectangleConnerRadius = openImageActivity.F.rectangleConnerRadius;
                                float f6 = rectangleConnerRadius.leftTopRadius;
                                float f7 = openImageActivity.E;
                                photoView5.setRadius((int) (f6 / f7), (int) (rectangleConnerRadius.rightTopRadius / f7), (int) (rectangleConnerRadius.rightBottomRadius / f7), (int) (rectangleConnerRadius.leftBottomRadius / f7));
                            }
                        }
                    }
                }
                Object obj3 = viewH;
                if (obj3 instanceof PhotoView) {
                    ((PhotoView) obj3).setStartWidth(width);
                    ((PhotoView) viewH).setStartHeight(height);
                }
                map.put("open_image_share_view" + OpenImageActivity.this.h, viewH);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(FrameLayout.LayoutParams layoutParams, int i) {
        int iF = AttrsUtils.f(this, i, R.attr.openImage_indicator_gravity);
        int iC = (int) AttrsUtils.c(this, i, R.attr.openImage_indicator_marginTop);
        int iC2 = (int) AttrsUtils.c(this, i, R.attr.openImage_indicator_marginBottom);
        int iC3 = (int) AttrsUtils.c(this, i, R.attr.openImage_indicator_marginLeft);
        int iC4 = (int) AttrsUtils.c(this, i, R.attr.openImage_indicator_marginRight);
        int iC5 = (int) AttrsUtils.c(this, i, R.attr.openImage_indicator_marginStart);
        int iC6 = (int) AttrsUtils.c(this, i, R.attr.openImage_indicator_marginEnd);
        layoutParams.bottomMargin = iC2;
        layoutParams.topMargin = iC + ScreenUtils.getStatusBarHeight(this);
        layoutParams.leftMargin = iC3;
        layoutParams.rightMargin = iC4;
        layoutParams.setMarginStart(iC5);
        layoutParams.setMarginEnd(iC6);
        if (iF != 0) {
            layoutParams.gravity = iF;
            return;
        }
        if (this.orientation == OpenImageOrientation.VERTICAL) {
            layoutParams.gravity = 8388629;
            if (iC6 == 0) {
                iC6 = (int) ScreenUtils.dp2px(this, 14.0f);
            }
            layoutParams.setMarginEnd(iC6);
            return;
        }
        layoutParams.gravity = 81;
        if (iC2 == 0) {
            iC2 = (int) ScreenUtils.dp2px(this, 14.0f);
        }
        layoutParams.bottomMargin = iC2;
    }

    public final void b0() {
        ViewCompat.setTransitionName(this.viewPager, "open_image_share_view" + this.i);
    }

    public boolean canFragmentBack() {
        BaseInnerFragment baseInnerFragment = this.upLayerFragment;
        boolean zOnKeyBackDown = baseInnerFragment != null ? baseInnerFragment.onKeyBackDown() : true;
        Fragment currentFragment = getCurrentFragment();
        return zOnKeyBackDown && (currentFragment instanceof BaseInnerFragment ? ((BaseInnerFragment) currentFragment).onKeyBackDown() : true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void checkPermissionAndDownload() {
        OnPermissionsInterceptListener onPermissionsInterceptListenerJ = ImageLoadUtils.z().J(this.k);
        if (onPermissionsInterceptListenerJ != null ? onPermissionsInterceptListenerJ.hasPermissions(this, PermissionConfig.a()) : PermissionChecker.e(this)) {
            downloadMedia();
            return;
        }
        String[] strArrA = PermissionConfig.a();
        if (onPermissionsInterceptListenerJ != null) {
            onPermissionsInterceptListenerJ.requestPermission(this, strArrA, new OnRequestPermissionListener() { // from class: com.flyjingfish.openimagelib.m0
                @Override // com.flyjingfish.openimagelib.listener.OnRequestPermissionListener
                public final void onCall(boolean z2) {
                    this.a.Q(z2);
                }
            });
        } else {
            ActivityCompat.requestPermissions(this, strArrA, 101);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void close(boolean z2) {
        if (isNoneClickView()) {
            ImageLoadUtils.OnBackView onBackView = this.B;
            if (onBackView != null) {
                onBackView.onBack(this.h);
            }
            finishAfterTransition();
            return;
        }
        if (this.V) {
            return;
        }
        ImageLoadUtils.OnBackView onBackView2 = this.B;
        if (onBackView2 != null) {
            onBackView2.onTouchClose(z2);
        }
        touchHideMoreView();
        Z();
        this.f351y.onCanLayoutLiveData.setValue(Boolean.FALSE);
        if (z2 || this.fontStyle != BaseActivity.FontStyle.FULL_SCREEN) {
            finishAfterTransition();
        } else {
            StatusBarHelper.cancelFullScreen(this);
            this.f350x.postDelayed(new Runnable() { // from class: com.flyjingfish.openimagelib.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.finishAfterTransition();
                }
            }, 100L);
        }
        this.V = true;
    }

    public void downloadMedia() {
        if (this.h >= o().size()) {
            return;
        }
        final OpenImageDetail openImageDetail = o().get(this.h);
        if (OpenImageConfig.getInstance().getDownloadMediaHelper() == null) {
            if (ImageLoadUtils.z().O()) {
                throw new IllegalArgumentException("DownloadMediaHelper 不可为null 请调用 OpenImageConfig 的 setDownloadMediaHelper 来设置");
            }
            return;
        }
        if (this.W == null) {
            this.W = new ArrayList();
        }
        if (this.W.contains(openImageDetail)) {
            return;
        }
        final long jD = openImageDetail.d();
        this.W.add(openImageDetail);
        NetworkHelper.INSTANCE.e(this, this, openImageDetail, new OnDownloadMediaListener() { // from class: com.flyjingfish.openimagelib.OpenImageActivity.3
            public boolean a;
            public boolean b;

            /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.flyjingfish.openimagelib.BaseActivity, com.flyjingfish.openimagelib.OpenImageActivity] */
            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadFailed() {
                OpenImageActivity openImageActivity = OpenImageActivity.this;
                if (openImageActivity.downloadToast && !TextUtils.isEmpty(openImageActivity.errorToast)) {
                    ?? r0 = OpenImageActivity.this;
                    Toast.makeText((Context) r0, r0.errorToast, 0).show();
                }
                OpenImageActivity.this.W.remove(openImageDetail);
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadProgress(int i) {
                float f = i / 100.0f;
                OpenImageActivity.this.Z.put(Long.valueOf(jD), Float.valueOf(f));
                if (OpenImageActivity.this.X != null && this.a && jD == OpenImageActivity.this.f410a0) {
                    OpenImageActivity.this.X.setPercent(f);
                }
            }

            /* JADX WARN: Type inference failed for: r3v6, types: [android.content.Context, com.flyjingfish.openimagelib.BaseActivity, com.flyjingfish.openimagelib.OpenImageActivity] */
            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadStart(boolean z2) {
                this.a = z2;
                OpenImageActivity openImageActivity = OpenImageActivity.this;
                if (openImageActivity.downloadToast && !TextUtils.isEmpty(openImageActivity.startToast) && !this.b) {
                    ?? r3 = OpenImageActivity.this;
                    Toast.makeText((Context) r3, r3.startToast, 0).show();
                }
                this.b = true;
            }

            /* JADX WARN: Type inference failed for: r5v11, types: [android.content.Context, com.flyjingfish.openimagelib.BaseActivity, com.flyjingfish.openimagelib.OpenImageActivity] */
            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadSuccess(String str) {
                OpenImageActivity openImageActivity = OpenImageActivity.this;
                if (openImageActivity.downloadToast && !TextUtils.isEmpty(openImageActivity.successToast)) {
                    try {
                        Toast.makeText((Context) OpenImageActivity.this, (CharSequence) String.format(OpenImageActivity.this.successToast, str), 0).show();
                    } catch (Throwable unused) {
                        ?? r5 = OpenImageActivity.this;
                        Toast.makeText((Context) r5, r5.successToast, 0).show();
                    }
                }
                if (OpenImageActivity.this.X != null && jD == OpenImageActivity.this.f410a0) {
                    OpenImageActivity.this.X.setPercent(0.0f);
                }
                OpenImageActivity.this.W.remove(openImageDetail);
                OpenImageActivity.this.Z.remove(Long.valueOf(jD));
            }
        });
    }

    @Override // com.flyjingfish.openimagelib.BaseActivity
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.flyjingfish.openimagelib.BaseActivity
    public /* bridge */ /* synthetic */ void finishAfterTransition() {
        super.finishAfterTransition();
    }

    public abstract View getBgView();

    public abstract View getContentView();

    public abstract TouchCloseLayout getTouchCloseLayout();

    public abstract ViewPager2 getViewPager2();

    public abstract FrameLayout getViewPager2Container();

    /* JADX WARN: Multi-variable type inference failed */
    public void initMoreView() {
        if (this.f342p != null) {
            List<MoreViewOption> listA = ImageLoadUtils.z().A(this.f342p);
            for (MoreViewOption moreViewOption : listA) {
                View viewE = null;
                if (moreViewOption != null && moreViewOption.f() == 1) {
                    viewE = LayoutInflater.from(this).inflate(moreViewOption.b(), (ViewGroup) null, false);
                }
                if (moreViewOption != null && moreViewOption.f() == 2) {
                    viewE = moreViewOption.e();
                }
                if (viewE != null) {
                    if (moreViewOption.g()) {
                        this.flTouchView.addView(viewE, moreViewOption.a());
                    } else {
                        this.rootView.addView(viewE, moreViewOption.a());
                    }
                    OnLoadViewFinishListener onLoadViewFinishListenerD = moreViewOption.d();
                    if (onLoadViewFinishListenerD != null) {
                        onLoadViewFinishListenerD.onLoadViewFinish(viewE);
                    }
                    moreViewOption.h(viewE);
                    viewE.setVisibility(8);
                }
            }
            this.f349w.addAll(listA);
        }
    }

    @Override // com.flyjingfish.openimagelib.BaseActivity
    public /* bridge */ /* synthetic */ boolean isNoneClickView() {
        return super.isNoneClickView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flyjingfish.openimagelib.BaseActivity
    public void onCreate(@Nullable Bundle bundle) {
        getWindow().requestFeature(12);
        getWindow().requestFeature(13);
        getWindow().setAllowEnterTransitionOverlap(true);
        L();
        M();
        boolean intent = parseIntent();
        if (!intent) {
            N();
        }
        super.onCreate(bundle);
        if (intent) {
            return;
        }
        setContentView(this.contentView);
        initMoreView();
        J();
        I();
        P();
        O();
        if (isNoneClickView()) {
            onShareTransitionEnd();
        } else {
            b0();
            F();
        }
    }

    @Override // com.flyjingfish.openimagelib.BaseActivity
    public void onDestroy() {
        super.onDestroy();
        this.h = 0;
        this.f350x.removeCallbacksAndMessages(null);
        ImageLoadUtils.z().k(this.j);
        ImageLoadUtils.z().p(this.k);
        ImageLoadUtils.z().c(this.f338l);
        ImageLoadUtils.z().d(this.f338l);
        ImageLoadUtils.z().q(this.f338l);
        ImageLoadUtils.z().o(this.f339m);
        ImageLoadUtils.z().i(this.f340n);
        ImageLoadUtils.z().j(this.f341o);
        ImageLoadUtils.z().g(this.f342p);
        ImageLoadUtils.z().h(this.f343q);
        ImageLoadUtils.z().f(this.f345s);
        ImageLoadUtils.z().s(this.f344r);
        ImageLoadUtils.z().r(this.f346t);
        ObjectAnimator objectAnimator = this.A;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        Iterator<String> it = this.f348v.iterator();
        while (it.hasNext()) {
            ImageLoadUtils.z().k(it.next());
        }
        this.f348v.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
    public void onEndTouch() {
        ImageLoadUtils.OnBackView onBackView = this.B;
        if (onBackView != null) {
            onBackView.onEndTouchScale(this.h);
        }
        if (this.fontStyle == BaseActivity.FontStyle.FULL_SCREEN) {
            StatusBarHelper.setFullScreen(this);
        }
        showMoreView();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (!canFragmentBack()) {
            return true;
        }
        close(false);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 101) {
            String[] strArrA = PermissionConfig.a();
            int i2 = 0;
            for (int i3 : iArr) {
                if (i3 == 0) {
                    i2++;
                }
            }
            if (i2 == strArrA.length) {
                downloadMedia();
            } else {
                if (TextUtils.isEmpty(this.requestWriteExternalStoragePermissionsFail)) {
                    return;
                }
                Toast.makeText((Context) this, (CharSequence) this.requestWriteExternalStoragePermissionsFail, 0).show();
            }
        }
    }

    public void onShareTransitionEnd() {
        this.f351y.transitionEndLiveData.setValue(Boolean.TRUE);
        this.f350x.post(new Runnable() { // from class: com.flyjingfish.openimagelib.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.X();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
    public void onStartTouch() {
        ImageLoadUtils.OnBackView onBackView = this.B;
        if (onBackView != null) {
            onBackView.onStartTouchScale(this.h);
        }
        if (this.fontStyle == BaseActivity.FontStyle.FULL_SCREEN) {
            StatusBarHelper.cancelFullScreen(this);
        }
        touchHideMoreView();
    }

    @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
    public void onTouchClose(float f) {
        this.E = f;
        this.f351y.onTouchCloseLiveData.setValue(Float.valueOf(f));
        close(true);
    }

    @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
    public void onTouchScale(float f) {
        this.f351y.onTouchScaleLiveData.setValue(Float.valueOf(f));
    }

    public void setIndicatorPosition(final int i, final int i2) {
        this.i = i;
        this.T.d = i;
        this.f350x.post(new Runnable() { // from class: com.flyjingfish.openimagelib.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y(i2, i);
            }
        });
    }

    public void showMoreView() {
        MoreViewShowType moreViewShowType;
        MoreViewShowType moreViewShowType2;
        MoreViewShowType moreViewShowType3;
        MoreViewShowType moreViewShowType4;
        View view;
        UpperLayerOption upperLayerOption;
        if (this.h >= o().size()) {
            return;
        }
        MediaType type = o().get(this.h).getType();
        if (this.f349w.size() > 0) {
            for (MoreViewOption moreViewOption : this.f349w) {
                MoreViewShowType moreViewShowTypeC = moreViewOption.c();
                if (type == MediaType.IMAGE && (moreViewShowTypeC == MoreViewShowType.IMAGE || moreViewShowTypeC == MoreViewShowType.BOTH)) {
                    moreViewOption.e().setVisibility(0);
                } else if (type == MediaType.VIDEO && (moreViewShowTypeC == MoreViewShowType.VIDEO || moreViewShowTypeC == MoreViewShowType.BOTH)) {
                    moreViewOption.e().setVisibility(0);
                } else {
                    moreViewOption.e().setVisibility(8);
                }
            }
        }
        BaseInnerFragment baseInnerFragment = this.upLayerFragment;
        if (baseInnerFragment != null && (view = baseInnerFragment.getView()) != null && (upperLayerOption = this.upperLayerOption) != null && upperLayerOption.c()) {
            view.setVisibility(0);
        }
        View view2 = this.I;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        AppCompatImageView appCompatImageView = this.X;
        if (appCompatImageView != null) {
            if ((type == MediaType.IMAGE && ((moreViewShowType4 = this.N) == MoreViewShowType.IMAGE || moreViewShowType4 == MoreViewShowType.BOTH)) || (type == MediaType.VIDEO && ((moreViewShowType3 = this.N) == MoreViewShowType.VIDEO || moreViewShowType3 == MoreViewShowType.BOTH))) {
                appCompatImageView.setVisibility(0);
            } else {
                appCompatImageView.setVisibility(8);
            }
        }
        AppCompatImageView appCompatImageView2 = this.Y;
        if (appCompatImageView2 != null) {
            if ((type == MediaType.IMAGE && ((moreViewShowType2 = this.O) == MoreViewShowType.IMAGE || moreViewShowType2 == MoreViewShowType.BOTH)) || (type == MediaType.VIDEO && ((moreViewShowType = this.O) == MoreViewShowType.VIDEO || moreViewShowType == MoreViewShowType.BOTH))) {
                appCompatImageView2.setVisibility(0);
            } else {
                appCompatImageView2.setVisibility(8);
            }
        }
    }

    public void touchHideMoreView() {
        View view;
        UpperLayerOption upperLayerOption;
        if (this.h >= o().size()) {
            return;
        }
        MediaType type = o().get(this.h).getType();
        if (this.f349w.size() > 0) {
            for (MoreViewOption moreViewOption : this.f349w) {
                MoreViewShowType moreViewShowTypeC = moreViewOption.c();
                if (type == MediaType.IMAGE && ((moreViewShowTypeC == MoreViewShowType.IMAGE || moreViewShowTypeC == MoreViewShowType.BOTH) && !moreViewOption.g())) {
                    moreViewOption.e().setVisibility(8);
                } else if (type != MediaType.VIDEO || (!(moreViewShowTypeC == MoreViewShowType.VIDEO || moreViewShowTypeC == MoreViewShowType.BOTH) || moreViewOption.g())) {
                    moreViewOption.e().setVisibility(0);
                } else {
                    moreViewOption.e().setVisibility(8);
                }
            }
        }
        BaseInnerFragment baseInnerFragment = this.upLayerFragment;
        if (baseInnerFragment != null && (view = baseInnerFragment.getView()) != null && (upperLayerOption = this.upperLayerOption) != null && upperLayerOption.c()) {
            view.setVisibility(8);
        }
        View view2 = this.I;
        if (view2 != null && this.H) {
            view2.setVisibility(8);
        }
        AppCompatImageView appCompatImageView = this.X;
        if (appCompatImageView != null && this.L) {
            appCompatImageView.setVisibility(8);
        }
        AppCompatImageView appCompatImageView2 = this.Y;
        if (appCompatImageView2 == null || !this.M) {
            return;
        }
        appCompatImageView2.setVisibility(8);
    }
}
