package com.bytedance.sdk.openadsdk.kq.oq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.mxq;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.fgm;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends PAGNativeAd {
    protected final Context bob;
    protected int csi;
    private boolean dgq;
    protected kq fou;
    protected mxq kq;
    protected final uml oq;
    protected int rhi;
    protected String rjo;
    private boolean syt;

    public syt(@NonNull Context context, @NonNull uml umlVar, int i, boolean z2) {
        this.oq = umlVar;
        this.bob = context;
        this.csi = i;
        this.rhi = umlVar.tt();
        String strBob = wol.bob(i);
        this.rjo = strBob;
        if (z2) {
            this.fou = new kq(context, umlVar, strBob);
            this.kq = new mxq(context, this, umlVar, kq(i), this.fou);
        }
    }

    private List<View> kq(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        uml umlVar = this.oq;
        if (umlVar == null || umlVar.ll() == null) {
            return null;
        }
        try {
            return this.oq.ll().get(str);
        } catch (Throwable th) {
            fax.bob("TTNativeAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        uml umlVar = this.oq;
        if (umlVar != null) {
            return umlVar.ll();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new fou(syt());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.dgq) {
            return;
        }
        fgm.kq(this.oq, d, str, str2);
        this.dgq = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null || list == null || list.size() <= 0) {
            return;
        }
        kq(viewGroup, null, list, list2, view, new rjo(pAGNativeAdInteractionListener));
    }

    public boolean rjo() {
        uml umlVar = this.oq;
        return (umlVar == null || umlVar.wqw() == 5 || sns.fou().bob(this.rhi) != 1) ? false : true;
    }

    public kq syt() {
        return this.fou;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.syt) {
            return;
        }
        fgm.kq(this.oq, d);
        this.syt = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    private String kq(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i != 2) {
            return "embeded_ad";
        }
        return "interaction";
    }

    public void kq(String str) {
        this.rjo = str;
    }

    public void kq(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final rhi rhiVar) {
        if (viewGroup == null || list2 == null || list2.size() <= 0) {
            return;
        }
        if (rjo()) {
            list3 = kq(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && rhiVar != null && rhiVar.oq()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.kq.oq.syt.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String strKq = ebt.kq();
                    TTDelegateActivity.kq(syt.this.oq, strKq, new com.bytedance.sdk.openadsdk.core.fou.rjo.kq() { // from class: com.bytedance.sdk.openadsdk.kq.oq.syt.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.fou.rjo.kq
                        public void kq() {
                            rhiVar.kq();
                            dgq.oq().rhi(strKq);
                            PAGMediaView pAGMediaViewKq = syt.this.syt().kq();
                            if (pAGMediaViewKq != null) {
                                pAGMediaViewKq.close();
                            }
                        }
                    });
                }
            });
        }
        this.kq.kq(viewGroup, list, list2, list4, rhiVar);
        uml umlVar = this.oq;
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(viewGroup, this.oq, (umlVar == null || umlVar.fm() != 2) ? null : new com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.oq.mz()));
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }
}
