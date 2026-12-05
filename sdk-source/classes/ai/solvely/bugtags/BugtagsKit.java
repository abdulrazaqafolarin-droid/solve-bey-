package ai.solvely.bugtags;

import android.app.Activity;
import android.content.Context;
import com.didichuxing.doraemonkit.kit.AbstractKit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BugtagsKit.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0012"}, d2 = {"Lai/solvely/bugtags/BugtagsKit;", "Lcom/didichuxing/doraemonkit/kit/AbstractKit;", "<init>", "()V", "name", "", "getName", "()I", "icon", "getIcon", "onAppInit", "", "context", "Landroid/content/Context;", "onClickWithReturn", "", "activity", "Landroid/app/Activity;", "bugtags-noop_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BugtagsKit extends AbstractKit {
    public int getIcon() {
        return R.drawable.bugtags_kit_icon;
    }

    public int getName() {
        return R.string.bugtags_kit_name;
    }

    public boolean onClickWithReturn(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return true;
    }

    public void onAppInit(@Nullable Context context) {
    }
}
