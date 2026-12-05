package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw {
    private static String kq;
    private static String oq;

    public static String bob() {
        Map<String, com.bytedance.sdk.component.adexpress.kq.bob.kq> mapKq;
        com.bytedance.sdk.component.adexpress.kq.bob.kq kqVar;
        String strBob;
        if (oq == null) {
            oq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.kq.bob.kq kqVarOq = com.bytedance.sdk.component.adexpress.kq.oq.syt.oq();
        if (kqVarOq != null && (mapKq = kqVarOq.kq()) != null && (kqVar = mapKq.get("v3")) != null && (strBob = kqVar.bob()) != null && !strBob.equals(oq)) {
            oq = strBob;
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_sp", "js_render_v3_ver", strBob);
        }
        return oq;
    }

    public static void kq() {
        com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().kq(new com.bytedance.sdk.component.adexpress.kq.kq.oq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.1
            @Override // com.bytedance.sdk.component.adexpress.kq.kq.oq
            public int kq(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.oq
            public Cursor kq(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.bob(com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.oq
            public int kq(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.oq
            public void kq(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().kq(new com.bytedance.sdk.component.adexpress.kq.kq.bob() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.2

            /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.dgq.vvw$2$1, reason: invalid class name */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ int bob;
                final /* synthetic */ MessageQueue[] kq;
                final /* synthetic */ int oq;

                public AnonymousClass1(MessageQueue[] messageQueueArr, int i, int i2) {
                    this.kq = messageQueueArr;
                    this.oq = i;
                    this.bob = i2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.kq[0] = Looper.myQueue();
                    kq(this.kq[0], this.oq, this.bob);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public Handler bob() {
                return com.bytedance.sdk.openadsdk.core.suf.bob();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public com.bytedance.sdk.component.adexpress.kq.bob.kq csi() {
                return com.bytedance.sdk.openadsdk.core.sns.bob().kq();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int dgq() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public void fou() {
                int iHlh = com.bytedance.sdk.openadsdk.core.sns.fou().hlh();
                int iQdf = com.bytedance.sdk.openadsdk.core.sns.fou().qdf();
                if (iHlh == 0 && iQdf == 0) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.csi.csi.kq().kq(iHlh);
                com.bytedance.sdk.component.adexpress.csi.csi.kq().oq(iQdf);
                int iRhi = com.bytedance.sdk.openadsdk.jhe.kq.rhi();
                int iCsi = com.bytedance.sdk.openadsdk.jhe.kq.csi();
                if (iRhi == 0 && iCsi == 0) {
                    return;
                }
                kq(com.bytedance.sdk.openadsdk.core.suf.bob().getLooper().getQueue(), iCsi, iRhi);
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int mxq() {
                return bss.csi(com.bytedance.sdk.openadsdk.core.sns.kq());
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int nn() {
                return com.bytedance.sdk.openadsdk.core.sns.fou().hlh();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int nze() {
                return bss.bob(com.bytedance.sdk.openadsdk.core.sns.kq());
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public com.bytedance.sdk.component.rjo.oq.kq rhi() {
                com.bytedance.sdk.component.rjo.oq.kq kqVarFou = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().fou();
                kqVarFou.kq(8);
                kqVarFou.kq("express_down");
                return kqVarFou;
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public com.bytedance.sdk.component.rjo.oq.oq rjo() {
                com.bytedance.sdk.component.rjo.oq.oq oqVarBob = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().bob();
                oqVarBob.kq(8);
                oqVarBob.kq("express_get");
                return oqVarBob;
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int sns() {
                return com.bytedance.sdk.openadsdk.jhe.kq.kq("gaussian_blur_type", 0);
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public ExecutorService suf() {
                return nz.nn();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public String syt() {
                return com.bytedance.sdk.openadsdk.core.dgq.oq().fou();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int ubx() {
                return com.bytedance.sdk.openadsdk.core.sns.fou().qdf();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int vvw() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public ExecutorService wki() {
                return nz.csi();
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public Context oq() {
                return com.bytedance.sdk.openadsdk.core.sns.kq();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void oq(final MessageQueue messageQueue, final int i) {
                if (messageQueue == null || i <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.2.4
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.kq.oq(i, false, messageQueue).oq();
                        return false;
                    }
                });
            }

            @Override // com.bytedance.sdk.component.adexpress.kq.kq.bob
            public int kq() {
                if (com.bytedance.sdk.openadsdk.core.sns.fou() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.sns.fou().rhi();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void kq(final MessageQueue messageQueue, final int i, final int i2) {
                if (messageQueue != null) {
                    final int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("ad_load_and_render_opt", "w_p_delay", 500);
                    Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            oq(messageQueue, i);
                            kq(messageQueue, i2);
                        }
                    };
                    if (iKq > 0) {
                        com.bytedance.sdk.openadsdk.core.suf.bob().postDelayed(runnable, iKq);
                    } else {
                        runnable.run();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void kq(final MessageQueue messageQueue, final int i) {
                if (messageQueue == null || i <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.2.3
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.kq.oq(i, true, messageQueue).oq();
                        return false;
                    }
                });
            }
        });
        com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().kq(new com.bytedance.sdk.component.adexpress.kq.kq.fou() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.3
            @Override // com.bytedance.sdk.component.adexpress.kq.kq.fou
            public void kq(int i) {
                com.bytedance.sdk.openadsdk.mxq.bob.kq().kq(com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().oq(i).rhi(com.bytedance.sdk.openadsdk.core.syt.kq(i)));
            }
        });
        com.bytedance.sdk.component.dgq.kq.kq.kq().kq(new com.bytedance.sdk.component.dgq.kq.oq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.4
            @Override // com.bytedance.sdk.component.dgq.kq.oq
            public void kq(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.fou.bob.bob(com.bytedance.sdk.openadsdk.utils.oq.bob(), str, str2, jSONObject);
            }

            @Override // com.bytedance.sdk.component.dgq.kq.oq
            public void kq(com.bytedance.sdk.component.dgq.oq.kq kqVar, String str, String str2, JSONObject jSONObject, long j) {
                com.bytedance.sdk.openadsdk.core.model.uml umlVar = new com.bytedance.sdk.openadsdk.core.model.uml();
                umlVar.rs(kqVar.kq());
                umlVar.ebt(kqVar.oq());
                umlVar.uml(kqVar.bob());
                umlVar.nb(kqVar.fou());
                com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, str, str2, jSONObject, j);
            }

            @Override // com.bytedance.sdk.component.dgq.kq.oq
            public void kq(com.bytedance.sdk.component.dgq.oq.kq kqVar, String str, final String str2, final JSONObject jSONObject, final JSONObject jSONObject2) {
                if (kqVar != null) {
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar = new com.bytedance.sdk.openadsdk.core.model.uml();
                    umlVar.rs(kqVar.kq());
                    umlVar.ebt(kqVar.oq());
                    umlVar.uml(kqVar.bob());
                    umlVar.nb(kqVar.fou());
                    com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.vvw.4.1
                        @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                        public JSONObject bob() {
                            return jSONObject2;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                        public JSONObject kq() {
                            return jSONObject;
                        }
                    });
                }
            }
        });
    }

    @NonNull
    public static String oq() {
        String strBob;
        if (kq == null) {
            kq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.kq.bob.kq kqVarOq = com.bytedance.sdk.component.adexpress.kq.oq.syt.oq();
        if (kqVarOq != null && (strBob = kqVarOq.bob()) != null && !strBob.equals(kq)) {
            kq = strBob;
            com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_sp", "js_render_ver", strBob);
        }
        return kq;
    }
}
