package cn.jiguang.commons.a;

import android.annotation.TargetApi;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.api.JThirdPlatFormInterface;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cn {
    @TargetApi(11)
    public static String a(Context context, Uri uri) {
        try {
            String strB = hx.b("Oi3ZFT8+schQHSyFZbsdUg==", f.c);
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(strB, null, null);
            contentProviderClientAcquireUnstableContentProviderClient.close();
            if (bundleCall.getInt(JThirdPlatFormInterface.KEY_CODE, -1) != 0) {
                return bundleCall.getString("message");
            }
            String string = bundleCall.getString(TtmlNode.ATTR_ID);
            di.a("NubiaIdManager", "succeed:" + string);
            return string;
        } catch (Throwable th) {
            di.d("NubiaIdManager", "get ids-o err:" + th.getMessage());
            return null;
        }
    }
}
