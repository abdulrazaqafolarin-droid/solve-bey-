package com.flyjingfish.openimagelib;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.beans.ClickViewParam;
import com.flyjingfish.openimagelib.beans.CloseParams;
import com.flyjingfish.openimagelib.beans.DownloadParams;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.listener.LayoutManagerFindVisiblePosition;
import com.flyjingfish.openimagelib.listener.OnExitListener;
import com.flyjingfish.openimagelib.listener.OnPermissionsInterceptListener;
import com.flyjingfish.openimagelib.listener.OnUpdateViewListener;
import com.flyjingfish.openimagelib.listener.SourceImageViewGet;
import com.flyjingfish.openimagelib.listener.SourceImageViewIdGet;
import com.flyjingfish.openimagelib.utils.ActivityCompatHelper;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class OpenImage4Params {
    protected AbsListView absListView;
    protected boolean autoSetScaleType;
    protected String backViewKey;
    protected int clickDataPosition;
    protected List<ClickViewParam> clickViewParams;
    protected int clickViewPosition;
    protected CloseParams closeParams;
    protected Context context;
    protected String contextKey;
    protected Boolean disableClickClose;
    protected Boolean disableTouchClose;
    protected DownloadParams downloadParams;
    protected String drawableKey;
    protected int errorResId;
    protected String imageFragmentCreateKey;
    protected ImageShapeParams imageShapeParams;
    protected List<ImageView> imageViews;
    protected boolean isStartActivity;
    protected LayoutManagerFindVisiblePosition layoutManagerFindVisiblePosition;
    protected int leftRightShowWidthDp;
    protected LifecycleOwner lifecycleOwner;
    protected String moreViewOptionKey;
    protected OnExitListener onExitListener;
    protected String onItemClickListenerKey;
    protected String onItemLongClickListenerKey;
    protected OnPermissionsInterceptListener onPermissionsInterceptListener;
    protected String onSelectKey;
    protected OnUpdateViewListener onUpdateViewListener;
    protected Bundle openImageActivityClsBundle;
    protected String openImageActivityClsBundleKey;
    protected int openImageStyle;
    protected long openPageAnimTimeMs;
    protected String pageTransformersKey;
    protected View parentParamsView;
    protected RecyclerView recyclerView;
    protected boolean showClose;
    protected boolean showDownload;
    protected SourceImageViewGet<OpenImageUrl> sourceImageViewGet;
    protected SourceImageViewIdGet<OpenImageUrl> sourceImageViewIdGet;
    protected ImageView.ScaleType srcImageViewScaleType;
    protected ShapeImageView.ShapeScaleType srcImageViewShapeScaleType;
    protected SrcViewType srcViewType;
    protected Bundle upperLayerBundle;
    protected String upperLayerFragmentCreateKey;
    protected String videoFragmentCreateKey;
    protected ViewPager viewPager;
    protected ViewPager2 viewPager2;
    protected final List<OpenImageUrl> openImageUrls = new ArrayList();
    protected final HashSet<Integer> srcImageWidthCache = new HashSet<>();
    protected final HashSet<Integer> srcImageHeightCache = new HashSet<>();
    protected final HashSet<Integer> srcVideoWidthCache = new HashSet<>();
    protected final HashSet<Integer> srcVideoHeightCache = new HashSet<>();
    protected boolean isAutoScrollScanPosition = false;
    protected boolean wechatExitFillInEffect = false;
    protected boolean showSrcImageView = true;
    protected final List<MoreViewOption> moreViewOptions = new ArrayList();
    protected volatile boolean isMapShareView = true;
    protected Class<?> openImageActivityCls = StandardOpenImageActivity.class;
    protected boolean isNoneClickView = false;
    protected boolean isCallShow = false;
    protected int preloadCount = OpenImageConfig.getInstance().getPreloadCount();
    protected boolean lazyPreload = OpenImageConfig.getInstance().isLazyPreload();
    public boolean a = false;
    protected boolean bothLoadCover = OpenImageConfig.getInstance().isBothLoadCover();

    public class ExitOnBackView4ListView extends ExitOnBackView {
        public final ArrayList<OpenImageDetail> c;
        protected View showCurrentView;
        protected Float showCurrentViewStartAlpha;

        public ExitOnBackView4ListView(View view, ArrayList<OpenImageDetail> arrayList) {
            super(view);
            this.c = arrayList;
        }

        public final boolean a() {
            OpenImage4Params openImage4Params = OpenImage4Params.this;
            SrcViewType srcViewType = openImage4Params.srcViewType;
            if (srcViewType == SrcViewType.RV) {
                RecyclerView recyclerView = openImage4Params.recyclerView;
                return recyclerView != null && recyclerView.isAttachedToWindow();
            }
            if (srcViewType == SrcViewType.AB_LIST) {
                AbsListView absListView = openImage4Params.absListView;
                return absListView != null && absListView.isAttachedToWindow();
            }
            if (srcViewType == SrcViewType.VP2) {
                ViewPager2 viewPager2 = openImage4Params.viewPager2;
                return viewPager2 != null && viewPager2.isAttachedToWindow();
            }
            if (srcViewType == SrcViewType.VP) {
                ViewPager viewPager = openImage4Params.viewPager;
                return viewPager != null && viewPager.isAttachedToWindow();
            }
            if (srcViewType != SrcViewType.IV) {
                return false;
            }
            List<ImageView> list = openImage4Params.imageViews;
            return list != null && list.size() > 0;
        }

        public final ExitOnBackView.ShareExitViewBean b(int i) {
            ExitOnBackView.ShareExitViewBean shareExitViewBean;
            ImageView imageView;
            ImageView imageView2;
            ExitOnBackView.ShareExitViewBean shareExitViewBean2;
            ImageView imageView3;
            ExitOnBackView.ShareExitViewBean shareExitViewBean3;
            ImageView imageView4 = null;
            if (ActivityCompatHelper.getActivity(OpenImage4Params.this.context) != null && a()) {
                OpenImage4Params openImage4Params = OpenImage4Params.this;
                SrcViewType srcViewType = openImage4Params.srcViewType;
                if (srcViewType != SrcViewType.RV && srcViewType != SrcViewType.AB_LIST && srcViewType != SrcViewType.VP2) {
                    if (srcViewType != SrcViewType.VP) {
                        ImageView imageView5 = i < openImage4Params.imageViews.size() ? OpenImage4Params.this.imageViews.get(i) : null;
                        if (imageView5 == null || !imageView5.isAttachedToWindow()) {
                            shareExitViewBean2 = null;
                        } else {
                            OpenImage4Params.this.autoSetScaleType(imageView5);
                            imageView4 = imageView5;
                            shareExitViewBean2 = new ExitOnBackView.ShareExitViewBean(BackViewType.SHARE_NORMAL, imageView5);
                        }
                        if (imageView4 != null) {
                            return shareExitViewBean2;
                        }
                        OpenImage4Params openImage4Params2 = OpenImage4Params.this;
                        if (!openImage4Params2.wechatExitFillInEffect || (imageView3 = openImage4Params2.imageViews.get(openImage4Params2.clickViewPosition)) == null || !imageView3.isAttachedToWindow()) {
                            return shareExitViewBean2;
                        }
                        OpenImage4Params.this.autoSetScaleType(imageView3);
                        return new ExitOnBackView.ShareExitViewBean(BackViewType.SHARE_WECHAT, imageView3);
                    }
                    if (i >= this.c.size()) {
                        return null;
                    }
                    OpenImageDetail openImageDetail = this.c.get(i);
                    OpenImageUrl openImageUrl = openImageDetail.openImageUrl;
                    int i2 = openImageDetail.viewPosition;
                    ImageView imageView6 = OpenImage4Params.this.sourceImageViewGet.getImageView(openImageUrl, openImageDetail.dataPosition);
                    if (imageView6 == null || !imageView6.isAttachedToWindow()) {
                        shareExitViewBean3 = null;
                    } else {
                        OpenImage4Params.this.autoSetScaleType(imageView6);
                        imageView4 = imageView6;
                        shareExitViewBean3 = new ExitOnBackView.ShareExitViewBean(BackViewType.SHARE_NORMAL, imageView6);
                    }
                    if (imageView4 == null) {
                        OpenImage4Params openImage4Params3 = OpenImage4Params.this;
                        if (openImage4Params3.wechatExitFillInEffect) {
                            OpenImageUrl openImageUrl2 = openImage4Params3.openImageUrls.get(openImage4Params3.clickDataPosition);
                            OpenImage4Params openImage4Params4 = OpenImage4Params.this;
                            i2 = openImage4Params4.clickViewPosition;
                            ImageView imageView7 = openImage4Params4.sourceImageViewGet.getImageView(openImageUrl2, openImage4Params4.clickDataPosition);
                            if (imageView7 != null && imageView7.isAttachedToWindow()) {
                                OpenImage4Params.this.autoSetScaleType(imageView7);
                                shareExitViewBean3 = new ExitOnBackView.ShareExitViewBean(BackViewType.SHARE_WECHAT, imageView7);
                            }
                        }
                    }
                    if (shareExitViewBean3 == null || OpenImage4Params.this.viewPager.getCurrentItem() == i2) {
                        return shareExitViewBean3;
                    }
                    shareExitViewBean3.isClipSrcImageView = false;
                    return shareExitViewBean3;
                }
                if (i >= this.c.size()) {
                    return null;
                }
                int[] visiblePosition = OpenImage4Params.this.getVisiblePosition();
                int i3 = visiblePosition[0];
                if (visiblePosition[1] >= 0 && i3 >= 0) {
                    OpenImageDetail openImageDetail2 = this.c.get(i);
                    OpenImageUrl openImageUrl3 = openImageDetail2.openImageUrl;
                    int i4 = openImageDetail2.viewPosition;
                    int i5 = openImageDetail2.dataPosition;
                    View itemView = OpenImage4Params.this.getItemView(i4);
                    if (itemView == null || (imageView2 = (ImageView) itemView.findViewById(OpenImage4Params.this.sourceImageViewIdGet.getImageViewId(openImageUrl3, i5))) == null || !imageView2.isAttachedToWindow()) {
                        shareExitViewBean = null;
                    } else {
                        OpenImage4Params.this.autoSetScaleType(imageView2);
                        imageView4 = imageView2;
                        shareExitViewBean = new ExitOnBackView.ShareExitViewBean(BackViewType.SHARE_NORMAL, imageView2);
                    }
                    if (imageView4 == null) {
                        OpenImage4Params openImage4Params5 = OpenImage4Params.this;
                        if (openImage4Params5.wechatExitFillInEffect) {
                            OpenImageUrl openImageUrl4 = openImage4Params5.openImageUrls.get(openImage4Params5.clickDataPosition);
                            OpenImage4Params openImage4Params6 = OpenImage4Params.this;
                            i4 = openImage4Params6.clickViewPosition;
                            int i6 = openImage4Params6.clickDataPosition;
                            View itemView2 = openImage4Params6.getItemView(i4);
                            if (itemView2 != null && (imageView = (ImageView) itemView2.findViewById(OpenImage4Params.this.sourceImageViewIdGet.getImageViewId(openImageUrl4, i6))) != null && imageView.isAttachedToWindow()) {
                                OpenImage4Params.this.autoSetScaleType(imageView);
                                shareExitViewBean = new ExitOnBackView.ShareExitViewBean(BackViewType.SHARE_WECHAT, imageView);
                            }
                        }
                    }
                    OpenImage4Params openImage4Params7 = OpenImage4Params.this;
                    if (openImage4Params7.srcViewType != SrcViewType.VP2 || shareExitViewBean == null || openImage4Params7.viewPager2.getCurrentItem() == i4) {
                        return shareExitViewBean;
                    }
                    shareExitViewBean.isClipSrcImageView = false;
                    return shareExitViewBean;
                }
            }
            return null;
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public ExitOnBackView.ShareExitViewBean onBack(int i) {
            boolean z2;
            ImageView imageView;
            ExitOnBackView.ShareExitViewBean shareExitViewBean = new ExitOnBackView.ShareExitViewBean(BackViewType.NO_SHARE, null);
            Activity activity = ActivityCompatHelper.getActivity(OpenImage4Params.this.context);
            if (activity == null) {
                return shareExitViewBean;
            }
            ExitOnBackView.ShareExitViewBean shareExitViewBeanB = b(i);
            if (shareExitViewBeanB != null) {
                ImageView imageView2 = shareExitViewBeanB.shareExitView;
                z2 = shareExitViewBeanB.isClipSrcImageView;
                imageView = imageView2;
            } else {
                z2 = true;
                imageView = null;
            }
            boolean z3 = z2;
            OpenImage4Params openImage4Params = OpenImage4Params.this;
            activity.setExitSharedElementCallback(new ExitSharedElementCallback2(openImage4Params.context, imageView, openImage4Params.showSrcImageView, imageView == this.showCurrentView ? this.showCurrentViewStartAlpha : null, z3, openImage4Params));
            this.showCurrentView = null;
            this.transitionView = null;
            return shareExitViewBeanB;
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public void onEndTouchScale(int i) {
            Float f;
            super.onEndTouchScale(i);
            if (OpenImage4Params.this.showSrcImageView) {
                return;
            }
            View view = this.showCurrentView;
            if (view != null && (f = this.showCurrentViewStartAlpha) != null) {
                view.setAlpha(f.floatValue());
            }
            this.showCurrentView = null;
            this.showCurrentViewStartAlpha = null;
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public void onStartTouchScale(int i) {
            ExitOnBackView.ShareExitViewBean shareExitViewBeanB;
            super.onStartTouchScale(i);
            if (OpenImage4Params.this.showSrcImageView || (shareExitViewBeanB = b(i)) == null) {
                return;
            }
            ImageView imageView = shareExitViewBeanB.shareExitView;
            this.showCurrentView = imageView;
            this.showCurrentViewStartAlpha = Float.valueOf(imageView.getAlpha());
            this.showCurrentView.setAlpha(0.0f);
        }
    }

    public enum SrcViewType {
        RV,
        AB_LIST,
        VP,
        VP2,
        IV,
        WEB_VIEW
    }

    public ShapeImageView.ShapeScaleType a() {
        ShapeImageView.ShapeScaleType shapeScaleType = this.srcImageViewShapeScaleType;
        return shapeScaleType != null ? shapeScaleType : ShapeImageView.ShapeScaleType.getType(this.srcImageViewScaleType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void autoSetScaleType(ImageView imageView) {
        if (this.autoSetScaleType) {
            if (this.srcImageViewShapeScaleType != null && (imageView instanceof ShapeImageView)) {
                ShapeImageView shapeImageView = (ShapeImageView) imageView;
                ShapeImageView.ShapeScaleType shapeScaleType = shapeImageView.getShapeScaleType();
                ShapeImageView.ShapeScaleType shapeScaleType2 = this.srcImageViewShapeScaleType;
                if (shapeScaleType != shapeScaleType2) {
                    shapeImageView.setShapeScaleType(shapeScaleType2);
                }
            }
            if (this.srcImageViewScaleType == null || imageView == 0) {
                return;
            }
            ImageView.ScaleType scaleType = imageView.getScaleType();
            ImageView.ScaleType scaleType2 = this.srcImageViewScaleType;
            if (scaleType != scaleType2) {
                imageView.setScaleType(scaleType2);
            }
        }
    }

    public View getItemView(int i) {
        if (i < 0) {
            return null;
        }
        SrcViewType srcViewType = this.srcViewType;
        if (srcViewType == SrcViewType.RV) {
            RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
            if (layoutManager != null) {
                return layoutManager.findViewByPosition(i);
            }
            return null;
        }
        if (srcViewType == SrcViewType.AB_LIST) {
            AbsListView absListView = this.absListView;
            if (absListView == null) {
                return null;
            }
            return this.absListView.getChildAt(i - absListView.getFirstVisiblePosition());
        }
        if (srcViewType != SrcViewType.VP2) {
            List<ImageView> list = this.imageViews;
            if (list != null) {
                return list.get(i);
            }
            return null;
        }
        int childCount = this.viewPager2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView childAt = this.viewPager2.getChildAt(i2);
            if (childAt instanceof RecyclerView) {
                RecyclerView.LayoutManager layoutManager2 = childAt.getLayoutManager();
                if (layoutManager2 != null) {
                    return layoutManager2.findViewByPosition(i);
                }
                return null;
            }
        }
        return null;
    }

    public int[] getVisiblePosition() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        int[] iArr = {-1, -1};
        SrcViewType srcViewType = this.srcViewType;
        if (srcViewType == SrcViewType.RV) {
            LinearLayoutManager layoutManager = this.recyclerView.getLayoutManager();
            LayoutManagerFindVisiblePosition layoutManagerFindVisiblePosition = this.layoutManagerFindVisiblePosition;
            if (layoutManagerFindVisiblePosition != null) {
                iFindFirstVisibleItemPosition = layoutManagerFindVisiblePosition.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = this.layoutManagerFindVisiblePosition.findLastVisibleItemPosition();
            } else if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = layoutManager;
                int iFindFirstVisibleItemPosition2 = linearLayoutManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                iFindFirstVisibleItemPosition = iFindFirstVisibleItemPosition2;
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions((int[]) null);
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions((int[]) null);
                if (iArrFindFirstVisibleItemPositions == null || iArrFindLastVisibleItemPositions == null || iArrFindFirstVisibleItemPositions.length == 0 || iArrFindLastVisibleItemPositions.length == 0) {
                    return iArr;
                }
                int i = Integer.MAX_VALUE;
                for (int i2 : iArrFindFirstVisibleItemPositions) {
                    if (i2 < i && i2 >= 0) {
                        i = i2;
                    }
                }
                int i3 = 0;
                for (int i4 : iArrFindLastVisibleItemPositions) {
                    if (i4 > i3) {
                        i3 = i4;
                    }
                }
                if (i3 < i) {
                    return iArr;
                }
                iFindLastVisibleItemPosition = i3;
                iFindFirstVisibleItemPosition = i;
            } else {
                iFindFirstVisibleItemPosition = 0;
                iFindLastVisibleItemPosition = 0;
            }
            iArr[0] = iFindFirstVisibleItemPosition;
            iArr[1] = iFindLastVisibleItemPosition;
        } else if (srcViewType == SrcViewType.VP2) {
            int childCount = this.viewPager2.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                RecyclerView childAt = this.viewPager2.getChildAt(i5);
                if (childAt instanceof RecyclerView) {
                    LinearLayoutManager layoutManager2 = childAt.getLayoutManager();
                    if (!(layoutManager2 instanceof LinearLayoutManager)) {
                        break;
                    }
                    LinearLayoutManager linearLayoutManager2 = layoutManager2;
                    iArr[0] = linearLayoutManager2.findFirstVisibleItemPosition();
                    iArr[1] = linearLayoutManager2.findLastVisibleItemPosition();
                    break;
                }
            }
        } else if (srcViewType == SrcViewType.AB_LIST) {
            int firstVisiblePosition = this.absListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.absListView.getLastVisiblePosition();
            iArr[0] = firstVisiblePosition;
            iArr[1] = lastVisiblePosition;
        }
        return iArr;
    }

    public Intent inputIntentData() {
        if (this.openImageUrls.size() == 0) {
            throw new IllegalArgumentException("请设置数据");
        }
        if (this.clickDataPosition >= this.openImageUrls.size() && ActivityCompatHelper.isApkInDebug(this.context)) {
            throw new IllegalArgumentException("clickDataPosition不能 >= OpenImageUrl 的个数");
        }
        if (this.wechatExitFillInEffect) {
            this.isAutoScrollScanPosition = false;
        }
        Intent intent = new Intent(this.context, this.openImageActivityCls);
        intent.putExtra("click_position", this.clickDataPosition);
        intent.putExtra("wechatExitFillInEffect", this.wechatExitFillInEffect);
        String str = this.onSelectKey;
        if (str != null) {
            intent.putExtra("onSelectMediaListenerKey", str);
        }
        String str2 = this.pageTransformersKey;
        if (str2 != null) {
            intent.putExtra("page_transformers", str2);
        }
        String str3 = this.onItemClickListenerKey;
        if (str3 != null) {
            intent.putExtra("on_item_click_key", str3);
        }
        String str4 = this.onItemLongClickListenerKey;
        if (str4 != null) {
            intent.putExtra("on_item_long_click_key", str4);
        }
        String str5 = this.imageFragmentCreateKey;
        if (str5 != null) {
            intent.putExtra("image_fragment", str5);
        }
        String str6 = this.videoFragmentCreateKey;
        if (str6 != null) {
            intent.putExtra("video_fragment", str6);
        }
        String str7 = this.upperLayerFragmentCreateKey;
        if (str7 != null) {
            intent.putExtra("upper_layer_fragment", str7);
        }
        Bundle bundle = this.upperLayerBundle;
        if (bundle != null) {
            intent.putExtra("upperLayerBundle", bundle);
        }
        if (this.moreViewOptions.size() > 0) {
            String string = UUID.randomUUID().toString();
            this.moreViewOptionKey = string;
            intent.putExtra("more_view_key", string);
            ImageLoadUtils.z().Y(this.moreViewOptionKey, this.moreViewOptions);
        }
        if (this.openImageActivityClsBundle != null && !TextUtils.isEmpty(this.openImageActivityClsBundleKey)) {
            intent.putExtra(this.openImageActivityClsBundleKey, this.openImageActivityClsBundle);
        }
        ImageShapeParams imageShapeParams = this.imageShapeParams;
        if (imageShapeParams != null) {
            intent.putExtra("ImageShapeParams", imageShapeParams);
        }
        Boolean bool = this.disableClickClose;
        if (bool == null) {
            intent.putExtra("disable_click_close", OpenImageConfig.getInstance().isDisEnableClickClose());
        } else {
            intent.putExtra("disable_click_close", bool);
        }
        intent.putExtra("auto_scroll_select", this.isAutoScrollScanPosition);
        ShapeImageView.ShapeScaleType shapeScaleTypeA = a();
        if (shapeScaleTypeA != null) {
            intent.putExtra("src_scale_type", shapeScaleTypeA.ordinal());
        }
        intent.putExtra("error_res_id", this.errorResId);
        intent.putExtra("touch_close_scale", OpenImageConfig.getInstance().getTouchCloseScale());
        intent.putExtra("open_image_style", this.openImageStyle);
        intent.putExtra("open_anim_time_ms", this.openPageAnimTimeMs);
        intent.putExtra("gallery_effect_width", this.leftRightShowWidthDp);
        intent.putExtra("contextKey", this.contextKey);
        intent.putExtra("none_click_view", this.isNoneClickView);
        if (this.onUpdateViewListener != null) {
            String string2 = toString();
            intent.putExtra("onUpdateViewListener", string2);
            ImageLoadUtils.z().e0(string2, this.onUpdateViewListener);
        }
        intent.putExtra("downloadShow", this.showDownload);
        intent.putExtra("closeShow", this.showClose);
        if (this.showDownload && this.downloadParams != null) {
            String string3 = toString();
            intent.putExtra("downloadParams", string3);
            ImageLoadUtils.z().V(string3, this.downloadParams);
        }
        if (this.showClose && this.closeParams != null) {
            String string4 = toString();
            intent.putExtra("closeParams", string4);
            ImageLoadUtils.z().S(string4, this.closeParams);
        }
        Boolean bool2 = this.disableTouchClose;
        if (bool2 == null) {
            intent.putExtra("disEnableTouchClose", OpenImageConfig.getInstance().isDisEnableTouchClose());
        } else {
            intent.putExtra("disEnableTouchClose", bool2);
        }
        if (this.onPermissionsInterceptListener != null) {
            String string5 = toString();
            intent.putExtra("PermissionsInterceptListener", string5);
            ImageLoadUtils.z().i0(string5, this.onPermissionsInterceptListener);
        }
        intent.putExtra("preloadCount", this.preloadCount);
        intent.putExtra("lazyPreload", this.lazyPreload);
        intent.putExtra("bothLoadCover", this.bothLoadCover);
        this.backViewKey = toString();
        return intent;
    }

    public void b() {
    }
}
