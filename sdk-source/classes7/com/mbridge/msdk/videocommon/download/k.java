package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: UnitCacheControllerRefactor.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class k {
    private com.mbridge.msdk.videocommon.listener.a a;
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> b;
    private final Context c;
    private final String d;
    private com.mbridge.msdk.videocommon.setting.c e;
    private final int f;
    private final CopyOnWriteArrayList<CampaignEx> g;
    private final ConcurrentHashMap<String, com.mbridge.msdk.videocommon.download.a> h;

    /* JADX INFO: compiled from: UnitCacheControllerRefactor.java */
    public static final class a implements com.mbridge.msdk.videocommon.listener.a {
        private final String a;
        private final ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> b;
        private final com.mbridge.msdk.videocommon.listener.a c;

        public a(String str, ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap, com.mbridge.msdk.videocommon.listener.a aVar) {
            this.a = str;
            this.b = concurrentHashMap;
            this.c = aVar;
        }

        private void b(String str) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.c;
            if (aVar != null) {
                try {
                    aVar.a(str);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadDone error: " + e.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                Iterator<com.mbridge.msdk.videocommon.listener.a> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a(str);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadDone error: " + e2.getMessage());
                        }
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            b(str);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            b(str, str2);
        }

        private void b(String str, String str2) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.c;
            if (aVar != null) {
                try {
                    aVar.a(str, str2);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadFailed error: " + e.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                Iterator<com.mbridge.msdk.videocommon.listener.a> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a(str, str2);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadFailed error: " + e2.getMessage());
                        }
                    }
                }
            }
        }
    }

    public k(List<CampaignEx> list, String str, int i) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.g = copyOnWriteArrayList;
        this.h = new ConcurrentHashMap<>();
        this.c = com.mbridge.msdk.foundation.controller.c.n().d();
        this.d = str;
        this.f = i;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    private String b(CampaignEx campaignEx) {
        return campaignEx == null ? "" : campaignEx.getendcard_url();
    }

    private int c() {
        com.mbridge.msdk.videocommon.setting.c cVarB = b(h());
        if (cVarB == null) {
            return 0;
        }
        try {
            return cVarB.g();
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return 0;
            }
            q0.a("RewardVideoRefactorManager", h() + " getCDRate error " + e.getMessage());
            return 0;
        }
    }

    private int d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 1;
        }
        try {
            return campaignEx.getVideoCtnType();
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return 1;
            }
            q0.a("RewardVideoRefactorManager", h() + " getVideoCtnType error " + e.getMessage());
            return 1;
        }
    }

    private String e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
            if (rewardTemplateMode != null) {
                return rewardTemplateMode.j();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoRefactorManager", h() + " getVideoTemplateUrl error", e);
            }
        }
        return "";
    }

    private void f(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            String str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
            if (this.h.containsKey(str)) {
                return;
            }
            a(campaignEx, str, (com.mbridge.msdk.videocommon.download.a) null);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoRefactorManager", h() + " handlerCampaignLoadEvent error", e);
            }
        }
    }

    private boolean g(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            q0.a("RewardVideoRefactorManager", h() + " isPlayerAbleAds error:" + th.getMessage());
            return false;
        }
    }

    public void a() {
    }

    public void h(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                this.g.add(campaignEx);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoRefactorManager", h() + " update error", e);
                }
            }
        }
    }

    public com.mbridge.msdk.videocommon.download.a i() {
        List<com.mbridge.msdk.videocommon.download.a> listA;
        if (this.g.size() == 0) {
            q0.a("RewardVideoRefactorManager", h() + " isReady campaignExes is null");
            return null;
        }
        try {
            listA = a((List<CampaignEx>) this.g, false);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoRefactorManager", h() + " isReady error", e);
            }
            listA = null;
        }
        if (listA == null || listA.size() <= 0) {
            return null;
        }
        return listA.get(0);
    }

    public void j() {
        a(this.g);
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.a = aVar;
    }

    private com.mbridge.msdk.videocommon.setting.c b(String str) {
        try {
            if (this.e == null) {
                this.e = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), str, b() == 287);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.a("RewardVideoRefactorManager", h() + " getRewardUnitSetting error " + e.getMessage());
            }
        }
        return this.e;
    }

    public void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        if (this.b == null) {
            this.b = new ConcurrentHashMap<>();
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.b.put(str, aVar);
    }

    private int g() {
        try {
            return b(this.d).w();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            q0.a("RewardVideoRefactorManager", h() + " getRewardReadyRate error:" + th.getMessage());
            return 100;
        }
    }

    public com.mbridge.msdk.videocommon.download.a d() {
        try {
            return i();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            q0.b("RewardVideoRefactorManager", h() + " getCampaignDownLoadTask error:" + th.getMessage());
            return null;
        }
    }

    public String h() {
        return this.d;
    }

    public void c(String str) {
        com.mbridge.msdk.videocommon.download.a aVarRemove;
        CampaignEx campaignExH;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!this.h.containsKey(str) || (aVarRemove = this.h.remove(str)) == null || (campaignExH = aVarRemove.h()) == null) {
                return;
            }
            this.g.remove(campaignExH);
            if (MBridgeConstans.DEBUG) {
                q0.a("RewardVideoRefactorManager", h() + " removeCampaignDownloadTask campaign name: " + campaignExH.getAppName());
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoRefactorManager", h() + " removeCampaignDownloadTask error:" + e.getMessage());
            }
        }
    }

    public CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> e() {
        try {
            CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(this.h);
            return copyOnWriteArrayList;
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            q0.b("RewardVideoRefactorManager", h() + " getCampaignDownLoadTaskList error:" + e.getMessage());
            return null;
        }
    }

    private int f() {
        if (TextUtils.isEmpty(h())) {
            return 1;
        }
        try {
            com.mbridge.msdk.videocommon.setting.c cVarB = b(h());
            if (cVarB != null) {
                return cVarB.l();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.a("RewardVideoRefactorManager", h() + " getDlnet error " + e.getMessage());
            }
        }
        return 1;
    }

    public void a(List<CampaignEx> list) {
        if (list != null) {
            try {
                this.g.addAll(list);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoRefactorManager", h() + " update error", e);
                }
            }
        }
    }

    public k(CampaignEx campaignEx, String str, int i) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.g = copyOnWriteArrayList;
        this.h = new ConcurrentHashMap<>();
        this.c = com.mbridge.msdk.foundation.controller.c.n().d();
        this.d = str;
        this.f = i;
        if (campaignEx != null) {
            copyOnWriteArrayList.add(campaignEx);
        }
    }

    public int b() {
        return this.f;
    }

    private boolean b(CampaignEx campaignEx, String str, com.mbridge.msdk.videocommon.download.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if ((aVar == null || !aVar.x()) && !campaignEx.isDynamicView()) {
            return ((campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) && campaignEx.getLoadTimeoutState() == 0 && g.a(str) == null) ? false : true;
        }
        return true;
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
            for (CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx != null) {
                    f(campaignEx);
                }
            }
            return;
        }
        q0.a("RewardVideoRefactorManager", h() + " load campaignExes is null");
    }

    private int c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return g();
    }

    public List<com.mbridge.msdk.videocommon.download.a> a(List<CampaignEx> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            int size = list.size();
            for (CampaignEx campaignEx : list) {
                if (campaignEx != null) {
                    a(z, arrayList, size, campaignEx);
                }
            }
            return arrayList;
        }
        q0.a("RewardVideoRefactorManager", h() + " isReady campaignExes is null");
        return arrayList;
    }

    public void k() {
    }

    private void a(boolean z, List<com.mbridge.msdk.videocommon.download.a> list, int i, CampaignEx campaignEx) {
        try {
            String str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
            a(z, list, campaignEx, a(campaignEx, str, this.h.get(str)), i);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoRefactorManager", h() + " isReady error", e);
            }
        }
    }

    private com.mbridge.msdk.videocommon.download.a a(CampaignEx campaignEx, String str, com.mbridge.msdk.videocommon.download.a aVar) {
        if (aVar != null) {
            return aVar;
        }
        com.mbridge.msdk.videocommon.download.a aVarA = a(campaignEx);
        aVarA.C();
        this.h.put(str, aVarA);
        return aVarA;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0080, please report this as an issue */
    private void a(boolean z, List<com.mbridge.msdk.videocommon.download.a> list, CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, int i) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList rsIgnoreCheckRule;
        if (list == null || campaignEx == null || aVar == null) {
            return;
        }
        try {
            int loadTimeoutState = campaignEx.getLoadTimeoutState();
            z2 = aVar.w() || a(campaignEx, aVar, c(campaignEx), z, f());
            try {
                aVar.e(z2);
                z3 = aVar.u() || a(b(campaignEx), campaignEx, aVar);
                if (loadTimeoutState == 0 && z3) {
                    try {
                        aVar.c(true);
                        if (aVar.x()) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (loadTimeoutState == 0) {
                            aVar.f(true);
                        }
                    } catch (Exception e) {
                        e = e;
                        z4 = false;
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardVideoRefactorManager", h() + " checkResourceReadyState error", e);
                        }
                        if (aVar.s()) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        aVar.a(z5);
                        if (z5) {
                            list.add(aVar);
                        }
                        if (MBridgeConstans.DEBUG) {
                            rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
                            if (rsIgnoreCheckRule == null) {
                                rsIgnoreCheckRule = new ArrayList();
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append(h());
                            sb.append("  campaign name = ");
                            sb.append(campaignEx.getAppName());
                            sb.append("\n\t\tcampaign id = ");
                            sb.append(campaignEx.getId());
                            sb.append("\n\t\trequest id = ");
                            sb.append(campaignEx.getRequestId());
                            sb.append("\n\t\tadType = ");
                            sb.append(b());
                            sb.append("\n\t\tunitID = ");
                            sb.append(h());
                            sb.append("\n\t\tisReady = ");
                            sb.append(z5);
                            sb.append("\n\t\tisDynamicView = ");
                            sb.append(campaignEx.isDynamicView());
                            sb.append("\n\t\tisTPL = ");
                            sb.append(!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()));
                            sb.append("\n\t\tcurrentSuccessSize = ");
                            sb.append(list.size());
                            sb.append("\n\t\tisReadyCheckSize = ");
                            sb.append(i);
                            sb.append("\n\t\ttotalCampaignSize = ");
                            sb.append(this.g.size());
                            sb.append("\n\t\tlinkType = ");
                            sb.append(campaignEx.getLinkType());
                            sb.append("\n\t\tloadTimeoutState = ");
                            sb.append(campaignEx.getLoadTimeoutState());
                            sb.append("\n\t\tisVideoReady = ");
                            sb.append(z2);
                            sb.append("\n\t\t\tisIgnore = ");
                            sb.append(rsIgnoreCheckRule.contains(0));
                            sb.append("\n\t\t\treadyRate == ");
                            sb.append(c(campaignEx));
                            sb.append("\n\t\t\tCDRate = ");
                            sb.append(c());
                            sb.append("\n\t\t\tdlnet = ");
                            sb.append(f());
                            sb.append("\n\t\t\tctn = ");
                            sb.append(d(campaignEx));
                            sb.append("\n\t\t\tdownloadState = ");
                            sb.append(a(aVar.o()));
                            sb.append("\n\t\tisTemplateReady = ");
                            sb.append(z4);
                            sb.append("\n\t\t\tisIgnore = ");
                            sb.append(rsIgnoreCheckRule.contains(1));
                            sb.append("\n\t\tisEndCardReady = ");
                            sb.append(z3);
                            sb.append("\n\t\t\tisIgnore = ");
                            sb.append(rsIgnoreCheckRule.contains(2));
                            sb.append("\n\t\t\tisOnlyPlayable = ");
                            sb.append(g(campaignEx));
                            sb.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
                            sb.append(v0.l(campaignEx.getendcard_url()));
                            q0.b("RewardVideoRefactorManager", sb.toString());
                        }
                    }
                } else {
                    if (aVar.x() || b(campaignEx, e(campaignEx), aVar)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (loadTimeoutState == 0 && z4) {
                        try {
                            aVar.f(true);
                        } catch (Exception e2) {
                            e = e2;
                            if (MBridgeConstans.DEBUG) {
                                q0.b("RewardVideoRefactorManager", h() + " checkResourceReadyState error", e);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                z3 = false;
                z4 = z3;
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoRefactorManager", h() + " checkResourceReadyState error", e);
                }
                if (aVar.s()) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                aVar.a(z5);
                if (z5) {
                    list.add(aVar);
                }
                if (MBridgeConstans.DEBUG) {
                    rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
                    if (rsIgnoreCheckRule == null) {
                        rsIgnoreCheckRule = new ArrayList();
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(h());
                    sb2.append("  campaign name = ");
                    sb2.append(campaignEx.getAppName());
                    sb2.append("\n\t\tcampaign id = ");
                    sb2.append(campaignEx.getId());
                    sb2.append("\n\t\trequest id = ");
                    sb2.append(campaignEx.getRequestId());
                    sb2.append("\n\t\tadType = ");
                    sb2.append(b());
                    sb2.append("\n\t\tunitID = ");
                    sb2.append(h());
                    sb2.append("\n\t\tisReady = ");
                    sb2.append(z5);
                    sb2.append("\n\t\tisDynamicView = ");
                    sb2.append(campaignEx.isDynamicView());
                    sb2.append("\n\t\tisTPL = ");
                    sb2.append(!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()));
                    sb2.append("\n\t\tcurrentSuccessSize = ");
                    sb2.append(list.size());
                    sb2.append("\n\t\tisReadyCheckSize = ");
                    sb2.append(i);
                    sb2.append("\n\t\ttotalCampaignSize = ");
                    sb2.append(this.g.size());
                    sb2.append("\n\t\tlinkType = ");
                    sb2.append(campaignEx.getLinkType());
                    sb2.append("\n\t\tloadTimeoutState = ");
                    sb2.append(campaignEx.getLoadTimeoutState());
                    sb2.append("\n\t\tisVideoReady = ");
                    sb2.append(z2);
                    sb2.append("\n\t\t\tisIgnore = ");
                    sb2.append(rsIgnoreCheckRule.contains(0));
                    sb2.append("\n\t\t\treadyRate == ");
                    sb2.append(c(campaignEx));
                    sb2.append("\n\t\t\tCDRate = ");
                    sb2.append(c());
                    sb2.append("\n\t\t\tdlnet = ");
                    sb2.append(f());
                    sb2.append("\n\t\t\tctn = ");
                    sb2.append(d(campaignEx));
                    sb2.append("\n\t\t\tdownloadState = ");
                    sb2.append(a(aVar.o()));
                    sb2.append("\n\t\tisTemplateReady = ");
                    sb2.append(z4);
                    sb2.append("\n\t\t\tisIgnore = ");
                    sb2.append(rsIgnoreCheckRule.contains(1));
                    sb2.append("\n\t\tisEndCardReady = ");
                    sb2.append(z3);
                    sb2.append("\n\t\t\tisIgnore = ");
                    sb2.append(rsIgnoreCheckRule.contains(2));
                    sb2.append("\n\t\t\tisOnlyPlayable = ");
                    sb2.append(g(campaignEx));
                    sb2.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
                    sb2.append(v0.l(campaignEx.getendcard_url()));
                    q0.b("RewardVideoRefactorManager", sb2.toString());
                }
            }
        } catch (Exception e4) {
            e = e4;
            z2 = false;
            z3 = false;
        }
        if (aVar.s() || (z2 && z3 && z4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        aVar.a(z5);
        if (z5) {
            list.add(aVar);
        }
        if (MBridgeConstans.DEBUG) {
            rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
            if (rsIgnoreCheckRule == null) {
                rsIgnoreCheckRule = new ArrayList();
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(h());
            sb3.append("  campaign name = ");
            sb3.append(campaignEx.getAppName());
            sb3.append("\n\t\tcampaign id = ");
            sb3.append(campaignEx.getId());
            sb3.append("\n\t\trequest id = ");
            sb3.append(campaignEx.getRequestId());
            sb3.append("\n\t\tadType = ");
            sb3.append(b());
            sb3.append("\n\t\tunitID = ");
            sb3.append(h());
            sb3.append("\n\t\tisReady = ");
            sb3.append(z5);
            sb3.append("\n\t\tisDynamicView = ");
            sb3.append(campaignEx.isDynamicView());
            sb3.append("\n\t\tisTPL = ");
            sb3.append(!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()));
            sb3.append("\n\t\tcurrentSuccessSize = ");
            sb3.append(list.size());
            sb3.append("\n\t\tisReadyCheckSize = ");
            sb3.append(i);
            sb3.append("\n\t\ttotalCampaignSize = ");
            sb3.append(this.g.size());
            sb3.append("\n\t\tlinkType = ");
            sb3.append(campaignEx.getLinkType());
            sb3.append("\n\t\tloadTimeoutState = ");
            sb3.append(campaignEx.getLoadTimeoutState());
            sb3.append("\n\t\tisVideoReady = ");
            sb3.append(z2);
            sb3.append("\n\t\t\tisIgnore = ");
            sb3.append(rsIgnoreCheckRule.contains(0));
            sb3.append("\n\t\t\treadyRate == ");
            sb3.append(c(campaignEx));
            sb3.append("\n\t\t\tCDRate = ");
            sb3.append(c());
            sb3.append("\n\t\t\tdlnet = ");
            sb3.append(f());
            sb3.append("\n\t\t\tctn = ");
            sb3.append(d(campaignEx));
            sb3.append("\n\t\t\tdownloadState = ");
            sb3.append(a(aVar.o()));
            sb3.append("\n\t\tisTemplateReady = ");
            sb3.append(z4);
            sb3.append("\n\t\t\tisIgnore = ");
            sb3.append(rsIgnoreCheckRule.contains(1));
            sb3.append("\n\t\tisEndCardReady = ");
            sb3.append(z3);
            sb3.append("\n\t\t\tisIgnore = ");
            sb3.append(rsIgnoreCheckRule.contains(2));
            sb3.append("\n\t\t\tisOnlyPlayable = ");
            sb3.append(g(campaignEx));
            sb3.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
            sb3.append(v0.l(campaignEx.getendcard_url()));
            q0.b("RewardVideoRefactorManager", sb3.toString());
        }
    }

    private String a(int i) {
        if (i == 0) {
            return "DOWNLOAD_READY";
        }
        if (i == 1) {
            return "DOWNLOAD_RUN";
        }
        if (i == 2) {
            return "DOWNLOAD_PAUSE";
        }
        if (i == 4) {
            return "DOWNLOAD_STOP";
        }
        if (i != 5) {
            return "Unknown";
        }
        return "DOWNLOAD_DONE";
    }

    private com.mbridge.msdk.videocommon.download.a a(CampaignEx campaignEx) {
        com.mbridge.msdk.videocommon.download.a aVar = null;
        try {
            com.mbridge.msdk.videocommon.download.a aVar2 = new com.mbridge.msdk.videocommon.download.a(this.c, campaignEx, h(), f());
            try {
                aVar2.e(campaignEx);
                aVar2.a(b());
                aVar2.d(c(campaignEx));
                aVar2.b(c());
                aVar2.e(d(campaignEx));
                aVar2.a((c) null);
                aVar2.a(new a(h(), this.b, this.a));
                return aVar2;
            } catch (Exception e) {
                e = e;
                aVar = aVar2;
                if (MBridgeConstans.DEBUG) {
                    q0.a("RewardVideoRefactorManager", h() + " createAndStartCampaignDownloadTask error " + e.getMessage());
                }
                return aVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i) {
        if (aVar == null || TextUtils.isEmpty(aVar.i())) {
            return true;
        }
        if (i == 0) {
            return (aVar.h() == null || TextUtils.isEmpty(aVar.h().getVideoUrlEncode())) ? false : true;
        }
        return Utils.getDownloadRate(aVar.j(), aVar.m()) >= i;
    }

    private boolean a(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, int i, boolean z, int i2) {
        if (aVar == null || campaignEx == null) {
            return false;
        }
        if (aVar.w() || g(campaignEx) || TextUtils.isEmpty(aVar.i()) || i2 == 3) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(0)) {
            return true;
        }
        if (campaignEx.getIsTimeoutCheckVideoStatus() == 1 && campaignEx.getVideoCheckType() == 1) {
            return true;
        }
        long jM = aVar.m();
        long j = aVar.j();
        if (z && campaignEx.getVideoCheckType() == 1) {
            if (i == 0) {
                return true;
            }
            if ((j != 0 || jM != 0) && jM >= ((long) (i / 100)) * j) {
                campaignEx.setIsTimeoutCheckVideoStatus(1);
                return true;
            }
        }
        return a(aVar, i);
    }

    private boolean a(String str, CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar) {
        if (campaignEx != null && aVar != null) {
            try {
                if (aVar.u()) {
                    q0.a("RewardVideoRefactorManager", h() + " checkEndCardZipOrSourceDownLoad endCard download success");
                    return true;
                }
                if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                    return true;
                }
                if ((campaignEx.isDynamicView() && !v0.l(str)) || a1.a(str) || a(str, campaignEx)) {
                    return true;
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    q0.a("RewardVideoRefactorManager", h() + " checkEndCardDownload error " + th.getMessage());
                }
            }
        }
        return false;
    }

    private boolean a(String str, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !g(campaignEx)) {
            return true;
        }
        if ((campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) && !a1.b(g.a(str))) {
            return a1.b(g.b(str));
        }
        return true;
    }

    public com.mbridge.msdk.videocommon.download.a a(String str) {
        if (!TextUtils.isEmpty(str) && this.h.containsKey(str)) {
            return this.h.get(str);
        }
        return null;
    }
}
