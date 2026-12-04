package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TitleView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0012J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0016R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/TitleView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", MimeTypes.BASE_TYPE_TEXT, "", "setRightText", "(Ljava/lang/String;)V", "setText", "visibility", "setRightTextVisible", "(I)V", "Landroid/view/View$OnClickListener;", "listener", "setRightClickListener", "(Landroid/view/View$OnClickListener;)V", "resId", "setLeftBackImage", "setBackClickListener", "Landroidx/appcompat/widget/AppCompatImageView;", "a", "Landroidx/appcompat/widget/AppCompatImageView;", "getBackButton", "()Landroidx/appcompat/widget/AppCompatImageView;", "setBackButton", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "backButton", "Landroidx/appcompat/widget/AppCompatTextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/appcompat/widget/AppCompatTextView;", "rightButton", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "titleTextView", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View;", "viewBottomLine", "e", "layoutTitle", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TitleView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AppCompatImageView backButton;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public AppCompatTextView rightButton;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public TextView titleTextView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public View viewBottomLine;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public View layoutTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TitleView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit c(View.OnClickListener onClickListener, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        onClickListener.onClick(view);
        return Unit.INSTANCE;
    }

    public static final Unit d(View.OnClickListener onClickListener, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        onClickListener.onClick(view);
        return Unit.INSTANCE;
    }

    @NotNull
    public final AppCompatImageView getBackButton() {
        return this.backButton;
    }

    public final void setBackButton(@NotNull AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.backButton = appCompatImageView;
    }

    public final void setBackClickListener(@NotNull final View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewExtKt.clickNoRepeat$default(this.backButton, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.t2
            public final Object invoke(Object obj) {
                return TitleView.c(listener, (View) obj);
            }
        }, 1, null);
    }

    public final void setLeftBackImage(@DrawableRes int resId) {
        this.backButton.setImageResource(resId);
    }

    public final void setRightClickListener(@NotNull final View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewExtKt.clickNoRepeat$default(this.rightButton, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.u2
            public final Object invoke(Object obj) {
                return TitleView.d(listener, (View) obj);
            }
        }, 1, null);
    }

    public final void setRightText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        this.rightButton.setText(text);
    }

    public final void setRightTextVisible(int visibility) {
        this.rightButton.setVisibility(visibility);
    }

    public final void setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        this.titleTextView.setText(text);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TitleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TitleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:13:0x0089  */
    /* JADX WARN: Code duplicated, block: B:6:0x0074  */
    @JvmOverloads
    public TitleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.view_title, this);
        this.backButton = findViewById(R.id.back_button);
        this.layoutTitle = findViewById(R.id.layoutTitle);
        this.rightButton = findViewById(R.id.right_button);
        this.titleTextView = (TextView) findViewById(R.id.title_text_view);
        this.viewBottomLine = findViewById(R.id.viewBottomLine);
        int i4 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TitleView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.titleTextView.setText(typedArrayObtainStyledAttributes.getString(0));
        this.titleTextView.setTextSize(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 18));
        int i5 = typedArrayObtainStyledAttributes.getInt(1, 0);
        AppCompatImageView appCompatImageView = this.backButton;
        if (i5 == 0) {
            i2 = 0;
        } else if (i5 == 1) {
            i2 = 4;
        } else if (i5 != 2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        appCompatImageView.setVisibility(i2);
        int i6 = typedArrayObtainStyledAttributes.getInt(7, 0);
        View view = this.viewBottomLine;
        if (i6 == 0) {
            i3 = 0;
        } else if (i6 == 1) {
            i3 = 4;
        } else if (i6 != 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        view.setVisibility(i3);
        int i7 = typedArrayObtainStyledAttributes.getInt(2, 2);
        AppCompatTextView appCompatTextView = this.rightButton;
        if (i7 != 0) {
            if (i7 == 1) {
                i4 = 4;
            } else if (i7 == 2) {
                i4 = 8;
            }
        }
        appCompatTextView.setVisibility(i4);
        this.rightButton.setText(typedArrayObtainStyledAttributes.getString(3));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(4);
        this.layoutTitle.setBackground(drawable == null ? ContextCompat.getDrawable(context, 2131099817) : drawable);
        this.titleTextView.setTextColor(typedArrayObtainStyledAttributes.getColor(5, ContextCompat.getColor(context, 2131099844)));
        typedArrayObtainStyledAttributes.recycle();
    }
}
