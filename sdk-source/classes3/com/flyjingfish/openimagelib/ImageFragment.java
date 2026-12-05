package com.flyjingfish.openimagelib;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.flyjingfish.openimagelib.databinding.OpenImageFragmentImageBinding;
import com.flyjingfish.openimagelib.photoview.PhotoView;
import com.flyjingfish.openimagelib.widget.LoadingView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ImageFragment extends BaseImageFragment<LoadingView> {
    public OpenImageFragmentImageBinding B;

    @Override // com.flyjingfish.openimagelib.BaseImageFragment
    public View getItemClickableView() {
        return this.B.photoView;
    }

    @Override // com.flyjingfish.openimagelib.BaseImageFragment
    public PhotoView getPhotoView() {
        return this.B.photoView;
    }

    @Override // com.flyjingfish.openimagelib.BaseImageFragment
    public PhotoView getSmallCoverImageView() {
        return this.B.ivCoverFg;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        OpenImageFragmentImageBinding openImageFragmentImageBindingInflate = OpenImageFragmentImageBinding.inflate(layoutInflater, viewGroup, false);
        this.B = openImageFragmentImageBindingInflate;
        return openImageFragmentImageBindingInflate.getRoot();
    }

    @Override // com.flyjingfish.openimagelib.BaseImageFragment
    public LoadingView getLoadingView() {
        return this.B.loadingView;
    }

    @Override // com.flyjingfish.openimagelib.BaseImageFragment
    public void loadImageFinish(boolean z2) {
    }
}
