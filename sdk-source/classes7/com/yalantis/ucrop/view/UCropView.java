package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.callback.CropBoundsChangeListener;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class UCropView extends FrameLayout {
    private static final float DEFAULT_CORNER_RADIUS = 16.0f;
    public static final int GUIDE_POSITION_ABOVE = 0;
    public static final int GUIDE_POSITION_BELOW = 1;
    private int defaultPadding;
    private int guideTextPosition;
    private TextView guideTextView;
    private boolean hideGuideTextOnCropMove;
    private GestureCropImageView mGestureCropImageView;
    private final OverlayView mViewOverlay;
    private float margin9;
    private OnCropChangeListener onCropChangeListener;
    private String selectText;

    public static class CropState {
        private final RectF cropRect;
        private final RectF cropViewRect;
        private final boolean guideTextHidden;
        private final Matrix imageMatrix;

        public CropState(Matrix matrix, RectF rectF, RectF rectF2, boolean z) {
            this.imageMatrix = new Matrix(matrix);
            this.cropViewRect = new RectF(rectF);
            this.cropRect = new RectF(rectF2);
            this.guideTextHidden = z;
        }

        public boolean isGuideTextHidden() {
            return this.guideTextHidden;
        }
    }

    public interface OnCropChangeListener {
        void onCropRectUpdated(RectF rectF);
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void addPromptText() {
        TextView textView = new TextView(getContext());
        this.guideTextView = textView;
        textView.setTextColor(-1);
        this.guideTextView.getPaint().setFakeBoldText(true);
        addView(this.guideTextView, new FrameLayout.LayoutParams(-2, -2));
        this.guideTextView.setVisibility(4);
        updateTextViewPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void resetBottomPadding() {
        if (this.mViewOverlay.getPaddingBottom() != this.defaultPadding) {
            OverlayView overlayView = this.mViewOverlay;
            overlayView.setPadding(overlayView.getPaddingLeft(), this.mViewOverlay.getPaddingTop(), this.mViewOverlay.getPaddingRight(), this.defaultPadding);
        }
        if (this.mGestureCropImageView.getPaddingBottom() != this.defaultPadding) {
            AppCompatImageView appCompatImageView = this.mGestureCropImageView;
            appCompatImageView.setPadding(appCompatImageView.getPaddingLeft(), this.mGestureCropImageView.getPaddingTop(), this.mGestureCropImageView.getPaddingRight(), this.defaultPadding);
        }
    }

    private void setListenersToViews() {
        this.mGestureCropImageView.setCropBoundsChangeListener(new CropBoundsChangeListener() { // from class: com.yalantis.ucrop.view.UCropView.1
            @Override // com.yalantis.ucrop.callback.CropBoundsChangeListener
            public void onCropAspectRatioChanged(float f) {
                UCropView.this.mViewOverlay.setTargetAspectRatio(f);
            }
        });
        this.mViewOverlay.setOverlayViewChangeListener(new OverlayViewChangeListener() { // from class: com.yalantis.ucrop.view.UCropView.2
            @Override // com.yalantis.ucrop.callback.OverlayViewChangeListener
            public void onCropRectUpdated(RectF rectF) {
                UCropView.this.mGestureCropImageView.setCropRect(rectF, false);
                UCropView.this.mGestureCropImageView.adjustImageToFitCropRect(true);
                if (UCropView.this.hideGuideTextOnCropMove && UCropView.this.guideTextView.getVisibility() == 0) {
                    UCropView.this.guideTextView.setVisibility(8);
                    UCropView.this.resetBottomPadding();
                }
                if (UCropView.this.onCropChangeListener != null) {
                    UCropView.this.onCropChangeListener.onCropRectUpdated(rectF);
                }
            }
        });
        this.mViewOverlay.setCropRectMoveListener(new OverlayView.CropRectMoveListener() { // from class: com.yalantis.ucrop.view.UCropView.3
            @Override // com.yalantis.ucrop.view.OverlayView.CropRectMoveListener
            public void onCropRectMoving(RectF rectF) {
                UCropView.this.updateTextViewPosition();
            }

            @Override // com.yalantis.ucrop.view.OverlayView.CropRectMoveListener
            public void onCropRectMovingStart() {
                if (UCropView.this.hideGuideTextOnCropMove) {
                    return;
                }
                UCropView.this.guideTextView.setText(UCropView.this.selectText);
            }

            @Override // com.yalantis.ucrop.view.OverlayView.CropRectMoveListener
            public void onCropRectMovingEnd() {
            }
        });
    }

    private void setupCornerRadius() {
        this.mGestureCropImageView.setImageCornerRadius(getResources().getDisplayMetrics().density * 16.0f);
    }

    @NonNull
    public GestureCropImageView getCropImageView() {
        return this.mGestureCropImageView;
    }

    @Nullable
    public RectF getCropRectInImage() {
        if (!this.mGestureCropImageView.mBitmapLaidOut) {
            return null;
        }
        Matrix matrix = new Matrix();
        this.mGestureCropImageView.getImageMatrix().invert(matrix);
        RectF rectF = new RectF(this.mGestureCropImageView.getCropRect());
        matrix.mapRect(rectF);
        return rectF;
    }

    public float getCurrentAngle() {
        return this.mGestureCropImageView.getCurrentAngle();
    }

    @NonNull
    public OverlayView getOverlayView() {
        return this.mViewOverlay;
    }

    public boolean isGuideTextHidden() {
        return this.guideTextView.getVisibility() != 0;
    }

    public void resetCropImageView() {
        removeView(this.mGestureCropImageView);
        this.mGestureCropImageView = new GestureCropImageView(getContext());
        setListenersToViews();
        this.mGestureCropImageView.setCropRect(getOverlayView().getCropViewRect());
        addView((View) this.mGestureCropImageView, 0);
    }

    public void restoreCropState(CropState cropState) {
        if (cropState == null) {
            return;
        }
        OverlayViewChangeListener overlayViewChangeListener = getOverlayView().getOverlayViewChangeListener();
        CropBoundsChangeListener cropBoundsChangeListener = getCropImageView().getCropBoundsChangeListener();
        getOverlayView().setOverlayViewChangeListener(null);
        getCropImageView().setCropBoundsChangeListener(null);
        getCropImageView().setImageMatrix(cropState.imageMatrix);
        getOverlayView().getCropViewRect().set(cropState.cropViewRect);
        getOverlayView().updateGridPoints();
        getCropImageView().getCropRect().set(cropState.cropRect);
        if (cropState.guideTextHidden) {
            this.guideTextView.setVisibility(8);
            resetBottomPadding();
        }
        getOverlayView().setOverlayViewChangeListener(overlayViewChangeListener);
        getCropImageView().setCropBoundsChangeListener(cropBoundsChangeListener);
        getOverlayView().invalidate();
        getCropImageView().invalidate();
        if (cropState.guideTextHidden) {
            return;
        }
        updateTextViewPosition();
    }

    public void rotate90Degrees() {
        rotateImage(90.0f);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0138  */
    public void rotateImage(float f) {
        RectF rectF;
        boolean z;
        boolean z2;
        Log.d("UCrop", "rotateImage - 开始旋转，角度: " + f);
        if (this.guideTextPosition == 1 && this.guideTextView.getVisibility() == 0) {
            this.guideTextView.setVisibility(8);
            resetBottomPadding();
        }
        RectF rectF2 = new RectF(this.mViewOverlay.getCropViewRect());
        rectF2.centerX();
        rectF2.centerY();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        Log.d("UCrop", "rotateImage - 当前裁剪框: " + rectF2 + ", 宽=" + fWidth + ", 高=" + fHeight);
        OverlayViewChangeListener overlayViewChangeListener = this.mViewOverlay.getOverlayViewChangeListener();
        CropBoundsChangeListener cropBoundsChangeListener = this.mGestureCropImageView.getCropBoundsChangeListener();
        this.mViewOverlay.setOverlayViewChangeListener(null);
        this.mGestureCropImageView.setCropBoundsChangeListener(null);
        this.mGestureCropImageView.postRotate(f);
        int paddingLeft = this.mViewOverlay.getPaddingLeft();
        int paddingTop = this.mViewOverlay.getPaddingTop();
        int paddingRight = this.mViewOverlay.getPaddingRight();
        int paddingBottom = this.mViewOverlay.getPaddingBottom();
        float width = (getWidth() - paddingLeft) - paddingRight;
        float height = (getHeight() - paddingTop) - paddingBottom;
        Log.d("UCrop", "rotateImage - 内容区域: 宽=" + width + ", 高=" + height);
        float f2 = 1.0f;
        if (Math.abs(f % 180.0f) == 90.0f) {
            Log.d("UCrop", "rotateImage - 交换宽高后: 宽=" + fHeight + ", 高=" + fWidth);
            if (fHeight > width) {
                f2 = width / fHeight;
                Log.d("UCrop", "rotateImage - 宽度超出内容区域，需要缩放: " + f2);
                z2 = true;
            } else {
                z2 = false;
            }
            if (fWidth > height) {
                float f3 = height / fWidth;
                if (f3 < f2) {
                    Log.d("UCrop", "rotateImage - 高度超出内容区域，调整缩放比例: " + f3);
                    f2 = f3;
                    z = true;
                } else {
                    z = z2;
                }
            } else {
                z = z2;
            }
            if (z) {
                fHeight *= f2;
                fWidth *= f2;
                Log.d("UCrop", "rotateImage - 缩放后尺寸: 宽=" + fHeight + ", 高=" + fWidth);
            }
            float f4 = paddingLeft + (width / 2.0f);
            float f5 = paddingTop + (height / 2.0f);
            float f6 = fHeight / 2.0f;
            float f7 = fWidth / 2.0f;
            rectF = new RectF(f4 - f6, f5 - f7, f4 + f6, f5 + f7);
        } else {
            rectF = new RectF(rectF2);
            z = false;
        }
        float f8 = rectF.left;
        float f9 = paddingLeft;
        if (f8 < f9) {
            float f10 = f9 - f8;
            rectF.left = f8 + f10;
            rectF.right += f10;
        }
        float f11 = rectF.top;
        float f12 = paddingTop;
        if (f11 < f12) {
            float f13 = f12 - f11;
            rectF.top = f11 + f13;
            rectF.bottom += f13;
        }
        if (rectF.right > getWidth() - paddingRight) {
            float width2 = rectF.right - (getWidth() - paddingRight);
            rectF.left -= width2;
            rectF.right -= width2;
        }
        if (rectF.bottom > getHeight() - paddingBottom) {
            float height2 = rectF.bottom - (getHeight() - paddingBottom);
            rectF.top -= height2;
            rectF.bottom -= height2;
        }
        Log.d("UCrop", "rotateImage - 调整后的裁剪框: " + rectF + ", 宽=" + rectF.width() + ", 高=" + rectF.height());
        this.mViewOverlay.getCropViewRect().set(rectF);
        this.mViewOverlay.updateGridPoints();
        this.mGestureCropImageView.setCropRect(rectF, false);
        if (z) {
            float currentScale = this.mGestureCropImageView.getCurrentScale();
            Log.d("UCrop", "rotateImage - 当前图片缩放: " + currentScale + ", 新缩放: " + (currentScale * f2));
            Matrix imageMatrix = this.mGestureCropImageView.getImageMatrix();
            imageMatrix.postScale(f2, f2);
            this.mGestureCropImageView.setImageMatrix(imageMatrix);
            Log.d("UCrop", "rotateImage - 图片已缩放，比例: " + f2);
        }
        post(new Runnable() { // from class: com.yalantis.ucrop.view.UCropView.4
            @Override // java.lang.Runnable
            public void run() {
                UCropView.this.mGestureCropImageView.adjustImageToFitCropRect(true);
                UCropView.this.mViewOverlay.invalidate();
                UCropView.this.mGestureCropImageView.invalidate();
                Log.d("UCrop", "rotateImage - 图片适应调整完成");
            }
        });
        this.mViewOverlay.setOverlayViewChangeListener(overlayViewChangeListener);
        this.mGestureCropImageView.setCropBoundsChangeListener(cropBoundsChangeListener);
        this.mViewOverlay.invalidate();
        this.mGestureCropImageView.invalidate();
        updateTextViewPosition();
        Log.d("UCrop", "rotateImage - 旋转完成");
    }

    public void rotateNegative90Degrees() {
        rotateImage(-90.0f);
    }

    public CropState saveCropState() {
        if (this.mGestureCropImageView.mBitmapLaidOut) {
            return new CropState(this.mGestureCropImageView.getImageMatrix(), this.mViewOverlay.getCropViewRect(), this.mGestureCropImageView.getCropRect(), this.guideTextView.getVisibility() != 0);
        }
        return null;
    }

    public void setCornerRadius(float f) {
        this.mGestureCropImageView.setImageCornerRadius(f * getResources().getDisplayMetrics().density);
        invalidate();
    }

    public void setExactCropRect(RectF rectF) {
        Matrix imageMatrix = getCropImageView().getImageMatrix();
        RectF rectF2 = new RectF(rectF);
        imageMatrix.mapRect(rectF2);
        Log.d("UCrop", "setExactCropRect - 原始裁剪框: " + rectF2);
        OverlayViewChangeListener overlayViewChangeListener = getOverlayView().getOverlayViewChangeListener();
        CropBoundsChangeListener cropBoundsChangeListener = getCropImageView().getCropBoundsChangeListener();
        getOverlayView().setOverlayViewChangeListener(null);
        getCropImageView().setCropBoundsChangeListener(null);
        getOverlayView().setFreestyleCropMode(1);
        float paddingLeft = getOverlayView().getPaddingLeft();
        float paddingTop = getOverlayView().getPaddingTop();
        RectF rectF3 = new RectF(rectF2.left + paddingLeft, rectF2.top + paddingTop, rectF2.right + paddingLeft, rectF2.bottom + paddingTop);
        getOverlayView().getCropViewRect().set(rectF3);
        getOverlayView().updateGridPoints();
        getCropImageView().setCropRect(rectF3, false);
        getCropImageView().adjustImageToFitCropRect(true);
        getOverlayView().setOverlayViewChangeListener(overlayViewChangeListener);
        getCropImageView().setCropBoundsChangeListener(cropBoundsChangeListener);
        getOverlayView().invalidate();
        getCropImageView().invalidate();
        updateTextViewPosition();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setGuideText(String str, String str2, int i, boolean z) {
        this.guideTextView.setText(str);
        this.selectText = str2;
        this.guideTextPosition = i;
        this.hideGuideTextOnCropMove = z;
        if (i == 1) {
            this.guideTextView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = this.defaultPadding + this.guideTextView.getMeasuredHeight() + ((int) this.margin9);
            AppCompatImageView appCompatImageView = this.mGestureCropImageView;
            appCompatImageView.setPadding(appCompatImageView.getPaddingLeft(), this.mGestureCropImageView.getPaddingTop(), this.mGestureCropImageView.getPaddingRight(), measuredHeight);
            OverlayView overlayView = this.mViewOverlay;
            overlayView.setPadding(overlayView.getPaddingLeft(), this.mViewOverlay.getPaddingTop(), this.mViewOverlay.getPaddingRight(), measuredHeight);
        }
        updateTextViewPosition();
    }

    public void setGuideTextVisible(Boolean bool) {
        if (!bool.booleanValue()) {
            this.guideTextView.setVisibility(8);
        } else {
            this.guideTextView.setVisibility(0);
            updateTextViewPosition();
        }
    }

    public void setOnCropChangeListener(OnCropChangeListener onCropChangeListener) {
        this.onCropChangeListener = onCropChangeListener;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void updateTextViewPosition() {
        RectF cropViewRect = this.mViewOverlay.getCropViewRect();
        if (this.guideTextView.getWidth() == 0) {
            this.guideTextView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        float measuredWidth = this.guideTextView.getMeasuredWidth() > 0 ? this.guideTextView.getMeasuredWidth() : this.guideTextView.getWidth();
        float measuredHeight = this.guideTextView.getMeasuredHeight() > 0 ? this.guideTextView.getMeasuredHeight() : this.guideTextView.getHeight();
        float width = getWidth();
        getHeight();
        float fCenterX = cropViewRect.centerX() - (measuredWidth / 2.0f);
        float f = this.margin9;
        if (fCenterX < f) {
            fCenterX = f;
        }
        if (fCenterX + measuredWidth > width - f) {
            fCenterX = (width - measuredWidth) - f;
        }
        if (this.guideTextPosition == 0) {
            float f2 = (cropViewRect.top - measuredHeight) - f;
            if (f2 >= f) {
                f = f2;
            }
        } else {
            f += cropViewRect.bottom;
        }
        Log.d("UCrop", "文本位置: x=" + fCenterX + ", y=" + f + ", 裁剪框: " + cropViewRect.toShortString());
        this.guideTextView.setX(fCenterX);
        this.guideTextView.setY(f);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.margin9 = TypedValue.applyDimension(1, 9.0f, getResources().getDisplayMetrics());
        this.selectText = "";
        this.guideTextPosition = 0;
        this.hideGuideTextOnCropMove = false;
        LayoutInflater.from(context).inflate(R.layout.ucrop_view, (ViewGroup) this, true);
        this.mGestureCropImageView = (GestureCropImageView) findViewById(R.id.image_view_crop);
        OverlayView overlayView = (OverlayView) findViewById(R.id.view_overlay);
        this.mViewOverlay = overlayView;
        this.defaultPadding = overlayView.getPaddingBottom();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_UCropView);
        overlayView.processStyledAttributes(typedArrayObtainStyledAttributes);
        this.mGestureCropImageView.processStyledAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        setupCornerRadius();
        setListenersToViews();
        addPromptText();
    }

    public void setGuideText(String str, String str2, boolean z) {
        setGuideText(str, str2, !z ? 1 : 0, false);
    }
}
