package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ibd;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.ou;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.mq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq<L, A> {
    protected com.bytedance.sdk.component.syt.syt fou;
    protected final Context kq;
    protected final AtomicBoolean oq = new AtomicBoolean(false);
    protected final List<kq<L, A>.fou> bob = Collections.synchronizedList(new ArrayList());
    private final ibd.kq csi = new ibd.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.2
        @Override // com.bytedance.sdk.component.utils.ibd.kq
        public void kq(Context context, Intent intent, boolean z2, int i) {
            if (z2) {
                kq kqVar = kq.this;
                if (kqVar.fou == null) {
                    kqVar.fou = new oq("net connect task", kqVar.bob);
                    com.bytedance.sdk.component.utils.dgq.kq().post(kq.this.fou);
                }
            }
        }
    };

    public class bob {
        protected final AtomicInteger bob;
        protected final com.bytedance.sdk.openadsdk.core.model.kq fou;
        protected final kq<L, A>.C0054kq kq;
        protected final AtomicBoolean oq;

        private int kq() {
            if (!this.fou.csi()) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.fou.fou().size(); i2++) {
                uml umlVar = this.fou.fou().get(i2);
                if (umlVar != null && !ha.bob(umlVar) && umlVar.job() != null) {
                    i++;
                }
            }
            return i;
        }

        private bob(kq<L, A>.C0054kq c0054kq, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
            this.oq = new AtomicBoolean(false);
            this.kq = c0054kq;
            this.fou = kqVar;
            this.bob = new AtomicInteger(kq());
        }

        public void kq(int i, String str) {
            if (this.bob.decrementAndGet() > 0 || !this.oq.compareAndSet(false, true)) {
                return;
            }
            this.kq.kq(i, str);
            com.bytedance.sdk.openadsdk.mxq.bob.kq("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.bob.1
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                @Nullable
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", bob.this.fou.oq());
                    return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("choose_ad_load_error").oq(jSONObject.toString());
                }
            });
        }

        public void kq(A a) {
            this.bob.decrementAndGet();
            if (this.kq == null || !this.oq.compareAndSet(false, true)) {
                return;
            }
            this.kq.kq(a);
        }
    }

    public class fou extends com.bytedance.sdk.component.syt.syt {
        final com.bytedance.sdk.openadsdk.core.model.kq bob;
        final uml kq;
        final AdSlot oq;

        public fou(uml umlVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
            super("VideoPreloadTask");
            this.kq = umlVar;
            this.oq = adSlot;
            this.bob = kqVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            uml umlVar = this.kq;
            if (umlVar == null || umlVar.job() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.kq.mku()).kq(), this.kq);
            oqVarKq.kq("material_meta", this.kq);
            oqVarKq.kq("ad_slot", this.oq);
            com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.fou.1
                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                    suf sufVarKq = kq.this.kq();
                    fou fouVar = fou.this;
                    sufVarKq.kq(fouVar.oq, fouVar.bob);
                }
            });
        }
    }

    public class oq extends com.bytedance.sdk.component.syt.syt {
        private final List<kq<L, A>.fou> oq;

        public oq(String str, List<kq<L, A>.fou> list) {
            super(str);
            this.oq = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<kq<L, A>.fou> list = this.oq;
            if (list == null || list.isEmpty()) {
                kq.this.fou = null;
                return;
            }
            ArrayList arrayList = new ArrayList(this.oq);
            this.oq.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((fou) it.next()).run();
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.fax.kq("BVL", "continue download task error", e);
                }
            }
            kq.this.fou = null;
        }
    }

    public kq(Context context) {
        this.kq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context.getApplicationContext();
        bob();
    }

    private void bob(final AdSlot adSlot) {
        if (kq().oq(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, kq(adSlot, true), oq(), new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.3
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() == null || kqVar.fou().isEmpty()) {
                    return;
                }
                kq kqVar2 = kq.this;
                kq.this.kq(kqVar, kqVar2.kq(kqVar2.kq, kqVar, adSlot), adSlot, true, (Object) null);
            }
        });
    }

    private void fou(final AdSlot adSlot, final L l2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, kq(adSlot, false), oq(), new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.6
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                Object obj = l2;
                if (obj != null) {
                    kq.this.kq(obj, i, str);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
                    kq kqVar2 = kq.this;
                    Object objKq = kqVar2.kq(kqVar2.kq, kqVar, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(kqVar.fou().isEmpty() ? null : kqVar.fou().get(0));
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVar.rhi(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (l2 != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                        kq.this.kq(adSlot, kqVar, l2, objKq, false);
                    }
                    kq.this.kq(kqVar, objKq, adSlot, false, l2);
                    return;
                }
                Object obj = l2;
                if (obj != null) {
                    kq.this.kq(obj, -3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
                    bobVar.kq(-3);
                    bobVar.bob(kq.this.rhi());
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                }
            }
        });
    }

    private void oq(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, kq(adSlot, true), oq(), (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.1
            boolean kq = false;

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                return kq.this.kq().kq(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                boolean zKq = kq.this.kq().kq(kqVar);
                this.kq = zKq;
                return zKq;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (this.kq || kqVar.fou() == null || kqVar.fou().isEmpty()) {
                    return;
                }
                kq kqVar2 = kq.this;
                kq.this.kq(kqVar, kqVar2.kq(kqVar2.kq, kqVar, adSlot), adSlot, true, (Object) null);
            }
        });
    }

    public void csi() {
        try {
            kq().kq();
        } catch (Throwable unused) {
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.fou != null) {
            try {
                com.bytedance.sdk.component.utils.dgq.kq().removeCallbacks(this.fou);
            } catch (Throwable unused) {
            }
            this.fou = null;
        }
        fou();
    }

    public abstract suf kq();

    public abstract A kq(Context context, com.bytedance.sdk.openadsdk.core.model.kq kqVar, AdSlot adSlot);

    public abstract Object kq(A a);

    public abstract void kq(L l2, int i, String str);

    public abstract void kq(L l2, Object obj);

    public abstract int oq();

    public abstract void oq(A a);

    public abstract int rhi();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.kq$kq, reason: collision with other inner class name */
    public class C0054kq {
        protected final L bob;
        protected final boolean fou;
        protected final AdSlot kq;
        protected final com.bytedance.sdk.openadsdk.core.model.kq oq;

        public C0054kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar, L l2, boolean z2) {
            this.kq = adSlot;
            this.oq = kqVar;
            this.bob = l2;
            this.fou = z2;
        }

        public void kq(int i, String str) {
            L l2 = this.bob;
            if (l2 != null) {
                kq.this.kq(l2, i, str);
            }
        }

        public void kq(A a) {
            kq.this.kq(this.kq, this.oq, this.bob, a, this.fou);
        }
    }

    private void oq(final AdSlot adSlot, final L l2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, kq(adSlot, false), oq(), (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.4
            boolean kq = false;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                Object obj = l2;
                if (obj != null) {
                    kq.this.kq(obj, i, str);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
                    kq kqVar2 = kq.this;
                    Object objKq = kqVar2.kq(kqVar2.kq, kqVar, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(kqVar.fou().isEmpty() ? null : kqVar.fou().get(0));
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVar.rhi(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (l2 != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                        kq.this.kq(adSlot, kqVar, l2, objKq, this.kq);
                    }
                    kq.this.kq(kqVar, objKq, adSlot, false, l2);
                    return;
                }
                Object obj = l2;
                if (obj != null) {
                    kq.this.kq(obj, -3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
                    bobVar.kq(-3);
                    bobVar.bob(kq.this.rhi());
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strKq = kq.this.kq().kq(adSlot.getCodeId(), true);
                TextUtils.isEmpty(strKq);
                if (TextUtils.isEmpty(strKq)) {
                    return null;
                }
                return strKq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                this.kq = kq.this.kq().kq(kqVar);
                return this.kq;
            }
        });
    }

    public void kq(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            oq(adSlot);
        } else {
            bob(adSlot);
        }
    }

    private void bob(AdSlot adSlot, L l2) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (kqVarOq = kq().oq(adSlot.getCodeId(), true)) != null && kqVarOq.csi()) {
            kq(adSlot, kqVarOq, l2);
        } else {
            fou(adSlot, l2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(AdSlot adSlot) {
        kq().kq(adSlot.getCodeId());
    }

    public void fou() {
        if (this.oq.get()) {
            this.oq.set(false);
            try {
                ibd.kq(this.csi);
            } catch (Exception unused) {
            }
        }
    }

    public void kq(AdSlot adSlot, L l2) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            Objects.toString(adSlot);
            Objects.toString(l2);
            oq(adSlot, l2);
        } else {
            Objects.toString(adSlot);
            Objects.toString(l2);
            bob(adSlot, l2);
        }
    }

    public void bob() {
        if (this.oq.get()) {
            return;
        }
        this.oq.set(true);
        ibd.kq(this.csi, this.kq);
    }

    private void kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar, L l2) {
        uml umlVarRhi = kqVar.rhi();
        for (uml umlVar : kqVar.fou()) {
            if (umlVar.clh() == null) {
                umlVar.kq(adSlot);
            }
        }
        A aKq = kq(this.kq, kqVar, adSlot);
        if (!ha.bob(umlVarRhi)) {
            oq(aKq);
        }
        if (l2 != null) {
            com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(kqVar);
            if (com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                kq(adSlot, kqVar, (Object) l2, (Object) aKq, true);
            }
            kq<L, A>.bob bobVar = new bob(new C0054kq(adSlot, kqVar, l2, true), kqVar);
            for (int i = 0; i < kqVar.fou().size(); i++) {
                kq(kqVar.fou().get(i), adSlot, bobVar, aKq);
                if (kqVar.nn()) {
                    break;
                }
            }
        }
        for (final int i2 = 0; i2 < kqVar.fou().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kqVar.fou().get(i2), new com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.5
                @Override // com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq
                public void kq(boolean z2) {
                    com.bytedance.sdk.component.utils.fax.kq("BVL", "onCachedResponse: i=" + i2 + ", isSuccess=" + z2);
                }
            });
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, A a, AdSlot adSlot, boolean z2, L l2) {
        if (!z2) {
            com.bytedance.sdk.openadsdk.suf.kq.kq().kq(kqVar.rhi());
        }
        kq<L, A>.bob bobVar = new bob(new C0054kq(adSlot, kqVar, l2, false), kqVar);
        kq(kqVar);
        for (int i = 0; i < kqVar.fou().size(); i++) {
            uml umlVar = kqVar.fou().get(i);
            int iUi = umlVar.ui();
            if (i == 0 && iUi == 43) {
                umlVar.job().rhi(0);
            }
            kq(kqVar, umlVar, a, adSlot, z2, bobVar);
            if (kqVar.nn() && iUi != 43) {
                return;
            }
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        ou ouVarVvw = kqVar.vvw();
        int iMxq = kqVar.nn() ? 10 : 1;
        if (ouVarVvw != null) {
            iMxq = ouVarVvw.mxq();
        }
        for (final int i = 0; i < kqVar.fou().size() && i < iMxq; i++) {
            com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kqVar.fou().get(i), new com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.7
                @Override // com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq
                public void kq(boolean z2) {
                    com.bytedance.sdk.component.utils.fax.kq("BVL", "onCachedResponse: i=" + i + ", isSuccess=" + z2);
                }
            });
        }
    }

    private boolean kq(boolean z2, uml umlVar, AdSlot adSlot) {
        if (z2) {
            return !ha.bob(umlVar) && uml.csi(umlVar) && com.bytedance.sdk.openadsdk.core.sns.fou().ebt(adSlot.getCodeId()).fou == 1 && !com.bytedance.sdk.component.utils.wcx.fou(this.kq);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(kq<L, A>.bob bobVar) {
        return bobVar != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 1;
    }

    private void kq(uml umlVar, final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.kq kqVar, final A a, final boolean z2, final kq<L, A>.bob bobVar) {
        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
        oqVarKq.kq("material_meta", umlVar);
        oqVarKq.kq("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i) {
                kq.this.oq(a);
                if (z2) {
                    kq.this.kq().kq(adSlot, kqVar);
                } else if (kq.this.kq(bobVar)) {
                    bobVar.kq(a);
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i, String str) {
                if (kq.this.kq(bobVar)) {
                    bobVar.kq(i, str);
                }
            }
        });
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, uml umlVar, A a, AdSlot adSlot, boolean z2, kq<L, A>.bob bobVar) {
        if (kq(z2, umlVar, adSlot)) {
            kq((fou) new fou(umlVar, adSlot, kqVar));
            return;
        }
        boolean zKq = kq((bob) bobVar);
        if (ha.bob(umlVar)) {
            if (z2) {
                kq().kq(adSlot, kqVar);
            }
        } else if (uml.csi(umlVar)) {
            if (umlVar.job() == null) {
                return;
            }
            kq(umlVar, adSlot, kqVar, a, z2, bobVar);
            zKq = false;
        } else if (z2) {
            kq().kq(adSlot, kqVar);
        }
        if (zKq) {
            bobVar.kq(a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private void kq(uml umlVar, AdSlot adSlot, final kq<L, A>.bob bobVar, final A a) {
        boolean z2;
        boolean z3 = false;
        if (bobVar != null) {
            z2 = com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 1;
        }
        if (ha.bob(umlVar) || !uml.csi(umlVar)) {
            z3 = z2;
        } else {
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
            oqVarKq.kq("material_meta", umlVar);
            oqVarKq.kq("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.9
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i) {
                    if (bobVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                        return;
                    }
                    bobVar.kq(a);
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i, String str) {
                    if (bobVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                        return;
                    }
                    bobVar.kq(i, str);
                }
            });
        }
        if (z3) {
            bobVar.kq(a);
        }
    }

    public void kq(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.kq kqVar, L l2, A a, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.10
            @Override // java.lang.Runnable
            public void run() {
                if (z2) {
                    kq.this.fou(adSlot);
                } else {
                    kq.this.kq().kq(adSlot, kqVar);
                    kq.this.fou(adSlot);
                }
            }
        });
        if (l2 != null) {
            kq(l2, kq(a));
        }
    }

    public void kq(kq<L, A>.fou fouVar) {
        if (fouVar == null) {
            return;
        }
        if (this.bob.size() > 0) {
            this.bob.remove(0);
        }
        this.bob.add(fouVar);
    }

    public com.bytedance.sdk.openadsdk.core.model.ibd kq(AdSlot adSlot, boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        if (adSlot != null && (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd())) {
            ibdVar.dgq = 2;
        }
        if (oq() == 7) {
            ibdVar.oq = z2 ? 2 : 1;
        } else {
            ibdVar.bob = z2 ? 2 : 1;
        }
        return ibdVar;
    }

    public void kq(String str, uml umlVar) {
        kq().kq(str, umlVar);
    }
}
