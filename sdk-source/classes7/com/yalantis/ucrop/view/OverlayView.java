package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;
import com.yalantis.ucrop.util.RectUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.KotlinVersion;
import kotlin.ULong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class OverlayView extends View {
    public static final boolean DEFAULT_CIRCLE_DIMMED_LAYER = false;
    public static final int DEFAULT_CROP_GRID_COLUMN_COUNT = 2;
    public static final int DEFAULT_CROP_GRID_ROW_COUNT = 2;
    public static final int DEFAULT_FREESTYLE_CROP_MODE = 0;
    public static final boolean DEFAULT_SHOW_CROP_FRAME = true;
    public static final boolean DEFAULT_SHOW_CROP_GRID = true;
    public static final int FREESTYLE_CROP_MODE_DISABLE = 0;
    public static final int FREESTYLE_CROP_MODE_ENABLE = 1;
    public static final int FREESTYLE_CROP_MODE_ENABLE_WITH_PASS_THROUGH = 2;
    private boolean centerDragEnabled;
    private Float centerLineWidth;
    private Float cornerLineLength;
    float cornerRadius;
    private OverlayViewChangeListener mCallback;
    private boolean mCircleDimmedLayer;
    private Path mCircularPath;
    private Paint mCropFrameCornersPaint;
    private Paint mCropFramePaint;
    protected float[] mCropGridCenter;
    private int mCropGridColumnCount;
    protected float[] mCropGridCorners;
    private Paint mCropGridPaint;
    private int mCropGridRowCount;
    private int mCropRectCornerTouchAreaLineLength;
    private int mCropRectMinSize;
    private CropRectMoveListener mCropRectMoveListener;
    private final RectF mCropViewRect;
    private int mCurrentTouchCornerIndex;
    private int mDimmedColor;
    private Paint mDimmedStrokePaint;
    private int mFreestyleCropMode;
    private float[] mGridPoints;
    private float mPreviousTouchX;
    private float mPreviousTouchY;
    private boolean mShouldSetupCropBounds;
    private boolean mShowCropFrame;
    private boolean mShowCropGrid;
    private float mTargetAspectRatio;
    private final RectF mTempRect;
    protected int mThisHeight;
    protected int mThisWidth;
    private int mTouchPointThreshold;

    public interface CropRectMoveListener {
        void onCropRectMoving(RectF rectF);

        void onCropRectMovingEnd();

        void onCropRectMovingStart();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FreestyleMode {
    }

    public OverlayView(Context context) {
        this(context, null);
    }

    private int getCurrentTouchIndex(float f, float f2) {
        if (this.mCropGridCorners == null) {
            updateGridPoints();
        }
        StringBuilder sb = new StringBuilder();
        if (this.mCropGridCorners != null) {
            sb.append("角点坐标: ");
            for (int i = 0; i < 8; i += 2) {
                sb.append("[");
                sb.append(i / 2);
                sb.append("]: (");
                sb.append(this.mCropGridCorners[i]);
                sb.append(",");
                sb.append(this.mCropGridCorners[i + 1]);
                sb.append(") ");
            }
        }
        Log.d("UCrop", "getCurrentTouchIndex - " + sb.toString());
        float fMax = (float) Math.max(this.mTouchPointThreshold, 50);
        float fMax2 = (float) Math.max(this.mTouchPointThreshold, 40);
        Log.d("UCrop", "getCurrentTouchIndex - 触摸位置: " + f + ", " + f2 + " 角点触摸区域大小: " + fMax);
        boolean zContains = this.mCropViewRect.contains(f, f2);
        float[] fArr = this.mCropGridCorners;
        if (fArr != null) {
            if (Math.abs(f - fArr[0]) < fMax && Math.abs(f2 - this.mCropGridCorners[1]) < fMax) {
                Log.d("UCrop", "触摸检测 - 左上角");
                return 0;
            }
            if (Math.abs(f - this.mCropGridCorners[2]) < fMax && Math.abs(f2 - this.mCropGridCorners[3]) < fMax) {
                Log.d("UCrop", "触摸检测 - 右上角");
                return 1;
            }
            if (Math.abs(f - this.mCropGridCorners[4]) < fMax && Math.abs(f2 - this.mCropGridCorners[5]) < fMax) {
                Log.d("UCrop", "触摸检测 - 右下角");
                return 2;
            }
            if (Math.abs(f - this.mCropGridCorners[6]) < fMax && Math.abs(f2 - this.mCropGridCorners[7]) < fMax) {
                Log.d("UCrop", "触摸检测 - 左下角");
                return 3;
            }
        }
        if (Math.abs(f2 - this.mCropViewRect.top) < fMax2) {
            RectF rectF = this.mCropViewRect;
            if (f > rectF.left + fMax && f < rectF.right - fMax) {
                Log.d("UCrop", "触摸检测 - 上边");
                return 5;
            }
        }
        if (Math.abs(f - this.mCropViewRect.right) < fMax2) {
            RectF rectF2 = this.mCropViewRect;
            if (f2 > rectF2.top + fMax && f2 < rectF2.bottom - fMax) {
                Log.d("UCrop", "触摸检测 - 右边");
                return 6;
            }
        }
        if (Math.abs(f2 - this.mCropViewRect.bottom) < fMax2) {
            RectF rectF3 = this.mCropViewRect;
            if (f > rectF3.left + fMax && f < rectF3.right - fMax) {
                Log.d("UCrop", "触摸检测 - 下边");
                return 7;
            }
        }
        if (Math.abs(f - this.mCropViewRect.left) < fMax2) {
            RectF rectF4 = this.mCropViewRect;
            if (f2 > rectF4.top + fMax && f2 < rectF4.bottom - fMax) {
                Log.d("UCrop", "触摸检测 - 左边");
                return 8;
            }
        }
        if (this.mFreestyleCropMode == 1 && zContains) {
            Log.d("UCrop", "触摸检测 - 内部区域");
            return 4;
        }
        Log.d("UCrop", "触摸检测 - 无效区域");
        return -1;
    }

    private void handleCenterDragBoundary(RectF rectF) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        if (rectF.left < getPaddingLeft()) {
            getPaddingLeft();
            float paddingLeft = getPaddingLeft();
            rectF.left = paddingLeft;
            rectF.right = paddingLeft + fWidth;
        }
        if (rectF.right > getWidth() - getPaddingRight()) {
            getWidth();
            getPaddingRight();
            float width = getWidth() - getPaddingRight();
            rectF.right = width;
            rectF.left = width - fWidth;
        }
        if (rectF.top < getPaddingTop()) {
            getPaddingTop();
            float paddingTop = getPaddingTop();
            rectF.top = paddingTop;
            rectF.bottom = paddingTop + fHeight;
        }
        if (rectF.bottom > getHeight() - getPaddingBottom()) {
            getHeight();
            getPaddingBottom();
            float height = getHeight() - getPaddingBottom();
            rectF.bottom = height;
            rectF.top = height - fHeight;
        }
    }

    private void handleNormalBoundary(RectF rectF) {
        if (rectF.left < getPaddingLeft()) {
            rectF.left = getPaddingLeft();
        }
        if (rectF.top < getPaddingTop()) {
            rectF.top = getPaddingTop();
        }
        if (rectF.right > getWidth() - getPaddingRight()) {
            rectF.right = getWidth() - getPaddingRight();
        }
        if (rectF.bottom > getHeight() - getPaddingBottom()) {
            rectF.bottom = getHeight() - getPaddingBottom();
        }
    }

    private void initCropFrameStyle(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R.color.ucrop_color_default_crop_frame));
        this.mCropFramePaint.setStrokeWidth(dimensionPixelSize);
        this.mCropFramePaint.setColor(color);
        Paint paint = this.mCropFramePaint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.mCropFrameCornersPaint.setStrokeWidth(dimensionPixelSize * 3);
        this.mCropFrameCornersPaint.setColor(color);
        this.mCropFrameCornersPaint.setStyle(style);
        Paint paint2 = this.mCropFramePaint;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.mCropFrameCornersPaint.setStrokeCap(cap);
    }

    private void initCropGridStyle(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R.color.ucrop_color_default_crop_grid));
        this.mCropGridPaint.setStrokeWidth(dimensionPixelSize);
        this.mCropGridPaint.setColor(color);
        this.mCropGridRowCount = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.mCropGridColumnCount = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    private boolean isCenterDragEnabled() {
        return this.centerDragEnabled;
    }

    private void updateCropViewRect(float f, float f2) {
        Log.d("UCrop", "updateCropViewRect - 当前触摸角点索引: " + this.mCurrentTouchCornerIndex + ", 触摸坐标: (" + f + ", " + f2 + ")");
        if (this.mCropGridCorners == null) {
            updateGridPoints();
            Log.d("UCrop", "updateCropViewRect - 初始化角点坐标");
        }
        float fMax = Math.max(getPaddingLeft(), Math.min(f, getWidth() - getPaddingRight()));
        float fMax2 = Math.max(getPaddingTop(), Math.min(f2, getHeight() - getPaddingBottom()));
        RectF rectF = new RectF(this.mCropViewRect);
        int i = this.mCurrentTouchCornerIndex;
        if (i < 0 || i > 8) {
            Log.d("UCrop", "updateCropViewRect - 触摸索引无效: " + this.mCurrentTouchCornerIndex);
            return;
        }
        switch (i) {
            case 0:
                rectF.left = Math.min(fMax, rectF.right - this.mCropRectMinSize);
                rectF.top = Math.min(fMax2, rectF.bottom - this.mCropRectMinSize);
                Log.d("UCrop", "更新左上角 - 新位置: left=" + rectF.left + ", top=" + rectF.top);
                break;
            case 1:
                rectF.right = Math.max(fMax, rectF.left + this.mCropRectMinSize);
                rectF.top = Math.min(fMax2, rectF.bottom - this.mCropRectMinSize);
                Log.d("UCrop", "更新右上角 - 新位置: right=" + rectF.right + ", top=" + rectF.top);
                break;
            case 2:
                rectF.right = Math.max(fMax, rectF.left + this.mCropRectMinSize);
                rectF.bottom = Math.max(fMax2, rectF.top + this.mCropRectMinSize);
                Log.d("UCrop", "更新右下角 - 新位置: right=" + rectF.right + ", bottom=" + rectF.bottom);
                break;
            case 3:
                rectF.left = Math.min(fMax, rectF.right - this.mCropRectMinSize);
                rectF.bottom = Math.max(fMax2, rectF.top + this.mCropRectMinSize);
                Log.d("UCrop", "更新左下角 - 新位置: left=" + rectF.left + ", bottom=" + rectF.bottom);
                break;
            case 4:
                if (!isCenterDragEnabled()) {
                    Log.d("UCrop", "中心区域触摸 - 已禁用移动整个裁剪框");
                    return;
                }
                float f3 = fMax - this.mPreviousTouchX;
                float f4 = fMax2 - this.mPreviousTouchY;
                rectF.left += f3;
                rectF.right += f3;
                rectF.top += f4;
                rectF.bottom += f4;
                Log.d("UCrop", "移动整个裁剪框 - deltaX=" + f3 + ", deltaY=" + f4);
                break;
                break;
            case 5:
                rectF.top = Math.min(fMax2, rectF.bottom - this.mCropRectMinSize);
                Log.d("UCrop", "更新上边 - 新位置: top=" + rectF.top);
                break;
            case 6:
                rectF.right = Math.max(fMax, rectF.left + this.mCropRectMinSize);
                Log.d("UCrop", "更新右边 - 新位置: right=" + rectF.right);
                break;
            case 7:
                rectF.bottom = Math.max(fMax2, rectF.top + this.mCropRectMinSize);
                Log.d("UCrop", "更新下边 - 新位置: bottom=" + rectF.bottom);
                break;
            case 8:
                rectF.left = Math.min(fMax, rectF.right - this.mCropRectMinSize);
                Log.d("UCrop", "更新左边 - 新位置: left=" + rectF.left);
                break;
        }
        if (this.mCurrentTouchCornerIndex == 4 && isCenterDragEnabled()) {
            handleCenterDragBoundary(rectF);
        } else {
            handleNormalBoundary(rectF);
        }
        float fWidth = rectF.width();
        int i2 = this.mCropRectMinSize;
        if (fWidth < i2) {
            int i3 = this.mCurrentTouchCornerIndex;
            if (i3 == 8 || i3 == 0 || i3 == 3) {
                rectF.left = rectF.right - i2;
            } else {
                rectF.right = rectF.left + i2;
            }
        }
        float fHeight = rectF.height();
        int i4 = this.mCropRectMinSize;
        if (fHeight < i4) {
            int i5 = this.mCurrentTouchCornerIndex;
            if (i5 == 5 || i5 == 0 || i5 == 1) {
                rectF.top = rectF.bottom - i4;
            } else {
                rectF.bottom = rectF.top + i4;
            }
        }
        Log.d("UCrop", "updateCropViewRect - 新裁剪框: " + rectF + ", 宽=" + rectF.width() + ", 高=" + rectF.height());
        this.mCropViewRect.set(rectF);
        updateGridPoints();
        postInvalidate();
        CropRectMoveListener cropRectMoveListener = this.mCropRectMoveListener;
        if (cropRectMoveListener != null) {
            cropRectMoveListener.onCropRectMoving(this.mCropViewRect);
        }
    }

    public void drawCropGrid(@NonNull Canvas canvas) {
        if (this.mShowCropGrid) {
            if (this.mGridPoints == null && !this.mCropViewRect.isEmpty()) {
                this.mGridPoints = new float[(this.mCropGridRowCount * 4) + (this.mCropGridColumnCount * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.mCropGridRowCount; i2++) {
                    float[] fArr = this.mGridPoints;
                    RectF rectF = this.mCropViewRect;
                    fArr[i] = rectF.left;
                    float f = i2 + 1.0f;
                    float fHeight = rectF.height() * (f / (this.mCropGridRowCount + 1));
                    RectF rectF2 = this.mCropViewRect;
                    fArr[i + 1] = fHeight + rectF2.top;
                    float[] fArr2 = this.mGridPoints;
                    int i3 = i + 3;
                    fArr2[i + 2] = rectF2.right;
                    i += 4;
                    fArr2[i3] = (rectF2.height() * (f / (this.mCropGridRowCount + 1))) + this.mCropViewRect.top;
                }
                for (int i4 = 0; i4 < this.mCropGridColumnCount; i4++) {
                    float[] fArr3 = this.mGridPoints;
                    float f2 = i4 + 1.0f;
                    float fWidth = this.mCropViewRect.width() * (f2 / (this.mCropGridColumnCount + 1));
                    RectF rectF3 = this.mCropViewRect;
                    fArr3[i] = fWidth + rectF3.left;
                    float[] fArr4 = this.mGridPoints;
                    fArr4[i + 1] = rectF3.top;
                    int i5 = i + 3;
                    float fWidth2 = rectF3.width() * (f2 / (this.mCropGridColumnCount + 1));
                    RectF rectF4 = this.mCropViewRect;
                    fArr4[i + 2] = fWidth2 + rectF4.left;
                    i += 4;
                    this.mGridPoints[i5] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.mGridPoints;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.mCropGridPaint);
            }
        }
        if (this.mShowCropFrame) {
            RectF rectF5 = this.mCropViewRect;
            float f3 = this.cornerRadius;
            canvas.drawRoundRect(rectF5, f3, f3, this.mCropFramePaint);
        }
        if (this.mFreestyleCropMode != 0) {
            float fFloatValue = this.centerLineWidth.floatValue();
            TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
            float fCenterX = this.mCropViewRect.centerX();
            float fCenterY = this.mCropViewRect.centerY();
            RectF rectF6 = this.mCropViewRect;
            float f4 = rectF6.left;
            float f5 = rectF6.top;
            float f6 = rectF6.right;
            float f7 = rectF6.bottom;
            float f8 = fFloatValue / 2.0f;
            float f9 = fCenterX - f8;
            float f10 = fCenterX + f8;
            canvas.drawLine(f9, f5, f10, f5, this.mCropFrameCornersPaint);
            float f11 = fCenterY - f8;
            float f12 = fCenterY + f8;
            canvas.drawLine(f6, f11, f6, f12, this.mCropFrameCornersPaint);
            canvas.drawLine(f9, f7, f10, f7, this.mCropFrameCornersPaint);
            canvas.drawLine(f4, f11, f4, f12, this.mCropFrameCornersPaint);
            Path path = new Path();
            path.moveTo(this.cornerRadius + f4, f5);
            path.lineTo(this.cornerLineLength.floatValue() + f4, f5);
            path.moveTo(f4, this.cornerRadius + f5);
            path.lineTo(f4, this.cornerLineLength.floatValue() + f5);
            float f13 = this.cornerRadius;
            path.addArc(new RectF(f4, f5, (f13 * 2.0f) + f4, (f13 * 2.0f) + f5), 180.0f, 90.0f);
            path.moveTo(f6 - this.cornerRadius, f5);
            path.lineTo(f6 - this.cornerLineLength.floatValue(), f5);
            path.moveTo(f6, this.cornerRadius + f5);
            path.lineTo(f6, this.cornerLineLength.floatValue() + f5);
            float f14 = this.cornerRadius;
            path.addArc(new RectF(f6 - (f14 * 2.0f), f5, f6, (f14 * 2.0f) + f5), 270.0f, 90.0f);
            path.moveTo(f6 - this.cornerRadius, f7);
            path.lineTo(f6 - this.cornerLineLength.floatValue(), f7);
            path.moveTo(f6, f7 - this.cornerRadius);
            path.lineTo(f6, f7 - this.cornerLineLength.floatValue());
            float f15 = this.cornerRadius;
            path.addArc(new RectF(f6 - (f15 * 2.0f), f7 - (f15 * 2.0f), f6, f7), 0.0f, 90.0f);
            path.moveTo(this.cornerRadius + f4, f7);
            path.lineTo(this.cornerLineLength.floatValue() + f4, f7);
            path.moveTo(f4, f7 - this.cornerRadius);
            path.lineTo(f4, f7 - this.cornerLineLength.floatValue());
            float f16 = this.cornerRadius;
            path.addArc(new RectF(f4, f7 - (f16 * 2.0f), (f16 * 2.0f) + f4, f7), 90.0f, 90.0f);
            canvas.drawPath(path, this.mCropFrameCornersPaint);
        }
    }

    public void drawDimmedLayer(@NonNull Canvas canvas) {
        Path path = new Path();
        RectF rectF = this.mCropViewRect;
        float f = this.cornerRadius;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path, Region.Op.DIFFERENCE);
        canvas.drawColor(this.mDimmedColor);
        canvas.restore();
        if (this.mCircleDimmedLayer) {
            canvas.drawCircle(this.mCropViewRect.centerX(), this.mCropViewRect.centerY(), Math.min(this.mCropViewRect.width(), this.mCropViewRect.height()) / 2.0f, this.mDimmedStrokePaint);
        }
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.mCropViewRect;
    }

    public int getFreestyleCropMode() {
        return this.mFreestyleCropMode;
    }

    public OverlayViewChangeListener getOverlayViewChangeListener() {
        return this.mCallback;
    }

    @Deprecated
    public boolean isFreestyleCropEnabled() {
        return this.mFreestyleCropMode == 1;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawDimmedLayer(canvas);
        drawCropGrid(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = (getWidth() - getPaddingRight()) - paddingLeft;
        int height = (getHeight() - getPaddingBottom()) - paddingTop;
        if (!z && width == this.mThisWidth && height == this.mThisHeight) {
            return;
        }
        this.mThisWidth = width;
        this.mThisHeight = height;
        if (this.mShouldSetupCropBounds) {
            this.mShouldSetupCropBounds = false;
            setTargetAspectRatio(this.mTargetAspectRatio);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            this.mCurrentTouchCornerIndex = -1;
            this.mPreviousTouchX = -1.0f;
            this.mPreviousTouchY = -1.0f;
            CropRectMoveListener cropRectMoveListener = this.mCropRectMoveListener;
            if (cropRectMoveListener != null) {
                cropRectMoveListener.onCropRectMovingEnd();
            }
            return false;
        }
        if (!this.mCropViewRect.isEmpty() && this.mFreestyleCropMode != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE) == 0) {
                if (this.mCropGridCorners == null) {
                    updateGridPoints();
                    Log.d("UCrop", "onTouchEvent ACTION_DOWN - 初始化角点坐标");
                }
                Log.d("UCrop", "onTouchEvent ACTION_DOWN - 触摸位置: (" + x + ", " + y + ")");
                StringBuilder sb = new StringBuilder();
                sb.append("onTouchEvent ACTION_DOWN - 当前裁剪框: ");
                sb.append(this.mCropViewRect);
                Log.d("UCrop", sb.toString());
                StringBuilder sb2 = new StringBuilder("角点坐标: ");
                for (int i = 0; i < 8; i += 2) {
                    sb2.append("[");
                    sb2.append(i / 2);
                    sb2.append("]: (");
                    sb2.append(this.mCropGridCorners[i]);
                    sb2.append(",");
                    sb2.append(this.mCropGridCorners[i + 1]);
                    sb2.append(") ");
                }
                Log.d("UCrop", "onTouchEvent ACTION_DOWN - " + sb2.toString());
                this.mCurrentTouchCornerIndex = getCurrentTouchIndex(x, y);
                Log.d("UCrop", "onTouchEvent ACTION_DOWN - 检测到的角点索引: " + this.mCurrentTouchCornerIndex);
                if (this.mCurrentTouchCornerIndex == 4 && !isCenterDragEnabled()) {
                    return false;
                }
                boolean z = this.mCurrentTouchCornerIndex != -1;
                if (!z) {
                    this.mPreviousTouchX = -1.0f;
                    this.mPreviousTouchY = -1.0f;
                } else if (this.mPreviousTouchX < 0.0f) {
                    this.mPreviousTouchX = x;
                    this.mPreviousTouchY = y;
                    CropRectMoveListener cropRectMoveListener2 = this.mCropRectMoveListener;
                    if (cropRectMoveListener2 != null) {
                        cropRectMoveListener2.onCropRectMovingStart();
                    }
                }
                return z;
            }
            if ((motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE) == 2 && motionEvent.getPointerCount() == 1 && this.mCurrentTouchCornerIndex != -1) {
                float fMin = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                updateCropViewRect(fMin, fMin2);
                this.mPreviousTouchX = fMin;
                this.mPreviousTouchY = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE) == 1) {
                this.mPreviousTouchX = -1.0f;
                this.mPreviousTouchY = -1.0f;
                this.mCurrentTouchCornerIndex = -1;
                OverlayViewChangeListener overlayViewChangeListener = this.mCallback;
                if (overlayViewChangeListener != null) {
                    overlayViewChangeListener.onCropRectUpdated(this.mCropViewRect);
                }
                CropRectMoveListener cropRectMoveListener3 = this.mCropRectMoveListener;
                if (cropRectMoveListener3 != null) {
                    cropRectMoveListener3.onCropRectMovingEnd();
                }
            }
        }
        return false;
    }

    public void processStyledAttributes(@NonNull TypedArray typedArray) {
        this.mCircleDimmedLayer = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R.color.ucrop_color_default_dimmed));
        this.mDimmedColor = color;
        this.mDimmedStrokePaint.setColor(color);
        this.mDimmedStrokePaint.setStyle(Paint.Style.STROKE);
        this.mDimmedStrokePaint.setStrokeWidth(1.0f);
        initCropFrameStyle(typedArray);
        this.mShowCropFrame = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        initCropGridStyle(typedArray);
        this.mShowCropGrid = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public void setCenterDragEnabled(boolean z) {
        this.centerDragEnabled = z;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.mCircleDimmedLayer = z;
    }

    public void setCropFrameColor(@ColorInt int i) {
        this.mCropFramePaint.setColor(i);
    }

    public void setCropFrameStrokeWidth(@IntRange(from = ULong.MIN_VALUE) int i) {
        this.mCropFramePaint.setStrokeWidth(i);
    }

    public void setCropGridColor(@ColorInt int i) {
        this.mCropGridPaint.setColor(i);
    }

    public void setCropGridColumnCount(@IntRange(from = ULong.MIN_VALUE) int i) {
        this.mCropGridColumnCount = i;
        this.mGridPoints = null;
    }

    public void setCropGridRowCount(@IntRange(from = ULong.MIN_VALUE) int i) {
        this.mCropGridRowCount = i;
        this.mGridPoints = null;
    }

    public void setCropGridStrokeWidth(@IntRange(from = ULong.MIN_VALUE) int i) {
        this.mCropGridPaint.setStrokeWidth(i);
    }

    public void setCropRectMoveListener(CropRectMoveListener cropRectMoveListener) {
        this.mCropRectMoveListener = cropRectMoveListener;
    }

    public void setDimmedColor(@ColorInt int i) {
        this.mDimmedColor = i;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.mFreestyleCropMode = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.mFreestyleCropMode = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(OverlayViewChangeListener overlayViewChangeListener) {
        this.mCallback = overlayViewChangeListener;
    }

    public void setShowCropFrame(boolean z) {
        this.mShowCropFrame = z;
    }

    public void setShowCropGrid(boolean z) {
        this.mShowCropGrid = z;
    }

    public void setTargetAspectRatio(float f) {
        this.mTargetAspectRatio = f;
        if (this.mThisWidth <= 0) {
            this.mShouldSetupCropBounds = true;
        } else {
            setupCropBounds();
            postInvalidate();
        }
    }

    public void setupCropBounds() {
        int i = this.mThisWidth;
        float f = this.mTargetAspectRatio;
        int i2 = (int) (i / f);
        int i3 = this.mThisHeight;
        if (i2 > i3) {
            int i4 = (int) (i3 * f);
            int i5 = (i - i4) / 2;
            this.mCropViewRect.set(getPaddingLeft() + i5, getPaddingTop(), getPaddingLeft() + i4 + i5, getPaddingTop() + this.mThisHeight);
        } else {
            int i6 = (i3 - i2) / 2;
            this.mCropViewRect.set(getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + this.mThisWidth, getPaddingTop() + i2 + i6);
        }
        OverlayViewChangeListener overlayViewChangeListener = this.mCallback;
        if (overlayViewChangeListener != null) {
            overlayViewChangeListener.onCropRectUpdated(this.mCropViewRect);
        }
        updateGridPoints();
    }

    public void updateGridPoints() {
        this.mCropGridCorners = RectUtils.getCornersFromRect(this.mCropViewRect);
        this.mCropGridCenter = RectUtils.getCenterFromRect(this.mCropViewRect);
        this.mGridPoints = null;
        this.mCircularPath.reset();
        this.mCircularPath.addCircle(this.mCropViewRect.centerX(), this.mCropViewRect.centerY(), Math.min(this.mCropViewRect.width(), this.mCropViewRect.height()) / 2.0f, Path.Direction.CW);
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCropViewRect = new RectF();
        this.mTempRect = new RectF();
        this.mGridPoints = null;
        this.mCircularPath = new Path();
        this.mDimmedStrokePaint = new Paint(1);
        this.mCropGridPaint = new Paint(1);
        this.mCropFramePaint = new Paint(1);
        this.mCropFrameCornersPaint = new Paint(1);
        this.mFreestyleCropMode = 0;
        this.mPreviousTouchX = -1.0f;
        this.mPreviousTouchY = -1.0f;
        this.mCurrentTouchCornerIndex = -1;
        Float fValueOf = Float.valueOf(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        this.centerLineWidth = fValueOf;
        this.cornerLineLength = fValueOf;
        this.cornerRadius = TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        this.centerDragEnabled = false;
        this.mTouchPointThreshold = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.mCropRectMinSize = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_min_size);
        this.mCropRectCornerTouchAreaLineLength = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        init();
    }

    public void init() {
    }
}
