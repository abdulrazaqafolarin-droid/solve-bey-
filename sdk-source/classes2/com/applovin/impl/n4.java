package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class n4 {
    private final Activity a;
    private final int b;
    private final int c;
    private final boolean d;
    private final boolean e;

    public n4(Activity activity) {
        this.a = activity;
        int iD = n7.d(activity);
        this.c = iD;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(activity);
        this.d = zIsTablet;
        this.b = a(iD, zIsTablet);
        this.e = zIsTablet && 2 == a(activity);
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        int i2;
        if (!bVar.x0() || (i2 = this.b) == -1) {
            a(bVar.W());
        } else {
            a(i2);
        }
    }

    private int a(int i2, boolean z) {
        if (z && this.e) {
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 1) {
                return 9;
            }
            if (i2 == 2) {
                return 8;
            }
            return i2 == 3 ? 1 : -1;
        }
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 9;
        }
        return i2 == 3 ? 8 : -1;
    }

    private void a(com.applovin.impl.sdk.ad.b.c cVar) {
        if (cVar == com.applovin.impl.sdk.ad.b.c.ACTIVITY_PORTRAIT) {
            if (this.d && this.e) {
                int i2 = this.c;
                if (i2 != 1 && i2 != 3) {
                    a(1);
                    return;
                } else if (i2 == 1) {
                    a(9);
                    return;
                } else {
                    a(1);
                    return;
                }
            }
            int i3 = this.c;
            if (i3 != 0 && i3 != 2) {
                a(1);
                return;
            } else {
                a(i3 != 0 ? 9 : 1);
                return;
            }
        }
        if (cVar == com.applovin.impl.sdk.ad.b.c.ACTIVITY_LANDSCAPE) {
            if (this.d && this.e) {
                int i4 = this.c;
                if (i4 != 0 && i4 != 2) {
                    a(0);
                    return;
                } else {
                    a(i4 != 2 ? 0 : 8);
                    return;
                }
            }
            int i5 = this.c;
            if (i5 != 1 && i5 != 3) {
                a(0);
            } else {
                a(i5 == 1 ? 0 : 8);
            }
        }
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = n7.f(context).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    private void a(int i2) {
        try {
            this.a.setRequestedOrientation(i2);
        } catch (Throwable unused) {
        }
    }
}
