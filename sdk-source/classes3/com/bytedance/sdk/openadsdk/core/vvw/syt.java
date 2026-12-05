package com.bytedance.sdk.openadsdk.core.vvw;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt {
    @NonNull
    public static rjo kq(@NonNull View view, @NonNull Set<nn> set) {
        AdSession adSessionKq = kq(CreativeType.VIDEO, set, Owner.NATIVE);
        return new dgq(adSessionKq, AdEvents.createAdEvents(adSessionKq), view, MediaEvents.createMediaEvents(adSessionKq));
    }

    public static rjo kq(WebView webView) {
        Partner partnerKq = csi.kq();
        if (partnerKq != null) {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(partnerKq, webView, "", ""));
            return new rjo(adSessionCreateAdSession, AdEvents.createAdEvents(adSessionCreateAdSession), webView);
        }
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession kq(CreativeType creativeType, Set<nn> set, Owner owner) {
        List<VerificationScriptResource> listKq = kq(set);
        listKq.isEmpty();
        Partner partnerKq = csi.kq();
        if (partnerKq == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(partnerKq, csi.oq(), listKq, "", ""));
    }

    private static List<VerificationScriptResource> kq(Set<nn> set) {
        ArrayList arrayList = new ArrayList();
        for (nn nnVar : set) {
            try {
                if (!TextUtils.isEmpty(nnVar.kq()) && !TextUtils.isEmpty(nnVar.oq())) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(nnVar.kq(), nnVar.bob(), nnVar.oq()));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(nnVar.bob()));
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
