package com.flyjingfish.openimagelib;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.Instrumentation;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.beans.ClickViewParam;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.listener.OnLoadBigImageListener;
import com.flyjingfish.openimagelib.utils.ActivityCompatHelper;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class OpenImage4ParseData extends OpenImage4Params {
    public static final Map<String, Long> b = new HashMap();

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.OpenImage4ParseData$2, reason: invalid class name */
    public class AnonymousClass2 extends OpenImage4Params.ExitOnBackView4ListView {
        public AnonymousClass2(View view, ArrayList arrayList) {
            super(view, arrayList);
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public void onScrollPos(final int i) {
            RecyclerView recyclerView;
            OpenImage4ParseData openImage4ParseData = OpenImage4ParseData.this;
            if (!openImage4ParseData.isAutoScrollScanPosition || (recyclerView = openImage4ParseData.recyclerView) == null) {
                return;
            }
            final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            View viewFindViewByPosition = layoutManager.findViewByPosition(i);
            if (viewFindViewByPosition == null || layoutManager.isViewPartiallyVisible(viewFindViewByPosition, true, true)) {
                OpenImage4ParseData.this.recyclerView.post(new Runnable() { // from class: com.flyjingfish.openimagelib.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        layoutManager.scrollToPosition(i);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.OpenImage4ParseData$3, reason: invalid class name */
    public class AnonymousClass3 extends OpenImage4Params.ExitOnBackView4ListView {
        public AnonymousClass3(View view, ArrayList arrayList) {
            super(view, arrayList);
        }

        public final /* synthetic */ void d(int i) {
            OpenImage4ParseData.this.absListView.smoothScrollToPosition(i);
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public void onScrollPos(final int i) {
            AbsListView absListView;
            OpenImage4ParseData openImage4ParseData = OpenImage4ParseData.this;
            if (!openImage4ParseData.isAutoScrollScanPosition || (absListView = openImage4ParseData.absListView) == null) {
                return;
            }
            absListView.post(new Runnable() { // from class: com.flyjingfish.openimagelib.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.OpenImage4ParseData$4, reason: invalid class name */
    public class AnonymousClass4 extends OpenImage4Params.ExitOnBackView4ListView {
        public AnonymousClass4(View view, ArrayList arrayList) {
            super(view, arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(int i) {
            OpenImage4ParseData.this.viewPager2.setCurrentItem(i, false);
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public void onScrollPos(final int i) {
            ViewPager2 viewPager2;
            OpenImage4ParseData openImage4ParseData = OpenImage4ParseData.this;
            if (!openImage4ParseData.isAutoScrollScanPosition || (viewPager2 = openImage4ParseData.viewPager2) == null) {
                return;
            }
            viewPager2.post(new Runnable() { // from class: com.flyjingfish.openimagelib.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.OpenImage4ParseData$5, reason: invalid class name */
    public class AnonymousClass5 extends OpenImage4Params.ExitOnBackView4ListView {
        public AnonymousClass5(View view, ArrayList arrayList) {
            super(view, arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(int i) {
            OpenImage4ParseData.this.viewPager.setCurrentItem(i, false);
        }

        @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
        public void onScrollPos(final int i) {
            ViewPager viewPager;
            OpenImage4ParseData openImage4ParseData = OpenImage4ParseData.this;
            if (!openImage4ParseData.isAutoScrollScanPosition || (viewPager = openImage4ParseData.viewPager) == null) {
                return;
            }
            viewPager.post(new Runnable() { // from class: com.flyjingfish.openimagelib.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.OpenImage4ParseData$8, reason: invalid class name */
    public class AnonymousClass8 extends SharedElementCallback {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ OpenImage4ParseData b;

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            if (!this.b.isMapShareView) {
                list.clear();
                map.clear();
            }
            super.onMapSharedElements(list, map);
            this.a.setExitSharedElementCallback(null);
        }
    }

    public static long i() {
        long j;
        Map<String, Long> map = b;
        int size = map.size();
        if (size > 4) {
            long jLongValue = 0;
            long jLongValue2 = Long.MAX_VALUE;
            long jLongValue3 = 0;
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                jLongValue += entry.getValue().longValue();
                if (entry.getValue().longValue() > jLongValue3) {
                    jLongValue3 = entry.getValue().longValue();
                }
                if (entry.getValue().longValue() < jLongValue2) {
                    jLongValue2 = entry.getValue().longValue();
                }
            }
            j = ((jLongValue - jLongValue2) - jLongValue3) / ((long) (size - 2));
        } else {
            j = 100;
        }
        return Math.min(j, 100L);
    }

    public static void m(String str, long j) {
        Map<String, Long> map = b;
        if (!map.containsKey(str)) {
            map.put(str, Long.valueOf(j));
            return;
        }
        Long l2 = map.get(str);
        if (l2 == null || l2.longValue() < j) {
            map.put(str, Long.valueOf(j));
        }
    }

    @Override // com.flyjingfish.openimagelib.OpenImage4Params
    public void b() {
        super.b();
        if (this.a) {
            releaseAllData();
        }
    }

    public final boolean g(Pair<View, String> pair, String str) {
        if (pair != null) {
            return false;
        }
        if (!ActivityCompatHelper.isApkInDebug(this.context)) {
            this.isNoneClickView = true;
            s();
            return true;
        }
        throw new IllegalArgumentException(str + ",详情看问题13 https://github.com/FlyJingFish/OpenImage/wiki/%E5%B8%B8%E8%A7%81%E9%97%AE%E9%A2%98#13%E5%81%87%E5%A6%82%E7%A2%B0%E5%88%B0%E4%BB%A5%E4%B8%8B%E5%87%A0%E7%A7%8D%E9%94%99%E8%AF%AF%E6%8F%90%E7%A4%BA");
    }

    public void goShow() {
        if (ImageLoadUtils.z().P(this.contextKey)) {
            ActivityCompatHelper.getActivity(this.context).setExitSharedElementCallback(null);
            s();
        }
    }

    public final Pair<View, String> j(ArrayList<OpenImageDetail> arrayList) {
        View itemView;
        View itemView2;
        int i = 0;
        Pair<View, String> pairCreate = null;
        if (this.isNoneClickView) {
            while (i < this.openImageUrls.size()) {
                OpenImageUrl openImageUrl = this.openImageUrls.get(i);
                if (openImageUrl.getType() == MediaType.IMAGE || openImageUrl.getType() == MediaType.VIDEO) {
                    OpenImageDetail openImageDetailG = OpenImageDetail.g();
                    openImageDetailG.openImageUrl = openImageUrl;
                    openImageDetailG.dataPosition = i;
                    openImageDetailG.viewPosition = i;
                    arrayList.add(openImageDetailG);
                }
                i++;
            }
            return null;
        }
        OpenImage4Params.SrcViewType srcViewType = this.srcViewType;
        if (srcViewType == OpenImage4Params.SrcViewType.RV || srcViewType == OpenImage4Params.SrcViewType.AB_LIST) {
            int[] visiblePosition = getVisiblePosition();
            int i2 = visiblePosition[0];
            int i3 = visiblePosition[1];
            if (i3 < 0 || i2 < 0) {
                return null;
            }
            int i4 = this.clickViewPosition - this.clickDataPosition;
            Pair<View, String> pairCreate2 = null;
            while (i < this.openImageUrls.size()) {
                OpenImageUrl openImageUrl2 = this.openImageUrls.get(i);
                MediaType type = openImageUrl2.getType();
                MediaType mediaType = MediaType.IMAGE;
                if (type == mediaType || openImageUrl2.getType() == MediaType.VIDEO) {
                    OpenImageDetail openImageDetailG2 = OpenImageDetail.g();
                    openImageDetailG2.openImageUrl = openImageUrl2;
                    openImageDetailG2.dataPosition = i;
                    if (i4 >= i2 && i4 <= i3 && (itemView = getItemView(i4)) != null) {
                        ImageView imageView = (ImageView) itemView.findViewById(this.sourceImageViewIdGet.getImageViewId(openImageUrl2, i));
                        if (imageView == null) {
                            return null;
                        }
                        autoSetScaleType(imageView);
                        String str = "open_image_share_view" + arrayList.size();
                        if (this.clickViewPosition == i4) {
                            pairCreate2 = Pair.create(imageView, str);
                        }
                        int width = imageView.getWidth();
                        int height = imageView.getHeight();
                        openImageDetailG2.srcWidth = width;
                        openImageDetailG2.srcHeight = height;
                        if (openImageUrl2.getType() == mediaType) {
                            this.srcImageWidthCache.add(Integer.valueOf(width));
                            this.srcImageHeightCache.add(Integer.valueOf(height));
                        }
                        if (openImageUrl2.getType() == MediaType.VIDEO) {
                            this.srcVideoWidthCache.add(Integer.valueOf(width));
                            this.srcVideoHeightCache.add(Integer.valueOf(height));
                        }
                    }
                    openImageDetailG2.viewPosition = i4;
                    arrayList.add(openImageDetailG2);
                }
                i4++;
                i++;
            }
            return pairCreate2;
        }
        if (srcViewType == OpenImage4Params.SrcViewType.VP2) {
            int i5 = this.clickViewPosition - this.clickDataPosition;
            Pair<View, String> pairCreate3 = null;
            while (i < this.openImageUrls.size()) {
                OpenImageUrl openImageUrl3 = this.openImageUrls.get(i);
                MediaType type2 = openImageUrl3.getType();
                MediaType mediaType2 = MediaType.IMAGE;
                if (type2 == mediaType2 || openImageUrl3.getType() == MediaType.VIDEO) {
                    OpenImageDetail openImageDetailG3 = OpenImageDetail.g();
                    openImageDetailG3.openImageUrl = openImageUrl3;
                    openImageDetailG3.dataPosition = i;
                    if (i5 >= 0 && (itemView2 = getItemView(i5)) != null) {
                        ImageView imageView2 = (ImageView) itemView2.findViewById(this.sourceImageViewIdGet.getImageViewId(openImageUrl3, i));
                        if (imageView2 == null) {
                            return null;
                        }
                        autoSetScaleType(imageView2);
                        String str2 = "open_image_share_view" + arrayList.size();
                        if (this.clickViewPosition == i5) {
                            pairCreate3 = Pair.create(imageView2, str2);
                        }
                        int width2 = imageView2.getWidth();
                        int height2 = imageView2.getHeight();
                        openImageDetailG3.srcWidth = width2;
                        openImageDetailG3.srcHeight = height2;
                        if (openImageUrl3.getType() == mediaType2) {
                            this.srcImageWidthCache.add(Integer.valueOf(width2));
                            this.srcImageHeightCache.add(Integer.valueOf(height2));
                        }
                        if (openImageUrl3.getType() == MediaType.VIDEO) {
                            this.srcVideoWidthCache.add(Integer.valueOf(width2));
                            this.srcVideoHeightCache.add(Integer.valueOf(height2));
                        }
                    }
                    openImageDetailG3.viewPosition = i5;
                    arrayList.add(openImageDetailG3);
                }
                i5++;
                i++;
            }
            return pairCreate3;
        }
        if (srcViewType == OpenImage4Params.SrcViewType.VP) {
            ImageView imageView3 = this.sourceImageViewGet.getImageView(this.openImageUrls.get(this.clickDataPosition), this.clickDataPosition);
            if (imageView3 == null) {
                return null;
            }
            autoSetScaleType(imageView3);
            Pair<View, String> pairCreate4 = Pair.create(imageView3, "open_image_share_view" + this.clickDataPosition);
            int width3 = imageView3.getWidth();
            int height3 = imageView3.getHeight();
            while (i < this.openImageUrls.size()) {
                OpenImageUrl openImageUrl4 = this.openImageUrls.get(i);
                OpenImageDetail openImageDetailG4 = OpenImageDetail.g();
                openImageDetailG4.openImageUrl = openImageUrl4;
                openImageDetailG4.dataPosition = i;
                openImageDetailG4.viewPosition = i;
                openImageDetailG4.srcWidth = width3;
                openImageDetailG4.srcHeight = height3;
                arrayList.add(openImageDetailG4);
                i++;
            }
            return pairCreate4;
        }
        if (srcViewType != OpenImage4Params.SrcViewType.IV) {
            while (i < this.openImageUrls.size()) {
                OpenImageUrl openImageUrl5 = this.openImageUrls.get(i);
                if (openImageUrl5.getType() == MediaType.IMAGE || openImageUrl5.getType() == MediaType.VIDEO) {
                    OpenImageDetail openImageDetailG5 = OpenImageDetail.g();
                    openImageDetailG5.openImageUrl = openImageUrl5;
                    openImageDetailG5.dataPosition = i;
                    openImageDetailG5.viewPosition = i;
                    arrayList.add(openImageDetailG5);
                }
                i++;
            }
            return null;
        }
        while (i < this.openImageUrls.size()) {
            OpenImageUrl openImageUrl6 = this.openImageUrls.get(i);
            OpenImageDetail openImageDetailG6 = OpenImageDetail.g();
            openImageDetailG6.openImageUrl = openImageUrl6;
            openImageDetailG6.dataPosition = i;
            openImageDetailG6.viewPosition = i;
            if (i < this.imageViews.size()) {
                ImageView imageView4 = this.imageViews.get(i);
                autoSetScaleType(imageView4);
                String str3 = "open_image_share_view" + i;
                int width4 = imageView4.getWidth();
                int height4 = imageView4.getHeight();
                openImageDetailG6.srcWidth = width4;
                openImageDetailG6.srcHeight = height4;
                if (this.clickViewPosition == i) {
                    pairCreate = Pair.create(imageView4, str3);
                }
            }
            arrayList.add(openImageDetailG6);
            i++;
        }
        return pairCreate;
    }

    public final /* synthetic */ void k(Pair pair, Intent intent, String str) {
        Drawable drawable;
        if (pair != null) {
            Object obj = pair.first;
            if ((obj instanceof ImageView) && (drawable = ((ImageView) obj).getDrawable()) != null) {
                intent.putExtra("open_cover_drawable", str);
                ImageLoadUtils.z().j0(str, drawable);
                t(intent, pair, str);
                return;
            }
        }
        t(intent, pair, null);
    }

    public final void l(final Intent intent, final Pair<View, String> pair) {
        ImageLoadUtils.z().R(this.contextKey, false);
        OpenImageUrl openImageUrl = this.openImageUrls.get(this.clickDataPosition);
        final String string = openImageUrl.toString();
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: com.flyjingfish.openimagelib.y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k(pair, intent, string);
            }
        };
        ShapeImageView.ShapeScaleType shapeScaleTypeA = a();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        OpenImageConfig.getInstance().getBigImageHelper().loadImage(this.context, (!ImageLoadUtils.z().y(openImageUrl.getImageUrl()) || shapeScaleTypeA == ShapeImageView.ShapeScaleType.CENTER_INSIDE || shapeScaleTypeA == ShapeImageView.ShapeScaleType.CENTER) ? openImageUrl.getCoverImageUrl() : openImageUrl.getImageUrl(), new OnLoadBigImageListener() { // from class: com.flyjingfish.openimagelib.OpenImage4ParseData.7
            @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
            public void onLoadImageFailed() {
                handler.removeCallbacksAndMessages(null);
                runnable.run();
            }

            @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
            public void onLoadImageSuccess(Drawable drawable, String str) {
                handler.removeCallbacksAndMessages(null);
                intent.putExtra("open_cover_drawable", string);
                ImageLoadUtils.z().T(string, drawable);
                ImageLoadUtils.z().U(string, str);
                OpenImage4ParseData.this.t(intent, pair, string);
                OpenImage4ParseData.m(string, SystemClock.uptimeMillis() - jUptimeMillis);
            }
        });
        handler.postDelayed(runnable, i());
    }

    public final void n() {
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.flyjingfish.openimagelib.OpenImage4ParseData.10
                public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycleOwner2.getLifecycle().removeObserver(this);
                        OpenImage4ParseData.this.releaseAllData();
                    }
                }
            });
        }
    }

    public void o(final Context context) {
        ((Activity) context).getApplication().registerActivityLifecycleCallbacks(new OpenImageActivityLifecycleCallbacks() { // from class: com.flyjingfish.openimagelib.OpenImage4ParseData.11
            @Override // com.flyjingfish.openimagelib.OpenImageActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull Activity activity) {
                if (context == activity) {
                    OpenImage4ParseData.this.releaseAllData();
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                }
            }
        });
    }

    public void p(final Fragment fragment) {
        ((Activity) fragment.getContext()).getFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.flyjingfish.openimagelib.OpenImage4ParseData.12
            @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment2) {
                super.onFragmentDestroyed(fragmentManager, fragment2);
                if (fragment2 == fragment) {
                    OpenImage4ParseData.this.releaseAllData();
                    fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                }
            }
        }, true);
    }

    public final void q() {
        ImageLoadUtils.z().a(this.contextKey);
        ImageLoadUtils.z().k(this.onSelectKey);
        ImageLoadUtils.z().c(this.drawableKey);
        ImageLoadUtils.z().d(this.drawableKey);
        ImageLoadUtils.z().q(this.drawableKey);
        ImageLoadUtils.z().o(this.pageTransformersKey);
        ImageLoadUtils.z().i(this.onItemClickListenerKey);
        ImageLoadUtils.z().j(this.onItemLongClickListenerKey);
        ImageLoadUtils.z().g(this.moreViewOptionKey);
        ImageLoadUtils.z().h(this.backViewKey);
        ImageLoadUtils.z().f(this.imageFragmentCreateKey);
        ImageLoadUtils.z().s(this.videoFragmentCreateKey);
        ImageLoadUtils.z().r(this.upperLayerFragmentCreateKey);
        ImageLoadUtils.z().c0(null);
        ImageLoadUtils.z().l(toString());
        ImageLoadUtils.z().p(toString());
        this.moreViewOptions.clear();
    }

    public final void r(ArrayList<OpenImageDetail> arrayList) {
        if (this.srcImageWidthCache.size() == 1 || this.srcImageHeightCache.size() == 1) {
            int iIntValue = this.srcImageWidthCache.iterator().next().intValue();
            int iIntValue2 = this.srcImageHeightCache.iterator().next().intValue();
            for (OpenImageDetail openImageDetail : arrayList) {
                if (openImageDetail.getType() == MediaType.IMAGE && (openImageDetail.srcWidth == 0 || openImageDetail.srcHeight == 0)) {
                    openImageDetail.srcWidth = iIntValue;
                    openImageDetail.srcHeight = iIntValue2;
                }
            }
        }
        if (this.srcVideoWidthCache.size() == 1 || this.srcVideoHeightCache.size() == 1) {
            int iIntValue3 = this.srcVideoWidthCache.iterator().next().intValue();
            int iIntValue4 = this.srcVideoHeightCache.iterator().next().intValue();
            for (OpenImageDetail openImageDetail2 : arrayList) {
                if (openImageDetail2.getType() == MediaType.VIDEO && (openImageDetail2.srcWidth == 0 || openImageDetail2.srcHeight == 0)) {
                    openImageDetail2.srcWidth = iIntValue3;
                    openImageDetail2.srcHeight = iIntValue4;
                }
            }
        }
    }

    public void releaseAllData() {
        this.context = null;
        this.lifecycleOwner = null;
        this.recyclerView = null;
        this.layoutManagerFindVisiblePosition = null;
        this.absListView = null;
        this.viewPager = null;
        this.viewPager2 = null;
        this.parentParamsView = null;
        List<ImageView> list = this.imageViews;
        if (list != null) {
            list.clear();
            this.imageViews = null;
        }
        this.onPermissionsInterceptListener = null;
        this.onExitListener = null;
        this.onUpdateViewListener = null;
        this.sourceImageViewIdGet = null;
        this.sourceImageViewGet = null;
        q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        Pair<View, String> pairJ;
        ArrayList<OpenImageDetail> arrayList;
        Intent intentInputIntentData = inputIntentData();
        final ImageView imageView = null;
        if (this.isNoneClickView) {
            arrayList = new ArrayList<>();
            pairJ = j(arrayList);
            ImageLoadUtils.z().Z(this.backViewKey, new ExitOnBackView(imageView) { // from class: com.flyjingfish.openimagelib.OpenImage4ParseData.1
                @Override // com.flyjingfish.openimagelib.ExitOnBackView, com.flyjingfish.openimagelib.ImageLoadUtils.OnBackView
                public ExitOnBackView.ShareExitViewBean onBack(int i) {
                    Activity activity = ActivityCompatHelper.getActivity(OpenImage4ParseData.this.context);
                    if (activity != null) {
                        OpenImage4ParseData openImage4ParseData = OpenImage4ParseData.this;
                        activity.setExitSharedElementCallback(new BaseSharedElementCallback(openImage4ParseData.context, openImage4ParseData));
                    }
                    return super.onBack(i);
                }
            });
        } else {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                if (this.sourceImageViewIdGet == null) {
                    throw new IllegalArgumentException("sourceImageViewIdGet 不能为null");
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof StaggeredGridLayoutManager) && this.layoutManagerFindVisiblePosition == null) {
                    throw new IllegalArgumentException("只支持使用继承自 LinearLayoutManager 和 StaggeredGridLayoutManager 的 RecyclerView，或在调用setClickRecyclerView时设置了 LayoutManagerFindVisiblePosition 接口");
                }
                this.srcViewType = OpenImage4Params.SrcViewType.RV;
                arrayList = new ArrayList<>();
                pairJ = j(arrayList);
                if (g(pairJ, "请确保是否调用了 setClickPosition 并且参数设置正确，或 SourceImageViewIdGet 返回的 ImageView 的Id正确")) {
                    return;
                }
                View view = (View) pairJ.first;
                if (view instanceof ShapeImageView) {
                    intentInputIntentData.putExtra("auto_aspect_ratio", ((ShapeImageView) view).getAutoCropHeightWidthRatio());
                }
                ImageLoadUtils.z().Z(this.backViewKey, new AnonymousClass2(view, arrayList));
                r(arrayList);
            } else if (this.absListView != null) {
                if (this.sourceImageViewIdGet == null) {
                    throw new IllegalArgumentException("sourceImageViewIdGet 不能为null");
                }
                this.srcViewType = OpenImage4Params.SrcViewType.AB_LIST;
                arrayList = new ArrayList<>();
                pairJ = j(arrayList);
                if (g(pairJ, "请确保是否调用了setClickPosition并且参数设置正确，或 SourceImageViewIdGet 返回的 ImageView 的Id正确")) {
                    return;
                }
                View view2 = (View) pairJ.first;
                if (view2 instanceof ShapeImageView) {
                    intentInputIntentData.putExtra("auto_aspect_ratio", ((ShapeImageView) view2).getAutoCropHeightWidthRatio());
                }
                ImageLoadUtils.z().Z(this.backViewKey, new AnonymousClass3(view2, arrayList));
                r(arrayList);
            } else if (this.viewPager2 != null) {
                if (this.sourceImageViewIdGet == null) {
                    throw new IllegalArgumentException("sourceImageViewIdGet 不能为null");
                }
                this.srcViewType = OpenImage4Params.SrcViewType.VP2;
                arrayList = new ArrayList<>();
                pairJ = j(arrayList);
                if (g(pairJ, "请确保是否调用了setClickPosition并且参数设置正确，或 SourceImageViewIdGet 返回的 ImageView 的Id正确")) {
                    return;
                }
                View view3 = (View) pairJ.first;
                if (view3 instanceof ShapeImageView) {
                    intentInputIntentData.putExtra("auto_aspect_ratio", ((ShapeImageView) view3).getAutoCropHeightWidthRatio());
                }
                ImageLoadUtils.z().Z(this.backViewKey, new AnonymousClass4(view3, arrayList));
                r(arrayList);
            } else if (this.viewPager == null) {
                List<ImageView> list = this.imageViews;
                if (list == null || list.size() <= 0) {
                    if (this.parentParamsView == null || this.clickViewParams == null) {
                        if (ActivityCompatHelper.isApkInDebug(this.context)) {
                            throw new IllegalArgumentException("请设置至少一个点击的ImageView");
                        }
                        Log.e("OpenImage", "请设置至少一个点击的ImageView");
                        return;
                    }
                    this.srcViewType = OpenImage4Params.SrcViewType.WEB_VIEW;
                    ViewGroup viewGroup = (ViewGroup) ((Activity) this.context).getWindow().getDecorView();
                    int[] iArr = new int[2];
                    this.parentParamsView.getLocationOnScreen(iArr);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.parentParamsView.getWidth(), this.parentParamsView.getHeight());
                    int i = 0;
                    layoutParams.leftMargin = iArr[0];
                    layoutParams.topMargin = iArr[1];
                    FrameLayout frameLayout = new FrameLayout(this.context);
                    viewGroup.addView(frameLayout, layoutParams);
                    this.imageViews = new ArrayList();
                    for (ClickViewParam clickViewParam : this.clickViewParams) {
                        if (clickViewParam == null && ActivityCompatHelper.isApkInDebug(this.context)) {
                            throw new IllegalArgumentException("ClickViewParam 不可为 null");
                        }
                        if (clickViewParam != null) {
                            ImageView imageView2 = new ImageView(this.context);
                            int width = this.parentParamsView.getWidth();
                            int i2 = clickViewParam.imgWidth;
                            int i3 = clickViewParam.browserWidth;
                            float f = (i2 * 1.0f) / i3;
                            float f2 = width;
                            float f3 = (i3 * 1.0f) / f2;
                            int i4 = (int) (f2 * f);
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i4, (int) (i4 * ((clickViewParam.imgHeight * 1.0f) / i2)));
                            layoutParams2.topMargin = (int) (clickViewParam.marginTop / f3);
                            layoutParams2.leftMargin = (int) (clickViewParam.marginLeft / f3);
                            frameLayout.addView(imageView2, layoutParams2);
                            autoSetScaleType(imageView2);
                            this.imageViews.add(imageView2);
                            if (i == this.clickViewPosition) {
                                imageView = imageView2;
                            }
                        }
                        i++;
                    }
                    if (imageView != null) {
                        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.flyjingfish.openimagelib.OpenImage4ParseData.6
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public void onGlobalLayout() {
                                imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                OpenImage4ParseData.this.s();
                            }
                        });
                        return;
                    } else {
                        s();
                        return;
                    }
                }
                OpenImage4Params.SrcViewType srcViewType = this.srcViewType;
                this.srcViewType = OpenImage4Params.SrcViewType.IV;
                ArrayList<OpenImageDetail> arrayList2 = new ArrayList<>();
                pairJ = j(arrayList2);
                StringBuilder sb = new StringBuilder();
                sb.append("请确保是否调用了setClickPosition并且参数设置正确，或所传");
                sb.append(srcViewType == OpenImage4Params.SrcViewType.WEB_VIEW ? "ClickViewParam" : "ImageView");
                sb.append("个数是否正确");
                if (g(pairJ, sb.toString())) {
                    return;
                }
                View view4 = (View) pairJ.first;
                if (view4 instanceof ShapeImageView) {
                    intentInputIntentData.putExtra("auto_aspect_ratio", ((ShapeImageView) view4).getAutoCropHeightWidthRatio());
                }
                ImageLoadUtils.z().Z(this.backViewKey, new OpenImage4Params.ExitOnBackView4ListView(view4, arrayList2));
                arrayList = arrayList2;
            } else {
                if (this.sourceImageViewGet == null) {
                    throw new IllegalArgumentException("sourceImageViewGet 不能为null");
                }
                this.srcViewType = OpenImage4Params.SrcViewType.VP;
                arrayList = new ArrayList<>();
                pairJ = j(arrayList);
                if (g(pairJ, "请确保是否调用了setClickPosition并且参数设置正确，SourceImageViewGet 返回的 ImageView 不能为null")) {
                    return;
                }
                View view5 = (View) pairJ.first;
                if (view5 instanceof ShapeImageView) {
                    intentInputIntentData.putExtra("auto_aspect_ratio", ((ShapeImageView) view5).getAutoCropHeightWidthRatio());
                }
                ImageLoadUtils.z().Z(this.backViewKey, new AnonymousClass5(view5, arrayList));
            }
        }
        String string = toString();
        intentInputIntentData.putExtra("on_back_view", this.backViewKey);
        intentInputIntentData.putExtra("open_data_images", string);
        ImageLoadUtils.z().g0(string, arrayList);
        l(intentInputIntentData, pairJ);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:11:0x001f, B:13:0x0025, B:14:0x003a), top: B:30:0x001f }] */
    public final void t(Intent intent, Pair<View, String> pair, String str) {
        if (this.isStartActivity) {
            if (!TextUtils.isEmpty(str)) {
                ImageLoadUtils.z().c(str);
                ImageLoadUtils.z().d(str);
                ImageLoadUtils.z().q(str);
            }
        } else if (ActivityCompatHelper.assertValidRequest(this.context) && pair != null && !this.isNoneClickView) {
            this.drawableKey = str;
            View view = (View) pair.first;
            String str2 = (String) pair.second;
            if (view != null) {
                try {
                    if (view.isAttachedToWindow()) {
                        h(view, true);
                        this.context.startActivity(intent, ActivityOptionsCompat.makeSceneTransitionAnimation((Activity) this.context, view, str2).toBundle());
                    } else {
                        q();
                    }
                } catch (Exception unused) {
                    q();
                }
                n();
            } else {
                q();
                n();
            }
        } else if (ActivityCompatHelper.assertValidRequest(this.context) && this.isNoneClickView) {
            Context context = this.context;
            context.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation((Activity) context, new android.util.Pair[0]).toBundle());
            n();
        } else {
            q();
        }
        this.isStartActivity = true;
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.OpenImage4ParseData$9, reason: invalid class name */
    public class AnonymousClass9 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewTreeObserver b;
        public final /* synthetic */ OpenImage4ParseData c;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            boolean z2;
            Instrumentation instrumentation;
            if (ActivityCompatHelper.getActivity(this.c.context) == null) {
                this.a.removeOnAttachStateChangeListener(this);
                return;
            }
            View view2 = this.a;
            if (view != view2) {
                return;
            }
            view2.removeOnAttachStateChangeListener(this);
            try {
                Field declaredField = ViewTreeObserver.class.getDeclaredField("mOnPreDrawListeners");
                z2 = true;
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this.b);
                Field declaredField2 = obj.getClass().getDeclaredField("mData");
                declaredField2.setAccessible(true);
                boolean z3 = false;
                for (ViewTreeObserver.OnPreDrawListener onPreDrawListener : (ArrayList) declaredField2.get(obj)) {
                    try {
                        if (onPreDrawListener.getClass().getName().contains("GhostViewListeners")) {
                            try {
                                this.b.removeOnPreDrawListener(onPreDrawListener);
                                z3 = true;
                            } catch (Throwable unused) {
                                this.c.isMapShareView = false;
                                if (z2) {
                                    instrumentation = new Instrumentation();
                                    instrumentation.callActivityOnStop(ActivityCompatHelper.getActivity(this.c.context));
                                }
                                return;
                            }
                        }
                    } catch (Throwable unused2) {
                        z2 = z3;
                    }
                }
                this.c.isMapShareView = false;
                if (z3) {
                    instrumentation = new Instrumentation();
                    instrumentation.callActivityOnStop(ActivityCompatHelper.getActivity(this.c.context));
                }
            } catch (Throwable unused3) {
                z2 = false;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    public final void h(View view, boolean z2) {
    }
}
