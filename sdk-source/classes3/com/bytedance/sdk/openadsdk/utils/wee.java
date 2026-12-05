package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wee {

    public class kq implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ boolean bob;
        View kq = null;
        final /* synthetic */ ViewGroup oq;

        public kq(ViewGroup viewGroup, boolean z2) {
            this.oq = viewGroup;
            this.bob = z2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                oq oqVar = (oq) this.oq.getTag(520093765);
                if (this.kq == null) {
                    ViewGroup viewGroup = this.oq;
                    wee.oq(viewGroup, oqVar, (Integer) viewGroup.getTag(520093766), this.bob);
                    return;
                }
                Rect rect = new Rect();
                this.kq.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                this.oq.getGlobalVisibleRect(rect2);
                if (rect.contains(rect2)) {
                    if (oqVar != null) {
                        oqVar.kq(this.oq, false);
                    }
                    this.oq.setTag(520093763, Boolean.FALSE);
                } else {
                    if (oqVar != null) {
                        oqVar.kq(this.oq, true);
                    }
                    this.oq.setTag(520093763, Boolean.TRUE);
                }
            } catch (Exception e) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.oq.getTag(520093765), "ViewUtils", e);
            }
        }
    }

    public interface oq {
        void kq();

        void kq(View view, boolean z2);

        void kq(boolean z2);

        void oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(View view, oq oqVar, Integer num, boolean z2) {
        if (oqVar == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        oqVar.kq(view, kq(view, num.intValue(), z2));
    }

    public static void kq(final ViewGroup viewGroup, boolean z2, int i, final boolean z3, oq oqVar, List<ViewGroup> list) {
        viewGroup.setTag(520093765, oqVar);
        viewGroup.setTag(520093766, Integer.valueOf(i));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final kq kqVar = new kq(viewGroup, z3);
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                list.get(i2).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.wee.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        kqVar.kq = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        kqVar.kq = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(kqVar);
        if (z2) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.wee.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        oq oqVar2 = (oq) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        wee.oq(viewGroup2, oqVar2, (Integer) viewGroup2.getTag(520093766), z3);
                    } catch (Exception e) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.wee.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z4) {
                try {
                    oq oqVar2 = (oq) viewGroup.getTag(520093765);
                    if (oqVar2 != null) {
                        oqVar2.kq(z4);
                        ViewGroup viewGroup2 = viewGroup;
                        wee.oq(viewGroup2, oqVar2, (Integer) viewGroup2.getTag(520093766), z3);
                    }
                } catch (Exception e) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.wee.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                oq oqVar2 = (oq) viewGroup.getTag(520093765);
                if (oqVar2 != null) {
                    oqVar2.kq();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                oq oqVar2 = (oq) viewGroup.getTag(520093765);
                if (oqVar2 != null) {
                    oqVar2.oq();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    private static boolean kq(View view, int i, boolean z2) {
        return com.bytedance.sdk.openadsdk.core.xn.kq(view, 20, i, z2);
    }

    public static ArrayList<View> kq(View view, int i) {
        ArrayList<View> arrayList = new ArrayList<>();
        if (view != null && i > 0) {
            Object parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < viewGroup.getChildCount(); iIndexOfChild++) {
                    arrayList.add(viewGroup.getChildAt(iIndexOfChild));
                }
            }
            if (i > 1 && parent != null) {
                arrayList.addAll(kq((View) parent, i - 1));
            }
        }
        return arrayList;
    }

    public static View kq(View view, Class<? extends View> cls) {
        Object parent;
        if (view == null || cls == null || (parent = view.getParent()) == null) {
            return null;
        }
        if (cls.isInstance(parent)) {
            return (View) parent;
        }
        return kq((View) parent, cls);
    }
}
