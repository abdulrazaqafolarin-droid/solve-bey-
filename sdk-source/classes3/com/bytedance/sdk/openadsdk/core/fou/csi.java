package com.bytedance.sdk.openadsdk.core.fou;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.model.jhe;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private jhe kq;
    private rhi oq;
    private final rhi.oq rhi;
    private final View.OnAttachStateChangeListener rjo;
    private final rhi.kq syt;
    private List<kq> bob = new ArrayList();
    private final String fou = "BannerSwiperManager";
    private int csi = -1;

    public csi(jhe jheVar, Context context, int i, int i2) {
        rhi.oq oqVar = new rhi.oq() { // from class: com.bytedance.sdk.openadsdk.core.fou.csi.1
            @Override // com.bytedance.sdk.openadsdk.core.fou.rhi.oq
            public void kq(boolean z2) {
                try {
                    if (z2) {
                        csi.this.fou();
                    } else {
                        csi.this.bob();
                    }
                } catch (Throwable unused) {
                }
            }
        };
        this.rhi = oqVar;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.csi.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                csi.this.csi();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (csi.this.bob != null && !csi.this.bob.isEmpty()) {
                    for (int i3 = 0; i3 < csi.this.bob.size(); i3++) {
                        ((kq) csi.this.bob.get(i3)).rhi();
                    }
                }
                csi.this.csi = -1;
                if (csi.this.oq != null) {
                    csi.this.oq.fou();
                }
            }
        };
        this.rjo = onAttachStateChangeListener;
        rhi.kq kqVar = new rhi.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.csi.3
            @Override // com.bytedance.sdk.openadsdk.core.fou.rhi.kq
            public void kq(boolean z2) {
                if (z2) {
                    csi.this.fou();
                } else {
                    csi.this.bob();
                }
            }
        };
        this.syt = kqVar;
        this.kq = jheVar;
        rhi rhiVar = new rhi(context);
        this.oq = rhiVar;
        rhiVar.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.oq.setSwiperWindowFocusChangedListener(oqVar);
        this.oq.setSwiperVisibleChangeListener(kqVar);
        kq(context, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob() {
        rhi rhiVar;
        jhe jheVar = this.kq;
        if (jheVar != null && jheVar.oq() == 1 && (rhiVar = this.oq) != null) {
            rhiVar.rhi();
        }
        if (this.csi >= 0) {
            oq(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void csi() {
        if (this.kq == null) {
            this.kq = new jhe();
        }
        this.oq.kq(TextUtils.equals(this.kq.kq(), "vertical") ? 1 : 0).kq("dot").bob(false).fou(this.kq.fou() == 1).kq(this.kq.oq() == 1).bob(this.kq.dgq()).csi(this.kq.nn() == 1).fou(this.kq.syt()).oq(this.kq.bob() == 1).syt(this.kq.csi()).dgq(this.kq.rhi()).rjo(this.kq.rjo());
        this.oq.setOnPageChangeListener(new com.bytedance.adsdk.ugeno.rhi.bob() { // from class: com.bytedance.sdk.openadsdk.core.fou.csi.4
            @Override // com.bytedance.adsdk.ugeno.rhi.bob
            public void kq(boolean z2, int i, float f, int i2) {
            }

            @Override // com.bytedance.adsdk.ugeno.rhi.bob
            public void kq(boolean z2, int i, int i2, boolean z3, boolean z4) {
                csi.this.bob(i);
                csi.this.csi = i;
                csi.this.kq(i);
                csi.this.oq(i);
            }

            @Override // com.bytedance.adsdk.ugeno.rhi.bob
            public void kq(boolean z2, int i) {
                if (i == 1 || i == 2) {
                    csi.this.oq(-1);
                } else if (i == 0) {
                    csi csiVar = csi.this;
                    csiVar.kq(csiVar.csi);
                }
            }
        });
        oq(this.bob);
        this.oq.bob();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou() {
        rhi rhiVar;
        jhe jheVar = this.kq;
        if (jheVar != null && jheVar.oq() == 1 && (rhiVar = this.oq) != null) {
            rhiVar.csi();
        }
        int i = this.csi;
        if (i >= 0) {
            kq(i);
            oq(this.csi);
        }
    }

    public void kq(Context context, float f, float f2) {
        int iOq = bss.oq(context, f);
        int iOq2 = bss.oq(context, f2);
        ViewGroup.LayoutParams layoutParams = this.oq.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iOq, iOq2);
        }
        layoutParams.width = iOq;
        layoutParams.height = iOq2;
        this.oq.setLayoutParams(layoutParams);
    }

    public void oq(int i) {
        kq kqVar;
        for (int i2 = 0; i2 < this.bob.size(); i2++) {
            try {
                if (i2 != i && (kqVar = this.bob.get(i2)) != null) {
                    kqVar.dgq();
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(int i) {
        kq kqVar;
        try {
            int i2 = this.csi;
            if (i2 != -1 && i2 != i && (kqVar = this.bob.get(i2)) != null) {
                kqVar.fou();
                kqVar.syt();
            }
            kq kqVar2 = this.bob.get(i);
            if (kqVar2 != null) {
                kqVar2.csi();
            }
        } catch (Throwable unused) {
        }
    }

    private void oq(List<kq> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.oq.kq(list.get(i).kq());
        }
    }

    public void kq(List<kq> list) {
        this.bob = list;
    }

    public View oq() {
        return this.oq;
    }

    public void kq(final int i) {
        kq kqVar;
        try {
            final int size = this.bob.size();
            if (i < size && (kqVar = this.bob.get(i)) != null) {
                kqVar.kq(new com.bytedance.sdk.openadsdk.kq.kq.oq() { // from class: com.bytedance.sdk.openadsdk.core.fou.csi.5
                    @Override // com.bytedance.sdk.openadsdk.kq.kq.oq
                    public void kq() {
                        int i2 = i + 1;
                        if (i2 >= size) {
                            return;
                        }
                        csi.this.kq(i2);
                    }
                });
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void kq() {
        if (this.oq != null) {
            try {
                List<kq> list = this.bob;
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < this.bob.size(); i++) {
                        this.bob.get(i).rjo();
                    }
                }
                this.csi = -1;
                this.oq.fou();
                this.oq.setSwiperWindowFocusChangedListener(null);
                this.oq.setSwiperVisibleChangeListener(null);
                this.oq.removeOnAttachStateChangeListener(this.rjo);
                this.oq = null;
            } catch (Throwable unused) {
            }
        }
    }
}
