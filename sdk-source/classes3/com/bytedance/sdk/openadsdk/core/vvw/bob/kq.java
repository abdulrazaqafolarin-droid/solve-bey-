package com.bytedance.sdk.openadsdk.core.vvw.bob;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static final Set<String> kq = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.kq.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> oq = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.vvw.bob.kq.2
        {
            add("application/x-javascript");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.vvw.bob.kq$kq, reason: collision with other inner class name */
    public enum EnumC0079kq {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    public enum oq {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    @NonNull
    public static Point kq(Context context, int i, int i2, oq oqVar) {
        if (context == null) {
            context = sns.kq();
        }
        Point point = new Point(i, i2);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int iOq = bss.oq(context, i);
        int iOq2 = bss.oq(context, i2);
        if (iOq <= width && iOq2 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (oq.HTML_RESOURCE == oqVar) {
            point2.x = Math.min(width, iOq);
            point2.y = Math.min(height, iOq2);
        } else {
            float f = iOq;
            float f2 = f / width;
            float f3 = iOq2;
            float f4 = f3 / height;
            if (f2 >= f4) {
                point2.x = width;
                point2.y = (int) (f3 / f2);
            } else {
                point2.x = (int) (f / f4);
                point2.y = height;
            }
        }
        int i3 = point2.x;
        if (i3 < 0 || point2.y < 0) {
            return point;
        }
        point2.x = bss.bob(context, i3);
        point2.y = bss.bob(context, point2.y);
        return point2;
    }
}
