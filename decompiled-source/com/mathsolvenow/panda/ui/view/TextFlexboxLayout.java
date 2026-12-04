package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.flexbox.FlexboxLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TextFlexboxLayout.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b(\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0010¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010!R\u0014\u00100\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010!R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010!R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010!R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010!R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010!R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010!R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010!R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010!R\u0016\u0010@\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010!R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010!R$\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010C¨\u0006E"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/TextFlexboxLayout;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/view/FlexTagData;", "", "listener", "setOnTagChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "", "tags", "setTags", "(Ljava/util/List;)V", "Landroid/widget/TextView;", "getSelectedTags", "()Ljava/util/List;", "getSelectedTagDataList", DataSchemeDataSource.SCHEME_DATA, "Lcom/hjq/shape/view/ShapeTextView;", CampaignEx.JSON_KEY_AD_R, "(Lcom/mathsolvenow/panda/ui/view/FlexTagData;)Lcom/hjq/shape/view/ShapeTextView;", "tv", "", "selected", CampaignEx.JSON_KEY_AD_Q, "(Lcom/hjq/shape/view/ShapeTextView;Z)V", "I", "DEF_UNSEL_SOLID", "s", "DEF_SEL_SOLID", "t", "DEF_UNSEL_STROKE", "u", "DEF_SEL_STROKE", "v", "DEF_TXT_UNSEL", "w", "DEF_TXT_SEL", "x", "DEF_RADIUS", "y", "DEF_STROKE", "z", "aUnSelSolid", "A", "aUnSelStroke", "B", "aUnSelStrokeSize", "C", "aSelSolid", "D", "aSelStroke", "E", "aSelStrokeSize", "F", "aRadius", "G", "aTxtUnSel", "H", "aTxtSel", "Lkotlin/jvm/functions/Function1;", "onTagChangeListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFlexboxLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFlexboxLayout.kt\ncom/mathsolvenow/panda/ui/view/TextFlexboxLayout\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n52#2,9:162\n1869#3,2:171\n1617#3,9:173\n1869#3:182\n1870#3:184\n1626#3:185\n774#3:186\n865#3,2:187\n1617#3,9:189\n1869#3:198\n1870#3:200\n1626#3:201\n774#3:202\n865#3,2:203\n1563#3:205\n1634#3,3:206\n1#4:183\n1#4:199\n*S KotlinDebug\n*F\n+ 1 TextFlexboxLayout.kt\ncom/mathsolvenow/panda/ui/view/TextFlexboxLayout\n*L\n63#1:162,9\n88#1:171,2\n141#1:173,9\n141#1:182\n141#1:184\n141#1:185\n142#1:186\n142#1:187,2\n150#1:189,9\n150#1:198\n150#1:200\n150#1:201\n151#1:202\n151#1:203,2\n151#1:205\n151#1:206,3\n141#1:183\n150#1:199\n*E\n"})
public final class TextFlexboxLayout extends FlexboxLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public int aUnSelStroke;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int aUnSelStrokeSize;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int aSelSolid;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int aSelStroke;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int aSelStrokeSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int aRadius;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int aTxtUnSel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int aTxtSel;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @Nullable
    public Function1<? super FlexTagData, Unit> onTagChangeListener;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int DEF_UNSEL_SOLID;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final int DEF_SEL_SOLID;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int DEF_UNSEL_STROKE;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final int DEF_SEL_STROKE;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final int DEF_TXT_UNSEL;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int DEF_TXT_SEL;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final int DEF_RADIUS;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final int DEF_STROKE;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int aUnSelSolid;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextFlexboxLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void s(ShapeTextView shapeTextView, TextFlexboxLayout textFlexboxLayout, FlexTagData flexTagData, View view) {
        shapeTextView.setSelected(!shapeTextView.isSelected());
        textFlexboxLayout.q(shapeTextView, shapeTextView.isSelected());
        Function1<? super FlexTagData, Unit> function1 = textFlexboxLayout.onTagChangeListener;
        if (function1 != null) {
            function1.invoke(flexTagData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<FlexTagData> getSelectedTagDataList() {
        IntRange intRangeUntil = RangesKt.until(0, getChildCount());
        ArrayList arrayList = new ArrayList();
        IntIterator it = intRangeUntil.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View childAt = getChildAt(it.nextInt());
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                arrayList.add(textView);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((TextView) obj).isSelected()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object tag = ((TextView) it2.next()).getTag();
            arrayList3.add(tag instanceof FlexTagData ? (FlexTagData) tag : null);
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<TextView> getSelectedTags() {
        IntRange intRangeUntil = RangesKt.until(0, getChildCount());
        ArrayList arrayList = new ArrayList();
        IntIterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            View childAt = getChildAt(it.nextInt());
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                arrayList.add(textView);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((TextView) obj).isSelected()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final void q(ShapeTextView tv, boolean selected) {
        int i = selected ? this.aSelSolid : this.aUnSelSolid;
        int i2 = selected ? this.aSelStroke : this.aUnSelStroke;
        int i3 = selected ? this.aSelStrokeSize : this.aUnSelStrokeSize;
        int i4 = selected ? this.aTxtSel : this.aTxtUnSel;
        tv.getShapeDrawableBuilder().setStrokeColor(i2);
        tv.getShapeDrawableBuilder().setSolidColor(i);
        tv.getShapeDrawableBuilder().setRadius(this.aRadius);
        tv.getShapeDrawableBuilder().setStrokeSize(i3);
        tv.getShapeDrawableBuilder().intoBackground();
        tv.setTextColor(i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ShapeTextView r(final FlexTagData data) {
        final ShapeTextView shapeTextView = new ShapeTextView(getContext());
        shapeTextView.setText(data.getText());
        shapeTextView.setTag(data);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        float f = shapeTextView.getResources().getDisplayMetrics().density;
        float f2 = 6;
        marginLayoutParams.topMargin = (int) (f2 * f);
        float f3 = 12;
        marginLayoutParams.rightMargin = (int) (f * f3);
        shapeTextView.setLayoutParams(marginLayoutParams);
        int i = (int) (f3 * shapeTextView.getResources().getDisplayMetrics().density);
        shapeTextView.setPadding(i, (int) (4 * shapeTextView.getResources().getDisplayMetrics().density), i, (int) (f2 * shapeTextView.getResources().getDisplayMetrics().density));
        shapeTextView.setGravity(17);
        shapeTextView.setClickable(true);
        shapeTextView.setFocusable(true);
        shapeTextView.setSelected(false);
        q(shapeTextView, false);
        shapeTextView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextFlexboxLayout.s(shapeTextView, this, data, view);
            }
        });
        return shapeTextView;
    }

    public final void setOnTagChangeListener(@NotNull Function1<? super FlexTagData, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTagChangeListener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTags(@NotNull List<FlexTagData> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        removeAllViews();
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            addView(r((FlexTagData) it.next()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextFlexboxLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TextFlexboxLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextFlexboxLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int color = ContextCompat.getColor(context, 2131099817);
        this.DEF_UNSEL_SOLID = color;
        int color2 = ContextCompat.getColor(context, 2131099817);
        this.DEF_SEL_SOLID = color2;
        int color3 = ContextCompat.getColor(context, 2131099706);
        this.DEF_UNSEL_STROKE = color3;
        int color4 = ContextCompat.getColor(context, 2131099840);
        this.DEF_SEL_STROKE = color4;
        int color5 = ContextCompat.getColor(context, 2131099845);
        this.DEF_TXT_UNSEL = color5;
        int color6 = ContextCompat.getColor(context, 2131099840);
        this.DEF_TXT_SEL = color6;
        int dp = NumberExtKt.getDp(8);
        this.DEF_RADIUS = dp;
        int dp2 = NumberExtKt.getDp(1);
        this.DEF_STROKE = dp2;
        this.aUnSelSolid = color;
        this.aUnSelStroke = color3;
        this.aUnSelStrokeSize = dp2;
        this.aSelSolid = color2;
        this.aSelStroke = color4;
        this.aSelStrokeSize = dp2;
        this.aRadius = dp;
        this.aTxtUnSel = color5;
        this.aTxtSel = color6;
        setAlignContent(5);
        setAlignItems(4);
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(0);
        if (attributeSet != null) {
            int[] iArr = R.styleable.TextFlexboxLayout;
            Intrinsics.checkNotNullExpressionValue(iArr, "TextFlexboxLayout");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            this.aUnSelSolid = typedArrayObtainStyledAttributes.getColor(6, color);
            this.aUnSelStroke = typedArrayObtainStyledAttributes.getColor(7, color3);
            this.aUnSelStrokeSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, dp2);
            this.aSelSolid = typedArrayObtainStyledAttributes.getColor(1, color2);
            this.aSelStroke = typedArrayObtainStyledAttributes.getColor(2, color4);
            this.aSelStrokeSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dp2);
            this.aRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, dp);
            this.aTxtUnSel = typedArrayObtainStyledAttributes.getColor(5, color5);
            this.aTxtSel = typedArrayObtainStyledAttributes.getColor(4, color6);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
