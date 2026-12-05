package com.afollestad.materialdialogs.color.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.materialdialogs.color.R;
import com.afollestad.materialdialogs.color.utils.ColorExtKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PreviewFrameView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R2\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0$j\u0002`%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u0006\f"}, d2 = {"Lcom/afollestad/materialdialogs/color/view/PreviewFrameView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFinishInflate", "()V", "", TtmlNode.ATTR_TTS_COLOR, "setColor", "(I)V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "Landroid/view/View;", "Landroid/view/View;", "argbView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "hexPrefixView", "Lcom/afollestad/materialdialogs/color/view/ObservableEditText;", "c", "Lcom/afollestad/materialdialogs/color/view/ObservableEditText;", "hexValueView", "", "d", "Z", "getSupportCustomAlpha", "()Z", "setSupportCustomAlpha", "(Z)V", "supportCustomAlpha", "Lkotlin/Function1;", "Lcom/afollestad/materialdialogs/color/view/HexColorChanged;", "e", "Lkotlin/jvm/functions/Function1;", "getOnHexChanged", "()Lkotlin/jvm/functions/Function1;", "setOnHexChanged", "(Lkotlin/jvm/functions/Function1;)V", "onHexChanged", "<set-?>", "f", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Companion"}, k = 1, mv = {1, 4, 0})
public final class PreviewFrameView extends FrameLayout {
    public static final int HEX_VALUE_ALPHA_THRESHOLD = 50;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public View argbView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public TextView hexPrefixView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ObservableEditText hexValueView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean supportCustomAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Integer, Boolean> onHexChanged;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Integer color;

    public /* synthetic */ PreviewFrameView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public static final /* synthetic */ ObservableEditText access$getHexValueView$p(PreviewFrameView previewFrameView) {
        ObservableEditText observableEditText = previewFrameView.hexValueView;
        if (observableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexValueView");
        }
        return observableEditText;
    }

    public final int a(int color) {
        return (!MDUtil.isColorDark$default(MDUtil.INSTANCE, color, 0.0d, 1, null) || Color.alpha(color) < 50) ? -16777216 : -1;
    }

    @Nullable
    public final Integer getColor() {
        return this.color;
    }

    @NotNull
    public final Function1<Integer, Boolean> getOnHexChanged() {
        return this.onHexChanged;
    }

    public final boolean getSupportCustomAlpha() {
        return this.supportCustomAlpha;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.argbView);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.argbView)");
        this.argbView = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hexPrefixView);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.hexPrefixView)");
        this.hexPrefixView = (TextView) viewFindViewById2;
        Object objFindViewById = findViewById(R.id.hexValueView);
        Intrinsics.checkExpressionValueIsNotNull(objFindViewById, "findViewById(R.id.hexValueView)");
        ObservableEditText observableEditText = (ObservableEditText) objFindViewById;
        this.hexValueView = observableEditText;
        if (observableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexValueView");
        }
        observableEditText.observe(new Function1<String, Unit>() { // from class: com.afollestad.materialdialogs.color.view.PreviewFrameView.onFinishInflate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String str) {
                Integer color;
                Intrinsics.checkParameterIsNotNull(str, "it");
                if (str.length() >= 4 && (color = ColorExtKt.toColor(str)) != null) {
                    int iIntValue = color.intValue();
                    if (((Boolean) PreviewFrameView.this.getOnHexChanged().invoke(color)).booleanValue()) {
                        PreviewFrameView.this.setColor(iIntValue);
                    }
                }
            }
        });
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
    public final void setColor(@ColorInt int color) {
        Integer num = this.color;
        if (num != null && num.intValue() == color) {
            return;
        }
        this.color = Integer.valueOf(color);
        View view = this.argbView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("argbView");
        }
        view.setBackground(new ColorDrawable(color));
        ObservableEditText observableEditText = this.hexValueView;
        if (observableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexValueView");
        }
        observableEditText.updateText(ColorExtKt.hexValue(color, this.supportCustomAlpha));
        AppCompatEditText appCompatEditText = this.hexValueView;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexValueView");
        }
        appCompatEditText.post(new Runnable() { // from class: com.afollestad.materialdialogs.color.view.PreviewFrameView.setColor.1
            @Override // java.lang.Runnable
            public final void run() {
                PreviewFrameView.access$getHexValueView$p(PreviewFrameView.this).setSelection(PreviewFrameView.access$getHexValueView$p(PreviewFrameView.this).getTextLength());
            }
        });
        int iA = a(color);
        TextView textView = this.hexPrefixView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexPrefixView");
        }
        textView.setTextColor(iA);
        AppCompatEditText appCompatEditText2 = this.hexValueView;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexValueView");
        }
        appCompatEditText2.setTextColor(iA);
        AppCompatEditText appCompatEditText3 = this.hexValueView;
        if (appCompatEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hexValueView");
        }
        ViewCompat.setBackgroundTintList(appCompatEditText3, ColorStateList.valueOf(iA));
    }

    public final void setOnHexChanged(@NotNull Function1<? super Integer, Boolean> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.onHexChanged = function1;
    }

    public final void setSupportCustomAlpha(boolean z) {
        this.supportCustomAlpha = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewFrameView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.supportCustomAlpha = true;
        this.onHexChanged = new Function1<Integer, Boolean>() { // from class: com.afollestad.materialdialogs.color.view.PreviewFrameView$onHexChanged$1
            public final boolean a(int i2) {
                return true;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Boolean.valueOf(a(((Number) obj).intValue()));
            }
        };
        setBackgroundResource(R.drawable.transparent_rect_repeat);
        LayoutInflater.from(context).inflate(R.layout.md_color_chooser_preview_frame, this);
    }
}
