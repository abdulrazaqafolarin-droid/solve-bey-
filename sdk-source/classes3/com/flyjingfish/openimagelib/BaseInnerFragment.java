package com.flyjingfish.openimagelib;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.listener.OnDownloadMediaListener;
import com.flyjingfish.openimagelib.listener.OnItemClickListener;
import com.flyjingfish.openimagelib.listener.OnItemLongClickListener;
import com.flyjingfish.openimagelib.listener.OnSelectMediaListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class BaseInnerFragment extends Fragment {
    public PhotosViewModel a;
    public List<OpenImageUrl> d;
    public ActivityResultLauncher<String[]> f;
    protected List<OnItemClickListener> onItemClickListeners = new ArrayList();
    protected List<OnItemLongClickListener> onItemLongClickListeners = new ArrayList();
    public final List<String> b = new ArrayList();
    public final List<String> c = new ArrayList();
    protected float currentScale = 1.0f;
    public final List<ActivityResultCallback<Map<String, Boolean>>> e = new ArrayList();

    private void l(boolean z2) {
        try {
            this.a.closeViewLiveData.setValue(Boolean.valueOf(z2));
        } catch (Exception unused) {
            m();
        }
    }

    public void addOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener != null) {
            try {
                ImageLoadUtils.z().a0(onItemClickListener.toString(), onItemClickListener);
                this.a.onAddItemListenerLiveData.setValue(onItemClickListener.toString());
                this.b.add(onItemClickListener.toString());
            } catch (Exception unused) {
                m();
            }
        }
    }

    public void addOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener != null) {
            try {
                ImageLoadUtils.z().b0(onItemLongClickListener.toString(), onItemLongClickListener);
                this.a.onAddItemLongListenerLiveData.setValue(onItemLongClickListener.toString());
                this.c.add(onItemLongClickListener.toString());
            } catch (Exception unused) {
                m();
            }
        }
    }

    public void addOnSelectMediaListener(OnSelectMediaListener onSelectMediaListener) {
        if (onSelectMediaListener != null) {
            try {
                ImageLoadUtils.z().d0(onSelectMediaListener.toString(), onSelectMediaListener);
                this.a.onAddOnSelectMediaListenerLiveData.setValue(onSelectMediaListener.toString());
            } catch (Exception unused) {
                m();
            }
        }
    }

    public void checkPermissionAndDownload(final OpenImageUrl openImageUrl, final OnDownloadMediaListener onDownloadMediaListener, @Nullable final String str) {
        if (OpenImageConfig.getInstance().getDownloadMediaHelper() == null) {
            if (ImageLoadUtils.z().O()) {
                throw new IllegalArgumentException("DownloadMediaHelper 不可为null 请调用 OpenImageConfig 的 setDownloadMediaHelper 来设置");
            }
        } else {
            if (PermissionChecker.e(requireContext())) {
                downloadMedia(openImageUrl, onDownloadMediaListener);
                return;
            }
            final String[] strArrA = PermissionConfig.a();
            k(new ActivityResultCallback() { // from class: com.flyjingfish.openimagelib.v
                public final void onActivityResult(Object obj) {
                    this.a.n(strArrA, openImageUrl, onDownloadMediaListener, str, (Map) obj);
                }
            });
            this.f.launch(strArrA);
        }
    }

    public void close() {
        l(false);
    }

    public void downloadMedia(final OpenImageUrl openImageUrl, final OnDownloadMediaListener onDownloadMediaListener) {
        if (OpenImageConfig.getInstance().getDownloadMediaHelper() == null) {
            if (ImageLoadUtils.z().O()) {
                throw new IllegalArgumentException("DownloadMediaHelper 不可为null 请调用 OpenImageConfig 的 setDownloadMediaHelper 来设置");
            }
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (this.d.contains(openImageUrl)) {
            return;
        }
        this.d.add(openImageUrl);
        NetworkHelper.INSTANCE.e(requireActivity(), getViewLifecycleOwner(), openImageUrl, new OnDownloadMediaListener() { // from class: com.flyjingfish.openimagelib.BaseInnerFragment.3
            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadFailed() {
                OnDownloadMediaListener onDownloadMediaListener2 = onDownloadMediaListener;
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadFailed();
                }
                BaseInnerFragment.this.d.remove(openImageUrl);
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadProgress(int i) {
                OnDownloadMediaListener onDownloadMediaListener2 = onDownloadMediaListener;
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadProgress(i);
                }
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadStart(boolean z2) {
                OnDownloadMediaListener onDownloadMediaListener2 = onDownloadMediaListener;
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadStart(z2);
                }
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadSuccess(String str) {
                OnDownloadMediaListener onDownloadMediaListener2 = onDownloadMediaListener;
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadSuccess(str);
                }
                BaseInnerFragment.this.d.remove(openImageUrl);
            }
        });
    }

    public OpenImageFragmentStateAdapter getOpenImageAdapter() {
        return requireActivity().openImageAdapter;
    }

    public final void k(ActivityResultCallback<Map<String, Boolean>> activityResultCallback) {
        this.e.add(activityResultCallback);
    }

    public final void m() {
        if (ImageLoadUtils.z().O()) {
            throw new RuntimeException("请确保你是在 onViewCreated 及其之后的生命周期中调用的此方法");
        }
    }

    public final /* synthetic */ void n(String[] strArr, OpenImageUrl openImageUrl, OnDownloadMediaListener onDownloadMediaListener, String str, Map map) {
        if (map != null) {
            int i = 0;
            for (String str2 : strArr) {
                Boolean bool = (Boolean) map.get(str2);
                if (bool != null && bool.booleanValue()) {
                    i++;
                }
            }
            if (i == strArr.length) {
                downloadMedia(openImageUrl, onDownloadMediaListener);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(requireContext(), str, 0).show();
    }

    public final /* synthetic */ void o(Map map) {
        Iterator<ActivityResultCallback<Map<String, Boolean>>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(map);
            it.remove();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.flyjingfish.openimagelib.w
            public final void onActivityResult(Object obj) {
                this.a.o((Map) obj);
            }
        });
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.onItemClickListeners.clear();
        this.onItemLongClickListeners.clear();
        Iterator<String> it = this.c.iterator();
        while (it.hasNext()) {
            ImageLoadUtils.z().j(it.next());
        }
        Iterator<String> it2 = this.b.iterator();
        while (it2.hasNext()) {
            ImageLoadUtils.z().i(it2.next());
        }
        this.b.clear();
        this.c.clear();
    }

    public boolean onKeyBackDown() {
        return true;
    }

    public void onTouchClose(float f) {
        this.currentScale = f;
    }

    public void onTouchScale(float f) {
        this.currentScale = f;
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        PhotosViewModel photosViewModel = new ViewModelProvider(requireActivity()).get(PhotosViewModel.class);
        this.a = photosViewModel;
        photosViewModel.onAddItemListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.o
            public final void onChanged(Object obj) {
                this.a.p((String) obj);
            }
        });
        this.a.onAddItemLongListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.p
            public final void onChanged(Object obj) {
                this.a.q((String) obj);
            }
        });
        this.a.onRemoveItemListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.q
            public final void onChanged(Object obj) {
                this.a.r((String) obj);
            }
        });
        this.a.onRemoveItemLongListenerLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.s
            public final void onChanged(Object obj) {
                this.a.s((String) obj);
            }
        });
        this.a.onTouchCloseLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.t
            public final void onChanged(Object obj) {
                this.a.t((Float) obj);
            }
        });
        this.a.onTouchScaleLiveData.observe(getViewLifecycleOwner(), new Observer() { // from class: com.flyjingfish.openimagelib.u
            public final void onChanged(Object obj) {
                this.a.u((Float) obj);
            }
        });
    }

    public final /* synthetic */ void p(String str) {
        OnItemClickListener onItemClickListenerC = ImageLoadUtils.z().C(str);
        if (onItemClickListenerC != null) {
            this.onItemClickListeners.add(onItemClickListenerC);
        }
    }

    public final /* synthetic */ void q(String str) {
        OnItemLongClickListener onItemLongClickListenerD = ImageLoadUtils.z().D(str);
        if (onItemLongClickListenerD != null) {
            this.onItemLongClickListeners.add(onItemLongClickListenerD);
        }
    }

    public final /* synthetic */ void r(String str) {
        OnItemClickListener onItemClickListenerC = ImageLoadUtils.z().C(str);
        if (onItemClickListenerC != null) {
            this.onItemClickListeners.remove(onItemClickListenerC);
        }
        ImageLoadUtils.z().i(str);
    }

    public void removeOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener != null) {
            try {
                this.a.onRemoveItemListenerLiveData.setValue(onItemClickListener.toString());
            } catch (Exception unused) {
                m();
            }
        }
    }

    public void removeOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener != null) {
            try {
                this.a.onRemoveItemLongListenerLiveData.setValue(onItemLongClickListener.toString());
            } catch (Exception unused) {
                m();
            }
        }
    }

    public void removeOnSelectMediaListener(OnSelectMediaListener onSelectMediaListener) {
        if (onSelectMediaListener != null) {
            try {
                this.a.onRemoveOnSelectMediaListenerLiveData.setValue(onSelectMediaListener.toString());
            } catch (Exception unused) {
                m();
            }
        }
    }

    public final /* synthetic */ void s(String str) {
        OnItemLongClickListener onItemLongClickListenerD = ImageLoadUtils.z().D(str);
        if (onItemLongClickListenerD != null) {
            this.onItemLongClickListeners.remove(onItemLongClickListenerD);
        }
        ImageLoadUtils.z().j(str);
    }

    public final /* synthetic */ void t(final Float f) {
        if (getViewLifecycleOwner().getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            onTouchClose(f.floatValue());
        } else {
            getViewLifecycleOwner().getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.flyjingfish.openimagelib.BaseInnerFragment.1
                public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        BaseInnerFragment.this.onTouchClose(f.floatValue());
                        lifecycleOwner.getLifecycle().removeObserver(this);
                    }
                }
            });
        }
    }

    public final /* synthetic */ void u(final Float f) {
        if (getViewLifecycleOwner().getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            onTouchScale(f.floatValue());
        } else {
            getViewLifecycleOwner().getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.flyjingfish.openimagelib.BaseInnerFragment.2
                public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        BaseInnerFragment.this.onTouchScale(f.floatValue());
                        lifecycleOwner.getLifecycle().removeObserver(this);
                    }
                }
            });
        }
    }
}
