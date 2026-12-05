package cn.jpush.android.x;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h {
    public static boolean a(ArrayList<String> arrayList, Context context, String str, String str2, boolean z) throws Throwable {
        boolean z2;
        String strC;
        Logger.v("RichHelper", "action:loadHtmlImageResources - urlPrefix:" + str);
        if (!cn.jpush.android.ad.b.c(str) || context == null || arrayList.size() <= 0 || TextUtils.isEmpty(str2)) {
            return true;
        }
        boolean z3 = true;
        for (String strA : arrayList) {
            String str3 = (strA == null || strA.startsWith(JPushConstants.HTTP_PRE) || strA.startsWith(JPushConstants.HTTPS_PRE)) ? strA : str + strA;
            if (cn.jpush.android.ad.b.a(str3, false)) {
                byte[] bArrB = cn.jpush.android.w.b.b(context, str3, "notify_h_img", 5, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                if (bArrB != null) {
                    try {
                        String strSubstring = "";
                        if (strA.startsWith(JPushConstants.HTTP_PRE) || strA.startsWith(JPushConstants.HTTPS_PRE)) {
                            z2 = false;
                            strSubstring = strA.substring(0, strA.lastIndexOf("/") + 1);
                            strA = cn.jpush.android.ad.d.a(strA, false);
                        } else {
                            z2 = false;
                        }
                        if (z) {
                            strC = cn.jpush.android.ad.d.c(context, str2);
                        } else {
                            try {
                                strC = cn.jpush.android.ad.d.b(context, str2);
                            } catch (Exception e) {
                                e = e;
                                Logger.ww("RichHelper", "Write storage error,  create img file fail.", e);
                                z3 = z2;
                            }
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            strC = strSubstring.replaceAll(str, strC);
                        }
                        String str4 = strC + strA;
                        cn.jpush.android.ad.d.a(str4, bArrB);
                        Logger.v("RichHelper", "Succeed to load image - " + str4);
                    } catch (Exception e2) {
                        e = e2;
                        z2 = false;
                    }
                } else {
                    z2 = false;
                    cn.jpush.android.helper.c.a(str2, 1020L, (String) null, context);
                }
            } else {
                z2 = false;
            }
            z3 = z2;
        }
        return z3;
    }
}
