package com.flyjingfish.openimagelib;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Instrumentation;
import android.app.SharedElementCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.ArrayMap;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.flyjingfish.openimagelib.databinding.OpenImageIndicatorTextBinding;
import com.flyjingfish.openimagelib.enums.MoreViewShowType;
import com.flyjingfish.openimagelib.enums.OpenImageOrientation;
import com.flyjingfish.openimagelib.listener.OnItemClickListener;
import com.flyjingfish.openimagelib.listener.OnItemLongClickListener;
import com.flyjingfish.openimagelib.listener.OnSelectMediaListener;
import com.flyjingfish.shapeimageviewlib.ShapeImageView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class BaseActivity extends AppCompatActivity {
    public ObjectAnimator A;
    public ImageLoadUtils.OnBackView B;
    public String D;
    public ImageShapeParams F;
    public boolean G;
    public View I;
    public String J;
    public String K;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public OpenActivityData T;
    public String b;
    public boolean c;
    public String d;
    protected String errorToast;
    protected FontStyle fontStyle;
    public int g;
    public int h;
    public int i;
    protected ImageIndicatorAdapter imageIndicatorAdapter;
    protected LinearLayoutManager imageIndicatorLayoutManager;
    protected OpenImageIndicatorTextBinding indicatorTextBinding;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f339m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f340n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f341o;
    protected OpenImageFragmentStateAdapter openImageAdapter;
    protected OpenImageOrientation orientation;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f342p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f343q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f344r;
    protected String requestWriteExternalStoragePermissionsFail;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f345s;
    protected ShapeImageView.ShapeScaleType srcScaleType;
    protected String startToast;
    protected String successToast;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f346t;
    protected OpenImageOrientation touchCloseOrientation;
    protected BaseInnerFragment upLayerFragment;
    protected UpperLayerOption upperLayerOption;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PhotosViewModel f351y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public OnSelectMediaListener f352z;
    public final List<OpenImageDetail> a = new ArrayList();
    public final List<String> e = new ArrayList();
    public final List<String> f = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List<OnSelectMediaListener> f347u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List<String> f348v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<MoreViewOption> f349w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Handler f350x = new Handler(Looper.getMainLooper());
    public final Handler C = new Handler(Looper.getMainLooper()) { // from class: com.flyjingfish.openimagelib.BaseActivity.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what == 1009) {
                BaseActivity.this.finishAfterTransition();
                BaseActivity.this.m();
            }
        }
    };
    public float E = 1.0f;
    protected String textFormat = "%1$d/%2$d";
    public boolean H = true;
    protected boolean downloadToast = true;
    public boolean L = true;
    public boolean M = true;
    public MoreViewShowType N = MoreViewShowType.BOTH;
    public MoreViewShowType O = MoreViewShowType.IMAGE;

    /* JADX INFO: renamed from: com.flyjingfish.openimagelib.BaseActivity$2, reason: invalid class name */
    public class AnonymousClass2 extends SharedElementCallback {
        public final /* synthetic */ BaseActivity a;

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            super.onMapSharedElements(list, map);
            this.a.C.sendEmptyMessageDelayed(1009, 2000L);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            super.onSharedElementStart(list, list2, list3);
            this.a.C.removeMessages(1009);
        }
    }

    public enum FontStyle {
        LIGHT(1),
        DARK(2),
        FULL_SCREEN(3);

        int value;

        FontStyle(int i) {
            this.value = i;
        }

        public static FontStyle getStyle(int i) {
            if (i == 1) {
                return LIGHT;
            }
            if (i == 2) {
                return DARK;
            }
            return i == 3 ? FULL_SCREEN : DARK;
        }
    }

    public void addOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener != null) {
            ImageLoadUtils.z().a0(onItemClickListener.toString(), onItemClickListener);
            this.f351y.onAddItemListenerLiveData.setValue(onItemClickListener.toString());
            this.e.add(onItemClickListener.toString());
        }
    }

    public void addOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener != null) {
            ImageLoadUtils.z().b0(onItemLongClickListener.toString(), onItemLongClickListener);
            this.f351y.onAddItemLongListenerLiveData.setValue(onItemLongClickListener.toString());
            this.f.add(onItemLongClickListener.toString());
        }
    }

    public void addOnSelectMediaListener(OnSelectMediaListener onSelectMediaListener) {
        if (onSelectMediaListener != null) {
            ImageLoadUtils.z().d0(onSelectMediaListener.toString(), onSelectMediaListener);
            this.f351y.onAddOnSelectMediaListenerLiveData.setValue(onSelectMediaListener.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        ImageLoadUtils.z().R(this.b, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishAfterTransition() {
        super/*android.app.Activity*/.finishAfterTransition();
        ImageLoadUtils.z().R(this.b, true);
    }

    public OpenImageFragmentStateAdapter getOpenImageAdapter() {
        return this.openImageAdapter;
    }

    public boolean isNoneClickView() {
        return this.c;
    }

    public boolean isTransitionEnd() {
        Boolean bool = (Boolean) this.f351y.transitionEndLiveData.getValue();
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isWechatExitFillInEffect() {
        return this.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"DiscouragedPrivateApi"})
    public final void n() {
        if (this.c || !OpenImageConfig.getInstance().isFixSharedAnimMemoryLeaks()) {
            return;
        }
        try {
            Method declaredMethod = TransitionManager.class.getDeclaredMethod("getRunningTransitions", null);
            declaredMethod.setAccessible(true);
            final ArrayMap arrayMap = (ArrayMap) declaredMethod.invoke(null, null);
            final View decorView = getWindow().getDecorView();
            if (arrayMap != null) {
                final ArrayList<Transition> arrayList = (ArrayList) arrayMap.get(decorView);
                if (arrayList == null || arrayList.size() <= 0) {
                    arrayMap.remove(decorView);
                    return;
                }
                for (Transition transition : arrayList) {
                    if (transition != null) {
                        transition.addListener(new Transition.TransitionListener() { // from class: com.flyjingfish.openimagelib.BaseActivity.3
                            @Override // android.transition.Transition.TransitionListener
                            public void onTransitionCancel(Transition transition2) {
                                try {
                                    if (arrayList.isEmpty()) {
                                        arrayMap.remove(decorView);
                                    }
                                    transition2.removeListener(this);
                                } catch (Throwable unused) {
                                }
                            }

                            @Override // android.transition.Transition.TransitionListener
                            public void onTransitionEnd(Transition transition2) {
                                try {
                                    if (arrayList.isEmpty()) {
                                        arrayMap.remove(decorView);
                                    }
                                    transition2.removeListener(this);
                                } catch (Throwable unused) {
                                }
                            }

                            @Override // android.transition.Transition.TransitionListener
                            public void onTransitionPause(Transition transition2) {
                            }

                            @Override // android.transition.Transition.TransitionListener
                            public void onTransitionResume(Transition transition2) {
                            }

                            @Override // android.transition.Transition.TransitionListener
                            public void onTransitionStart(Transition transition2) {
                            }
                        });
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public List<OpenImageDetail> o() {
        return this.a;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        this.D = toString();
        l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super.onDestroy();
        setEnterSharedElementCallback(null);
        n();
        ImageLoadUtils.z().n(this.d);
        ImageLoadUtils.z().m(this.D);
        Iterator<String> it = this.f.iterator();
        while (it.hasNext()) {
            ImageLoadUtils.z().j(it.next());
        }
        Iterator<String> it2 = this.e.iterator();
        while (it2.hasNext()) {
            ImageLoadUtils.z().i(it2.next());
        }
        this.e.clear();
        this.f.clear();
        if (!TextUtils.isEmpty(this.J)) {
            ImageLoadUtils.z().e(this.J);
        }
        if (TextUtils.isEmpty(this.K)) {
            return;
        }
        ImageLoadUtils.z().b(this.K);
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStop() {
        if (Build.VERSION.SDK_INT >= 29 && !isFinishing()) {
            try {
                new Instrumentation().callActivityOnSaveInstanceState(this, new Bundle());
            } catch (Throwable unused) {
            }
        }
        super.onStop();
    }

    public boolean parseIntent() {
        OpenActivityDataViewModel openActivityDataViewModel = new ViewModelProvider(this).get(OpenActivityDataViewModel.class);
        OpenActivityData openActivityData = (OpenActivityData) openActivityDataViewModel.openDataMutableLiveData.getValue();
        this.T = openActivityData;
        if (openActivityData == null) {
            OpenActivityData openActivityData2 = new OpenActivityData();
            this.T = openActivityData2;
            openActivityData2.d(this);
            if (this.T.c()) {
                return true;
            }
            this.T.d(null);
            openActivityDataViewModel.openDataMutableLiveData.setValue(this.T);
        }
        OpenActivityData openActivityData3 = this.T;
        this.srcScaleType = openActivityData3.f393s;
        this.d = openActivityData3.b;
        this.a.addAll(openActivityData3.a);
        OpenActivityData openActivityData4 = this.T;
        int i = openActivityData4.d;
        this.i = i;
        this.h = i;
        this.j = openActivityData4.e;
        this.f338l = openActivityData4.g;
        this.f352z = openActivityData4.f389o;
        this.f345s = openActivityData4.f387m;
        this.f344r = openActivityData4.f386l;
        this.f346t = openActivityData4.f388n;
        this.upperLayerOption = openActivityData4.f394t;
        this.f340n = openActivityData4.h;
        this.f341o = openActivityData4.i;
        this.f342p = openActivityData4.j;
        this.f343q = openActivityData4.k;
        this.B = openActivityData4.f390p;
        this.b = openActivityData4.f398x;
        this.c = openActivityData4.f399y;
        this.F = openActivityData4.f391q;
        this.G = openActivityData4.f392r;
        this.k = openActivityData4.f;
        this.Q = openActivityData4.f395u;
        this.R = openActivityData4.f396v;
        this.S = openActivityData4.f397w;
        return false;
    }

    public void removeOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener != null) {
            this.f351y.onRemoveItemListenerLiveData.setValue(onItemClickListener.toString());
        }
    }

    public void removeOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener != null) {
            this.f351y.onRemoveItemLongListenerLiveData.setValue(onItemLongClickListener.toString());
        }
    }

    public void removeOnSelectMediaListener(OnSelectMediaListener onSelectMediaListener) {
        if (onSelectMediaListener != null) {
            this.f351y.onRemoveOnSelectMediaListenerLiveData.setValue(onSelectMediaListener.toString());
        }
    }

    public void setTransitionEndListener(@NonNull final Observer<Boolean> observer) {
        if (this.f351y.transitionEndLiveData.getValue() == null || !((Boolean) this.f351y.transitionEndLiveData.getValue()).booleanValue()) {
            this.f351y.transitionEndLiveData.observe(this, new Observer<Boolean>() { // from class: com.flyjingfish.openimagelib.BaseActivity.4
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(Boolean bool) {
                    BaseActivity.this.f351y.transitionEndLiveData.removeObserver(this);
                    observer.onChanged(bool);
                }
            });
        } else {
            observer.onChanged(Boolean.TRUE);
        }
    }

    public final void l() {
    }

    public final void m() {
    }
}
