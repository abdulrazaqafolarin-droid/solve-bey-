package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.nze;
import com.bytedance.sdk.openadsdk.core.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTDelegateActivity extends TTBaseActivity {
    private static final Map<String, com.bytedance.sdk.openadsdk.core.fou.rjo.kq> fou = Collections.synchronizedMap(new HashMap());
    private ha bob;
    uml kq = null;
    private Intent oq;

    private void csi() {
        String strJnr;
        String strKq;
        String stringExtra;
        int intExtra = this.oq.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                strJnr = this.oq.getStringExtra("ext_info");
                strKq = this.oq.getStringExtra("filter_words");
                stringExtra = this.oq.getStringExtra("creative_info");
            } else {
                if (this.kq == null) {
                    this.kq = rs.kq().kq(rs.kq(this.oq));
                }
                uml umlVar = this.kq;
                if (umlVar == null) {
                    finish();
                    return;
                } else {
                    strJnr = umlVar.jnr();
                    strKq = com.bytedance.sdk.openadsdk.tool.kq.kq(this.kq.ok());
                    stringExtra = "";
                }
            }
            kq(strJnr, strKq, this.oq.getStringExtra("closed_listener_key"), stringExtra, this.kq);
        }
    }

    private void fou() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!suf.csi()) {
            finish();
            return;
        }
        fou();
        this.oq = getIntent();
        if (sns.kq() == null) {
            sns.oq(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ha haVar = this.bob;
        if (haVar != null) {
            haVar.oq();
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (sns.kq() == null) {
            sns.oq(this);
        }
        setIntent(intent);
        this.oq = intent;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ha haVar = this.bob;
        if ((haVar == null || ((com.bytedance.sdk.openadsdk.bob.bob) haVar).kq == null || !((com.bytedance.sdk.openadsdk.bob.bob) haVar).kq.isShowing()) && this.oq != null) {
            csi();
        }
    }

    public static void kq(uml umlVar, String str, com.bytedance.sdk.openadsdk.core.fou.rjo.kq kqVar) {
        if (umlVar == null) {
            return;
        }
        Intent intent = new Intent(sns.kq(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("closed_listener_key", str);
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            intent.putExtra("ext_info", umlVar.jnr());
            intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.kq.kq(umlVar.ok()));
            intent.putExtra("creative_info", umlVar.ezl().toString());
        } else {
            intent.putExtra("meta_index", rs.kq().kq(umlVar));
        }
        if (kqVar != null) {
            if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                com.bytedance.sdk.openadsdk.core.dgq.oq().kq(str, kqVar);
            } else {
                fou.put(str, kqVar);
            }
        }
        com.bytedance.sdk.component.utils.oq.kq(sns.kq(), intent, null);
    }

    public static void kq(uml umlVar, String str) {
        kq(umlVar, str, null);
    }

    private void kq(String str, String str2, final String str3, String str4, uml umlVar) {
        if (str2 != null && str != null && this.bob == null) {
            com.bytedance.sdk.openadsdk.bob.bob bobVar = new com.bytedance.sdk.openadsdk.bob.bob(this, str, com.bytedance.sdk.openadsdk.tool.kq.kq(str2), str4, umlVar);
            this.bob = bobVar;
            bobVar.kq(str3);
            this.bob.kq(new ha.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.ha.kq
                public void kq(int i, String str5) {
                    com.bytedance.sdk.openadsdk.core.fou.rjo.kq kqVarCsi;
                    if (TTDelegateActivity.fou != null && TTDelegateActivity.fou.size() > 0 && !TextUtils.isEmpty(str3) && !com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                        com.bytedance.sdk.openadsdk.core.fou.rjo.kq kqVar = (com.bytedance.sdk.openadsdk.core.fou.rjo.kq) TTDelegateActivity.fou.get(str3);
                        if (kqVar != null) {
                            kqVar.kq();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (kqVarCsi = com.bytedance.sdk.openadsdk.core.dgq.oq().csi(str3)) != null) {
                        kqVarCsi.kq();
                        com.bytedance.sdk.openadsdk.core.dgq.oq().rhi(str3);
                    }
                    TTDelegateActivity.this.kq(str3);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.ha.kq
                public void kq() {
                    if (!((com.bytedance.sdk.openadsdk.bob.bob) TTDelegateActivity.this.bob).bob()) {
                        TTDelegateActivity.this.kq(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.bob.bob) TTDelegateActivity.this.bob).kq(false);
                }
            });
        }
        ha haVar = this.bob;
        if (haVar != null) {
            haVar.kq();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(String str) {
        Map<String, com.bytedance.sdk.openadsdk.core.fou.rjo.kq> map = fou;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (nze.fou()) {
            map.size();
        }
    }
}
