package com.flyjingfish.openimagelib;

import android.graphics.drawable.Drawable;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.beans.CloseParams;
import com.flyjingfish.openimagelib.beans.DownloadParams;
import com.flyjingfish.openimagelib.listener.ImageFragmentCreate;
import com.flyjingfish.openimagelib.listener.ItemLoadHelper;
import com.flyjingfish.openimagelib.listener.OnItemClickListener;
import com.flyjingfish.openimagelib.listener.OnItemLongClickListener;
import com.flyjingfish.openimagelib.listener.OnPermissionsInterceptListener;
import com.flyjingfish.openimagelib.listener.OnSelectMediaListener;
import com.flyjingfish.openimagelib.listener.OnUpdateViewListener;
import com.flyjingfish.openimagelib.listener.VideoFragmentCreate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ImageLoadUtils {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile ImageLoadUtils f373x;
    public final HashMap<String, Boolean> a = new HashMap<>();
    public final HashMap<String, ItemLoadHelper> b = new HashMap<>();
    public final HashMap<String, Drawable> c = new HashMap<>();
    public final HashMap<String, String> d = new HashMap<>();
    public final HashMap<String, Drawable> e = new HashMap<>();
    public final HashMap<String, OnSelectMediaListener> f = new HashMap<>();
    public final HashMap<String, List<ViewPager2.PageTransformer>> g = new HashMap<>();
    public final HashMap<String, OnItemClickListener> h = new HashMap<>();
    public final HashMap<String, OnItemLongClickListener> i = new HashMap<>();
    public final HashMap<String, List<MoreViewOption>> j = new HashMap<>();
    public final HashMap<String, OnBackView> k = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<String, ImageFragmentCreate> f374l = new HashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap<String, VideoFragmentCreate> f375m = new HashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap<String, UpperLayerOption> f376n = new HashMap<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap<String, Boolean> f377o = new HashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap<String, List<OpenImageDetail>> f378p = new HashMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap<String, OpenImageDetail> f379q = new HashMap<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashMap<String, OnUpdateViewListener> f380r = new HashMap<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap<String, DownloadParams> f381s = new HashMap<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap<String, CloseParams> f382t = new HashMap<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final HashMap<String, OnPermissionsInterceptListener> f383u = new HashMap<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f384v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public OnRemoveListener4FixBug f385w;

    public interface OnBackView {
        ExitOnBackView.ShareExitViewBean onBack(int i);

        void onEndTouchScale(int i);

        void onScrollPos(int i);

        void onStartTouchScale(int i);

        void onTouchClose(boolean z2);
    }

    public interface OnRemoveListener4FixBug {
        void onRemove();
    }

    public static ImageLoadUtils z() {
        if (f373x == null) {
            synchronized (ImageLoadUtils.class) {
                try {
                    if (f373x == null) {
                        f373x = new ImageLoadUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f373x;
    }

    public List<MoreViewOption> A(String str) {
        return this.j.get(str);
    }

    public OnBackView B(String str) {
        return this.k.get(str);
    }

    public OnItemClickListener C(String str) {
        return this.h.get(str);
    }

    public OnItemLongClickListener D(String str) {
        return this.i.get(str);
    }

    public OnSelectMediaListener E(String str) {
        return this.f.get(str);
    }

    public OnUpdateViewListener F(String str) {
        return this.f380r.get(str);
    }

    public OpenImageDetail G(String str) {
        return this.f379q.get(str);
    }

    public List<OpenImageDetail> H(String str) {
        return this.f378p.get(str);
    }

    public List<ViewPager2.PageTransformer> I(String str) {
        return this.g.get(str);
    }

    public OnPermissionsInterceptListener J(String str) {
        return this.f383u.get(str);
    }

    public Drawable K(String str) {
        return this.e.get(str);
    }

    public long L() {
        return OpenImageDetailIdUtil.a();
    }

    public UpperLayerOption M(String str) {
        return this.f376n.get(str);
    }

    public VideoFragmentCreate N(String str) {
        return this.f375m.get(str);
    }

    public boolean O() {
        return this.f384v;
    }

    public boolean P(String str) {
        Boolean bool = this.f377o.get(str);
        if (bool == null) {
            bool = Boolean.TRUE;
            R(str, true);
        }
        return bool.booleanValue();
    }

    public void Q(boolean z2) {
        this.f384v = z2;
    }

    public void R(String str, boolean z2) {
        this.f377o.put(str, Boolean.valueOf(z2));
    }

    public void S(String str, CloseParams closeParams) {
        this.f382t.put(str, closeParams);
    }

    public void T(String str, Drawable drawable) {
        this.c.put(str, drawable);
    }

    public void U(String str, String str2) {
        this.d.put(str, str2);
    }

    public void V(String str, DownloadParams downloadParams) {
        this.f381s.put(str, downloadParams);
    }

    public void W(String str, ImageFragmentCreate imageFragmentCreate) {
        this.f374l.put(str, imageFragmentCreate);
    }

    public void X(String str) {
        this.a.put(str, Boolean.TRUE);
    }

    public void Y(String str, List<MoreViewOption> list) {
        this.j.put(str, list);
    }

    public void Z(String str, OnBackView onBackView) {
        this.k.put(str, onBackView);
    }

    public void a(String str) {
        this.f377o.remove(str);
    }

    public void a0(String str, OnItemClickListener onItemClickListener) {
        this.h.put(str, onItemClickListener);
    }

    public void b(String str) {
        this.f382t.remove(str);
    }

    public void b0(String str, OnItemLongClickListener onItemLongClickListener) {
        this.i.put(str, onItemLongClickListener);
    }

    public void c(String str) {
        this.c.remove(str);
    }

    public void c0(OnRemoveListener4FixBug onRemoveListener4FixBug) {
        this.f385w = onRemoveListener4FixBug;
    }

    public void d(String str) {
        this.d.remove(str);
    }

    public void d0(String str, OnSelectMediaListener onSelectMediaListener) {
        this.f.put(str, onSelectMediaListener);
    }

    public void e(String str) {
        this.f381s.remove(str);
    }

    public void e0(String str, OnUpdateViewListener onUpdateViewListener) {
        this.f380r.put(str, onUpdateViewListener);
    }

    public void f(String str) {
        this.f374l.remove(str);
    }

    public void f0(String str, OpenImageDetail openImageDetail) {
        this.f379q.put(str, openImageDetail);
    }

    public void g(String str) {
        List<MoreViewOption> list = this.j.get(str);
        if (list != null) {
            for (MoreViewOption moreViewOption : list) {
                if (moreViewOption != null) {
                    moreViewOption.h(null);
                }
            }
        }
        this.j.remove(str);
    }

    public void g0(String str, List<OpenImageDetail> list) {
        this.f378p.put(str, list);
    }

    public void h(String str) {
        this.k.remove(str);
    }

    public void h0(String str, List<ViewPager2.PageTransformer> list) {
        this.g.put(str, list);
    }

    public void i(String str) {
        this.h.remove(str);
    }

    public void i0(String str, OnPermissionsInterceptListener onPermissionsInterceptListener) {
        this.f383u.put(str, onPermissionsInterceptListener);
    }

    public void j(String str) {
        this.i.remove(str);
    }

    public void j0(String str, Drawable drawable) {
        this.e.put(str, drawable);
    }

    public void k(String str) {
        this.f.remove(str);
    }

    public void k0(String str, UpperLayerOption upperLayerOption) {
        this.f376n.put(str, upperLayerOption);
    }

    public void l(String str) {
        this.f380r.remove(str);
    }

    public void l0(String str, VideoFragmentCreate videoFragmentCreate) {
        this.f375m.put(str, videoFragmentCreate);
    }

    public void m(String str) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, OpenImageDetail> entry : this.f379q.entrySet()) {
            if (entry.getKey().contains(str)) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f379q.remove((String) it.next());
        }
    }

    public void n(String str) {
        this.f378p.remove(str);
    }

    public void o(String str) {
        this.g.remove(str);
    }

    public void p(String str) {
        this.f383u.remove(str);
    }

    public void q(String str) {
        this.e.remove(str);
    }

    public void r(String str) {
        this.f376n.remove(str);
    }

    public void s(String str) {
        this.f375m.remove(str);
    }

    public CloseParams t(String str) {
        return this.f382t.get(str);
    }

    public Drawable u(String str) {
        return this.c.get(str);
    }

    public String v(String str) {
        return this.d.get(str);
    }

    public DownloadParams w(String str) {
        return this.f381s.get(str);
    }

    public ImageFragmentCreate x(String str) {
        return this.f374l.get(str);
    }

    public boolean y(String str) {
        Boolean bool;
        if (!this.a.containsKey(str) || (bool = this.a.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
