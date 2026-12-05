package com.flyjingfish.openimagelib;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.listener.OnDownloadMediaListener;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
abstract class BaseFragment extends BaseInnerFragment {
    public boolean A;
    protected long beanId;
    public OpenImageDetail g;
    public int h;
    public int i;
    protected boolean isTransitionEnd;
    public PhotosViewModel j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f353l;
    protected boolean lazyPreload;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f355n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f356o;

    @Nullable
    protected OpenImageUrl openImageUrl;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Drawable f358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f362u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ShapeImageView.ShapeScaleType f364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public AnimatorSet f365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f366y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f367z;
    public Handler k = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f363v = true;

    public void checkPermissionAndDownloadCurrent(OnDownloadMediaListener onDownloadMediaListener, @Nullable String str) {
        checkPermissionAndDownload(this.openImageUrl, onDownloadMediaListener, str);
    }

    public void downloadCurrentMedia(OnDownloadMediaListener onDownloadMediaListener) {
        downloadMedia(this.openImageUrl, onDownloadMediaListener);
    }

    public abstract View getExitImageView();

    public int getShowPosition() {
        return this.h;
    }

    @Override // com.flyjingfish.openimagelib.BaseInnerFragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        OpenFragmentDataViewModel openFragmentDataViewModel = new ViewModelProvider(this).get(OpenFragmentDataViewModel.class);
        OpenFragmentData openFragmentData = (OpenFragmentData) openFragmentDataViewModel.openDataMutableLiveData.getValue();
        if (openFragmentData == null) {
            openFragmentData = new OpenFragmentData();
            openFragmentData.c(this);
            if (openFragmentData.b()) {
                return;
            }
            openFragmentData.c(null);
            openFragmentDataViewModel.openDataMutableLiveData.setValue(openFragmentData);
        }
        this.f360s = openFragmentData.k;
        this.g = openFragmentData.a;
        this.openImageUrl = openFragmentData.b;
        this.h = openFragmentData.c;
        this.i = openFragmentData.d;
        this.f364w = openFragmentData.f401l;
        this.f355n = openFragmentData.f;
        this.f354m = openFragmentData.e;
        this.onItemClickListeners.addAll(openFragmentData.f407r);
        this.onItemLongClickListeners.addAll(openFragmentData.f408s);
        this.f356o = openFragmentData.g;
        this.f357p = openFragmentData.h;
        this.f358q = openFragmentData.i;
        this.f366y = openFragmentData.f402m;
        this.f359r = openFragmentData.j;
        this.f367z = openFragmentData.f404o;
        this.lazyPreload = openFragmentData.f405p;
        this.A = openFragmentData.f406q;
        this.beanId = openFragmentData.f403n;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.flyjingfish.openimagelib.BaseInnerFragment
    public void onDestroyView() {
        super.onDestroyView();
        AnimatorSet animatorSet = this.f365x;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f365x.cancel();
        }
        this.f356o = null;
        this.k.removeCallbacksAndMessages(null);
    }

    @Override // com.flyjingfish.openimagelib.BaseInnerFragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        PhotosViewModel photosViewModel = new ViewModelProvider(requireActivity()).get(PhotosViewModel.class);
        this.j = photosViewModel;
        photosViewModel.transitionEndLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.a
            public final void onChanged(Object obj) {
                this.a.y((Boolean) obj);
            }
        });
    }

    public void setTransitionEndListener(@NonNull final Observer<Boolean> observer) {
        this.j.transitionEndLiveData.observe(getViewLifecycleOwner(), new Observer<Boolean>() { // from class: com.flyjingfish.openimagelib.BaseFragment.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Boolean bool) {
                BaseFragment.this.j.transitionEndLiveData.removeObserver(this);
                observer.onChanged(bool);
            }
        });
    }

    public boolean w() {
        return x() && !this.isTransitionEnd;
    }

    public boolean x() {
        return this.h == this.i;
    }

    public final /* synthetic */ void y(Boolean bool) {
        if (bool.booleanValue()) {
            this.isTransitionEnd = true;
            onTransitionEnd();
        }
    }

    public void onTransitionEnd() {
    }
}
