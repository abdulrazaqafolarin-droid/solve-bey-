package com.afollestad.materialdialogs.color;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.SeekBar;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ogg.OggPageHeader;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.color.utils.ViewExtKt;
import com.afollestad.materialdialogs.color.view.ObservableSeekBar;
import com.afollestad.materialdialogs.color.view.PreviewFrameView;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.afollestad.materialdialogs.internal.list.DialogRecyclerView;
import com.afollestad.materialdialogs.utils.DialogsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.viewpagerdots.DotsIndicator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogColorChooserExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¡\u0001\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072>\b\u0002\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fj\u0002`\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0011*\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0085\u0001\u0010\u0018\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072<\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fj\u0002`\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001ae\u0010\u001b\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00072\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00052<\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fj\u0002`\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aY\u0010\u001e\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00072<\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fj\u0002`\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010!\u001a\u00020\u0011*\u00020\u00002\b\b\u0001\u0010 \u001a\u00020\u0005H\u0000¢\u0006\u0004\b!\u0010\u0017\u001a\u001d\u0010\"\u001a\u00020\u0011*\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\"\u0010\u0017\u001a\u001d\u0010$\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\n '*\u0004\u0018\u00010&0&*\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010+\u001a\u0004\u0018\u00010**\u00020\u0000H\u0002¢\u0006\u0004\b+\u0010,\u001a\u001b\u0010.\u001a\n '*\u0004\u0018\u00010-0-*\u00020\u0000H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0015\u00101\u001a\u0004\u0018\u000100*\u00020\u0000H\u0002¢\u0006\u0004\b1\u00102*n\u00103\"4\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f24\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f¨\u0006\u0010"}, d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "", "colors", "", "subColors", "", "initialSelection", "", "waitForPositiveButton", "allowCustomArgb", "showAlphaSelector", "changeActionButtonsColor", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", TtmlNode.ATTR_TTS_COLOR, "", "Lcom/afollestad/materialdialogs/color/ColorCallback;", "selection", "colorChooser", "(Lcom/afollestad/materialdialogs/MaterialDialog;[I[[ILjava/lang/Integer;ZZZZLkotlin/jvm/functions/Function2;)Lcom/afollestad/materialdialogs/MaterialDialog;", "setArgbColor", "(Lcom/afollestad/materialdialogs/MaterialDialog;I)V", CmcdData.Factory.STREAMING_FORMAT_HLS, "(Lcom/afollestad/materialdialogs/MaterialDialog;[I[[ILjava/lang/Integer;ZLkotlin/jvm/functions/Function2;Z)V", "supportCustomAlpha", "g", "(Lcom/afollestad/materialdialogs/MaterialDialog;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function2;)V", "valueChanged", "e", "(Lcom/afollestad/materialdialogs/MaterialDialog;ZLkotlin/jvm/functions/Function2;)V", "index", "setPage", "updateActionButtonsColor", "allowCustomColor", "f", "(Lcom/afollestad/materialdialogs/MaterialDialog;Z)Ljava/lang/Integer;", "Landroidx/recyclerview/widget/RecyclerView;", "kotlin.jvm.PlatformType", "b", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/View;", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/view/View;", "Landroidx/viewpager/widget/ViewPager;", "d", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroidx/viewpager/widget/ViewPager;", "Lcom/afollestad/viewpagerdots/DotsIndicator;", "c", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Lcom/afollestad/viewpagerdots/DotsIndicator;", "ColorCallback"}, k = 2, mv = {1, 4, 0})
public final class DialogColorChooserExtKt {
    public static final View a(@NotNull MaterialDialog materialDialog) {
        return materialDialog.findViewById(R.id.colorArgbPage);
    }

    public static final RecyclerView b(@NotNull MaterialDialog materialDialog) {
        return (RecyclerView) materialDialog.findViewById(R.id.colorPresetGrid);
    }

    public static final DotsIndicator c(@NotNull MaterialDialog materialDialog) {
        return (DotsIndicator) materialDialog.findViewById(R.id.colorChooserPagerDots);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @CheckResult
    @SuppressLint({"CheckResult"})
    @NotNull
    public static final MaterialDialog colorChooser(@NotNull final MaterialDialog materialDialog, @NotNull int[] iArr, @Nullable int[][] iArr2, @ColorInt @Nullable Integer num, boolean z, final boolean z2, boolean z3, boolean z4, @Nullable final Function2<? super MaterialDialog, ? super Integer, Unit> function2) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$colorChooser");
        Intrinsics.checkParameterIsNotNull(iArr, "colors");
        Map<String, Object> config = materialDialog.getConfig();
        config.put("color_wait_for_positive", Boolean.valueOf(z));
        config.put("color_custom_argb", Boolean.valueOf(z2));
        config.put("color_show_alpha", Boolean.valueOf(z3));
        config.put("color_change_action_button_color", Boolean.valueOf(z4));
        if (z2) {
            DialogCustomViewExtKt.customView$default(materialDialog, Integer.valueOf(R.layout.md_color_chooser_base_pager), null, false, true, false, false, 54, null);
            ViewPager viewPagerD = d(materialDialog);
            Intrinsics.checkExpressionValueIsNotNull(viewPagerD, "viewPager");
            viewPagerD.setAdapter(new ColorPagerAdapter());
            ViewExtKt.onPageSelected(viewPagerD, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt.colorChooser.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i2) {
                    MaterialDialog materialDialog2 = materialDialog;
                    DialogActionExtKt.setActionButtonEnabled(materialDialog2, WhichButton.POSITIVE, DialogColorChooserExtKt.f(materialDialog2, z2) != null);
                    View viewA = DialogColorChooserExtKt.a(materialDialog);
                    if (viewA != null) {
                        EditText editText = (EditText) viewA.findViewById(R.id.hexValueView);
                        if (i2 != 0) {
                            DialogsKt.invalidateDividers(materialDialog, false, false);
                            return;
                        }
                        ((DialogRecyclerView) DialogCustomViewExtKt.getCustomView(materialDialog).findViewById(R.id.colorPresetGrid)).invalidateDividers();
                        Object systemService = materialDialog.getContext().getSystemService("input_method");
                        if (!(systemService instanceof InputMethodManager)) {
                            systemService = null;
                        }
                        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                        if (inputMethodManager != null) {
                            Intrinsics.checkExpressionValueIsNotNull(editText, "hexValueView");
                            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                        }
                    }
                }
            });
            DotsIndicator dotsIndicatorC = c(materialDialog);
            if (dotsIndicatorC != null) {
                dotsIndicatorC.attachViewPager(viewPagerD);
                dotsIndicatorC.setDotTint(MDUtil.resolveColor$default(MDUtil.INSTANCE, materialDialog.getWindowContext(), null, Integer.valueOf(android.R.attr.textColorPrimary), null, 10, null));
            }
            h(materialDialog, iArr, iArr2, num, z, function2, z2);
            g(materialDialog, z3, num, function2);
        } else {
            DialogCustomViewExtKt.customView$default(materialDialog, Integer.valueOf(R.layout.md_color_chooser_base_grid), null, false, false, false, false, 62, null);
            h(materialDialog, iArr, iArr2, num, z, function2, z2);
        }
        if (z && function2 != null) {
            DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, false);
            MaterialDialog.positiveButton$default(materialDialog, null, null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt.colorChooser.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                public final void a(@NotNull MaterialDialog materialDialog2) throws TypeCastException {
                    Intrinsics.checkParameterIsNotNull(materialDialog2, "it");
                    Integer numF = DialogColorChooserExtKt.f(materialDialog, z2);
                    if (numF != null) {
                        function2.invoke(materialDialog, Integer.valueOf(numF.intValue()));
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                    a((MaterialDialog) obj);
                    return Unit.INSTANCE;
                }
            }, 3, null);
        }
        return materialDialog;
    }

    public static final ViewPager d(@NotNull MaterialDialog materialDialog) {
        return (ViewPager) materialDialog.findViewById(R.id.colorChooserPager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public static final void e(@NotNull MaterialDialog materialDialog, boolean z, Function2<? super MaterialDialog, ? super Integer, Unit> function2) throws TypeCastException {
        CustomPageViewSet customPageViewSet = (CustomPageViewSet) materialDialog.config("color_custom_page_view_set");
        boolean zBooleanValue = ((Boolean) materialDialog.config("color_show_alpha")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) materialDialog.config("color_wait_for_positive")).booleanValue();
        int iArgb = Color.argb(zBooleanValue ? customPageViewSet.getAlphaSeeker().getProgress() : OggPageHeader.MAX_SEGMENT_COUNT, customPageViewSet.getRedSeeker().getProgress(), customPageViewSet.getGreenSeeker().getProgress(), customPageViewSet.getBlueSeeker().getProgress());
        customPageViewSet.getPreviewFrame().setSupportCustomAlpha(zBooleanValue);
        customPageViewSet.getPreviewFrame().setColor(iArgb);
        customPageViewSet.setColorArgb(iArgb);
        if (z) {
            DialogActionExtKt.setActionButtonEnabled(materialDialog, WhichButton.POSITIVE, true);
            if (!zBooleanValue2 && function2 != null) {
            }
        }
        updateActionButtonsColor(materialDialog, iArgb);
        DialogRecyclerView dialogRecyclerView = (DialogRecyclerView) DialogCustomViewExtKt.getCustomView(materialDialog).findViewById(R.id.colorPresetGrid);
        if (dialogRecyclerView != null) {
            RecyclerView.Adapter adapter = dialogRecyclerView.getAdapter();
            if (adapter == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.afollestad.materialdialogs.color.ColorGridAdapter");
            }
            ((ColorGridAdapter) adapter).updateSelection$color(iArgb);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public static final Integer f(@NotNull MaterialDialog materialDialog, boolean z) throws TypeCastException {
        if (z) {
            ViewPager viewPagerD = d(materialDialog);
            Intrinsics.checkExpressionValueIsNotNull(viewPagerD, "viewPager");
            if (viewPagerD.getCurrentItem() == 1) {
                return ((CustomPageViewSet) materialDialog.config("color_custom_page_view_set")).getPreviewFrame().getAndroidx.media3.extractor.text.ttml.TtmlNode.ATTR_TTS_COLOR java.lang.String();
            }
        }
        RecyclerView recyclerViewB = b(materialDialog);
        Intrinsics.checkExpressionValueIsNotNull(recyclerViewB, "getPageGridView()");
        RecyclerView.Adapter adapter = recyclerViewB.getAdapter();
        if (adapter != null) {
            return ((ColorGridAdapter) adapter).selectedColor();
        }
        throw new TypeCastException("null cannot be cast to non-null type com.afollestad.materialdialogs.color.ColorGridAdapter");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public static final void g(@NotNull final MaterialDialog materialDialog, boolean z, @ColorInt final Integer num, final Function2<? super MaterialDialog, ? super Integer, Unit> function2) throws TypeCastException {
        final CustomPageViewSet customPageViewSetTint = new CustomPageViewSet(materialDialog).tint();
        materialDialog.getConfig().put("color_custom_page_view_set", customPageViewSetTint);
        if (num != null) {
            customPageViewSetTint.setColorArgb(num.intValue());
        } else {
            customPageViewSetTint.setColorAlpha(OggPageHeader.MAX_SEGMENT_COUNT);
        }
        MDUtil mDUtil = MDUtil.INSTANCE;
        Context context = materialDialog.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        boolean zIsLandscape = mDUtil.isLandscape(context);
        if (!z) {
            ViewExtKt.changeHeight(customPageViewSetTint.getAlphaLabel(), 0);
            ViewExtKt.changeHeight(customPageViewSetTint.getAlphaSeeker(), 0);
            ViewExtKt.changeHeight(customPageViewSetTint.getAlphaValue(), 0);
            if (!zIsLandscape) {
                ViewExtKt.below(customPageViewSetTint.getRedLabel(), R.id.preview_frame);
            }
        }
        if (zIsLandscape) {
            if (z) {
                ViewExtKt.clearTopMargin(customPageViewSetTint.getAlphaLabel());
            } else {
                ViewExtKt.clearTopMargin(customPageViewSetTint.getRedLabel());
            }
        }
        customPageViewSetTint.getPreviewFrame().setOnHexChanged(new Function1<Integer, Boolean>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt$setupCustomPage$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public final boolean a(int i2) throws TypeCastException {
                Integer numF = DialogColorChooserExtKt.f(materialDialog, true);
                if (numF != null && i2 == numF.intValue()) {
                    return false;
                }
                customPageViewSetTint.setColorArgb(i2);
                DialogColorChooserExtKt.e(materialDialog, num != null, function2);
                return true;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Boolean.valueOf(a(((Number) obj).intValue()));
            }
        });
        ObservableSeekBar.observe$default(customPageViewSetTint.getAlphaSeeker(), false, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt$setupCustomPage$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public final void invoke(int i2) throws TypeCastException {
                DialogColorChooserExtKt.e(materialDialog, num != null, function2);
            }
        }, 1, null);
        ObservableSeekBar.observe$default(customPageViewSetTint.getRedSeeker(), false, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt$setupCustomPage$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public final void invoke(int i2) throws TypeCastException {
                DialogColorChooserExtKt.e(materialDialog, num != null, function2);
            }
        }, 1, null);
        ObservableSeekBar.observe$default(customPageViewSetTint.getGreenSeeker(), false, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt$setupCustomPage$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public final void invoke(int i2) throws TypeCastException {
                DialogColorChooserExtKt.e(materialDialog, num != null, function2);
            }
        }, 1, null);
        ObservableSeekBar.observe$default(customPageViewSetTint.getBlueSeeker(), false, new Function1<Integer, Unit>() { // from class: com.afollestad.materialdialogs.color.DialogColorChooserExtKt$setupCustomPage$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws TypeCastException {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            public final void invoke(int i2) throws TypeCastException {
                DialogColorChooserExtKt.e(materialDialog, num != null, function2);
            }
        }, 1, null);
        e(materialDialog, num != null, function2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    public static final void h(@NotNull MaterialDialog materialDialog, int[] iArr, int[][] iArr2, @ColorInt Integer num, boolean z, Function2<? super MaterialDialog, ? super Integer, Unit> function2, boolean z2) {
        boolean z3;
        if (!(iArr2 == null || iArr.length == iArr2.length)) {
            throw new IllegalArgumentException("Sub-colors array size should match the colors array size.");
        }
        DialogRecyclerView dialogRecyclerView = (DialogRecyclerView) DialogCustomViewExtKt.getCustomView(materialDialog).findViewById(R.id.colorPresetGrid);
        int integer = materialDialog.getWindowContext().getResources().getInteger(R.integer.color_grid_column_count);
        Intrinsics.checkExpressionValueIsNotNull(dialogRecyclerView, "gridRecyclerView");
        dialogRecyclerView.setLayoutManager(new GridLayoutManager(materialDialog.getWindowContext(), integer));
        dialogRecyclerView.attach(materialDialog);
        if (z2) {
            MDUtil mDUtil = MDUtil.INSTANCE;
            Context context = materialDialog.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            if (mDUtil.isLandscape(context)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        dialogRecyclerView.setAdapter(new ColorGridAdapter(materialDialog, iArr, iArr2, num, z, function2, z3));
    }

    public static final void setArgbColor(@NotNull MaterialDialog materialDialog, @ColorInt int i2) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$setArgbColor");
        View viewA = a(materialDialog);
        if (viewA != null) {
            ((PreviewFrameView) viewA.findViewById(R.id.preview_frame)).setColor(i2);
            View viewFindViewById = viewA.findViewById(R.id.alpha_seeker);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "customPage.findViewById<…ekBar>(R.id.alpha_seeker)");
            ((SeekBar) viewFindViewById).setProgress(Color.alpha(i2));
            View viewFindViewById2 = viewA.findViewById(R.id.red_seeker);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "customPage.findViewById<SeekBar>(R.id.red_seeker)");
            ((SeekBar) viewFindViewById2).setProgress(Color.red(i2));
            View viewFindViewById3 = viewA.findViewById(R.id.green_seeker);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "customPage.findViewById<…ekBar>(R.id.green_seeker)");
            ((SeekBar) viewFindViewById3).setProgress(Color.green(i2));
            View viewFindViewById4 = viewA.findViewById(R.id.blue_seeker);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "customPage.findViewById<SeekBar>(R.id.blue_seeker)");
            ((SeekBar) viewFindViewById4).setProgress(Color.blue(i2));
        }
    }

    public static final void setPage(@NotNull MaterialDialog materialDialog, @IntRange(from = 0, to = 1) int i2) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$setPage");
        d(materialDialog).setCurrentItem(i2, true);
    }

    public static final void updateActionButtonsColor(@NotNull MaterialDialog materialDialog, @ColorInt int i2) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "$this$updateActionButtonsColor");
        if (((Boolean) materialDialog.config("color_change_action_button_color")).booleanValue()) {
            int iRgb = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
            MDUtil mDUtil = MDUtil.INSTANCE;
            boolean zIsColorDark = mDUtil.isColorDark(iRgb, 0.25d);
            Context context = materialDialog.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            boolean zIsColorDark$default = MDUtil.isColorDark$default(mDUtil, MDUtil.resolveColor$default(mDUtil, context, null, Integer.valueOf(android.R.attr.textColorPrimary), null, 10, null), 0.0d, 1, null);
            if (zIsColorDark$default && !zIsColorDark) {
                Context context2 = materialDialog.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                iRgb = MDUtil.resolveColor$default(mDUtil, context2, null, Integer.valueOf(android.R.attr.textColorPrimary), null, 10, null);
            } else if (!zIsColorDark$default && zIsColorDark) {
                Context context3 = materialDialog.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                iRgb = MDUtil.resolveColor$default(mDUtil, context3, null, Integer.valueOf(android.R.attr.textColorPrimaryInverse), null, 10, null);
            }
            DialogActionExtKt.getActionButton(materialDialog, WhichButton.POSITIVE).updateTextColor(iRgb);
            DialogActionExtKt.getActionButton(materialDialog, WhichButton.NEGATIVE).updateTextColor(iRgb);
        }
    }
}
