package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx {
    private boolean bob;
    protected int kq;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq oq;

    public static abstract class kq implements View.OnLayoutChangeListener {
        private int kq;
        private int oq;

        private kq() {
        }

        public abstract void kq(int i, int i2);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.kq && i10 == this.oq) {
                return;
            }
            this.kq = i9;
            this.oq = i10;
            kq(i9, i10);
        }
    }

    public ubx(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.kq = 0;
        this.bob = false;
        this.oq = kqVar;
        oq();
        try {
            this.kq = bss.bob(kqVar.yyl, bss.kq());
            if (!kqVar.yyl.getWindow().hasFeature(1)) {
                kqVar.yyl.requestWindowFeature(1);
            }
            kqVar.yyl.getWindow().addFlags(16777344);
            if (kqVar.oxe == 2 || !bss.bob(kqVar.yyl)) {
                kqVar.yyl.getWindow().addFlags(MemoryConstants.KB);
            }
            this.bob = kqVar.rrl;
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void bob() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar.oxe != 2) {
            oq(kqVar.yyl, 1);
        } else if (kqVar.xp) {
            oq(kqVar.yyl, 8);
        } else {
            oq(kqVar.yyl, 0);
        }
    }

    private float csi() {
        return bss.bob(this.oq.yyl, bss.vvw(this.oq.yyl));
    }

    private float fou() {
        return bss.bob(this.oq.yyl, bss.wki(this.oq.yyl));
    }

    private static boolean kq(int i, int i2) {
        return i == 2 && i2 == 2;
    }

    private void oq() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        kqVar.ye = kqVar.oq.tqu();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
        kqVar2.oxe = kq(kqVar2.yyl, kqVar2.oq);
    }

    private float[] oq(int i) {
        float fCsi = csi();
        float fFou = fou();
        int i2 = this.oq.oxe;
        if ((i2 == 1) != (fCsi > fFou)) {
            float f = fCsi + fFou;
            fFou = f - fFou;
            fCsi = f - fFou;
        }
        if (i2 == 1) {
            fCsi -= i;
        } else {
            fFou -= i;
        }
        return new float[]{fFou, fCsi};
    }

    public static class oq {
        private kq kq;

        public void kq(Activity activity) {
            Window window;
            if (this.kq == null || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.getDecorView().removeOnLayoutChangeListener(this.kq);
            this.kq = null;
        }

        public void kq(final Activity activity, final int i, final float f, final boolean z2) {
            if (this.kq != null) {
                return;
            }
            try {
                final boolean z3 = com.bytedance.sdk.openadsdk.core.sns.fou().syw() == 1;
                final boolean zBob = bss.bob(activity);
                if (zBob || z3) {
                    this.kq = new kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.ubx.oq.1
                        boolean kq;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        private void oq() {
                            try {
                                int iBob = ubx.bob(activity, i);
                                View decorView = activity.getWindow().getDecorView();
                                if (iBob == 0) {
                                    int[] iArrOq = ubx.oq(activity, decorView, i, zBob, z3);
                                    if (iArrOq[4] == 1) {
                                        this.kq = ubx.oq(decorView, iArrOq[0], iArrOq[1], iArrOq[2], iArrOq[3], f);
                                    }
                                } else if (this.kq) {
                                    decorView.setPadding(decorView.getPaddingLeft(), 0, decorView.getPaddingRight(), decorView.getPaddingBottom());
                                    this.kq = false;
                                }
                            } catch (Throwable unused) {
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.component.reward.kq.ubx.kq
                        public void kq(int i2, int i3) {
                            if (z2) {
                                oq();
                            } else {
                                kq();
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x00a7 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x0013, B:8:0x0046, B:10:0x005e, B:12:0x0067, B:14:0x0075, B:15:0x0079, B:26:0x00a1, B:28:0x00a7, B:29:0x00ac, B:31:0x00b4, B:16:0x007c, B:18:0x0080, B:20:0x008e, B:22:0x0092, B:23:0x0098, B:25:0x009c, B:33:0x00ba, B:35:0x00be, B:7:0x002d), top: B:38:0x0000 }] */
                        /* JADX WARN: Code duplicated, block: B:31:0x00b4 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x0013, B:8:0x0046, B:10:0x005e, B:12:0x0067, B:14:0x0075, B:15:0x0079, B:26:0x00a1, B:28:0x00a7, B:29:0x00ac, B:31:0x00b4, B:16:0x007c, B:18:0x0080, B:20:0x008e, B:22:0x0092, B:23:0x0098, B:25:0x009c, B:33:0x00ba, B:35:0x00be, B:7:0x002d), top: B:38:0x0000 }] */
                        /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
                        private void kq() {
                            int iAbs;
                            float fKq;
                            try {
                                if (i == 2 && activity.getResources().getConfiguration().orientation == 2) {
                                    iAbs = Math.abs(bss.wki(activity) - activity.getWindow().getDecorView().getWidth());
                                } else {
                                    iAbs = Math.abs(bss.vvw(activity) - activity.getWindow().getDecorView().getHeight());
                                }
                                View decorView = activity.getWindow().getDecorView();
                                int paddingLeft = decorView.getPaddingLeft();
                                int paddingRight = decorView.getPaddingRight();
                                int paddingBottom = decorView.getPaddingBottom();
                                if (iAbs == 0) {
                                    int paddingTop = decorView.getPaddingTop();
                                    if (i == 1 && activity.getResources().getConfiguration().orientation == 1) {
                                        fKq = bss.kq();
                                    } else {
                                        if (i == 2 && activity.getResources().getConfiguration().orientation == 2) {
                                            if (zBob) {
                                                paddingLeft += (int) bss.kq();
                                            }
                                            if (z3) {
                                                fKq = bss.kq();
                                            }
                                        }
                                        if (decorView.isAttachedToWindow()) {
                                            decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                                            this.kq = true;
                                        }
                                        if (f == 100.0f) {
                                            decorView.setBackgroundColor(-16777216);
                                            return;
                                        }
                                        return;
                                    }
                                    paddingTop += (int) fKq;
                                    if (decorView.isAttachedToWindow()) {
                                        decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                                        this.kq = true;
                                    }
                                    if (f == 100.0f) {
                                        decorView.setBackgroundColor(-16777216);
                                        return;
                                    }
                                    return;
                                }
                                if (this.kq) {
                                    decorView.setPadding(paddingLeft, 0, paddingRight, paddingBottom);
                                    this.kq = false;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    };
                    activity.getWindow().getDecorView().addOnLayoutChangeListener(this.kq);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int bob(Activity activity, int i) {
        int i2 = activity.getResources().getConfiguration().orientation;
        View decorView = activity.getWindow().getDecorView();
        if (kq(i, i2)) {
            return Math.abs(bss.wki(activity) - decorView.getWidth());
        }
        return Math.abs(bss.vvw(activity) - decorView.getHeight());
    }

    public void kq(rs rsVar) {
        if (rsVar == null) {
            return;
        }
        rsVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.ubx.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = ubx.this.oq.yyl.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public static int kq(Activity activity, uml umlVar) {
        if (26 == Build.VERSION.SDK_INT) {
            return activity.getResources().getConfiguration().orientation == 1 ? 1 : 2;
        }
        return umlVar.nvp();
    }

    private static void oq(Activity activity, int i) {
        if (activity.getRequestedOrientation() == i) {
            return;
        }
        int i2 = activity.getResources().getConfiguration().orientation;
        activity.setRequestedOrientation(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oq(View view, int i, int i2, int i3, int i4, float f) {
        if (!view.isAttachedToWindow()) {
            return false;
        }
        view.setPadding(i, i2, i3, i4);
        if (f != 100.0f) {
            return true;
        }
        view.setBackgroundColor(-16777216);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    public void kq(boolean z2) {
        float fMin;
        float fMax;
        int iMax;
        int iMax2;
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 != 26) {
            if (i2 == 27) {
                try {
                    bob();
                } catch (Throwable unused) {
                }
            } else {
                bob();
            }
        }
        float fFou = fou();
        float fCsi = csi();
        if (this.oq.oxe == 2) {
            fMin = Math.max(fFou, fCsi);
            fMax = Math.min(fFou, fCsi);
        } else {
            fMin = Math.min(fFou, fCsi);
            fMax = Math.max(fFou, fCsi);
        }
        Activity activity = this.oq.yyl;
        int iBob = bss.bob(activity, bss.kq());
        if (this.oq.oxe != 2) {
            if (bss.bob(activity)) {
                fMax -= iBob;
            }
        } else if (bss.bob(activity)) {
            fMin -= iBob;
        }
        if (z2) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
            kqVar.jq = (int) fMin;
            kqVar.pms = (int) fMax;
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
        int i3 = 20;
        if (kqVar2.oxe != 2) {
            float f = kqVar2.ye;
            if (f == 0.0f || f == 100.0f) {
                i3 = 0;
                iMax = 0;
                iMax2 = 0;
                i = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                i = iMax2;
                iMax = 20;
            }
        } else {
            float f2 = kqVar2.ye;
            if (f2 == 0.0f || f2 == 100.0f) {
                i3 = 0;
                iMax = 0;
                iMax2 = 0;
                i = 0;
            } else {
                iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f2)) / 2.0f, 0.0f);
                iMax2 = 20;
                i = 20;
                i3 = iMax;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.oq;
        float f3 = i3;
        float f4 = iMax;
        kqVar3.jq = (int) ((fMin - f3) - f4);
        float f5 = iMax2;
        float f6 = i;
        kqVar3.pms = (int) ((fMax - f5) - f6);
        com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar3.aq;
        if (sytVar == null || sytVar.nn == 0) {
            activity.getWindow().getDecorView().setPadding(bss.oq(activity, f3), bss.oq(activity, f5), bss.oq(activity, f4), bss.oq(activity, f6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int[] oq(Activity activity, View view, int i, boolean z2, boolean z3) {
        int paddingLeft;
        int paddingBottom;
        int paddingTop;
        int paddingRight;
        float fKq;
        int i2 = 0;
        if (activity != null && view != null) {
            int i3 = activity.getResources().getConfiguration().orientation;
            int paddingLeft2 = view.getPaddingLeft();
            int paddingTop2 = view.getPaddingTop();
            int paddingRight2 = view.getPaddingRight();
            int paddingBottom2 = view.getPaddingBottom();
            if (i == 1) {
                if (i3 == 1) {
                    fKq = bss.kq();
                    paddingTop2 += (int) fKq;
                    i2 = 1;
                } else {
                    paddingLeft2 += (int) bss.kq();
                }
            } else if (i == 2) {
                if (i3 == 2) {
                    if (z2) {
                        paddingLeft2 += (int) bss.kq();
                        i2 = 1;
                    }
                    if (z3) {
                        fKq = bss.kq();
                        paddingTop2 += (int) fKq;
                        i2 = 1;
                    }
                } else {
                    paddingTop2 += (int) bss.kq();
                }
            }
            return new int[]{paddingLeft2, paddingTop2, paddingRight2, paddingBottom2, i2};
        }
        if (view != null) {
            paddingLeft = view.getPaddingLeft();
            paddingTop = view.getPaddingTop();
            paddingRight = view.getPaddingRight();
            paddingBottom = view.getPaddingBottom();
        } else {
            paddingLeft = 0;
            paddingBottom = 0;
            paddingTop = 0;
            paddingRight = 0;
        }
        return new int[]{paddingLeft, paddingTop, paddingRight, paddingBottom, 0};
    }

    public float[] kq(int i) {
        float[] fArrOq = new float[2];
        Activity activity = this.oq.yyl;
        View decorView = activity.getWindow().getDecorView();
        int paddingLeft = decorView.getPaddingLeft();
        int paddingTop = decorView.getPaddingTop();
        if (this.bob && paddingLeft == 0 && paddingTop == 0 && bob(activity, i) == 0) {
            int[] iArrOq = oq(activity, decorView, i, bss.bob(activity), com.bytedance.sdk.openadsdk.core.sns.fou().syw() == 1);
            int i2 = iArrOq[0];
            paddingTop = iArrOq[1];
            paddingLeft = i2;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35 && this.oq.oq.tqu() == 100.0f) {
            fArrOq[0] = decorView.getWidth() - paddingLeft;
            fArrOq[1] = decorView.getHeight() - paddingTop;
        } else {
            fArrOq[0] = decorView.getWidth() - (paddingLeft * 2);
            fArrOq[1] = decorView.getHeight() - (paddingTop * 2);
        }
        fArrOq[0] = bss.bob(activity, fArrOq[0]);
        float fBob = bss.bob(activity, fArrOq[1]);
        fArrOq[1] = fBob;
        if (fArrOq[0] < 10.0f || fBob < 10.0f) {
            fArrOq = oq(this.kq);
        }
        if (i3 != 26 && i3 != 27) {
            if (activity.getResources() != null && activity.getResources().getConfiguration() != null) {
                if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                    if (i == 2) {
                        float f = fArrOq[0];
                        float f2 = fArrOq[1];
                        if (f < f2) {
                            fArrOq[1] = f;
                            fArrOq[0] = f2;
                        }
                    } else {
                        float f3 = fArrOq[0];
                        float f4 = fArrOq[1];
                        if (f3 > f4) {
                            fArrOq[1] = f3;
                            fArrOq[0] = f4;
                        }
                    }
                }
            }
            float f5 = fArrOq[0];
            float f6 = fArrOq[1];
        }
        return fArrOq;
    }

    public void kq() {
        bss.kq(this.oq.yyl);
        this.oq.yyl.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.ubx.2
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (ubx.this.oq.yyl.isFinishing()) {
                            return;
                        }
                        ubx.this.oq.yyl.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.ubx.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                bss.kq(ubx.this.oq.yyl);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        fax.bob("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }
}
