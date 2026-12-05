package com.afollestad.materialdialogs.internal.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatButton;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.ThemeKt;
import com.afollestad.materialdialogs.utils.ColorsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogActionButton.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/afollestad/materialdialogs/internal/button/DialogActionButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "baseContext", "appContext", "", "stacked", "", "update$core", "(Landroid/content/Context;Landroid/content/Context;Z)V", "update", "", TtmlNode.ATTR_TTS_COLOR, "updateTextColor", "(I)V", "enabled", "setEnabled", "(Z)V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "I", "enabledColor", "b", "disabledColor", "c", "Ljava/lang/Integer;", "enabledColorOverride", "Companion", "core"}, k = 1, mv = {1, 4, 0})
public final class DialogActionButton extends AppCompatButton {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int enabledColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int disabledColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Integer enabledColorOverride;

    public /* synthetic */ DialogActionButton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEnabled(boolean enabled) {
        int iIntValue;
        super/*android.view.View*/.setEnabled(enabled);
        if (enabled) {
            Integer num = this.enabledColorOverride;
            iIntValue = num != null ? num.intValue() : this.enabledColor;
        } else {
            iIntValue = this.disabledColor;
        }
        setTextColor(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void update$core(@NotNull Context baseContext, @NotNull final Context appContext, boolean stacked) {
        int iResolveColor$default;
        Intrinsics.checkParameterIsNotNull(baseContext, "baseContext");
        Intrinsics.checkParameterIsNotNull(appContext, "appContext");
        MDUtil mDUtil = MDUtil.INSTANCE;
        setSupportAllCaps(mDUtil.resolveInt(appContext, R.attr.md_button_casing, 1) == 1);
        boolean zInferThemeIsLight = ThemeKt.inferThemeIsLight(appContext);
        this.enabledColor = MDUtil.resolveColor$default(mDUtil, appContext, null, Integer.valueOf(R.attr.md_color_button_text), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.button.DialogActionButton$update$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final int d() {
                return MDUtil.resolveColor$default(MDUtil.INSTANCE, appContext, null, Integer.valueOf(R.attr.colorPrimary), null, 10, null);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        }, 2, null);
        this.disabledColor = MDUtil.resolveColor$default(mDUtil, baseContext, Integer.valueOf(zInferThemeIsLight ? R.color.md_disabled_text_light_theme : R.color.md_disabled_text_dark_theme), null, null, 12, null);
        Integer num = this.enabledColorOverride;
        setTextColor(num != null ? num.intValue() : this.enabledColor);
        Drawable drawableResolveDrawable$default = MDUtil.resolveDrawable$default(mDUtil, baseContext, null, Integer.valueOf(R.attr.md_button_selector), null, 10, null);
        if ((drawableResolveDrawable$default instanceof RippleDrawable) && (iResolveColor$default = MDUtil.resolveColor$default(mDUtil, baseContext, null, Integer.valueOf(R.attr.md_ripple_color), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.button.DialogActionButton$update$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final int d() {
                return ColorsKt.adjustAlpha(MDUtil.resolveColor$default(MDUtil.INSTANCE, appContext, null, Integer.valueOf(R.attr.colorPrimary), null, 10, null), 0.12f);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(d());
            }
        }, 2, null)) != 0) {
            ((RippleDrawable) drawableResolveDrawable$default).setColor(ColorStateList.valueOf(iResolveColor$default));
        }
        setBackground(drawableResolveDrawable$default);
        if (stacked) {
            ViewsKt.setGravityEndCompat(this);
        } else {
            setGravity(17);
        }
        setEnabled(isEnabled());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateTextColor(@ColorInt int color) {
        this.enabledColor = color;
        this.enabledColorOverride = Integer.valueOf(color);
        setEnabled(isEnabled());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DialogActionButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setClickable(true);
        setFocusable(true);
    }
}
