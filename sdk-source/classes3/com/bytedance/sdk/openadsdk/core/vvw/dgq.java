package com.bytedance.sdk.openadsdk.core.vvw;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends rjo {

    @NonNull
    private final MediaEvents csi;
    private boolean rhi;

    public dgq(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.csi = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vvw.rjo
    public void kq(boolean z2, float f) {
        if (z2) {
            this.fou = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.fou = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        kq(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.vvw.rjo
    public void oq(int i) {
        if (kq()) {
            switch (i) {
                case 0:
                    this.csi.pause();
                    break;
                case 1:
                    this.csi.resume();
                    break;
                case 2:
                case 14:
                    this.csi.skipped();
                    break;
                case 4:
                    this.csi.bufferStart();
                    break;
                case 5:
                    this.csi.bufferFinish();
                    break;
                case 6:
                    this.csi.firstQuartile();
                    break;
                case 7:
                    this.csi.midpoint();
                    break;
                case 8:
                    this.csi.thirdQuartile();
                    break;
                case 9:
                    this.csi.complete();
                    break;
                case 10:
                    this.csi.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.csi.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.csi.volumeChange(this.rhi ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.csi.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vvw.rjo
    public void kq(float f, boolean z2) {
        if (kq()) {
            this.csi.start(f, z2 ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vvw.rjo
    public void kq(boolean z2) {
        this.rhi = z2;
        oq(12);
    }
}
