package com.bytedance.sdk.openadsdk.core.wki.bob;

import com.bytedance.sdk.component.utils.rjo;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends com.bytedance.sdk.openadsdk.oq.oq {
    public bob(int i, int i2) {
        super(i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.oq.oq, com.bytedance.sdk.openadsdk.oq.kq
    public void kq(List<File> list) {
        int size = list.size();
        if (kq(0L, size)) {
            return;
        }
        for (File file : list) {
            rjo.bob(file);
            size--;
            if (kq(file, 0L, size)) {
                return;
            }
        }
    }

    public bob(int i, int i2, boolean z2) {
        super(i, i2);
        this.kq = z2;
    }
}
