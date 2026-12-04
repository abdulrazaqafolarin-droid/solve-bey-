package com.mathsolvenow.panda.ui.calculator.keyboard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.blankj.utilcode.util.SizeUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.calculator.keyboard.MyButton;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MyButton.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00101\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00105\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010<\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010,\u001a\u0004\b:\u0010.\"\u0004\b;\u00100R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/keyboard/MyButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "setChild", "(Landroid/view/View;)V", "", MimeTypes.BASE_TYPE_TEXT, "setChildText", "(Ljava/lang/String;)V", "resId", "size", "setChildImage", "(II)V", "Lkotlin/Function0;", "a", "Lkotlin/jvm/functions/Function0;", "getOnPressed", "()Lkotlin/jvm/functions/Function0;", "setOnPressed", "(Lkotlin/jvm/functions/Function0;)V", "onPressed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOnLongPress", "setOnLongPress", "onLongPress", "", "c", "F", "getFontSize", "()F", "setFontSize", "(F)V", TtmlNode.ATTR_TTS_FONT_SIZE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getFontColor", "()I", "setFontColor", "(I)V", "fontColor", "e", "getPressedBackgroundColor", "setPressedBackgroundColor", "pressedBackgroundColor", "f", "Landroid/view/View;", "childView", "g", "getOriginalBackground", "setOriginalBackground", "originalBackground", "", "h", "Z", "getSetBold", "()Z", "setSetBold", "(Z)V", "setBold", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ClickableViewAccessibility"})
public final class MyButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onPressed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onLongPress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float fontSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int fontColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int pressedBackgroundColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public View childView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int originalBackground;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean setBold;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MyButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void d(MyButton myButton, View view) {
        Function0<Unit> function0 = myButton.onPressed;
        if (function0 != null) {
            function0.invoke();
        }
        myButton.performHapticFeedback(3);
    }

    public static final boolean e(MyButton myButton, View view) {
        Function0<Unit> function0 = myButton.onLongPress;
        if (function0 != null) {
            function0.invoke();
        }
        myButton.performHapticFeedback(3);
        return true;
    }

    public static final boolean f(MyButton myButton, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            myButton.setBackgroundColor(myButton.pressedBackgroundColor);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        myButton.setBackgroundColor(myButton.originalBackground);
        return false;
    }

    public final int getFontColor() {
        return this.fontColor;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    @Nullable
    public final Function0<Unit> getOnLongPress() {
        return this.onLongPress;
    }

    @Nullable
    public final Function0<Unit> getOnPressed() {
        return this.onPressed;
    }

    public final int getOriginalBackground() {
        return this.originalBackground;
    }

    public final int getPressedBackgroundColor() {
        return this.pressedBackgroundColor;
    }

    public final boolean getSetBold() {
        return this.setBold;
    }

    public final void setChild(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        removeAllViews();
        this.childView = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(view, layoutParams);
    }

    public final void setChildImage(int resId, int size) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        appCompatImageView.setImageResource(resId);
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        appCompatImageView.setImageTintList(ContextCompat.getColorStateList(appCompatImageView.getContext(), 2131099844));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size, size);
        layoutParams.gravity = 17;
        removeAllViews();
        this.childView = appCompatImageView;
        addView((View) appCompatImageView, (ViewGroup.LayoutParams) layoutParams);
        setBackgroundColor(this.originalBackground);
    }

    public final void setChildText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextSize(this.fontSize);
        textView.setTextColor(this.fontColor);
        textView.setTypeface(ResourcesCompat.getFont(textView.getContext(), this.setBold ? R.font.inter_bold : R.font.inter_regular));
        textView.setGravity(17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        removeAllViews();
        this.childView = textView;
        addView(textView, layoutParams);
        setBackgroundColor(this.originalBackground);
    }

    public final void setFontColor(int i) {
        this.fontColor = i;
    }

    public final void setFontSize(float f) {
        this.fontSize = f;
    }

    public final void setOnLongPress(@Nullable Function0<Unit> function0) {
        this.onLongPress = function0;
    }

    public final void setOnPressed(@Nullable Function0<Unit> function0) {
        this.onPressed = function0;
    }

    public final void setOriginalBackground(int i) {
        this.originalBackground = i;
    }

    public final void setPressedBackgroundColor(int i) {
        this.pressedBackgroundColor = i;
    }

    public final void setSetBold(boolean z) {
        this.setBold = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MyButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MyButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MyButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fontSize = 22.0f;
        this.fontColor = ContextCompat.getColor(context, 2131099844);
        this.pressedBackgroundColor = ContextCompat.getColor(context, R.color.keyboard_normal_pressed_bg);
        this.originalBackground = ContextCompat.getColor(context, 2131099817);
        setClickable(true);
        setFocusable(true);
        setBackgroundColor(this.originalBackground);
        setMinimumHeight(SizeUtils.dp2px(60.0f));
        setOnClickListener(new View.OnClickListener() { // from class: e1.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyButton.d(this.a, view);
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() { // from class: e1.p0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return MyButton.e(this.a, view);
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: e1.q0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MyButton.f(this.a, view, motionEvent);
            }
        });
    }
}
