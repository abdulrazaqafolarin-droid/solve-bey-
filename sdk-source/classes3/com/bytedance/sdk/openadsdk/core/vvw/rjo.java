package com.bytedance.sdk.openadsdk.core.vvw;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo {
    protected String bob;
    private final AdSession csi;
    protected VastProperties fou;
    private final AdEvents rhi;
    private boolean rjo = false;
    protected boolean kq = false;
    protected int oq = 0;

    public rjo(AdSession adSession, AdEvents adEvents, View view) {
        this.csi = adSession;
        this.rhi = adEvents;
        this.bob = adSession.getAdSessionId();
        kq(view);
    }

    public void bob() {
        kq(4);
    }

    public void fou() {
        kq(3);
    }

    public void kq(float f, boolean z2) {
    }

    public void oq(int i) {
    }

    public void kq(boolean z2) {
    }

    public void oq() {
        kq(1);
    }

    public void kq(boolean z2, float f) {
    }

    public void kq(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.csi) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void kq(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.csi;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, (String) null);
        }
    }

    public boolean kq() {
        return this.kq;
    }

    public void kq(int i) {
        int i2;
        if (this.csi == null || this.rhi == null || !csi.bob()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 || (i2 = this.oq) == 0 || i2 == 4) {
                        return;
                    }
                    this.csi.finish();
                    this.kq = false;
                } else {
                    if (this.rjo) {
                        return;
                    }
                    int i3 = this.oq;
                    if (i3 != 1 && i3 != 2) {
                        return;
                    }
                    this.rhi.impressionOccurred();
                    this.rjo = true;
                }
            } else {
                if (this.oq != 0) {
                    return;
                }
                this.csi.start();
                if (this.fou == null) {
                    this.fou = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.rhi.loaded(this.fou);
                this.kq = true;
                this.fou = null;
            }
        } else {
            if (this.oq != 0) {
                return;
            }
            this.csi.start();
            this.rhi.loaded();
            this.kq = true;
        }
        this.oq = i;
    }

    public void kq(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            kq((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
