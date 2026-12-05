package com.flyjingfish.openimagelib;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ExitOnBackView implements ImageLoadUtils.OnBackView {
    public final float a;
    public final int b;
    protected boolean isTouchClose;
    protected View transitionView;

    public static class ShareExitViewBean {
        protected BackViewType backViewType;
        protected boolean isClipSrcImageView = true;
        protected ImageView shareExitView;

        public ShareExitViewBean(BackViewType backViewType, ImageView imageView) {
            this.backViewType = backViewType;
            this.shareExitView = imageView;
        }
    }

    public ExitOnBackView(View view) {
        this.transitionView = view;
        if (view != null) {
            this.a = view.getAlpha();
            this.b = view.getVisibility();
        } else {
            this.a = 1.0f;
            this.b = 0;
        }
    }

    @Override // com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
    public ShareExitViewBean onBack(int i) {
        return new ShareExitViewBean(BackViewType.NO_SHARE, null);
    }

    @Override // com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
    public void onStartTouchScale(int i) {
        View view = this.transitionView;
        if (view != null) {
            view.setVisibility(this.b);
            this.transitionView.setAlpha(this.a);
        }
    }

    @Override // com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
    public void onTouchClose(boolean z2) {
        this.isTouchClose = z2;
    }

    @Override // com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
    public void onEndTouchScale(int i) {
    }

    @Override // com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
    public void onScrollPos(int i) {
    }
}
