package com.flyjingfish.openimagelib;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.enums.UpdateViewType;
import com.flyjingfish.openimagelib.listener.OnUpdateViewListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class OpenImageFragmentStateAdapter extends FragmentStateAdapter {
    public final PhotosViewModel i;
    public final ViewPager2 j;
    public final FragmentActivity k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OnUpdateIndicator f422n;
    protected List<OpenImageDetail> openImageBeans;
    protected boolean wechatExitFillInEffect;

    public interface OnUpdateIndicator {
        void onUpdate();
    }

    public OpenImageFragmentStateAdapter(@NonNull FragmentActivity fragmentActivity, ViewPager2 viewPager2) {
        super(fragmentActivity);
        this.k = fragmentActivity;
        this.f420l = fragmentActivity.getIntent().getStringExtra("onUpdateViewListener");
        PhotosViewModel photosViewModel = new ViewModelProvider(fragmentActivity).get(PhotosViewModel.class);
        this.i = photosViewModel;
        photosViewModel.transitionEndLiveData.observe(fragmentActivity, new Observer<Boolean>() { // from class: com.flyjingfish.openimagelib.OpenImageFragmentStateAdapter.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Boolean bool) {
                OpenImageFragmentStateAdapter.this.f421m = true;
                OpenImageFragmentStateAdapter.this.i.transitionEndLiveData.removeObserver(this);
            }
        });
        this.j = viewPager2;
    }

    public void addData(Collection<? extends OpenImageUrl> collection) {
        addData(collection, UpdateViewType.BACKWARD);
    }

    public void addFrontData(Collection<? extends OpenImageUrl> collection) {
        addFrontData(collection, UpdateViewType.FORWARD);
    }

    public boolean containsItem(long j) {
        List<OpenImageDetail> list = this.openImageBeans;
        if (list != null) {
            Iterator<OpenImageDetail> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().d() == j) {
                    return true;
                }
            }
        }
        return super.containsItem(j);
    }

    @NonNull
    public Fragment createFragment(int i) {
        return null;
    }

    public final List<OpenImageDetail> f(Collection<? extends OpenImageUrl> collection, UpdateViewType updateViewType) {
        int i;
        int i2;
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<OpenImageDetail> list = this.openImageBeans;
        int i3 = 0;
        if (list == null || updateViewType != UpdateViewType.BACKWARD) {
            i = 0;
            i2 = 0;
        } else {
            i = list.get(list.size() - 1).dataPosition + 1;
            List<OpenImageDetail> list2 = this.openImageBeans;
            i2 = list2.get(list2.size() - 1).viewPosition + 1;
        }
        for (OpenImageUrl openImageUrl : collection) {
            if (openImageUrl instanceof OpenImageDetail) {
                arrayList.add((OpenImageDetail) openImageUrl);
            } else if (openImageUrl != null && (openImageUrl.getType() == MediaType.IMAGE || openImageUrl.getType() == MediaType.VIDEO)) {
                OpenImageDetail openImageDetailG = OpenImageDetail.g();
                openImageDetailG.openImageUrl = openImageUrl;
                openImageDetailG.dataPosition = i + i3;
                if (updateViewType == UpdateViewType.NONE) {
                    openImageDetailG.viewPosition = -1;
                } else {
                    openImageDetailG.viewPosition = i2 + i3;
                }
                arrayList.add(openImageDetailG);
            }
            i3++;
        }
        List<OpenImageDetail> list3 = this.openImageBeans;
        if (list3 != null && updateViewType == UpdateViewType.FORWARD) {
            for (OpenImageDetail openImageDetail : list3) {
                openImageDetail.dataPosition = collection.size() + openImageDetail.dataPosition;
                if (openImageDetail.viewPosition >= 0) {
                    openImageDetail.viewPosition = collection.size() + openImageDetail.viewPosition;
                }
            }
        }
        return arrayList;
    }

    public final void g(Collection<? extends OpenImageUrl> collection, List<OpenImageDetail> list, UpdateViewType updateViewType) {
        notifyDataSetChanged();
        OnUpdateViewListener onUpdateViewListenerF = ImageLoadUtils.z().F(this.f420l);
        if (onUpdateViewListenerF != null && collection != null && list != null) {
            onUpdateViewListenerF.onAdd(collection, updateViewType);
        }
        OnUpdateIndicator onUpdateIndicator = this.f422n;
        if (onUpdateIndicator != null) {
            onUpdateIndicator.onUpdate();
        }
    }

    @Nullable
    public List<? extends OpenImageUrl> getData() {
        if (this.openImageBeans == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<OpenImageDetail> it = this.openImageBeans.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().openImageUrl);
        }
        return arrayList;
    }

    public int getItemCount() {
        List<OpenImageDetail> list = this.openImageBeans;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getItemId(int i) {
        List<OpenImageDetail> list = this.openImageBeans;
        if (list == null || i >= list.size()) {
            return i;
        }
        OpenImageDetail openImageDetail = this.openImageBeans.get(i);
        return openImageDetail != null ? openImageDetail.d() : i;
    }

    public final void h(int i) {
        OpenImageDetail openImageDetailRemove = this.openImageBeans.remove(i);
        for (int i2 = i; i2 < this.openImageBeans.size(); i2++) {
            OpenImageDetail openImageDetail = this.openImageBeans.get(i2);
            openImageDetail.dataPosition--;
            openImageDetail.viewPosition--;
        }
        notifyItemRemoved(i);
        notifyItemRangeChanged(i, this.openImageBeans.size());
        OnUpdateViewListener onUpdateViewListenerF = ImageLoadUtils.z().F(this.f420l);
        if (onUpdateViewListenerF != null) {
            onUpdateViewListenerF.onRemove(openImageDetailRemove.openImageUrl);
        }
        OnUpdateIndicator onUpdateIndicator = this.f422n;
        if (onUpdateIndicator != null) {
            onUpdateIndicator.onUpdate();
        }
    }

    public final void i(Collection<? extends OpenImageUrl> collection, UpdateViewType updateViewType) {
        if (updateViewType == UpdateViewType.BACKWARD) {
            updateViewType = UpdateViewType.FORWARD;
        }
        final int currentItem = this.j.getCurrentItem();
        final List<OpenImageDetail> listF = f(collection, updateViewType);
        List<OpenImageDetail> list = this.openImageBeans;
        if (list != null) {
            list.addAll(0, listF);
        } else {
            this.openImageBeans = listF;
        }
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.flyjingfish.openimagelib.OpenImageFragmentStateAdapter.3
            public void onChanged() {
                super.onChanged();
                OpenImageFragmentStateAdapter.this.j.setCurrentItem(listF.size() + currentItem, false);
                OpenImageFragmentStateAdapter.this.unregisterAdapterDataObserver(this);
            }
        });
        g(collection, listF, updateViewType);
    }

    public void j(List<OpenImageDetail> list) {
        if (list != null) {
            List<OpenImageDetail> listF = f(list, UpdateViewType.NONE);
            list.clear();
            list.addAll(listF);
        }
        this.openImageBeans = list;
        g(null, null, UpdateViewType.NONE);
    }

    public void k(boolean z2) {
        this.wechatExitFillInEffect = z2;
    }

    public void removeData(OpenImageUrl openImageUrl) {
        removeData(openImageUrl, true);
    }

    public void replaceData(int i, OpenImageUrl openImageUrl) {
        if (i < 0 || i >= this.openImageBeans.size()) {
            return;
        }
        OpenImageDetail openImageDetail = this.openImageBeans.get(i);
        OpenImageUrl openImageUrl2 = openImageDetail.openImageUrl;
        OpenImageDetail openImageDetailG = OpenImageDetail.g();
        openImageDetailG.dataPosition = openImageDetail.dataPosition;
        openImageDetailG.viewPosition = openImageDetail.viewPosition;
        openImageDetailG.srcWidth = openImageDetail.srcWidth;
        openImageDetailG.srcHeight = openImageDetail.srcHeight;
        openImageDetailG.openImageUrl = openImageUrl;
        this.openImageBeans.set(i, openImageDetailG);
        OnUpdateViewListener onUpdateViewListenerF = ImageLoadUtils.z().F(this.f420l);
        if (onUpdateViewListenerF != null) {
            onUpdateViewListenerF.onReplace(i, openImageUrl2, openImageUrl);
        }
        notifyItemChanged(i);
    }

    public void setOnUpdateIndicator(OnUpdateIndicator onUpdateIndicator) {
        this.f422n = onUpdateIndicator;
    }

    public void addData(Collection<? extends OpenImageUrl> collection, UpdateViewType updateViewType) {
        if (updateViewType == UpdateViewType.FORWARD) {
            updateViewType = UpdateViewType.BACKWARD;
        }
        List<OpenImageDetail> listF = f(collection, updateViewType);
        List<OpenImageDetail> list = this.openImageBeans;
        if (list != null) {
            list.addAll(listF);
        } else {
            this.openImageBeans = listF;
        }
        g(collection, listF, updateViewType);
    }

    public void addFrontData(final Collection<? extends OpenImageUrl> collection, final UpdateViewType updateViewType) {
        if (this.f421m) {
            i(collection, updateViewType);
        } else {
            this.i.transitionEndLiveData.observe(this.k, new Observer<Boolean>() { // from class: com.flyjingfish.openimagelib.OpenImageFragmentStateAdapter.2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(Boolean bool) {
                    OpenImageFragmentStateAdapter.this.i(collection, updateViewType);
                    OpenImageFragmentStateAdapter.this.i.transitionEndLiveData.removeObserver(this);
                }
            });
        }
    }

    public void removeData(OpenImageUrl openImageUrl, boolean z2) {
        Iterator<OpenImageDetail> it = this.openImageBeans.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().openImageUrl == openImageUrl) {
                removeData(i, z2);
                return;
            }
            i++;
        }
    }

    public void removeData(int i) {
        removeData(i, true);
    }

    public void removeData(final int i, boolean z2) {
        List<OpenImageDetail> list = this.openImageBeans;
        if (list == null || i >= list.size()) {
            return;
        }
        if (i < this.openImageBeans.size() - 1) {
            this.j.setCurrentItem(i + 1, z2);
        } else if (i > 0) {
            this.j.setCurrentItem(i - 1, z2);
        }
        if (z2 && (i != 0 || this.openImageBeans.size() != 1)) {
            this.j.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.flyjingfish.openimagelib.OpenImageFragmentStateAdapter.4
                public void onPageScrollStateChanged(int i2) {
                    super.onPageScrollStateChanged(i2);
                    if (i2 == 0) {
                        OpenImageFragmentStateAdapter.this.j.unregisterOnPageChangeCallback(this);
                        OpenImageFragmentStateAdapter.this.h(i);
                    }
                }
            });
        } else {
            h(i);
        }
    }
}
