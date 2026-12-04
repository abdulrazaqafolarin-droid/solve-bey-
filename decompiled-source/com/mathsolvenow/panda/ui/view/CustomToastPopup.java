package com.mathsolvenow.panda.ui.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomToastPopup.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001'Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/ui/view/CustomToastPopup;", "", "Landroid/content/Context;", "context", "", "layoutId", "textViewId", "", "message", "width", "height", "xOffset", "yOffset", "", "autoDismissTime", "<init>", "(Landroid/content/Context;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;J)V", "", "show", "()V", "dismiss", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "e", "Ljava/lang/Integer;", "f", "g", "h", "i", "J", "Landroid/widget/PopupWindow;", "j", "Landroid/widget/PopupWindow;", "popupWindow", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomToastPopup {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int textViewId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String message;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final Integer width;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final Integer height;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final Integer xOffset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final Integer yOffset;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final long autoDismissTime;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public PopupWindow popupWindow;

    /* JADX INFO: compiled from: CustomToastPopup.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/CustomToastPopup$Companion;", "", "<init>", "()V", "make", "Lcom/mathsolvenow/panda/ui/view/CustomToastPopup;", "context", "Landroid/content/Context;", "layoutId", "", "textViewId", "message", "", "width", "height", "xOffset", "yOffset", "autoDismissTime", "", "(Landroid/content/Context;IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;J)Lcom/mathsolvenow/panda/ui/view/CustomToastPopup;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCustomToastPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomToastPopup.kt\ncom/mathsolvenow/panda/ui/view/CustomToastPopup$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CustomToastPopup make(@NotNull Context context, int layoutId, int textViewId, @NotNull String message, @Nullable Integer width, @Nullable Integer height, @Nullable Integer xOffset, @Nullable Integer yOffset, long autoDismissTime) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            CustomToastPopup customToastPopup = new CustomToastPopup(context, layoutId, textViewId, message, width, height, xOffset, yOffset, autoDismissTime);
            customToastPopup.show();
            return customToastPopup;
        }

        public Companion() {
        }
    }

    public CustomToastPopup(@NotNull Context context, int i, int i2, @NotNull String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "message");
        this.context = context;
        this.layoutId = i;
        this.textViewId = i2;
        this.message = str;
        this.width = num;
        this.height = num2;
        this.xOffset = num3;
        this.yOffset = num4;
        this.autoDismissTime = j;
    }

    public static final void b(CustomToastPopup customToastPopup) {
        customToastPopup.dismiss();
    }

    public final void dismiss() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.popupWindow = null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    public final void show() {
        int i;
        if (this.popupWindow != null) {
            return;
        }
        View viewInflate = LayoutInflater.from(this.context).inflate(this.layoutId, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(this.textViewId);
        if (textView != null) {
            textView.setText(this.message);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Integer num = this.width;
        if (num != null) {
            measuredWidth = num.intValue();
        }
        Integer num2 = this.height;
        if (num2 != null) {
            measuredHeight = num2.intValue();
        }
        this.popupWindow = new PopupWindow(viewInflate, measuredWidth, measuredHeight, true);
        Object systemService = this.context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getSize(new Point());
        Integer num3 = this.xOffset;
        if (num3 != null && this.yOffset != null) {
            i = 0;
        } else if (num3 == null && this.yOffset == null) {
            i = 17;
        } else if (num3 == null) {
            i = 49;
        } else if (num3 != null) {
            i = 8388627;
        } else {
            i = 0;
        }
        int iIntValue = num3 != null ? num3.intValue() : 0;
        Integer num4 = this.yOffset;
        int iIntValue2 = num4 != null ? num4.intValue() : 0;
        PopupWindow popupWindow = this.popupWindow;
        Intrinsics.checkNotNull(popupWindow);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.setElevation(10.0f);
        Context context = this.context;
        if ((context instanceof Activity) && !((Activity) context).isFinishing() && !((Activity) this.context).isDestroyed()) {
            popupWindow.showAtLocation(((Activity) this.context).getWindow().getDecorView().getRootView(), i, iIntValue, iIntValue2);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.p
            @Override // java.lang.Runnable
            public final void run() {
                CustomToastPopup.b(this.a);
            }
        }, this.autoDismissTime);
    }

    public /* synthetic */ CustomToastPopup(Context context, int i, int i2, String str, Integer num, Integer num2, Integer num3, Integer num4, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, i2, str, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : num2, (i3 & 64) != 0 ? null : num3, (i3 & 128) != 0 ? null : num4, (i3 & 256) != 0 ? 2000L : j);
    }
}
