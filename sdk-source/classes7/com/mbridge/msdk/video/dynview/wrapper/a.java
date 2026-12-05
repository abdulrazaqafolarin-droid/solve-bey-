package com.mbridge.msdk.video.dynview.wrapper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.a0;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DataEnergizeWrapper.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class a {
    private static boolean m = false;
    private com.mbridge.msdk.video.dynview.util.time.b a;
    private Map<String, Bitmap> b;
    private volatile boolean c;
    private String d = "#FFFFFFFF";
    private String e = "#60000000";
    private String f = "#FF5F5F5F";
    private String g = "#90ECECEC";
    private volatile long h = 0;
    private com.mbridge.msdk.video.dynview.util.time.a i = null;
    private boolean j = false;
    private int k = 0;
    public com.mbridge.msdk.video.dynview.inter.a l = new c();

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.wrapper.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class C0010a implements com.mbridge.msdk.video.dynview.util.time.a {
        final /* synthetic */ TextView a;
        final /* synthetic */ String b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ Map d;

        public C0010a(TextView textView, String str, CampaignEx campaignEx, Map map) {
            this.a = textView;
            this.b = str;
            this.c = campaignEx;
            this.d = map;
        }

        @Override // com.mbridge.msdk.video.dynview.util.time.a
        public void onFinish() {
            this.c.setShowType(com.mbridge.msdk.foundation.same.report.metrics.a.c);
            a.this.b(this.d);
        }

        @Override // com.mbridge.msdk.video.dynview.util.time.a
        public void onTick(long j) {
            a.this.k = (int) (j / 1000);
            this.a.setText(com.mbridge.msdk.video.dynview.util.a.a(a.this.k, this.a.getContext()));
            a.this.h++;
            if (TextUtils.isEmpty(this.b) || !this.b.equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION)) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", "choseFromTwoHeartbeat");
            eVar.a("xtSecond", "countTimeForReport");
            eVar.a("autoPlayCountDownTime", "mLeftOverCountTime");
            com.mbridge.msdk.video.module.report.a.a("2000103", this.c, eVar);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class c implements com.mbridge.msdk.video.dynview.inter.a {
        public c() {
        }

        @Override // com.mbridge.msdk.video.dynview.inter.a
        public void a() {
            if (!a.this.j || a.this.a == null) {
                return;
            }
            a.this.a.a(a.this.k * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, a.this.i);
            a.this.j = false;
        }

        @Override // com.mbridge.msdk.video.dynview.inter.a
        public void b() {
            if (a.this.a != null) {
                a.this.a.a();
                a.this.j = true;
            }
        }

        @Override // com.mbridge.msdk.video.dynview.inter.a
        public void c() {
            if (a.this.a != null) {
                a.this.a.a();
                a.this.j = true;
            }
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class d extends com.mbridge.msdk.widget.a {
        final /* synthetic */ Map b;
        final /* synthetic */ List c;

        public d(Map map, List list) {
            this.b = map;
            this.c = list;
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (a.this.c) {
                return;
            }
            a.this.c = true;
            a.this.a(this.b, (List<CampaignEx>) this.c, 0);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class e extends com.mbridge.msdk.widget.a {
        final /* synthetic */ Map b;
        final /* synthetic */ List c;

        public e(Map map, List list) {
            this.b = map;
            this.c = list;
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (a.this.c) {
                return;
            }
            a.this.c = true;
            a.this.a(this.b, (List<CampaignEx>) this.c, 1);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class f implements AdapterView.OnItemClickListener {
        final /* synthetic */ Map a;
        final /* synthetic */ List b;

        public f(Map map, List list) {
            this.a = map;
            this.b = list;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a.this.a(this.a, (List<CampaignEx>) this.b, i);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class g implements AdapterView.OnItemClickListener {
        final /* synthetic */ Map a;
        final /* synthetic */ List b;

        public g(Map map, List list) {
            this.a = map;
            this.b = list;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a.this.a(this.a, (List<CampaignEx>) this.b, i);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class h implements View.OnClickListener {
        final /* synthetic */ Map a;

        public h(Map map) {
            this.a = map;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.a(this.a);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class i implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ int a;
        final /* synthetic */ ImageView b;

        /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.wrapper.a$i$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataEnergizeWrapper.java */
        public class RunnableC0011a implements Runnable {
            final /* synthetic */ Bitmap a;

            /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.wrapper.a$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DataEnergizeWrapper.java */
            public class RunnableC0012a implements Runnable {
                final /* synthetic */ Bitmap a;

                public RunnableC0012a(Bitmap bitmap) {
                    this.a = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    i.this.b.setImageBitmap(this.a);
                }
            }

            public RunnableC0011a(Bitmap bitmap) {
                this.a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    i.this.b.post(new RunnableC0012a(a0.a(this.a, 10)));
                } catch (Exception e) {
                    q0.b("DataEnergizeWrapper", e.getMessage());
                }
            }
        }

        public i(int i, ImageView imageView) {
            this.a = i;
            this.b = imageView;
        }

        public void onFailedLoad(String str, String str2) {
            try {
                int iA = i0.a(this.b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.b.setBackgroundColor(Color.parseColor(a.this.f));
                this.b.setImageResource(iA);
                this.b.setScaleType(ImageView.ScaleType.CENTER);
            } catch (Exception e) {
                q0.a("DataEnergizeWrapper", e.getMessage());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                int iA = i0.a(this.b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.b.setBackgroundColor(Color.parseColor(a.this.f));
                this.b.setImageResource(iA);
                this.b.setScaleType(ImageView.ScaleType.CENTER);
                return;
            }
            int i = this.a;
            if (i != 501 && i != 802) {
                this.b.setImageBitmap(bitmap);
            } else {
                com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new RunnableC0011a(bitmap));
            }
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class k extends com.mbridge.msdk.widget.a {
        final /* synthetic */ CampaignEx b;
        final /* synthetic */ Map c;

        public k(CampaignEx campaignEx, Map map) {
            this.b = campaignEx;
            this.c = map;
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (a.this.c) {
                return;
            }
            a.this.c = true;
            this.b.setShowType(com.mbridge.msdk.foundation.same.report.metrics.a.d);
            a.this.b(this.c);
        }
    }

    public void c(com.mbridge.msdk.video.dynview.c cVar, View view, Map map, com.mbridge.msdk.video.dynview.listener.e eVar) {
        try {
            if (this.b == null) {
                this.b = new HashMap();
            }
            List<CampaignEx> listB = cVar.b();
            if (view.getContext() == null) {
                eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_CONTEXT);
                return;
            }
            if (map != null && map.containsKey("is_dy_success")) {
                m = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            for (CampaignEx campaignEx : listB) {
                if (campaignEx != null) {
                    campaignEx.setECTemplateRenderSucc(m);
                }
            }
            ListView listView = (ListView) view.findViewById(a(m, "mbridge_order_view_lv"));
            GridView gridView = (GridView) view.findViewById(a(m, "mbridge_order_view_h_lv"));
            ImageView imageView = (ImageView) view.findViewById(a(m, "mbridge_order_view_iv_close"));
            com.mbridge.msdk.video.dynview.ordercamp.adapter.a aVar = new com.mbridge.msdk.video.dynview.ordercamp.adapter.a(listB);
            if (cVar.h() == 1) {
                if (listView != null) {
                    a(listView, cVar);
                    listView.setAdapter((ListAdapter) aVar);
                    listView.setOnItemClickListener(new f(map, listB));
                }
            } else if (gridView != null) {
                int iM = (int) cVar.m();
                int size = iM / listB.size();
                int i2 = size / 9;
                int i3 = i2 / 2;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gridView.getLayoutParams();
                layoutParams.width = iM - (i2 * 2);
                gridView.setLayoutParams(layoutParams);
                gridView.setColumnWidth((size - i2) - (i3 / 2));
                gridView.setHorizontalSpacing(i3);
                gridView.setStretchMode(0);
                gridView.setNumColumns(listB.size());
                gridView.setAdapter((ListAdapter) aVar);
                gridView.setOnItemClickListener(new g(map, listB));
            }
            if (imageView != null) {
                imageView.setOnClickListener(new h(map));
            }
            if (eVar != null) {
                eVar.a(view, null);
            }
        } catch (Exception unused) {
            if (eVar != null) {
                eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
            }
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class b implements com.mbridge.msdk.foundation.feedback.a {
        public b() {
        }

        public void a() {
            if (a.this.a != null) {
                a.this.a.a();
                a.this.j = true;
            }
        }

        public void close() {
            if (!a.this.j || a.this.a == null) {
                return;
            }
            a.this.a.a(a.this.k * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, a.this.i);
            a.this.j = false;
        }

        public void a(String str) {
            if (!a.this.j || a.this.a == null) {
                return;
            }
            a.this.a.a(a.this.k * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, a.this.i);
            a.this.j = false;
        }
    }

    public void b(com.mbridge.msdk.video.dynview.c cVar, View view, Map map, com.mbridge.msdk.video.dynview.listener.e eVar) {
        if (eVar == null) {
            return;
        }
        if (cVar == null) {
            eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            m = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        boolean z = m;
        LinearLayout linearLayout = z ? (LinearLayout) view.findViewById(a(z, "mbridge_reward_heat_mllv")) : null;
        MBCusRoundImageView mBCusRoundImageView = (ImageView) view.findViewById(a(m, "mbridge_reward_icon_riv"));
        TextView textView = (TextView) view.findViewById(a(m, "mbridge_reward_title_tv"));
        MBStarLevelLayoutView mBStarLevelLayoutView = (LinearLayout) view.findViewById(a(m, "mbridge_reward_stars_mllv"));
        TextView textView2 = (TextView) view.findViewById(a(m, "mbridge_reward_click_tv"));
        ImageView imageView = (ImageView) view.findViewById(a(m, "mbridge_videoview_bg"));
        TextView textView3 = (TextView) view.findViewById(a(m, "mbridge_reward_desc_tv"));
        View view2 = (RelativeLayout) view.findViewById(a(m, "mbridge_reward_bottom_layout"));
        List<View> arrayList = new ArrayList<>();
        List<CampaignEx> listB = cVar.b();
        if (listB != null && listB.size() > 0) {
            CampaignEx campaignEx = listB.get(0);
            if (campaignEx != null) {
                if (mBCusRoundImageView != null) {
                    if (m) {
                        if (mBCusRoundImageView instanceof MBCusRoundImageView) {
                            mBCusRoundImageView.setCustomBorder(30, 30, 30, 30, 10, -1);
                        }
                    } else {
                        ((RoundImageView) mBCusRoundImageView).setBorderRadius(10);
                    }
                    a(campaignEx.getIconUrl(), (ImageView) mBCusRoundImageView);
                }
                if (textView != null) {
                    textView.setText(campaignEx.getAppName());
                }
                if (textView3 != null) {
                    textView3.setText(campaignEx.getAppDesc());
                }
                if (mBStarLevelLayoutView != null) {
                    double rating = campaignEx.getRating();
                    if (rating <= 0.0d) {
                        rating = 5.0d;
                    }
                    if (m) {
                        if (mBStarLevelLayoutView instanceof MBStarLevelLayoutView) {
                            MBStarLevelLayoutView mBStarLevelLayoutView2 = mBStarLevelLayoutView;
                            mBStarLevelLayoutView2.setRating((int) rating);
                            mBStarLevelLayoutView2.setOrientation(0);
                        }
                        if (linearLayout instanceof MBHeatLevelLayoutView) {
                            ((MBHeatLevelLayoutView) linearLayout).setHeatCount(campaignEx.getNumberRating());
                        }
                    } else {
                        ((MBridgeLevelLayoutView) mBStarLevelLayoutView).setRatingAndUser(rating, campaignEx.getNumberRating());
                    }
                }
                if (textView2 != null) {
                    textView2.setText(campaignEx.getAdCall());
                }
                int iL = cVar.l();
                if (iL == 102 || iL == 202 || iL == 302) {
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                } else if (iL == 802) {
                    if (mBCusRoundImageView != null) {
                        arrayList.add(mBCusRoundImageView);
                    }
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                    a(imageView, campaignEx.getImageUrl(), iL);
                } else if (iL != 902) {
                    if (iL != 904) {
                        if (iL == 5002010) {
                            if (cVar.p() && view2 != null && view2.getVisibility() == 0) {
                                arrayList.add(view2);
                            } else {
                                if (mBCusRoundImageView != null) {
                                    arrayList.add(mBCusRoundImageView);
                                }
                                if (textView2 != null) {
                                    arrayList.add(textView2);
                                }
                            }
                        }
                    } else if (cVar.p()) {
                        arrayList.add(view);
                    }
                } else if (TextUtils.isEmpty(cVar.n()) || !cVar.n().equals("dsp") || !TextUtils.isEmpty(campaignEx.getClickURL())) {
                    arrayList.add(view);
                }
                eVar.a(view, arrayList);
                return;
            }
            eVar.a(com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL);
            return;
        }
        eVar.a(com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0202  */
    /* JADX WARN: Code duplicated, block: B:54:0x020e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0217  */
    /* JADX WARN: Code duplicated, block: B:58:0x0221  */
    /* JADX WARN: Code duplicated, block: B:59:0x0229  */
    /* JADX WARN: Code duplicated, block: B:61:0x0230  */
    /* JADX WARN: Code duplicated, block: B:63:0x023a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0256  */
    /* JADX WARN: Code duplicated, block: B:67:0x025c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0266  */
    /* JADX WARN: Code duplicated, block: B:70:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0305  */
    /* JADX WARN: Code duplicated, block: B:87:0x030e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0322  */
    /* JADX WARN: Code duplicated, block: B:91:0x0337  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public void a(com.mbridge.msdk.video.dynview.c cVar, View view, Map map, com.mbridge.msdk.video.dynview.listener.e eVar) {
        CampaignEx campaignEx;
        CampaignEx campaignEx2;
        RoundImageView roundImageView;
        ImageView imageView;
        ImageView imageViewFindViewById;
        ImageView imageViewFindViewById2;
        Context context;
        ViewGroup viewGroup;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        TextView textView;
        int i2;
        int i3;
        ImageView imageView6;
        TextView textView2;
        ImageView imageView7;
        if (this.b == null) {
            this.b = new HashMap();
        }
        List<CampaignEx> listB = cVar.b();
        if (view == null) {
            eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_ROOTVIEW);
            return;
        }
        Context context2 = view.getContext();
        if (context2 == null) {
            eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_CONTEXT);
            return;
        }
        if (listB == null || listB.size() <= 1) {
            campaignEx = null;
            campaignEx2 = null;
        } else {
            CampaignEx campaignEx3 = listB.get(0);
            campaignEx3.setShowIndex(com.mbridge.msdk.foundation.same.report.metrics.a.a);
            campaignEx = listB.get(1);
            campaignEx.setShowIndex(com.mbridge.msdk.foundation.same.report.metrics.a.b);
            campaignEx2 = campaignEx3;
        }
        if (campaignEx2 == null && eVar != null) {
            eVar.a(com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL);
            return;
        }
        if (campaignEx == null && eVar != null) {
            eVar.a(com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            m = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(a(m, "mbridge_top_item_rl"));
        MBridgeImageView mBridgeImageViewFindViewById = view.findViewById(a(m, "mbridge_top_iv"));
        MBRotationView mBRotationViewFindViewById = view.findViewById(a(m, "mbridge_top_ration"));
        TextView textView3 = (TextView) view.findViewById(a(m, "mbridge_top_title_tv"));
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(a(m, "mbridge_bottom_item_rl"));
        MBRotationView mBRotationViewFindViewById2 = view.findViewById(a(m, "mbridge_bottom_ration"));
        MBridgeImageView mBridgeImageViewFindViewById2 = view.findViewById(a(m, "mbridge_bottom_iv"));
        boolean z = m;
        if (z) {
            imageViewFindViewById = view.findViewById(a(z, "mbridge_top_icon_iv"));
            imageViewFindViewById2 = view.findViewById(a(m, "mbridge_bottom_icon_iv"));
            roundImageView = null;
            imageView = null;
        } else {
            roundImageView = (RoundImageView) view.findViewById(a(z, "mbridge_top_icon_iv"));
            imageView = (RoundImageView) view.findViewById(a(m, "mbridge_bottom_icon_iv"));
            imageViewFindViewById = null;
            imageViewFindViewById2 = null;
        }
        ImageView imageView8 = imageViewFindViewById;
        TextView textView4 = (TextView) view.findViewById(a(m, "mbridge_bottom_title_tv"));
        ImageView imageView9 = (ImageView) view.findViewById(a(m, "mbridge_reward_choice_one_like_iv"));
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new d(map, listB));
        }
        if (mBridgeImageViewFindViewById != null) {
            imageView4 = imageView;
            context = context2;
            viewGroup = mBRotationViewFindViewById2;
            imageView2 = imageView9;
            imageView3 = mBridgeImageViewFindViewById2;
            imageView5 = imageView8;
            textView = textView4;
            mBridgeImageViewFindViewById.setCustomBorder(20, 20, 0, 0, 10, -16777216);
            a(campaignEx2.getImageUrl(), (ImageView) mBridgeImageViewFindViewById, cVar, view);
            if (mBRotationViewFindViewById != null) {
                if (campaignEx2.getCanStart2C1Anim()) {
                    if (!TextUtils.isEmpty(campaignEx2.getIconUrl())) {
                        ImageView imageView10 = new ImageView(cVar.c());
                        imageView10.setLayoutParams(new FrameLayout.LayoutParams(-1, v0.a(cVar.c(), 200.0f)));
                        imageView10.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        mBRotationViewFindViewById.addView(imageView10);
                        a(campaignEx2.getIconUrl(), imageView10);
                        mBRotationViewFindViewById.setWidthRatio(0.45f);
                        mBRotationViewFindViewById.setHeightRatio(0.9f);
                        mBRotationViewFindViewById.setAutoscroll(true);
                    } else {
                        mBRotationViewFindViewById.setWidthRatio(1.0f);
                        mBRotationViewFindViewById.setHeightRatio(1.0f);
                        i2 = 0;
                        mBRotationViewFindViewById.setAutoscroll(false);
                    }
                } else {
                    i2 = 0;
                    mBRotationViewFindViewById.setWidthRatio(1.0f);
                    mBRotationViewFindViewById.setHeightRatio(1.0f);
                    mBRotationViewFindViewById.setAutoscroll(false);
                }
            }
            if (roundImageView != null) {
                roundImageView.setType(i2);
                a(campaignEx2.getIconUrl(), roundImageView);
            }
            if (imageView5 != null) {
                a(campaignEx2.getIconUrl(), imageView5);
            }
            if (textView3 != null) {
                if (!TextUtils.isEmpty(campaignEx2.getAppName())) {
                    textView3.setText(campaignEx2.getAppName());
                } else {
                    textView3.setVisibility(8);
                }
            }
            if (relativeLayout2 != null) {
                relativeLayout2.setOnClickListener(new e(map, listB));
            }
            if (imageView3 != null) {
                imageView3.setCustomBorder(20, 20, 0, 0, 10, -16777216);
                a(campaignEx.getImageUrl(), imageView3, cVar, view);
                if (viewGroup != null) {
                    if (campaignEx.getCanStart2C1Anim()) {
                        if (!TextUtils.isEmpty(campaignEx.getIconUrl())) {
                            ImageView imageView11 = new ImageView(cVar.c());
                            imageView11.setLayoutParams(new FrameLayout.LayoutParams(-1, v0.a(cVar.c(), 200.0f)));
                            imageView11.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            ViewGroup viewGroup2 = viewGroup;
                            viewGroup2.addView(imageView11);
                            a(campaignEx.getIconUrl(), imageView11);
                            viewGroup2.setWidthRatio(0.45f);
                            viewGroup2.setHeightRatio(0.9f);
                            viewGroup2.setAutoscroll(true);
                            i3 = 0;
                        } else {
                            ViewGroup viewGroup3 = viewGroup;
                            viewGroup3.setWidthRatio(1.0f);
                            viewGroup3.setHeightRatio(1.0f);
                            i3 = 0;
                            viewGroup3.setAutoscroll(false);
                        }
                        if (imageView4 != 0) {
                            imageView4.setType(i3);
                            a(campaignEx.getIconUrl(), imageView4);
                        }
                        imageView6 = imageViewFindViewById2;
                        if (imageView6 != null) {
                            a(campaignEx.getIconUrl(), imageView6);
                        }
                        textView2 = textView;
                        if (textView2 != null) {
                            textView2.setText(campaignEx.getAppName());
                        }
                        a(campaignEx2.getCMPTEntryUrl(), context, view, cVar.h(), map, campaignEx2);
                        imageView7 = imageView2;
                        if (imageView7 != null) {
                            if (cVar.h() == 1) {
                                Context context3 = context;
                                imageView7.setImageResource(i0.a(context3.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context3, 1), "drawable"));
                            } else {
                                Context context4 = context;
                                imageView7.setImageResource(i0.a(context4.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context4, 2), "drawable"));
                            }
                        }
                        if (eVar != null) {
                            eVar.a(view, null);
                        }
                    }
                    ViewGroup viewGroup4 = viewGroup;
                    i3 = 0;
                    viewGroup4.setWidthRatio(1.0f);
                    viewGroup4.setHeightRatio(1.0f);
                    viewGroup4.setAutoscroll(false);
                }
                if (imageView4 != 0) {
                    imageView4.setType(i3);
                    a(campaignEx.getIconUrl(), imageView4);
                }
                imageView6 = imageViewFindViewById2;
                if (imageView6 != null) {
                    a(campaignEx.getIconUrl(), imageView6);
                }
                textView2 = textView;
                if (textView2 != null) {
                    textView2.setText(campaignEx.getAppName());
                }
                a(campaignEx2.getCMPTEntryUrl(), context, view, cVar.h(), map, campaignEx2);
                imageView7 = imageView2;
                if (imageView7 != null) {
                    if (cVar.h() == 1) {
                        Context context5 = context;
                        imageView7.setImageResource(i0.a(context5.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context5, 1), "drawable"));
                    } else {
                        Context context6 = context;
                        imageView7.setImageResource(i0.a(context6.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context6, 2), "drawable"));
                    }
                }
                if (eVar != null) {
                    eVar.a(view, null);
                }
            }
            i3 = 0;
            if (imageView4 != 0) {
                imageView4.setType(i3);
                a(campaignEx.getIconUrl(), imageView4);
            }
            imageView6 = imageViewFindViewById2;
            if (imageView6 != null) {
                a(campaignEx.getIconUrl(), imageView6);
            }
            textView2 = textView;
            if (textView2 != null) {
                textView2.setText(campaignEx.getAppName());
            }
            a(campaignEx2.getCMPTEntryUrl(), context, view, cVar.h(), map, campaignEx2);
            imageView7 = imageView2;
            if (imageView7 != null) {
                if (cVar.h() == 1) {
                    Context context7 = context;
                    imageView7.setImageResource(i0.a(context7.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context7, 1), "drawable"));
                } else {
                    Context context8 = context;
                    imageView7.setImageResource(i0.a(context8.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context8, 2), "drawable"));
                }
            }
            if (eVar != null) {
                eVar.a(view, null);
            }
        }
        context = context2;
        viewGroup = mBRotationViewFindViewById2;
        imageView2 = imageView9;
        imageView3 = mBridgeImageViewFindViewById2;
        imageView4 = imageView;
        imageView5 = imageView8;
        textView = textView4;
        i2 = 0;
        if (roundImageView != null) {
            roundImageView.setType(i2);
            a(campaignEx2.getIconUrl(), roundImageView);
        }
        if (imageView5 != null) {
            a(campaignEx2.getIconUrl(), imageView5);
        }
        if (textView3 != null) {
            if (!TextUtils.isEmpty(campaignEx2.getAppName())) {
                textView3.setText(campaignEx2.getAppName());
            } else {
                textView3.setVisibility(8);
            }
        }
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new e(map, listB));
        }
        if (imageView3 != null) {
            imageView3.setCustomBorder(20, 20, 0, 0, 10, -16777216);
            a(campaignEx.getImageUrl(), imageView3, cVar, view);
            if (viewGroup != null) {
                if (campaignEx.getCanStart2C1Anim()) {
                    if (!TextUtils.isEmpty(campaignEx.getIconUrl())) {
                        ImageView imageView12 = new ImageView(cVar.c());
                        imageView12.setLayoutParams(new FrameLayout.LayoutParams(-1, v0.a(cVar.c(), 200.0f)));
                        imageView12.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        ViewGroup viewGroup5 = viewGroup;
                        viewGroup5.addView(imageView12);
                        a(campaignEx.getIconUrl(), imageView12);
                        viewGroup5.setWidthRatio(0.45f);
                        viewGroup5.setHeightRatio(0.9f);
                        viewGroup5.setAutoscroll(true);
                        i3 = 0;
                    } else {
                        ViewGroup viewGroup6 = viewGroup;
                        viewGroup6.setWidthRatio(1.0f);
                        viewGroup6.setHeightRatio(1.0f);
                        i3 = 0;
                        viewGroup6.setAutoscroll(false);
                    }
                    if (imageView4 != 0) {
                        imageView4.setType(i3);
                        a(campaignEx.getIconUrl(), imageView4);
                    }
                    imageView6 = imageViewFindViewById2;
                    if (imageView6 != null) {
                        a(campaignEx.getIconUrl(), imageView6);
                    }
                    textView2 = textView;
                    if (textView2 != null) {
                        textView2.setText(campaignEx.getAppName());
                    }
                    a(campaignEx2.getCMPTEntryUrl(), context, view, cVar.h(), map, campaignEx2);
                    imageView7 = imageView2;
                    if (imageView7 != null) {
                        if (cVar.h() == 1) {
                            Context context9 = context;
                            imageView7.setImageResource(i0.a(context9.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context9, 1), "drawable"));
                        } else {
                            Context context10 = context;
                            imageView7.setImageResource(i0.a(context10.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context10, 2), "drawable"));
                        }
                    }
                    if (eVar != null) {
                        eVar.a(view, null);
                    }
                }
                ViewGroup viewGroup7 = viewGroup;
                i3 = 0;
                viewGroup7.setWidthRatio(1.0f);
                viewGroup7.setHeightRatio(1.0f);
                viewGroup7.setAutoscroll(false);
            }
            if (imageView4 != 0) {
                imageView4.setType(i3);
                a(campaignEx.getIconUrl(), imageView4);
            }
            imageView6 = imageViewFindViewById2;
            if (imageView6 != null) {
                a(campaignEx.getIconUrl(), imageView6);
            }
            textView2 = textView;
            if (textView2 != null) {
                textView2.setText(campaignEx.getAppName());
            }
            a(campaignEx2.getCMPTEntryUrl(), context, view, cVar.h(), map, campaignEx2);
            imageView7 = imageView2;
            if (imageView7 != null) {
                if (cVar.h() == 1) {
                    Context context11 = context;
                    imageView7.setImageResource(i0.a(context11.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context11, 1), "drawable"));
                } else {
                    Context context12 = context;
                    imageView7.setImageResource(i0.a(context12.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context12, 2), "drawable"));
                }
            }
            if (eVar != null) {
                eVar.a(view, null);
            }
        }
        i3 = 0;
        if (imageView4 != 0) {
            imageView4.setType(i3);
            a(campaignEx.getIconUrl(), imageView4);
        }
        imageView6 = imageViewFindViewById2;
        if (imageView6 != null) {
            a(campaignEx.getIconUrl(), imageView6);
        }
        textView2 = textView;
        if (textView2 != null) {
            textView2.setText(campaignEx.getAppName());
        }
        a(campaignEx2.getCMPTEntryUrl(), context, view, cVar.h(), map, campaignEx2);
        imageView7 = imageView2;
        if (imageView7 != null) {
            if (cVar.h() == 1) {
                Context context13 = context;
                imageView7.setImageResource(i0.a(context13.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context13, 1), "drawable"));
            } else {
                Context context14 = context;
                imageView7.setImageResource(i0.a(context14.getApplicationContext(), com.mbridge.msdk.video.dynview.util.a.a(context14, 2), "drawable"));
            }
        }
        if (eVar != null) {
            eVar.a(view, null);
        }
    }

    /* JADX INFO: compiled from: DataEnergizeWrapper.java */
    public class j implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ ImageView a;
        final /* synthetic */ String b;
        final /* synthetic */ com.mbridge.msdk.video.dynview.c c;
        final /* synthetic */ View d;

        public j(ImageView imageView, String str, com.mbridge.msdk.video.dynview.c cVar, View view) {
            this.a = imageView;
            this.b = str;
            this.c = cVar;
            this.d = view;
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            ImageView imageView;
            if (bitmap == null || bitmap.isRecycled() || (imageView = this.a) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
            if (a.this.b != null) {
                a.this.b.put(SameMD5.getMD5(this.b), bitmap);
                a.this.a(this.c, this.d);
            }
        }

        public void onFailedLoad(String str, String str2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map map) {
        if (map != null) {
            try {
                if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof com.mbridge.msdk.video.dynview.listener.d)) {
                    ((com.mbridge.msdk.video.dynview.listener.d) map.get("choice_one_callback")).a();
                    b();
                }
            } catch (Exception e2) {
                q0.b("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    private void b(com.mbridge.msdk.video.dynview.c cVar, View view) {
        com.mbridge.msdk.video.dynview.shape.a.b bVarA = com.mbridge.msdk.video.dynview.shape.a.a();
        bVarA.orientation(cVar.h()).a(true);
        if (cVar.h() != 2 || cVar.m() > cVar.k()) {
            bVarA.b(cVar.m()).a(cVar.k());
        } else {
            bVarA.b(cVar.k()).a(cVar.m());
        }
        if (view.getBackground() == null) {
            view.setBackground(bVarA.build());
        }
    }

    private void b() {
        com.mbridge.msdk.video.dynview.util.draw.a.a().b();
        com.mbridge.msdk.video.dynview.util.time.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
            this.a = null;
        }
        com.mbridge.msdk.video.dynview.energize.a.a().a = null;
        if (this.l != null) {
            this.l = null;
        }
        Map<String, Bitmap> map = this.b;
        if (map != null) {
            if (map.entrySet() != null) {
                try {
                    Iterator<Map.Entry<String, Bitmap>> it = this.b.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Bitmap> next = it.next();
                        if (next != null && next.getValue() != null && !next.getValue().isRecycled()) {
                            next.getValue().recycle();
                        }
                        it.remove();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.b.clear();
        }
    }

    public void a(com.mbridge.msdk.video.dynview.c cVar, View view, com.mbridge.msdk.video.dynview.listener.e eVar) {
        if (eVar == null) {
            return;
        }
        if (cVar == null) {
            eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
            return;
        }
        try {
            ImageView imageView = (ImageView) view.findViewById(i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), "mbridge_iv_adbanner_bg", "id"));
            if (imageView != null) {
                imageView.setBackgroundColor(Color.parseColor(this.g));
            }
            ImageView imageView2 = (ImageView) view.findViewById(i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), "mbridge_iv_adbanner", "id"));
            if (imageView2 != null) {
                imageView2.setBackgroundColor(Color.parseColor(this.g));
            }
            eVar.a(view, new ArrayList());
        } catch (Exception e2) {
            q0.a("DataEnergizeWrapper", e2.getMessage());
            eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
        }
    }

    private void a(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        a(imageView, str, -1);
    }

    private void a(ImageView imageView, String str, int i2) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new i(i2, imageView));
    }

    private void a(String str, ImageView imageView, com.mbridge.msdk.video.dynview.c cVar, View view) {
        com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new j(imageView, str, cVar, view));
        try {
            Bitmap bitmapA = a();
            if (bitmapA == null || bitmapA.isRecycled()) {
                return;
            }
            b(cVar, view);
        } catch (Exception e2) {
            q0.b("DataEnergizeWrapper", e2.getMessage());
        }
    }

    private void a(String str, Context context, View view, int i2, Map map, CampaignEx campaignEx) {
        String strA = c1.a(str, "cltp");
        String strA2 = c1.a(str, "xt");
        long j2 = !TextUtils.isEmpty(strA) ? Long.parseLong(strA) : 0L;
        if (j2 != 0) {
            if (map != null && map.containsKey("is_dy_success")) {
                m = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            TextView textView = (TextView) view.findViewById(a(m, "mbridge_choice_one_countdown_tv"));
            if (textView != null) {
                textView.setTextSize(11.0f);
                textView.setTextColor(Color.parseColor(this.d));
                String str2 = this.e;
                com.mbridge.msdk.video.dynview.util.drawable.a.a(textView, 1, 12, str2, str2);
                textView.setVisibility(0);
                textView.setOnClickListener(new k(campaignEx, map));
                this.i = new C0010a(textView, strA2, campaignEx, map);
                com.mbridge.msdk.video.dynview.util.time.b bVarA = new com.mbridge.msdk.video.dynview.util.time.b().b(j2 * 1000).a(1000L).a(this.i);
                this.a = bVarA;
                bVarA.c();
            }
            ImageView imageView = (ImageView) view.findViewById(a(m, "mbridge_iv_link"));
            if (campaignEx == null) {
                return;
            }
            if (campaignEx.getAdchoice() != null) {
                campaignEx.getAdchoice().g("");
            }
            v0.a(4, imageView, campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), false, new b());
        }
    }

    private void a(ListView listView, com.mbridge.msdk.video.dynview.c cVar) {
        if (listView == null || cVar == null) {
            return;
        }
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = -1;
            float fK = (cVar.k() - v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 720.0f)) / 2.0f;
            int iA = v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 10.0f);
            int i2 = (int) fK;
            layoutParams.setMargins(iA, i2, iA, i2);
            listView.setLayoutParams(layoutParams);
        } catch (Exception e2) {
            q0.b("DataEnergizeWrapper", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map map, List<CampaignEx> list, int i2) {
        if (map == null || list == null || list.size() <= 1) {
            return;
        }
        if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof com.mbridge.msdk.video.dynview.listener.d)) {
            com.mbridge.msdk.video.dynview.listener.d dVar = (com.mbridge.msdk.video.dynview.listener.d) map.get("choice_one_callback");
            if (dVar != null) {
                dVar.a(list.get(i2));
                try {
                    CampaignEx campaignEx = list.get(i2);
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a(TTEDPEventConstants.EDP_EVENT_NAME_CLICK, "0");
                    eVar.a("time", Long.valueOf(this.h));
                    eVar.a("choose_cid", campaignEx.getId());
                    eVar.a("position", Integer.valueOf(i2));
                    eVar.a("type", "choseFromTwoSelect");
                    com.mbridge.msdk.video.module.report.a.a("2000103", campaignEx, eVar);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
            b();
            return;
        }
        if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof com.mbridge.msdk.video.dynview.listener.c)) {
            com.mbridge.msdk.video.dynview.listener.c cVar = (com.mbridge.msdk.video.dynview.listener.c) map.get("order_view_callback");
            if (cVar != null) {
                cVar.a(list.get(i2), i2);
            }
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map map) {
        if (map != null) {
            try {
                if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof com.mbridge.msdk.video.dynview.listener.c)) {
                    ((com.mbridge.msdk.video.dynview.listener.c) map.get("order_view_callback")).close();
                    b();
                }
            } catch (Exception e2) {
                q0.b("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.video.dynview.c cVar, View view) {
        Map<String, Bitmap> map = this.b;
        if (map == null || map.size() <= 1) {
            return;
        }
        new com.mbridge.msdk.video.dynview.ui.b().a(this.b, cVar, view);
    }

    private int a(boolean z, String str) {
        try {
            if (z) {
                if (TextUtils.isEmpty(str)) {
                    return -1;
                }
                return str.hashCode();
            }
            return i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), str, "id");
        } catch (Exception e2) {
            q0.b("DataEnergizeWrapper", e2.getMessage());
            return -1;
        }
    }

    private Bitmap a() {
        Bitmap bitmapCreateBitmap = null;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
            bitmapCreateBitmap.eraseColor(Color.parseColor(this.g));
            return bitmapCreateBitmap;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return bitmapCreateBitmap;
            }
            e2.printStackTrace();
            return bitmapCreateBitmap;
        }
    }
}
