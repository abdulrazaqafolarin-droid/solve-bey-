package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.fou, com.bytedance.sdk.component.adexpress.theme.kq {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private csi dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.rhi.kq mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.oq.ubx mRenderListener;
    private com.bytedance.sdk.component.adexpress.oq.wki mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.oq muteListener;
    protected final com.bytedance.sdk.component.adexpress.oq.suf renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.bob> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.csi videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z2, com.bytedance.sdk.component.adexpress.oq.wki wkiVar, com.bytedance.sdk.component.adexpress.dynamic.rhi.kq kqVar) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.oq.suf sufVar = new com.bytedance.sdk.component.adexpress.oq.suf();
        this.renderResult = sufVar;
        sufVar.kq(2);
        this.mDynamicClickListener = kqVar;
        kqVar.kq(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.kq(this);
        this.mIsMute = z2;
        this.mRenderRequest = wkiVar;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi;
        com.bytedance.sdk.component.adexpress.dynamic.fou.csi csiVarNn = sytVar.nn();
        if (csiVarNn == null || (rhiVarCsi = csiVarNn.csi()) == null) {
            return;
        }
        this.renderResult.oq(rhiVarCsi.oyl());
    }

    private boolean checkSizeValid() {
        csi csiVar = this.dynamicBaseWidget;
        return csiVar.csi > 0.0f && csiVar.rhi > 0.0f;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !sytVar.nb()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void callBackRenderFail(int i, String str) {
        this.renderResult.kq(false);
        this.renderResult.oq(i);
        this.renderResult.kq(str);
        this.mRenderListener.kq(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.rhi.kq getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public com.bytedance.sdk.component.adexpress.oq.ubx getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.oq.wki getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.bob> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.kq
    public void onThemeChanged(int i) {
        csi csiVar = this.dynamicBaseWidget;
        if (csiVar == null) {
            return;
        }
        csiVar.kq(i);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void onvideoComplate() {
        try {
            this.videoListener.kq();
        } catch (Exception unused) {
        }
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, int i) {
        this.dynamicBaseWidget = renderDynamicView(sytVar, this, i);
        this.renderResult.kq(true);
        this.renderResult.kq(this.dynamicBaseWidget.csi);
        this.renderResult.oq(this.dynamicBaseWidget.rhi);
        this.renderResult.kq(this.videoView);
        this.mRenderListener.kq(this.renderResult);
    }

    public csi renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, ViewGroup viewGroup, int i) {
        if (sytVar == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> listUbx = sytVar.ubx();
        csi csiVarKq = com.bytedance.sdk.component.adexpress.dynamic.kq.oq.kq(this.mContext, this, sytVar);
        if (csiVarKq instanceof fgm) {
            callBackRenderFail(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(sytVar);
        csiVarKq.bob();
        if (viewGroup != null) {
            viewGroup.addView(csiVarKq);
            setClipChildren(viewGroup, sytVar);
        }
        if (listUbx == null || listUbx.size() <= 0) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it = listUbx.iterator();
        while (it.hasNext()) {
            renderDynamicView(it.next(), csiVarKq, i);
        }
        return csiVarKq;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setLogoUnionHeight(int i) {
        this.logoUnionHeight = i;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.oq oqVar) {
        this.muteListener = oqVar;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.oq.ubx ubxVar) {
        this.mRenderListener = ubxVar;
        this.mDynamicClickListener.kq(ubxVar);
    }

    public void setScoreCountWithIcon(int i) {
        this.scoreCountWithIcon = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setSoundMute(boolean z2) {
        com.bytedance.sdk.component.adexpress.dynamic.oq oqVar = this.muteListener;
        if (oqVar != null) {
            oqVar.setSoundMute(z2);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTime(CharSequence charSequence, int i, int i2, boolean z2) {
        for (int i3 = 0; i3 < this.timeOutListener.size(); i3++) {
            if (this.timeOutListener.get(i3) != null) {
                this.timeOutListener.get(i3).kq(charSequence, i == 1, i2, z2);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.bob bobVar) {
        this.timeOutListener.add(bobVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTimeUpdate(int i) {
        this.videoListener.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.timedown = i;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.csi csiVar) {
        this.videoListener = csiVar;
    }

    public void updateRenderInfoForVideo(double d, double d2, double d3, double d4, float f) {
        this.renderResult.bob(d);
        this.renderResult.fou(d2);
        this.renderResult.csi(d3);
        this.renderResult.rhi(d4);
        this.renderResult.kq(f);
        this.renderResult.oq(f);
        this.renderResult.bob(f);
        this.renderResult.fou(f);
    }

    public void beginShowFromInvisible(csi csiVar, int i) {
        if (csiVar == null) {
            return;
        }
        if (csiVar.getBeginInvisibleAndShow()) {
            csiVar.setVisibility(i);
            View view = csiVar.nze;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = csiVar.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (csiVar.getChildAt(i2) instanceof csi) {
                beginShowFromInvisible((csi) csiVar.getChildAt(i2), i);
            }
        }
    }
}
