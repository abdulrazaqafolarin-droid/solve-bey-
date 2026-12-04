package com.mathsolvenow.panda.app.util;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.App;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FontUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/app/util/FontUtil;", "", "<init>", "()V", "getInterBoldStyle", "Landroid/graphics/Typeface;", "getInterMediumStyle", "getInterRegularStyle", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FontUtil {

    @NotNull
    public static final FontUtil INSTANCE = new FontUtil();

    @Nullable
    public final Typeface getInterBoldStyle() {
        return ResourcesCompat.getFont(App.INSTANCE.getInstance(), R.font.inter_bold);
    }

    @Nullable
    public final Typeface getInterMediumStyle() {
        return ResourcesCompat.getFont(App.INSTANCE.getInstance(), R.font.inter_medium);
    }

    @Nullable
    public final Typeface getInterRegularStyle() {
        return ResourcesCompat.getFont(App.INSTANCE.getInstance(), R.font.inter_regular);
    }
}
