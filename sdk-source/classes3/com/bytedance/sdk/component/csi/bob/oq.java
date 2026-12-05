package com.bytedance.sdk.component.csi.bob;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.csi.nn;
import com.bytedance.sdk.component.csi.nze;
import com.bytedance.sdk.component.csi.wcx;
import com.bytedance.sdk.component.csi.wki;
import com.bytedance.sdk.component.utils.mxq;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements nze {
    private volatile rhi kq;

    private oq() {
    }

    public static nze kq(Context context, wki wkiVar) {
        oq oqVar = new oq();
        oqVar.oq(context, wkiVar);
        return oqVar;
    }

    private void oq(Context context, wki wkiVar) {
        if (this.kq != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (wkiVar == null) {
            wkiVar = csi.kq(context);
        }
        this.kq = new rhi(context, wkiVar);
    }

    @Override // com.bytedance.sdk.component.csi.nze
    public nn kq(String str) {
        return new bob.oq(this.kq).bob(str);
    }

    @Override // com.bytedance.sdk.component.csi.nze
    public InputStream kq(String str, String str2) {
        if (this.kq != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = mxq.kq(str);
            }
            Collection<wcx> collectionOq = this.kq.oq();
            if (collectionOq != null) {
                Iterator<wcx> it = collectionOq.iterator();
                while (it.hasNext()) {
                    byte[] bArrKq = it.next().kq(str2);
                    if (bArrKq != null) {
                        return new ByteArrayInputStream(bArrKq);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.csi.bob> collectionBob = this.kq.bob();
            if (collectionBob != null) {
                Iterator<com.bytedance.sdk.component.csi.bob> it2 = collectionBob.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamKq = it2.next().kq(str2);
                    if (inputStreamKq != null) {
                        return inputStreamKq;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.csi.nze
    public boolean kq(String str, String str2, String str3) {
        if (this.kq == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = mxq.kq(str);
        }
        com.bytedance.sdk.component.csi.bob bobVarKq = this.kq.kq(str3);
        if (bobVarKq != null) {
            return bobVarKq.oq(str2);
        }
        return false;
    }
}
