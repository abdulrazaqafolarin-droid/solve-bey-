package com.bytedance.sdk.openadsdk.gm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.csi.mxq;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.oq.kq.kq.kq.csi;
import com.bytedance.sdk.component.oq.kq.kq.kq.nn;
import com.bytedance.sdk.component.oq.kq.suf;
import com.bytedance.sdk.component.oq.kq.syt;
import com.bytedance.sdk.component.oq.kq.vvw;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.wcx;
import com.bytedance.sdk.openadsdk.core.nb;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.gm.kq.bob;
import com.bytedance.sdk.openadsdk.multipro.fou.fou;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile oq kq;
    private bob bob;
    private final Map<String, JSONObject> fou = new HashMap();
    private final com.bytedance.sdk.component.rjo.kq oq;

    public class kq implements syt {
        public kq() {
        }

        @Override // com.bytedance.sdk.component.oq.kq.syt
        public suf kq(syt.kq kqVar) throws IOException {
            JSONObject jSONObjectKq;
            vvw vvwVarKq = kqVar.kq();
            if (vvwVarKq.oq() != null && !vvwVarKq.oq().fou().isEmpty()) {
                List<String> listFou = vvwVarKq.oq().fou();
                StringBuilder sb = new StringBuilder();
                for (String str : listFou) {
                    sb.append("/");
                    sb.append(str);
                }
                String string = sb.toString();
                if (!TextUtils.isEmpty(string) && string.equals("/monitor/collect/c/session")) {
                    return kqVar.kq(vvwVarKq);
                }
            }
            vvw.kq kqVarDgq = vvwVarKq.dgq();
            String strOq = fou.oq("ttopenadsdk", "key_ipv6", "");
            if (!TextUtils.isEmpty(strOq) && (jSONObjectKq = oq.this.kq(strOq)) != null) {
                kqVarDgq.oq("transfer-param", jSONObjectKq.optString("message"));
                if (jSONObjectKq.optInt("cypher") == 4) {
                    kqVarDgq.oq("cypher", "4");
                } else {
                    kqVarDgq.oq("cypher", "3");
                }
            }
            try {
                kqVarDgq.oq("x-pangle-target-idc", ubx.bob().oz());
            } catch (Throwable unused) {
            }
            return kqVar.kq(kqVarDgq.oq());
        }
    }

    private oq(Context context) {
        int iKq = kq();
        com.bytedance.sdk.component.rjo.kq.C0045kq c0045kq = new com.bytedance.sdk.component.rjo.kq.C0045kq();
        long j = iKq;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.rjo.kq kqVarKq = c0045kq.kq(j, timeUnit).oq(j, timeUnit).bob(j, timeUnit).kq(new kq()).kq(true).kq();
        this.oq = kqVarKq;
        com.bytedance.sdk.component.oq.kq.kq.kq.kq.kq(new nn() { // from class: com.bytedance.sdk.openadsdk.gm.oq.1
            @Override // com.bytedance.sdk.component.oq.kq.kq.kq.nn
            public ExecutorService kq() {
                if (ubx.bob().jhy()) {
                    return nz.ubx();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.oq.kq.kq.kq.nn
            public boolean oq() {
                return ubx.bob().jhy();
            }
        });
        com.bytedance.sdk.component.rjo.kq.kq(new csi() { // from class: com.bytedance.sdk.openadsdk.gm.oq.2
            @Override // com.bytedance.sdk.component.oq.kq.kq.kq.csi
            public boolean kq() {
                return com.bytedance.sdk.openadsdk.jhe.kq.kq("net_http_protocol", 0) == 1;
            }
        });
        com.bytedance.sdk.component.oq.kq.fou fouVarKq = kqVarKq.rhi().kq();
        if (fouVarKq != null) {
            fouVarKq.kq(32);
        }
    }

    private void csi() {
        if (this.bob == null) {
            this.bob = new bob();
        }
    }

    public static oq oq() {
        if (kq == null) {
            synchronized (oq.class) {
                try {
                    if (kq == null) {
                        kq = new oq(sns.kq());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public com.bytedance.sdk.component.rjo.kq bob() {
        return this.oq;
    }

    public bob fou() {
        csi();
        return this.bob;
    }

    public int kq() {
        try {
            return com.bytedance.sdk.openadsdk.jhe.kq.kq("net_time_out", 10000);
        } catch (Throwable unused) {
            return 10000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject kq(String str) {
        JSONObject jSONObject = this.fou.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ipv6", str);
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject2, new nb(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        this.fou.put(str, jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    public void kq(String str, int i, int i2, ImageView imageView, uml umlVar) {
        com.bytedance.sdk.openadsdk.nn.fou.kq(str).kq(i).oq(i2).csi(bss.csi(sns.kq())).fou(bss.bob(sns.kq())).bob(1).kq(com.bytedance.sdk.openadsdk.nn.bob.kq(umlVar, str, imageView));
    }

    public void kq(int i, final ImageView imageView, final uml umlVar) {
        if (umlVar == null || !TextUtils.isEmpty(umlVar.mq())) {
            com.bytedance.sdk.openadsdk.nn.fou.kq(umlVar.mq()).kq(i).oq(i).csi(bss.csi(sns.kq())).fou(bss.bob(sns.kq())).bob(1).kq(com.bytedance.sdk.openadsdk.nn.bob.kq(umlVar, umlVar.mq(), imageView));
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gm.oq.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (imageView.getDrawable() != null) {
                            Intent intent = new Intent();
                            String strJhe = umlVar.jhe();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(strJhe));
                            try {
                                com.bytedance.sdk.component.utils.oq.kq(sns.kq(), intent, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    public void kq(wcx wcxVar, ImageView imageView, uml umlVar) {
        if (wcxVar == null || TextUtils.isEmpty(wcxVar.kq()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.nn.fou.kq(wcxVar).bob(1).kq(com.bytedance.sdk.openadsdk.nn.bob.kq(umlVar, wcxVar.kq(), imageView));
    }

    public void kq(wcx wcxVar, ImageView imageView, uml umlVar, mxq mxqVar) {
        if (wcxVar == null || TextUtils.isEmpty(wcxVar.kq()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.nn.fou.kq(wcxVar).bob(1).kq(com.bytedance.sdk.openadsdk.nn.bob.kq(umlVar, wcxVar.kq(), imageView, mxqVar));
    }

    public void kq(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.nn.fou.kq(str).bob(2).kq(new com.bytedance.sdk.component.csi.syt() { // from class: com.bytedance.sdk.openadsdk.gm.oq.5
            @Override // com.bytedance.sdk.component.csi.syt
            public Bitmap kq(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.fou.kq.kq(view2.getContext(), bitmap, 10);
            }
        }).kq(new mxq() { // from class: com.bytedance.sdk.openadsdk.gm.oq.4
            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(int i, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                final View view2;
                if (ubxVar == null) {
                    return;
                }
                final Object objOq = ubxVar.oq();
                if (!(objOq instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (!nz.rhi()) {
                    view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gm.oq.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            View view3 = view2;
                            if (view3 instanceof ImageView) {
                                ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objOq));
                            } else {
                                view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objOq));
                            }
                        }
                    });
                } else if (view2 instanceof ImageView) {
                    ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objOq));
                } else {
                    view2.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objOq));
                }
            }
        });
    }
}
