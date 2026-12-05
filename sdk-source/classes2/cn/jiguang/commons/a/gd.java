package cn.jiguang.commons.a;

import android.telephony.CellInfo;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gd {
    private gd() {
    }

    public static List<p> a(boolean z) {
        ec ecVarB;
        int iValueOf;
        p pVarA;
        di.a("JLocationCell", "collect:cmd=" + z);
        ArrayList arrayList = new ArrayList();
        try {
            List<CellInfo> listC = ay.a().c(1501, z);
            StringBuilder sb = new StringBuilder("ret:");
            sb.append(listC == null ? 0 : listC.size());
            di.a("JLocationCell", sb.toString());
            if (listC != null && !listC.isEmpty()) {
                String strB = ay.a().b(1506, z);
                String strB2 = ay.a().b(1507, z);
                di.a("JLocationCell", "opr:" + strB);
                for (CellInfo cellInfo : listC) {
                    if (cellInfo != null && (pVarA = gw.a(cellInfo)) != null) {
                        if (TextUtils.equals(pVarA.e, strB)) {
                            pVarA.f = strB2;
                        }
                        arrayList.add(pVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    ecVarB = ec.b();
                    iValueOf = 3001;
                } else {
                    ecVarB = ec.b();
                    iValueOf = Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS);
                }
                ecVarB.d(iValueOf);
                return arrayList;
            }
            di.d("JLocationCell", "no cell");
            ec.b().d((Object) 3001);
            return null;
        } catch (Throwable th) {
            di.e("JLocationCell", "err:" + th.getMessage());
            ec.b().d((Object) 3002);
            return null;
        }
    }

    public /* synthetic */ gd(byte b) {
        this();
    }
}
