package cn.jiguang.commons.a;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dt {
    public static final String a = hf.a(new byte[]{80, 59, 80, 96, 112, 82, 77, 79});
    public static final String b = hf.a(new byte[]{104, 13, 76, 65, 82});
    public static final String c = hf.a(new byte[]{65, 37, 85, 126, 94, 84, 124, 102, 98, 60, 125, 100, 44});
    public static final String d = hf.a(new byte[]{72, 13, 122, 103, 101, 60, 93, 69, 109, 105, 59, 124, 84, 21, 106, 125, 123});
    public static final String e = hf.a(new byte[]{105, 29, 67, 118, 123, 59, 124, 85, 84, 120, 37, 117, 126, 94, 84, 124, 102, 98, 60, 93, 68, 44});
    public static final String f = hf.a(new byte[]{105, 29, 65, 116, 114, 59, 124, 85, 84, 120, 37, 117, 126, 94, 84, 124, 102, 98, 60, 93, 68, 44});

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f117g = hf.a(new byte[]{76, 112, 106, 124, 100, 68, 73, 117, 123, 56, 98, 95});

    public static String a(Context context, String str) {
        if (context == null) {
            context = gy.a();
        }
        File filesDir = context.getFilesDir();
        File file = new File(filesDir, "zl");
        return (file.exists() || file.mkdirs()) ? new File(file, str).getAbsolutePath() : new File(filesDir, str).getAbsolutePath();
    }
}
