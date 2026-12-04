package com.mathsolvenow.panda.ui.detail.v9.media;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ActivityVisualAnnotationFullscreenBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualAnnotationFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J2\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J8\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¨\u0006\u0010"}, d2 = {"com/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenActivity$loadImage$1", "Lcom/bumptech/glide/request/RequestListener;", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", "", "e", "Lcom/bumptech/glide/load/engine/GlideException;", "model", "", "target", "Lcom/bumptech/glide/request/target/Target;", "isFirstResource", "onResourceReady", "resource", "dataSource", "Lcom/bumptech/glide/load/DataSource;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisualAnnotationFullscreenActivity$loadImage$1 implements RequestListener<Drawable> {
    public final /* synthetic */ VisualAnnotationFullscreenActivity a;

    public VisualAnnotationFullscreenActivity$loadImage$1(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        this.a = visualAnnotationFullscreenActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        ((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).photoView.setAnnotations(visualAnnotationFullscreenActivity.M());
        String str = visualAnnotationFullscreenActivity.com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity.RESULT_SELECTED_ANNOTATION_ID java.lang.String;
        if (str != null) {
            ((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).photoView.selectAnnotation(str, false, true);
        }
    }

    public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
        Intrinsics.checkNotNullParameter(target, "target");
        ToastUtils.showShort(R.string.solvely_fail);
        return false;
    }

    public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
        return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        AppCompatImageView appCompatImageView = ((ActivityVisualAnnotationFullscreenBinding) this.a.getMDatabind()).photoView;
        final VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity = this.a;
        appCompatImageView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.c1
            @Override // java.lang.Runnable
            public final void run() {
                VisualAnnotationFullscreenActivity$loadImage$1.b(visualAnnotationFullscreenActivity);
            }
        });
        return false;
    }
}
