package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.blankj.utilcode.util.StringUtils;
import com.flyjingfish.gradienttextviewlib.GradientTextView;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.databinding.ViewVipPurchasedBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipPurchasedView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\u000e\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/VipPurchasedView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "months", "", "renewTime", "", "setVipInfo", "(ILjava/lang/String;)V", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "backendInfo", "Lkotlin/Function1;", "onManageClick", "onReactivateClick", "initManageEntry", "(Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "setManagerGone", "()V", "", "period", "(DLjava/lang/String;)V", "Lkotlin/Function0;", "listener", "setOnVipPurchasedClickListener", "(Lkotlin/jvm/functions/Function0;)V", "", "isActive", "(ILjava/lang/String;Z)V", "e", "(D)Ljava/lang/String;", "labelRes", "", "timestamp", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(IJ)Ljava/lang/String;", "f", "(J)Ljava/lang/String;", "Lcom/mathsolvenow/panda/databinding/ViewVipPurchasedBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewVipPurchasedBinding;", "binding", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipPurchasedView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewVipPurchasedBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipPurchasedView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit g(Function1 function1, String str, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public static final Unit h(Function1 function1, String str, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public static final void i(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ void setVipInfo$default(VipPurchasedView vipPurchasedView, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        vipPurchasedView.setVipInfo(i, str, z);
    }

    public final String d(int labelRes, long timestamp) {
        String strF = f(timestamp);
        if (strF.length() == 0) {
            String string = StringUtils.getString(labelRes);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return StringUtils.getString(labelRes) + " " + strF;
    }

    public final String e(double period) {
        int iRoundToInt = MathKt.roundToInt(period);
        if (Math.abs(period - ((double) iRoundToInt)) < 0.01d) {
            return String.valueOf(iRoundToInt);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(period)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.trimEnd(StringsKt.trimEnd(str, new char[]{'0'}), new char[]{'.'});
    }

    public final String f(long timestamp) {
        if (timestamp <= 0) {
            return "";
        }
        try {
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(timestamp));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final void initManageEntry(@NotNull SubscriptionInfo backendInfo, @NotNull final Function1<? super String, Unit> onManageClick, @NotNull final Function1<? super String, Unit> onReactivateClick) {
        Intrinsics.checkNotNullParameter(backendInfo, "backendInfo");
        Intrinsics.checkNotNullParameter(onManageClick, "onManageClick");
        Intrinsics.checkNotNullParameter(onReactivateClick, "onReactivateClick");
        if (!backendInfo.isCancel()) {
            if (!backendInfo.canCancelViaSp()) {
                this.binding.tvManageSubscription.setVisibility(8);
                return;
            }
            final String spSubscriptionId = backendInfo.getSpSubscriptionId();
            if (spSubscriptionId == null) {
                this.binding.tvManageSubscription.setVisibility(8);
                return;
            }
            this.binding.tvManageSubscription.setText(StringUtils.getString(R.string.manage_subscription));
            this.binding.tvManageSubscription.setVisibility(0);
            ShapeTextView shapeTextView = this.binding.tvManageSubscription;
            Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvManageSubscription");
            ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.b3
                public final Object invoke(Object obj) {
                    return VipPurchasedView.h(onManageClick, spSubscriptionId, (View) obj);
                }
            }, 1, null);
            return;
        }
        this.binding.tvPurchasedTime.setText(d(R.string.expires_on, backendInfo.getExpiredTimestamp()));
        if (!backendInfo.canReactivateViaSp()) {
            this.binding.tvManageSubscription.setVisibility(8);
            return;
        }
        final String spSubscriptionId2 = backendInfo.getSpSubscriptionId();
        if (spSubscriptionId2 == null) {
            this.binding.tvManageSubscription.setVisibility(8);
            return;
        }
        this.binding.tvManageSubscription.setText(StringUtils.getString(R.string.reactivate_subscription));
        this.binding.tvManageSubscription.setVisibility(0);
        ShapeTextView shapeTextView2 = this.binding.tvManageSubscription;
        Intrinsics.checkNotNullExpressionValue(shapeTextView2, "tvManageSubscription");
        ViewExtKt.clickNoRepeat$default(shapeTextView2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.view.a3
            public final Object invoke(Object obj) {
                return VipPurchasedView.g(onReactivateClick, spSubscriptionId2, (View) obj);
            }
        }, 1, null);
    }

    public final void setManagerGone() {
        this.binding.tvManageSubscription.setVisibility(8);
    }

    public final void setOnVipPurchasedClickListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipPurchasedView.i(listener, view);
            }
        });
    }

    public final void setVipInfo(int months, @NotNull String renewTime) {
        Intrinsics.checkNotNullParameter(renewTime, "renewTime");
        this.binding.tvPurchasedMoth.setText(String.valueOf(months));
        this.binding.tvPurchasedTime.setText(renewTime);
        if (months > 1) {
            this.binding.tvPurchasedMothUnit.setText(StringUtils.getString(R.string.months));
        } else {
            this.binding.tvPurchasedMothUnit.setText(StringUtils.getString(R.string.month));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipPurchasedView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VipPurchasedView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipPurchasedView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewVipPurchasedBinding viewVipPurchasedBindingInflate = ViewVipPurchasedBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVipPurchasedBindingInflate, "inflate(...)");
        this.binding = viewVipPurchasedBindingInflate;
    }

    public final void setVipInfo(double period, @NotNull String renewTime) {
        String string;
        Intrinsics.checkNotNullParameter(renewTime, "renewTime");
        this.binding.tvPurchasedTime.setText(renewTime);
        if (period > 0.0d && period < 1.0d) {
            this.binding.tvPurchasedMoth.setText(String.valueOf(Math.max(1, MathKt.roundToInt(period * ((double) 4)))));
            this.binding.tvPurchasedMothUnit.setText(StringUtils.getString(R.string.week_text));
            return;
        }
        if (period <= 0.0d) {
            period = 1.0d;
        }
        this.binding.tvPurchasedMoth.setText(e(period));
        GradientTextView gradientTextView = this.binding.tvPurchasedMothUnit;
        if (period > 1.0d) {
            string = StringUtils.getString(R.string.months);
        } else {
            string = StringUtils.getString(R.string.month);
        }
        gradientTextView.setText(string);
    }

    public final void setVipInfo(int months, @NotNull String renewTime, boolean isActive) {
        Intrinsics.checkNotNullParameter(renewTime, "renewTime");
        setVipInfo(months, renewTime);
        this.binding.getRoot().setEnabled(isActive);
    }
}
