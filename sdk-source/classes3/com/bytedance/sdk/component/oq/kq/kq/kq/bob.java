package com.bytedance.sdk.component.oq.kq.kq.kq;

import com.bytedance.sdk.component.oq.kq.suf;
import com.bytedance.sdk.component.oq.kq.vvw;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements com.bytedance.sdk.component.oq.kq.syt.kq {
    int bob = 0;
    List<com.bytedance.sdk.component.oq.kq.syt> kq;
    vvw oq;

    public bob(List<com.bytedance.sdk.component.oq.kq.syt> list, vvw vvwVar) {
        this.kq = list;
        this.oq = vvwVar;
    }

    @Override // com.bytedance.sdk.component.oq.kq.syt.kq
    public vvw kq() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.oq.kq.syt.kq
    public suf kq(vvw vvwVar) throws IOException {
        this.oq = vvwVar;
        int i = this.bob + 1;
        this.bob = i;
        if (i >= this.kq.size()) {
            return null;
        }
        return this.kq.get(this.bob).kq(this);
    }
}
