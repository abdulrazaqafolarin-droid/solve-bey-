package com.flyjingfish.openimagelib;

import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.databinding.OpenImageActivityViewpagerBinding;
import com.flyjingfish.openimagelib.widget.TouchCloseLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class StandardOpenImageActivity extends OpenImageActivity implements TouchCloseLayout.OnTouchCloseListener {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public OpenImageActivityViewpagerBinding f423b0;

    @Override // com.flyjingfish.openimagelib.OpenImageActivity
    public View getBgView() {
        return this.f423b0.vBg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flyjingfish.openimagelib.OpenImageActivity
    public View getContentView() {
        OpenImageActivityViewpagerBinding openImageActivityViewpagerBindingInflate = OpenImageActivityViewpagerBinding.inflate(getLayoutInflater());
        this.f423b0 = openImageActivityViewpagerBindingInflate;
        return openImageActivityViewpagerBindingInflate.getRoot();
    }

    @Override // com.flyjingfish.openimagelib.OpenImageActivity
    public TouchCloseLayout getTouchCloseLayout() {
        return this.f423b0.getRoot();
    }

    @Override // com.flyjingfish.openimagelib.OpenImageActivity
    public ViewPager2 getViewPager2() {
        return this.f423b0.viewPager;
    }

    @Override // com.flyjingfish.openimagelib.OpenImageActivity
    public FrameLayout getViewPager2Container() {
        return this.f423b0.flTouchView;
    }
}
