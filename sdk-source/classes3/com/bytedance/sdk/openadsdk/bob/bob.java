package com.bytedance.sdk.openadsdk.bob;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements ha {
    private fou bob;
    private ha.kq csi;
    private boolean fou;
    public vvw kq;
    private final Context oq;

    public bob(Context context, String str, List<FilterWord> list, String str2, uml umlVar) {
        this.oq = context;
        kq(str, list, str2, umlVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou() {
        Context context = this.oq;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.kq.isShowing()) {
            return;
        }
        this.kq.show();
    }

    private void kq(String str, List<FilterWord> list, String str2, uml umlVar) {
        this.bob = new fou(this.oq, str, list);
        vvw vvwVar = new vvw(this.oq, this.bob.getDislikeManager());
        this.kq = vvwVar;
        vvwVar.kq(str2, umlVar);
        this.kq.kq(new vvw.kq() { // from class: com.bytedance.sdk.openadsdk.bob.bob.1
            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void bob() {
                bob.this.kq();
            }

            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void kq() {
            }

            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void oq() {
                bob.this.kq();
            }

            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void kq(int i, FilterWord filterWord, String str3) {
                bob.this.bob.onSuggestionSubmit(str3);
                bob.this.kq();
            }
        });
        this.bob.kq(new fou.kq() { // from class: com.bytedance.sdk.openadsdk.bob.bob.2
            @Override // com.bytedance.sdk.openadsdk.bob.fou.kq
            public void kq() {
                bob.this.kq(true);
                if (bob.this.bob != null && bob.this.bob.isShowing()) {
                    bob.this.bob.hide();
                }
                bob.this.fou();
            }

            @Override // com.bytedance.sdk.openadsdk.bob.fou.kq
            public void oq() {
                try {
                    if (bob.this.csi != null) {
                        bob.this.csi.kq();
                    }
                } catch (Throwable th) {
                    fax.kq("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.bob.fou.kq
            public void kq(int i, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && bob.this.csi != null) {
                        bob.this.csi.kq(i, filterWord.getName());
                    }
                    filterWord.getName();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public boolean bob() {
        return this.fou;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ha
    public void oq() {
        fou fouVar = this.bob;
        if (fouVar != null) {
            fouVar.destroy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ha
    public void kq() {
        Context context = this.oq;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.bob.isShowing()) {
            return;
        }
        this.bob.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ha
    public void kq(ha.kq kqVar) {
        this.csi = kqVar;
    }

    public void kq(String str) {
        fou fouVar = this.bob;
        if (fouVar != null) {
            fouVar.kq(str);
        }
    }

    public void kq(boolean z2) {
        this.fou = z2;
    }
}
