package com.mathsolvenow.panda.ui.calculator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewMyTogglesBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MyTogglesView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0015R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u00101\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/MyTogglesView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "", "listener", "setOnToggleListener", "(Lkotlin/jvm/functions/Function1;)V", "index", "setSelection", "(I)V", "getSelection", "()I", "onDetachedFromWindow", "()V", "c", "e", "newIndex", "h", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/databinding/ViewMyTogglesBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewMyTogglesBinding;", "_binding", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "isSelected", "Lkotlin/jvm/functions/Function1;", "onToggleListener", "I", "selectedColor", "selectedTextColor", "f", "unselectedColor", "g", "unselectedTextColor", "borderColor", "getBinding", "()Lcom/mathsolvenow/panda/databinding/ViewMyTogglesBinding;", "binding", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyTogglesView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ViewMyTogglesBinding _binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<Boolean> isSelected;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Unit> onToggleListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int selectedColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int selectedTextColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int unselectedColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int unselectedTextColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int borderColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MyTogglesView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void f(MyTogglesView myTogglesView, View view) {
        myTogglesView.h(0);
    }

    public static final void g(MyTogglesView myTogglesView, View view) {
        myTogglesView.h(1);
    }

    private final ViewMyTogglesBinding getBinding() {
        ViewMyTogglesBinding viewMyTogglesBinding = this._binding;
        Intrinsics.checkNotNull(viewMyTogglesBinding);
        return viewMyTogglesBinding;
    }

    public final void c() {
        setOrientation(0);
        this._binding = ViewMyTogglesBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public final void d() {
        performHapticFeedback(3);
    }

    public final void e() {
        i();
        getBinding().btnBasic.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.calculator.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTogglesView.f(this.a, view);
            }
        });
        getBinding().btnFunctions.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.calculator.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTogglesView.g(this.a, view);
            }
        });
    }

    public final int getSelection() {
        return this.isSelected.indexOf(Boolean.TRUE);
    }

    public final void h(int newIndex) {
        int size = this.isSelected.size();
        int i = 0;
        while (i < size) {
            this.isSelected.set(i, Boolean.valueOf(i == newIndex));
            i++;
        }
        i();
        Function1<? super Integer, Unit> function1 = this.onToggleListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(newIndex));
        }
        d();
    }

    public final void i() {
        TextView textView = getBinding().btnBasic;
        textView.setSelected(this.isSelected.get(0).booleanValue());
        textView.setBackgroundColor(textView.isSelected() ? this.selectedColor : this.unselectedColor);
        textView.setTextColor(textView.isSelected() ? this.selectedTextColor : this.unselectedTextColor);
        Intrinsics.checkNotNull(textView);
        MyTogglesViewKt.a(textView, this.borderColor);
        TextView textView2 = getBinding().btnFunctions;
        textView2.setSelected(this.isSelected.get(1).booleanValue());
        textView2.setBackgroundColor(textView2.isSelected() ? this.selectedColor : this.unselectedColor);
        textView2.setTextColor(textView2.isSelected() ? this.selectedTextColor : this.unselectedTextColor);
        Intrinsics.checkNotNull(textView2);
        MyTogglesViewKt.a(textView2, this.borderColor);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this._binding = null;
    }

    public final void setOnToggleListener(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onToggleListener = listener;
    }

    public final void setSelection(int index) {
        if (index < 0 || index >= this.isSelected.size()) {
            return;
        }
        h(index);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MyTogglesView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MyTogglesView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MyTogglesView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isSelected = CollectionsKt.mutableListOf(new Boolean[]{Boolean.TRUE, Boolean.FALSE});
        this.selectedColor = ContextCompat.getColor(context, R.color.blue_primary);
        this.selectedTextColor = ContextCompat.getColor(context, 2131100715);
        this.unselectedColor = ContextCompat.getColor(context, R.color.gray_light);
        this.unselectedTextColor = ContextCompat.getColor(context, 2131099844);
        this.borderColor = ContextCompat.getColor(context, R.color.gray_light);
        c();
        e();
    }
}
