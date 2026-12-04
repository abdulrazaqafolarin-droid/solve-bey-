package com.mathsolvenow.panda.ui.multiphoto;

import android.os.Handler;
import com.mathsolvenow.panda.databinding.ActivityMultiPhotoBinding;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiPhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"com/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity$showEditMode$2", "Lcom/yalantis/ucrop/view/TransformImageView$TransformImageListener;", "onLoadComplete", "", "onLoadFailure", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onRotate", "currentAngle", "", "onScale", "currentScale", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiPhotoActivity$showEditMode$2 implements TransformImageView.TransformImageListener {
    public final /* synthetic */ MultiPhotoActivity a;
    public final /* synthetic */ MultiPhotoItem b;
    public final /* synthetic */ boolean c;

    public MultiPhotoActivity$showEditMode$2(MultiPhotoActivity multiPhotoActivity, MultiPhotoItem multiPhotoItem, boolean z) {
        this.a = multiPhotoActivity;
        this.b = multiPhotoItem;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(MultiPhotoActivity multiPhotoActivity, MultiPhotoItem multiPhotoItem, boolean z) {
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).editCropView.getOverlayView().setFreestyleCropMode(1);
        UCropView.CropState cropState = (UCropView.CropState) multiPhotoActivity.cropStates.get(multiPhotoItem.getId());
        if (cropState != null) {
            ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).editCropView.restoreCropState(cropState);
        } else if (multiPhotoItem.isFirstPhoto() && multiPhotoActivity.firstCropRect != null) {
            ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).editCropView.setExactCropRect(multiPhotoActivity.firstCropRect);
        }
        if (z) {
            return;
        }
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).editCropView.updateTextViewPosition();
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).editCropView.setGuideTextVisible(Boolean.TRUE);
    }

    public void onLoadComplete() {
        Handler handler = this.a.mainHandler;
        final MultiPhotoActivity multiPhotoActivity = this.a;
        final MultiPhotoItem multiPhotoItem = this.b;
        final boolean z = this.c;
        handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.m0
            @Override // java.lang.Runnable
            public final void run() {
                MultiPhotoActivity$showEditMode$2.b(multiPhotoActivity, multiPhotoItem, z);
            }
        });
    }

    public void onLoadFailure(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public void onRotate(float currentAngle) {
    }

    public void onScale(float currentScale) {
    }
}
